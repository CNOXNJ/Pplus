package com.csc.fsg.life.pplus.arch.service;

import java.util.*;

import com.csc.fsg.life.context.UserContext;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import org.springframework.dao.DataAccessException;
import com.csc.fsg.life.security.SecurityException;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;



// business objects
import com.csc.fsg.life.pplus.arch.bo.IdChange;



@ServiceMetaData (functionalId="producer.id.change")
public interface IdChangeService extends Service
{
    
    // Add
	@ServiceMetaData (eventType="ADD")
    public void add(ServiceParam param, IdChange idChange)
    	throws BusinessException, ServiceManagerException;
    
    // Update
	@ServiceMetaData (eventType="UPDATE")
    public void update(ServiceParam param, IdChange idChange)
    	throws BusinessException, ServiceManagerException;
    
    // Delete
	@ServiceMetaData (eventType="DELETE")
    public void delete(ServiceParam param, IdChange idChange)
    	throws BusinessException, ServiceManagerException;
	
	@ServiceMetaData (eventType="DELETE")
    public void updateTrxFromRtrx(RtrxModel model, UserContext context)
	throws DataAccessException,SecurityException;
}
