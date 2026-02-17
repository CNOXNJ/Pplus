package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CompfaModel;
import com.csc.fsg.life.pplus.arch.dao.CompfaDAO;
import com.csc.fsg.life.pplus.arch.dao.CompfaDAOImpl;

@Service("companyFinancialAccountService")
public class CompanyFinancialAccountServiceImpl
	extends BusinessService
	implements CompanyFinancialAccountService
{
	public List<CompfaModel> selectListFromCOMPFA(CompfaModel model, UserContext context)
	throws DataAccessException
	{
		List<CompfaModel> result = null;

			CompfaDAO compfaDao = new CompfaDAOImpl(context);
			result = compfaDao.selectListFromCOMPFA(model);
		
		if (result == null)
			result = new ArrayList<CompfaModel>();

		return result;
	}
	
	public void updateCOMPFA(CompfaModel model, UserContext context)
	throws BusinessException
	{
		CompfaDAO compfaDao = new CompfaDAOImpl(context);
		compfaDao.updateCOMPFA(model);
	}
	
	public void insertCOMPFA(CompfaModel model, UserContext context)
	throws BusinessException
	{
		CompfaDAO compfaDao = new CompfaDAOImpl(context);
		compfaDao.insertCOMPFA(model);
	}
}
