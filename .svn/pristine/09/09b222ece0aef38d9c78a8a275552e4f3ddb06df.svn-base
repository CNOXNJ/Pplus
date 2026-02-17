package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AddrMprAprpfModel;
import com.csc.fsg.life.pplus.arch.bo.AgtccModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprpfModel;
import com.csc.fsg.life.pplus.arch.bo.PcrxrefModel;




public interface ProducerQuickTabService extends Service
{
	 public List<AprModel> selectListFromAPR(UserContext userContext,
	 AprModel aprModel)throws DataAccessException;
	 
	 public List<PcrxrefModel> selectListFromPcrxref(PcrxrefModel model, UserContext context)
	 throws DataAccessException;
	 
	 public List<AprpfModel> selectListFromPcrxref(AprpfModel model, UserContext context)
	 throws DataAccessException;
	 
	 public AddrMprAprpfModel selectFromAddrMprAprpf(AddrMprAprpfModel model, UserContext context)
	 throws DataAccessException;
	 
	 public List<AgtccModel> selectListFromAGTCC(AgtccModel model, UserContext context)
	 throws DataAccessException;
}
