/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.function.transformations;

import java.util.List;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.XGObject;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.function.BaseTransformation;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;

/**
 * RightJustify is a primitive function (f) that right justifies the input
 * string.
 */
public final class RightJustify extends BaseTransformation {

	private static final long serialVersionUID = -5974378771558283558L;

	/**
	 * @see com.csc.fsg.life.xg.function.transformations.ITransformFunction#getTransformType()
	 */
	@Override
	public int getTransformType() {
		return STRING_FUNCTION;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.transformations.ITransformFunction#getControlValues()
	 */
	@Override
	public String[] getControlValues() {
		String[] controls = null;
		return controls;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.transformations.ITransformFunction#getReturnTypeAsInt()
	 */
	@Override
	public int getReturnTypeAsInt() {
		int returnType = Datatypes.STRING;
		return returnType;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.transformations.ITransformFunction#getParamTypesAsInt()
	 */
	@Override
	public int[] getParamTypesAsInt() {
		// int[] paramTypes = new int[getMinParameterCount()];
		int[] paramTypes = new int[getMaxParameterCount()];
		paramTypes[0] = Datatypes.OBJECT;
		paramTypes[1] = Datatypes.INT;
		return paramTypes;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getName()
	 */
	@Override
	public String getName() {
		return "RightJustify";

	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getParameterCount()
	 */
	@Override
	public int getParameterCount() {
		return 2;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getMinParameterCount()
	 */
	@Override
	public int getMinParameterCount() {
		return 2;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getMaxParameterCount()
	 */
	@Override
	public int getMaxParameterCount() {
		return 2;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getReturnType()
	 */
	@Override
	public String getReturnType() {
		return Datatypes.getLabel(getReturnTypeAsInt());
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getParameterTypes()
	 */
	@Override
	public String[] getParameterTypes() {
		int[] paramTypes = getParamTypesAsInt();
		String[] types = new String[getMaxParameterCount()];
		for (int i = 0; i < types.length; i++) {
			types[i] = Datatypes.getLabel(paramTypes[i]);
		}
		return types;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getParameterNames()
	 */
	@Override
	public String[] getParameterNames() {
		// String[] names = new String[getMinParameterCount()];//temp ..sridhar
		String[] names = new String[getMaxParameterCount()];
		names[0] = "obj";
		names[1] = "size";
		return names;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getFunctionType()
	 */
	@Override
	public int getFunctionType() {
		return TRANSFORM;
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
	 * @see com.csc.fsg.life.xg.function.IFunction#process(Object)
	 */
	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {
		// Parameter check.
		if ((parameterList == null) || (parameterList.size() != 2)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for RightJustify function.");
		}

		Object p1 = BaseTransformation.getSingleElement(parameterList.get(0));
		if (p1 == null) {
			p1 = "";
		}
		String str = p1.toString();

		Object p2 = BaseTransformation.getSingleElement(parameterList.get(1));
		if (p2 == null) {
			throw new XGException(
					"RightJustify: Parameter 2 no value specified.");
		}
		String lengthStr = p2.toString();
		try {
			int length = Integer.parseInt(lengthStr);

			StringBuffer line = new StringBuffer();
			for (int i = 0; i < length - str.length(); i++) {
				line.append(" ");
			}
			line.append(str);

			return line.toString();
		} catch (NumberFormatException nfe) {
			throw new XGException("Non-numeric size parameter '" + lengthStr
					+ "'for function RightJustify.");
		}
	}

	@Override
	public String getDefaultValue() {
		return "\"\"";
	}
}
