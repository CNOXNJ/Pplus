package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;
import java.util.logging.Logger;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;

/**
	Data access class for table RTRX.
**/
public class RtrxDAOImpl 
	extends BaseSqlMapSupport
	implements RtrxDAO
{
	private static final Logger log = Logger.getLogger(RtrxDAOImpl.class.getName());
	
	/**
	   Creates a new RtrxDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public RtrxDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query RTRX by using the primary keys in the given model.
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
	public RtrxModel selectByPrimaryKey(RtrxModel model) throws DataAccessException
	{
		return (RtrxModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromRTRX", model);
	}
	
	/**
	 *	Query RTRX for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<RtrxModel> selectListFromRTRX(RtrxModel model) throws DataAccessException
	{
		return getSqlMapClientTemplate().queryForList("selectListFromRTRX", model);
	}
	
	public int deleteRtrx(RtrxModel rtrxModel) throws DataAccessException
	{
		log.info("in RtrxDAOImpl Method deleteRtrx ::");
		return getSqlMapClientTemplate().update("deleteRtrx", rtrxModel);
	}
	
	public int updateRtrx(RtrxModel rtrxModel) throws DataAccessException
	{
		log.info("in RtrxDAOImpl Method updateRtrx ::");
		return getSqlMapClientTemplate().update("updateRtrx", rtrxModel);
	}

}
