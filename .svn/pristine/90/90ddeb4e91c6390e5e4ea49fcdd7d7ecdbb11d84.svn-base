package com.csc.fsg.life.biz.dao;

import java.util.List;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.tools.xml.simple.SimpleXMLEncoder;
import com.ibatis.sqlmap.engine.mapping.statement.DefaultRowHandler;

/**
 * Extends the Spring class <code>SqlMapClientDaoSupport</code> in order
 * to simplify the data access logic and to include the use of a RowHandler.
 * The RowHandler, in this case, will be called for each result object in 
 * a ResultSet.  It will then set each result object's initial state, so 
 * that subsequent processing can easily determine if the object has been 
 * updated.
 */
public abstract class BaseSqlMapClientDaoSupport extends SqlMapClientDaoSupport
{
    public void insert(String statement, Object model) {       
        getSqlMapClientTemplate().insert(statement, model);
        
        // update the initial state of the object after successful insert
        if (model instanceof BaseBusinessObject) {
            BaseBusinessObject bo = (BaseBusinessObject)model;           
            String state = new SimpleXMLEncoder().buildXML(bo);
            bo.setInitialState(state);
        }
    }
    
    public void update(String statement, Object model) {
        getSqlMapClientTemplate().update(statement, model);
    }
    
    public void delete(String statement, Object model) {
        getSqlMapClientTemplate().delete(statement, model);
    }
    
    public Object queryForObject(String statement, Object model) {
        return getSqlMapClientTemplate().queryForObject(statement, model);
    }
    
    public List queryForList(String statement, Object model) {
        DefaultRowHandler rowHandler = new ObjectStateRowHandler();
        getSqlMapClientTemplate().queryWithRowHandler(statement, model, rowHandler);
        
        return rowHandler.getList();
    }
}