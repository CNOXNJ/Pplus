package com.csc.fsg.life.common.config;

import java.util.Properties;

import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.orm.ibatis.SqlMapClientFactoryBean;

import com.ibatis.sqlmap.client.SqlMapClient;

public class IbatisApplicationEnvironmentBean extends ApplicationEnvironmentBean
{
    private SqlMapClient sqlMapClient = null;

    /**
     * Returns the SqlMapClient.
     * 
     * @return the SqlMapClient value.
     * @see #setSqlMapClient
     */
    public SqlMapClient getSqlMapClient()
    {
        if (sqlMapClient == null)
            buildSqlMapClient();

        return sqlMapClient;
    }

    /**
     * Build the SqlMapClient for the chosen environment.
     */
    private void buildSqlMapClient()
    {

        EnvDbInfoBean dataInfo = getDefaultEnvDbInfo(EnvDbInfoBean.TYPE_DATA);
        EnvDbInfoBean ruleInfo = getDefaultEnvDbInfo(EnvDbInfoBean.TYPE_RULE);

        // build the sql map client for this environment
        try {            
            SqlMapClientFactoryBean factory = new SqlMapClientFactoryBean();
            ResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
            Resource[] resources = resolver.getResources("classpath*:com/**/sql-map-config.xml");
            factory.setConfigLocations(resources); 
            factory.setDataSource(getJndiDataSource());
            
            Properties props = new Properties();
            props.setProperty("schema", dataInfo.getSchema());
            if (ruleInfo != null)
                props.setProperty("businessRulesSchema", ruleInfo.getSchema());
            factory.setSqlMapClientProperties(props);
            factory.afterPropertiesSet();
            sqlMapClient = (SqlMapClient)factory.getObject();
            
        } catch (Exception e) {
            log.error("Unable to create sqlMapClient for environment " + getName()
                    + ".  Failed with error: " + e.getMessage());
        }
    }

    /**
     * Sets the SqlMapClient.
     * 
     * @param sqlMapClient the new SqlMapClient value.
     * @see #getSqlMapClient
     */
    public void setSqlMapClient(SqlMapClient sqlMapClient)
    {
        this.sqlMapClient = sqlMapClient;
    }
}
