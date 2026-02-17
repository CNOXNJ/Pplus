/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.function.transformations;

import java.util.*;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.XGNumber;
import com.csc.fsg.life.xg.XGString;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.BaseTransformation;
import com.csc.fsg.life.xg.utils.Converter;

/**
 * Round is a primitive function (f) accept 2 arguments: number and precision.
 * The function rounds the passed number to the given precision.
 */
public final class Round extends BaseTransformation {

	private static final long serialVersionUID = -8055114478346874344L;

	/**
	 * @see com.csc.fsg.life.xg.function.transformations.ITransformFunction#getTransformType()
	 */
	@Override
	public int getTransformType() {
		return MATH_FUNCTION;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.transformations.ITransformFunction#getControlValues()
	 */
	@Override
	public String[] getControlValues() {
		String[] controls = null;
		return controls;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.transformations.ITransformFunction#getReturnTypeAsInt()
	 */
	@Override
	public int getReturnTypeAsInt() {
		int returnType = Datatypes.NUMBER;
		return returnType;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.transformations.ITransformFunction#getParamTypesAsInt()
	 */
	@Override
	public int[] getParamTypesAsInt() {
		int[] paramTypes = new int[getMaxParameterCount()];
		paramTypes[0] = Datatypes.NUMBER;
		paramTypes[1] = Datatypes.NUMBER;
		return paramTypes;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getName()
	 */
	@Override
	public String getName() {
		return "Round";
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getParameterCount()
	 */
	@Override
	public int getParameterCount() {
		return 2; // fixed
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getMinParameterCount()
	 */
	@Override
	public int getMinParameterCount() {
		return 2; // fixed
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getMaxParameterCount()
	 */
	@Override
	public int getMaxParameterCount() {
		return 2; // fixed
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
		String[] types = new String[getMaxParameterCount()];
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
		String[] names = new String[getMaxParameterCount()];
		// for (int i = 0; i < names.length; i++) {
		names[0] = "Field";
		names[1] = "Decimal Places";
		// }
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
		// int outputType;
		XGNumber output = null;
		Object[] values = new Object[obj.length];
		// try {
		// outputType = ((Integer) obj[0]).intValue(); //controlling parameter
		for (int i = 0; i < obj.length; i++) {
			if (obj[i] != null) {
				values[i] = convertInput(obj[i]);
			} else {
				throw new XGException("required parameter is null");
			}
		}
		output = round(values, Datatypes.NUMBER);
		// } catch (Exception e) {
		// e.fillInStackTrace();
		// }
		return output;
	}

	public static Object process(IXGContext context, List<?> parameterList) 
			throws XGException {

		// Parameter check.
		if ((parameterList == null) || (parameterList.size() < 2)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for Round function.");
		}

		XGNumber output = null;
		Iterator<?> itt = parameterList.iterator();
		Object[] values = new Object[parameterList.size()];
		int i = 0;
		for (; itt.hasNext(); i++) {
			Object nextParam = getSingleElement(itt.next());
			if (nextParam != null) {
				values[i] = convertInput(nextParam);
			} else {
				throw new XGException("required parameter is null");
			}
		}
		output = round(values, Datatypes.NUMBER);
		return output;
	}

	/**
	 * Method convertInput.
	 * 
	 * @param Object
	 * @return Number
	 */
	private static Number convertInput(Object obj) {
		Double d = null;

		if (obj instanceof XGNumber) {
			d = new Double(((XGNumber) obj).doubleValue());
		} else if (obj instanceof Number) {
			d = new Double(((Number) obj).doubleValue());
		} else if (obj instanceof XGString) {
			String s = obj.toString();
			d = new Double(s);
		} else if (obj instanceof String) {
			String s = (String) obj;
			d = new Double(s);
		}
		return d;
	}

	/**
	 * Method ROUND.
	 * 
	 * @param values
	 * @return Integer
	 */
	private static XGNumber round(Object[] values, int outputType)
			{

		double Rnd_value = ((Double) values[0]).doubleValue();
		double prec = ((Double) values[1]).doubleValue();
		int precision = (int) prec;

		Rnd_value = Math.floor(Rnd_value * Math.pow(10, precision) + 0.5);
		Rnd_value = Rnd_value / Math.pow(10, precision);
		return new XGNumber(Converter.wrapPrimitive(Rnd_value), outputType);
	}

	@Override
	public String getDefaultValue() {
		return "0";
	}

}
