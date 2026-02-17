/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.function.transformations;

import java.util.List;

import com.csc.fsg.life.xg.XGBoolean;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;

public final class GreaterThanOrEquals extends ComparisonTransformation {

	private static final long serialVersionUID = 4065813135243017371L;

	/**
	 * Process Method for back-wards compatibility.
	 * @throws XGException 
	 */
	public static Object process(List<?> parameterList) throws XGException {
		// Remove the tree model if present.
		if (parameterList.get(parameterList.size() - 1) instanceof XGTreeModel) {
			parameterList.remove(parameterList.size() - 1);
		}

		Boolean result = (Boolean) process(null, parameterList);
		return new XGBoolean(result);
	}

	/**
	 * Perform the equals function.
	 */
	public static Object process(IXGContext context, List<?> parameterList)
			throws XGException {
		ComparisonProcessor.GreaterThanOrEqualsProcessor proc = new ComparisonProcessor.GreaterThanOrEqualsProcessor(
				"GreaterThanOrEquals");
		return proc.process(parameterList);
	}
}
