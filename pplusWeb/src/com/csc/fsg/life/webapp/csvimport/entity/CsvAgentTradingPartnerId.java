package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.*;

import java.io.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.pplus.context.*;
import com.csc.fsg.life.pplus.producer.copyobject.*;
import com.csc.fsg.life.webapp.csvimport.engine.*;
import com.csc.fsg.life.webapp.csvimport.entitykey.*;

public class CsvAgentTradingPartnerId
	extends CsvEntity
{
	private static final long serialVersionUID = -950234859487202345L;

	private transient AgentPersonalBrokerDealerDataCopyObject tradingPartnerId = null;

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
	public CsvAgentTradingPartnerId(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(TPID, lineNbr);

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
		AgentPersonalCopyObject apr = (AgentPersonalCopyObject) beanFactory.getManagedBean("agentPersonal");
		apr.init(userContext);
		tradingPartnerId = (AgentPersonalBrokerDealerDataCopyObject) apr.createAgentPersonalBrokerDealerData();
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		String companyCode = values.getNextValue();
		String agentId = values.getNextValue();

		String clearinghouseName = values.getNextValue();
		setPropertyValue(tradingPartnerId, "clearinghouseName", clearinghouseName, lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(tradingPartnerId, "tradePartnerIdNum", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		String startDate = values.getNextValue();
		setPropertyValue(tradingPartnerId, "startDate", startDate, lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(tradingPartnerId, "eendDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		checkAllRequiredValues(tradingPartnerId);
		buildBusinessKey(companyCode, agentId);
		buildChildEntityDifferentiator(startDate, clearinghouseName);
	}

	/**
	 * Build parent entity key corresponding to the logical parent of this
	 * entity, i.e. the corresponding AgentPersonal object.
	 * 
	 * @param companyCode
	 *        Value of Company Code in the corresponding instance of
	 *        AgentPersonal.
	 * 
	 * @param agentId
	 *        Value of Agent ID in the corresponding instance of AgentPersonal.
	 */
	private void buildBusinessKey(String companyCode, String agentId)
	{
		CsvAgentPersonalKey key = new CsvAgentPersonalKey(companyCode, agentId);
		parentEntityKey = key;
	}

	/**
	 * Build child entity differentiator, which contains helpful information to
	 * identify this entity among its siblings of the same type.<br>
	 * The values used here are not obtained directly from the copy object,
	 * because in cases of invalid values, copy object properties may have not
	 * been set successfully.
	 */
	private void buildChildEntityDifferentiator(String startDate, String clearinghouseName)
	{
		StringBuffer buf = new StringBuffer();

		buf.append("START_DTE=\"");
		buf.append(startDate);
		buf.append("\", and CLRNG_HOUSE_NAME=\"");
		buf.append(clearinghouseName);
		buf.append("\"");

		childEntityDifferentiator = buf.toString();
	}

	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType()
	{
		return TPID;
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
		return tradingPartnerId;
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (tradingPartnerId != null)
			return tradingPartnerId.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
