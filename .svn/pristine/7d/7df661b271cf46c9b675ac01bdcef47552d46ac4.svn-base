package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;

import javax.swing.*;
import javax.swing.tree.TreePath;

import com.csc.fsg.life.xg.ui.functiontree.*;

/**
 * @author smunigun
 */
public class ActionDeleteParam extends AbstractAction {

	private static final long serialVersionUID = 8640380648067491928L;
	private ParamNode node;
	private ParamTree tree;

	public ActionDeleteParam(String name, ParamNode node, ParamTree tree) {
		super(name);
		this.tree = tree;
		this.node = node;
	}

	/**
	 * Constructor for ActionDeleteParam.
	 * 
	 * @param name
	 */
	public ActionDeleteParam(String name) {
		super(name);
	}

	/**
	 * Constructor for ActionDeleteParam.
	 * 
	 * @param name
	 * @param icon
	 */
	public ActionDeleteParam(String name, Icon icon) {
		super(name, icon);
	}

	/**
	 * @see java.awt.event.ActionListener#actionPerformed(ActionEvent)
	 */
	public void actionPerformed(ActionEvent e) {
		ParamNode parent = (ParamNode) node.getParent();
		parent.setInsertAllowed(true);
		((ParamTreeModel) tree.getModel()).removeNodeFromParent(node);
		tree.updateUI();
		tree.setSelectionPath(new TreePath(parent.getPath()));
	}
}
