package com.csc.fsg.life.xg.function.transformations;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.BaseTransformation;
import com.csc.fsg.life.xg.treenodes.ITreeNode;

public final class DelimitedNodeValues extends BaseTransformation {

	private static final long serialVersionUID = 2844214844692491820L;
	public static final int MIN_PARAMS = 2;
	public static final int MAX_PARAMS = 2;

	public int getTransformType() {
		return CUSTOM_FUNCTION;
	}

	public int getReturnTypeAsInt() {
		int returnType = Datatypes.STRING;
		return returnType;
	}


	public int[] getParamTypesAsInt() {
		int[] paramTypes = new int[getMinParameterCount()];
		paramTypes[0] = Datatypes.STRING;
		paramTypes[1] = Datatypes.OBJECT;
		return paramTypes;
	}


	public String getName() {
		return "DelimitedNodeValues";
	}


	public int getParameterCount() {
		return 2; // fixed
	}


	public int getMinParameterCount() {
		return MIN_PARAMS;
	}


	public int getMaxParameterCount() {
		return MAX_PARAMS;
	}


	public String getReturnType() {
		return Datatypes.getLabel(getReturnTypeAsInt());
	}


	public String[] getParameterTypes() {
		int[] paramTypes = getParamTypesAsInt();
		String[] types = new String[getMinParameterCount()];
		for (int i = 0; i < types.length; i++) {
			types[i] = Datatypes.getLabel(paramTypes[i]);
		}
		return types;
	}


	public String[] getParameterNames() {
		String[] names = new String[getMinParameterCount()];
		names[0] = "delimiter";
		names[1] = "node-list";
		return names;
	}

	/**
	 * Perform the equals function.
	 */
	public static Object process(IXGContext context, List parameterList)
			throws XGException {
		// parameter
		if ((parameterList == null) || (parameterList.size() != 2)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for DelimitedNodeValues function.");
		}

		String delim = (String)BaseTransformation.getSingleElement(parameterList.get(0));
		if (delim == null) {
			delim = "";
		}

		List p1 = (List) parameterList.get(1);
		if (p1 == null) {
			p1 = new ArrayList();
		}

		Iterator iter = p1.iterator();
		StringBuffer sb = new StringBuffer();
		while (iter.hasNext()) {
			ITreeNode node = (ITreeNode) iter.next();

			// Get the node's value.
			Object nodeValue = node.getNodeValue();
			if (nodeValue == null)
				nodeValue = "";
			String strVal = nodeValue.toString();
			if (strVal == null)
				strVal = "";

			sb.append(strVal);
			if( iter.hasNext())
				sb.append(delim);
		}
		return sb.toString();
	}
}
