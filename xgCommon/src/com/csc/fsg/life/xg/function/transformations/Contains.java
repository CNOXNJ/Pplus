/*
 * Modifications: Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.function.transformations;

import java.util.*;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.XGBoolean;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.function.BaseTransformation;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;

public final class Contains extends BaseTransformation {

	private static final long serialVersionUID = 7793605386847316549L;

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
		return "Contains";
	}

	@Override
	public int getParameterCount() {
		return 2;
	}

	@Override
	public int getMinParameterCount() {
		return 2;
	}

	@Override
	public int getMaxParameterCount() {
		return 2;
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

	/**
	 * Process Method for back-wards compatibility.
	 * @throws XGException 
	 */
	public static Object process(List<?> parameterList) throws XGException{
		// Remove the tree model if present.
		if (parameterList.get(parameterList.size() - 1) instanceof XGTreeModel) {
			parameterList.remove(parameterList.size() - 1);
		}

		Boolean result = (Boolean) process(null, parameterList);
		return new XGBoolean(result);
	}

	/**
	 * Perform the contains function.
	 */
	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {
		// Parameter check.
		if ((parameterList == null) || (parameterList.size() != 2)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for Contains function.");
		}

		Object p1 = BaseTransformation.getSingleElement(parameterList.get(0));
		if (p1 == null) {
			throw new XGException("Contains: Parameter 1 no value specified.");
		}

		Object p2 = BaseTransformation.getSingleElement(parameterList.get(1));
		if (p2 == null) {
			throw new XGException("Contains: Parameter 2 no value specified.");
		}

		String originalString = p1.toString();
		String searchString = p2.toString();

		boolean flag = (originalString.indexOf(searchString) > -1);
		return (flag ? Boolean.TRUE : Boolean.FALSE);
	}
}
