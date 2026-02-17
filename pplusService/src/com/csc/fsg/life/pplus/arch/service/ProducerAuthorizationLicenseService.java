package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.LicenseLoaModel;
import com.csc.fsg.life.pplus.arch.bo.LicenseModel;
import com.csc.fsg.life.pplus.arch.bo.LicloaModel;
import com.csc.fsg.life.pplus.arch.bo.Tob8oModel;
import com.csc.fsg.life.pplus.arch.bo.TobfoModel;
import com.csc.fsg.life.pplus.producer.bo.ProducerLicenseLoaSegment;
import com.csc.fsg.life.pplus.producer.bo.ProducerLicenseSegment;




public interface ProducerAuthorizationLicenseService extends Service
{
    
    // Add License
    public void addLicense(ServiceParam param, ProducerLicenseSegment producerLicenseSegment, List<ProducerLicenseLoaSegment> producerLicenseLoaSegment)
    	throws BusinessException, ServiceManagerException;
    
    // Update License
    public void updateLicense(ServiceParam param, ProducerLicenseSegment producerLicenseSegment)
    	throws BusinessException, ServiceManagerException;
    
    // Terminate License
    public void updateLicense(ServiceParam param, List<ProducerLicenseLoaSegment> producerLicenseLoaSegment,ProducerLicenseSegment producerLicenseSegment)
    	throws BusinessException, ServiceManagerException;
    
    // Terminate License
    public void updateLicense(ServiceParam param, List<ProducerLicenseLoaSegment> producerLicenseLoaSegment)
    	throws BusinessException, ServiceManagerException;
    
    // Delete License
    public void deleteLicense(ServiceParam param, ProducerLicenseSegment producerLicenseSegment)
    	throws BusinessException, ServiceManagerException;
    
    // Add Loa
    public void addLoa(ServiceParam param, ProducerLicenseLoaSegment producerLicenseLoaSegment)
    	throws BusinessException, ServiceManagerException;
    
    // Update Loa
    public void updateLoa(ServiceParam param, ProducerLicenseLoaSegment producerLicenseLoaSegment)
    	throws BusinessException, ServiceManagerException;
    
    // Delete Loa
    public void deleteLoa(ServiceParam param, ProducerLicenseLoaSegment producerLicenseLoaSegment)
    	throws BusinessException, ServiceManagerException;
    
    // inquire License
    public List<LicenseModel> inquireSelectListFromLICENSE(LicenseModel model, UserContext context)
	throws DataAccessException;
    
    // inquire License by Primary key
    public LicenseModel selectByPrimaryKeyFromLICENSE(LicenseModel model, UserContext context)
	throws DataAccessException;
    
    // inquire LOA
    public List<LicloaModel> inquireSelectListFromLICLOA(LicloaModel model, UserContext context)
	throws DataAccessException;
    
    // inquire TOB80
    public List<Tob8oModel> inquireSelectListFromTOB8O(Tob8oModel model, UserContext context)
	throws DataAccessException;
    
    // inquire License
    public List<TobfoModel> inquireSelectListFromTOBFO(TobfoModel model, UserContext context)
	throws DataAccessException;
    
    //inquire LOA
    public List<TobfoModel> selectDefaultLicLoaValueFromTOBFO(TobfoModel model, UserContext context)
	throws DataAccessException;
    
    //inquire LOA
    public List<LicenseLoaModel> selectListFromLicenseLoa(LicenseLoaModel model, UserContext context)
	throws DataAccessException;

}
