package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.policy.bo.AgentCommission;



@ServiceMetaData (functionalId="producer.maintenance.agreements")
public interface AgreementInquiryMaintenanceService extends Service
{
    
	// Inquire
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquire(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;
    
    // Add
	@ServiceMetaData (eventType="ADD")
    public void add(ServiceParam param, AgentCommission agentCommission)
    	throws BusinessException, ServiceManagerException;
    
    // Update
	@ServiceMetaData (eventType="UPDATE")
    public void update(ServiceParam param, AgentCommission agentCommission)
    	throws BusinessException, ServiceManagerException;
    
    // Delete
	@ServiceMetaData (eventType="DELETE")
    public void delete(ServiceParam param, AgentCommission agentCommission)
    	throws BusinessException, ServiceManagerException;

	@ServiceMetaData (eventType="INQUIRY")
	public Object inquireAgentCommission(ServiceParam param,InquiryRequest inquiryRequest)
		throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData (eventType="INQUIRY")
	public Object findActiveAcr(ServiceParam param,InquiryRequest inquiryRequest)
	throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData (eventType="INQUIRY")
	public List<AcrHindexModel> inquireACRHINDEX(AcrHindexModel model, UserContext context)
	throws DataAccessException;

	@ServiceMetaData (eventType="INQUIRY")
	public AprModel inquireTemplateNameFromAPR(AprModel model, UserContext context)
	throws DataAccessException;
	
	@ServiceMetaData (eventType="INQUIRY")
	public Object uplineValidation(ServiceParam param, InquiryRequest inquiryRequest)
	throws BusinessException, ServiceManagerException;
// SHK
	public List<AcrHindexModel> inquireHierarchy(AcrHindexModel model, UserContext context) throws DataAccessException;
// SHK
}
