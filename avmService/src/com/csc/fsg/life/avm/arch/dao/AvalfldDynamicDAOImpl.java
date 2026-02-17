package com.csc.fsg.life.avm.arch.dao;

import java.util.*;
import java.sql.*;

// Life Common
import com.csc.fsg.life.context.UserContext;

// Spring Framework
import org.springframework.dao.*;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

// Data Models
import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.avm.arch.bo.*;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;

public class AvalfldDynamicDAOImpl 
	extends BaseSqlMapSupport
	implements AvalfldDynamicDAO
{

    public AvalfldDynamicDAOImpl(UserContext context)
    {
        super(context);
    }
		
	/**
	 *	Query AVALFLD for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 */
	public List selectListFromAVALFLD(AvFieldIndexModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromAVALFLD", model);
	}
}
