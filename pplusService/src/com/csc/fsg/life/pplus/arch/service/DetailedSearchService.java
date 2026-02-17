package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AddrModel;
import com.csc.fsg.life.pplus.arch.bo.AgtccModel;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.ContractModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;


public interface DetailedSearchService extends Service
{
	public Producer findProducer(ServiceParam param, Producer producer)throws DataAccessException;
	
	public Object findAlphaRecords(ServiceParam param, InquiryRequest inquiryRequest)
	throws BusinessException, ServiceManagerException;

	public List<AgthistModel> selectListFromAGTHIST(UserContext userContext,
			AgthistModel agthistModel)throws DataAccessException;

	public List<AprModel> selectByMstrAgtIdFromAPR(UserContext userContext,
			AprModel requestData)throws DataAccessException;

	public List<ContractModel> selectListFromCONTRACT(
			UserContext userContext, ContractModel request)throws DataAccessException;

	public List<AddrModel> selectListFromADDR(UserContext context,
			AddrModel model)throws DataAccessException;
	
	public List<AgtccModel> selectListFromAGTCC(UserContext context,
			AgtccModel model)throws DataAccessException;
    
    // inquire APR By CompanyCode, AgentId
    public AprModel inquireAPRByCompanyCodeAgentId(AprModel model, UserContext context)
	throws DataAccessException;

    public AprModel selectAgentNameFromAPR(AprModel model, UserContext context)
	throws DataAccessException;
	
	public void findSuperiorNameInfo(AprModel aprModel, ServiceParam param)
	throws DataAccessException;
	
	public void findTemplateInfo(AprModel aprModel, ServiceParam param)
	throws DataAccessException;
// SHK 09/13/2011 122540
	public List<AprModel> selectByTaxIdFromAPR(UserContext userContext, AprModel requestData) throws DataAccessException;
// SHK 09/13/2011 122540
}