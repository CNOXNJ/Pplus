package com.csc.fsg.life.xg.treenodes.copybook;

import java.util.Enumeration;

import javax.swing.tree.MutableTreeNode;

import com.csc.fsg.life.tools.copybook.model.FieldDefinitionEntry;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;

public class CBTreeNode extends XGTreeNode {

	private static final long serialVersionUID = 8149471446818553988L;

	protected FieldDefinitionEntry fdeObj = null;
	
	protected int occrIndex = 0;
	private boolean rootNode = false;

	public CBTreeNode(Object userObject) {
		super(userObject);
		this.fdeObj = (FieldDefinitionEntry)userObject;
		if( fdeObj.getFieldId() == -1)
			this.rootNode = true;
		maxOccurs = fdeObj.getNbrOfOccurs();
	}

	protected CBTreeNode() {
		// TODO Auto-generated constructor stub
	}

	public String toString() {
		if( fdeObj == null ) return super.toString();
		String fieldDesc = fdeObj.getFieldName();
		if( fdeObj.getNbrOfOccurs() > 1){
			String occrIndexStr = padLeadingZeros(3, String.valueOf(occrIndex+1) );
			fieldDesc = fieldDesc+"("+occrIndexStr+")";
		}
		else if( isRootNode() ){
			String occrIndexStr = padLeadingZeros(2, String.valueOf(occrIndex) );
			fieldDesc = fieldDesc+"("+occrIndexStr+")";			
		}
		return fieldDesc;
	}

	public FieldDefinitionEntry getFieldDefinitionEntry() {
		return fdeObj;
	}
	
	public int getNodeLength(){
		return this.fdeObj.getDataLength();
	}

	public int getDataScale(){
		return this.fdeObj.getDataScale();
	}

	public int getNbrOfOccurs(){
		return this.fdeObj.getNbrOfOccurs();
	}

	public boolean addAdditionalSiblings(int count){
		if( count <= 0 ) return false;

		CBTreeNode parentNode = (CBTreeNode) getParent();
		Enumeration<MutableTreeNode> treeChildren = parentNode.children();
		CBTreeNode lastNode = this;
		while (treeChildren.hasMoreElements()) {
			CBTreeNode element = (CBTreeNode)treeChildren.nextElement();
			if (element.fdeObj.getFieldName().equals(lastNode.fdeObj.getFieldName())
					&& element.getOccrIndex() > lastNode.getOccrIndex())
				lastNode = element;
		}
		
		int nextOccrIndex = lastNode.getOccrIndex()- 1 ;
		int noOfPossibleSiblings = lastNode.getNbrOfOccurs() - nextOccrIndex;
		if( noOfPossibleSiblings < 1 ) return false;
		
		if( noOfPossibleSiblings < count )
			count = noOfPossibleSiblings;
		
		for (int i = 1; i < count; i++) {
			CBTreeNode occuringNode = clone();
			occuringNode.occrIndex = i;
		}
		return true;
	}
	public CBTreeNode clone(){
		
		CBTreeNode currentParent = (CBTreeNode)getParent();
		CBTreeNode occuringNode = new CBTreeNode(userObject);
		currentParent.add(occuringNode);
		
		// ADD CHILDREN
		int childCount = getChildCount();
		for (int j = 0; j < childCount; j++) {
			CBTreeNode childNode = (CBTreeNode) getChildAt(j);			
			CBTreeNode newChild = childNode.clone();
			occuringNode.add(newChild);
		}
		
		return occuringNode;
	}

	public static String padLeadingZeros(int targetSize, String inValue) {
		int inLength = inValue.length();
		if (inLength >= targetSize)
			return inValue;

		StringBuffer buffer = new StringBuffer();

		for (int i = 0; i < (targetSize - inLength); i++) {
			buffer.append('0');
		}
		buffer.append(inValue);
		return buffer.toString();
	}

	public int getOccrIndex() {
		return occrIndex;
	}

	public boolean isRootNode() {
		return rootNode;
	}	
}
