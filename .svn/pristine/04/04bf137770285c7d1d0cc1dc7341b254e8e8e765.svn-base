/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.function.transformations;

import java.util.*;

import javax.swing.tree.TreeNode;

import org.apache.commons.logging.*;

import com.csc.fsg.life.common.*;
import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.exceptions.*;
import com.csc.fsg.life.xg.function.*;
import com.csc.fsg.life.xg.treenodes.*;

public final class GetExtraPropsValue extends BaseTransformation {

	private static final long serialVersionUID = -9153376684894410229L;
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
		return "GetExtraPropsValue";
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
		return false;
	}

	/**
	 * Perform the equals function.
	 */
	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {
		final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
		// parameter
		if ((parameterList == null) || (parameterList.size() != 1)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for GetExtraPropsValue function.");
		}

		Object p1 = BaseTransformation.getSingleElement(parameterList.get(0));
		if (p1 == null) {
			throw new XGException(
					"GetExtraPropsValue: Parameter 1 no value specified.");
		}

		String path = p1.toString();

		List<TreeNode> primaries = context.getPrimary();
		if (primaries.isEmpty()) {
			return "";
		}
		if (primaries.size() > 1) {
			log.warn("Morethan one primary found in GetExtraPropsValue()");
		}
		XGTreeNode primNode = (XGTreeNode) primaries.get(0);
		XGTreeNode rootCopybookNode = (XGTreeNode) primNode.getParent();
		if (rootCopybookNode == null) {
			return "";
		}
		// rootCopybookNode = primNode;
		XGTreeNode root = primNode;
		while (true) {
			if (!(rootCopybookNode.toString().equalsIgnoreCase("Source"))) {
				root = rootCopybookNode;
				rootCopybookNode = (XGTreeNode) rootCopybookNode.getParent();
			} else {
				break;
			}
		}
		return root.getExtraFieldValue(path);
	}
}
