package com.csc.fsg.life.xg.copybook.translator.tree.composite;

import java.io.Serializable;
import java.util.*;

import com.csc.fsg.life.tools.copybook.model.FieldDefinitionEntry;
import com.csc.fsg.life.xg.copybook.translator.tree.flyweight.FlyweightFactory;
import com.csc.fsg.life.xg.copybook.translator.tree.flyweight.SharedFlyweight;

/**
 * RootNode.java This class extends from CopyBookNode
 * 
 * @author Raghu G. Created on December 10, 2001
 */
public class RootNode extends CopyBookNode implements Serializable {

	private static final long serialVersionUID = -7227064907864542804L;

	// created by CopyBookTree
	// is passed FDEs
	// build itself
	// calls addChildren
	// addChildren iterated the FDEs looking for field_id==parent_field_id
	// if found adds them as this children
	// passes the FDEs to the children
	private String copyBookName;

	private String rootLabel;

	/**
	 * @param constructor for this class that takes in 3 paramters.
	 */
	public RootNode(String copyBookName, List<FieldDefinitionEntry> fdeAL,
			FlyweightFactory fwFactory) {

		this.copyBookName = copyBookName;
		rootLabel = copyBookName + "(00)";

		FieldDefinitionEntry fde = null;
		Map<String, Object> h = new HashMap<String, Object>();

		// donot change fdeAL.size() to int size = fdeAL.size();
		for (int i = 0; !fdeAL.isEmpty(); i++) {
			i = 0;
			fde = fdeAL.get(i);

			if (fde.getFieldId() == fde.getParentFieldId()) {
				Utils.fillKey(h, fde);
				h.put("fwFactory", fwFactory);
				h.put("fdeAL", fdeAL);

				FlyweightNode fwNode = null;
				fwNode = new FlyweightNode(h);

				FlyweightNode occursNode = null;

				for (int j = 1; j <= fde.getNbrOfOccurs(); j++) {
					occursNode = fwNode.copyNode();
					occursNode.setParentNode(this);
					occursNode.setOccuranceNbr(j);

					if (j > 1) {
						occursNode.setAdjustedFieldId(occursNode.getFieldId()
								+ j);
					}

					getChildren().add(occursNode);
				}

				h.clear();
			}

		}
		// setFirstOccurIDAndLength();
		// setFirstOccurRelativePosition();
	}

	public void setFirstOccurRelativePosition() {
		FlyweightNode childNode = null;
		int occuranceNumber = -1;

		Iterator<FlyweightNode> i = getChildren().iterator();
		for (; i.hasNext();) {
			childNode = i.next();

			if (childNode.firstOccuranceID == childNode.getFieldId()) {
				occuranceNumber = childNode.getOccuranceNbr();
				childNode.setFirstOccursRelativePosition(occuranceNumber);
			} else {
				childNode.setFirstOccursRelativePosition(occuranceNumber);
			}
		}
	}

	public void setFirstOccurIDAndLength() {
		FlyweightNode childNode = null;
		int id = -1;
		int length = -1;
		Iterator<FlyweightNode> i = getChildren().iterator();
		for (; i.hasNext();) {
			childNode = i.next();

			if (childNode.fwObject instanceof SharedFlyweight) {
				id = childNode.fwObject.getFieldId();
				length = childNode.getDataLength();
				childNode.setFirstOccurIDAndLength(id, length);

			} else {
				// if null dig deeper into the tree
				childNode.setFirstOccurIDAndLength(id, length);
			}
		}
	}

	public void toString(StringBuffer sb) {

		sb.append(copyBookName).append("\tNA\tNA").append("\n");
		FlyweightNode childNode = null;

		Iterator<FlyweightNode> i = getChildren().iterator();
		for (; i.hasNext();) {
			childNode = i.next();
			childNode.toString(sb, 2);
		}
	}

	public void toString(StringBuffer sb, int level) {
	}

	public void calculateOffsets() {

		FlyweightNode childNode = null;

		Iterator<FlyweightNode> i = getChildren().iterator();
		for (; i.hasNext();) {
			childNode = i.next();
			childNode.calculateOffsets();
		}
	}

	/**
	 * @return a string value
	 */

	public String getDataType() {
		return null;
	}

	public String toString() {
		return rootLabel;
	}

	public String getRootLabel() {
		return rootLabel;
	}

	public void setRootLabel(String rootLabel) {
		this.rootLabel = rootLabel;
	}

	/**
	 * Returns the _copyBookName.
	 * 
	 * @return String
	 */
	public String getCopyBookName() {
		return copyBookName;
	}
}