package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.DtrxModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Polhies1Model;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.producer.bo.AgentHierarchyChangeTrx;
import com.csc.fsg.life.security.SecurityException;

@ServiceMetaData (functionalId="policy.maintenance.policyhierarchyreplacement")
public interface PolicyHierarchyReplacementService extends Service
{
    
	// Inquire ProducerGroup
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquireProducerHierarchy(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;
    
    // Inquire Agent Name
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquireAgentName(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;
    
    // Inquire Agent Hierarchy Change
	@ServiceMetaData (eventType="INQUIRY")
    public Object inquireChangeAgent(ServiceParam param, InquiryRequest inquiryRequest)
    	throws BusinessException, ServiceManagerException;
    
    // Update
	@ServiceMetaData (eventType="UPDATE")
    public void update(ServiceParam param, AgentHierarchyChangeTrx agentHierarchyChangeTrx)
    	throws BusinessException, ServiceManagerException;
    
    //Add
	@ServiceMetaData (eventType="ADD")
    public void add(ServiceParam param, AgentHierarchyChangeTrx agentHierarchyChangeTrx)
	throws BusinessException, ServiceManagerException;
	
	//Inquire
	@ServiceMetaData (eventType="INQUIRY")
    public List<Polhies1Model> inquireSelectListFromPOLHIES1(Polhies1Model model, UserContext context)
	throws DataAccessException;
	
	@ServiceMetaData (eventType="UPDATE")
    public void updateTrxFromRtrx(RtrxModel model, UserContext context)
	throws DataAccessException,SecurityException;
	
	//Inquire
	@ServiceMetaData (eventType="INQUIRY")
	public List<DtrxModel> inquireTrxFromDtrx(DtrxModel model, UserContext context)
	throws DataAccessException,SecurityException;
}
