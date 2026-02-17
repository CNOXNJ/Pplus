package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.Tob3oStatCompanyModel;

/**
 * Data access interface for table TOB3O for Stat Company for High Values.
 * SHK 3/5/2012 127952
 */
public interface Tob3oStatCompanyDAO
{
	/**
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<Tob3oStatCompanyModel> selectHighValueStatCompanyFromTOB3O(Tob3oStatCompanyModel model);
}
