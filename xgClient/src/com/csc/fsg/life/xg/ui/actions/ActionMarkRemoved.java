/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;
import java.util.Enumeration;

import javax.swing.*;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.mapper.XGTrgTree;

public class ActionMarkRemoved extends AbstractAction {

	private static final long serialVersionUID = -134128168420374337L;
	private XGTreeNode node;
	private DNDFrame parentFrame;

	public ActionMarkRemoved(String s, XGTreeNode node, DNDFrame parentFrame) {
		super(s);
		this.node = node;
		this.parentFrame = parentFrame;
	}

	/**
	 **/
	public void actionPerformed(ActionEvent arg0) {
		int chosenOption = JOptionPane.NO_OPTION;
		if( node.getChildCount() > 0 ){
			if(noMappedChildren(node))
				chosenOption = JOptionPane.showInternalConfirmDialog(parentFrame, "Complete with all children?", "Confirm", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
		}
		// Toggle the remove state of a remapping.
		node.setRemoveRemapping(!node.getRemoveRemapping());
		if( chosenOption == JOptionPane.YES_OPTION )
			updateChildren(node, node.getRemoveRemapping());

		// Mark the target tree as dirty (that is what is checked on save).
		XGTrgTree targetTree = parentFrame.getTargetTree();
		XGTreeNode rootNode = (XGTreeNode) ((XGTreeModel) targetTree.getModel()).getRoot();
		rootNode.setDirty(true);

		// Tell UI to update.
		JTree tree = parentFrame.getSourceTree();
		XGTreeModel targetModel = (XGTreeModel) tree.getModel();
		targetModel.reload(node);

		// Update the count.
		parentFrame.updateRemappingCount();
	}

	private void updateChildren(XGTreeNode parent, boolean remove) {
		Enumeration pChildren = parent.children();
		while (pChildren.hasMoreElements()) {
			XGTreeNode pChild = (XGTreeNode) pChildren.nextElement();
			if( pChild.getUsedInMap() ){
				pChild.setRemoveRemapping(remove);
			}
			updateChildren(pChild,remove);
		}
	}
	private boolean noMappedChildren(XGTreeNode parent) {
		Enumeration pChildren = parent.children();
		while (pChildren.hasMoreElements()) {
			XGTreeNode pChild = (XGTreeNode) pChildren.nextElement();
			if( pChild.isDragged() ){
				return false;
			}
			if(!noMappedChildren(pChild))
				return false;
		}
		return true;
	}
}
