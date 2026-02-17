/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.treenodes.schema;

import java.io.Serializable;
import java.util.List;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.exceptions.XGException;

public class RootTypeNode extends ElementTypeNode implements Serializable {

	private static final long serialVersionUID = -5414776165926136477L;
	public static final String RTN_TYPE = "RootTypeNode";

	public RootTypeNode(String name) {
		super(null, name);
	}

	public ValueMutableTreeNode getValueNode(ValueMutableTreeNode visibleParent)
			throws XGException {
		//TODO check this code again
		visibleParent = new ValueMutableTreeNode(this);
		if (hasAttributes()) {
			List<BaseTypeNode> attrNodes = getAttrNodes();
			for (int i = 0; i < attrNodes.size(); i++) {
				BaseTypeNode n = attrNodes.get(i);
				n.getValueNode(visibleParent);
			}
		}

		if (hasChildren()) {
			List<BaseTypeNode> childNodes = getChildNodes();
			for (int i = 0; i < childNodes.size(); i++) {
				BaseTypeNode n = childNodes.get(i);
				ValueMutableTreeNode nodeToAdd = n.getValueNode(visibleParent);
			}
		}

		return visibleParent;
	}

	/**
	 * @see BaseTypeNode#getNodeType()
	 */
	public String getNodeType() {
		return RTN_TYPE;
	}

	public int getNode_type() {
		return Constants.ROOT_TYPE_NODE;
	}
}
