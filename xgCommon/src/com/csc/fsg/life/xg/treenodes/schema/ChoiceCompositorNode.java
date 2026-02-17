package com.csc.fsg.life.xg.treenodes.schema;

import java.io.Serializable;

import com.csc.fsg.life.common.Constants;

public class ChoiceCompositorNode extends BaseTypeNode implements Serializable {

	private static final long serialVersionUID = 6033151588179723324L;
	public static final String CCN_TYPE = "ChoiceCompositorNode";

	// hold a reference to the parent choice node.
	// to determine the stopping while setting the

	public boolean isVisible() {
		return false;
	}

	/**
	 * @see BaseTypeNode#getNodeType()
	 */
	public String getNodeType() {
		return CCN_TYPE;
	}

	public int getNode_type() {
		return Constants.CHOICE_COMPOSITOR_NODE;
	}
}
