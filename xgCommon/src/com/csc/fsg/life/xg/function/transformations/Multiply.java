/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.function.transformations;

import java.math.BigDecimal;
import java.util.*;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.*;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.BaseTransformation;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.utils.Converter;

public final class Multiply extends BaseTransformation {

	private static final long serialVersionUID = -2687042097996490618L;
	public static final int MIN_PARAMS = 2;
	public static final int MAX_PARAMS = 5;

	@Override
	public int getTransformType() {
		return MATH_FUNCTION;
	}

	@Override
	public String[] getControlValues() {
		String[] controls = null;
		return controls;
	}

	@Override
	public int getReturnTypeAsInt() {
		int returnType = Datatypes.NUMBER;
		return returnType;
	}

	@Override
	public int[] getParamTypesAsInt() {
		// int[] paramTypes = new int[getMinParameterCount()];
		int[] paramTypes = new int[getMaxParameterCount()];

		paramTypes[0] = Datatypes.NUMBER;
		paramTypes[1] = Datatypes.NUMBER;
		paramTypes[2] = Datatypes.NUMBER;
		paramTypes[3] = Datatypes.NUMBER;
		paramTypes[4] = Datatypes.NUMBER;

		return paramTypes;
	}

	@Override
	public String getName() {
		return "Multiply";
	}

	@Override
	public int getParameterCount() {
		return -1; // variable
	}

	@Override
	public int getMinParameterCount() {
		return MIN_PARAMS;
	}

	@Override
	public int getMaxParameterCount() {
		// return -1; //infinite
		return MAX_PARAMS; // temp ..sridhar
	}

	@Override
	public String getReturnType() {
		return Datatypes.getLabel(getReturnTypeAsInt());
	}

	@Override
	public String[] getParameterTypes() {
		int[] paramTypes = getParamTypesAsInt();
		// String[] types = new String[getMinParameterCount()];
		String[] types = new String[getMaxParameterCount()];
		for (int i = 0; i < types.length; i++) {
			types[i] = Datatypes.getLabel(paramTypes[i]);
		}
		return types;
	}

	@Override
	public String[] getParameterNames() {
		// String[] names = new String[getMinParameterCount()];
		String[] names = new String[getMaxParameterCount()];
		for (int i = 0; i < names.length; i++) {
			names[i] = "number";
		}
		return names;
	}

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
	 * Perform the minimum function.
	 */
	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {

		// Parameter check.
		if ((parameterList == null) || (parameterList.size() < 2)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for Multiply function.");
		}

		// Build a Double array of parameters
		Iterator<?> itt = parameterList.iterator();
		// double values[] = new double[parameterList.size()];
		Object[] values = new Object[parameterList.size()];
		int i = 0;
		for (; itt.hasNext(); i++) {
			// Get the next parameter.
			Object nextParam = getSingleElement(itt.next());
			if (nextParam == null || nextParam.toString().trim().length() == 0) {
				nextParam = new Double(0);
			}
			double nextValue = 0;
			if (nextParam instanceof XGNumber) {
				nextValue = ((XGNumber) nextParam).doubleValue();
			} else if (nextParam instanceof Number) {
				nextValue = ((Number) nextParam).doubleValue();
			} else if (nextParam instanceof XGString) {
				String s = nextParam.toString();
				nextValue = new Double(s).doubleValue();
			} else if (nextParam instanceof String) {
				if (nextParam.toString().equals(DEFAULT_VALUE)) {
					nextValue = 1.0;
				} else {
					nextValue = new Double((String) nextParam).doubleValue();
				}
			}

			values[i] = "" + nextValue;
		}

		return multiply(values);
	}

	private static Double multiply(Object[] values) {

		BigDecimal productNum = new BigDecimal("1.0");

		for (Object element : values) {
			productNum = productNum.multiply(new BigDecimal(element.toString()));
		}
		return Converter.wrapPrimitive(productNum.doubleValue());
	}
}
