package com.csc.fsg.life.xg.engine.core;

import java.net.URLClassLoader;
import java.util.*;

import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.dbtable.Rule;
import com.csc.fsg.life.xg.engine.utils.*;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.serverutils.ClassRebuilder;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;

/**
 * The Class RuleHandler2.
 */
public class RuleHandler2 {

	//private static final Integer DEFAULTRULE = new Integer(1);
	private MapElementHandler2 handler;

	/**
	 * The Constructor.
	 * 
	 * @param mapElementHandler the MapElementHandler2
	 */
	public RuleHandler2(MapElementHandler2 mapElementHandler) {

		this.handler = mapElementHandler;
	}

	/**
	 * Gets the rule name.
	 * 
	 * @param rule the rule
	 * @return the rule name
	 */
	public String getRuleName(Rule rule) {

		return rule.getHandlerClassName();
	}

	/**
	 * Process a rule for the specified context.
	 * 
	 * @param context The context.
	 * @param rule The rule to execute.
	 * @return true, if evaluate
	 * @throws XGException the XG exception
	 */
	public boolean evaluate(IXGContext context, Rule rule) throws XGException {

		// This is the default rule return true.
		if (rule == null) {
			return true;
		}
		if (rule.isDefault()) {
			return true;
		}

		// create instance of handler class and call handle method
		IXGRule irule = null;
		try {
			irule = instantiate(rule);
		} catch (Throwable ex) {
			if ((ex instanceof ClassNotFoundException)
			        || (ex instanceof NoClassDefFoundError)) {
				// If handler class does not exist, try to recreate it
				// from its XML expression
				ClassRebuilder.dynamicallyCreateClass(rule, handler.getGatewayInput().getEnvKey());
				try {
					irule = instantiate(rule);
				} catch (Throwable e) {
					throw new XGException("Error creating rule class: "
					        + rule.getHandlerClassName() + " "
					        + e.getClass().getName() + " " + e.getMessage());
				}
			} else {
				throw new XGException("Error creating rule class: "
				        + rule.getHandlerClassName() + " "
				        + ex.getClass().getName() + " " + ex.getMessage());
			}
		}

		// Evaluate the rule
		handler.dlog("Running rule: " + irule.getClass().getName());

		boolean result = false;
		boolean evaluationDone = false;
		String lastMissingClass = "";
		while (!evaluationDone) {
			try {
				result = irule.evaluate(context);
				evaluationDone = true;
			} catch (Throwable er) {
				// If a subordinate class does not exist, try to recreate it.
				if ((er instanceof NoClassDefFoundError)
				        || (er instanceof ClassNotFoundException)) {
					String className = er.getMessage();
					if (lastMissingClass.equals(className)) {
						throw new XGException("Indefinite looping while trying to build function class: "
						        + className);
					}
					lastMissingClass = className;
					ClassRebuilder.dynamicallyCreateClass(className, handler.getGatewayInput().getEnvKey());
				} else {
					throw new XGException("Error evaluating rule class: "
					        + er.getMessage());
				}
			}
		}
		return result;
	}

	/**
	 * Instantiates the Rule.
	 * 
	 * @param rule the rule
	 * @return the IXG rule
	 * @throws Throwable the throwable
	 */
	private IXGRule instantiate(Rule rule) throws Throwable {

		Map<String, IXGRule> ruleObjects = DatabaseCache.getRuleObjects();
        IXGRule ruleObj= ruleObjects.get(rule.getHandlerClassName());
        if( ruleObj != null ){
            return ruleObj;            
        }
        // Get the rule class.
		URLClassLoader xgClassLoader = EnvironmentInitializer.getInstance(handler.getGatewayInput().getEnvKey()).getXgClassLoader();
		Class<?> clz = Class.forName(rule.getHandlerClassName(), false, xgClassLoader);

		// Create an instance.
        ruleObj = (IXGRule) clz.newInstance();
        // cache it
        ruleObjects.put(rule.getHandlerClassName(), ruleObj);
		return ruleObj;
	}
}
