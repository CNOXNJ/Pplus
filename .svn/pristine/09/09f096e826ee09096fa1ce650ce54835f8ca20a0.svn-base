package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.*;

import java.io.*;
import java.lang.reflect.*;
import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.pplus.context.*;
import com.csc.fsg.life.pplus.producer.bo.*;
import com.csc.fsg.life.pplus.producer.copyobject.*;
import com.csc.fsg.life.webapp.csvimport.engine.*;
import com.csc.fsg.life.webapp.csvimport.entitykey.*;

public class CsvAgentPersonal
	extends CsvParentEntity
{
	private static final long serialVersionUID = 1748362490342788458L;

	private transient AgentPersonalCopyObject personal = null;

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
	public CsvAgentPersonal(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(APR, lineNbr);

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
		personal = (AgentPersonalCopyObject) beanFactory.getManagedBean("agentPersonal");
		personal.init(userContext);
		personal.setLastChangeOperator(userContext.getUserId8());
		personal.setLastChangeDate(new Date());
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(personal, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "agentStatus", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "taxNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "taxSuffix", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "effectiveDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		String sexCode = values.getNextValue();

		setPropertyValue(personal, "sexCode", sexCode, lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "mprPayNameCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "agentType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "nationalProdNo", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "overCtrNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "crdNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "namePrefix", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "firstName", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "middleName", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "lastName", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "nameSuffix", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "corporateName", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "agencyNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "regionCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "birthDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "addressLine1", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "addressLine2", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "addressLine3", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "addressLine4", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "cityCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "stateCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "zipPrefix", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "zipSuffix", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "countryCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		AgentPersonalPayInformationCopyObject payInfo = (AgentPersonalPayInformationCopyObject) personal.createAgentPersonalPayInformation();
		personal.getAgentPersonalPayInformation().add(payInfo);
		setPropertyValue(payInfo, "frequencyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payInfo, "paymentMethod", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(payInfo, "statementMethod", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		setPropertyValue(personal, "transitRoutingNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "accountNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "maximumAdvanceBalance", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "advanceInterestRateCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "netCommissionInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "netCommEligibilityDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "protectedCommissionLimit", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "minCheckOverride", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "holdCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "employeeInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "eoPolicyNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "eoEffectiveDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "eoEndDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "userArea1", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "userArea2", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
// SHK
		setPropertyValue(personal, "statementInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "originalCompCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "maxPolAdvAmt", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "accountType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "revertBalanceTo", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "entityId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "nationalProducerNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "doNotMail", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "payAddrCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "terminationDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(personal, "terminationReasonCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
// SHK
		if (sexCode.equalsIgnoreCase("C"))
			personal.setPayNameCode("C");
		else
			personal.setPayNameCode("I");

		checkAllRequiredValues(payInfo);
		checkAllRequiredValues(personal);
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
		personal.setTemplateInd("N");
	}

	/**
	 * Build parent entity key corresponding to this entity.
	 */
	private void buildBusinessKey()
	{
		CsvAgentPersonalKey key = new CsvAgentPersonalKey(personal.getCompanyCode(), personal.getAgentId());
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
				case COMOPT:
				{
					List<AgentPersonalAgentPlan> agentPlanList = personal.getAgentPersonalAgentPlan();
					agentPlanList.add((AgentPersonalAgentPlan) child.getCopyObject());

					Method childAccessorMethod = personal.getClass().getMethod("getAgentPersonalAgentPlan", (Class<?>[]) null);
					return new CopyObjectExternalGroupPointer(childAccessorMethod, agentPlanList.size() - 1);
				}

				case COMNUM:
				{
					List<AgentPersonalClientCentricData> clientCentricDataList = personal.getAgentPersonalClientCentricData();
					clientCentricDataList.add((AgentPersonalClientCentricData) child.getCopyObject());

					Method childAccessorMethod = personal.getClass().getMethod("getAgentPersonalClientCentricData", (Class<?>[]) null);
					return new CopyObjectExternalGroupPointer(childAccessorMethod, clientCentricDataList.size() - 1);
				}

				case TPID:
				{
					List<AgentPersonalBrokerDealerData> brokerDealerList = personal.getAgentPersonalBrokerDealerData();
					brokerDealerList.add((AgentPersonalBrokerDealerData) child.getCopyObject());

					Method childAccessorMethod = personal.getClass().getMethod("getAgentPersonalBrokerDealerData", (Class<?>[]) null);
					return new CopyObjectExternalGroupPointer(childAccessorMethod, brokerDealerList.size() - 1);
				}

				case ACH:
				{
					List<AgentPersonalAchievementArea> achievementList = personal.getAgentPersonalAchievementArea();
					achievementList.add((AgentPersonalAchievementArea) child.getCopyObject());

					Method childAccessorMethod = personal.getClass().getMethod("getAgentPersonalAchievementArea", (Class<?>[]) null);
					return new CopyObjectExternalGroupPointer(childAccessorMethod, achievementList.size() - 1);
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
		return APR;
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
		return personal;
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
		return AgentPersonalCopyObject.class;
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
		return new BatchInputItem("E0026", getCopyObject());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (personal != null)
			return personal.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
