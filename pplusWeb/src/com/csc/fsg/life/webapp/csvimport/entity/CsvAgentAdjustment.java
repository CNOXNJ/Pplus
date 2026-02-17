// SHK
package com.csc.fsg.life.webapp.csvimport.entity;

import java.io.IOException;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.copyobject.BalanceAdjustmentCopyObject;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.CsvRealTimeFinancialEntity;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

public class CsvAgentAdjustment extends CsvRealTimeFinancialEntity {
	private static final long serialVersionUID = 6984382389649418829L;
	private transient BalanceAdjustmentCopyObject balanceAdjustment = null;

	/**
	 * Constructor.
	 * 
	 * @param userContext
	 *            Encapsulation of user-related information in the current
	 *            session.
	 * 
	 * @param beanFactory
	 *            An object, which facilitates access to the framework-provided
	 *            managed bean functionality.
	 * 
	 * @param headers
	 *            An array of strings, whose values reflect column headers, as
	 *            specified in the first line of the input csv file.<br>
	 *            Length of this array represents number of columns in the
	 *            imported file.
	 * 
	 * @param inputLine
	 *            A text line holding a series of comma-separated values, which
	 *            will be used to populate fields of this Entity.
	 * 
	 * @param lineNbr
	 *            Line number indicating current position in the input csv file.
	 * 
	 * @exception IOException
	 */
	public CsvAgentAdjustment(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers, String inputLine, int lineNbr) throws IOException {
		super(headers, inputLine);
		logParseActivity(CsvEntityType.CAJ, lineNbr);

		if (isComment()) {
			return;
		}

		try {
			buildBusinessTransaction(userContext, beanFactory, lineNbr);
		}
		catch (BusinessObjectException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Create an instance of the business object, which will be submitted to the
	 * Service Manager as a representation of the corresponding line in the
	 * input file.
	 * 
	 * @param userContext
	 *            Encapsulation of user-related information in the current
	 *            session.
	 * 
	 * @param beanFactory
	 *            An object, which provides access to the framework-provided
	 *            managed bean functionality.
	 * 
	 * @param lineNbr
	 *            Line number indicating position of <em>inputLine</em> in the
	 *            input csv file.
	 */
	private void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr) throws BusinessObjectException {
		balanceAdjustment = new BalanceAdjustmentCopyObject();
		balanceAdjustment.init(userContext);
		buildCustomDefaultValues();
		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(balanceAdjustment, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "trxCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "effectiveDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "groupProcessIndicator", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "originatorCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "onlineDeletedRevisedInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "processDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "systemSourceCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "reversalCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "reversalDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "trxAmount", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "adminSequenceNo", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "coverageSequenceNo", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "productCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "fundNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		setPropertyValue(balanceAdjustment, "description", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "accountAffected", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "offsetAccountNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "adjustmentAmount", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "checkDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "checkNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "debitCreditCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "acctgGenerationInd", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "earningsSourceR", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "businessCodeR", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "productType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "stateCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "assigneeTaxNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "assigneeSuffix", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "decreaseTaxInc", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "agentAccountId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "compElementOrGroup", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "productGroup", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "distMemoCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "legacyId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(balanceAdjustment, "batchControlNumber", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());

		setPropertyValue(balanceAdjustment, "actionInd", "A", lineNbr, values.getLatest1BasedColumn());
		checkAllRequiredValues(balanceAdjustment);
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
	public boolean isRootCopybook() {
		return true;
	}

	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType() {
		return CsvEntityType.CAJ;
	}

	/**
	 * This method is used to obtain the instance of copy object of applicable
	 * type, populated with data extracted from the csv file line corresponding
	 * to this object.
	 * 
	 * @return The initialized and populated value of the copy object.
	 */
	@Override
	public CopyObject getCopyObject() {
		return balanceAdjustment;
	}

	/**
	 * This method is used to obtain the output of the method
	 * <code>getCopyObject()</code> wrapped in a container object, along with
	 * associated data, such as Event Id.
	 * 
	 * @return The container with copy object and associated data.
	 */
	@Override
	public BatchInputItem getImportInputItem() {
		return new BatchInputItem("E0191", getCopyObject());
	}

	/**
	 * A custom implementation of the <em>toString</em> method, used primarily
	 * for debugging.
	 */
	@Override
	public String toString() {
		if (balanceAdjustment != null) {
			return balanceAdjustment.toString();
		} else if (fieldValues != null) {
			return toCsv();
		} else {
			return super.toString();
		}
	}
}
// SHK