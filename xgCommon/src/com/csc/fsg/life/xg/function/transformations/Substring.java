/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.function.transformations;

import java.util.*;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.XGObject;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.XGNumber;
import com.csc.fsg.life.xg.XGString;
import com.csc.fsg.life.xg.function.BaseTransformation;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;

public final class Substring extends BaseTransformation {

	private static final long serialVersionUID = -7865514083194186967L;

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
	// public int[] getControlValues() {
	// int[] controls = new int[1];
	// controls[0] = -1; //no controlling values
	// return controls;
	// }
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
		int[] paramTypes = new int[getMinParameterCount()];
		paramTypes[0] = Datatypes.STRING;
		paramTypes[1] = Datatypes.INT;
		paramTypes[2] = Datatypes.INT;
		return paramTypes;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getName()
	 */
	@Override
	public String getName() {
		return "Substring";
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getParameterCount()
	 */
	@Override
	public int getParameterCount() {
		return 3; // fixed (originalString, beginLoc, endLoc)
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getMinParameterCount()
	 */
	@Override
	public int getMinParameterCount() {
		return 3; // fixed (originalString, beginLoc, endLoc)
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getMaxParameterCount()
	 */
	@Override
	public int getMaxParameterCount() {
		return 3; // fixed (originalString, beginLoc, endLoc)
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
		String[] types = new String[getMinParameterCount()];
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
		String[] names = new String[getMinParameterCount()];
		names[0] = "input field";
		names[1] = "startLocation";
		names[2] = "endLocation";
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
		if ((parameterList == null) || (parameterList.size() < 3)) {
			throw new XGException("Too few parameters for substring function.");
		}

		Object p1 = BaseTransformation.getSingleElement(parameterList.get(0));
		if (p1 == null) {
			throw new XGException("Substring: Parameter 1 no value specified.");
		}

		Object p2 = BaseTransformation.getSingleElement(parameterList.get(1));
		if (p2 == null) {
			throw new XGException("Substring: Parameter 2 no value specified.");
		}

		Object p3 = BaseTransformation.getSingleElement(parameterList.get(2));
		if (p3 == null) {
			throw new XGException("Substring: Parameter 3 no value specified.");
		}

		// Get the string.
		String str = p1.toString();

		// Get the starting and ending indices.
		int beginLoc = convertInput(p2);
		int endLoc = convertInput(p3);

		// Length check.
		if (endLoc > str.length()) {
			throw new XGException("End location of " + endLoc
					+ " is greater than string length for string: " + str);
		}

		// Check end is greater than start
		if (endLoc < beginLoc) {
			return "";
		}

		return str.substring(beginLoc - 1, endLoc);
	}

	/**
	 * Method convertInput.
	 * 
	 * @param Object
	 * @return Number
	 */
	private static int convertInput(Object obj) throws XGException {
		int d = -1;

		try {
			if (obj instanceof XGNumber) {
				d = ((XGNumber) obj).intValue();
			} else if (obj instanceof Number) {
				d = ((Number) obj).intValue();
			} else if (obj instanceof XGString) {
				String s = obj.toString();
				Integer dInt = new Integer(s);
				d = dInt.intValue();
			} else if (obj instanceof String) {
				Integer dInt = new Integer((String) obj);
				d = dInt.intValue();
			}
		} catch (Exception e) {
			d = -1;
		}

		// Error check.
		if (d < 0) {
			throw new XGException("invalid parameter data type: "
					+ obj.toString());
		}

		return d;
	}

}
