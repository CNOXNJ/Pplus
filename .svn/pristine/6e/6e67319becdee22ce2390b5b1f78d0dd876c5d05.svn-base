/*
 * Technical Enhancement #T0107 (Re-Mapper)
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.treenodes.copybook;

import java.io.IOException;
import java.util.Enumeration;

import javax.swing.tree.MutableTreeNode;
import javax.swing.tree.TreeNode;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.XGObject;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.treemodels.ITreeModel;
import com.csc.fsg.life.xg.treemodels.copybook.CopyBookTreeModel;
import com.csc.fsg.life.xg.treenodes.ITreeNode;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;

/**
 * @author mgandham
 * @date Oct 24, 2002 4:03:45 PM
 * @name CopyBookTreeNode.java
 */
public class CopyBookTreeNode extends CBTreeNode implements ITreeNode {

	private static final long serialVersionUID = 2432140532638794116L;
	private static int DEFAULT_OCCURS_DISPLAY_LIMIT = 0;
	private transient Log log = LogFactory.getLog(LogConstants.COMMON_LOG);

	private CopyBookTreeModel model = null;
	private String rootLabel;
	
	/*
	 * 	This field indicates if the current node is added to the tree at the
	 *  time of model creation or later
	 */
	private boolean newNode = false;

	public CopyBookTreeNode(Object userObject) {
		super(userObject);
		this.newNode = true;
	}

	public void expandOccurs() {
		for (int i = 0; i < getChildCount(); i++) {
			CopyBookTreeNode childNode = (CopyBookTreeNode) getChildAt(i);
			if( childNode.occrIndex == 0 )
				childNode.expandOccurs();			
		}
		if( getNbrOfOccurs() <= 1 ) return;

		int siblingOccurencesCount = getSiblingOccurencesCount();
		if( siblingOccurencesCount < DEFAULT_OCCURS_DISPLAY_LIMIT ){
			addAdditionalSiblings(DEFAULT_OCCURS_DISPLAY_LIMIT-siblingOccurencesCount);
		}		
	}

	public XGObject getNodeValue() {
		return null;
	}

	public void setNodeValue(XGObject value) {
		// VALUES ARE NOT SET FOR THESE NODES.
		// THESE ARE FOR DISPLAY ONLY
	}

	public ITreeModel getModel() {
		return this.model;
	}

	public String getCompletePath(String delim) {
		StringBuffer out = new StringBuffer();
		if (getParent() != null) {
			if (getParent() instanceof CopyBookTreeNode)
				out.append(((CopyBookTreeNode) getParent()).getCompletePath(delim));
			else
				out.append(((XGTreeNode) getParent()).getElementName());
			out.append(delim);
		}
		out.append(getElementName());
		return out.toString();
	}

	public int getDataType() {
		if (!isRootNode()) {
			if (fdeObj.getDataType() != null)
				return Datatypes.getType(fdeObj.getDataType(), fdeObj.getDataScale());
		}
		return -1;
	}

	public String getFieldName() {
		return getElementName();
	}

	public boolean isCopybookRoot() {
		return isRootNode();
	}

	public boolean addAdditionalSiblings(int count){

		if (isRootNode()) {
			log.info("Root nodes cannot be duplicated");
			return false;
		}
		
		if( count <= 0 ) return false;

		CopyBookTreeNode parentNode = (CopyBookTreeNode) getParent();
		Enumeration<MutableTreeNode> treeChildren = parentNode.children();
		CopyBookTreeNode lastNode = this;
		while (treeChildren.hasMoreElements()) {
			CopyBookTreeNode element = (CopyBookTreeNode)treeChildren.nextElement();
			if (element.fdeObj.getFieldName().equals(lastNode.fdeObj.getFieldName())
					&& element.getOccrIndex() > lastNode.getOccrIndex())
				lastNode = element;
		}
		
		int nextOccrIndex = lastNode.getOccrIndex() + 1 ;
		int noOfPossibleSiblings = getNbrOfOccurs() - nextOccrIndex;
		if( noOfPossibleSiblings < 1 ) return false;
		
		if( noOfPossibleSiblings < count )
			count = noOfPossibleSiblings;
		
		for (int i = 0; i < count; i++) {
			CopyBookTreeNode occuringNode = clone();
			occuringNode.occrIndex = nextOccrIndex++;
			CopyBookTreeModel currentModel = deriveModel();
			int indexOfCurrent = currentModel.getIndexOfChild(parentNode, this);	
			parentNode.insert(occuringNode,indexOfCurrent+occuringNode.occrIndex);			
		}
		return true;
	}
	private CopyBookTreeModel deriveModel(){
		CopyBookTreeNode rootNode = null;
			TreeNode[] pathToRoot = getPath();
			if(pathToRoot != null && pathToRoot.length > 1 ){
				if( ( pathToRoot[0].toString().equals("Destination")) ||
						( pathToRoot[0].toString().equals("Source") ))
					rootNode = (CopyBookTreeNode) pathToRoot[1];
				else rootNode = (CopyBookTreeNode) pathToRoot[0];
			}
			CopyBookTreeModel currentModel = (CopyBookTreeModel) rootNode.getModel();
			return currentModel;
		}
	public CopyBookTreeNode clone(){
		
		CopyBookTreeNode occuringNode = new CopyBookTreeNode(userObject);
		short conflictVal = XGTreeNode.NO_CONFLICT;
		if( getConflict() != XGTreeNode.NO_CONFLICT )
			conflictVal = XGTreeNode.PATH_NEW;

		occuringNode.setConflict(conflictVal);
		// ADD CHILDREN
		int childCount = getChildCount();
		for (int j = 0; j < childCount; j++) {
			Object childObj = getChildAt(j);
			if( childObj instanceof CopyBookTreeNode) {
				CopyBookTreeNode childNode = (CopyBookTreeNode)childObj ;			
				CopyBookTreeNode newChild = childNode.clone();
				newChild.occrIndex = childNode.occrIndex;
				occuringNode.add(newChild);
			}
		}
		
		return occuringNode;
	}

	public int getSiblingOccurencesCount() {
		
		CopyBookTreeNode parentNode = (CopyBookTreeNode) getParent();
		Enumeration<MutableTreeNode> treeChildren = parentNode.children();
		CopyBookTreeNode lastNode = this;
		while (treeChildren.hasMoreElements()) {
			CopyBookTreeNode element = (CopyBookTreeNode)treeChildren.nextElement();
			if (element.getElementName().equals(lastNode.getElementName())
					&& element.getOccrIndex() > lastNode.getOccrIndex())
				lastNode = element;
		}
		return lastNode.getOccrIndex()+1;
	}

	public static void setOccursDisplayLimit(int limit) {
		DEFAULT_OCCURS_DISPLAY_LIMIT = limit;
	}

	public static int getOccursDisplayLimit() {
		return DEFAULT_OCCURS_DISPLAY_LIMIT;
	}

	public void setModel(CopyBookTreeModel model) {
		this.model = model;
	}

	public String getRootLabel() {
		return rootLabel;
	}

	public void setRootLabel(String rootLabel) {
		this.rootLabel = rootLabel;
	}

	@Override
	public String toString() {
		if( !isRootNode() )
			return super.toString();
		if( rootLabel != null )
			return rootLabel;
		return super.toString(); 
	}

	public boolean isNewNode() {
		return newNode;
	}

	public void resetNewNodeFlag() {
		this.newNode = false;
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
