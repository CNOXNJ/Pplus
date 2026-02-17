package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.HmDownlineSearchModel;
import com.csc.fsg.life.pplus.arch.bo.HmNameSearchModel;
import com.csc.fsg.life.pplus.arch.bo.HmReportModel;
import com.csc.fsg.life.pplus.arch.bo.HmTaxIdSearchModel;

/**
 * Hierarchy Management Data Access interface.
 */
public interface HierarchyManagementDAO
{
	/**
	 * Fetch producer id/profile information for Hierarchy Management's search
	 * by tax id.
	 * 
	 * @param model
	 *        Encapsulated search input data.
	 * 
	 * @return The list of matching producer information rows.
	 */
	public List<HmTaxIdSearchModel> searchProducersByTaxId(HmTaxIdSearchModel model) throws DataAccessException;

	/**
	 * Fetch producer id/profile information for Hierarchy Management's search
	 * by name.
	 * 
	 * @param model
	 *        Encapsulated search input data.
	 * 
	 * @return The list of matching producer information rows.
	 */
	public List<HmNameSearchModel> searchProducersByName(HmNameSearchModel model) throws DataAccessException;

	/**
	 * Perform hierarchy downline search.
	 * 
	 * @param model
	 *        Encapsulated search input data.
	 * 
	 * @return The list of matching hierarchy downline information rows.
	 */
	public List<HmDownlineSearchModel> searchHierarchyDownline(HmDownlineSearchModel model) throws DataAccessException;

	/**
	 * @param model
	 *        Encapsulated search input data used to identify report output.
	 * 
	 * @return The list of matching rows used to build the report.
	 */
	public List<HmReportModel> selectEntireHierarchyReportOutput(HmReportModel model) throws DataAccessException;

	/**
	 * Delete from PRTSUB and PRTSUP rows corresponding to an entire hierarchy
	 * report indicated by contents of <em>model</em>.
	 * 
	 * @param model
	 *        The object containing values indicating what to delete.
	 */
	public void deleteReportTransientData(HmReportModel model) throws DataAccessException;
}
