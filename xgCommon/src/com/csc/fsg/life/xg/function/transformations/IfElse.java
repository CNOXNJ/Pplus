package com.csc.fsg.life.xg.function.transformations;

import java.util.List;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.BaseTransformation;

public final class IfElse extends BaseTransformation {

	private static final long serialVersionUID = 1975819632385465517L;
	public static final int MIN_PARAMS = 3;
	public static final int MAX_PARAMS = 3;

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
		paramTypes[1] = Datatypes.OBJECT;
		paramTypes[2] = Datatypes.OBJECT;
		return paramTypes;
	}

	@Override
	public String getName() {
		return "IfElse";
	}

	@Override
	public int getParameterCount() {
		return 3; // fixed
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
		names[0] = "Condition";
		names[1] = "True-Value";
		names[2] = "False-Value";
		return names;
	}

	/**
	 * Perform the IFElse function.
	 */
	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {
		// parameter
		if ((parameterList == null) || (parameterList.size() != 3)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for IfElse function.");
		}

		Object p1 = BaseTransformation.getSingleElement(parameterList.get(0));
		if (p1 == null) {
			p1 = Boolean.FALSE;
		}

		Object p2 = parameterList.get(1);
		Object p3 = parameterList.get(2);

		if (getBoolean(p1)) {
			return p2;
		}
		return p3;
	}
}
