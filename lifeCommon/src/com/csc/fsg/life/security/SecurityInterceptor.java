package com.csc.fsg.life.security;

import java.lang.reflect.Method;
import java.util.*;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.biz.meta.MetaDataHelper;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.context.*;

/* Modifications: ENHT0085 */

/**
 * This class will intercept all method calls on all services and ensure that
 * the user has the appropriate permissions before executing. If the user is not
 * authorized to execute a particular service, a SecurityException will be
 * thrown.
 */
public class SecurityInterceptor 
	implements MethodInterceptor
{	
    /** Logger for the SecurityInterceptor class. */
    protected static Log log = LogFactory.getLog("com.csc.fsg");

	/**
	 * Called when a method on a BusinessService is invoked. Throws a SecurityException
	 * if the user does not have right to execute the service call.
	 */
    public Object invoke(MethodInvocation methodInvocation)
    	throws Throwable
    {
        // get the details of this method invocation
        Method method = methodInvocation.getMethod();
        Class clz = method.getDeclaringClass();
        
        // get ServiceParam from the method arguments
        Object[] parametersType = methodInvocation.getArguments();
        ServiceParam param = null;
        if (parametersType != null) {
	        for (int i = 0; i < parametersType.length; i++) {
				Object argument = parametersType[i];
				if (argument instanceof ServiceParam) {
					param = (ServiceParam)argument;
					break;
				}
			}
        }
        
//        // throw a security Error if service param is not in service method arguments
//        if (parametersType != null && param == null)
//        	throw new SecurityException("Error in method " + method.getName() + " for class "
//					+ clz.getName()
//					+ "/n Please update the method to pass ServiceParam as argument ");        
              
        // access the MetaData of the class that is being invoked
        ServiceMetaData classMetaData = MetaDataHelper.getServiceMetaData(clz, null);
        
        // only perform security check if the class and method have meta data
        if (classMetaData != null) {
            String functionalIdentifier = classMetaData.functionalId();
            // access the MetaData of the method that is being invoked
            ServiceMetaData methodMetaData = MetaDataHelper.getServiceMetaData(clz, method);
            if (methodMetaData != null && param != null) {
                String businessEventType = methodMetaData.eventType();
                
                // do security check
                UserContext userContext = param.getUserContext();
                BaseSecurityManager baseSecurityManager = userContext.getSecurityManager(); 
                boolean hasAuthority = baseSecurityManager.hasAddInquiryUpdateAuthority(userContext, 
                		                                                                functionalIdentifier, 
                		                                                                businessEventType);
                if (!hasAuthority)
                    throw new SecurityException("User not authorized to perform this transaction");                
            }
        }

        return methodInvocation.proceed();
    }	
}
