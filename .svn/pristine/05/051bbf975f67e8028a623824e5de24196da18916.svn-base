package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.ApptctyModel;
import com.csc.fsg.life.pplus.arch.bo.ApptloaModel;
import com.csc.fsg.life.pplus.arch.bo.ContedModel;
import com.csc.fsg.life.pplus.arch.bo.FinraModel;
import com.csc.fsg.life.pplus.arch.bo.LicloaModel;
import com.csc.fsg.life.pplus.arch.dao.ApptctyDAO;
import com.csc.fsg.life.pplus.arch.dao.ApptctyDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.ApptloaDAO;
import com.csc.fsg.life.pplus.arch.dao.ApptloaDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.ContedDAO;
import com.csc.fsg.life.pplus.arch.dao.ContedDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.FinraDAO;
import com.csc.fsg.life.pplus.arch.dao.FinraDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.LicloaDAO;
import com.csc.fsg.life.pplus.arch.dao.LicloaDAOImpl;



@Service("producerLicenseQTService")
public class ProducerLicenseQTServiceImpl extends BusinessService
    implements ProducerLicenseQTService
{

	public List <LicloaModel> selectListFromLICLOA(UserContext userContext,
			LicloaModel licloaModel) throws DataAccessException {
		return getLicloaDAO(userContext).selectListFromLICLOA(licloaModel);
	}
	
	public List<ApptloaModel> selectListFromAPPTLOA(UserContext userContext,
			ApptloaModel apptloaModel) throws DataAccessException {
		return getApptloaDAO(userContext).selectListFromAPPTLOA(apptloaModel);
	}
	
	public List<FinraModel> selectListFromFINRA(UserContext userContext,
			FinraModel finraModel) throws DataAccessException {
		return getFinraDAO(userContext).selectListFromFINRA(finraModel);
	}
	
	public List<ContedModel> selectListFromCONTED(UserContext userContext,
			ContedModel contedModel) throws DataAccessException {
		return getContedDAO(userContext).selectListFromCONTED(contedModel);
	}
	
	public List<ApptctyModel> selectListFromAPPTCTY(UserContext userContext,
			ApptctyModel apptctyModel) throws DataAccessException {
		return getApptctyDAO(userContext).selectListFromAPPTCTY(apptctyModel);
	}

	private LicloaDAO getLicloaDAO(UserContext userContext) {
		return (new LicloaDAOImpl(userContext));
	}
	
	private ApptloaDAO getApptloaDAO(UserContext userContext) {
		return (new ApptloaDAOImpl(userContext));
	}
	
	private FinraDAO getFinraDAO(UserContext userContext) {
		return (new FinraDAOImpl(userContext));
	}
	
	private ContedDAO getContedDAO(UserContext userContext) {
		return (new ContedDAOImpl(userContext));
	}
	
	private ApptctyDAO getApptctyDAO(UserContext userContext) {
		return (new ApptctyDAOImpl(userContext));
	}
	
}
