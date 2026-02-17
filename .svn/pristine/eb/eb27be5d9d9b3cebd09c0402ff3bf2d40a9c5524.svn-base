package com.csc.fsg.life.xg.api;

import java.util.List;

import javax.swing.tree.TreeNode;

import com.csc.fsg.life.xg.exceptions.XGException;

/**
 * Interface used to describe a selector.
 */
public interface IXGSelector {

	/**
	 * Perform the selection. The selector should always return a list, it may
	 * be empty if nothing is selected.
	 * 
	 * @param sourceNode The current source node to base the selection on.
	 */
	public List<TreeNode> select(TreeNode sourceNode) throws XGException;

}
