package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.bo.PifModel;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;


public interface ClassicSearchService extends Service
{
	public List<AcrModel> selectAgentProfileFromACR(UserContext userContext,
			AcrModel model)throws DataAccessException;

	public Object findPolicy(ServiceParam param, InquiryRequest inquiryRequest)
	throws BusinessException, ServiceManagerException;
	
	public String findTaxIdforNPN (ServiceParam param , String npnId)
	throws DataAccessException;
	
	public String findProducerIdForLegacyId(ServiceParam param ,String companyCode , String legacyId)
	throws DataAccessException;

	public Agency findOfficeAgency(ServiceParam param, Agency requestData)
	throws DataAccessException;
	
	public boolean findCaseId(ServiceParam param, PolicyCommission policyComm)
	throws DataAccessException;
    
    // inquire MPR 
    public List<MprModel> inquireMPR(MprModel model, UserContext context)
	throws DataAccessException;	
    
	public List<AcrModel> selectListFromACR(AcrModel acrmodel, UserContext userContext)
	throws DataAccessException;
	
	public AgencyModel selectByPrimaryKey(UserContext context,
			AgencyModel requestModel)throws DataAccessException;

	public PifModel selectByPrimaryKey(UserContext context, PifModel requestData)
	throws DataAccessException;
}
