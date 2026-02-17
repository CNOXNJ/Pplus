/*
 * Modifications: #ENH996
 */

package com.csc.fsg.life.xg.function.transformations;

import java.lang.reflect.Method;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.common.Datatypes;
import com.csc.fsg.life.xg.XGNumber;
import com.csc.fsg.life.xg.XGString;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.function.BaseTransformation;

/**
 * The Class GetFundName.
 */
public final class GetFundName extends BaseTransformation {

	private static final long serialVersionUID = -1629745203235294522L;

	/** The Constant MIN_PARAMS. */
	public static final int MIN_PARAMS = 4;

	/** The Constant MAX_PARAMS. */
	public static final int MAX_PARAMS = 5;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.function.BaseTransformation#getTransformType()
	 */
	@Override
	public int getTransformType() {
		return STRING_FUNCTION;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.function.BaseFunction#getReturnTypeAsInt()
	 */
	@Override
	public int getReturnTypeAsInt() {
		int returnType = Datatypes.STRING;
		return returnType;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.function.BaseFunction#getParamTypesAsInt()
	 */
	@Override
	public int[] getParamTypesAsInt() {
		int[] paramTypes = new int[getMaxParameterCount()];
		paramTypes[0] = Datatypes.NUMBER;
		paramTypes[1] = Datatypes.STRING;
		paramTypes[2] = Datatypes.STRING;
		paramTypes[3] = Datatypes.STRING;
		paramTypes[4] = Datatypes.STRING;
		return paramTypes;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.function.BaseFunction#getName()
	 */
	@Override
	public String getName() {
		return "GetFundName";
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.function.BaseFunction#getParameterCount()
	 */
	@Override
	public int getParameterCount() {
		return -1; // fixed
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.function.BaseFunction#getMinParameterCount()
	 */
	@Override
	public int getMinParameterCount() {
		return MIN_PARAMS;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.function.BaseFunction#getMaxParameterCount()
	 */
	@Override
	public int getMaxParameterCount() {
		return MAX_PARAMS;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.function.BaseFunction#getReturnType()
	 */
	@Override
	public String getReturnType() {
		return Datatypes.getLabel(getReturnTypeAsInt());
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.function.BaseFunction#getParameterTypes()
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

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.function.BaseFunction#getParameterNames()
	 */
	@Override
	public String[] getParameterNames() {
		String[] names = new String[getMaxParameterCount()];
		names[0] = "FundNumber";
		names[1] = "CompanyCode";
		names[2] = "MasterId";
		names[3] = "ProductCode";
		names[4] = "PlanCode";
		return names;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.function.BaseTransformation#getFunctionType()
	 */
	@Override
	public int getFunctionType() {
		return TRANSFORM;
	}

	/**
	 * Perform the GetFundName function.
	 * 
	 * @param context the context
	 * @param parameterList the parameter list
	 * 
	 * @return the object
	 */
	public static Object process(IXGContext context, List<?> parameterList) {

		final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
		String fundName = "";

		try {
			if ((parameterList == null)) {
				log.info("Function GetFundName : No Parameter list specified.");
				return fundName;
			}
			Object fundNumberObj = BaseTransformation.getSingleElement(parameterList.get(0));
			if (fundNumberObj == null) {
				log.info("Function GetFundName : No Fund Number specified.");
				return fundName;
			}
			// set fundNumberObject to fundName incase if fund number has
			// invalid chars(non digits).
			fundName = fundNumberObj.toString();
			long fundNumber = 0;
			if (fundNumberObj instanceof XGNumber) {
				fundNumber = ((XGNumber) fundNumberObj).longValue();
			} else if (fundNumberObj instanceof Number) {
				fundNumber = ((Number) fundNumberObj).longValue();
			} else if (fundNumberObj instanceof XGString) {
				String s = fundNumberObj.toString();
				fundNumber = new Long(s).longValue();
			} else if (fundNumberObj instanceof String) {
				fundNumber = new Long((String) fundNumberObj).longValue();
			}

			// Parameter check.
			if ((parameterList.size() < MIN_PARAMS)) {
				log.info("Function GetFundName : Minimum " + MIN_PARAMS
						+ " parameters are required, got only "
						+ parameterList.size());
				return fundNumber;
			}

			Object companyCode = BaseTransformation.getSingleElement(parameterList.get(1));
			if (companyCode == null) {
				log.info("ParameterList: No Company Code specified.");
				return fundNumber;
			}

			Object masterId = BaseTransformation.getSingleElement(parameterList.get(2));
			if (masterId == null) {
				log.info("Function GetFundName : No Master Id specified.");
				return fundNumber;
			}

			Object productCode = BaseTransformation.getSingleElement(parameterList.get(3));
			if (productCode == null) {
				log.info("Function GetFundName : No Product Code specified.");
				return fundNumber;
			}

			Object planCode = BaseTransformation.getSingleElement(parameterList.get(4));
			if (planCode == null) {
				log.info("Function GetFundName : No Plan Code specified.");
				planCode = "";
			}

			// Context check
			if (context == null) {
				log.info("Function GetFundName : Context must be supplied for GetFundName function.");
			}

			Object[] params = new Object[] { context, fundNumber,
					companyCode.toString(), masterId.toString(),
					productCode.toString(), planCode.toString() };
			final Class<?>[] argTypes = new Class[] { IXGContext.class,
					long.class, String.class, String.class, String.class,
					String.class };
			Class<?> implClass = Class.forName("com.csc.fsg.life.wma.service.GetFundNameImpl");
			Method processMethod = implClass.getMethod("process", argTypes);
			fundName = (String) processMethod.invoke(null, params);

			if (log.isDebugEnabled()) {
				log.info("GetFundNameImpl returned : " + fundName + " for ["
						+ fundNumber + "]");
			}
		} catch (Throwable ex) {
			// Don't stop, continue even if it errors.
			log.error("", ex);
		}
		return fundName;
	}
}
