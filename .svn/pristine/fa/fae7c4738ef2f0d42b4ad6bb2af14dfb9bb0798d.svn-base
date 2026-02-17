package com.csc.fsg.life.pplus.arch.dao;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AddrMprAprpfModel;

public class AddrMprAprpfDAOImpl extends BaseSqlMapSupport
implements AddrMprAprpfDAO{

	public AddrMprAprpfDAOImpl(UserContext context)
    {
        super(context);
    }
    	
	public AddrMprAprpfModel selectFromAddrMprAprpf(AddrMprAprpfModel model)throws DataAccessException
	{
		return (AddrMprAprpfModel)getSqlMapClientTemplate().queryForObject("selectFromAddrMprAprpf", model);
	}
	
}
