/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.function.transformations;

import java.util.List;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.BaseTransformation;

public final class NodeIndex extends BaseTransformation {

	private static final long serialVersionUID = 15561862465329735L;
	public static final int MIN_PARAMS = 2;
	public static final int MAX_PARAMS = 2;

	@Override
	public int getTransformType() {
		return CUSTOM_FUNCTION;
	}

	@Override
	public int getReturnTypeAsInt() {
		int returnType = Datatypes.NUMBER;
		return returnType;
	}

	@Override
	public int[] getParamTypesAsInt() {
		int[] paramTypes = new int[getMinParameterCount()];
		paramTypes[0] = Datatypes.OBJECT;
		return paramTypes;
	}

	@Override
	public String getName() {
		return "NodeIndex";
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
		names[0] = "Node-List";
		names[1] = "Node";
		return names;
	}

	/**
	 * Perform the equals function.
	 */
	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {
		// parameter
		if ((parameterList == null) || (parameterList.size() != 2)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for NodeIndex function.");
		}

		Object p1 = parameterList.get(0);
		if (p1 == null) {
			return Integer.valueOf(-1);
		}

		// Get the index.
		Object p2 = BaseTransformation.getSingleElement(parameterList.get(1));
		if (p2 == null) {
			throw new XGException("NodeIndex: Parameter 2 no value specified.");
		}

		if (p1 instanceof List) {
			List<?> theList = (List<?>) p1;
			if (theList.isEmpty()) {
				return Integer.valueOf(-1);
			}

			for (int index = 0; index < theList.size(); index++) {
				Object nextItem = theList.get(index);
				if (nextItem.equals(p2)) {
					return Integer.valueOf(index + 1);
				}
			}

			return Integer.valueOf(-1);
		}

		throw new XGException(
				"NodeIndex() function called with non-list parameter: "
						+ p1.getClass().getName());
	}
}
