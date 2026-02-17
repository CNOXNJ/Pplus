package com.csc.fsg.life.xg.function.transformations;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.function.BaseTransformation;

abstract public class ComparisonTransformation extends BaseTransformation {

	private static final long serialVersionUID = 4195158646416472458L;
	public static final int MIN_PARAMS = 2;
	public static final int MAX_PARAMS = 2;

	@Override
	public String getName() {
		String name = getClass().getName();
		int idx = name.lastIndexOf(".");
		if (idx < 0) {
			return name;
		}
		return name.substring(idx + 1);
	}

	@Override
	public int getTransformType() {
		return LOGICAL_FUNCTION;
	}

	@Override
	public int getReturnTypeAsInt() {
		int returnType = Datatypes.BOOLEAN;
		return returnType;
	}

	@Override
	public int[] getParamTypesAsInt() {
		int[] paramTypes = new int[getMinParameterCount()];
		paramTypes[0] = Datatypes.OBJECT;
		paramTypes[1] = Datatypes.OBJECT;
		return paramTypes;
	}

	@Override
	public int getParameterCount() {
		return 2; // fixed
	}

	@Override
	public int getMinParameterCount() {
		return MIN_PARAMS;
	}

	@Override
	public int getMaxParameterCount() {
		return MAX_PARAMS;
	}

	@Override
	public String getReturnType() {
		return Datatypes.getLabel(getReturnTypeAsInt());
	}

	@Override
	public String[] getParameterTypes() {
		int[] paramTypes = getParamTypesAsInt();
		String[] types = new String[getMinParameterCount()];
		for (int i = 0; i < types.length; i++) {
			types[i] = Datatypes.getLabel(paramTypes[i]);
		}
		return types;
	}

	@Override
	public String[] getParameterNames() {
		String[] names = new String[getMinParameterCount()];
		names[0] = "Argument 1";
		names[1] = "Argument 2";
		return names;
	}

	protected static boolean isBooleanString(Object obj) {
		boolean returnVal = false;
		if (obj instanceof String) {
			String value = obj.toString();
			if (value.equalsIgnoreCase("true")
					|| value.equalsIgnoreCase("false")) {
				returnVal = true;
			} else {
				returnVal = false;
			}
		}
		return returnVal;
	}
}
