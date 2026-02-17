package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprModelImpl;
import com.csc.fsg.life.pplus.arch.bo.ContedModel;
import com.csc.fsg.life.pplus.arch.bo.ContedModelImpl;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ProducerContEducationSegment;


public interface ProducerAuthorizationContEducationService extends Service
{
    
	// Inquires MasterCompanyCode and MastrerAgentIdb from Apr Table
    @ServiceMetaData (eventType="INQUIRY")
    public AprModel getCmpnyCodeAgntId(AprModelImpl model,UserContext context)
	throws BusinessException;
    
    // Inquires the Index
    @ServiceMetaData (eventType="INQUIRY")
    public List<ContedModel> getContedIndex(ContedModelImpl model, UserContext context)
	throws BusinessException;
    
    // Inquires Detail fields from Conted Table
    @ServiceMetaData (eventType="INQUIRY")
    public ContedModel getContedDetails(ContedModelImpl model,PPlusUserContext context)
	throws BusinessException;
   
    // Add
    public void add(ServiceParam param, ProducerContEducationSegment producerContEducationSegment)
    	throws BusinessException, ServiceManagerException;
    
    // Update
    public void update(ServiceParam param, ProducerContEducationSegment producerContEducationSegment)
	throws BusinessException, ServiceManagerException;
    
    // Delete
    public void delete(ServiceParam param, ProducerContEducationSegment producerContEducationSegment)
	throws BusinessException, ServiceManagerException;
}
