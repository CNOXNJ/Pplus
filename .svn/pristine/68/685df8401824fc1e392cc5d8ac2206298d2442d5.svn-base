/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.function.transformations;

import java.util.List;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.XGBoolean;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.BaseTransformation;

public final class StartsWith extends BaseTransformation {

	private static final long serialVersionUID = 1505142535564943108L;
	public static final int MIN_PARAMS = 2;
	public static final int MAX_PARAMS = 2;

	@Override
	public int getTransformType() {
		return LOGICAL_FUNCTION;
	}

	@Override
	public int getReturnTypeAsInt() {
		int returnType = Datatypes.BOOLEAN;
		return returnType;
	}

	@Override
	public int[] getParamTypesAsInt() {
		int[] paramTypes = new int[getMinParameterCount()];
		paramTypes[0] = Datatypes.OBJECT;
		paramTypes[1] = Datatypes.OBJECT;
		return paramTypes;
	}

	@Override
	public String getName() {
		return "StartsWith";
	}

	@Override
	public int getParameterCount() {
		return 2; // fixed(originalString and the searchString)
	}

	@Override
	public int getMinParameterCount() {
		return MIN_PARAMS; // //fixed(originalString and the searchString)
	}

	@Override
	public int getMaxParameterCount() {
		return MAX_PARAMS; // //fixed(originalString and the searchString)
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
		names[0] = "input String";
		names[1] = "search String";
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

		Boolean result = (Boolean) process(null, parameterList);
		return new XGBoolean(result);
	}

	/**
	 * Perform the startswith function.
	 */
	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {
		// Parameter check.
		if ((parameterList == null) || (parameterList.size() != 2)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for StartsWith function.");
		}

		Object p1 = BaseTransformation.getSingleElement(parameterList.get(0));
		if (p1 == null) {
			// incase of missing (input) element return false;
			return Boolean.FALSE;
		}

		Object p2 = BaseTransformation.getSingleElement(parameterList.get(1));
		if (p2 == null) {
			throw new XGException("StartsWith: Parameter 2 no value specified.");
		}

		String originalString = p1.toString();
		String startsWithString = p2.toString();

		boolean flag = originalString.startsWith(startsWithString);
		return (flag ? Boolean.TRUE : Boolean.FALSE);
	}

}
