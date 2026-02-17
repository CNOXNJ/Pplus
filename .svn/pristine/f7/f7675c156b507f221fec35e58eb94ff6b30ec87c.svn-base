/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.function.transformations;

import java.text.SimpleDateFormat;
import java.util.*;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.XGString;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.function.BaseTransformation;

public final class CurrentDate extends BaseTransformation {

	private static final long serialVersionUID = -281270228902824855L;
	private static final String ACORD_DATE_FORMAT = "yyyy-MM-dd";

	@Override
	public int getTransformType() {
		return DATE_FUNCTION;
	}

	@Override
	public int getReturnTypeAsInt() {
		int returnType = Datatypes.STRING;
		return returnType;
	}

	@Override
	public int[] getParamTypesAsInt() {
		int[] paramTypes = new int[getMinParameterCount()];
		return paramTypes;
	}

	@Override
	public String getName() {
		return "CurrentDate";
	}

	@Override
	public int getParameterCount() {
		return 0;
	}

	@Override
	public int getMinParameterCount() {
		return 0;
	}

	@Override
	public int getMaxParameterCount() {
		return 0;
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
		return names;
	}

	@Override
	public int getFunctionType() {
		return TRANSFORM;
	}

	public static Object process(IXGContext context, List<?> parameterList)	{

		SimpleDateFormat dateFormat = new SimpleDateFormat(ACORD_DATE_FORMAT);
		Calendar calendar = new GregorianCalendar();
		return new XGString(dateFormat.format(calendar.getTime()));
	}
}