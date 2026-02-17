/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

// shiva- included function for right click cut/copy/delete 05/12/2001
/*
 * $Log:
 * J:/PW/Devlopment/csc/fs/stp/pw/applet/tree/dnd/CscTreeDragSource.java-arc $
 * Rev 1.21 Oct 22 2001 12:04:14 CT0DJ20 Initial Load of SP1 from 08/08/01 to
 * 10/22/01 Rev 1.20 Sep 21 2001 12:12:26 sramam ACTION_COPY action restriction
 * removed Rev 1.19 Aug 22 2001 13:30:40 sramam ACTION_COPY enforced on drag
 * recog. Rev 1.18 Aug 17 2001 15:54:42 psantoro modified cleanup method Rev
 * 1.17 Aug 17 2001 15:45:22 psantoro added cleanup methods Rev 1.16 Jul 31 2001
 * 16:12:48 CT0DJ20 Product Wizard 1.0 Build 112 Rev 1.15 Jul 31 2001 15:12:04
 * sramam SOP removal Rev 1.14 Jun 21 2001 19:38:56 sramam COMMTBL_CLONE related
 * changes made Rev 1.13 Jun 15 2001 15:35:44 sramam Clone plan Rev 1.12 Jun 13
 * 2001 09:30:24 sramam cleanup Rev 1.11 Jun 01 2001 18:59:14 sramam tree dirty
 * flag related changes Rev 1.10 Jun 01 2001 09:00:36 sramam DnD new changes
 * keeping track Rev 1.9 May 31 2001 14:27:50 sramam disable DND feature Rev 1.8
 * May 31 2001 14:10:06 sramam dnd changes Rev 1.7 May 31 2001 14:06:54 sramam
 * dnd Changes Rev 1.6 May 31 2001 14:01:10 sramam dnd changes Rev 1.4 May 31
 * 2001 13:32:08 sramam No change. Rev 1.3 May 31 2001 13:24:52 sramam Dnd new
 * changes Rev 1.2 May 19 2001 19:59:18 sramam implemented business constraints
 * for dnd & cut-copy-paste-delete Rev 1.1 May 12 2001 20:03:40 sramam dnd &
 * cut-copy-paste related changes are made Rev 1.0 Mar 22 2001 14:57:24 psantoro
 * Initial revision.
 */

package com.csc.fsg.life.pw.client.tree.dnd;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.SystemColor;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.Transferable;
import java.awt.dnd.DragGestureEvent;
import java.awt.dnd.DragGestureListener;
import java.awt.dnd.DragGestureRecognizer;
import java.awt.dnd.DragSource;
import java.awt.dnd.DragSourceDragEvent;
import java.awt.dnd.DragSourceDropEvent;
import java.awt.dnd.DragSourceEvent;
import java.awt.dnd.DragSourceListener;
import java.awt.image.BufferedImage;

import javax.swing.Icon;
import javax.swing.JLabel;
import javax.swing.tree.TreePath;

import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.tree.CscTreeNode;
import com.csc.fsg.life.pw.client.tree.TreeData;
import com.csc.fsg.life.pw.client.util.CscModalDialog;

/**
 * Class CscTreeDragSource
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */
/* Modifications: ENH961 */

public final class CscTreeDragSource implements DragGestureListener,
		DragSourceListener {

	private CscTree _tree;

	private CscTreeNode _node;

	private DragSource _dragSource;

	private TreePath _selection;

	private DragGestureRecognizer _recognizer;

	private boolean isDnDToggle = true;

	/**
	 * Constructor CscTreeDragSource
	 * 
	 * @param tree
	 * @param actions
	 * @param enableDnD
	 */

	public CscTreeDragSource(CscTree tree, int actions, boolean enableDnD) {

		_tree = tree;
		_dragSource = DragSource.getDefaultDragSource();

		if (enableDnD) {
			_recognizer = _dragSource.createDefaultDragGestureRecognizer(_tree,
					actions, this);
		}
	}

	/**
	 * Method cleanup
	 */

	public void cleanup() {

		if (_recognizer != null) {
			_recognizer.removeDragGestureListener(this);
		}

		_tree = null;
		_dragSource = null;
		_selection = null;
		_node = null;
		_recognizer = null;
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
	 * Method setDnDToggle
	 * 
	 * @param toggleFlag
	 */

	public void setDnDToggle(boolean toggleFlag) {
		isDnDToggle = toggleFlag;
	}

	/**
	 * Method dragGestureRecognized
	 * 
	 * @param dge
	 */

	public void dragGestureRecognized(DragGestureEvent dge) {

		if (isDnDToggle && isDragOk(dge)) // && dge.getDragAction() ==
		// DnDConstants.ACTION_COPY
		{
			// _tree.setEditable( false );

			String envSchema = (DndDropTargetRules.getEnvFrame(_tree))
					.getSchema();

			Transferable data = new TreeData(_tree, _node.getTypeAsString(),
					_node.getDisplay(), _node.getTableVariance(), _node
							.getTableId(), String.valueOf(_node.getLevel()),
					_node.getNodeId(), envSchema, _selection);
//
//			dge.startDrag(null, data, this);
			
			TreePath path = _tree.getSelectionPath();
	        if (path == null) {
	            return;
	        }
	        dge.startDrag(null, getDragImage(path, dge), new Point(5, 5), data, this);
		}
	}
	
    private BufferedImage getDragImage(TreePath path, DragGestureEvent e) {
        Point ptOffset = new Point();
        BufferedImage imgGhost = null;

        Point ptDragOrigin = e.getDragOrigin();
        Rectangle raPath = _tree.getPathBounds(path);
        ptOffset.setLocation(
            -20,	// to right of cursor
            ptDragOrigin.y - raPath.y);

        /*
        JLabel lbl =
            (JLabel) _tree.getCellRenderer().getTreeCellRendererComponent(
                _tree,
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
		*/
        
        BufferedImage tmpImg = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB_PRE);
        Graphics2D tmpG2d = tmpImg.createGraphics();

        CscTreeNode node = (CscTreeNode) path.getLastPathComponent();
        String labelText = " " + node.toDragString() + " ";
        JLabel lbl = new JLabel(labelText);
        tmpG2d.setFont(lbl.getFont());
        FontMetrics metrics = tmpG2d.getFontMetrics();
        int height = metrics.getHeight() + 2;
        int width = metrics.stringWidth(labelText);
        lbl.setSize(width, height);
        
        imgGhost = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB_PRE);

        Graphics2D g2 = imgGhost.createGraphics();

        //g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC, 0.5f));
        lbl.paint(g2);

        Icon icon = lbl.getIcon();
        int nStartOfText =
            (icon == null) ? 0 : icon.getIconWidth() + lbl.getIconTextGap();
        g2.setComposite(
            AlphaComposite.getInstance(AlphaComposite.DST_OVER, 0.5f));
        /*
        g2.setPaint(
            new GradientPaint(
                nStartOfText,
                0,
                SystemColor.controlShadow,
                imgGhost.getWidth(),
                0,
                new Color(255, 255, 255, 0)));
        */
        g2.setPaint(Color.lightGray);
        g2.fillRect(nStartOfText, 0, imgGhost.getWidth(), imgGhost.getHeight());
        g2.dispose();
        if(imgGhost!=null)
        	CscTreeDropTarget.setDragImage(imgGhost, ptOffset);
        return imgGhost;
    }


	/**
	 * Method dragEnter
	 * 
	 * @param dsde
	 */

	public void dragEnter(DragSourceDragEvent dsde) {
	}

	/**
	 * Method dragOver
	 * 
	 * @param dsde
	 */

	public void dragOver(DragSourceDragEvent dsde) {
	}

	/**
	 * Method dropActionChanged
	 * 
	 * @param dsde
	 */

	public void dropActionChanged(DragSourceDragEvent dsde) {
	}

	/**
	 * Method dragExit
	 * 
	 * @param dse
	 */

	public void dragExit(DragSourceEvent dse) {
		// _tree.setEditable( true );
	}

	/**
	 * Method dragDropEnd
	 * 
	 * @param dsde
	 */

	public void dragDropEnd(DragSourceDropEvent dsde) {

		// boolean success = DndDragSourceRules.dropEnded(dsde.getDropSuccess(),
		// dsde.getDropAction(), _node, _tree);

		// if( success )
		// _tree.validate();
	}

	private boolean isDragOk(DragGestureEvent dge) {

		// enabling the drag even when no project name has been selected , but for
		// drop target project name is mandatory
		// if (_tree.isReadOnly()) {
		// return false;
		// }

		Point pt = dge.getDragOrigin();
		TreePath path = _tree.getPathForLocation(pt.x, pt.y);

		if ((path != null) && _tree.isPathSelected(path)) {
			_node = (CscTreeNode) path.getLastPathComponent();

			if (DndDragSourceRules.isValidDragSource(_node)) {
				_selection = _tree.getSelectionPath(); // BUGBUG - clone this
				// data now or later ??

				if (_selection != null) {
					return true;
				}
			}
		}

		return false;
	}

	/**
	 * Method cut
	 * 
	 * @param clipboard
	 */

	public void cut(Clipboard clipboard) {

		// TreePath selection = _tree.getSelectionPath();

		/*
		 * if( selection != null ) { CscTreeNode node = (CscTreeNode)
		 * selection.getLastPathComponent(); Enumeration depthFirst =
		 * node.depthFirstEnumeration(); if ( node != null ) { / TreeData data =
		 * new TreeData( _tree, node.getTypeAsString(), selection ); TreeData
		 * data = new TreeData( _tree,
		 * node.getTypeAsString(),node.getDisplay(),node.getTableVariance(),node.getTableId(),String.valueOf(node.getLevel()),node.getNodeId(),
		 * selection ); clipboard.setContents( data,_tree); ( (DefaultTreeModel)
		 * _tree.getModel() ).removeNodeFromParent( node );
		 * (_tree.getCscTreeDropTarget()).traverseRecord(node,Constants.DELETE_NODE);
		 * (_tree.getCscTreeInterface()).enableSaveButton(true);
		 * _tree.setDirtyTree(true); } } else { }
		 */

	}

	/**
	 * Method copy
	 * 
	 * @param clipboard
	 */

	public void copy(Clipboard clipboard) {

		if (_tree.isLockSetOnNode()) {
			CscModalDialog.showError("The tree node is locked you can't do a copy operation.",
					"Product Wiz-Info");
			return;
		}
		TreePath selection = _tree.getSelectionPath();

		if (selection != null) {
			CscTreeNode node = (CscTreeNode) selection.getLastPathComponent();

			// Enumeration breadthFirst = node.breadthFirstEnumeration();

			if (node != null) {
				// TreeData data = new TreeData( _tree, node.getTypeAsString(),
				// selection );
				String envSchema = (DndDropTargetRules.getEnvFrame(_tree))
						.getSchema();
				TreeData data = new TreeData(_tree, node.getTypeAsString(),
						node.getDisplay(), node.getTableVariance(), node
								.getTableId(), String.valueOf(node.getLevel()),
						node.getNodeId(), envSchema, selection);

				clipboard.setContents(data, _tree);
			}
		}
	}

}
