package com.csc.fsg.life.webapp.pplus.policy;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.common.util.NumberHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.PcrModel;
import com.csc.fsg.life.pplus.arch.service.PolicyDepositsService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;

/**
 * Basic backing bean for the PolicyDepositQT event.
 */
public class PolicyDepositQTCustomBackingBean 
    extends PolicyDepositQTBackingBean 
{
	public void init() throws BusinessException
	{
		if (isInitialized())
			return;
		
		super.init();
		PPlusUserContext pplusContext = (PPlusUserContext) getUserContext();
		policyCommission = pplusContext.getCurrentPolicy();
		initializeQuickTab();
	}
	
	private void initializeQuickTab()
	{
		pcrModel = (PcrModel)getBean("pcrModel");
		
		PPlusUserContext pplusContext = (PPlusUserContext)getUserContext();
		
		pcrModel.setPolicyNumber(DAOUtils.getJustifiedString(pplusContext.getCurrentPolicy().getPolicyNumber().trim(), 15));
		pcrModel.setCompanyCode(getUserContext().getCompanyCode());
		
		pcrModel = ((PolicyDepositsService)getBean("policyDepositsService")).selectListFromPCR(pcrModel, getUserContext()).get(0);
		
		setRegularPremiums(pcrModel.getRegularPremiums());
		setRenewRegPremium(pcrModel.getRenewRegPremium());
		setDumpInPremiums(pcrModel.getDumpInPremiums());
		setRenewDumpinPrem(pcrModel.getRenewDumpinPrem());
		
		setCat1Prem(pcrModel.getCat1Prem());
		setRenewCat1Prem(pcrModel.getRenewCat1Prem());
		setCat2Prem(pcrModel.getCat2Prem());
		setRenewCat2Prem(pcrModel.getRenewCat2Prem());
		setCat3Prem(pcrModel.getCat3Prem());
		setRenewCat3Prem(pcrModel.getRenewCat3Prem());
		
		setNonCommPrem(pcrModel.getNonCommPrem());
		setRenNonCommPrem(pcrModel.getRenNonCommPrem());
		setCoiBasis(pcrModel.getCoiBasis());
		
		// calculating premium totals
		Double total = NumberHelper.roundDouble(pcrModel.getCat1Prem() + pcrModel.getCat2Prem()
									+ pcrModel.getCat3Prem(),2) ;
		
		setCatPremTotal(total);
		
		total = pcrModel.getRenewCat1Prem().doubleValue() + pcrModel.getRenewCat2Prem().doubleValue() 
									+ pcrModel.getRenewCat3Prem().doubleValue() ;

		setRenewCatPremTotal(total);
		
		total = pcrModel.getRegularPremiums().doubleValue() + pcrModel.getDumpInPremiums();
		
		setFirstYrCommTotal(total);
		
		total = pcrModel.getRenewRegPremium().doubleValue() + pcrModel.getRenewDumpinPrem();
		
		setRenewCommTotal(total);
		
	}
}