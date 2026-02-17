/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.function.transformations;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.BaseTransformation;
import com.csc.fsg.life.xg.utils.Tokenizer;

public final class ListNotContains extends BaseTransformation {

	private static final long serialVersionUID = -4013758640543983917L;

	/**
	 * @see com.csc.fsg.life.xg.function.transformations.ITransformFunction#getTransformType()
	 */
	@Override
	public int getTransformType() {
		return LOGICAL_FUNCTION;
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
		int returnType = Datatypes.BOOLEAN;
		return returnType;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.transformations.ITransformFunction#getParamTypesAsInt()
	 */
	@Override
	public int[] getParamTypesAsInt() {
		int[] paramTypes = new int[getMinParameterCount()];
		paramTypes[0] = Datatypes.OBJECT;
		paramTypes[1] = Datatypes.OBJECT;
		return paramTypes;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getName()
	 */
	@Override
	public String getName() {
		return "ListNotContains";
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getParameterCount()
	 */
	@Override
	public int getParameterCount() {
		return 2; // fixed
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
		names[0] = "String";
		names[1] = "comma separated list";
		return names;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getFunctionType()
	 */

	@Override
	public int getFunctionType() {
		return TRANSFORM;
	}

	public static Object process(IXGContext context, List<?> parameterList) 
			throws XGException {
		
		// Parameter check.
		if ((parameterList == null) || (parameterList.size() < 2)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for ListNotContains function.");
		}

		Object param1 = parameterList.get(0);
		Object param2 = getSingleElement(parameterList.get(1));

		// If no value, then it certainly doesn't
		// contain the value.
		if (param1 == null) {
			return Boolean.TRUE;
		}

		if (param2 != null) {
			String csvs = param2.toString().trim();

			Tokenizer tokenizer = new Tokenizer(csvs, ",");

			List<String> tokens = new ArrayList<String>();
			while (tokenizer.hasMoreTokens()) {
				Object token = tokenizer.nextToken();
				tokens.add(token.toString().trim());
			}

			// If param1 isn't a list, make it one.
			List values = null;
			if (param1 instanceof List) {
				values = (List) param1;
			} else {
				values = new ArrayList();
				values.add(param1);
			}

			// See if any of the provided values are in the list.
			for (Iterator itt = values.iterator(); itt.hasNext();) {
				String value = itt.next().toString();
				if (tokens.contains(value)) {
					return Boolean.valueOf(false);
				}
			}
			return Boolean.valueOf(true);
		}
		throw new XGException("Required parameter is null");
	}
}
