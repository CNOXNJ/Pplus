package com.csc.fsg.life.xg.ui.mapper;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.SystemColor;
import java.awt.dnd.DnDConstants;
import java.awt.dnd.DragGestureEvent;
import java.awt.dnd.DragSource;
import java.awt.dnd.DragSourceDragEvent;
import java.awt.dnd.DragSourceDropEvent;
import java.awt.dnd.DragSourceListener;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.util.List;

import javax.swing.Icon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;
import javax.swing.ToolTipManager;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.tree.TreePath;

import com.csc.fsg.life.xg.dbtable.XGMap;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.clientutils.TransferableData;
import com.csc.fsg.life.xg.ui.xgtree.XGDragTree;
import com.csc.fsg.life.xg.ui.xgtree.XGMapTreeMenuListener;
import com.csc.fsg.life.xg.ui.xgtree.XGRemapTreeMenuListener;
import com.csc.fsg.life.xg.ui.xgtree.XGTreeCellRenderer;
import com.csc.fsg.life.xg.ui.xgtree.XGTreeMenuListener;

public class XGSrcTree extends XGDragTree {

	private static final long serialVersionUID = 7933437088953330275L;
	private JPopupMenu rightClickPop;
    private XGTreeMenuListener popupMenuListener;

    private XGTreeCellRenderer renderer;
    private XGTreeNode dragNodeRef;

    long startTime;
    TransferableData trans;
	private boolean dragEnabled = true;

    public XGSrcTree(XGTreeModel dtm, DNDFrame parentFrame) {
        super(dtm);
        this.parentFrame = parentFrame;
        dragSource = new DragSource();
        dragSource.createDefaultDragGestureRecognizer(
            this,
            DnDConstants.ACTION_COPY_OR_MOVE,
            this);
        setAutoscrolls(true);

        renderer = new XGTreeCellRenderer();
        setCellRenderer(renderer);

        ToolTipManager.sharedInstance().registerComponent(this);

        rightClickPop = buildTreePopupMenu();
        add(rightClickPop);
        trans = new TransferableData();
    }

    protected Cursor getDragCursor(DragGestureEvent event) {
        if (event.getDragAction() == DnDConstants.ACTION_MOVE)
            return DragSource.DefaultMoveDrop;

        if (event.getDragAction() == DnDConstants.ACTION_COPY_OR_MOVE)
            return DragSource.DefaultCopyDrop;
        return Cursor.getPredefinedCursor(Cursor.DEFAULT_CURSOR);
    }

    private void checkPopup(MouseEvent e) {
		TreePath pathForLocation = getPathForLocation(e.getX(), e.getY());
		if(pathForLocation == null ) return;

        TreePath path = getSelectionPath();
        if ((path != null) && e.isPopupTrigger()) {

            rightClickPop.show(this, e.getX(), e.getY());
        }
    }

    private JPopupMenu buildTreePopupMenu() {
        JPopupMenu m = new JPopupMenu();

        if (parentFrame.isUsingMap())
            popupMenuListener = new XGMapTreeMenuListener(this, parentFrame);
        else
            popupMenuListener = new XGRemapTreeMenuListener(this, parentFrame);

        m.addPopupMenuListener(popupMenuListener);
        return m;

    }
    public void setDraggable(boolean draggable){
    	this.dragEnabled = draggable;
    }
    public void dragGestureRecognized(DragGestureEvent e) {

    	if( !dragEnabled ) {
            JOptionPane.showInternalMessageDialog(parentFrame,"Change the \"View\" mode to \"All Elements\" to enable Drag-n-Drop");
    		
    		return;
    	}
        XGMap xgmap = parentFrame.getMapManager().getMap();

        if (xgmap.getLockStatus().equals(XGMap.RO_LOCK) || xgmap.getLockStatus().equals(XGMap.RO_GLOBAL_LOCK))
        {
            JOptionPane.showInternalMessageDialog(parentFrame,"Drag-n-Drop disabled in Read-Only mode.");
            return;
        }

        TreePath path = getSelectionPath();
        if (path == null) {
            return;
        }

        dragNodeRef = (XGTreeNode) path.getLastPathComponent();

        if (!dragNodeRef.isDraggable())
            return;

        parentFrame.setDNodeUserObject(dragNodeRef.getUserObject());

        parentFrame.setDraggedLabel(dragNodeRef.toString());
        parentFrame.setDraggedPath(new TreePath(dragNodeRef.getPath()));

        //  trans.setData(dragNodeRef);

        e.startDrag(null, getDragImage(path, e), new Point(5, 5), trans, this);
        //e.startDrag(null, trans, this);
    }

    public void dragDropEnd(DragSourceDropEvent e) {
        if (e.getDropSuccess()) {
            dragNodeRef.setDragged(true);
            dragNodeRef.incrementDragCount();
            ((XGTreeModel) getModel()).nodeChanged(dragNodeRef);
            ((XGTreeModel) getModel()).reload(dragNodeRef);

            // For remapping, update the count after a successful drag n drop.
            parentFrame.updateRemappingCount();

            this.revalidate();
        } else {
            JOptionPane.showInternalMessageDialog(parentFrame, "Drop rejected");
        }
    }

    private BufferedImage getDragImage(TreePath path, DragGestureEvent e) {
        Point ptOffset = new Point();
        BufferedImage imgGhost = null;

        Point ptDragOrigin = e.getDragOrigin();
        Rectangle raPath = getPathBounds(path);
        ptOffset.setLocation(
            ptDragOrigin.x - raPath.x,
            ptDragOrigin.y - raPath.y);

        JLabel lbl =
            (JLabel) getCellRenderer().getTreeCellRendererComponent(
                this,
                path.getLastPathComponent(),
                false,
                false,
                false,
                0,
                false);

        lbl.setSize((int) raPath.getWidth(), (int) raPath.getHeight());
        imgGhost =
            new BufferedImage(
                (int) raPath.getWidth(),
                (int) raPath.getHeight(),
                BufferedImage.TYPE_INT_ARGB_PRE);

        Graphics2D g2 = imgGhost.createGraphics();

        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC, 0.5f));
        lbl.paint(g2);

        Icon icon = lbl.getIcon();
        int nStartOfText =
            (icon == null) ? 0 : icon.getIconWidth() + lbl.getIconTextGap();
        g2.setComposite(
            AlphaComposite.getInstance(AlphaComposite.DST_OVER, 0.5f));
        g2.setPaint(
            new GradientPaint(
                nStartOfText,
                0,
                SystemColor.controlShadow,
                getWidth(),
                0,
                new Color(255, 255, 255, 0)));
        g2.fillRect(nStartOfText, 0, getWidth(), imgGhost.getHeight());

        g2.dispose();

        if (imgGhost != null)
            parentFrame.setDragImage(imgGhost, ptOffset);

        return imgGhost;
    }

    public void valueChanged(TreeSelectionEvent event) {
    	super.valueChanged(event);
    	if( !parentFrame.isUsingMap() ){
    		showPossibleMatch();
    	}
    }

    private void showPossibleMatch() {
		TreePath path = getSelectionPath();
		if (path == null) return;
		
		XGTreeNode selectedNode = (XGTreeNode) path.getLastPathComponent();
		List<XGTreeNode> possibleMatches = selectedNode.getPossibleMatches();
		if (possibleMatches != null && possibleMatches.size() == 1) {
			XGTreeNode match = possibleMatches.get(0);
			TreePath matchPath = new TreePath(match.getPath());
			parentFrame.getTargetTree().scrollPathToVisible(matchPath);
			parentFrame.getTargetTree().setSelectionPath(matchPath);
		}
	}

	/**
     * @see DragSourceListener#dragEnter(DragSourceDragEvent)
     */
    public void dragEnter(DragSourceDragEvent arg0) {
    }

    public void mouseClicked(MouseEvent e) {
        checkPopup(e);
    }

    public void mousePressed(MouseEvent e) {
        super.mousePressed(e);
        checkPopup(e);
    }

    public void mouseReleased(MouseEvent e) {
        checkPopup(e);
    }

	/**
	 * @return the dragEnabled
	 */
	public boolean isDragEnabled() {
		return dragEnabled;
	}

}
