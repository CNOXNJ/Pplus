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

public final class CurrentTime extends BaseTransformation {

	private static final long serialVersionUID = 8335038743851881279L;
	private static final String ACORD_TIME_FORMAT = "k:mm:ss";
	private static final int millisPerHour = 60 * 60 * 1000;
	private static final int millisPerMinute = 60 * 1000;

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
		return "CurrentTime";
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

	public static Object process(IXGContext context, List<?> parameterList) {
		
		SimpleDateFormat format = new SimpleDateFormat(ACORD_TIME_FORMAT);
		format.setTimeZone(TimeZone.getDefault());
		Calendar calendar = new GregorianCalendar();
		calendar.setTimeZone(TimeZone.getTimeZone("UTC"));
		return new XGString(format.format(calendar.getTime()) + ""
				+ zoneOffSet());
	}

	private static String zoneOffSet() {

		StringBuffer buffer = new StringBuffer();
		Calendar calendar = new GregorianCalendar();
		// calendar.setTimeZone(TimeZone.getTimeZone("IST"));
		int value = calendar.get(Calendar.ZONE_OFFSET)
				+ calendar.get(Calendar.DST_OFFSET);
		if (value < 0) {
			buffer.append('-');
			value = -value; // suppress the '-' sign for text display.
		} else {
			buffer.append('+');
		}
		int num = value / millisPerHour;
		if (num < 10) {
			buffer.append('0');
		}
		buffer.append(num);
		buffer.append(":");
		num = (value % millisPerHour) / millisPerMinute;
		if (num < 10) {
			buffer.append('0');
		}
		buffer.append(num);
		// System.out.println(buffer);
		return new String(buffer);
	}
}