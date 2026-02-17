/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.function.transformations;

import java.lang.reflect.*;
import java.util.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.common.*;
import com.csc.fsg.life.context.*;
import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.exceptions.*;
import com.csc.fsg.life.xg.function.*;

public final class GetProductCode extends BaseTransformation {

	private static final long serialVersionUID = -571616204334366874L;
	public static final int MIN_PARAMS = 3;
	public static final int MAX_PARAMS = 3;
	public static final String DEFAULT_SEGMENT = "LA";
	private static final Map<String, String> acToVantage = new HashMap<String, String>();

	static {
		acToVantage.put("1", "T1");
		acToVantage.put("2", "T1");
		acToVantage.put("3", "U1");
		acToVantage.put("4", "U2");
		acToVantage.put("9", "A1");
		acToVantage.put("10", "A2");
		acToVantage.put("301", "A5");
	}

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
		paramTypes[1] = Datatypes.STRING;
		paramTypes[2] = Datatypes.STRING;
		return paramTypes;
	}

	@Override
	public String getName() {
		return "GetProductCode";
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
		names[0] = "CompanyCode";
		names[1] = "MasterId";
		names[2] = "ProductCode";
		return names;
	}

	@Override
	public int getFunctionType() {
		return TRANSFORM;
	}

	/**
	 * Perform the getProductCode function.
	 */
	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {
		final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
		String productCode = null;

		// Parameter check.
		if ((parameterList == null) || (parameterList.size() != 3)) {
			throw new XGException("Incorrect parameters ("
					+ (parameterList == null ? 0 : parameterList.size())
					+ ") for GetProductCode function.");
		}

		Object pCode = BaseTransformation.getSingleElement(parameterList.get(2));
		if (pCode != null) {
			productCode = pCode.toString();
			if (!productCode.trim().equals("")) {
				return translateProductCode(productCode);
			}
		}

		Object cCode = BaseTransformation.getSingleElement(parameterList.get(0));
		if (cCode == null) {
			throw new XGException(
					"ParameterList: CompanyCode no value specified.");
		}

		String cc = cCode.toString();

		Object masterId = BaseTransformation.getSingleElement(parameterList.get(1));
		if (masterId == null) {
			throw new XGException("ParameterList: MasterId no value specified.");
		}

		String mi = masterId.toString();

		// Context check
		if (context == null) {
			throw new XGException(
					"Context must be supplied for  GetProductCode  function.");
		}

		try {
			UserContext userContext = context.getUserContext();

			Object[] params = new Object[] { userContext, cc, mi };
			final Class<?>[] argTypes = new Class[] { UserContext.class, String.class,
					String.class };
			Class<?> implClass = Class.forName("com.csc.fsg.life.wma.service.GetProductCodeImpl");
			Method processMethod = implClass.getMethod("process", argTypes);
			productCode = (String) processMethod.invoke(null, params);
			log.info("GetProductCodeImpl returned : " + productCode
					+ " for the policy [" + masterId + "]");
		} catch(InvocationTargetException ite) {
			throw new XGException(ite.getTargetException().getMessage());
		} catch (Exception ex) {
			throw new XGException(ex.getMessage());
		}
		return productCode;
	}

	public static String translateProductCode(String acordCode) {
		if (acToVantage.containsKey(acordCode)) {
			return acToVantage.get(acordCode);
		}
		return acordCode;
	}
}
