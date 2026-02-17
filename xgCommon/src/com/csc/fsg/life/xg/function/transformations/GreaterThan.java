/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.function.transformations;

import java.util.*;

import com.csc.fsg.life.xg.XGBoolean;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.api.IXGContext;
import com.csc.fsg.life.xg.exceptions.XGException;

public final class GreaterThan extends ComparisonTransformation {

	private static final long serialVersionUID = 5568659418689267473L;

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
		ComparisonProcessor.GreaterThanProcessor proc = new ComparisonProcessor.GreaterThanProcessor(
				"GreaterThan");
		return proc.process(parameterList);
	}
}
