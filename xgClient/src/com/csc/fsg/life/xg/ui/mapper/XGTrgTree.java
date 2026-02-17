/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.ui.mapper;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.dnd.Autoscroll;
import java.awt.dnd.DragSource;
import java.awt.dnd.DropTarget;
import java.awt.dnd.DropTargetDragEvent;
import java.awt.dnd.DropTargetDropEvent;
import java.awt.dnd.DropTargetEvent;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Set;

import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;
import javax.swing.ToolTipManager;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.tree.TreePath;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.dbtable.MapElement;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.ITreeNode;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.clientutils.ArrowImage;
import com.csc.fsg.life.xg.ui.xgtree.XGDropTree;
import com.csc.fsg.life.xg.ui.xgtree.XGMapTreeMenuListener;
import com.csc.fsg.life.xg.ui.xgtree.XGRemapTreeMenuListener;
import com.csc.fsg.life.xg.ui.xgtree.XGTreeCellRenderer;
import com.csc.fsg.life.xg.ui.xgtree.XGTreeMenuListener;

public class XGTrgTree extends XGDropTree implements Autoscroll {

	private static final long serialVersionUID = -4388920284624188730L;
	private BufferedImage imgGhost;
	private JPopupMenu rightClickPop;
	private XGTreeMenuListener popupMenuListener;

	private Point ptOffset;
	private TreePath pathLast = null;
	private Rectangle2D raCueLine = new Rectangle2D.Float();
	private Rectangle2D raGhost = new Rectangle2D.Float();
	private Color colorCueLine = Color.darkGray;
	private Point ptLast = new Point();
	private javax.swing.Timer timerHover;
	private int nLeftRight = 0;
	private BufferedImage imgRight =
		new ArrowImage(15, 15, ArrowImage.ARROW_RIGHT);
	private BufferedImage imgLeft =
		new ArrowImage(15, 15, ArrowImage.ARROW_LEFT);
	private static final int AUTOSCROLL_MARGIN = 12;
	private XGTreeModel rModel;

	public XGTrgTree(XGTreeModel dtm, DNDFrame parentFrame) {

		super(dtm);
		this.parentFrame = parentFrame;
		dropTarget = new DropTarget(this, this);
		setAutoscrolls(true);
		ToolTipManager.sharedInstance().registerComponent(this);
		setCellRenderer(new XGTreeCellRenderer());

		rightClickPop = buildPopupMenu();
		add(rightClickPop);
		initTimer();
	}

	public void dragEnter(DropTargetDragEvent e) {
		//	startTime = System.currentTimeMillis();
		//System.out.println("Enter into Target Area at "+System.currentTimeMillis());
		e.acceptDrag(e.getDropAction());
	}

	public void dragExit(DropTargetEvent e) {
		//	System.out.println("Exit Target Area at "+(System.currentTimeMillis()));

		if (!DragSource.isDragImageSupported())
			repaint(raGhost.getBounds());
	}

	public void dragOver(DropTargetDragEvent e) {

		//System.out.println("In Drag Over at "+System.currentTimeMillis());
		Point pt = e.getLocation();
		if (pt.equals(ptLast))
			return;

		int nDeltaLeftRight = pt.x - ptLast.x;

		if ((nLeftRight > 0 && nDeltaLeftRight < 0)
			|| (nLeftRight < 0 && nDeltaLeftRight > 0))
			nLeftRight = 0;

		nLeftRight += nDeltaLeftRight;

		ptLast = pt;

		Graphics2D g2 = (Graphics2D) getGraphics();

		if (!DragSource.isDragImageSupported()) {
			paintImmediately(raGhost.getBounds());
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
			paintImmediately(raCueLine.getBounds());

		TreePath path = getClosestPathForLocation(pt.x, pt.y);
		if (!(path == pathLast)) {
			nLeftRight = 0;
			pathLast = path;
			timerHover.restart();
		}

		Rectangle raPath = getPathBounds(path);
		raCueLine.setRect(
			0,
			raPath.y + (int) raPath.getHeight(),
			getWidth(),
			2);
		g2.setColor(colorCueLine);
		g2.fill(raCueLine);

		if (nLeftRight > 20) {
			g2.drawImage(
				imgRight,
				AffineTransform.getTranslateInstance(
					pt.x - ptOffset.x,
					pt.y - ptOffset.y),
				null);
		} else if (nLeftRight < -20) {
			g2.drawImage(
				imgLeft,
				AffineTransform.getTranslateInstance(
					pt.x - ptOffset.x,
					pt.y - ptOffset.y),
				null);
		} 

		raGhost = raGhost.createUnion(raCueLine);
	}

	public void dropActionChanged(DropTargetDragEvent e) {
		e.acceptDrag(e.getDropAction());
	}

	public void drop(DropTargetDropEvent e) {
		timerHover.stop();

		Point location = e.getLocation();
		TreePath path = getClosestPathForLocation(location.x, location.y);

		if (path == null) {
			e.rejectDrop();
			updateUI();
			return;
		}

		XGTreeNode droppedNode = (XGTreeNode) path.getLastPathComponent();

		XGTreeNode draggedSourceNode = (XGTreeNode) parentFrame.getDraggedPath().getLastPathComponent();
		
		if (!validateDrop(draggedSourceNode, droppedNode)) {
			e.rejectDrop();
			updateUI();
			return;
		}

		XGTreeNode draggedNDroppedNode = new XGTreeNode(parentFrame.getDraggedLabel()){

			private static final long serialVersionUID = 4787639764622228285L;
			private String displayStr = userObject.toString();

			@Override
			public String toString() {
				return displayStr;
			}
			
		};
		Object userObject = parentFrame.getDNodeUserObject();
		if (userObject != null){
			draggedNDroppedNode.setUserObject(userObject);
		}

		boolean isDropped = false;

		if (!((ITreeNode) droppedNode).isDroppable()) {
			for (int x = 0; x < droppedNode.getChildCount(); x++) {
				if (((XGTreeNode) droppedNode.getChildAt(x)).isDraggedNDropped()){
					// TRUE IMPLIES THAT THE TARGET IS REALLy DROP-ABLE
					// DROP AND BREAK
					isDropped = dropNode(droppedNode, draggedNDroppedNode);
					break;
				}
			}
		} else {
			isDropped = dropNode(droppedNode, draggedNDroppedNode);
		}
		
		if (!isDropped) {
			e.rejectDrop();
			updateUI();
			return;
		} 
		e.acceptDrop(e.getDropAction());
		e.getDropTargetContext().dropComplete(true);
	}

	private boolean validateDrop(XGTreeNode draggedSourceNode, XGTreeNode droppedNode){
		if(draggedSourceNode.getConflict() != XGTreeNode.NO_CONFLICT){
			boolean srcNodeLeaf = draggedSourceNode.isLeaf();
			boolean trgNodeLeaf = droppedNode.isLeaf();
			if( droppedNode.isDropped()){
				JOptionPane.showMessageDialog(parentFrame, "Chosen target node is already mapped to a differnt source node");
				return false;
			}
			if( (srcNodeLeaf && (!trgNodeLeaf)) ||
					(!srcNodeLeaf && trgNodeLeaf) ){
				JOptionPane.showMessageDialog(parentFrame, "Only Leaf/Leaf and Group/Group Drag-n-Drop is Allowed");
				return false;
			}
//			if( !checkOccursMapping(draggedSourceNode,droppedNode) ){
//				int srcMaxOccursValue = draggedSourceNode.getMaxOccursValue();
//				String srcOccrs = (srcMaxOccursValue == Constants.MAX_OCCURS_UNBOUNDED) ? "UNBOUNDED" : ""+srcMaxOccursValue;
//				String errMsg = "Target node's MaxOccurs value is less than that of the Source node.\n" +
//						""+droppedNode.getMaxOccursValue()+" < "+srcOccrs;
//				
//				JOptionPane.showMessageDialog(parentFrame, errMsg,"Drag-and-drop Error", JOptionPane.ERROR_MESSAGE);
//				return;
//			}
		}
		
		if (droppedNode.isFunctionApplied()	|| droppedNode.isDraggedNDropped()) {
			return false;
		}
		return true;
	}
	private boolean checkOccursMapping(XGTreeNode sourceTreeNode,
			XGTreeNode targetTreeNode) {
		if( targetTreeNode.getMaxOccursValue() == Constants.MAX_OCCURS_UNBOUNDED )
			return true;
		if( (sourceTreeNode.getMaxOccursValue() <= targetTreeNode.getMaxOccursValue() ) &&
				( targetTreeNode.getMaxOccursValue() == Constants.MAX_OCCURS_UNBOUNDED ))
			return true;
		return false;		
	}

	private boolean isRootPath(TreePath path) {
		return isRootVisible() && getRowForPath(path) == 0;
	}

	public void setDragImage(BufferedImage image, Point pt) {
		imgGhost = image;
		ptOffset = pt;
	}

	public void autoscroll(Point pt) {

		int nRow = getRowForLocation(pt.x, pt.y);
		if (nRow < 0)
			return;

		Rectangle raOuter = getBounds();
		nRow = (pt.y + raOuter.y <= AUTOSCROLL_MARGIN)
        // Is row at top of screen?
                ? (nRow <= 0 ? 0 : nRow - 1) // Yes, scroll up one row
                : (nRow < getRowCount() - 1 ? nRow + 1 : nRow); // No, scroll down one row

		scrollRowToVisible(nRow);
	}

	public Insets getAutoscrollInsets() {
		Rectangle raOuter = getBounds();
		Rectangle raInner = getParent().getBounds();
		return new Insets(
			raInner.y - raOuter.y + AUTOSCROLL_MARGIN,
			raInner.x - raOuter.x + AUTOSCROLL_MARGIN,
			raOuter.height
				- raInner.height
				- raInner.y
				+ raOuter.y
				+ AUTOSCROLL_MARGIN,
			raOuter.width
				- raInner.width
				- raInner.x
				+ raOuter.x
				+ AUTOSCROLL_MARGIN);
	}

	private void initTimer() {
		colorCueLine = Color.darkGray;
		timerHover = new javax.swing.Timer(200, new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				nLeftRight = 0; // Reset left/right movement trend
				if (isRootPath(pathLast))
					return; // Do nothing if we are hovering over the root node
				if (isExpanded(pathLast))
					collapsePath(pathLast);
				else
					expandPath(pathLast);
			}
		});
		timerHover.setRepeats(false); // Set timer to one-shot mode
	}

	private JPopupMenu buildPopupMenu()
	{
		JPopupMenu m = new JPopupMenu();
		if (parentFrame.isUsingMap())
			popupMenuListener = new XGMapTreeMenuListener(this, parentFrame);
		else
			popupMenuListener = new XGRemapTreeMenuListener(this, parentFrame);
		m.addPopupMenuListener(popupMenuListener);
		return m;
	}

	public void mouseClicked(MouseEvent e) {
		checkPopup(e);
	}

	public void mousePressed(MouseEvent e) {
		super.mousePressed(e);
		showSourceNodes();
		checkPopup(e);
	}

	public void mouseReleased(MouseEvent e) {
		checkPopup(e);
	}

	private void showSourceNodes() {

		TreePath path = getSelectionPath();

		if (path != null) {
			XGTreeNode node = (XGTreeNode) path.getLastPathComponent();

			if (node.isDraggedNDropped() && (node.getOldParentPath() != null))
			{
				// Get the source node.
				XGTreeNode srcNode =
					(XGTreeNode)(node.getOldParentPath()).getLastPathComponent();
				TreePath treePath = new TreePath(srcNode.getPath());

				// Select and scroll to the source node.
				parentFrame.getSourceTree().scrollPathToVisible(treePath);
				parentFrame.getSourceTree().setSelectionPath(treePath);
			}
		}
	}

	private void checkPopup(MouseEvent e) {

		TreePath pathForLocation = getPathForLocation(e.getX(), e.getY());
		if(pathForLocation == null ) return;
		TreePath path = getSelectionPath();
		if ((path != null) && e.isPopupTrigger()) {

			rightClickPop.show(this, e.getX(), e.getY());

		}
	}

	public boolean dropNode(XGTreeNode droppedNode,
							 XGTreeNode draggedNDroppedNode)
	{
		boolean isDropped = false;

		TreePath currentPath = parentFrame.getDraggedPath();
		if (!isDuplicateDrop(droppedNode, currentPath))
		{
			XGTreeModel model = (XGTreeModel) getModel();
			model.insertNodeInto(draggedNDroppedNode, droppedNode, 0);
			droppedNode.setDropped(true);
			draggedNDroppedNode.setDraggedNdropped(true);
			draggedNDroppedNode.setOldParentPath(currentPath);
			expandPath(new TreePath(droppedNode.getPath()));
			model.nodeChanged(draggedNDroppedNode);
			isDropped = true;
			
			Set<MapElement> invalidMapElems = parentFrame.getMap().getInvalidMapElems();
			List<MapElement> tobeDeleted = new ArrayList<MapElement>();
			for (MapElement mapElement : invalidMapElems) {
				if( mapElement.getPathIndicator() != MapElement.MISSING_SOURCE_PATHS )
					continue;
				String completePath = droppedNode.getCompletePath(Constants.TREE_PATH_DELIMTER);
				if( completePath.endsWith(mapElement.getTargetPath())){
					tobeDeleted.add(mapElement);
				}
			}
			invalidMapElems.removeAll(tobeDeleted);
			
			// REMAP CHILD NODES
			if( !parentFrame.isUsingMap() )
				remapChildNodes(droppedNode,draggedNDroppedNode);
		}
		return isDropped;
	}

	private void remapChildNodes(XGTreeNode droppedNode,
			XGTreeNode draggedNDroppedNode) {

		XGTreeNode srcNode =
			(XGTreeNode)(draggedNDroppedNode.getOldParentPath()).getLastPathComponent();
		
		if( srcNode.isLeaf() ) return;		
		remapChildren(srcNode,droppedNode);
//		keepChildConflict((XGTreeNode) srcNode.getRoot());
	}

	private void remapChildren(XGTreeNode srcNode, XGTreeNode droppedNode) {
		
//		if( !checkOccursMapping(srcNode, droppedNode))
//			return;
		
		Enumeration children = srcNode.children();
		
		while (children.hasMoreElements()) {
			XGTreeNode srcChild = (XGTreeNode) children.nextElement();
			if( srcChild.isDragged()) continue;
//			if( childNode.isLeaf() ){
				if( (srcChild.getConflict() == XGTreeNode.PATH_CONFLICT)
								   && (srcChild.getUsedInMap())
								   && (srcChild.getRemoveRemapping() == false)){
					if( !droppedNode.isLeaf() && droppedNode.isDroppable() && !droppedNode.isDraggedNDropped() ){
						Enumeration trgChildren = droppedNode.children();
						while (trgChildren.hasMoreElements()) {
							XGTreeNode trgChild = (XGTreeNode) trgChildren.nextElement();
							if( trgChild.toString().equals(srcChild.toString()) ){
								if(srcChild.isLeaf() && !trgChild.isLeaf())
									continue;
								if( trgChild.isDraggedNDropped() )
									continue;
								XGTreeNode remapNode = new XGTreeNode(srcChild.toString());
	
								XGTreeModel model = (XGTreeModel) getModel();
								model.insertNodeInto(remapNode, trgChild, 0);
								trgChild.setDropped(true);
								remapNode.setDraggedNdropped(true);
								remapNode.setOldParentPath(new TreePath(srcChild.getPath()));
								expandPath(new TreePath(trgChild.getPath()));
								model.nodeChanged(remapNode);
								
								srcChild.setDragged(true);
								srcChild.incrementDragCount();
					            ((XGTreeModel) parentFrame.getSourceTree().getModel()).nodeChanged(srcChild);
					            ((XGTreeModel) parentFrame.getSourceTree().getModel()).reload(srcChild);

								parentFrame.updateRemappingCount();
								break;
							}						
						}
					}
				}
//			}
//			else{
				Enumeration trgChildren = droppedNode.children();
				while (trgChildren.hasMoreElements()) {
					XGTreeNode trgNode = (XGTreeNode) trgChildren.nextElement();
					if( trgNode.toString().equals(srcChild.toString())){
						if( !trgNode.isLeaf()){
							remapChildren(srcChild, trgNode);
						}
					}
				}				
//			}
		}
	}


	private boolean keepChildConflict(XGTreeNode srcNode){
		Enumeration children = srcNode.children();
		while (children.hasMoreElements()) {
			XGTreeNode child = (XGTreeNode) children.nextElement();
			if( keepChildConflict(child) ){
				srcNode.setConflict(XGTreeNode.CHILD_PATH_CONFLICT);
				return true;
			}
		}			
		if( srcNode.getConflict() == XGTreeNode.PATH_CONFLICT && 
				!(srcNode.isDraggedNDropped()) &&
				srcNode.getUsedInMap()){
			return true;
		}
		return false;
	}
	private boolean isDuplicateDrop(XGTreeNode droppedNode, TreePath currentPath) {
        boolean duplicateDrop = false;
        /* check if same node has already been dropped here */

        if (droppedNode.getChildCount() > 0) {
            XGTreeNode childNode = null;
            TreePath oldPath = null;
            Enumeration e = droppedNode.children();

            while (e.hasMoreElements()) {
                childNode = (XGTreeNode) e.nextElement();

                if (childNode.isAttribute())
                    continue;

                if (childNode.isAssignedValue())
                    continue;

                oldPath = childNode.getOldParentPath();
                if (oldPath == null)
                    continue;

                if (oldPath.toString().equals(currentPath.toString()))
                    duplicateDrop = true;
            }
        }

        return duplicateDrop;
    }

	public void valueChanged(TreeSelectionEvent event) {
		super.valueChanged(event);
		showSourceNodes();
	}

	public void setRootModel(XGTreeModel rModel) {
		this.rModel = rModel;
	}
	public XGTreeModel getRootModel() {
		return rModel;
	}
}
