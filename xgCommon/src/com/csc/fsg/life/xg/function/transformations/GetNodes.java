package com.csc.fsg.life.xg.function.transformations;

import java.util.List;

import javax.swing.tree.TreeNode;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.BaseTransformation;

public final class GetNodes extends BaseTransformation {

	private static final long serialVersionUID = -1744197038418620274L;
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
		return "GetNodes";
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
		names[0] = "Path";
		return names;
	}

	@Override
	public boolean isPathType() {
		return true;
	}

	/**
	 * Perform the GetNodes function.
	 */
	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {
		// parameter
		if ((parameterList == null) || (parameterList.size() != 1)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for GetNodes function.");
		}

		Object p1 = BaseTransformation.getSingleElement(parameterList.get(0));
		if (p1 == null) {
			throw new XGException("GetNodes: Parameter 1 no value specified.");
		}

		String path = p1.toString();

		List<TreeNode> nodes = context.findNodeObjects(path);
		return nodes;
	}
}
