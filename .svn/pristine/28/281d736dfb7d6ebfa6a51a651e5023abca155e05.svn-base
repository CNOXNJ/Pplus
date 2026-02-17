package com.csc.fsg.life.xg.treenodes.schema;

import java.io.Serializable;

import com.csc.fsg.life.common.Constants;

public class ElementTypeNode extends BaseTypeNode implements Serializable {

	private static final long serialVersionUID = 3300741833236366001L;

	public ElementTypeNode(BaseTypeNode parent, String name) {
		setParent(parent);
		setName(name);
	}

	public boolean isVisible() {
		return true;
	}

	/**
	 * @see BaseTypeNode#getNodeType()
	 */
	public String getNodeType() {
		return Constants.ELEMENT_NODE_TYPE;
	}

	public int getNode_type() {
		return Constants.ELEMENT_TYPE_NODE;
	}

	public String getPath() {
		String path = "/";
		if (getNode_type() != Constants.ROOT_TYPE_NODE) {
			path = getNextVisibleParent().getPath();
			path = path + "/" + getName();
		} else {
			path = "/" + getName();
		}
		return path;
	}

}
