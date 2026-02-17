package com.csc.fsg.life.biz.service;

import java.io.Serializable;
import java.lang.reflect.Method;

import org.aopalliance.intercept.MethodInterceptor;
import org.aopalliance.intercept.MethodInvocation;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.TransactionDefinition;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;

import com.csc.fsg.life.biz.meta.MetaDataHelper;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.common.config.IbatisApplicationEnvironmentBean;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.security.BaseSecurityManager;
import com.csc.fsg.life.security.SecurityException;

/* Modifications: ENHT0085, ENH988 */

/**
 * This class will intercept all method calls on all services.
 */
public class ServiceInterceptor implements MethodInterceptor,Serializable 
{
	/** Logger for the SecurityInterceptor class. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");

	/**
	 * Called when a method on a BusinessService is invoked.  Performs the following: 
	 * 
	 * <ul>
     *   <li>Security check to verify that the user is authorized to perform the operation
     *   <li>Validation
     *   <li>Database transaction demarcation, if necessary
     * </ul>
	 */
	public Object invoke(MethodInvocation methodInvocation) 
	    throws Throwable
	{
	    Object result = null;
	       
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
					param = (ServiceParam) argument;
					break;
				}
			}
		}

		// access the MetaData of the class
		ServiceMetaData classMetaData = MetaDataHelper.getServiceMetaData(clz, null);
		
		// access the MetaData of the method that is being invoked
		ServiceMetaData methodMetaData = MetaDataHelper.getServiceMetaData(clz,	method);

		// perform security check to see if user has authority to invoke method
        securityCheck(param, classMetaData, methodMetaData);
		    
	    // perform any service validations, if necessary
	    validate(param, methodMetaData);
	    
		// wrap the invocation in a database transaction, if necessary
	    TransactionInfo transactionInfo = startTransaction(param, methodMetaData);

		try {
			result = methodInvocation.proceed();
// SHK 01/06/2015 136543
		} catch (DataAccessException dae) {
			if (dae.getMessage().contains("SQLSTATE=58009") || dae.getMessage().contains("SQLSTATE=08506")) {
				result = retry58009(methodInvocation, transactionInfo);
			} else {
				rollbackTransaction(transactionInfo);
				throw dae;
			}
// SHK 01/06/2015 136543
		} catch (Exception e) {
			rollbackTransaction(transactionInfo);
			
			throw e;
		}

		commitTransaction(transactionInfo);
		
		return result;
	}

// SHK 01/06/2015 136543
	private Object retry58009(MethodInvocation methodInvocation, TransactionInfo transactionInfo) throws Throwable {
		try {
			System.out.println("ServiceInterceptor.invoke: SQLSTATE=58009 or 08506, trying again");
			return methodInvocation.proceed();
		} catch (DataAccessException dae) {
			if (dae.getMessage().contains("SQLSTATE=58009") || dae.getMessage().contains("SQLSTATE=08506")) {
				return retry58009(methodInvocation, transactionInfo);
			} else {
				rollbackTransaction(transactionInfo);
				throw dae;
			}
		} catch (Exception e) {
			rollbackTransaction(transactionInfo);
			throw e;
		}
	}
// SHK 01/06/2015 136543
	/**
     * If the given method meta data specifies that a database transaction is necessary,
     * create a transaction.
     * @param param            service parameter
     * @param methodMetaData   meta data pertaining to the method being invoked
     * @return the TransactionInfo object containing the transaction information
     */
	private TransactionInfo startTransaction(ServiceParam param, ServiceMetaData methodMetaData)
	{
        if (!isTransactionMetaDataFound(methodMetaData))
            return null;
        
	    UserContext userContext = param.getUserContext();
        IbatisApplicationEnvironmentBean appEnvBean = 
            (IbatisApplicationEnvironmentBean) userContext.getApplicationEnvironment();

        DataSourceTransactionManager transactionManager = 
            new DataSourceTransactionManager(appEnvBean.getJndiDataSource());
        DefaultTransactionDefinition tranDefinition = new DefaultTransactionDefinition();
        tranDefinition.setIsolationLevel(methodMetaData.isolationLevel());
        
        TransactionStatus transactionStatus = transactionManager.getTransaction(tranDefinition);
        
        return new TransactionInfo(transactionManager, transactionStatus);
	}
	
	/**
     * @param metaData   Metadata pertaining to the method being invoked
     * @return A flag indicating whether any transaction-related directives 
     *         have been found in the given metaData.  
	 */
	private boolean isTransactionMetaDataFound(ServiceMetaData metaData)
	{
		if (metaData == null)
			return false;
		
		return (metaData.transaction() || metaData.isolationLevel() >= 0);
	}
	
	/**
     * Commit the database transaction based on the given transaction information.
     * @param transactionInfo information pertaining to the current transaction
     */
    private void commitTransaction(TransactionInfo transactionInfo)
    {       
        if (transactionInfo != null) {
            log.info("Committing transaction");
            DataSourceTransactionManager transactionManager = transactionInfo.getTransactionManager();
            transactionManager.commit(transactionInfo.getTransactionStatus());
        }
    }
    
	/**
     * Rollback the database transaction based on the given transaction information.
     * @param transactionInfo information pertaining to the current transaction
     */
	private void rollbackTransaction(TransactionInfo transactionInfo)
	{
	    if (transactionInfo != null) {
	        log.info("Rolling back transaction");
    	    DataSourceTransactionManager transactionManager = transactionInfo.getTransactionManager();
    	    transactionManager.rollback(transactionInfo.getTransactionStatus());
	    }
	}
	
	/**
	 * If the given method meta data specifies that validation is necessary,
	 * invoke the validator contained on the service.
	 * @param param            service parameter
	 * @param methodMetaData   meta data pertaining to the method being invoked
	 * @throws ServiceValidationException
	 */
    private void validate(ServiceParam param, ServiceMetaData methodMetaData)
        throws ServiceValidationException
    {       
        // if validate, invoke the validator
        if (methodMetaData != null && methodMetaData.validate()) {
            Service service = (Service) AopContext.currentProxy();
            ServiceValidator validator = service.getValidator();
            validator.validate(param);
        }
    }

    /**
     * If the given method meta data specifies that validation is necessary,
     * invoke the validator contained on the service.
     * @param param            service parameter
     * @param classMetaData    meta data pertaining to the class
     * @param methodMetaData   meta data pertaining to the method being invoked
     * @throws SecurityException security check failed for the current user
     */
// SHK
    public void securityCheck(ServiceParam param, ServiceMetaData classMetaData, ServiceMetaData methodMetaData) throws SecurityException {
// SHK
        if (classMetaData != null) {
            String functionalIdentifier = classMetaData.functionalId();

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
    }
    
    /**
     * Container class for transaction related information.
     */
    protected class TransactionInfo 
    {    
        private TransactionStatus transactionStatus = null;
        private DataSourceTransactionManager transactionManager = null;
        
        public TransactionInfo(DataSourceTransactionManager transactionManager, 
                               TransactionStatus transactionStatus)
        {
            this.transactionManager = transactionManager;
            this.transactionStatus = transactionStatus;
        }

        public TransactionStatus getTransactionStatus()
        {
            return transactionStatus;
        }

        public DataSourceTransactionManager getTransactionManager()
        {
            return transactionManager;
        }        
    }
}
