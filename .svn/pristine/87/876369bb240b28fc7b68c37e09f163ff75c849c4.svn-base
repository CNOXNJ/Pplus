/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.function.transformations;

import java.util.Arrays;
import java.util.List;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.XGObject;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.BaseTransformation;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;

public final class PaddedDecimal extends BaseTransformation {

	private static final long serialVersionUID = -3895128850039147065L;
	public static final int MIN_PARAMS = 3;
	public static final int MAX_PARAMS = 3;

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
		paramTypes[1] = Datatypes.NUMBER;
		paramTypes[2] = Datatypes.NUMBER;
		return paramTypes;
	}

	@Override
	public String getName() {
		return "PaddedDecimal";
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
		names[0] = "DecimalNumber";
		names[1] = "LeftLength";
		names[2] = "RightLength";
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

		Object result = process(null, parameterList);
		if (result == null) {
			return null;
		}
		return new XGObject(result);
	}

	/**
	 * Perform the getProductCode function.
	 */
	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {
		String paddedImpliedDecimal = null;

		// Parameter check.
		if ((parameterList == null) || (parameterList.size() != 3)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for PaddedDecimal function.");
		}

		Object dNumber = BaseTransformation.getSingleElement(parameterList.get(0));
		String dn = "";
		if (dNumber != null) {
			dn = dNumber.toString().trim();
		}

		Object leftLen = BaseTransformation.getSingleElement(parameterList.get(1));
		if (leftLen == null) {
			throw new XGException(
					"ParameterList: LeftLength no value specified.");
		}
		int ll = Integer.parseInt(leftLen.toString());

		Object rightLen = BaseTransformation.getSingleElement(parameterList.get(2));
		if (rightLen == null) {
			throw new XGException(
					"ParameterList: RightLength no value specified.");
		}
		int rl = Integer.parseInt(rightLen.toString());

		if (rl < 0 || ll < 0) {
			throw new XGException("Specified length cannot be negative.");
		}

		if (rl == 0 && ll == 0) {
			throw new XGException("Total length must be greater than 0.");
		}

		if (dn.length() == 0) {
			paddedImpliedDecimal = prepBuffer(ll + rl).toString();
			return paddedImpliedDecimal;
		}

		int decPoint = dn.indexOf(".");
		String leftPortion;
		String rightPortion;
		if (decPoint == -1) {
			leftPortion = dn;
			rightPortion = "";
		} else {
			leftPortion = dn.substring(0, decPoint);
			rightPortion = dn.substring(decPoint + 1);
		}

		if (leftPortion.length() > ll) {
			throw new XGException(
					"DecimalNumber too large for this transformation.");
		}

		if (rightPortion.length() > rl) {
			throw new XGException(
					"DecimalNumber has too many decimal places for this transformation.");
		}

		String leftTransform = "";
		if (ll > 0) {
			StringBuffer lb = prepBuffer(ll);
			lb.replace(ll - leftPortion.length(), ll, leftPortion);
			leftTransform = lb.toString();
		}

		String rightTransform = "";
		if (rl > 0) {
			StringBuffer rb = prepBuffer(rl);
			rb.replace(0, rightPortion.length(), rightPortion);
			rightTransform = rb.toString();
		}

		paddedImpliedDecimal = leftTransform + rightTransform;
		return paddedImpliedDecimal;
	}

	private static StringBuffer prepBuffer(int len) {
		char[] c = new char[len];
		Arrays.fill(c, '0');
		return new StringBuffer(new String(c));
	}
}
