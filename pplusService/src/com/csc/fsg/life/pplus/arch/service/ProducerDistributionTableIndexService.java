package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.DistModel;
import com.csc.fsg.life.pplus.arch.bo.Dists1Model;
import com.csc.fsg.life.pplus.arch.bo.Vvsova1;



@ServiceMetaData (functionalId="producer.financial.distribution")
public interface ProducerDistributionTableIndexService extends Service
{
    
	// Validate
	@ServiceMetaData (eventType="INQUIRY")
    public Object validate(ServiceParam param, Vvsova1 validate)
    	throws BusinessException, ServiceManagerException;

	@ServiceMetaData (eventType="INQUIRY")
    public DistModel selectByPrimaryKey(UserContext context, DistModel distModel)
	throws DataAccessException;

	@ServiceMetaData (eventType="INQUIRY")
    public List<DistModel> selectListFromDIST(UserContext context, DistModel distModel)
	throws DataAccessException;

	@ServiceMetaData (eventType="ADD")
	public DistModel insertDIST(UserContext context, DistModel distModel) 
	throws DataAccessException;
	
	@ServiceMetaData (eventType="DELETE")
    public int deleteDIST(UserContext context, DistModel distModel)
	throws DataAccessException;
    
	@ServiceMetaData (eventType="UPDATE")
    public int updateTermDIST(UserContext context, DistModel distModel)
	throws DataAccessException;
    
	@ServiceMetaData (eventType="INQUIRY")
    public List<DistModel> selectTemplatesFromDIST(UserContext context, DistModel distModel)
	throws DataAccessException;
    
	@ServiceMetaData (eventType="UPDATE")
    public int updateDIST(UserContext context, DistModel distModel)
	throws DataAccessException;
    
	@ServiceMetaData (eventType="INQUIRY")
    public List<DistModel> selectDistIDFromDIST(UserContext context, DistModel distModel)
	throws DataAccessException;
    
	@ServiceMetaData (eventType="INQUIRY")
    public DistModel selectTemplateFromDIST(UserContext context, DistModel distModel)
	throws DataAccessException;
    
	@ServiceMetaData (eventType="INQUIRY")
    public Dists1Model selectByPrimaryKey(UserContext context, Dists1Model dists1Model)
	throws DataAccessException;
    
	@ServiceMetaData (eventType="INQUIRY")
    public List<Dists1Model> selectListFromDISTS1(UserContext context, Dists1Model dists1Model)
	throws DataAccessException;
    
	@ServiceMetaData (eventType="INQUIRY")
    public int deleteDISTS1(UserContext context, Dists1Model dists1Model)
	throws DataAccessException;
    
	@ServiceMetaData (eventType="ADD")
    public Dists1Model insertDISTS1(UserContext context, Dists1Model dists1Model)
	throws DataAccessException;
    
	@ServiceMetaData (eventType="UPDATE")
    public int updateTermDISTS1(UserContext context, Dists1Model dists1Model)
	throws DataAccessException;
    
	@ServiceMetaData (eventType="DELETE")
	public int delete2DISTS1(UserContext context, Dists1Model dists1Model)
	throws DataAccessException;
    
	@ServiceMetaData (eventType="UPDATE")
    public int updateDISTS1(UserContext context, Dists1Model dists1Model)
	throws DataAccessException;
    
	@ServiceMetaData (eventType="ADD")
    public Dists1Model insert1DISTS1(UserContext context, Dists1Model dists1Model)
	throws DataAccessException;
    
	@ServiceMetaData (eventType="INQUIRY")
    public int selectSerialKeyNoChildFromDISTS1(UserContext context, Dists1Model dists1Model)
	throws DataAccessException;
}
