package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CompfaModel;

@ServiceMetaData (functionalId="rules.company.companyfinancialaccount")
public interface CompanyFinancialAccountService
	extends Service
{
	@ServiceMetaData (eventType="INQUIRY")
	public List<CompfaModel> selectListFromCOMPFA(CompfaModel model, UserContext context)
	throws DataAccessException;
	
	@ServiceMetaData (eventType="UPDATE")
	public void updateCOMPFA(CompfaModel model, UserContext context)
	throws BusinessException;
	
	@ServiceMetaData (eventType="ADD")
	public void insertCOMPFA(CompfaModel model, UserContext context)
	throws BusinessException;
}
