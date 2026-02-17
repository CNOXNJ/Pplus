package com.csc.fsg.life.avm.arch.service;

import com.csc.fsg.life.avm.arch.bo.AvcacheModel;
import com.csc.fsg.life.avm.arch.dao.AvcacheDAO;

/**
 * Data access class for table AVCACHE.
 */
public class CacheManager
{
    private static AvcacheDAO avcacheDAO = null;
    
	/**
	 * access the next Cache Value from AVCACHE utilizing the data in the given model.
	 * 
	 * @param model
	 *            The object containing primary key values to query and update on.
	 */
	public static synchronized Long accessNextValue(AvcacheModel model)
	{
        Long cacheIndVal = null;
		AvcacheModel avcacheModel = getAvcacheDAO().selectByApplKey(model);
		if (avcacheModel != null) {
			cacheIndVal = avcacheModel.getCacheind();
			if (cacheIndVal != null) {
				long newInd = cacheIndVal.longValue();
				if (newInd == Long.MAX_VALUE)
					newInd = 0;
				else
					newInd++;
				avcacheModel.setCacheind(new Long(newInd));
			}
			getAvcacheDAO().updateAVCACHE(avcacheModel);
		}
		else {
			cacheIndVal = new Long(0);
			long newInd = cacheIndVal.longValue();
			model.setCacheind(new Long(newInd++));
			getAvcacheDAO().updateAVCACHE(model);
		}

		long nextInd = cacheIndVal.longValue();
		if (nextInd >= (Long.MAX_VALUE - 2))
			nextInd = 0;
		else
			nextInd += 2;
		return new Long(nextInd);
	}

    public void setAvcacheDAO(AvcacheDAO avcacheDAO) {
        this.avcacheDAO = avcacheDAO;
    }
    
    public static AvcacheDAO getAvcacheDAO() {
        return avcacheDAO;
    }
}
