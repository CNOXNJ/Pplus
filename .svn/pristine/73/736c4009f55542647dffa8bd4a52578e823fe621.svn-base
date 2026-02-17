package com.csc.fsg.life.pw.client.tree;

import java.awt.event.*;

import javax.swing.tree.TreePath;

/**
 * Class TreePopupTrigger
 * 
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class TreePopupTrigger extends MouseAdapter {

	private CscTree tree = null;

	public TreePopupTrigger(CscTree tree) {
		this.tree = tree;
	}

	public void mouseClicked(MouseEvent e) {
		checkPopup(e);
	}

	public void mousePressed(MouseEvent e) {
		checkPopup(e);
	}

	public void mouseReleased(MouseEvent e) {
		checkPopup(e);
	}

	private void checkPopup(MouseEvent e) {

		TreePath path = tree.getSelectionPath();

		if ((path != null) && e.isPopupTrigger()) {
			tree.get_treePopupMenu().show(tree, e.getX(), e.getY());
		}
	}
}
