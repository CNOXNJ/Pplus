package com.csc.fsg.life.xg.copybook.translator.tree.composite;

import java.io.Serializable;
import java.util.Set;
import java.util.TreeSet;

/**
 * CopyBookNode.java
 * 
 * @author Raghu G. Created on December 18, 2001
 */
public abstract class CopyBookNode implements Serializable,
		Comparable<CopyBookNode> {

	private static final long serialVersionUID = -6892084599248759137L;
	/** children has FlyweightNode*/
	private Set<FlyweightNode> children = null;
	private int occuranceNbr;
	protected int firstOccuranceID;
	protected int firstOccuranceLength;
	protected int positionRelativeToFirstOccurs;
	/** calcOffset is the state of the node and is not part of the state of the flyweightObject */
	protected int calcOffset;

	// RootNode does not have a _parentNode watch out for null while traversing.
	protected CopyBookNode parentNode;
	// use only for sibling processing in groups.
	int nextMemberStart;
	private int adjustedFieldId = -2;

	public boolean isFirstOccurs() {
		if (firstOccuranceID == getFieldId())
			return true;
		return false;
	}

	public Set<FlyweightNode> getChildren() {
		synchronized (this) {
			if (children == null) {
				children = new TreeSet<FlyweightNode>();
			}
		}
		return children;
	}

	// Overloaded in FlyweightNode
	public int getDataLength() {
		return 0;
	}

	// Overloaded in FlyweightNode
	public String getFieldName() {
		return null;
	}

	public abstract void toString(StringBuffer sb);

	public abstract void toString(StringBuffer sb, int level);

	public int getCalcOffset() {
		return calcOffset;
	}

	public void setCalcOffset(int calcOffset) {
		this.calcOffset = calcOffset;
	}

	// overloaded in Flyweight node to recursively calculate the offsets
	// fOLenAdjPostion FirstOccursLengthAdjustedForPosition
	public void calculateOffsets() {
	}

	public int getOccuranceNbr() {
		return occuranceNbr;
	}

	public void setOccuranceNbr(int occuranceNbr) {
		this.occuranceNbr = occuranceNbr;
	}

	public int getFirstOccuranceID() {
		return firstOccuranceID;
	}

	public void setFirstOccurIDAndLength(int id, int length) {
		firstOccuranceID = id;
		firstOccuranceLength = length;
	}

	public String getDataType() {
		return null;
	}

	public String getFieldType() {
		return null;
	}

	public int getDataScale() {
		return -1;
	}

	public boolean isOccurs() {
		return false;
	}

	public int getFieldId() {
		return -1;
	}

	public boolean isFiller() {
		return false;
	}

	public String getElementType() {
		return null;
	}

	public boolean isFillerElement() {
		return false;
	}

	public String getTagName() {
		return null;
	}

	public CopyBookNode getParentNode() {
		return parentNode;
	}

	public void setParentNode(CopyBookNode parentNode) {
		this.parentNode = parentNode;
	}

	public int getNextMemberStart() {
		return nextMemberStart;
	}

	public void setNextMemberStart(int nextMemberStart) {
		this.nextMemberStart = nextMemberStart;
	}

	/**
	 * @see Comparable#compareTo(Object)
	 */
	public int compareTo(CopyBookNode copyBookNode) {
		if (adjustedFieldId == -2) {
			return this.getFieldId() - copyBookNode.getFieldId();
		}
		int iVal = this.adjustedFieldId - copyBookNode.adjustedFieldId;
		if( iVal <= 0 ){
			// non-positive difference may mean that a current occuring
			// group/fields'
			// adjusted ID might overlap with the one of the previous occuring
			// groups'
			// adjusted field ID. so, check if the comparison is happening
			// between the
			// same group occurences or not
			if( this.getFieldId() != copyBookNode.getFieldId() ){
				return 1;
			}
		}
		return iVal;
	}

	public int getAdjustedFieldId() {
		return adjustedFieldId;
	}

	public void setAdjustedFieldId(int adjustedFieldId) {
		this.adjustedFieldId = adjustedFieldId;
	}
}
