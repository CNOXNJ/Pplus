/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.function.transformations;

import java.util.*;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.XGObject;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.function.BaseTransformation;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;

public final class LeftFillDecimal extends BaseTransformation {

	private static final long serialVersionUID = -7674949970136200075L;

	@Override
	public int getTransformType() {
		return STRING_FUNCTION;
	}

	@Override
	public int getReturnTypeAsInt() {
		int returnType = Datatypes.STRING;
		return returnType;
	}

	@Override
	public int[] getParamTypesAsInt() {
		int[] paramTypes = new int[getMinParameterCount()];
		paramTypes[0] = Datatypes.OBJECT;
		paramTypes[1] = Datatypes.INT;
		paramTypes[2] = Datatypes.CHAR;
		return paramTypes;
	}

	@Override
	public String getName() {
		return "LeftFillDecimal";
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
		names[0] = "Object";
		names[1] = "length";
		names[2] = "replacing character";
		return names;
	}

	/**
	 * Process Method for back-wards compatibility.
	 * @throws XGException 
	 */
	public static Object process(List<?> parameterList) throws XGException {
		// Remove the tree model if present.
		if (parameterList.get(parameterList.size() - 1) instanceof XGTreeModel) {
			parameterList.remove(parameterList.size() - 1);
		}

		Object result = process(null, parameterList);
		if (result == null) {
			return null;
		}
		return new XGObject(result);
	}

	/**
	 * Performs the LeftFill operation.
	 */
	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {
		// Parameter check.
		if ((parameterList == null) || (parameterList.size() != 3)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for LeftFill function.");
		}

		Object p1 = BaseTransformation.getSingleElement(parameterList.get(0));
		Object p2 = BaseTransformation.getSingleElement(parameterList.get(1));
		Object p3 = BaseTransformation.getSingleElement(parameterList.get(2));

		if (p2 == null) {
			throw new XGException("LeftFill: Parameter 2 no value specified.");
		}

		if (p3 == null) {
			throw new XGException(
					"LeftFill: Parameter 3 no value specified for filling character.");
		}

		String lengthStr = p2.toString();
		String fillChar = p3.toString().substring(0, 1);

		if (p1 == null) {
			// if the field in context is absent in the input
			// fill the complete length with the filling character specified
			p1 = fillChar;
		}

		String str = p1.toString();

		try {
			int length = Integer.parseInt(lengthStr);

			int decIndex = str.indexOf(".");
			if (decIndex == -1) {
				return str;
			}

			String strBeforeDec = str.substring(0, decIndex);
			String strAfterDec = str.substring(decIndex + 1);

			StringBuffer line = new StringBuffer();
			for (int i = 0; i < length - strBeforeDec.length(); i++) {
				line.append(fillChar);
			}

			line.append(strBeforeDec);
			line.append(".");
			line.append(strAfterDec);

			return line.toString();
		} catch (NumberFormatException nfe) {
			throw new XGException("Non-numeric size parameter '" + lengthStr
					+ "'for function LeftFill.");
		}
	}
}
