package com.csc.fsg.life.xg.function;

import java.io.Serializable;

public abstract class BaseTranslation extends BaseFunction implements
		Serializable {

	private static final long serialVersionUID = -4459832685726295874L;

	public int getFunctionType() {
		return TRANSLATE;
	}

	public String[] getControlValues() {
		return null;
	}

	public String getDefaultValue() {
		return "NIL";
	}

	public boolean isPathType() {
		return false;
	}
}
