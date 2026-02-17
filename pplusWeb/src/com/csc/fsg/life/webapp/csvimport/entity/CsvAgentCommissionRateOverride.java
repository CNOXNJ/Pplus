package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.*;

import java.io.*;
import java.text.*;
import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.common.util.*;
import com.csc.fsg.life.pplus.context.*;
import com.csc.fsg.life.pplus.policy.copyobject.*;
import com.csc.fsg.life.webapp.csvimport.engine.*;
import com.csc.fsg.life.webapp.csvimport.entitykey.*;

public class CsvAgentCommissionRateOverride
	extends CsvEntity
{
	private static final long serialVersionUID = -5466579851654054674L;

	private transient AgentCommissionPlanTableOverrideDataCopyObject commissionRateOverride = null;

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
	public CsvAgentCommissionRateOverride(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(ACROVR, lineNbr);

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
		AgentCommissionCopyObject commission = (AgentCommissionCopyObject) beanFactory.getManagedBean("agentCommission");
		commission.init(userContext);
		commissionRateOverride = (AgentCommissionPlanTableOverrideDataCopyObject) commission.createAgentCommissionPlanTableOverrideData();
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		String companyCode = values.getNextValue();
		String agentId = values.getNextValue();
		String profile = values.getNextValue();

		String coveragePlanCode = values.getNextValue();
		setPropertyValue(commissionRateOverride, "coveragePlanCode", coveragePlanCode, lineNbr, values.getLatest1BasedColumn());

		String productCode = values.getNextValue();
		setPropertyValue(commissionRateOverride, "productCode", productCode, lineNbr, values.getLatest1BasedColumn());

		setPropertyValue(commissionRateOverride, "commissionRateOverride", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionRateOverride, "tableEntryOverride", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(commissionRateOverride, "overrideIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		checkAllRequiredValues(commissionRateOverride);

		Date termDate = null;
		try
		{
			termDate = DateHelper.parseDate9s("99999999", "yyyyMMdd");
		}
		catch (ParseException e)
		{
			e.printStackTrace();
		}

		buildBusinessKey(companyCode, agentId, profile, termDate);
		buildChildEntityDifferentiator(coveragePlanCode, productCode);
	}

	/**
	 * Build parent entity key corresponding to the logical parent of this
	 * entity, i.e. the corresponding AgentCommission object.
	 * 
	 * @param companyCode
	 *        Value of Company Code in the corresponding instance of
	 *        AgentCommission.
	 * 
	 * @param agentId
	 *        Value of Agent ID in the corresponding instance of
	 *        AgentCommission.
	 * 
	 * @param agentProfile
	 *        Value of Agent Profile in the corresponding instance of
	 *        AgentCommission.
	 * 
	 * @param termDate
	 *        Value of Termination Date in the corresponding instance of
	 *        AgentCommission.
	 */
	private void buildBusinessKey(String companyCode, String agentId, String agentProfile, Date termDate)
	{
		CsvAgentCommissionKey key = new CsvAgentCommissionKey(companyCode, agentId, agentProfile, termDate);
		parentEntityKey = key;
	}

	/**
	 * Build child entity differentiator, which contains helpful information to
	 * identify this entity among its siblings of the same type.<br>
	 * The values used here are not obtained directly from the copy object,
	 * because in cases of invalid values, copy object properties may have not
	 * been set successfully.
	 */
	private void buildChildEntityDifferentiator(String coveragePlanCode, String productCode)
	{
		StringBuffer buf = new StringBuffer();

		buf.append("COVERAGE_PLAN_CODE=\"");
		buf.append(coveragePlanCode);
		buf.append("\", and PRODUCT_CODE=\"");
		buf.append(productCode);
		buf.append("\"");

		childEntityDifferentiator = buf.toString();
	}

	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType()
	{
		return ACROVR;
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
		return commissionRateOverride;
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (commissionRateOverride != null)
			return commissionRateOverride.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
