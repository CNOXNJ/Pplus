package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.RtrxModel;

/**
	Data access interface for table RTRX.
**/
public interface RtrxDAO
{

	/**
	 *	Query RTRX by using the primary keys in the given model.
	 *  Primary Keys are:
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
	public RtrxModel selectByPrimaryKey(RtrxModel model) throws DataAccessException;
	
	/**
	 *	Query RTRX for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<RtrxModel> selectListFromRTRX(RtrxModel model) throws DataAccessException;
	
	public int deleteRtrx(RtrxModel rtrxModel) throws DataAccessException; 
	
	public int updateRtrx(RtrxModel rtrxModel) throws DataAccessException; 
}
