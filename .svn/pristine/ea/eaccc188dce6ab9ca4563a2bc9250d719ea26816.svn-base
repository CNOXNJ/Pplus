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

public class IndexOf extends BaseTransformation {

	private static final long serialVersionUID = -4526596221557715445L;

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
		return "IndexOf";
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
		names[0] = "input field";
		names[1] = "search string";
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
		if ((parameterList == null) || (parameterList.size() != 2)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for LengthOf function.");
		}

		Object p1 = BaseTransformation.getSingleElement(parameterList.get(0));
		String inValue = null;
		if (p1 == null) {
			// probably the element in question is absent in the input
			p1 = "";
		}
		Object p2 = BaseTransformation.getSingleElement(parameterList.get(1));
		String str = null;
		if (p2 == null) {
			// probably the element in question is absent in the input
			throw new XGException("search string missing");
		}

		inValue = p1.toString();
		str = p2.toString();

		int index = inValue.indexOf(str);

		// increment it by 1 and return the value
		return Integer.valueOf(index);
	}

}
