package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.PolHistPremiumModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_asset_based_commModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_contract_changeModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_coverage_addModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_policy_addModel;
import com.csc.fsg.life.pplus.arch.bo.Polhist_premiumModel;

@ServiceMetaData(functionalId = "policy.maintenance.policyhistory")
public interface PolicyHistoryService extends Service {
	@ServiceMetaData(eventType = "INQUIRY")
	public List<PolHistPremiumModel> getPolicyHistoryIndexRecords(
			PolHistPremiumModel model, UserContext context)
			throws BusinessException;

	@ServiceMetaData(eventType = "INQUIRY")
	public List<AgthistModel> getfetchProducerHistoryRecords(
			AgthistModel inquiryRequest, UserContext context)
			throws BusinessException;

	@ServiceMetaData(eventType = "INQUIRY")
	public Polhist_premiumModel getPolicyDetails(Polhist_premiumModel model,
			UserContext context) throws BusinessException;

	@ServiceMetaData(eventType = "INQUIRY")
	public Polhist_policy_addModel getPolicyAddDetails(
			Polhist_policy_addModel model, UserContext context)
			throws BusinessException;

	@ServiceMetaData(eventType = "INQUIRY")
	public Polhist_contract_changeModel getPolicyContractDetails(
			Polhist_contract_changeModel model, UserContext context)
			throws BusinessException;

	@ServiceMetaData(eventType = "INQUIRY")
	public Polhist_coverage_addModel getPolicyCoverageDetails(
			Polhist_coverage_addModel model, UserContext context)
			throws BusinessException;
	
	@ServiceMetaData(eventType = "INQUIRY")	
	public Polhist_asset_based_commModel getPolicyAssetBasedCommDetails(
			Polhist_asset_based_commModel model, UserContext context)
			throws BusinessException;
	
	
}
