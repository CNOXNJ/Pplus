package com.csc.fsg.life.pplus.arch.dao;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.PolhierModel;

/**
 * Data access class for table POLHIER.
 */
public class PolhierDAOImpl
	extends BaseSqlMapSupport
	implements PolhierDAO
{
	/**
	 * Creates a new PolhierDAOImpl for the specified user context.
	 * 
	 * @param context
	 *        The user context.
	 */
	public PolhierDAOImpl(UserContext context)
	{
		super(context);
	}

	/**
	 * Query POLHIER by using the primary key in the given model.
	 * 
	 * @param model
	 *        The object containing primary key values to query on.
	 * @return the row object that matched the query.
	 */
	public PolhierModel selectByPrimaryKey(PolhierModel model) throws DataAccessException
	{
		fixupSelectColumns(model);
		return (PolhierModel) getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromPOLHIER", model);
	}

	/**
	 * Query POLHIER for 1 or many records. The query will be dynamically
	 * created based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<PolhierModel> selectListFromPOLHIER(PolhierModel model) throws DataAccessException
	{
		fixupSelectColumns(model);

		@SuppressWarnings("unchecked")
		List<PolhierModel> result = getSqlMapClientTemplate().queryForList("selectListFromPOLHIER", model);

		if (result == null)
			result = new ArrayList<PolhierModel>();

		return result;
	}

	private void fixupSelectColumns(PolhierModel model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String policyNumber = model.getPolicyNumber();
		if (StringUtils.hasText(policyNumber))
			model.setPolicyNumber(DAOUtils.getJustifiedString(policyNumber.trim(), 15).toUpperCase());

		String producerGrpCode = model.getProducerGrpCode();
		if (StringUtils.hasText(producerGrpCode))
			model.setProducerGrpCode(producerGrpCode.trim().toUpperCase());

		String lvl1AgentRoleCd = model.getLvl1AgentRoleCd();
		if (StringUtils.hasText(lvl1AgentRoleCd))
			model.setLvl1AgentRoleCd(lvl1AgentRoleCd.trim().toUpperCase());

		String level1AgentId = model.getLevel1AgentId();
		if (StringUtils.hasText(level1AgentId))
			model.setLevel1AgentId(DAOUtils.getJustifiedString(level1AgentId.trim(), 10).toUpperCase());

		String level1AgentPro = model.getLevel1AgentPro();
		if (StringUtils.hasText(level1AgentPro))
			model.setLevel1AgentPro(level1AgentPro.trim().toUpperCase());

		String hierarchyLevel = model.getHierarchyLevel();
		if (StringUtils.hasText(hierarchyLevel))
			model.setHierarchyLevel(hierarchyLevel.trim().toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());

		String agentProfile = model.getAgentProfile();
		if (StringUtils.hasText(agentProfile))
			model.setAgentProfile(agentProfile.trim().toUpperCase());
	}
}
