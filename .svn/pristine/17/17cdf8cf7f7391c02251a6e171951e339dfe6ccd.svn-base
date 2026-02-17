package com.csc.fsg.life.xg.treemodels.schema;

import java.util.*;

import javax.swing.tree.*;

import com.csc.fsg.life.common.*;
import com.csc.fsg.life.xg.treemodels.*;
import com.csc.fsg.life.xg.treenodes.*;
import com.csc.fsg.life.xg.utils.*;

/**
 * The Class XMLTreeModel.
 * 
 * @author mgandham
 */
public class XMLTreeModel extends XGTreeModel implements ITreeModel {

	private static final long serialVersionUID = -3161629743177919676L;

	/**
	 * Instantiates a new xML tree model.
	 * 
	 * @param arg0 the arg0
	 */
	public XMLTreeModel(XGTreeNode arg0) {
		super(arg0);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#getOccuranceCount(java.lang.String)
	 */
	public int getOccuranceCount(String srcPath) {
		srcPath = deleteOccuranceNumber(srcPath);
		String[] pathElements = Converter.string2Array(srcPath, Constants.TREE_PATH_DELIMTER);
		List<TreePath> allResults = new ArrayList<TreePath>();
		TreeUtils.findAllNow(new TreePath(getRoot()), pathElements, 0, allResults);
		return allResults.size();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#getOutput()
	 */
	public Object getOutput() {
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#getType()
	 */
	public String getType() {
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#getUserObject()
	 */
	public Object getUserObject() {
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#isValidDrop(com.csc.fsg.life.xg.treenodes.ITreeNode,
	 *      com.csc.fsg.life.xg.treenodes.ITreeNode)
	 */
	public int isValidDrop(ITreeNode srcNode, ITreeNode trgNode) {
		// not required by runtime
		return 0;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#setUserObject(java.lang.Object)
	 */
	public void setUserObject(Object obj) {
	}
}
