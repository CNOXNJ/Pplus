/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.ui.actions;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
import javax.swing.tree.*;

import com.csc.fsg.life.xg.treenodes.*;
import com.csc.fsg.life.xg.ui.mapper.*;

public class ActionShowPath extends AbstractAction {

	private static final long serialVersionUID = 8674769804805478688L;
	private XGTreeNode node;
	private DNDFrame parentFrame;

	public ActionShowPath(String s, XGTreeNode node, DNDFrame parentFrame) {
		super(s);
		this.node = node;
		this.parentFrame = parentFrame;
	}

	public ActionShowPath(String s, XGTreeNode node, JApplet parentFrame) {
		super(s);
		this.node = node;
	}

	/**
	 * Constructor for ActionProperties
	 */
	public ActionShowPath() {
		super();
	}

	/**
	 * Constructor for ActionProperties
	 */
	public ActionShowPath(String arg0) {
		super(arg0);
	}

	/**
	 * Constructor for ActionProperties
	 */
	public ActionShowPath(String arg0, Icon arg1) {
		super(arg0, arg1);
	}

	/**
	 * @see ActionListener#actionPerformed(ActionEvent)
	 */
	public void actionPerformed(ActionEvent arg0) {
		TreeNode[] path = node.getPath();
		DefaultMutableTreeNode parent = new DefaultMutableTreeNode(
				path[0].toString());
		DefaultTreeModel model = new DefaultTreeModel(parent);
		DefaultMutableTreeNode temp = null;
		for (int i = 1; i < path.length; i++) {
			temp = new DefaultMutableTreeNode(path[i].toString());
			parent.add(temp);
			parent = temp;
		}
		JTree tree = new JTree(model);
		tree.setSelectionPath(new TreePath(temp.getPath()));
		tree.setRootVisible(false);
		tree.setEnabled(false);
		tree.setCellRenderer(new DefaultTreeCellRenderer() {

			/**
			 * 
			 */
			private static final long serialVersionUID = -3722345958705786947L;

			public Component getTreeCellRendererComponent(JTree tree,
					Object value, boolean sel, boolean expanded, boolean leaf,
					int row, boolean hasFocus) {

				String stringValue = tree.convertValueToText(value, sel, expanded, leaf, row, hasFocus);
				JLabel label = new JLabel(stringValue);
				label.setForeground(Color.BLACK);
				return label;
			}
		});

		JOptionPane.showInternalMessageDialog(parentFrame, tree, "Tree Path", JOptionPane.INFORMATION_MESSAGE, parentFrame.getParentFrame().getCscIcon() );
	}
}
