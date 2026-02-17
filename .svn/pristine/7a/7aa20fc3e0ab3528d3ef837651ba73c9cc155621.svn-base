package com.csc.fsg.life.pplus.arch.dao;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.orm.ibatis.SqlMapClientCallback;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.HiermngModel;
import com.ibatis.sqlmap.client.SqlMapExecutor;

/**
 * Data access class for table HIERMNG.
 */
public class HiermngDAOImpl
	extends BaseSqlMapSupport
	implements HiermngDAO
{
	/**
	 * Creates a new HiermngDAOImpl for the specified user context.
	 * 
	 * @param context
	 *        The user context.
	 */
	public HiermngDAOImpl(UserContext context)
	{
		super(context);
	}

	private void formatDates(HiermngModel model) {

		Date effDate = model.getEffectiveDate();
		if(effDate != null)
			model.setEffectiveDate(format(effDate));

		Date acrTermDate = model.getAcrTermDte();
		if(acrTermDate != null)
			model.setAcrTermDte(format(acrTermDate));
	}

	private Date format(Date date) {
		return java.sql.Date.valueOf(DateHelper.toFormattedISOShortString(date));
	}

	/**
	 * Query HIERMNG by using the primary keys in the given model. taskKey
	 * taskOrder companyCode agentId agentProfile acrTermDte cmpEffectiveDte
	 * fromSupAgentId fromSupAgntProf toSupAgentId toSupAgentProf effectiveDate
	 * acrTimeStamp hindexTimeStamp statusCode userId messageArea
	 * 
	 * @param model
	 *        The object containing primary key values to query on.
	 * @return the row object that matched the query.
	 */
	public HiermngModel selectByPrimaryKey(HiermngModel model) throws DataAccessException
	{
		return (HiermngModel) getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromHIERMNG", model);
	}

	/**
	 * Query HIERMNG for 1 or many records. The query will be dynamically
	 * created based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	@SuppressWarnings("unchecked")
	public List<HiermngModel> selectListFromHIERMNG(HiermngModel model) throws DataAccessException
	{
		return getSqlMapClientTemplate().queryForList("selectListFromHIERMNG", model);
	}

	/**
	 * Insert a record into HIERMNG utilizing the data in the given model.
	 * 
	 * @param model
	 *        The object containing values to insert.
	 */
	public void insertHIERMNG(HiermngModel model) throws DataAccessException
	{
		model = fixupHiermngModel(model);
		getSqlMapClientTemplate().insert("insertHIERMNG", model);
	}

	/**
	 * Batch insert a list of rows into HIERMNG.
	 * 
	 * @param models
	 *        A list of object containing values to insert.
	 */
	public void batchInsertHIERMNG(final List<HiermngModel> models) throws DataAccessException
	{
		getSqlMapClientTemplate().execute(new SqlMapClientCallback()
		{
			public Object doInSqlMapClient(SqlMapExecutor executor)
				throws SQLException
			{
				executor.startBatch();
				for (HiermngModel model : models)
				{
					model = fixupHiermngModel(model);
					executor.insert("insertHIERMNG", model);
				}

				int rowsaffected = executor.executeBatch();
				return new Integer(rowsaffected);
			}
		});
	}

	/**
	 * Prepare data contained in the supplied <em>model</em> to be inserted into
	 * the applicable database table.
	 * 
	 * @param model
	 *        Container with data to be fixed up.
	 * 
	 * @return A reference to the parameter <em>model</em>.
	 */
	private HiermngModel fixupHiermngModel(HiermngModel model) 
	{
		String companyCode = model.getCompanyCode();
		if (companyCode != null)
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getAgentId();
		if (agentId != null)
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());

		String agentProfile = model.getAgentProfile();
		if (agentProfile != null)
			model.setAgentProfile(agentProfile.trim().toUpperCase());

		String fromSupAgentId = model.getFromSupAgentId();
		if (fromSupAgentId != null)
			model.setFromSupAgentId(DAOUtils.getJustifiedString(fromSupAgentId.trim(), 10).toUpperCase());

		String fromSupAgntProf = model.getFromSupAgntProf();
		if (fromSupAgntProf != null)
			model.setFromSupAgntProf(fromSupAgntProf.trim().toUpperCase());

		String toSupAgentId = model.getToSupAgentId();
		if (toSupAgentId != null)
			model.setToSupAgentId(DAOUtils.getJustifiedString(toSupAgentId.trim(), 10).toUpperCase());

		String toSupAgentProf = model.getToSupAgentProf();
		if (toSupAgentProf != null)
			model.setToSupAgentProf(toSupAgentProf.trim().toUpperCase());

		String userId = model.getUserId();
		if (userId != null)
			model.setUserId(userId.trim().toUpperCase());

		formatDates(model);
		
		return model;
	}

	/**
	 * Delete from HIERMNG rows indicated by contents of <em>model</em>.
	 * 
	 * @param model
	 *        The object containing values indicating what to delete.
	 */
	public void deleteFromHIERMNG(HiermngModel model) throws DataAccessException
	{
		getSqlMapClientTemplate().delete("deleteFromHIERMNG", model);
	}
}
