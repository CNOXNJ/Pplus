package com.csc.fsg.life.xg.function.transformations;

import java.util.*;

import javax.swing.tree.TreeNode;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.BaseTransformation;
import com.csc.fsg.life.xg.treenodes.ITreeNode;

public final class FilterNodes extends BaseTransformation {

	private static final long serialVersionUID = -4878303341263978618L;
	public static final int MIN_PARAMS = 3;
	public static final int MAX_PARAMS = 3;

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
		paramTypes[1] = Datatypes.OBJECT;
		paramTypes[2] = Datatypes.OBJECT;
		return paramTypes;
	}

	@Override
	public String getName() {
		return "FilterNodes";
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
		names[0] = "Nodes";
		names[1] = "path-of-filter-node";
		names[2] = "Value-of-filter-node";
		return names;
	}

	@Override
	public boolean isPathType() {
		return true;
	}

	/**
	 * Perform the equals function.
	 */
	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {
		// parameter
		if ((parameterList == null) || (parameterList.size() != 3)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for FilterNodes function.");
		}

		List<TreeNode> p1 = (List<TreeNode>) parameterList.get(0);
		if (p1 == null) {
			return new ArrayList<TreeNode>();
		}

		Object p2 = BaseTransformation.getSingleElement(parameterList.get(1));
		if (p2 == null) {
			return new ArrayList<TreeNode>();
			// throw new XGException("FilterNodes: Parameter 2 no value
			// specified.");
		}

		Object p3 = BaseTransformation.getSingleElement(parameterList.get(2));
		if (p3 == null) {
			return new ArrayList<TreeNode>();
			// throw new XGException("FilterNodes: Parameter 3 no value
			// specified.");
		}

		String path = p2.toString();

		// Build all values list.
		String value = p3.toString().trim();
		StringTokenizer tokenizer = new StringTokenizer(value, ",");
		List<String> allValues = new ArrayList<String>();
		while (tokenizer.hasMoreTokens()) {
			Object token = tokenizer.nextToken();
			allValues.add(token.toString().trim());
		}

		List<TreeNode> filteredList = new ArrayList<TreeNode>();
		for (TreeNode node : p1) {
			List<TreeNode> nodes = context.selectNodes(node, path);
			if (nodes == null) {
				continue;
			}

			for (TreeNode treeNode : nodes) {
				ITreeNode nextNode = (ITreeNode) treeNode;

				// If the node has the value then return add it to
				// the filtered list
				Object nodeValue = nextNode.getNodeValue();
				if (nodeValue == null) {
					continue;
				}
				String strVal = nodeValue.toString();
				if (strVal == null) {
					continue;
				}

				// See if it equals any of the values.
				boolean valueMatched = false;
				for (String nextValue : allValues) {
					if (strVal.equals(nextValue)) {
						valueMatched = true;
						filteredList.add(node);
						break;
					}
				}
				if (valueMatched) {
					break;
				}
			}
		}
		return filteredList;
	}
}
