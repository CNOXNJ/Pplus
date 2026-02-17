package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;

import javax.swing.*;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.treemodels.schema.SchemaTreeModel;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.treenodes.schema.ValueMutableTreeNode;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.xgtree.XGTree;

public class ActionExpandSchemaNodes extends AbstractAction {

	private static final long serialVersionUID = -8580823166272349749L;
	private DNDFrame parentFrame;
	private XGTreeNode currentNode;
	private XGTree currentTree;

	public ActionExpandSchemaNodes(String s, XGTreeNode node,
			DNDFrame parentFrame, XGTree currentTree) {
		super(s);
		this.parentFrame = parentFrame;
		this.currentNode = node;
		this.currentTree = currentTree;
	}

	public void actionPerformed(ActionEvent ae) {
		if (currentNode instanceof ValueMutableTreeNode) {
			ValueMutableTreeNode srcNode = (ValueMutableTreeNode) currentNode;
			// System.out.println(srcNode.getTooltipText());

			if (srcNode.getMaxOccurs() == Constants.MAX_OCCURS_UNBOUNDED || srcNode.getMaxOccurs() > 1) {
				int count = getInputCount();

				// if (count <= srcNode.getMaxOccurs() )

				XGTreeNode firstChild = (XGTreeNode) currentNode.getRoot();
				ValueMutableTreeNode rootNode = null;
				if( !(firstChild instanceof ValueMutableTreeNode) ){
					if( firstChild.getChildCount() <= 0 ) return;
					rootNode = (ValueMutableTreeNode) firstChild.getChildAt(0);
					SchemaTreeModel treeModel = (SchemaTreeModel) rootNode.getModel();
					treeModel.replicateAndAddOccuringNode(srcNode, count);
					currentTree.updateUI();				
				}

			}
		}
	}

	private int getInputCount() {
		String input = JOptionPane.showInternalInputDialog(parentFrame, "Enter Count");

		if (input != null) {
			try {
				return Integer.parseInt(input);
			} catch (Exception e) {
				JOptionPane.showInternalMessageDialog(parentFrame, "Enter valid Number", "Message", JOptionPane.PLAIN_MESSAGE);
			}
		}
		return -1;
	}
}
