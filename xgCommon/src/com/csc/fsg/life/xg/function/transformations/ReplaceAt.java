/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.function.transformations;

import java.util.List;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.XGNumber;
import com.csc.fsg.life.xg.XGString;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.BaseTransformation;

/**
 * ReplaceAt is a primitive function (f) that accepts
 * originalString,replaceString, Location. It returns result after replacing the
 * originalString with the replace string at the given loc.
 * 
 * @Eg. Input "Original" "Replace" "location" Output "Replace"
 */
public final class ReplaceAt extends BaseTransformation {

	private static final long serialVersionUID = 7872407499004438646L;

	/**
	 * @see com.csc.fsg.life.xg.function.transformations.ITransformFunction#getTransformType()
	 */
	@Override
	public int getTransformType() {
		return STRING_FUNCTION;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.transformations.ITransformFunction#getControlValues()
	 */
	// public int[] getControlValues() {
	// int[] controls = new int[1];
	// controls[0] = -1; //no controlling values
	// return controls;
	// }
	/**
	 * @see com.csc.fsg.life.xg.function.transformations.ITransformFunction#getReturnTypeAsInt()
	 */
	@Override
	public int getReturnTypeAsInt() {
		int returnType = Datatypes.STRING;
		return returnType;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.transformations.ITransformFunction#getParamTypesAsInt()
	 */
	@Override
	public int[] getParamTypesAsInt() {
		int[] paramTypes = new int[getMinParameterCount()];
		paramTypes[0] = Datatypes.OBJECT;
		paramTypes[1] = Datatypes.OBJECT;
		paramTypes[2] = Datatypes.OBJECT;
		paramTypes[3] = Datatypes.INT;
		return paramTypes;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getName()
	 */
	@Override
	public String getName() {
		return "ReplaceAt";
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getParameterCount()
	 */
	@Override
	public int getParameterCount() {
		return 4; // fixed (originalString, replaceString,and location
		// integer)
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getMinParameterCount()
	 */
	@Override
	public int getMinParameterCount() {
		return 4; // fixed (originalString, replaceString,and location
		// integer)
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getMaxParameterCount()
	 */
	@Override
	public int getMaxParameterCount() {
		return 4; // fixed (originalString, replaceString,and location
		// integer)
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getReturnType()
	 */
	@Override
	public String getReturnType() {
		return Datatypes.getLabel(getReturnTypeAsInt());
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getParameterTypes()
	 */
	@Override
	public String[] getParameterTypes() {
		int[] paramTypes = getParamTypesAsInt();
		String[] types = new String[getMinParameterCount()];
		for (int i = 0; i < types.length; i++) {
			types[i] = Datatypes.getLabel(paramTypes[i]);
		}
		return types;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getParameterNames()
	 */
	@Override
	public String[] getParameterNames() {
		String[] names = new String[getMinParameterCount()];
		names[0] = "original String";
		names[1] = "string to be replaced";
		names[2] = "replacement String";
		names[3] = "location";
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
	 * @throws XGException 
	 * @see com.csc.fsg.life.xg.function.IFunction#process(Object)
	 */
	public static Object process(List<?> parameterList) throws XGException {

		Object[] objects = new Object[parameterList.size()];

		for (int i = 0; i < parameterList.size(); i++) {
			objects[i] = parameterList.get(i);
		}
		return process(objects);
	}

	/**
	 * @throws XGException 
	 * @see com.csc.fsg.life.xg.function.IFunction#process(Object[])
	 */
	public static Object process(Object[] obj) throws XGException {
		XGString output = null;
		// try {
		int location = ((Integer) convertInput(obj[3])).intValue();
		output = replaceAt(obj[0].toString(), obj[1].toString(), obj[2].toString(), location);
		// } catch (Exception e) {
		// throw new Exception("required parameter is null");
		// }
		return output;
	}

	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {

		// Parameter check.
		if ((parameterList == null) || (parameterList.size() < 4)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for ReplaceAt function.");
		}

		XGString output = null;

		Object originalString = getSingleElement(parameterList.get(0));
		Object stringTobeReplaced = getSingleElement(parameterList.get(1));
		Object replaceString = getSingleElement(parameterList.get(2));
		Object param = getSingleElement(parameterList.get(3));
		int location = ((Integer) convertInput(param)).intValue();
		output = replaceAt(originalString.toString(), stringTobeReplaced.toString(), replaceString.toString(), location);
		return output;
	}

	/**
	 * Method convertInput.
	 * 
	 * @param Object
	 * @return Number
	 */
	private static Number convertInput(Object obj) throws XGException {
		Integer d = null;
		try {
			if (obj instanceof XGNumber) {
				d = Integer.valueOf(((XGNumber) obj).intValue());
			} else if (obj instanceof Number) {
				d = Integer.valueOf(((Number) obj).intValue());
			} else if (obj instanceof XGString) {
				String s = obj.toString();
				d = Integer.valueOf(s);
			} else if (obj instanceof String) {
				String s = (String) obj;
				d = Integer.valueOf(s);
			}
		} catch (Exception e) {
			throw new XGException("invalid parameter data type");
		}
		return d;
	}

	/**
	 * replaceAt()
	 * 
	 * @param String originalString
	 * @param String replaceString
	 * @param int location
	 * @return XGString
	 */
	private static XGString replaceAt(String originalString,
			String stringTobeReplaced, String replaceString, int location) {
		
		StringBuffer sb = new StringBuffer(originalString);

		if (originalString.indexOf(stringTobeReplaced) != (location - 1)) {
			return new XGString(originalString);
		}

		String s = sb.replace(location - 1, location - 1
				+ stringTobeReplaced.length(), replaceString).toString();
		return new XGString(s);
	}
}