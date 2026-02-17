package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.tree.*;

import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.xgtree.XGTree;

public class ActionFindRemapping extends AbstractAction {

	private static final long serialVersionUID = 7096658560504731527L;
	private XGApplet applet;
	private boolean findNext = true;

	public ActionFindRemapping(XGApplet applet, boolean findNext) {
		super();
		this.applet = applet;
		this.findNext = findNext;
	}

	/**
	 * Find the next or previous remapping.
	 */
	public void actionPerformed(ActionEvent event) {
		// Get the currently selected node in the source tree,
		// if none, get the root.
		DNDFrame dndFrame = applet.getDNDFrame();
		XGTree tree = dndFrame.getSourceTree();
		TreePath selPath = tree.getSelectionPath();
		XGTreeNode currentNode = null;
		if (selPath == null) {
			currentNode = (XGTreeNode) tree.getModel().getRoot();
		} else {
			currentNode = (XGTreeNode) selPath.getLastPathComponent();
		}

		// Find the next/prev node.
		XGTreeNode node;
		if (findNext) {
			node = findNextRemappingFromStart(currentNode);
		} else {
			node = findPrevRemappingFromStart(currentNode);
		}

		// Expand and select that node.
		if (node != null) {
			TreePath path = new TreePath(node.getPath());
			tree.setSelectionPath(path);
			tree.scrollPathToVisible(path);
		} else {
			String msg = "No more unresolved conflicts.";
			JOptionPane.showInternalMessageDialog(applet.getDNDFrame(), msg, "Find Remapping", JOptionPane.INFORMATION_MESSAGE);
		}
	}

	private XGTreeNode findNextRemappingFromStart(XGTreeNode node) {
		// Ensure a valid node.
		if (node == null) {
			return null;
		}

		// First check children.
		int count = node.getChildCount();
		for (int i = 0; i < count; i++) {
			XGTreeNode foundNode = findNextRemapping((XGTreeNode) node.getChildAt(i));
			if (foundNode != null) {
				return foundNode;
			}
		}

		// Check siblings in the current node and up the parent chain until
		// a hit is found.
		XGTreeNode currentNode = node;
		do {
			// Then check following siblings and their children.
			for (XGTreeNode nextNode = (XGTreeNode) currentNode.getNextSibling(); nextNode != null; nextNode = (XGTreeNode) nextNode.getNextSibling()) {
				XGTreeNode foundNode = findNextRemapping(nextNode);
				if (foundNode != null) {
					return foundNode;
				}
			}

			if (currentNode.getParent() == null) {
				break;
			}

			currentNode = (XGTreeNode) currentNode.getParent();
		} while (true);

		// Nothing was found all the way to the root, so check for first one,
		// starting
		// from the root on and if found return it.
		return findNextRemapping(currentNode);
	}

	private XGTreeNode findPrevRemappingFromStart(XGTreeNode node) {
		// Ensure a valid node.
		if (node == null) {
			return null;
		}

		// Check siblings in the current node and up the parent chain until
		// a hit is found.
		XGTreeNode currentNode = node;
		do {
			// Then check previous siblings and their children.
			for (XGTreeNode nextNode = (XGTreeNode) currentNode.getPreviousSibling(); nextNode != null; nextNode = (XGTreeNode) nextNode.getPreviousSibling()) {
				XGTreeNode foundNode = findPrevRemapping(nextNode);
				if (foundNode != null) {
					return foundNode;
				}
			}

			if (currentNode.getParent() == null) {
				break;
			}

			currentNode = (XGTreeNode) currentNode.getParent();

			if (isNodeMatch(currentNode)) {
				return currentNode;
			}
		} while (true);

		// Nothing was found all the way to the root, so check for first one,
		// starting
		// from the root on and if found return it.
		return findPrevRemapping(currentNode);
	}

	private boolean isNodeMatch(XGTreeNode node) {
		// If the node is:
		// 1. used in a map AND
		// 2. has a path conflict AND
		// 3. has not been remapped yet AND
		// 4. has not been marked as removed.
		if (node.getUsedInMap()
				&& (node.getConflict() == XGTreeNode.PATH_CONFLICT)
				&& (node.isDragged() == false)
				&& (node.getRemoveRemapping() == false)) {
			return true;
		}

		return false;
	}

	/**
	 * Find the next remapping in this sub-tree.
	 */
	private XGTreeNode findNextRemapping(XGTreeNode node) {
		// If this node is a match, we are done.
		if (isNodeMatch(node)) {
			return node;
		}

		// Walk the children looking for a match.
		int count = node.getChildCount();
		for (int i = 0; i < count; i++) {
			XGTreeNode foundNode = findNextRemapping((XGTreeNode) node.getChildAt(i));
			if (foundNode != null) {
				return foundNode;
			}
		}

		// No remappings for this node or children so return.
		return null;
	}

	/**
	 * Find the previous remapping in this sub-tree.
	 */
	private XGTreeNode findPrevRemapping(XGTreeNode node) {
		// Walk the children looking for a match.
		int count = node.getChildCount();
		for (int i = count - 1; i >= 0; i--) {
			XGTreeNode foundNode = findPrevRemapping((XGTreeNode) node.getChildAt(i));
			if (foundNode != null) {
				return foundNode;
			}
		}

		// If this node is a match, we are done.
		if (isNodeMatch(node)) {
			return node;
		}

		// No remappings for this node or children so return.
		return null;
	}
}
