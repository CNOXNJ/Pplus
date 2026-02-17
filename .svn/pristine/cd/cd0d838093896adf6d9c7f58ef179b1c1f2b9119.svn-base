/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.copybook.translator.tree.composite;

import java.io.Serializable;
import java.util.*;

import com.csc.fsg.life.xg.copybook.translator.tree.flyweight.FlyweightFactory;
import com.csc.fsg.life.xg.copybook.translator.tree.flyweight.FlyweightObject;
import com.csc.fsg.life.xg.copybook.translator.tree.flyweight.SharedFlyweight;

/**
 * FlyweightNode.java This class extends from CopyBookNode
 * 
 * @author Raghu G. Created on December 10, 2001
 */

public class FlyweightNode extends CopyBookNode implements Serializable {

	private static final long serialVersionUID = 5423073783001520142L;
	protected FlyweightObject fwObject;

	/**
	 * @return a boolean value
	 */
	public boolean isFiller() {
		return fwObject.isFiller();
	}

	/**
	 * Constructor for this class - takes in a HashMap
	 */
	public FlyweightNode(Map<String, Object> h) {

		FlyweightFactory fwFactory = (FlyweightFactory) h.get("fwFactory");
		h.put("children", getChildren());
		fwObject = fwFactory.getFlyweight(h);

		fwObject.addChildren(h);

	}

	public void setFirstOccursRelativePosition(int occuranceNbr) {

		positionRelativeToFirstOccurs = occuranceNbr;

		FlyweightNode childNode = null;
		if (occuranceNbr >= 0) {
			Iterator<FlyweightNode> i = getChildren().iterator();
			for (; i.hasNext();) {
				childNode = i.next();
				childNode.setFirstOccursRelativePosition(occuranceNbr);

			}
		} else {
			// if null dig deeper into the tree
			Iterator<FlyweightNode> i = getChildren().iterator();
			for (; i.hasNext();) {
				childNode = i.next();
				if (childNode.firstOccuranceID == childNode.getFieldId()) {

					occuranceNbr = childNode.getOccuranceNbr();
					childNode.setFirstOccursRelativePosition(occuranceNbr);

				} else {
					// if null dig deeper into the tree
					occuranceNbr = -1;

					childNode.setFirstOccursRelativePosition(occuranceNbr);
				}
			}

		}
		occuranceNbr = -1;

	}

	public void setFirstOccurIDAndLength(int id, int length) {

		super.setFirstOccurIDAndLength(id, length);

		FlyweightNode childNode = null;
		if (id >= 0) {

			Iterator<FlyweightNode> i = getChildren().iterator();
			for (; i.hasNext();) {
				childNode = i.next();
				childNode.setFirstOccurIDAndLength(id, length);

			}
		} else {
			// if null dig deeper into the tree
			Iterator<FlyweightNode> i = getChildren().iterator();
			for (; i.hasNext();) {
				childNode = i.next();
				if (childNode.fwObject instanceof SharedFlyweight) {
					id = childNode.fwObject.getFieldId();
					length = childNode.getDataLength();
					childNode.setFirstOccurIDAndLength(id, length);

				} else {
					// if null dig deeper into the tree
					id = -1;
					length = -1;
					childNode.setFirstOccurIDAndLength(id, length);
				}
			}

		}
		id = -1;
		length = -1;
	}

	public void toString(StringBuffer sb, int level) {
		FlyweightNode childNode = null;

		sb.append(fwObject.getFieldName()).append("\t");

		sb.append(calcOffset).append("\n");

		Iterator<FlyweightNode> i = getChildren().iterator();
		for (; i.hasNext();) {
			childNode = i.next();
			childNode.toString(sb, level + 1);
		}
	}

	public void toString(StringBuffer sb) {
	}

	public void calculateOffsets() {

		if (this.getRedefinesFieldId() > -1) {
			getRedefinedOffset();
		} else {
			getRegularOffset();
		}
	}

	private void getRegularOffset() {

		nextMemberStart = this.getParentNode().getNextMemberStart();

		FlyweightNode childNode = null;

		Iterator<FlyweightNode> i = getChildren().iterator();

		for (; i.hasNext();) {
			childNode = i.next();
			childNode.calculateOffsets();
		}

		calcOffset = this.getParentNode().getNextMemberStart();

		this.getParentNode().setNextMemberStart((calcOffset + this.getDataLength()));

	}

	// Traversal Path : this->Parent->redefined_Field.
	private void getRedefinedOffset() {

		Iterator<FlyweightNode> i = this.getParentNode().getChildren().iterator();
		FlyweightNode childNode = null;

		while (i.hasNext()) {
			childNode = i.next();
			if (childNode.getFieldId() == this.getRedefinesFieldId()) {
				calcOffset = childNode.getCalcOffset();
				nextMemberStart = calcOffset;

				Iterator<FlyweightNode> j = this.getChildren().iterator();
				while (j.hasNext()) {
					FlyweightNode f = j.next();
					f.calculateOffsets();
					// System.out.println("FieldName "+ f.getFieldName() );
					// System.out.println("Length "+ f.getCalcOffset() );
					// System.out.println("ParentFieldName "+
					// this.getFieldName() );
				}

				break;
			}
		}

	}

	// does a deep copy
	public FlyweightNode copyNode() {
		FlyweightNode copiedNode = new FlyweightNode();
		copiedNode.setFlyweightObject(this.fwObject);
		copiedNode.copyChildren(this);
		return copiedNode;
	}

	private void copyChildren(FlyweightNode fwNode) {
		Set<FlyweightNode> childrenToBeCopied = fwNode.getChildren();
		Set<FlyweightNode> copiedChildren = this.getChildren();

		FlyweightNode childNode = null;
		int copiedOccuranceNbr = -1;

		// refer to spr 33.
		// key : fieldId
		// value:occurance nbr to use.
		Hashtable<Integer, Integer> fld_id_groups = new Hashtable<Integer, Integer>();
		Iterator<FlyweightNode> i = childrenToBeCopied.iterator();
		int lastAdjustedFieldId = 0;
		for (; i.hasNext();) {
			childNode = i.next();
			if (childNode.isOccurs()) {

				Integer key = Integer.valueOf(childNode.getFieldId());
				if (fld_id_groups.containsKey(key)) {
					// should work on reducing the Integer objects
					// note two Integers are created.
					Integer value = fld_id_groups.get(key);
					copiedOccuranceNbr = value.intValue();
					value = Integer.valueOf(copiedOccuranceNbr + 1);
					fld_id_groups.put(key, value);
				} else {
					copiedOccuranceNbr = 1;
					fld_id_groups.put(key, Integer.valueOf(copiedOccuranceNbr + 1));

				}
			} else {
				copiedOccuranceNbr = childNode.getOccuranceNbr();
			}

			FlyweightNode copiedNode = childNode.copyNode();
			copiedNode.setParentNode(this);
			copiedNode.setAdjustedFieldId(copiedNode.getFieldId()
					+ copiedOccuranceNbr);

			copiedNode.setOccuranceNbr(copiedOccuranceNbr);

			if (copiedChildren.contains(copiedNode)) {
				lastAdjustedFieldId++;

				copiedNode.setAdjustedFieldId(lastAdjustedFieldId);

			} else {
				lastAdjustedFieldId = copiedNode.getAdjustedFieldId();
			}

			copiedChildren.add(copiedNode);
			copiedOccuranceNbr = -1;
		}

	}

	private void setFlyweightObject(FlyweightObject fwObject) {
		this.fwObject = fwObject;
	}

	public FlyweightNode() {
	}

	/**
	 * constructor needed for creating empty nodes
	 */
	public FlyweightNode(FlyweightObject fly) {
		setFlyweightObject(fly);
	}

	/**
	 * @return an int value - DataLength from FlyweightObject
	 */
	public int getDataLength() {
		return fwObject.getDataLength();
	}

	/**
	 * @return an int value - Data scale from FlyweightObject
	 */
	public int getDataScale() {
		return fwObject.getDataScale();
	}

	/**
	 * @return a String value - Data Type from FlyweightObject
	 */
	public String getDataType() {
		return fwObject.getDataType();
	}

	/**
	 * @return an int value - FieldId from FlyweightObject
	 */
	public int getFieldId() {
		return fwObject.getFieldId();
	}

	/**
	 * @return a String value - FieldName from FlyweightObject
	 */
	public String getFieldName() {
		return fwObject.getFieldName();
	}

	/**
	 * @return a String value - FieldType from FlyweightObject
	 */
	public String getFieldType() {
		return fwObject.getFieldType();
	}

	/**
	 * @return an int value - ParentFieldId from FlyweightObject
	 */
	public int getParentFieldId() {
		return fwObject.getParentFieldId();
	}

	/**
	 * @return an int value - RedefinesFieldId from FlyweightObject
	 */
	public int getRedefinesFieldId() {
		return fwObject.getRedefinesFieldId();
	}

	/**
	 * @return an int value - Offset
	 */
	public int getOffset() {
		return this.calcOffset;
	}

	/**
	 * @return an int value - Number of Occurs from Flyweight object.
	 */
	public int getNbrOfOccurs() {
		return fwObject.getNbrOfOccurs();
	}

	/**
	 * @return a boolean value - from FlyWeightObject.isOccurs().
	 */
	public boolean isOccurs() {
		return fwObject.isOccurs();
	}

	/**
	 * @return a string value - Element type from FlyweightObject.
	 */
	public String getElementType() {
		return fwObject.getElementType();
	}

	/**
	 * @return a boolean value
	 */
	public boolean isFillerElement() {
		return fwObject.isFillerElement();
	}

	public String getTagName() {
		return fwObject.getTagName();
	}

	public String toString() {
		if (getNbrOfOccurs() > 1) {
			// -------------------------------------------------
			// this code is to show a occuring field only once
			// also check CopyBookController.addChildNodes()
			// -------------------------------------------------
			// return getFieldName()+"("+getNbrOfOccurs()+")";

			String occrIndexStr = padLeadingZeros(3, getOccuranceNbr());

			return getFieldName() + "(" + occrIndexStr + ")";
		}
		return getFieldName();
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

	public static String padLeadingZeros(int targetSize, int inValue) {
		return padLeadingZeros(targetSize, Integer.toString(inValue));
	}
	/*
	 * public void toXGString(StringBuffer sb, String parentString) {
	 * FlyweightNode childNode = null; parentString = parentString + "\\" +
	 * _fwObject.getFieldName(); if (getFieldType().equals("E")) { if
	 * ((_fwObject instanceof SharedElementFlyweight) &&
	 * !_fwObject.getXgWritten()) { _fwObject.setXgWritten(true);
	 * sb.append(parentString).append("\t");
	 * sb.append(_calcOffset).append("\t");
	 * sb.append(getDataType()).append("\t");
	 * sb.append(getDataLength()).append("\n"); } else if (!(_fwObject
	 * instanceof SharedElementFlyweight)) {
	 * sb.append(parentString).append("\t");
	 * sb.append(_calcOffset).append("\t");
	 * sb.append(getDataType()).append("\t");
	 * sb.append(getDataLength()).append("\n"); } } int childPosition = 0;
	 * Iterator i = getChildren().iterator(); for (; i.hasNext();) { childNode =
	 * ((FlyweightNode) i.next()); childNode.toXGString(sb, parentString); } }
	 * public void toDebugString(StringBuffer sb, String parentString) {
	 * FlyweightNode childNode = null; parentString = parentString + "\\" +
	 * _fwObject.getFieldName(); sb.append(_fwObject.getFieldId()).append("\t");
	 * sb.append(parentString).append("\t");
	 * sb.append(_calcOffset).append("\t"); //
	 * sb.append(getDataType()).append("\t");
	 * sb.append(getDataLength()).append("\n"); int childPosition = 0; Iterator
	 * i = getChildren().iterator(); for (; i.hasNext();) { childNode =
	 * ((FlyweightNode) i.next()); childNode.toDebugString(sb, parentString); } }
	 */
}