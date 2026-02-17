package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.*;

import java.io.*;
import java.lang.reflect.*;
import java.text.SimpleDateFormat;
import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AcrModelImpl;
import com.csc.fsg.life.pplus.arch.dao.AcrDAO;
import com.csc.fsg.life.pplus.arch.dao.AcrDAOImpl;
import com.csc.fsg.life.pplus.context.*;
import com.csc.fsg.life.pplus.policy.bo.*;
import com.csc.fsg.life.pplus.policy.copyobject.*;
import com.csc.fsg.life.webapp.csvimport.engine.*;
import com.csc.fsg.life.webapp.csvimport.entitykey.*;

public class CsvAgentCommission
	extends CsvParentEntity
{
	private static final long serialVersionUID = 8454536320453465475L;

	private transient AgentCommissionCopyObject commission = null;

	/**
	 * Constructor.
	 * 
	 * @param userContext
	 *        Encapsulation of user-related information in the current session.
	 * 
	 * @param beanFactory
	 *        An object, which facilitates access to the framework-provided
	 *        managed bean functionality.
	 * 
	 * @param headers
	 *        An array of strings, whose values reflect column headers, as
	 *        specified in the first line of the input csv file.<br>
	 *        Length of this array represents number of columns in the imported
	 *        file.
	 * 
	 * @param inputLine
	 *        A text line holding a series of comma-separated values, which will
	 *        be used to populate fields of this Entity.
	 * 
	 * @param lineNbr
	 *        Line number indicating current position in the input csv file.
	 * 
	 * @exception IOException
	 */
	public CsvAgentCommission(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(ACR, lineNbr);

		if (isComment())
			return;

		try
		{
			buildBusinessTransaction(userContext, beanFactory, lineNbr);
		}
		catch (BusinessObjectException e)
		{
			e.printStackTrace();
		}
	}

	/**
	 * Create an instance of the business object, which will be submitted to the
	 * Service Manager as a representation of the corresponding line in the
	 * input file.
	 * 
	 * @param userContext
	 *        Encapsulation of user-related information in the current session.
	 * 
	 * @param beanFactory
	 *        An object, which provides access to the framework-provided managed
	 *        bean functionality.
	 * 
	 * @param lineNbr
	 *        Line number indicating position of <em>inputLine</em> in the input
	 *        csv file.
	 */
	private void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr)
		throws BusinessObjectException
	{
		commission = (AgentCommissionCopyObject) beanFactory.getManagedBean("agentCommission");
		commission.init(userContext);
		commission.setLastChangeOperator(userContext.getUserId8());
		commission.setLastChangeDate(new Date());
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(commission, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commission, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commission, "agentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		AgentCommissionAgentCommissionDataCopyObject commissionData = (AgentCommissionAgentCommissionDataCopyObject) commission.getAgentCommissionAgentCommissionData();
		commissionData.setCompanyCode(commission.getCompanyCode());
		commissionData.setAgentId(commission.getAgentId());
		commissionData.setAgentProfile(commission.getAgentProfile());

		setPropertyValue(commissionData, "effectiveDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "hierarchyLevel", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "contractTypeCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "advancePlanCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "distTableId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		setPropertyValue(commission, "superiorAgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commission, "superiorAgentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		setPropertyValue(commissionData, "referralFeeInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "expenseAllowanceInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "serviceFeeInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "netCommissionInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "netCommEligibilityDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "translNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "regionNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "waccIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "serviceDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "dartEffectiveDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "dartTerminDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "userArea1", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "userArea2", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "houseAccount", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "ficaInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "positionTypeInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "brokerDealerNum", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "bdBranchNum", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "otherBdCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "osjInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
// SHK
		setPropertyValue(commissionData, "terminationDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "terminationReason", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "agentTermStatus", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "reversionCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "revertLevel", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "revertAgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionData, "revertAgentPro", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		this.checkExists(commission, userContext);
// SHK
		checkAllRequiredValues(commissionData);
		checkAllRequiredValues(commission);
		buildBusinessKey();
	}

	/**
	 * Build default values, which are not maintained through AVM.
	 */
	@Override
	protected void buildCustomDefaultValues()
		throws BusinessObjectException
	{
		super.buildCustomDefaultValues();
		commission.getAgentCommissionAgentCommissionData().setTemplateInd("N");
	}

	/**
	 * Build parent entity key corresponding to this entity.
	 */
	private void buildBusinessKey()
	{
		String companyCode = commission.getCompanyCode();
		String agentId = commission.getAgentId();
		String profile = commission.getAgentProfile();
		Date termDate = commission.getAgentCommissionAgentCommissionData().getTerminationDate();

		CsvAgentCommissionKey key = new CsvAgentCommissionKey(companyCode, agentId, profile, termDate);
		parentEntityKey = key;
	}

	/**
	 * Add the entity <em>child</em> to list of child entities of type
	 * <em>type</em> of this Parent Entity.
	 * 
	 * @param type
	 *        Type of <code>child</code>, i.e. the entity to be associated with
	 *        this instance of CsvEntity as a child.
	 * 
	 * @param child
	 *        The entity to be associated with this instance of CsvEntity as a
	 *        child.
	 * 
	 * @return An instance of the pointer object, which can be used to identify
	 *         both type, and occurrence number of the external copy object
	 *         representing the new child entity.
	 * 
	 * @exception BusinessObjectException
	 */
	@Override
	public CopyObjectExternalGroupPointer addChildEntity(CsvEntityType type, CsvEntity child)
		throws BusinessObjectException
	{
		try
		{
			switch (type)
			{
				case ACROVR:
				{
					List<AgentCommissionPlanTableOverrideData> overrideData = commission.getAgentCommissionPlanTableOverrideData();
					overrideData.add((AgentCommissionPlanTableOverrideData) child.getCopyObject());

					Method childAccessorMethod = commission.getClass().getMethod("getAgentCommissionPlanTableOverrideData", (Class<?>[]) null);
					return new CopyObjectExternalGroupPointer(childAccessorMethod, overrideData.size() - 1);
				}

				default:
				{
					return null;
				}
			}
		}
		catch (NoSuchMethodException e)
		{
			throw new BusinessObjectException(e);
		}
	}

	/**
	 * Indicate whether copy object in this Entity represents root level of the
	 * corresponding copybook. Only copy object from root-level Entities are
	 * directly submitted to Service Manager. Copy objects from other Entities
	 * may be submitted only when referenced as child objects of root-level copy
	 * objects.
	 * 
	 * @return A flag indicating whether the copy object in this Entity is at
	 *         root level of the copybook.
	 */
	@Override
	public boolean isRootCopybook()
	{
		return true;
	}

	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType()
	{
		return ACR;
	}

	/**
	 * This method is used to obtain the instance of copy object of applicable
	 * type, populated with data extracted from the csv file line corresponding
	 * to this object.
	 * 
	 * @return The initialized and populated value of the copy object.
	 */
	@Override
	public CopyObject getCopyObject()
	{
		return commission;
	}

	/**
	 * This method is used to obtain the instance of class of the copy object,
	 * which is populated with data extracted from the csv file line
	 * corresponding to this object.
	 * 
	 * @return Class of the copy object.
	 */
	@Override
	public Class<? extends CopyObject> getCopyObjectClass()
	{
		return AgentCommissionCopyObject.class;
	}

	/**
	 * This method is used to obtain the output of the method
	 * <code>getCopyObject()</code> wrapped in a container object, along with
	 * associated data, such as Event Id.
	 * 
	 * @return The container with copy object and associated data.
	 */
	@Override
	public BatchInputItem getImportInputItem()
	{
		return new BatchInputItem("E0029", getCopyObject());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (commission != null)
			return commission.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
// SHK
	private void checkExists(AgentCommissionCopyObject commission, PPlusUserContext userContext) {
		try {
			AgentCommissionAgentCommissionData commissionData = commission.getAgentCommissionAgentCommissionData();
			AcrModel newestACR = null;

			AcrModel acr = new AcrModelImpl();
			acr.setCompanyCode(commissionData.getCompanyCode());
			acr.setAgentId(commissionData.getAgentId());
			acr.setAgentProfile(commissionData.getAgentProfile());

			AcrDAO dao = new AcrDAOImpl(userContext);
			Iterator<AcrModel> iter = dao.selectListFromACR(acr).iterator();
			while (iter.hasNext()) {
				AcrModel acr1 = iter.next();
				if (newestACR == null) {
					newestACR = acr1;
				} else if (acr1.getTerminationDte().after(newestACR.getTerminationDte())) {
					newestACR = acr1;
				}
			}
			if (newestACR != null) {
				commission.setReplaceInd("Y");
				commission.setNewTerminationDate(commissionData.getTerminationDate());
				commissionData.setTerminationDate(newestACR.getTerminationDte());

				SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd-HH.mm.ss");
				commissionData.setTimeStamp(dateFormat.format(newestACR.getTimeStamp()) +  "." + String.valueOf(newestACR.getTimeStamp().getNanos()).substring(0, 6));
			}
		} catch (Throwable t) {
			t.printStackTrace();
		}
	}
// SHK
}
