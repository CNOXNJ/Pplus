/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.function.transformations;

import java.util.List;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.XGObject;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.BaseTransformation;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;

public class LengthOf extends BaseTransformation {

	private static final long serialVersionUID = 5503132226012350630L;

	@Override
	public int getTransformType() {
		return STRING_FUNCTION;
	}

	@Override
	public int getReturnTypeAsInt() {
		int returnType = Datatypes.NUMBER;
		return returnType;
	}

	@Override
	public int[] getParamTypesAsInt() {
		int[] paramTypes = new int[getMinParameterCount()];
		paramTypes[0] = Datatypes.STRING;
		return paramTypes;
	}

	@Override
	public String getName() {
		return "LengthOf";
	}

	@Override
	public int getParameterCount() {
		return 1;
	}

	@Override
	public int getMinParameterCount() {
		return 1;
	}

	@Override
	public int getMaxParameterCount() {
		return 1;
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
		names[0] = "input field";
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
	 * Performs the LengthOf function.
	 */
	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {
		// Parameter check.
		if ((parameterList == null) || (parameterList.size() != 1)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for LengthOf function.");
		}

		Object p1 = BaseTransformation.getSingleElement(parameterList.get(0));
		if (p1 == null) {
			// probably the element in question is absent in the input
			// in this case return 0
			return Integer.valueOf(0);
			// throw new XGException("LengthOf: Parameter 1 no value
			// specified.");
		}

		String str = p1.toString();

		return Integer.valueOf(str.length());
	}
}
