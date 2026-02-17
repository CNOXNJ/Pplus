package com.csc.fsg.life.webapp.csvimport.engine;

import java.io.*;
import java.text.*;
import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.common.util.*;
import com.csc.fsg.life.pplus.arch.bo.*;
import com.csc.fsg.life.pplus.producer.bo.*;

/**
 * This is a base class for all CsvEntity subclasses, which wrap copybooks
 * representing real-time financial transactions. Its purpose is to facilitate
 * the logic used to sort transactions prior to their submittal to service
 * manager.
 */
public abstract class CsvRealTimeFinancialEntity
	extends CsvEntity
{
	private static final long serialVersionUID = 7784657140136502341L;

	private static final Map<String, Long> sortSequenceMapper = new HashMap<String, Long>();
	static
	{
		sortSequenceMapper.put("CAI", new Long(0L));
		sortSequenceMapper.put("CAJ", new Long(0L));
		sortSequenceMapper.put("CAJX", new Long(0L));
		sortSequenceMapper.put("CSM", new Long(0L));
		sortSequenceMapper.put("NCR", new Long(10L));
		sortSequenceMapper.put("NBR", new Long(12L));
		sortSequenceMapper.put("NBE", new Long(14L));
		sortSequenceMapper.put("BE", new Long(14L));
		sortSequenceMapper.put("NEA", new Long(16L));
		sortSequenceMapper.put("NGS", new Long(18L));
		sortSequenceMapper.put("NAA", new Long(20L));
		sortSequenceMapper.put("NQR", new Long(22L));
		sortSequenceMapper.put("QR", new Long(22L));
		sortSequenceMapper.put("NQA", new Long(24L));
		sortSequenceMapper.put("CPR", new Long(40L));
		sortSequenceMapper.put("CPK", new Long(45L));
		sortSequenceMapper.put("CPH", new Long(50L));
		sortSequenceMapper.put("CPW", new Long(50L));
		sortSequenceMapper.put("CHR", new Long(50L));
		sortSequenceMapper.put("EA", new Long(150L));
		sortSequenceMapper.put("REA", new Long(150L));
		sortSequenceMapper.put("RPEA", new Long(150L));
		sortSequenceMapper.put("ER", new Long(155L));
		sortSequenceMapper.put("BR", new Long(160L));
		sortSequenceMapper.put("GS", new Long(170L));
		sortSequenceMapper.put("GR", new Long(175L));
		sortSequenceMapper.put("ABC", new Long(210L));
		sortSequenceMapper.put("LCI", new Long(250L));
		sortSequenceMapper.put("AA", new Long(300L));
		sortSequenceMapper.put("FA", new Long(310L));
		sortSequenceMapper.put("LBI", new Long(350L));
		sortSequenceMapper.put("CPD", new Long(350L));
		sortSequenceMapper.put("NA", new Long(400L));
		sortSequenceMapper.put("NAO", new Long(400L));
		sortSequenceMapper.put("ND", new Long(400L));
		sortSequenceMapper.put("NAI", new Long(400L));
		sortSequenceMapper.put("NF", new Long(400L));
		sortSequenceMapper.put("NP", new Long(400L));
		sortSequenceMapper.put("NV", new Long(400L));
		sortSequenceMapper.put("RA", new Long(400L));
		sortSequenceMapper.put("MA", new Long(425L));
		sortSequenceMapper.put("MAO", new Long(425L));
		sortSequenceMapper.put("ME", new Long(450L));
		sortSequenceMapper.put("RC", new Long(450L));
		sortSequenceMapper.put("TQ", new Long(550L));
		sortSequenceMapper.put("TB", new Long(550L));
		sortSequenceMapper.put("TK", new Long(550L));
		sortSequenceMapper.put("TW", new Long(550L));
		sortSequenceMapper.put("TY", new Long(550L));
		sortSequenceMapper.put("TL", new Long(550L));
		sortSequenceMapper.put("TA", new Long(560L));
		sortSequenceMapper.put("TZ", new Long(560L));
		sortSequenceMapper.put("QA", new Long(650L));
		sortSequenceMapper.put("PA", new Long(700L));
		sortSequenceMapper.put("PJ", new Long(700L));
		sortSequenceMapper.put("PHF", new Long(700L));
		sortSequenceMapper.put("XA", new Long(800L));
		sortSequenceMapper.put("EE", new Long(999L));
	}

	private String sortDateDerivative = null;
	private String processDateDerivative = null;

	/**
	 * @return Current value of the property <code>sortDateDerivative</code>.
	 */
	private String getSortDateDerivative()
	{
		return sortDateDerivative;
	}

	/**
	 * @return Current value of the property <code>processDateDerivative</code>.
	 */
	private String getProcessDateDerivative()
	{
		return processDateDerivative;
	}

	/**
	 * Constructor.
	 * 
	 * @param headers
	 *        An array of strings, whose values reflect column headers, as
	 *        specified in the first line of the input csv file.<br>
	 *        Length of this array represents number of columns in the imported
	 *        file.
	 * 
	 * @param line
	 *        A text line holding a series of comma-separated-values, which will
	 *        be used to populate fields of this Entity.
	 * 
	 * @exception IOException
	 */
	public CsvRealTimeFinancialEntity(String[] headers, String line)
		throws IOException
	{
		super(headers, line);
	}

	/**
	 * Indicate whether this object represents a real-time financial
	 * transaction.
	 * 
	 * @return A flag indicating whether this object represents a real-time
	 *         financial transaction.
	 */
	@Override
	public boolean isRealTimeFinancialEntity()
	{
		return true;
	}

	/**
	 * Build properties of the given <code>trx</code>, which will be used to
	 * support the transaction sort sequence required by the Service Manager.
	 */
	protected void buildSortProperties(RealTimeFinancialTransaction trx)
		throws BusinessObjectException
	{
		buildSortClassCode(trx);
		buildSortSequence(trx);
		buildSortDate(trx);
		buildFundNumber(trx);
		buildAdminSequenceNbr(trx);
		buildProcessDate(trx);
	}

	/**
	 * Build value of sort class code matching the given input transaction.
	 */
	private void buildSortClassCode(RealTimeFinancialTransaction trx)
		throws BusinessObjectException
	{
		int sortClassCode = 0;
		String trxCode = trx.getTrxCode();
		String systemSourceCode = trx.getSystemSourceCode();

		if (trx.getPolicyNumber().length() == 0)
			sortClassCode = 0;
		else
			sortClassCode = 4;

		if (systemSourceCode.equals("NB") || systemSourceCode.equals("RP") || systemSourceCode.equals("VR"))
			sortClassCode = 2;
		else if (systemSourceCode.equals("V1"))
			sortClassCode = 3;

		if (trxCode.equals("BE") && trx instanceof PolicyAddTrx)
		{
			PolicyAddTrx policyAdd = (PolicyAddTrx) trx;
			String deleteOriginationCode = policyAdd.getPolicyAddTrxTransactionInformation().getDeleteOriginationCode();
			if (deleteOriginationCode.equals("N") || deleteOriginationCode.equals("R"))
				sortClassCode = 2;
		}

		if (trxCode.equals("ABC"))
			sortClassCode = 4;

		if (systemSourceCode.equals("OL") || systemSourceCode.equals("DS"))
		{
			Date processDate = trx.getProcessDate();

			int val = 0;
			if (processDate != null)
				val = DateHelper.toInt(processDate);

			sortClassCode = val % 10;
		}

		if (trxCode.equals("EE"))
			sortClassCode = 9;

		trx.setSortClassCode(new Long(sortClassCode));
	}

	/**
	 * Build value of sort sequence matching the given input transaction.
	 */
	private void buildSortSequence(RealTimeFinancialTransaction trx)
		throws BusinessObjectException
	{
		String trxCode = trx.getTrxCode();
		Long sortSequence = sortSequenceMapper.get(trxCode);
		if (sortSequence == null)
			sortSequence = new Long(0L);

		// Test for trxCode of "CPH" and OLD-AGENT-HIERARCHY-LEVEL of 1 is
		// omitted here, because neither AgentChangeTransaction, nor
		// AgentHierarchyChangeTrx are supported by the CSV Import mechanism.

		if (trxCode.equals("CPK") && trx.getSourceOfTrxCode().equals("SC"))
			sortSequence = new Long(455L);

		if (trx.getReversalCode().equals("R"))
			sortSequence = new Long(999 - sortSequence.intValue());

		trx.setSortSequence(sortSequence);
	}

	/**
	 * Build value of sort date matching the given input transaction.
	 */
	private void buildSortDate(RealTimeFinancialTransaction trx)
		throws BusinessObjectException
	{
		Date effDate = trx.getEffectiveDate();
		int effDateNumeric = 0;
		if (effDate != null)
			effDateNumeric = DateHelper.toInt(effDate);

		String revCode = trx.getReversalCode();
		int sortDate = 0;

		if (revCode.equals("R"))
			sortDate = 21000000 - effDateNumeric;
		else
			sortDate = effDateNumeric;

		NumberFormat format = new DecimalFormat("00000000");
		sortDateDerivative = format.format(sortDate);

		// Derived value is not applied to Sort Date in trx, because it
		// may be not a valid date. The COBOL side has been adjusted to account
		// for this.
	}

	/**
	 * Build value of fund number matching the given input transaction.
	 */
	private void buildFundNumber(RealTimeFinancialTransaction trx)
		throws BusinessObjectException
	{
		String revCode = trx.getReversalCode();
		String fundNbr = trx.getFundNumber();

		if (revCode.equals("R") && fundNbr.length() > 0)
		{
			int fundNbrNumeric = 999 - Integer.parseInt(fundNbr);

			NumberFormat formatter = new DecimalFormat("000");
			fundNbr = formatter.format(fundNbrNumeric);
			trx.setFundNumber(fundNbr);
		}
	}

	/**
	 * Build value of admin sequence number matching the given input
	 * transaction.
	 */
	private void buildAdminSequenceNbr(RealTimeFinancialTransaction trx)
		throws BusinessObjectException
	{
		trx.setAdminSequenceNo(new Long(0L));
	}

	/**
	 * Build value of process date matching the given input transaction.
	 */
	private void buildProcessDate(RealTimeFinancialTransaction trx)
		throws BusinessObjectException
	{
		Date processDate = trx.getProcessDate();
		if (processDate == null)
			processDateDerivative = "00000000";
		else
			processDateDerivative = DateHelper.toFormattedNumericString(processDate);

		String systemSourceCode = trx.getSystemSourceCode();
		if (systemSourceCode.equals("OL") || systemSourceCode.equals("DS"))
		{
			processDateDerivative = "0" + processDateDerivative.substring(0, 7);

			// Derived value is not applied to Process Date in trx, because it
			// may be not a valid date. The COBOL side has been adjusted to
			// account for this.
		}
	}

	/**
	 * Compare this object to another instance of
	 * <code>CsvRealTimeFinancialEntity</code>, and return a flag indicating
	 * outcome of comparison of the two objects.
	 * <p>
	 * If both are equal, then value of 0 is returned. If <code>this</code> is
	 * greater than <code>other</code>, then value greater than 0 is retuned.
	 * Otherwise, value less than zero is returned.
	 */
	public int compareTo(CsvRealTimeFinancialEntity other)
	{
		if (this == other)
			return 0;
		if (other == null)
			return 1;

		RealTimeFinancialTransaction thisTrx = (RealTimeFinancialTransaction) this.getCopyObject();
		RealTimeFinancialTransaction otherTrx = (RealTimeFinancialTransaction) other.getCopyObject();
		int compareValue;

		compareValue = thisTrx.getCompanyCode().compareTo(otherTrx.getCompanyCode());
		if (compareValue != 0)
			return compareValue;

		compareValue = thisTrx.getPolicyNumber().compareTo(otherTrx.getPolicyNumber());
		if (compareValue != 0)
			return compareValue;

		compareValue = this.getProcessDateDerivative().compareTo(other.getProcessDateDerivative());
		if (compareValue != 0)
			return compareValue;

		compareValue = thisTrx.getSortClassCode().compareTo(otherTrx.getSortClassCode());
		if (compareValue != 0)
			return compareValue;

		compareValue = thisTrx.getAdminSequenceNo().compareTo(otherTrx.getAdminSequenceNo());
		if (compareValue != 0)
			return compareValue;

		compareValue = this.getSortDateDerivative().compareTo(other.getSortDateDerivative());
		if (compareValue != 0)
			return compareValue;

		compareValue = thisTrx.getSortSequence().compareTo(otherTrx.getSortSequence());
		if (compareValue != 0)
			return compareValue;

		compareValue = compare(thisTrx.getEffectiveDate(), otherTrx.getEffectiveDate());
		if (compareValue != 0)
			return compareValue;

		return thisTrx.getFundNumber().compareTo(otherTrx.getFundNumber());
	}

	/**
	 * Compare two dates, and return an integer value indicating the comparison
	 * result. If one or both input dates are <code>null</code>, treat them as
	 * zero for comparison purposes.
	 */
	private int compare(Date d1, Date d2)
	{
		if (d1 == null && d2 == null)
			return 0;

		if (d1 == null)
			return -1;

		if (d2 == null)
			return 1;

		return d1.compareTo(d2);
	}
}
