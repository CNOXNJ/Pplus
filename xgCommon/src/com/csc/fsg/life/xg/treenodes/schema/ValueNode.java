package com.csc.fsg.life.xg.treenodes.schema;

import com.csc.fsg.life.common.Constants;

public class ValueNode extends BaseTypeNode {

	private static final long serialVersionUID = -7037052099959975539L;

	/**
	 * @see com.csc.fsg.life.xg.treenodes.schema.BaseTypeNode#isVisible()
	 */
	public boolean isVisible() {
		return true;
	}

	/**
	 * @see com.csc.fsg.life.xg.treenodes.schema.BaseTypeNode#getNodeType()
	 */
	public String getNodeType() {
		return Constants.VALUE_NODE;
	}

}
