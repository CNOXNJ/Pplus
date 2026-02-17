package com.csc.fsg.life.avm.arch.service;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvenvModel;
import com.csc.fsg.life.avm.arch.dao.AvenvDAO;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dbutils.UniqueNumberGenerator;

public class EnvironmentMaintenanceServiceImpl extends AvmBusinessService
    implements EnvironmentMaintenanceService
{
    private AvenvDAO avenvDAO = null;
	
    /**
     * Fetch a list of Environments based on the given criteria.
     */
    public List fetchEnvironments(ServiceParam param, AvenvModel avenvModel)
    {
    	return avenvDAO.selectListFromAVENV(avenvModel);
    }
    
    /**
     * Fetch and return from the database the id of the environment with the 
     * given key.
     * 
     * @param param Applicable run-time information.
     * @param environmentKey the key of the environment to get the id for.
     * 
     * @return The id of the environment with the given key.
     */
    public String getEnvironmentId(ServiceParam param, String environmentKey)
    {
        AvenvModel avenvModel = (AvenvModel)getBean("avenvModel");
        avenvModel.setEnvrnmntKey(environmentKey);
        
        List results = fetchEnvironments(param, avenvModel);
        if (results != null && results.size() > 0) {
            AvenvModel model = (AvenvModel)results.get(0);
            return model.getEnvrnmntId();
        }
        
        return null;
    }
    
    /**
     * Add an Environment to the database.
     */
    public void add(ServiceParam param, AvenvModel avenvModel)
    {
    	// generate unique key
    	String key = UniqueNumberGenerator.getUniqueNumber("AVENV");
    	avenvModel.setEnvrnmntKey(key);
    	
    	avenvDAO.insertAVENV(avenvModel);
    }
    
    /**
     * Update the given Environment.
     */
    public void update(ServiceParam param, AvenvModel avenvModel)
    {
    	avenvDAO.updateAVENV(avenvModel);
    }
    
    /**
     * Delete the given Environment.
     */
    public void delete(ServiceParam param, AvenvModel avenvModel)
    {
    	avenvDAO.deleteAVENV(avenvModel);
    }

	public void setAvenvDAO(AvenvDAO avenvDAO) 
	{
		this.avenvDAO = avenvDAO;
	}
}