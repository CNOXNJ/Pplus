package com.csc.fsg.life.common;

import java.util.List;

import javax.swing.tree.TreePath;

import com.csc.fsg.life.xg.XGObject;
import com.csc.fsg.life.xg.treemodels.ITreeModel;
import com.csc.fsg.life.xg.treenodes.schema.ValueMutableTreeNode;

/**
 * The Class SpecialHandling.
 */
public class SpecialHandling implements ISpecialHandling {

	/**
	 * Instantiates a new special handling.
	 * 
	 * @param srcModel any class that implements <code>ITreeModel</code>
	 */
	public SpecialHandling(ITreeModel srcModel) {
		super();
	}

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.common.ISpecialHandling#getNodeValue(java.util.List)
	 */
	public XGObject getNodeValue(List<TreePath> allResults) {

		// currently this method assumes that the first value
		// is used for the Rule and function evaluation

		TreePath result = allResults.get(0);
		ValueMutableTreeNode node = (ValueMutableTreeNode) result.getLastPathComponent();
		return node.getNodeValue();
	}
}
