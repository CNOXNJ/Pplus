/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.function.transformations;

import java.util.Iterator;
import java.util.List;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.XGObject;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.XGNumber;
import com.csc.fsg.life.xg.XGString;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.BaseTransformation;

public final class Divide extends BaseTransformation {

	private static final long serialVersionUID = 618510379615539106L;
	public static final int MIN_PARAMS = 2;
	public static final int MAX_PARAMS = 2;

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

		return paramTypes;
	}

	@Override
	public String getName() {
		return "Divide";
	}

	@Override
	public int getParameterCount() {
		return 2; // fixed number of parameters
	}

	@Override
	public int getMinParameterCount() {
		return MIN_PARAMS; // fixed number of parameters
	}

	@Override
	public int getMaxParameterCount() {
		return MAX_PARAMS; // fixed number of parameters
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
		// for (int i = 0; i < names.length; i++) {

		names[0] = "Dividend";
		names[1] = "Divisor";
		// }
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
	 * Perform the devide function.
	 */
	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {

		// Parameter check.
		if ((parameterList == null) || (parameterList.size() != 2)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for Contains function.");
		}

		// Build a Double array of parameters
		Iterator<?> itt = parameterList.iterator();
		double[] values = new double[parameterList.size()];
		int i = 0;
		for (; itt.hasNext(); i++) {
			// Get the next parameter.
			Object nextParam = BaseTransformation.getSingleElement(itt.next());

			if (nextParam == null) {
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
				nextValue = new Double((String) nextParam).doubleValue();
			}

			values[i] = nextValue;
		}

		double div_value = 0;
		div_value = values[0] / values[1];

		return new Double(div_value);
	}
}
