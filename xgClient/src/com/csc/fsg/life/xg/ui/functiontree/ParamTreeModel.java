package com.csc.fsg.life.xg.ui.functiontree;

import javax.swing.tree.*;

public class ParamTreeModel extends DefaultTreeModel {

	private static final long serialVersionUID = -8804523729646172839L;

	public ParamTreeModel(TreeNode root) {
		super(root);
	}

	public ParamTreeModel(TreeNode root, boolean asksAllowsChildren) {
		super(root, asksAllowsChildren);
	}
}
