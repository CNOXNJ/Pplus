/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.function.transformations;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.XGString;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.BaseTransformation;

public class ToDecimalString extends BaseTransformation {

	private static final long serialVersionUID = 5453033198946266021L;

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

		int returnType = Datatypes.STRING;
		return returnType;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.transformations.ITransformFunction#getParamTypesAsInt()
	 */
	@Override
	public int[] getParamTypesAsInt() {

		int[] paramTypes = new int[getMaxParameterCount()];
		paramTypes[0] = Datatypes.STRING;
		return paramTypes;
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getName()
	 */
	@Override
	public String getName() {

		return "ToDecimalString";
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getParameterCount()
	 */
	@Override
	public int getParameterCount() {

		return 1; // fixed
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getMinParameterCount()
	 */
	@Override
	public int getMinParameterCount() {

		return 1; // fixed
	}

	/**
	 * @see com.csc.fsg.life.xg.function.IFunction#getMaxParameterCount()
	 */
	@Override
	public int getMaxParameterCount() {

		return 1; // fixed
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
		names[0] = "Input";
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

		return process(null, parameterList);
	}

	/**
	 * @throws XGException 
	 * @see com.csc.fsg.life.xg.function.IFunction#process(Object[])
	 */
	public static Object process(Object[] obj) throws XGException {

		List<Object> values = Arrays.asList(obj);
		return process(null, values);
	}

	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {

		// Parameter check.
		if ((parameterList == null) || (parameterList.size() < 1)) {
			throw new XGException(
					"Not Enough parameters for ToDecimalString function."
							+ (parameterList == null ? 0 : parameterList.size()));
		}

		Object element = getSingleElement(parameterList.get(0));
		if (element == null) {
			throw new XGException(
					"ToDecimalString: No value specified for Parameter 1.");
		}

		XGString output = toDoubleValue(element);
		return output;
	}

	/**
	 * Converts the value to Double Value (No Exponential format)
	 * 
	 * @param values
	 * @return
	 * @throws Exception
	 */
	private static XGString toDoubleValue(Object value) {
		final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
		XGString output = new XGString(value.toString());
		try {
			double doubleValue = new Double(value.toString()).doubleValue();
			NumberFormat format = NumberFormat.getInstance();

			if (format instanceof DecimalFormat) {

				DecimalFormat dformat = (DecimalFormat) format;
				dformat.setMaximumFractionDigits(30);
				String convertedNo = dformat.format(doubleValue);
				output = new XGString(convertedNo.replaceAll(",", ""));
			}
		} catch (Exception e) {
			log.warn("Invalid Double Number: " + value);
			return new XGString(value.toString());
		}
		return output;
	}

	@Override
	public String getDefaultValue() {

		return "0.0";
	}
}
