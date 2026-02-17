package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceManagerResult;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.DistModel;
import com.csc.fsg.life.pplus.arch.bo.Dists1Model;
import com.csc.fsg.life.pplus.arch.bo.Vvsova1;
import com.csc.fsg.life.pplus.arch.dao.DistDAO;
import com.csc.fsg.life.pplus.arch.dao.DistDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Dists1DAO;
import com.csc.fsg.life.pplus.arch.dao.Dists1DAOImpl;



@Service("producerDistributionTableIndexService")
public class ProducerDistributionTableIndexServiceImpl extends BusinessService
    implements ProducerDistributionTableIndexService
{

	public ProducerDistributionTableIndexServiceImpl() {
		eventId = "E0502";
	}
    
    // Inquire
	public Object validate(ServiceParam param, Vvsova1 validate)
    	throws BusinessException, ServiceManagerException
    {
    	param.getUserContext();
        ServiceManagerInput smi = new ServiceManagerInput(param, eventId, this, ServiceManagerInput.EVENT_MODE_INQUIRY);
		smi.setEventName("ProducerDistributionTableIndexService.inquire");
        smi.addInputObject(validate);

		// invoke the event using Service Manager
    	ServiceManagerResult result = invoke(param, smi);
    	
    	// verify that we have a result
        List<Object> returnObjects = result.getReturnObjects();
        if (returnObjects == null || returnObjects.size() == 0)
            throw new BusinessServiceException("No record found");
        
        // return the first return object
    	return returnObjects.get(0);
    }

	public int delete2DISTS1(UserContext context, Dists1Model dists1Model)
			throws DataAccessException {
		return getDists1Dao(context).delete2DISTS1(dists1Model);
	}

	public int deleteDIST(UserContext context, DistModel distModel)
			throws DataAccessException {
		return getDistDao(context).deleteDIST(distModel);
	}

	public int deleteDISTS1(UserContext context, Dists1Model dists1Model)
			throws DataAccessException {
		return getDists1Dao(context).deleteDISTS1(dists1Model);
	}

	public Dists1Model insert1DISTS1(UserContext context,
			Dists1Model dists1Model) throws DataAccessException {
		return getDists1Dao(context).insert1DISTS1(dists1Model);
	}

	public Dists1Model insertDISTS1(UserContext context, Dists1Model dists1Model)
			throws DataAccessException {
		return getDists1Dao(context).insertDISTS1(dists1Model);
	}

	public DistModel selectByPrimaryKey(UserContext context, DistModel distModel)
			throws DataAccessException {
		return getDistDao(context).selectByPrimaryKey(distModel);
	}

	public Dists1Model selectByPrimaryKey(UserContext context,
			Dists1Model dists1Model) throws DataAccessException {
		return getDists1Dao(context).selectByPrimaryKey(dists1Model);
	}

	public List<DistModel> selectDistIDFromDIST(UserContext context,
			DistModel distModel) throws DataAccessException {
		return getDistDao(context).selectDistIDFromDIST(distModel);
	}

	public List<DistModel> selectListFromDIST(UserContext context,
			DistModel distModel) throws DataAccessException {
		return getDistDao(context).selectListFromDIST(distModel);
	}

	public List<Dists1Model> selectListFromDISTS1(UserContext context,
			Dists1Model dists1Model) throws DataAccessException {
		return getDists1Dao(context).selectListFromDISTS1(dists1Model);
	}

	public int selectSerialKeyNoChildFromDISTS1(UserContext context,
			Dists1Model dists1Model) throws DataAccessException {
		return getDists1Dao(context).selectSerialKeyNoChildFromDISTS1(dists1Model);
	}

	public DistModel selectTemplateFromDIST(UserContext context,
			DistModel distModel) throws DataAccessException {
		return getDistDao(context).selectTemplateFromDIST(distModel);
	}

	public List<DistModel> selectTemplatesFromDIST(UserContext context,
			DistModel distModel) throws DataAccessException {
		return getDistDao(context).selectTemplatesFromDIST(distModel);
	}

	public int updateDIST(UserContext context, DistModel distModel)
			throws DataAccessException {
		return getDistDao(context).updateDIST(distModel);
	}

	public int updateDISTS1(UserContext context, Dists1Model dists1Model)
			throws DataAccessException {
		return getDists1Dao(context).updateDISTS1(dists1Model);
	}

	public int updateTermDIST(UserContext context, DistModel distModel)
			throws DataAccessException {
		return getDistDao(context).updateTermDIST(distModel);
	}

	public int updateTermDISTS1(UserContext context, Dists1Model dists1Model)
			throws DataAccessException {
		return getDists1Dao(context).updateTermDISTS1(dists1Model);
	}

	public DistModel insertDIST(UserContext context, DistModel distModel)
			throws DataAccessException {
		return getDistDao(context).insertDIST(distModel);
	}

	private DistDAO getDistDao(UserContext context) {
		return (new DistDAOImpl(context));
	}

	private Dists1DAO getDists1Dao(UserContext context) {
		return (new Dists1DAOImpl(context));
	}
}
