package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.ProdfacompfaModel;

/**
	Data access interface for table MPRFC.
**/
public interface ProdfacompfaDAO
{

	public List <ProdfacompfaModel> selectListFromProdfacompfa(ProdfacompfaModel model) throws DataAccessException;
	
	public List <ProdfacompfaModel> selectProdFinancialAccAddIndexValues(ProdfacompfaModel model)
	throws DataAccessException;

}
