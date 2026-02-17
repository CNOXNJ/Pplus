package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.*;

import java.io.*;
import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.pplus.context.*;
import com.csc.fsg.life.pplus.producer.bo.*;
import com.csc.fsg.life.pplus.producer.copyobject.*;
import com.csc.fsg.life.webapp.csvimport.engine.*;

public class CsvCoverageAdd
	extends CsvRealTimeFinancialEntity
{
	private static final long serialVersionUID = -7847192875647242047L;

	private transient CoverageAddTrxCopyObject coverageAdd = null;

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
	public CsvCoverageAdd(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr)
		throws IOException
	{
		super(headers, inputLine);
		logParseActivity(COVADD, lineNbr);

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
		coverageAdd = (CoverageAddTrxCopyObject) beanFactory.getManagedBean("coverageAddTrx");
		coverageAdd.init(userContext);
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(coverageAdd, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(coverageAdd, "policyNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(coverageAdd, "trxCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(coverageAdd, "effectiveDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(coverageAdd, "groupProcessIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(coverageAdd, "originatorCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(coverageAdd, "processDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(coverageAdd, "systemSourceCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(coverageAdd, "reversalCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(coverageAdd, "trxAmount", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(coverageAdd, "adminSequenceNo", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(coverageAdd, "coverageSequenceNo", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(coverageAdd, "productCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(coverageAdd, "fundNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		CoverageAddTrxTransactionInformationCopyObject transactionInformation = (CoverageAddTrxTransactionInformationCopyObject) coverageAdd.getCoverageAddTrxTransactionInformation();
		setPropertyValue(transactionInformation, "insuredLastName", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "policyStatus", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "coverageQualifier", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "oldCoverageQualifier", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "coverageType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "modalPremium", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "coverageFace", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "issueAge", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "advanceIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "specialCaseIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "issueDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "coveragePlanCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "specialClassCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "premiumClassCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "producerGroupCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		List<CoverageAddTrxTransactionInformationProducerInfo> producerInfoList = transactionInformation.getCoverageAddTrxTransactionInformationProducerInfo();
		for (int i = 0; i < 10; i++)
		{
			CoverageAddTrxTransactionInformationProducerInfoCopyObject producerInfo = (CoverageAddTrxTransactionInformationProducerInfoCopyObject) transactionInformation.createCoverageAddTrxTransactionInformationProducerInfo();
			setPropertyValue(producerInfo, "level1AgentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(producerInfo, "level1AgentProfile", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(producerInfo, "commissionPercent1st", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(producerInfo, "commissionPercentRnl", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(producerInfo, "productionPercent1st", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
			setPropertyValue(producerInfo, "productionPercentRnl", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

			if (producerInfo.isCoverageAddTrxTransactionInformationProducerInfoPopulated())
				producerInfoList.add(producerInfo);
		}

		setPropertyValue(transactionInformation, "applicationSignedDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "totalAdvances", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "totalRecoupments", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "nonStandardInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "nonStandardPremium", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "specialClassCommissionCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "specialClassPremium", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "ratingFactorCommissionCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "ratingFactorPremium", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "flatExtraPremium", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "underwritingStatusCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "agentConflictOverrideInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "commissionOptionCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "insuredDob", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "signingAgent", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "planId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "covHoRecvdDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "covIssueState", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "covResidentState", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "covApplnState", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "covDeliveryState", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "covIssueCounty", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "userArea1", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(transactionInformation, "userArea2", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		for (CoverageAddTrxTransactionInformationProducerInfo producerInfo : transactionInformation.getCoverageAddTrxTransactionInformationProducerInfo())
			checkAllRequiredValues((CoverageAddTrxTransactionInformationProducerInfoCopyObject) producerInfo);

		buildSortProperties(coverageAdd);

		checkAllRequiredValues(transactionInformation);
		checkAllRequiredValues(coverageAdd);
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
		return COVADD;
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
		return coverageAdd;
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
		if (coverageAdd != null)
			return coverageAdd.toString();
		else if (fieldValues != null)
			return toCsv();
		else
			return super.toString();
	}
}
