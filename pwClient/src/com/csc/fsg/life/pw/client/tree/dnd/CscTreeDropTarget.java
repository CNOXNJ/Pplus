/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.tree.dnd;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.dnd.DnDConstants;
import java.awt.dnd.DragSource;
import java.awt.dnd.DropTarget;
import java.awt.dnd.DropTargetDragEvent;
import java.awt.dnd.DropTargetDropEvent;
import java.awt.dnd.DropTargetEvent;
import java.awt.dnd.DropTargetListener;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.*;

import javax.swing.SwingUtilities;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.tree.CscTreeNode;
import com.csc.fsg.life.pw.common.StructureNode;
import com.csc.fsg.life.pw.client.tree.TreeData;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.common.util.Constants;

/**
 * Class CscTreeDropTarget
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

/* Modifications: ENH761, T0091, ENH961, ENH962, WMABASEIXI-160,T0120 */

public final class CscTreeDropTarget implements DropTargetListener {

	private boolean _transferTypeOk = true;

	private static Log _log = PWClientLogManager.getLog();

	private CscTree _tree;

	private CscTreeNode _srcNode;

	CscTreeNode _dropNode, parentNode;

	private DropTarget _dropTarget;

	int destNodePosition = 0;

	TreePath selection;

	public static String envSchema = "";
	
	private Point ptLast = new Point();
	
	private int nLeftRight = 0;
	
	private Rectangle2D raGhost = new Rectangle2D.Float();
	
	private Rectangle2D raCueLine = new Rectangle2D.Float();
	
	private static Point ptOffset;
	
	private static BufferedImage imgGhost;
	
	private TreePath pathLast = null;
	
	private Color colorCueLine = Color.darkGray;
	
	/**
	 * Constructor CscTreeDropTarget
	 * 
	 * @param tree
	 * @param actions
	 * @param active
	 * @param log
	 */

	public CscTreeDropTarget(CscTree tree, int actions, boolean active) {

		_tree = tree;
		_dropTarget = new DropTarget(_tree, actions, this, active);
	}

	/**
	 * Method cleanup
	 */

	public void cleanup() {

		_tree = null;
		_srcNode = null;
		_dropNode = null;
		parentNode = null;
		_dropTarget.removeDropTargetListener(this);
	}

	/**
	 * Method getTree
	 * 
	 * @return
	 */

	public CscTree getTree() {
		return _tree;
	}

	/**
	 * Method setActive
	 * 
	 * @param b
	 */

	public void setActive(boolean b) {
		_dropTarget.setActive(b);
	}

	/**
	 * Method dragExit
	 * 
	 * @param dte
	 */

	public void dragExit(DropTargetEvent dte) {
		// _dragUnderFeedback = true;
		// setDragUnderFeedback( false );
		_tree.paintImmediately(raGhost.getBounds());
	}

	/**
	 * Method dragEnter
	 * 
	 * @param dtde
	 */

	public void dragEnter(DropTargetDragEvent dtde) {

		_srcNode = _tree.getSelectedNode();

		checkTransferType(dtde);

		boolean dragOk = isDragOk(dtde);

		// setDragUnderFeedback( dragOk );
	}

	/**
	 * Method dragOver
	 * 
	 * @param dtde
	 */

	public void dragOver(DropTargetDragEvent e) {

		checkTransferType(e);
		boolean dragOk = isDragOk(e);
		Point pt = e.getLocation();
		if (pt.equals(ptLast))
			return;

		TreePath path = _tree.getClosestPathForLocation(pt.x, pt.y);
		Rectangle raPath = _tree.getPathBounds(path);
		raCueLine.setRect(
			raPath.x,
			raPath.y + (int) raPath.getHeight(),
			raPath.getWidth(),
			2);
				
		EnvironmentFrame currentFrame = ProductWizardApplet.getInstance().getCurrentFrame();
		Rectangle2D rClip = null;
		if ( _tree != currentFrame.getTree() ) {
			// If this is a tree in an inactive frame, clip image so as not
			// to overwrite active frame
			rClip = new Rectangle(
					pt.x - ptOffset.x,
					pt.y - ptOffset.y,
					imgGhost.getWidth(),
					imgGhost.getHeight());
			rClip = rClip.createUnion(raCueLine);
			Point ptGhost = new Point((int)rClip.getX(), (int)rClip.getY());
			SwingUtilities.convertPointToScreen(ptGhost, _tree);
			Rectangle rFrame = currentFrame.getBounds();
			Point ptFrame = new Point(rFrame.x, rFrame.y);
			SwingUtilities.convertPointToScreen(ptFrame, currentFrame.getParent());
			Rectangle rGhostScreen = new Rectangle(ptGhost.x, ptGhost.y, (int)rClip.getWidth(), (int)rClip.getHeight());
			Rectangle rFrameScreen = new Rectangle(ptFrame.x, ptFrame.y, rFrame.width, rFrame.height);
			if ( rGhostScreen.intersects(rFrameScreen) ) {
				_tree.paintImmediately(raGhost.getBounds());	// redraw over old image
				if ( rFrameScreen.contains(rGhostScreen) )
					return;	// completely obscured: do not draw
				if ( rGhostScreen.x < rFrameScreen.x ) {
					rClip.setRect(rClip.getX(), rClip.getY(),
						rClip.getWidth() - ( rGhostScreen.x + rGhostScreen.width - rFrameScreen.x ),
						rClip.getHeight());
				}
				if ( (rGhostScreen.x+rGhostScreen.width) > (rFrameScreen.x+rFrameScreen.width) ) {
					rClip.setRect(rFrameScreen.x + rFrameScreen.width,
						rClip.getY(),
						rClip.getWidth() - ( rFrameScreen.x + rFrameScreen.width - rGhostScreen.x ),
						rClip.getHeight());
				}
				if ( rGhostScreen.y < rFrameScreen.y ) {
					rClip.setRect(rClip.getX(), rClip.getY(),
						rClip.getWidth(),
						rClip.getHeight() - ( rGhostScreen.y + rGhostScreen.height - rFrameScreen.y ));
				}
				if ( (rGhostScreen.y+rGhostScreen.height) > (rFrameScreen.y+rFrameScreen.height) ) {
					rClip.setRect(rClip.getX(),
						rFrameScreen.y + rFrameScreen.height,
						rClip.getWidth(),
						rClip.getHeight() - ( rFrameScreen.y + rFrameScreen.height - rGhostScreen.y ));
				}
			}
		}

		int nDeltaLeftRight = pt.x - ptLast.x;

		if ((nLeftRight > 0 && nDeltaLeftRight < 0)
			|| (nLeftRight < 0 && nDeltaLeftRight > 0))
			nLeftRight = 0;

		nLeftRight += nDeltaLeftRight;

		ptLast = pt;

		Graphics2D g2 = (Graphics2D) _tree.getGraphics();
		if ( rClip != null ) {
			g2.clipRect((int)rClip.getX(), (int)rClip.getY(),
					(int)rClip.getWidth(), (int)rClip.getHeight());
		}
		
		if (!DragSource.isDragImageSupported()) {
			_tree.paintImmediately(raGhost.getBounds());
			raGhost.setRect(
				pt.x - ptOffset.x,
				pt.y - ptOffset.y,
				imgGhost.getWidth(),
				imgGhost.getHeight());
			g2.drawImage(
				imgGhost,
				AffineTransform.getTranslateInstance(
					raGhost.getX(),
					raGhost.getY()),
				null);
		} else
			_tree.paintImmediately(raCueLine.getBounds());

		if (!(path == pathLast)) {
			nLeftRight = 0;
			pathLast = path;
		}

		g2.setColor(colorCueLine);
		g2.fill(raCueLine);
		raGhost = raGhost.createUnion(raCueLine);		
	}
	
	public static void setDragImage(BufferedImage image, Point pt) {
		imgGhost = image;
		ptOffset = pt;
	}

	/**
	 * Method dropActionChanged
	 * 
	 * @param dtde
	 */

	public void dropActionChanged(DropTargetDragEvent dtde) {

		checkTransferType(dtde);

		boolean dragOk = isDragOk(dtde);
		// setDragUnderFeedback( dragOk );
	}

	/**
	 * Method drop
	 * 
	 * @param dtde
	 */

	public void drop(DropTargetDropEvent dtde) {

		// String envSchema = (DndDropTargetRules.getEnvFrame(
		// _tree)).getSchema();
		Cursor cursor = null;
		int dropAction = dtde.getDropAction();

		_tree.paintImmediately(raGhost.getBounds());

		if (!_dropNode.hasUpdateAuthority() || !_tree.hasValidProject()) {
			dtde.rejectDrop();
			return;
		}

		if (_tree.isLockSetOnNode()) {
			dtde.rejectDrop();
			CscModalDialog.showError("This Frame has a LOCKED node, you can't drop nodes to this tree.",
			                "Product Wiz-Info");
			return;
		}

		try {
			cursor = _tree.getCursor();
			_tree.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));

			dtde.acceptDrop(dropAction);

			Transferable tData = dtde.getTransferable();
			DataFlavor[] listDflavors = tData.getTransferDataFlavors();

			String eSchema = "";

			for (DataFlavor listDflavor : listDflavors) {
				eSchema = listDflavor.getParameter("env-sch");
			}

			envSchema = eSchema;
			
			_tree.setSelectionPath(new TreePath(_dropNode.getPath()));

			Object object = tData.getTransferData(new DataFlavor(TreeData
			        .createMimeType(
			                String.valueOf(_dropNode.getTypeAsString()),
			                _dropNode.getDisplay(), _dropNode
			                        .getTableVariance(),
			                _dropNode.getTableId(), String.valueOf(_dropNode
			                        .getLevel()), _dropNode.getNodeId(),
			                eSchema), TreeData
			        .createHumanPresentableName(String.valueOf(_dropNode
			                .getType()))));

			if (object instanceof TreePath) {
				selection = (TreePath) object;
				_srcNode = (CscTreeNode) selection.getLastPathComponent();
				boolean result = DndDropTargetRules.doDrop(dropAction,
				        _srcNode, _dropNode, tData, _tree);

				dtde.dropComplete(result);
			} else {
				dtde.dropComplete(false);
			}
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			dtde.dropComplete(false);

		} finally {
			if (cursor != null) {
				_tree.setCursor(cursor);
			}
		}

	}

	private boolean isDragOk(DropTargetDragEvent dtde) {

		_dropNode = _tree.getNode(dtde.getLocation());

		if (_dropNode == null) {
			dtde.rejectDrag();
			return false;
		}

		if (!_dropNode.hasUpdateAuthority() || !_tree.hasValidProject() || !_transferTypeOk) {
			dtde.rejectDrag();
			return false;
		}

		int dropAction = dtde.getDropAction();

		if (!DndDropTargetRules.isDropOk(_srcNode, _dropNode, _tree)) {
			dtde.rejectDrag();
			return false;
		}
		dtde.acceptDrag(dropAction);

		dropAction = DnDConstants.ACTION_COPY;
		return true;
	}

	private void checkTransferType(DropTargetDragEvent dtde) {

		CscTreeNode destNode = _tree.getNode(dtde.getLocation());
		String sourceNodeID = "", sourceTableID = "";

		if (destNode != null) {
			String flavor_present = "";
			String flavor_passed = DndDragSourceRules.getDataFlavor(
			        destNode.getType()).getParameter("node-type");
			// DataFlavor f[] = DndDropTargetRules.getValidFlavors(destNode
			// .getType());
			DataFlavor[] listDflavors = dtde.getCurrentDataFlavors();

			for (DataFlavor listDflavor : listDflavors) {
				flavor_present = listDflavor.getParameter("node-type");
				sourceNodeID = listDflavor.getParameter("node-id");
				sourceTableID = listDflavor.getParameter("tbl-id");
			}

			// if ( _flavor.equals( flavor ) )
			{
				if (flavor_passed.trim().equals("display")
				        || flavor_passed.trim().equals("package")
				        || flavor_passed.trim().equals("project")
				        || flavor_passed.trim().equals("table")) {
					_transferTypeOk = false;

				} else if (flavor_passed.trim().equals("annuity-folder")) {
					if (flavor_present.trim().equals("plan")
					        || flavor_present.trim().equals("rider")) {
						_transferTypeOk = true;
					} else {
						_transferTypeOk = false;
					}
				} else if (flavor_passed.trim().equals("universal-life-folder")) {
					if (flavor_present.trim().equals("plan")
					        || flavor_present.trim().equals("rider")) {

						_transferTypeOk = true;
					} else {
						_transferTypeOk = false;
					}
				} else if (flavor_passed.trim().equals("traditional-folder")) {
					if (flavor_present.trim().equals("plan")
					        || flavor_present.trim().equals("rider")) {
						_transferTypeOk = true;
					} else {
						_transferTypeOk = false;
					}
				} else if (flavor_passed.trim().equals("common-table-folder")) {
					if (flavor_present.trim().equals("common-table")
					        || flavor_present.trim().equals("common-folder")
					        || flavor_present.trim().equals("subset-group")) {
						_transferTypeOk = true;
					} else {
						_transferTypeOk = false;
					}
				} else if (flavor_passed.trim().equals("common-folder")) {
					if (flavor_present.trim().equals("common-table")) {
						_transferTypeOk = true;
					} else {
						_transferTypeOk = false;
					}
				} else if (flavor_passed.trim().equals("plan-folder")) {
					if (flavor_present.trim().equals("plan")) {
						_transferTypeOk = true;
					} else {
						// return ("Only plan is a elgible drop on
						// plan-folder");
						_transferTypeOk = false;
					}
				} else if (flavor_passed.trim().equals("rider-folder")) {
					if (flavor_present.trim().equals("rider")) {
						// return _selection;
						_transferTypeOk = true;
					} else {
						// return ("Only rider is a elgible drop on
						// rider-folder");
						_transferTypeOk = false;
					}
				} else if (flavor_passed.trim().equals("plan")) {
					if (flavor_present.trim().equals("table-subset")||
							flavor_present.trim().equals("orphan-node") ||
							flavor_present.trim().equals("pointed-by-orphan")) {
						// return _selection;
						_transferTypeOk = true;
					} else {
						_transferTypeOk = false;
					}
				} else if (flavor_passed.trim().equals("rider")) {
					if (flavor_present.trim().equals("table-subset")||
							flavor_present.trim().equals("orphan-node") ||
							flavor_present.trim().equals("pointed-by-orphan")) {
						// return _selection;
						_transferTypeOk = true;
					} else {
						// return ("Only table-subset is a elgible drop on
						// rider");
						_transferTypeOk = false;
					}
				} else if (flavor_passed.trim().equals("payout-plan")) { // WMA
					// TT
					// SPR#2
					if (flavor_present.trim().equals("table-subset")||
							flavor_present.trim().equals("orphan-node") ||
							flavor_present.trim().equals("pointed-by-orphan")) {
						// return _selection;
						_transferTypeOk = true;
					} else {
						// return ("Only table-subset is a elgible drop on
						// rider");
						_transferTypeOk = false;
					}
				} else if (flavor_passed.trim().equals("common-table")) {
					if (flavor_present.trim().equals("common-table")) {
						// //return _selection;
						// _transferTypeOk = true;
						// }
						// else
						// {
						_transferTypeOk = false;
						// return ("Only common-table is a elgible drop on
						// common-table");
					}
				} else if (flavor_passed.trim().equals("table-subset")) {
					if (flavor_present.trim().equals("table-subset")||
							flavor_present.trim().equals("orphan-node") ||
							flavor_present.trim().equals("pointed-by-orphan")) {
						// return _selection;
						_transferTypeOk = true;
					} else {
						// return ("Only table-subset is a elgible drop on
						// table-subset");
						_transferTypeOk = false;

					}
				} else if (flavor_passed.trim().equals("subset-group")) {
					if (flavor_present.trim().equals("table-subset")||
							flavor_present.trim().equals("orphan-node") ||
							flavor_present.trim().equals("pointed-by-orphan")) {
						_transferTypeOk = true;
					} else {
						_transferTypeOk = false;
					}
				} else if (flavor_passed.trim().equals("company")) {
					if (flavor_present.trim().equals("plan")
					        || flavor_present.trim().equals("rider")
					        || flavor_present.trim().equals("payout-plan") // WMA
					        // TT
					        // SPR#2
					        || flavor_present.trim().equals("common-table")
					        || flavor_present.trim().equals("common-folder")
					       ) {
						// return _selection;
						_transferTypeOk = true;
					} else {
						// return ("Only table-subset is a elgible drop on
						// table-subset");
						_transferTypeOk = false;

					}
				} else if (flavor_passed.trim().equals("pdf-plan-folder")) {
					if (flavor_present.trim().equals("plan")) {
						_transferTypeOk = true;
					} else {
						_transferTypeOk = false;
					}
				} else if (flavor_passed.trim().equals("payout-plan-folder")) { // WMA
					// TT
					// SPR#2
					if (flavor_present.trim().equals("payout-plan")) {
						_transferTypeOk = true;
					} else {
						// return ("Only payout plan is a elgible drop on payout
						// plan-folder");
						_transferTypeOk = false;
					}
				}

			}
			boolean isSubsetDrop = flavor_present.trim().equals("table-subset")	
			|| flavor_present.trim().equals("orphan-node") 
			|| flavor_present.trim().equals("pointed-by-orphan");

			if (_transferTypeOk){
				if (isSubsetDrop){
					Set<String> set = getValidDrops(sourceTableID, destNode.getProductPrefix(), destNode.getPlanType());
					if (set.contains(destNode.getNodeId().trim()))
							_transferTypeOk = true;
					else
					 	_transferTypeOk = false;
				}
			} else {
				_transferTypeOk = false;
			}

		}
	}

//	private void validateNodeId(CscTreeNode destNode, String sourceNodeId,
//	        String sourceTableId, String flavor_present) {
//
////		if (sourceNodeId.trim().equals(destNode.getNodeId())  || sourceTableId.trim().equals(destNode.getTableId())) {
////			// replace
////			_transferTypeOk = true;
////			return;
////		} 
//		
//		boolean isSubsetDrop = flavor_present.trim().equals("table-subset")	
//								|| flavor_present.trim().equals("orphan-node") 
//								|| flavor_present.trim().equals("pointed-by-orphan");
//		if (isSubsetDrop) 
//		{	
//			Set set = getValidDrops(sourceTableId, destNode.getProductPrefix(), destNode.getPlanType());
//			if (set.contains(destNode.getNodeId().trim()))
//					_transferTypeOk = true;
//			else
//			 	_transferTypeOk = false;
//			
//			
//			System.out.println(_transferTypeOk);
////			if (sourceNodeId.equals("99999") && TreeData.isValidDropForOrphansNodes(_tree.getSchema(),
////			 				_srcNode.getProductPrefix(),destNode.getNodeId(),sourceTableId)){
////				_transferTypeOk = true;
////				return;
////			 }
////						 	
////			 if (getValidDrop(sourceNodeId.trim()).equals(destNode.getNodeId()))
////			 	_transferTypeOk = true;
////			 else
////			 	_transferTypeOk = false;
//			
//			
//		}else 
//		{
//			_transferTypeOk = true;
//		} 
//	}
	
	

	// WMABASEIXI-160 - make method public static
	public static Set<String> getValidDrops(String tableId,String productPrefix, String planType) {

		Set<String> set = new HashSet<String>();

		// ENH962 - get structure node by product prefix and plan type
	//	List<StructureNode> nodes = ProductWizardApplet.getStructureNodes(productPrefix, planType);
		List<StructureNode> nodes = ProductWizardApplet.getStructureNodes(productPrefix, planType);
		for ( StructureNode strNode : nodes ) {
			if ( strNode.getTableId().equals(tableId) )	{
				set.add(strNode.getValidDrop());
			}
		}
		
		return set;
	}

	public void paste(Clipboard clipboard) {

		TreePath path = _tree.getSelectionPath();
		// Vector dataVector = null;
		CscTreeNode dropNode = (CscTreeNode) path.getLastPathComponent();

		if (_tree.isLockSetOnNode()) {
			CscModalDialog.showError("This Frame is locked you can't do a paste operation.", "Paste");
			return;
		}

		if (dropNode != null) {
			try {
				// int dropNodeType = dropNode.getType();
				TreeData tData = (TreeData) clipboard.getContents(_tree);

				TreePath selection;

				DataFlavor[] listDflavors = tData.getTransferDataFlavors();
				String eSchema = "";

				for (DataFlavor listDflavor : listDflavors) {
					eSchema = listDflavor.getParameter("env-sch");
				}
				envSchema = eSchema;

				Object retFromTransfer = tData.getTransferData(new DataFlavor(
				        TreeData.createMimeType(String.valueOf(dropNode
				                .getTypeAsString()), dropNode.getDisplay(),
				                dropNode.getTableVariance(), dropNode
				                        .getTableId(), String.valueOf(dropNode
				                        .getLevel()), dropNode.getNodeId(),
				                envSchema), TreeData
				                .createHumanPresentableName(String
				                        .valueOf(dropNode.getType()))));

				if (retFromTransfer instanceof TreePath) {
					selection = (TreePath) retFromTransfer;
					CscTreeNode sourceNode = (CscTreeNode) selection
					        .getLastPathComponent();

					switch (sourceNode.getType()) {

						case CscTreeNode.NODE_TABLE_SUBSET:
						case CscTreeNode.NODE_ORPHAN_TABLE_SUBSET:
						//case CscTreeNode.NODE_POINTED_BY_ORPHAN:
							// DndDropTargetRules.tableSubsetValidation(dropNode,sourceNode,parentNode,_tree);
							if (sourceNode != dropNode) {

								if (!DndDropTargetRules.isAuthorizedSubset(
								        dropNode, sourceNode, _tree)) {
									CscModalDialog.showInfo(" You do not have sufficient authority to update table "
									                + sourceNode.getTableId(), "SECURITY");
									return;
								}

								if (dropNode.getProductPrefix().trim().equals(
								        sourceNode.getProductPrefix().trim())) {
									DndDropTargetRules.tableSubsetValidation(
									        dropNode, sourceNode, parentNode,
									        _tree);
								} else {
									if (dropNode.getProductPrefix().trim()
									        .equals("P")
									        && sourceNode.getProductPrefix()
									                .trim().equals("N")) {
										DndDropTargetRules
										        .tableSubsetValidation(
										                dropNode, sourceNode,
										                parentNode, _tree);
									} else {
										String productType = "";
										// Integration SPR 1
										String sourceNodeProductPrefix = sourceNode
										        .getProductPrefix().trim();

										// End Integration SPR 1
										if (sourceNodeProductPrefix.equals("U")) {
											productType = "Universal";
										} else if (sourceNodeProductPrefix
										        .equals("A")) {
											productType = "Annuity";
										} else if (sourceNodeProductPrefix
										        .equals("T")) {
											productType = "Traditional";
										} else if (sourceNodeProductPrefix
										        .equals("N")) {
											productType = "PDF Plan";
										}
										// Integration SPR 1
										else if (sourceNodeProductPrefix
										        .equals("H"))
										// End Integration SPR 1
										{
											productType = "HCC Plan";
										}
										CscModalDialog.showInfo(productType + " node can be pasted only on a "
										                        + productType + " node type.", "Message");
									}
								}
							}

							break;
						case CscTreeNode.NODE_PLAN:
						case CscTreeNode.NODE_RIDER:
						case CscTreeNode.NODE_PAYOUT_PLAN: // WMA TT SPR#2
							if (((CscTreeNode) dropNode.getParent())
							        .getProductPrefix().trim().equals(
							                sourceNode.getProductPrefix()
							                        .trim())) {
								DndDropTargetRules.planValidation(dropNode,
								        sourceNode, parentNode, _tree);
							} else {
								if (dropNode.getProductPrefix().trim().equals(
								        "P")
								        && sourceNode.getProductPrefix().trim()
								                .equals("N")) {
									DndDropTargetRules.planValidation(dropNode,
									        sourceNode, parentNode, _tree);
								}
								// rpy start 08/01/2002 11:42:27 AM spr HCC 169
								// add
								// this
								else if (dropNode.getDisplay().trim().equals(
								        "Common Coverage")
								        // && ( destProdPrefix.equals("H") //
										// was C
								        && sourceNode.getProductPrefix().trim()
								                .equals("H")) {
									DndDropTargetRules.planValidation(dropNode,
									        sourceNode, parentNode, _tree);
								}
								// rpy end 08/01/2002 11:42:27 AM spr HCC 169
								// add
								// this
								else {
									String productType = "";

									if (sourceNode.getProductPrefix().trim()
									        .equals("U")) {
										productType = "Universal";
									} else if (sourceNode.getProductPrefix()
									        .trim().equals("A")) {
										productType = "Annuity";
									} else if (sourceNode.getProductPrefix()
									        .trim().equals("T")) {
										productType = "Traditional";

									} else if (sourceNode.getProductPrefix()
									        .trim().equals("N")) {
										productType = "PDF Plan";
									}
									// Integration SPR 1
									else if (sourceNode.getProductPrefix()
									        .trim().equals("H"))
									// End Integration SPR 1
									{
										productType = "HCC Plan";
									}

									CscModalDialog.showInfo(productType + " node can be pasted only on a "
									                        + productType + " node type.", "Message");
								}
							}
							break;
						case CscTreeNode.NODE_COMMON_TABLE:
						case CscTreeNode.NODE_COMMON_FOLDER:
							DndDropTargetRules.commontblValidation(dropNode,
							        sourceNode, parentNode, _tree);
							break;
						case CscTreeNode.NODE_COMPANY:
//							DndDropTargetRules.companyValidation(dropNode,
//							        sourceNode, parentNode, _tree);
							break;
					}

					if (! sourceNode.isOrphanTableSubset() ){ //&& !sourceNode.isPointedByOrphan()){
						Vector<ChangeNodeInfo> treeChanges = DndDropTargetRules.getEnvFrame(_tree).get_changeRecordVector();
						if (treeChanges!=null && treeChanges.size()>0){
							(_tree.getCscTreeInterface()).enableSaveButton(true);
							_tree.setDirtyTree(true);
						}
					}

				} else if (retFromTransfer instanceof String) {
					CscModalDialog.showInfo(retFromTransfer.toString(), "Paste");
				}
			} catch (Exception e) {
				_log.error(e.getMessage(), e);
			}

		}

		// _tree.getAppletParent().getCurrentFrame().printRecordVector();

	}

	/**
	 * Method delete
	 * 
	 * @param delNode
	 */

	public void delete(CscTreeNode delNode) {

		_tree.setLockOnNode(false);
		CscTreeNode parentNode = (CscTreeNode)delNode.getParent();
		boolean isDirectChildOfPlan = parentNode.isPlan() || parentNode.isRider() || parentNode.isPayoutPlan();
		if ( isDirectChildOfPlan ) 
		    DndDropTargetRules.traverseRecord(delNode, Constants.DELETE_NODE,_tree);
		((DefaultTreeModel) _tree.getModel()).removeNodeFromParent(delNode);
		(_tree.getCscTreeInterface()).enableSaveButton(true);
		_tree.setDirtyTree(true);
	}
}
