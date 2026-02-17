/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.function.transformations;

import java.util.*;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.XGString;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.BaseTransformation;

public final class ConvertDate extends BaseTransformation {

	private static final long serialVersionUID = 2387646934391419698L;
	static String[] formats = { "dd", "mm", "yy", "yyyy", "mm-dd-yyyy",
			"yyyy-mm-dd", "mmddyyyy", "mm/dd/yyyy", "mm/dd/yy", "yyyymmdd" };

	@Override
	public int getTransformType() {

		return DATE_FUNCTION;
	}

	@Override
	public String[] getControlValues() {

		return formats;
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
		paramTypes[1] = Datatypes.STRING;
		paramTypes[2] = Datatypes.STRING;
		return paramTypes;
	}

	@Override
	public String getName() {

		return "ConvertDate";
	}

	@Override
	public int getParameterCount() {

		return 3;
	}

	@Override
	public int getMinParameterCount() {

		return 3;
	}

	@Override
	public int getMaxParameterCount() {

		return 3;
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
		names[0] = "Input Format ";
		names[1] = "Output Format ";
		names[2] = "Date";
		return names;
	}

	@Override
	public int getFunctionType() {

		return TRANSFORM;
	}

	public static synchronized XGString process(List<?> parameterList)
			throws XGException {

		Object[] objects = new Object[parameterList.size()];
		for (int i = 0; i < parameterList.size(); i++) {
			objects[i] = parameterList.get(i);
		}
		return process(objects);
	}

	public static synchronized XGString process(Object[] obj) throws XGException {

		String inputFormat = obj[0].toString();
		String outputFormat = obj[1].toString();
		String date = obj[2].toString();

		boolean valid = validateFormats(inputFormat, outputFormat);

		if (!valid) {
			throw new XGException("The output Format \"" + outputFormat
					+ "\" is not Valid for input format \"" + inputFormat
					+ "\"");
		}

		String[] values = parseInput(inputFormat, date);
		String output = getOutput(outputFormat, values);

		if (output != null) {
			return new XGString(output);
		}

		throw new XGException("Invalid Date Formats");
	}

	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {

		// Parameter check.
		if ((parameterList == null) || (parameterList.size() < 3)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for ConvertDate function.");
		}

		String inputFormat = getSingleElement(parameterList.get(0)).toString();
		String outputFormat = getSingleElement(parameterList.get(1)).toString();
		String date = getSingleElement(parameterList.get(2)).toString();

		boolean valid = validateFormats(inputFormat, outputFormat);

		if (!valid) {
			throw new XGException("The output Format \"" + outputFormat
					+ "\" is not Valid for input format \"" + inputFormat
					+ "\"");
		}

		String[] values = parseInput(inputFormat, date);
		String output = getOutput(outputFormat, values);

		if (output != null) {
			return new XGString(output);
		}

		throw new XGException("Invalid Date Formats");
	}

	private static boolean validateFormats(String iFormat, String oFormat) {

		if (iFormat.equals(formats[3])) {
			if (!(oFormat.equals(formats[2]) || oFormat.equals(formats[3]))) {
				return false;
			}
		} else if (iFormat.equals(formats[8])) {
			if (!(oFormat.equals(formats[0]) || oFormat.equals(formats[1])
					|| oFormat.equals(formats[2]) || oFormat.equals(formats[8]))) {
				return false;
			}
		}

		return true;
	}

	private static String[] parseInput(String iFormat, String date)	{

		String dd = null;
		String mm = null;
		String yy = null;
		String yyyy = null;

		if (iFormat.equals(formats[3])) {
			yyyy = date;
			yy = date.substring(2);
		} else if (iFormat.equals(formats[4])) {
			mm = date.substring(0, 2);
			dd = date.substring(3, 5);
			yyyy = date.substring(6);
			yy = yyyy.substring(2);
		} else if (iFormat.equals(formats[5])) {
			yyyy = date.substring(0, 4);
			mm = date.substring(5, 7);
			dd = date.substring(8);
			yy = yyyy.substring(2);
		} else if (iFormat.equals(formats[6])) {
			mm = date.substring(0, 2);
			dd = date.substring(2, 4);
			yyyy = date.substring(4);
			yy = yyyy.substring(2);
		} else if (iFormat.equals(formats[7])) {
			mm = date.substring(0, 2);
			dd = date.substring(3, 5);
			yyyy = date.substring(6);
			yy = yyyy.substring(2);
		} else if (iFormat.equals(formats[8])) {
			mm = date.substring(0, 2);
			dd = date.substring(3, 5);
			yy = date.substring(6);
		} else if (iFormat.equals(formats[9])) {
			yyyy = date.substring(0, 4);
			mm = date.substring(4, 6);
			dd = date.substring(6);
			yy = date.substring(2, 4);
		}

		String[] values = { dd, mm, yyyy, yy };
		return values;
	}

	private static String getOutput(String oFormat, String[] values) {

		if (oFormat.equals(formats[0])) {
			return values[0];
		} else if (oFormat.equals(formats[1])) {
			return values[1];
		} else if (oFormat.equals(formats[2])) {
			return values[3];
		} else if (oFormat.equals(formats[3])) {
			return values[2];
		} else if (oFormat.equals(formats[4])) {
			return values[1] + "-" + values[0] + "-" + values[2];
		} else if (oFormat.equals(formats[5])) {
			return values[2] + "-" + values[1] + "-" + values[0];
		} else if (oFormat.equals(formats[6])) {
			return values[1] + values[0] + values[2];
		} else if (oFormat.equals(formats[7])) {
			return values[1] + "/" + values[0] + "/" + values[2];
		} else if (oFormat.equals(formats[8])) {
			return values[1] + "/" + values[0] + "/" + values[3];
		} else if (oFormat.equals(formats[9])) {
			return values[2] + values[1] + values[0];
		}

		return null;
	}
}
