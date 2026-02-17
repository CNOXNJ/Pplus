/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.ui.mapper;

import com.csc.fsg.life.xg.dbtable.DataSource;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.utils.IndexHelper;

public class TreeAddHelper {

	private TreeAddHelper() {
		super();
	}

	public static void addSrcTree(
		DNDFrame frame,
		XGTreeModel dtm,
		DataSource dsrc) {

		XGTreeNode actualRoot = (XGTreeNode) dtm.getRoot();

		if (frame.getSrcTreeType().equals("COPYBOOK"))
			actualRoot =
				IndexHelper.modifyIndex(actualRoot, frame.getSrcRoot());
		frame.getSrcRoot().add(actualRoot);
		frame.getSelectionPanel().getSrcDataList().add(dsrc);

		frame.getSourceTree().updateUI();
	}

	public static void addSrcTrees(DNDFrame frame, XGTreeModel dtm) {

		XGTreeNode rootNode = (XGTreeNode) dtm.getRoot();
		int childCount = rootNode.getChildCount();
		for (int i = 0; i < childCount; i++)
			frame.getSrcRoot().add((XGTreeNode) rootNode.getChildAt(0));

		frame.getSourceTree().updateUI();
	}

	public static void addTrgTree(
		DNDFrame frame,
		XGTreeModel dtm,
		DataSource dsrc) {
		XGTreeNode actualRoot = (XGTreeNode) dtm.getRoot();

		if (frame.getTrgTreeType().equals("COPYBOOK"))
			actualRoot =
				IndexHelper.modifyIndex(actualRoot, frame.getTrgRoot());

		frame.getTrgRoot().add(actualRoot);
		frame.getTargetTree().updateUI();

		frame.getSelectionPanel().getTrgDataList().add(dsrc);
		frame.getTargetTree().setRootModel(dtm);
	}

	public static void addTrgTrees(DNDFrame frame, XGTreeModel dtm) {

		XGTreeNode rootNode = (XGTreeNode) dtm.getRoot();

		int childCount = rootNode.getChildCount();
		for (int i = 0; i < childCount; i++)
			frame.getTrgRoot().add((XGTreeNode) rootNode.getChildAt(0));

		frame.getTargetTree().updateUI();

		XGTreeNode firstChild = (XGTreeNode) frame.getTrgRoot().getChildAt(0);
		frame.getTargetTree().setRootModel((XGTreeModel) firstChild.getModel());
	}

}
