package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.PfcfModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfaModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfacompfaModel;
import com.csc.fsg.life.pplus.arch.dao.PfcfDAO;
import com.csc.fsg.life.pplus.arch.dao.PfcfDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.ProdfaDAO;
import com.csc.fsg.life.pplus.arch.dao.ProdfaDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.ProdfacompfaDAO;
import com.csc.fsg.life.pplus.arch.dao.ProdfacompfaDAOImpl;



@Service("producerAccountsService")
public class ProducerAccountsServiceImpl extends BusinessService
    implements ProducerAccountsService
{
	public List <ProdfacompfaModel> selectProdFinancialAccAddIndexValues(ProdfacompfaModel model, UserContext context)
	throws DataAccessException
	{
			List<ProdfacompfaModel> result = null;

			ProdfacompfaDAO prodfacompfaDao = new ProdfacompfaDAOImpl(context);
				result = prodfacompfaDao.selectProdFinancialAccAddIndexValues(model);
			
			if (result == null)
				result = new ArrayList<ProdfacompfaModel>();

			return result;
	}
	
	public List<ProdfaModel> selectListFromPRODFA(ProdfaModel prodfaModel, UserContext context)
	throws DataAccessException
	{
		List<ProdfaModel> result = null;

		ProdfaDAO prodfaDao = new ProdfaDAOImpl(context);
			result = prodfaDao.selectListFromPRODFA(prodfaModel);
		
		if (result == null)
			result = new ArrayList<ProdfaModel>();

		return result;
	}
	
	public List<PfcfModel> selectListFromPFCF(PfcfModel pfcfModel, UserContext context)
	throws DataAccessException
	{
		List<PfcfModel> result = null;

		PfcfDAO pfcfDao = new PfcfDAOImpl(context);
			result = pfcfDao.selectListFromPFCF(pfcfModel);
		
		if (result == null)
			result = new ArrayList<PfcfModel>();

		return result;
	}
	
	public void updatePRODFA(ProdfaModel model, UserContext context)
	throws DataAccessException
	{
		ProdfaDAOImpl prodfaDAO = new ProdfaDAOImpl(context);
		prodfaDAO.updatePRODFA(model);
	}
	
	public void insertPRODFA(ProdfaModel model, UserContext context)
	throws DataAccessException
	{
		ProdfaDAOImpl prodfaDAO = new ProdfaDAOImpl(context);
		prodfaDAO.insertPRODFA(model);
	}
	
	public void deletePRODFA(ProdfaModel model, UserContext context)
	throws DataAccessException
	{
		ProdfaDAOImpl prodfaDAO = new ProdfaDAOImpl(context);
		prodfaDAO.deletePRODFA(model);
	}
}
