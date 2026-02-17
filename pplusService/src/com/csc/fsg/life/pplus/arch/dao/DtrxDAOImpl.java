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
	Data access class for table DTRX.
**/
public class DtrxDAOImpl 
	extends BaseSqlMapSupport
	implements DtrxDAO
{
	
	/**
	   Creates a new DtrxDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public DtrxDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query DTRX by using the primary keys in the given model.
     *    companyCd
     *    policyNum
     *    agentId
     *    agentProfile
     *    trxCd
     *    effDtR
     *    dtProcessed
     *    timeProcessed
     *    groupProcessInd
     *    operId
     *    termId
     *    originatorCd
     *    onlineDelRevInd
     *    sortClassCd
     *    sortSeq
     *    sortDtR
     *    fileCd
     *    processDtR
     *    sysSourceCd
     *    revCd
     *    revDtR
     *    revFileCd
     *    sourceOfTrxCd
     *    trxAmt
     *    adminSeqNo
     *    covSeqNo
     *    explodeInd
     *    prodCdPrefix
     *    prodCdSuffix
     *    clientControlNum
     *    clientIdNum
     *    admnPostNumber
     *    errArea
     *    fundNumber
     *    tradePtnrIdNum
     *    clrngHouseName
     *    tradePtnrCtlNum
     *    clrngHousCtlNum
     *    distrCustActNum
     *    distrTrxIdNum
     *    applCtlNum
     *    transactInfo
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public DtrxModel selectByPrimaryKey(DtrxModel model)
	{
		return (DtrxModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromDTRX", model);
	}
	
	/**
	 *	Query DTRX for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List <DtrxModel> selectListFromDTRX(DtrxModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromDTRX", model);
	}
}
