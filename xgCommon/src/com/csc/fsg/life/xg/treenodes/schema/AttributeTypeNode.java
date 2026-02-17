package com.csc.fsg.life.xg.treenodes.schema;

import com.csc.fsg.life.common.*;
import java.io.*;

public class AttributeTypeNode extends BaseTypeNode implements Serializable {

	private static final long serialVersionUID = 1756572910988271284L;

	public AttributeTypeNode(BaseTypeNode parent) {
		setParent(parent);
	}

	public boolean isAttribute() {
		return true;
	}

	public String toString() {
		return "@" + getName();
	}

	public boolean isEditable() {
		return true;
	}

	public boolean isVisible() {
		return true;
	}

	/**
	 * @see BaseTypeNode#getNodeType()
	 */
	public String getNodeType() {
		return Constants.ATTRIBUTE_NODE_TYPE;
	}

	public int getNode_type() {
		return Constants.ATTR_TYPE_NODE;
	}

	public String getPath() {
		String path = "/";
		if (getNode_type() != Constants.ROOT_TYPE_NODE) {
			path = getNextVisibleParent().getPath();
			path = path + "/@" + getName();
		} else {
			path = "/@" + getName();
		}
		return path;
	}
}
