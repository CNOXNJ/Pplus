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

public final class Concat extends BaseTransformation {

	private static final long serialVersionUID = -650618004215409114L;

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
		int[] paramTypes = new int[getMaxParameterCount()];
		paramTypes[0] = Datatypes.STRING;
		paramTypes[1] = Datatypes.OBJECT;
		paramTypes[2] = Datatypes.OBJECT;
		paramTypes[3] = Datatypes.OBJECT;
		paramTypes[4] = Datatypes.OBJECT;

		return paramTypes;
	}

	@Override
	public String getName() {
		return "Concat";
	}

	@Override
	public int getParameterCount() {
		return -1;
	}

	public static final int MIN_PARAMS = 3;

	@Override
	public int getMinParameterCount() {
		return MIN_PARAMS;
	}

	@Override
	public int getMaxParameterCount() {
		return 5;
	}

	@Override
	public String getReturnType() {
		return Datatypes.getLabel(getReturnTypeAsInt());
	}

	@Override
	public String[] getParameterTypes() {
		int[] paramTypes = getParamTypesAsInt();
		String[] types = new String[getMaxParameterCount()];
		for (int i = 0; i < types.length; i++) {
			types[i] = Datatypes.getLabel(paramTypes[i]);
		}
		return types;
	}

	@Override
	public String[] getParameterNames() {
		String[] names = new String[getMaxParameterCount()];
		names[0] = "delimiter";
		for (int i = 1; i < names.length; i++) {
			names[i] = "obj";
		}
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
	 * Processes a concat operation.
	 */
	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {
		if (parameterList.size() < MIN_PARAMS) {
			throw new XGException("Too few parameters for concat function.");
		}

		// Get the delimeter, always the first parameter.
		Iterator<?> itt = parameterList.iterator();

		Object p1 = BaseTransformation.getSingleElement(itt.next());
		if (p1 == null) {
			throw new XGException("Concat: Delimter not specified.");
		}

		String delim = p1.toString();

		// Build a string array of parameters
		String[] values = new String[parameterList.size() - 1];
		int i = 0;
		for (; itt.hasNext(); i++) {
			// Get the next parameter.
			Object nextParam = BaseTransformation.getSingleElement(itt.next());
			if (nextParam == null) {
				nextParam = "";
			}
			String nextValue = nextParam.toString();
			values[i] = nextValue;
		}

		// Now process the parameters.
		StringBuffer line = new StringBuffer();
		i = 0;
		for (; i < values.length; i++) {
			String nextVal = values[i];

			// Special processing if this value is empty.
			if (nextVal.length() == 0) {
				// Check the rest of the values,
				// if all are empty then bail.
				boolean allEmpty = true;
				for (int j = i + 1; j < values.length; j++) {
					String checkVal = values[j];
					if (checkVal.length() > 0) {
						allEmpty = false;
						break;
					}
				}
				if (allEmpty) {
					break;
				}
			}

			// Otherwise we have more data so append the delimiter
			// and the value and continue.
			if (i != 0) {
				line.append(delim);
			}
			line.append(nextVal);
		}
		return line.toString();
	}

	@Override
	public String getDefaultValue() {
		return "\"\"";
	}
}
