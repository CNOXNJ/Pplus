package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;
import java.sql.*;

// Spring Framework
import org.springframework.dao.*;

// Data Models
import com.csc.fsg.life.pplus.arch.bo.*;

/**
	Data access interface for table COVCOMM.
**/
public interface CovcommDAO
{

	/**
	 *	Query COVCOMM by using the primary keys in the given model.
	 *  Primary Keys are:
     *    companyCode
     *    policyNumber
     *    coverageQualifier
     *    lastChgOperator
     *    lastChangeDte
     *    coveragePhase
     *    coverageType
     *    statusCode
     *    statusDte
     *    appSignedDte
     *    effectiveDte
     *    issueDte
     *    planCode
     *    producerGrpCode
     *    specialClassCode
     *    premiumClassCode
     *    issueAge
     *    modalPremium
     *    faceAmount
     *    cat1Prem
     *    cat2Prem
     *    cat3Prem
     *    regularPremiums
     *    dumpInPremiums
     *    cat1NoncomPrem
     *    renewCat1Prem
     *    renewCat2Prem
     *    renewCat3Prem
     *    renewRegPrem
     *    renewDumpinPrem
     *    renewNoncomPrem
     *    coiBasis
     *    userArea1
     *    userArea2
     *    nonStandardInd
     *    nonStandardPrem
     *    specClassComCde
     *    specClassPremium
     *    ratingFacComCde
     *    ratingFacPremium
     *    flatExtraComCde
     *    flatExtraPremium
     *    underwritStCode
     *    advanceIndicator
     *    commOptionCode
     *    insuredDob
     *    signingAgent
     *    covHoRecvdDate
     *    covIssueState
     *    covResidentState
     *    covApplnState
     *    covDeliveryState
     *    covIssueCounty
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public CovcommModel selectByPrimaryKey(CovcommModel model);
	
	/**
	 *	Query COVCOMM for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromCOVCOMM(CovcommModel model);
}
