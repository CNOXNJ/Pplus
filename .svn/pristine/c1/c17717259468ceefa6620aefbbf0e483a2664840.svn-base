package com.csc.fsg.life.avm.arch.service;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvpageModel;
import com.csc.fsg.life.avm.arch.dao.AvpageDAO;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dbutils.UniqueNumberGenerator;


public class PageMaintenanceServiceImpl extends AvmBusinessService
    implements PageMaintenanceService
{
    
	private AvpageDAO avpageDAO = null;
	
    /**
     * Fetch the list of rows representing joined AVPAGE and AVAPPL, 
     * based on the given criteria.
     */
    public List fetchPages(ServiceParam param, AvpageModel avpageModel)
    {
    	// if "all pages" are requested, set app key to null so all pages will be
    	// returned
    	if (avpageModel.getApplKey() != null && 
    			avpageModel.getApplKey().equalsIgnoreCase(ALL_APPL_KEY))
    		avpageModel.setApplKey(null);
    	
    	return avpageDAO.fetchAvailablePages(avpageModel);
    }
    
    /**
	 * Fetch and return from the database all Page rows, whose data matches 
	 * the given input.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            Pages to be fetched.
	 * 
	 * @return List A list of Pages fetched according to input criteria.
     */
    public List getMatchingPageList(ServiceParam param, AvpageModel avpageModel)
    {
    	return avpageDAO.selectListFromAVPAGE(avpageModel);
    }
    
    /**
     * Add a Page to the database.
     */
    public void add(ServiceParam param, AvpageModel avpageModel)
    {
    	String key = UniqueNumberGenerator.getUniqueNumber("AVPAGE");
    	avpageModel.setPageKey(key);
    	
    	avpageDAO.insertAVPAGE(avpageModel);
    }
    
    /**
     * Update the given Page.
     */
    public void update(ServiceParam param, AvpageModel avpageModel)
    {
    	avpageDAO.updateAVPAGE(avpageModel);
    }
    
    /**
     * Delete the given Page.
     */
    public void delete(ServiceParam param, AvpageModel avpageModel)
    {
    	avpageDAO.deleteAVPAGE(avpageModel);
    }

	public void setAvpageDAO(AvpageDAO avpageDAO)
	{
		this.avpageDAO = avpageDAO;
	}
}