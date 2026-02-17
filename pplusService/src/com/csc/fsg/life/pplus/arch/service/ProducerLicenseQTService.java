package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.ApptctyModel;
import com.csc.fsg.life.pplus.arch.bo.ApptloaModel;
import com.csc.fsg.life.pplus.arch.bo.ContedModel;
import com.csc.fsg.life.pplus.arch.bo.FinraModel;
import com.csc.fsg.life.pplus.arch.bo.LicloaModel;


public interface ProducerLicenseQTService extends Service
{
	
	public List <LicloaModel> selectListFromLICLOA(UserContext userContext,
			LicloaModel licloaModel) throws DataAccessException;
	
	public List<ApptloaModel> selectListFromAPPTLOA(UserContext userContext,
			ApptloaModel apptloaModel) throws DataAccessException;
	
	public List<FinraModel> selectListFromFINRA(UserContext userContext,
			FinraModel finraModel) throws DataAccessException;
	
	public List<ContedModel> selectListFromCONTED(UserContext userContext,
			ContedModel contedModel) throws DataAccessException;
	
	public List<ApptctyModel> selectListFromAPPTCTY(UserContext userContext,
			ApptctyModel apptctyModel) throws DataAccessException;

}
