/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.function.transformations;

import java.util.List;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.StringHelper;
import com.csc.fsg.life.xg.XGString;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.BaseTransformation;

public final class Replace extends BaseTransformation {

	private static final long serialVersionUID = -4545217143068176621L;

	@Override
	public int getTransformType() {
		return STRING_FUNCTION;
	}

	// public int[] getControlValues() {
	// int[] controls = new int[1];
	// controls[0] = -1;
	// return controls;
	// }

	@Override
	public int getReturnTypeAsInt() {
		int returnType = Datatypes.STRING;
		return returnType;
	}

	@Override
	public int[] getParamTypesAsInt() {
		int[] paramTypes = new int[getMinParameterCount()];
		paramTypes[0] = Datatypes.STRING;
		paramTypes[1] = Datatypes.STRING;
		paramTypes[2] = Datatypes.STRING;
		return paramTypes;
	}

	@Override
	public String getName() {
		return "Replace";
	}

	@Override
	public int getParameterCount() {
		return 3;
	}

	@Override
	public int getMinParameterCount() {
		return 3;
	}

	@Override
	public int getMaxParameterCount() {
		return 3;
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
		names[0] = "field";
		names[1] = "original String";
		names[2] = "replacement String";
		return names;
	}

	@Override
	public int getFunctionType() {
		return TRANSFORM;
	}

	public static Object process(List<?> parameterList) {
		Object[] objects = new Object[parameterList.size()];
		for (int i = 0; i < parameterList.size(); i++) {
			objects[i] = parameterList.get(i);
		}
		return process(objects);
	}

	public static Object process(Object[] obj) {
		XGString output = replace(obj);
		return output;
	}

	private static XGString replace(Object[] values) {
		String field = values[0].toString();
		String originalString = values[1].toString();
		String replaceString = values[2].toString();
		return new XGString(
				StringHelper.replaceAll(field, originalString, replaceString));
	}

	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {

		// Parameter check.
		if ((parameterList == null) || (parameterList.size() < 3)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for Replace function.");
		}

		String field = getSingleElement(parameterList.get(0)).toString();
		String originalString = getSingleElement(parameterList.get(1)).toString();
		String replaceString = getSingleElement(parameterList.get(2)).toString();
		return new XGString(
				StringHelper.replaceAll(field, originalString, replaceString));
	}
}
