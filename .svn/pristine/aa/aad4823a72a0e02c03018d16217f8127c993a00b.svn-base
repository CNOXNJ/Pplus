package com.csc.fsg.life.xg.function.transformations;

import java.util.*;

import javax.swing.tree.*;

import com.csc.fsg.life.common.*;
import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.exceptions.*;
import com.csc.fsg.life.xg.function.*;

public final class GetParentNode extends BaseTransformation {

	private static final long serialVersionUID = -6253129990894079379L;
	public static final int MIN_PARAMS = 1;
	public static final int MAX_PARAMS = 1;

	@Override
	public int getTransformType() {
		return CUSTOM_FUNCTION;
	}

	@Override
	public int getReturnTypeAsInt() {
		int returnType = Datatypes.OBJECT;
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
		return "GetParentNode";
	}

	@Override
	public int getParameterCount() {
		return 1; // fixed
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
		names[0] = "Node";
		return names;
	}

	/**
	 * Perform the equals function.
	 */
	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {
		// parameter
		if ((parameterList == null) || (parameterList.size() != 1)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for GetParentNode function.");
		}

		Object p1 = parameterList.get(0);
		if (p1 == null || (p1 instanceof List && ((List<?>) p1).size() == 0)) {
			return null;
		}
		TreeNode currentNode = (TreeNode) BaseTransformation.getSingleElement(p1);
		return currentNode.getParent();
	}
}
