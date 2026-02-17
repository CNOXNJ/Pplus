package com.conseco.limraaml;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;

/**
	Data access class for table LIMRAAML.
**/
public class LimraAmlDAOImpl extends BaseSqlMapSupport implements LimraAmlDAO {
    public LimraAmlDAOImpl(UserContext context) {
        super(context);
    }

	public LimraAmlModel selectByPrimaryKey(LimraAmlModel model) {
		return (LimraAmlModel) getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromLIMRAAML", model);
	}

	public LimraAmlModel insertLIMRAAML(LimraAmlModel model) throws DataAccessException {
		return (LimraAmlModel) getSqlMapClientTemplate().insert("insertLIMRAAML", model);
	}

	public int deleteLIMRAAML(LimraAmlModel model) throws DataAccessException {
		return getSqlMapClientTemplate().delete("deleteLIMRAAML", model);
	}
}
