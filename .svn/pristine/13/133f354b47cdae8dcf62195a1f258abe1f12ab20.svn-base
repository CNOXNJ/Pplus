package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.Pcrs1Model;

/**
	Data access interface for table PCRS1.
**/
public interface Pcrs1DAO
{

	/**
	 *	Query PCRS1 by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    policyNumber
     *    sequenceNumber
     *    seqEffectDate
     *    producerGrpCode
     *    seqCapAmt
     *    firstYrPremPd
     *    renewPremPd
     *    prevFrYrPrPd
     *    preRenewPremPd
     *    sequenceDuration
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Pcrs1Model selectByPrimaryKey(Pcrs1Model model) throws DataAccessException;
	
	/**
	 *	Query PCRS1 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<Pcrs1Model> selectListFromPCRS1(Pcrs1Model model) throws DataAccessException;
}
