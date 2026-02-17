/*
 * Technical Enhancement #T0107 (Re-Mapper)
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.treemodels.schema;

import java.io.*;
import java.util.*;

import javax.swing.tree.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.exceptions.*;
import com.csc.fsg.life.xg.treemodels.*;
import com.csc.fsg.life.xg.treenodes.*;
import com.csc.fsg.life.xg.treenodes.schema.*;
import com.csc.fsg.life.xg.utils.*;

/**
 * The Class SchemaTreeModel.
 */
public class SchemaTreeModel extends XGTreeModel implements ISchemaTreeModel,
		Serializable {

	private static final long serialVersionUID = -7968580247830295364L;
	private transient Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
	private Object userObject;
	private String schemaURI;

	/**
	 * Instantiates a new schema tree model.
	 * 
	 * @param rootValueNode the root value node
	 */
	public SchemaTreeModel(ValueMutableTreeNode rootValueNode) {
		super(rootValueNode);
		userObject = null;
	}

	/**
	 * Gets the root value node.
	 * 
	 * @return the root value node
	 */
	public ValueMutableTreeNode getRootValueNode() {
		return (ValueMutableTreeNode) getRoot();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#isValidDrop(com.csc.fsg.life.xg.treenodes.ITreeNode,
	 *      com.csc.fsg.life.xg.treenodes.ITreeNode)
	 */
	public int isValidDrop(ITreeNode srcNode, ITreeNode trgNode) {
		return srcNode.isValidDrop(trgNode);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#getType()
	 */
	public String getType() {
		return "SCHEMA";
	}

	/**
	 * Suppress empty nodes.
	 * 
	 * @param e the e
	 * @return true, if successful
	 * @throws Exception the exception
	 */
	public static boolean suppressEmptyNodes(ValueMutableTreeNode e)
			{
		int last = e.getChildCount();
		if (last > 0) {
			for (int i = 0; i < last; i++) {
				ValueMutableTreeNode oneLevelDeepElem = (ValueMutableTreeNode) e.getChildAt(i);
				if (suppressEmptyNodes(oneLevelDeepElem)) {
					i--;
					last--;
				}
			}

			if (e.getChildCount() <= 0
					&& (e.getValue() == null || e.getValue().trim().length() == 0)) {
				e.removeFromParent();
				return true;
			}
		} else if (e.getValue() == null || e.getValue().trim().length() == 0) {
			e.removeFromParent();
			return true;
		}
		return false;
	}

	/**
	 * Replicate and add occuring node.
	 * 
	 * @param node the node
	 * @param count the count
	 * @return the list< tree path>
	 */
	public List<TreePath> replicateAndAddOccuringNode(
			ValueMutableTreeNode node, int count) {
		int currentMaxOccrIndex = getCurrentMaximum(node);
		List<TreePath> retList = new ArrayList<TreePath>();
		for (int i = 0; i < count; i++) {
			ValueMutableTreeNode parent = (ValueMutableTreeNode) node.getParent();
			try {
				ValueMutableTreeNode clonedNode = parent.clone(node, false);
				clonedNode.resetSubTree();
				clonedNode.setOccrIndex(currentMaxOccrIndex + i);
				((ValueMutableTreeNode) node.getParent()).addChild(clonedNode, (node.getIndex() + clonedNode.getOccrIndex())
						- node.getOccrIndex());
				addPathsToModel(clonedNode,retList);
			} catch (Exception e) {
				log.error("", e);
			}
		}
		return retList;
	}

	private void addPathsToModel(ValueMutableTreeNode clonedNode,List<TreePath> retList) {
		if(allPathsWithNoOccurs == null) return;
		TreeNode[] pathNodes = clonedNode.getPath();
		TreePath curPath = new TreePath(pathNodes);
		retList.add(curPath);

		TreeNode[] temp = new TreeNode[pathNodes.length - 1];
		if (pathNodes[0].toString().equals("Destination")
				|| pathNodes[0].toString().equals("Source")) {
			System.arraycopy(pathNodes, 1, temp, 0, pathNodes.length - 1);
		}
		TreePath newNodePath = new TreePath(temp);
		getPaths(newNodePath, true);
	}

	private int getCurrentMaximum(ValueMutableTreeNode node) {
		int max = node.getOccrIndex() + 1;
		int count = node.getSiblingCount();
		for (int i = 0; i < count; i++) {
			ValueMutableTreeNode nextSibling = (ValueMutableTreeNode) node.getNextSibling();
			if (nextSibling != null
					&& nextSibling.getElementName().equals(node.getElementName())) {
				node = nextSibling;
				if (nextSibling.getOccrIndex() >= max) {
					max = nextSibling.getOccrIndex() + 1;
				}
			}
		}

		return max;
	}

	/**
	 * Gets the to be cloned node path.
	 * 
	 * @param path the path
	 * @return the to be cloned node path
	 */
	public String getToBeClonedNodePath(String path) {
		int lBrace = path.lastIndexOf("(");
		int rBrace = path.lastIndexOf(")");
		if (lBrace != -1 && rBrace != -1 && lBrace < rBrace) {
			String occrNbr = path.substring(lBrace + 1, rBrace);
			int num = 0;
			try {
				num = Integer.parseInt(occrNbr.trim());
			} catch (Exception e) {
				log.error("occuring parent not found:" + num);
				return null;
			}
			path = path.substring(0, lBrace);
			return path;
		}
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#getOccuranceCount(java.lang.String)
	 */
	public int getOccuranceCount(String srcPath) {
		srcPath = XGTreeModel.deleteOccuranceNumber(srcPath);
		String[] pathElements = Converter.string2Array(srcPath, "/");
		List<TreePath> allResults = new ArrayList<TreePath>();
		TreeUtils.findAllNow(new TreePath(getRoot()), pathElements, 0, allResults);
		return allResults.size();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#getOutput()
	 */
	public Object getOutput() throws XGException {
		throw new XGException("Not Implemented");
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#getUserObject()
	 */
	public Object getUserObject() {
		return userObject;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#setUserObject(java.lang.Object)
	 */
	public void setUserObject(Object obj) {
		userObject = obj;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.XGTreeModel#getTreePath(java.lang.String)
	 */
	public Object getTreePath(String name) {
		// name = XGTreeModel.deleteOccuranceNumber(name);
		if( !name.endsWith(")"))
		{
			Object treePath = super.getTreePathWithOccurs(name+"(0)");
			if( treePath != null )
				return treePath;
		}
		return super.getTreePathWithOccurs(name);
	}

	public void setSchemaURI(String schemaURI) {
		this.schemaURI = schemaURI;
	}
	
	/**
	 * Reads object. Method gets called automatically by JVM when the object
	 * gets deserialized.
	 * 
	 * @param in the in
	 * 
	 * @throws IOException Signals that an I/O exception has occurred.
	 * @throws ClassNotFoundException the class not found exception
	 */
	private void readObject(java.io.ObjectInputStream in) throws IOException,
			ClassNotFoundException {

		in.defaultReadObject();
		log = LogFactory.getLog(LogConstants.COMMON_LOG);
	}
}
