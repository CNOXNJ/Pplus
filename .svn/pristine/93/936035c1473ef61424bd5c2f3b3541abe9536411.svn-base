package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.PfcfModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfaModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfacompfaModel;

@ServiceMetaData (functionalId="producer.financial.accounts")
public interface ProducerAccountsService extends Service
{
	@ServiceMetaData (eventType="INQUIRY")
	public List <ProdfacompfaModel> selectProdFinancialAccAddIndexValues(ProdfacompfaModel model, UserContext context)
	throws DataAccessException;
	
	@ServiceMetaData (eventType="INQUIRY")
	public List<ProdfaModel> selectListFromPRODFA(ProdfaModel prodfaModel, UserContext context)
	throws DataAccessException;
	
	@ServiceMetaData (eventType="INQUIRY")
	public List<PfcfModel> selectListFromPFCF(PfcfModel pfcfModel, UserContext context)
	throws DataAccessException;
	
	@ServiceMetaData (eventType="UPDATE")
	public void updatePRODFA(ProdfaModel model, UserContext context)
	throws DataAccessException;

	@ServiceMetaData (eventType="ADD")
	public void insertPRODFA(ProdfaModel model, UserContext userContext)
	throws DataAccessException;
	
	@ServiceMetaData (eventType="DELETE")
	public void deletePRODFA(ProdfaModel model, UserContext userContext)
	throws DataAccessException;
}
