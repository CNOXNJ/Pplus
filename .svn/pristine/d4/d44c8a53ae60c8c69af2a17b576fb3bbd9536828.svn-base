package com.csc.fsg.life.xg.copybook.output.include.tree;

import java.io.Serializable;
import java.util.*;

import com.csc.fsg.life.xg.copybook.translator.tree.composite.CopyBookNode;
import com.csc.fsg.life.xg.copybook.translator.tree.composite.FlyweightNode;

/**
 * IncludeNode.java
 *
 * @author Raghu G. Created on February 28, 2002
 */

public class IncludeNode implements Comparable<IncludeNode>, Serializable {

	private static final long serialVersionUID = 108165850099803215L;
	private CopyBookNode cNode;
	private TreeSet<IncludeNode> children;
	private IncludeNode parent;

	public IncludeNode(CopyBookNode c) {
		children = new TreeSet<IncludeNode>();
		cNode = c;
		process(c);
	}

	public String getFieldType() {
		return cNode.getFieldType();
	}

	public Set<IncludeNode> getChildren() {
		return children;
	}

	public String getDataType() {
		return cNode.getDataType();
	}

	public int getDataScale() {
		return cNode.getDataScale();
	}

	public int getCalcOffset() {
		return cNode.getCalcOffset();
	}

	public int getDataLength() {
		return cNode.getDataLength();
	}

	public String getFieldName() {
		return cNode.getFieldName();
	}

	public boolean isOccurs() {
		return cNode.isOccurs();
	}

	public int getFirstOccuranceID() {
		return cNode.getFirstOccuranceID();
	}

	public int getFieldId() {
		return cNode.getFieldId();
	}

	public int getOccuranceNbr() {
		return cNode.getOccuranceNbr();
	}

	public int getAdjustedFieldId() {
		return cNode.getAdjustedFieldId();
	}

	public boolean isFillerElement() {
		return cNode.isFillerElement();
	}

	public String getElementType() {
		return cNode.getElementType();
	}

	public boolean isFiller() {
		return cNode.isFiller();
	}

	private void process(CopyBookNode cbNode) {
		Set<FlyweightNode> childrenOfCbNode = cbNode.getChildren();
		// possible exceptions to be put in.
		if (childrenOfCbNode != null) {
			for (FlyweightNode cbNodeChild : childrenOfCbNode) {
				if (cbNodeChild != null) {
					IncludeNode in = new IncludeNode(cbNodeChild);

					children.add(in);
					in.setParent(this);
				}
			}
		}
	}

	public String getTagName() {
		return cNode.getTagName();
	}

	public int compareTo(IncludeNode includeNode) {
		CopyBookNode copyBookNode = includeNode.cNode;

		if (cNode.getAdjustedFieldId() == -2) {
			return cNode.getFieldId() - copyBookNode.getFieldId();
		}
		int iVal = cNode.getAdjustedFieldId() - copyBookNode.getAdjustedFieldId();
		if (iVal <= 0) {
			// non-positive difference may mean that a current occuring
			// group/fields'
			// adjusted ID might overlap with the one of the previous occuring
			// groups'
			// adjusted field ID. so, check if the comparison is happening
			// between the
			// same group occurences or not
			if (cNode.getFieldId() != copyBookNode.getFieldId()) {
				return 1;
			}
		}
		return iVal;

	}

	public IncludeNode getParent() {
		return parent;
	}

	public void setParent(IncludeNode _parent) {
		this.parent = _parent;
	}

	public int getRedefinesFieldId() {
		if (cNode instanceof FlyweightNode) {
			return ((FlyweightNode) cNode).getRedefinesFieldId();
		}
		return -1;
	}

	public CopyBookNode getCopyBookNode() {
		return cNode;
	}
}
