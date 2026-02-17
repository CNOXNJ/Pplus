package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;

import com.csc.fsg.life.biz.bo.*;

public interface RealTimeFinancialTransaction
{
	/**
	 * @return Current value of the property <code>companyCode</code>.
	 */
	public String getCompanyCode();

	/**
	 * @param value
	 *        New value of the property <code>companyCode</code>.
	 * 
	 * @exception BusinessObjectException
	 */
	public void setCompanyCode(String value)
		throws BusinessObjectException;

	/**
	 * @return Current value of the property <code>policyNumber</code>.
	 */
	public String getPolicyNumber();

	/**
	 * @param value
	 *        New value of the property <code>policyNumber</code>.
	 * 
	 * @exception BusinessObjectException
	 */
	public void setPolicyNumber(String value)
		throws BusinessObjectException;

	/**
	 * @return Current value of the property <code>processDate</code>.
	 */
	public Date getProcessDate();

	/**
	 * @param value
	 *        New value of the property <code>processDate</code>.
	 * 
	 * @exception BusinessObjectException
	 */
	public void setProcessDate(Date value)
		throws BusinessObjectException;

	/**
	 * @return Current value of the property <code>sortClassCode</code>.
	 */
	public Long getSortClassCode();

	/**
	 * @param value
	 *        New value of the property <code>sortClassCode</code>.
	 * 
	 * @exception BusinessObjectException
	 */
	public void setSortClassCode(Long value)
		throws BusinessObjectException;

	/**
	 * @return Current value of the property <code>adminSequenceNo</code>.
	 */
	public Long getAdminSequenceNo();

	/**
	 * @param value
	 *        New value of the property <code>adminSequenceNo</code>.
	 * 
	 * @exception BusinessObjectException
	 */
	public void setAdminSequenceNo(Long value)
		throws BusinessObjectException;

	/**
	 * @return Current value of the property <code>sortDate</code>.
	 */
	public Date getSortDate();

	/**
	 * @param value
	 *        New value of the property <code>sortDate</code>.
	 * 
	 * @exception BusinessObjectException
	 */
	public void setSortDate(Date value)
		throws BusinessObjectException;

	/**
	 * @return Current value of the property <code>sortSequence</code>.
	 */
	public Long getSortSequence();

	/**
	 * @param value
	 *        New value of the property <code>sortSequence</code>.
	 * 
	 * @exception BusinessObjectException
	 */
	public void setSortSequence(Long value)
		throws BusinessObjectException;

	/**
	 * @return Current value of the property <code>effectiveDate</code>.
	 */
	public Date getEffectiveDate();

	/**
	 * @param value
	 *        New value of the property <code>effectiveDate</code>.
	 * 
	 * @exception BusinessObjectException
	 */
	public void setEffectiveDate(Date value)
		throws BusinessObjectException;

	/**
	 * @return Current value of the property <code>fundNumber</code>.
	 */
	public String getFundNumber();

	/**
	 * @param value
	 *        New value of the property <code>fundNumber</code>.
	 * 
	 * @exception BusinessObjectException
	 */
	public void setFundNumber(String value)
		throws BusinessObjectException;

	/**
	 * @return Current value of the property <code>trxCode</code>.
	 */
	public String getTrxCode();

	/**
	 * @return Current value of the property <code>sourceOfTrxCode</code>.
	 */
	public String getSourceOfTrxCode();

	/**
	 * @return Current value of the property <code>reversalCode</code>.
	 */
	public String getReversalCode();

	/**
	 * @return Current value of the property <code>systemSourceCode</code>.
	 */
	public String getSystemSourceCode();
}
