package com.csc.fsg.life.pplus.arch.dao;

import java.util.Date;
import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.HmDownlineSearchModel;
import com.csc.fsg.life.pplus.arch.bo.HmNameSearchModel;
import com.csc.fsg.life.pplus.arch.bo.HmReportModel;
import com.csc.fsg.life.pplus.arch.bo.HmTaxIdSearchModel;

/**
 * Hierarchy Management Data Access class.
 */
public class HierarchyManagementDAOImpl
	extends BaseSqlMapSupport
	implements HierarchyManagementDAO
{
	/**
	 * Constructor.
	 */
	public HierarchyManagementDAOImpl(UserContext context)
	{
		super(context);
	}

	private void formatDates(HmDownlineSearchModel model) {

		Date effDate = model.getEffectiveDate();
		if(effDate != null)
			model.setEffectiveDate(format(effDate));
		
		Date terminationDate = model.getTerminationDate();
		if(terminationDate != null)
			model.setTerminationDate(format(terminationDate));
		
		Date acrTermDate = model.getAcrTermDate();
		if(acrTermDate != null)
			model.setAcrTermDate(format(acrTermDate));
	}

	private Date format(Date date) {
		return java.sql.Date.valueOf(DateHelper.toFormattedISOShortString(date));
	}
	
	/**
	 * Fetch producer id/profile information for Hierarchy Management's search
	 * by tax id.
	 * 
	 * @param model
	 *        Encapsulated search input data.
	 * 
	 * @return The list of matching producer information rows.
	 */
	public List<HmTaxIdSearchModel> searchProducersByTaxId(HmTaxIdSearchModel model) throws DataAccessException
	{
		String companyCode = model.getCompanyCode();
		if (companyCode != null)
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String mstrAgentId = model.getMstrAgentId();
		if (mstrAgentId != null)
			model.setMstrAgentId(DAOUtils.getJustifiedString(mstrAgentId.trim(), 10).toUpperCase());

		Date effDate = model.getEffectiveDate();
		if(effDate != null)
			model.setEffectiveDate(format(effDate));
				
		@SuppressWarnings("unchecked")
		List<HmTaxIdSearchModel> output = (List<HmTaxIdSearchModel>) getSqlMapClientTemplate().queryForList("selectListHmTaxIdSearch", model);

		return output;
	}

	/**
	 * Fetch producer id/profile information for Hierarchy Management's search
	 * by name.
	 * 
	 * @param model
	 *        Encapsulated search input data.
	 * 
	 * @return The list of matching producer information rows.
	 */
	public List<HmNameSearchModel> searchProducersByName(HmNameSearchModel model) throws DataAccessException
	{
		String companyCode = model.getCompanyCode();
		if (companyCode != null)
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String name = model.getName();
		if (name != null)
			model.setName(name.trim().toUpperCase() + '%');

		Date effDate = model.getEffectiveDate();
		if(effDate != null)
			model.setEffectiveDate(format(effDate));

		@SuppressWarnings("unchecked")
		List<HmNameSearchModel> output = (List<HmNameSearchModel>) getSqlMapClientTemplate().queryForList("selectListHmNameSearch", model);

		return output;
	}

	/**
	 * Perform hierarchy downline search.
	 * 
	 * @param model
	 *        Encapsulated search input data.
	 * 
	 * @return The list of matching hierarchy downline information rows.
	 */
	public List<HmDownlineSearchModel> searchHierarchyDownline(HmDownlineSearchModel model) throws DataAccessException
	{
		String recordType = model.getRecordType();
		if (recordType != null)
			model.setRecordType(recordType.trim());

		String companyCode = model.getCompanyCode();
		if (companyCode != null)
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String superiorAgentId = model.getSuperiorAgentId();
		if (superiorAgentId != null)
			model.setSuperiorAgentId(DAOUtils.getJustifiedString(superiorAgentId.trim(), 10).toUpperCase());

		String superiorAgtPro = model.getSuperiorAgtPro();
		if (superiorAgtPro != null)
			model.setSuperiorAgtPro(superiorAgtPro.trim().toUpperCase());

		formatDates(model);
		
		@SuppressWarnings("unchecked")
		List<HmDownlineSearchModel> output = (List<HmDownlineSearchModel>) getSqlMapClientTemplate().queryForList("selectListHmDownlineSearch", model);

		return output;
	}

	/**
	 * @param model
	 *        Encapsulated search input data used to identify report output.
	 * 
	 * @return The list of matching rows used to build the report.
	 */
	public List<HmReportModel> selectEntireHierarchyReportOutput(HmReportModel model) throws DataAccessException
	{
		@SuppressWarnings("unchecked")
		List<HmReportModel> output = (List<HmReportModel>) getSqlMapClientTemplate().queryForList("selectListHmReport", model);

		return output;
	}

	/**
	 * Delete from PRTSUB and PRTSUP rows corresponding to an entire hierarchy
	 * report indicated by contents of <em>model</em>.
	 * 
	 * @param model
	 *        The object containing values indicating what to delete.
	 */
	public void deleteReportTransientData(HmReportModel model) throws DataAccessException
	{
		getSqlMapClientTemplate().delete("deleteFromPRTSUB", model);
		getSqlMapClientTemplate().delete("deleteFromPRTSUP", model);
	}
}
