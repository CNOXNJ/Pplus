package com.csc.fsg.life.biz.dao;

import com.csc.fsg.life.common.config.IbatisApplicationEnvironmentBean;
import com.csc.fsg.life.context.UserContext;

/**
 * Extends the Spring class <code>SqlMapClientDaoSupport</code> in order
 * to build it from the <code>UserContext</code>.
 */
public abstract class BaseSqlMapSupport extends BaseSqlMapClientDaoSupport
{
	/**
	 * Build this class from the <code>UserContext</code>.
	 * <p>
	 * This allows the DAO to dynamically connect to the appropriate 
	 * data source based on the environment the user has chosen at runtime.
	 * 
	 * @param context The user context.
	 */
    public BaseSqlMapSupport(UserContext context)
    {
        IbatisApplicationEnvironmentBean applicationEnvironment = 
            (IbatisApplicationEnvironmentBean)context.getApplicationEnvironment();
        
        setSqlMapClient(applicationEnvironment.getSqlMapClient());
    }
}
