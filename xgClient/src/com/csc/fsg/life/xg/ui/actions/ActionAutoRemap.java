package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.TreePath;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.MapElement;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.treenodes.schema.ValueMutableTreeNode;
import com.csc.fsg.life.xg.ui.clientutils.ProgressBarFrame;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.mapper.XGSrcTree;
import com.csc.fsg.life.xg.ui.mapper.XGTrgTree;
import com.csc.fsg.life.xg.ui.remapper.RemapHelper;

public class ActionAutoRemap extends AbstractAction {

	private static final long serialVersionUID = 3932734018931885483L;
	private DNDFrame parentFrame;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	
	public ActionAutoRemap(String s, DNDFrame parentFrame) {
		super(s);
		this.parentFrame = parentFrame;
	}

	/**
	 **/
	public void actionPerformed(ActionEvent arg0) {
		String actionCommand = arg0.getActionCommand();
		if( actionCommand.equals("Auto") ){
			processAutoMappingsInThread();
		}
//			else{
//				removeAutoMappings();
//			}
	}

	private void processAutoMappingsInThread() {
		Thread backgroundThread = new Thread() {
			public void run() {
				ProgressBarFrame progressBarFrame = new ProgressBarFrame(parentFrame,"Auto Re-Map in progress");
				progressBarFrame.showProgress(true);
				try {
					processAutoMappings();
				} finally {
					progressBarFrame.dispose();
				}
			}
		};
		backgroundThread.start();
	}

	private void removeAutoMappings() {
//		 TODO Auto-generated method stub
//		JOptionPane.showInternalMessageDialog(parentFrame, "For UNDO, choose a node on the target tree and select\nRemove Ramppings menu on the Right-Click");
		XGTreeNode root = (XGTreeNode) parentFrame.getTargetTree().getModel().getRoot();
		XGTreeNode realRoot = (XGTreeNode) root.getChildAt(0);
		ActionRemoveRemappings action = new ActionRemoveRemappings("Remove Remapping(s)",realRoot,parentFrame);
		action.processAction();
	}

	private void processAutoMappings() {
		XGSrcTree sourceTree = parentFrame.getSourceTree();
		XGTreeNode srcRoot = (XGTreeNode) sourceTree.getModel().getRoot();
		XGTreeNode realRoot = (XGTreeNode) srcRoot.getChildAt(0);
		if (realRoot == null)
			return;
		XGTreeModel realModel = (XGTreeModel) realRoot.getModel();
		if (realModel == null)
			return;

		List<XGTreeNode> failedNodes = new ArrayList<XGTreeNode>();
		Enumeration nodeEnumeration = realRoot.breadthFirstEnumeration();
		while (nodeEnumeration.hasMoreElements()) {
			XGTreeNode childNode = (XGTreeNode) nodeEnumeration.nextElement();
			if (childNode.getUsedInMap() && childNode.getConflict() == XGTreeNode.PATH_CONFLICT) {
				if (!childNode.isDragged())
					autoMap(childNode, failedNodes);
			}
		}

		// For remapping, update the ocunt after a successful drag n drop.
		parentFrame.updateRemappingCount();
		parentFrame.getSourceTree().revalidate();

		if (!failedNodes.isEmpty()) {
			ActionLocateTarget.displayMatches(null,parentFrame,failedNodes);
		}
	}

	private void autoMap(XGTreeNode childNode, List<XGTreeNode> failedNodes) {

		List<XGTreeNode> possibleMatches = childNode.getPossibleMatches();
		if (possibleMatches != null && !possibleMatches.isEmpty()) {
			if (possibleMatches.size() > 1) {
				failedNodes.add(childNode);
				return;
			}
			XGTreeNode xgTreeNode = possibleMatches.get(0);
			String completePath = RemapHelper.getFullPathWithOccurs(xgTreeNode);
			XGTrgTree targetTree = parentFrame.getTargetTree();
			XGTreeModel targetModel = (XGTreeModel) targetTree.getModel();
			if (completePath.startsWith(Constants.TARGET_TREE_ROOT)) {
				XGTreeNode realRoot = (XGTreeNode) ((XGTreeNode) targetModel.getRoot()).getChildAt(0);
				if (realRoot == null)
					return;
				XGTreeModel realModel = (XGTreeModel) realRoot.getModel();
				if (realModel == null)
					return;

				String fixedPath = MapElement.fixupPath(completePath, false);
				// TRY WITH OCCURS... normal mappings (occurs indicator is
				// important)
				TreePath treePath = RemapHelper.getTreePath(realModel, fixedPath, true);
				if (treePath == null) {
					// NOW TRY WITH-OUT OCCURS...for fields used in
					// rules/funcs/primary
					treePath = RemapHelper.getTreePath(realModel, fixedPath, false);
					if (treePath == null) {
						// FOR INCONSISTENT OCCURANCE INDICATORS ON SCHEMA NODES
						// FOR EXAMPLE, SOME HODLING/OLIFEEXTENSION ELEMNTS HAVE
						// OCCURANCE INDICATORS AND SOME DOESN'T.

						if ((realRoot.getRoot() instanceof ValueMutableTreeNode)) {
							// NOW TRY WITH-OUT OCCURS ON SOURCE PATH TOO
							fixedPath = MapElement.fixupPath(fixedPath, true);
							treePath = RemapHelper.getTreePath(realModel, fixedPath, false);
						}
					}
				}
				// FINAL CHECK
				if (treePath == null) {
					// JOptionPane.showMessageDialog(parentFrame,
					// "Auto:Path not found "+completePath);
					log.info("Auto:Path not found " + completePath);
					return;
				}
				XGTreeNode trgNode = (XGTreeNode) treePath.getLastPathComponent();
				if (trgNode == null) {
					JOptionPane.showMessageDialog(parentFrame, "Auto Map Failed");
					return;
				}
				// ALL CHECKS DONE. PERFORM AUTO DRAG-N-DROP
				XGTreeNode draggedNDroppedNode = new XGTreeNode(childNode.toString()) {
					private static final long serialVersionUID = 4787639764622228285L;
					private String displayStr = userObject.toString();

					@Override
					public String toString() {
						return displayStr;
					}

				};
				TreePath childNodeTreePath = new TreePath(childNode.getPath());
				draggedNDroppedNode.setOldParentPath(childNodeTreePath);
				parentFrame.setDraggedPath(childNodeTreePath);
				targetTree.dropNode(trgNode, draggedNDroppedNode);

				childNode.setDragged(true);
				childNode.incrementDragCount();

				((XGTreeModel) parentFrame.getSourceTree().getModel()).nodeChanged(childNode);
				parentFrame.getSourceTree().scrollPathToVisible(childNodeTreePath);
				parentFrame.getSourceTree().setSelectionPath(childNodeTreePath);
			}
		}
	}
}
