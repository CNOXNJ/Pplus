package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.PolHistPremiumModel;

public interface PolHistPremiumDAO {

	public List<PolHistPremiumModel> selectListFromPolHistPremium(
			PolHistPremiumModel model) throws DataAccessException;
}
