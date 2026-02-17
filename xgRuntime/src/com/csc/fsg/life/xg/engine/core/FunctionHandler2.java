package com.csc.fsg.life.xg.engine.core;

import java.net.URLClassLoader;
import java.util.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.dbtable.Function;
import com.csc.fsg.life.xg.engine.utils.*;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.serverutils.ClassRebuilder;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;

/**
 * The Class FunctionHandler2.
 */
public class FunctionHandler2 {

	private static final Log log = LogFactory.getLog(FunctionHandler2.class);
	private MapElementHandler2 handler;

	/**
	 * The Constructor.
	 * 
	 * @param mapElementHandler the map element handler
	 */
	public FunctionHandler2(MapElementHandler2 mapElementHandler) {

		this.handler = mapElementHandler;
	}

	/**
	 * Gets the function name.
	 * 
	 * @param function the function
	 * @return the function name
	 */
	public String getFunctionName(Function function) {

		return function.getHandlerClassName();
	}

	/**
	 * Process a function for the specified context.
	 * 
	 * @param context The context.
	 * @param function The function to execute.
	 * @return the object
	 * @throws XGException the XG exception
	 */
	public Object evaluate(IXGContext context, Function function)
	        throws XGException {

		// create instance of handler class and call handle method
		IXGFunction func = null;
		String envKey = handler.getGatewayInput().getEnvKey();
		try {
			func = instantiate(function);
		} catch (Throwable ex) {
			if ((ex instanceof ClassNotFoundException)
			        || (ex instanceof NoClassDefFoundError)) {
				// If handler class does not exist, try to recreate it
				// from its XML expression
				ClassRebuilder.dynamicallyCreateClass(function, envKey);
				try {
					func = instantiate(function);
				} catch (Throwable e) {
					log.error("", ex);
					throw new XGException("Error creating function class: "
					        + function.getHandlerClassName() + " "
					        + e.getClass().getName() + " " + e.getMessage());
				}
			} else {
				log.error("", ex);
				throw new XGException("Error creating function class: "
				        + function.getHandlerClassName() + " "
				        + ex.getClass().getName() + " " + ex.getMessage());
			}
		}

		// Evaluate the function
		handler.dlog("Running function: " + func.getClass().getName());

		Object obj = null;
		boolean evaluationDone = false;
		String lastMissingClass = "";
		while (!evaluationDone) {
			try {
				obj = func.evaluate(context);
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
					ClassRebuilder.dynamicallyCreateClass(className, envKey);
				} else {
					log.error("", er);
					//throw new XGException("Error evaluating function class: " + er.getMessage());
					throw new XGException(er.getMessage());
				}
			}
		}
		return obj;
	}

	/**
	 * Instantiates the function.
	 * 
	 * @param function the function
	 * @return the a function or a rule
	 * @throws Throwable the throwable
	 */
	private IXGFunction instantiate(Function function) throws Throwable {

        Map<String, IXGFunction> funcObjects = DatabaseCache.getFunctionObjects();
        IXGFunction funcObj= funcObjects.get(function.getHandlerClassName());
        if( funcObj != null ){
            return funcObj;            
        }
        
        // Get the function class.
		URLClassLoader xgClassLoader = EnvironmentInitializer.getInstance(handler.getGatewayInput().getEnvKey()).getXgClassLoader();
		Class<?> clz = Class.forName(function.getHandlerClassName(), false, xgClassLoader);

		// Create an instance.
		funcObj = (IXGFunction) clz.newInstance();
        // Cache it
        funcObjects.put(function.getHandlerClassName(), funcObj);
        return funcObj;
	}
}
