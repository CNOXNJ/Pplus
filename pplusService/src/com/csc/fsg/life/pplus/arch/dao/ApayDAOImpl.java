package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.ApayModel;

/**
	Data access class for table APAY.
**/
public class ApayDAOImpl 
	extends BaseSqlMapSupport
	implements ApayDAO
{
	
	/**
	   Creates a new ApayDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public ApayDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query APAY by using the primary keys in the given model.
     *    companyCd
     *    paidAgentId
     *    processDtR
     *    effDtR
     *    policyNum
     *    coverageSeqNo
     *    paidAgentLevel
     *    transId
     *    dtProcessed
     *    timeProcessed
     *    writAgtRoleCd
     *    writingAgentId
     *    writingAgentPro
     *    agentNumEarned
     *    payDescription
     *    originalTrxCd
     *    originatorCd
     *    issDtR
     *    statCompanyCd
     *    distributorNum
     *    agencyNum
     *    advancePlanCd
     *    retAmtOffset
     *    commCalcRul
     *    fileCd
     *    reversalCd
     *    agentFileCd
     *    prodGroupCd
     *    commPctSplitA
     *    fundNumber
     *    prodPctSplit
     *    miscRptData1
     *    miscRptData2
     *    coveragePlanCd
     *    policyEffDtR
     *    premiumDueDtR
     *    ppNmpA
     *    pctMonUseCd
     *    premiumAmt
     *    basisAmt
     *    paymentSource
     *    businessCd
     *    commRateA
     *    memoCd
     *    sourceCd
     *    reportToStmnt
     *    adjEarningsInd
     *    entryDefCd
     *    amtPaid
     *    advanceBasis
     *    paymentFileCd
     *    paymentEffDt
     *    revertCd
     *    paymentAccount
     *    duration
     *    insuredLastNm
     *    paymentMode
     *    accountNum
     *    issState
     *    paidAgentNum
     *    paySubAgent
     *    paySubLevel
     *    dedOccurrence
     *    billingClientNum
     *    referralFeeInd
     *    expAllowCalcRul
     *    premiumCategory
     *    checkDt
     *    checkNum
     *    debitCreditCd
     *    acctgGenInd
     *    lobCd
     *    holdCd
     *    commMethod
     *    marketGroupCd
     *    agtPayRecContr
     *    tradePtnrIdNum
     *    clrngHouseName
     *    tradePtnrCtlNum
     *    clrngHousCtlNum
     *    distrCustActNum
     *    distrTrxIdNum
     *    applCtlNum
     *    planEffDate
     *    undrAcceptDate
     *    planName
     *    planStateCode
     *    commOptionCode
     *    bandedTotPrem
     *    admnClassCode
     *    admnPostNumber
     *    regionNumber
     *    waccIndicator
     *    contractType
     *    billingIndicator
     *    ficaInd
     *    translNumber
     *    planId
     *    planFirstPremDt
     *    ten35Ind
     *    productType
     *    positionTypeInd
     *    distribAgentId
     *    distribAcctId
     *    postingDte
     *    distribAmt
     *    postingAmt
     *    postingAmtSign
     *    distribSplit
     *    distribRoundInd
     *    distTableId
     *    debitCreditInd
     *    distMemoCode
     *    sourceSystemCode
     *    distribAccessDte
     *    compElemntOrGrp
     *    productOrGroup
     *    postingId
     *    detailCompElemnt
     *    nonDistAcctId
     *    payProcessInd
     *    primaryAcctInd
     *    vestingPercent
     *    numberOfLives
     *    receiverId
     *    statementAgent
     *    payRecordType
     *    assigneeTaxId
     *    decreaseTaxInc
     *    earningsDirInd
     *    contraPremiumInd
     *    commRteVarCdeA
     *    commRteVarCdeB
     *    commRteVarCdeC
     *    productCode
     *    updtCheckAmtInd
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public ApayModel selectByPrimaryKey(ApayModel model)
	{
		return (ApayModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromAPAY", model);
	}
	
	/**
	 *	Query APAY for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromAPAY(ApayModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromAPAY", model);
	}
	
	public List selectNetPendingRecFromAPAY(ApayModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectNetPendingRecFromAPAY", model);
	}
	public ApayModel selectNetPendingPay(ApayModel model) {
		return (ApayModel) getSqlMapClientTemplate().queryForObject("selectNetPendingPay", model);
	}
}
