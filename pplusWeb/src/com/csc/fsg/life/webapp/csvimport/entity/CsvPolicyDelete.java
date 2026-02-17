package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.*;

import java.io.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.pplus.context.*;
import com.csc.fsg.life.pplus.policy.copyobject.*;
import com.csc.fsg.life.webapp.csvimport.engine.*;

public class CsvPolicyDelete
	extends CsvRealTimeFinancialEntity
{
	private static final long serialVersionUID = -6753238973900872340L;

	private transient PolicyHistoryRecordCopyObject policyDelete = null;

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
	public CsvPolicyDelete(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(POLDEL, lineNbr);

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
		policyDelete = (PolicyHistoryRecordCopyObject) beanFactory.getManagedBean("policyHistoryRecord");
		policyDelete.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(policyDelete, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyDelete, "policyNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyDelete, "trxCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyDelete, "effectiveDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyDelete, "groupProcessIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyDelete, "originatorCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyDelete, "processDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyDelete, "systemSourceCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyDelete, "reversalCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyDelete, "trxAmount", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyDelete, "adminSequenceNo", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyDelete, "coverageSequenceNo", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyDelete, "productCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(policyDelete, "fundNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		buildSortProperties(policyDelete);
		checkAllRequiredValues(policyDelete);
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
		return POLDEL;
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
		return policyDelete;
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
		// TODO: Get Event ID here.
		return new BatchInputItem("REALT", getCopyObject());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString()
	{
		if (policyDelete != null)
			return policyDelete.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
