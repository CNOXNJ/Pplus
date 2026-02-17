package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AgthistAhfs1Model;
import com.csc.fsg.life.pplus.arch.bo.AgthistAhfs1ModelImpl;
import com.csc.fsg.life.pplus.arch.bo.Ahfs1Model;
import com.csc.fsg.life.pplus.arch.bo.Ahfs1ModelImpl;
import com.csc.fsg.life.pplus.arch.dao.AgthistAhfs1DAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Ahfs1DAOImpl;


@Service("producerHistoryService")
public class ProducerHistoryServiceImpl
	extends BusinessService
	implements ProducerHistoryService
{
	public List<AgthistAhfs1Model> getProducerHistoryAndDistributionHistoryRecords(AgthistAhfs1ModelImpl model, UserContext context)
		throws BusinessException
	{
		List<AgthistAhfs1Model> result = null;

		try
		{
			AgthistAhfs1DAOImpl historyDao = new AgthistAhfs1DAOImpl(context);
			result = historyDao.selectListFromOneHistory(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (result == null)
			result = new ArrayList<AgthistAhfs1Model>();

		return result;
	}

	public List<AgthistAhfs1Model> getProducerHistoryRecords(AgthistAhfs1ModelImpl model, UserContext context)
		throws BusinessException
	{
		List<AgthistAhfs1Model> result = null;

		try
		{
			AgthistAhfs1DAOImpl historyDao = new AgthistAhfs1DAOImpl(context);
			result = historyDao.selectProducerHistoryRecords(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (result == null)
			result = new ArrayList<AgthistAhfs1Model>();

		return result;
	}

	public List<AgthistAhfs1Model> getDistributionHistoryRecords(AgthistAhfs1ModelImpl model, UserContext context)
		throws BusinessException
	{
		List<AgthistAhfs1Model> result = null;

		try
		{
			AgthistAhfs1DAOImpl historyDao = new AgthistAhfs1DAOImpl(context);
			result = historyDao.selectDistributionHistoryRecords(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (result == null)
			result = new ArrayList<AgthistAhfs1Model>();

		return result;
	}
	
	public Ahfs1Model selectByPrimaryKeyAhfs1Model (Ahfs1Model model, UserContext context)
	throws DataAccessException{
		Ahfs1Model result = null;

		Ahfs1DAOImpl ahfs1Dao = new Ahfs1DAOImpl(context);
		result = ahfs1Dao.selectByPrimaryKey(model);
		

		if (result == null)
			result = new Ahfs1ModelImpl();

		return result;
	}
}
