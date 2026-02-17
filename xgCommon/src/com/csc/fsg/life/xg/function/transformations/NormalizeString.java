/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.function.transformations;

import java.util.*;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.XGObject;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.BaseTransformation;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;

public final class NormalizeString extends BaseTransformation {

	private static final long serialVersionUID = -6082220974580597589L;
	public static final int MIN_PARAMS = 1;
	public static final int MAX_PARAMS = 1;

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
		paramTypes[0] = Datatypes.STRING;
		return paramTypes;
	}

	@Override
	public String getName() {
		return "NormalizeString";
	}

	@Override
	public int getParameterCount() {
		return 1; // Fixed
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
		for (int i = 0; i < names.length; i++) {
			names[i] = "field";
		}
		return names;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getFunctionType()
	 */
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

		Object result = process(null, parameterList);
		if (result == null) {
			return null;
		}
		return new XGObject(result);
	}

	/**
	 * Perform the trim function.
	 */
	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {

		// Parameter check.
		if ((parameterList == null) || (parameterList.size() != 1)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for NormalizeString function.");
		}

		Object p1 = BaseTransformation.getSingleElement(parameterList.get(0));
		if (p1 == null) {
			throw new XGException(
					"NormalizeString: Parameter 1 no value specified.");
		}

		String originalString = p1.toString();
		String normalString = normalize(originalString);

		return normalString;
	}

	public static String normalize(String s) throws XGException {
		if (s == null) {
			return "";
		}
		StringBuffer str = new StringBuffer();

		final String goodChars = "!#$%'()*+,-./:;=?@[\\]^_`{|}~";

		int len = s.length();
		for (int i = 0; i < len; i++) {
			char ch = s.charAt(i);

			// If known good characters then add and continue.
			if (Character.isLetterOrDigit(ch) || Character.isWhitespace(ch)
					|| (goodChars.indexOf(ch) >= 0)) {
				str.append(ch);
				continue;
			}

			switch (ch) {
			case '<': {
				str.append("&lt;");
				break;
			}
			case '>': {
				str.append("&gt;");
				break;
			}
			case '&': {
				str.append("&amp;");
				break;
			}
			case '"': {
				str.append("&quot;");
				break;
			}
			default: {
				throw new XGException("Bad char in normalize: " + ch + " "
						+ (int) ch + " " + Integer.toHexString(ch) + " '" + s
						+ "'");
			}
			}
		}

		String retStr = str.toString();
		return retStr;
	}
}
