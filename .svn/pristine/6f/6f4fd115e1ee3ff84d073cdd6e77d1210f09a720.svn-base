/*
 * Modifications: Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.function.transformations;

import java.util.List;

import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;

public class And extends ComparisonTransformation {

	private static final long serialVersionUID = -2022459298751181317L;

	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {

		if ((parameterList == null) || (parameterList.size() != 2)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for 'And' function.");
		}

		Object p1 = getSingleElement(parameterList.get(0));
		if (p1 == null) {
			throw new XGException("And: Parameter 1 no value specified.");
		}

		Object p2 = getSingleElement(parameterList.get(1));
		if (p2 == null) {
			throw new XGException("And: Parameter 2 no value specified.");
		}

		if (!(p1 instanceof Boolean || isBooleanString(p1))) {
			throw new XGException("And: Parameter 1 is not a Boolean value.");
		}

		if (!(p2 instanceof Boolean || isBooleanString(p2))) {
			throw new XGException("And: Parameter 2 is not a Boolean value.");
		}

		Boolean param1 = Boolean.valueOf(p1.toString());
		Boolean param2 = Boolean.valueOf(p2.toString());

		boolean retValue = param1.booleanValue() && param2.booleanValue();

		return Boolean.valueOf(retValue);
	}
}
