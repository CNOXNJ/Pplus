package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;
import java.sql.*;

// Life Common
import com.csc.fsg.life.context.UserContext;

// Spring Framework
import org.springframework.dao.*;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

// Data Models
import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.pplus.arch.bo.*;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;

/**
	Data access class for table COVCOMM.
**/
public class CovcommDAOImpl 
	extends BaseSqlMapSupport
	implements CovcommDAO
{
	
	/**
	   Creates a new CovcommDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public CovcommDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query COVCOMM by using the primary keys in the given model.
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
	public CovcommModel selectByPrimaryKey(CovcommModel model)
	{
		return (CovcommModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromCOVCOMM", model);
	}
	
	/**
	 *	Query COVCOMM for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromCOVCOMM(CovcommModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromCOVCOMM", model);
	}
}
