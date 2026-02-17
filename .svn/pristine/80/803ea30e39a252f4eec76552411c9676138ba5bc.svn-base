/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
package com.csc.fsg.life.xg.servlet.mapper;

import java.util.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.Expression;
import com.csc.fsg.life.xg.dbtable.Parameter;
import com.csc.fsg.life.xg.dbtable.Primitive;
import com.csc.fsg.life.xg.dbtable.RuleFunction;
import com.csc.fsg.life.xg.serverutils.FunctionsUtil;

public class ExpressionHelper {
	
	private static final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
	private RuleFunction ruleFunction = null;
	private HashSet<String>usedPaths = new HashSet<String>();
	private String envKey = null;
	private FunctionsUtil fUtil = null;
	private static HashMap<String, RuleFunction> funcCollection = new HashMap<String, RuleFunction>();

	public ExpressionHelper(String envKey, RuleFunction ruleFunction){
		this.ruleFunction = ruleFunction;
		this.envKey = envKey;
		try {
			this.fUtil = FunctionsUtil.getInstance(envKey);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public void initializeUsedPaths() {
		handleExpression();
		ruleFunction.setUsedPaths(usedPaths);
	}
	
	/**
	 * This method will examine the expression and add it to the used paths map
	 * for any source/target paths it uses as parameters.
	 */
	private void handleExpression() {
		// Skip default rule/function
		if (this.ruleFunction.isDefault())
			return;

		try {
			Expression e = Expression.parse(this.ruleFunction.getExpression());
			// log.info(e.toXML());
			handleExpression(e);
		} catch (Exception e) {
			log.error(" ---> " + this.ruleFunction.getExpression(), e);
		}
	}

	private void handleExpression(Expression e) {
		checkCurrentExpression(e);
		for (Iterator<Parameter> itt = e.getParams().iterator(); itt.hasNext();) {
			Parameter p = itt.next();

			if (p.isExpression()) {
				// Check the expression itself to see if it is a
				// building-block function.
				Expression cmplxFuncExp = (Expression) p.getValue();
				checkCurrentExpression(cmplxFuncExp);
				handleExpression(cmplxFuncExp);
			} else if (p.isPath()) {
				String path = (String) p.getValue();
				usedPaths.add(path);
			} else if (p.isConstant() ){
				String path = (String) p.getValue();
				if( path.indexOf(Constants.TREE_PATH_DELIMTER) != -1){
					if( path.startsWith("\""))
						path = path.substring(1);
					if( path.endsWith("\""))
						path = path.substring(0,path.length()-1);
					usedPaths.add(path);
				}
				
			}
		}
	}
	private void checkCurrentExpression(Expression cmplxFuncExp) {
		if (cmplxFuncExp.getFuncType() == Constants.TRANSFORMATION) {
			String cfName = cmplxFuncExp.getName();
			try {
				RuleFunction innerRuleFunction = funcCollection.get(cfName);
				if (innerRuleFunction == null) {
					if (!funcCollection.containsKey(cfName)) {
						Primitive transformation = fUtil.getFullTransformationFromCache(cfName);
						if (transformation != null && transformation.isComplex()) {
							innerRuleFunction = transformation.createRuleFunction();
						}
						funcCollection.put(cfName, innerRuleFunction);
					}
				}
				if (innerRuleFunction != null) {
					this.ruleFunction.addInnerComplexFunction(innerRuleFunction);
					ExpressionHelper eh = new ExpressionHelper(envKey, innerRuleFunction);
					eh.initializeUsedPaths();
				}
			} catch (Exception ex) {
				log.error("", ex);
			}
		}		
	}
}
