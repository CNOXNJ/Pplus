package com.csc.fsg.life.xg.function;

import java.io.Serializable;
import java.util.List;

import com.csc.fsg.life.xg.exceptions.XGException;

public abstract class BaseTransformation extends BaseFunction implements
		Serializable {

	private static final long serialVersionUID = 8448806794192643986L;

	public String[] getControlValues() {
		return new String[0];
	}

	public int getFunctionType() {
		return TRANSFORM;
	}

	public String getDefaultValue() {
		return DEFAULT_VALUE;
	}

	public abstract int getTransformType();

	public boolean isPathType() {
		return false;
	}

	public static boolean getBoolean(Object v) throws XGException {
		if (v instanceof Boolean)
			return ((Boolean) v).booleanValue();

		if (v == null)
			return false;

		String val = v.toString();
		if (val.equalsIgnoreCase("true"))
			return true;
		if (val.equalsIgnoreCase("false"))
			return false;

		throw new XGException("Unable to convert value '" + val
				+ "' to boolean.");
	}

	public static Object getSingleElement(Object v) throws XGException {
		if (v instanceof List) {
			List<?> l = (List<?>) v;

			if (l.size() == 0)
				return null;

			if (l.size() > 1)
				throw new XGException("List has too many entries: " + l.size());

			return l.get(0);
		}
		return v;
	}
}
