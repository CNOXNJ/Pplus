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
import com.csc.fsg.life.pplus.arch.bo.FinraModel;
import com.csc.fsg.life.pplus.arch.bo.FinraModelImpl;
import com.csc.fsg.life.pplus.arch.bo.ProducerFinra;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ProducerFinraLicenseSegment;

/**
 *  Modification ENH905B
 */

public interface ProducerAuthorizationFinraService extends Service
{
    //Inquires the Index
    @ServiceMetaData (eventType="INQUIRY")
    public List<FinraModel> getFinraIndex(FinraModel model, UserContext context)
	throws BusinessException;
    
    //Inquires Detail fields from Apptloa Table
    @ServiceMetaData (eventType="INQUIRY")
    public FinraModel getFinraDetails(FinraModel model,PPlusUserContext context)
	throws BusinessException;
   
    // Add
    public void add(ServiceParam param, ProducerFinraLicenseSegment producerFinraLicenseSegment)
    	throws BusinessException, ServiceManagerException;
    
    public void update(ServiceParam param, ProducerFinraLicenseSegment producerFinraLicenseSegment)
	throws BusinessException, ServiceManagerException;
    
    public void delete(ServiceParam param, ProducerFinraLicenseSegment producerFinraLicenseSegment)
	throws BusinessException, ServiceManagerException;

	
}
