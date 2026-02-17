/**
 * 
 */
package com.csc.fsg.life.webapp.pplus.policy;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AdvanceModel;
import com.csc.fsg.life.pplus.arch.bo.AdvanceModelImpl;
import com.csc.fsg.life.pplus.arch.bo.AdvancesDetail;
import com.csc.fsg.life.pplus.arch.bo.PolicyAdvancesOverview;
import com.csc.fsg.life.pplus.arch.service.PolicyAdvancesQTService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class PolicyAdvancesQTCustomBackingBean extends
PolicyAdvancesQTBackingBean {

	private QuickTabBackingBean quickTabBackingBean;
	List<AdvancesDetail> advancesDetailList; 
	public QuickTabBackingBean getQuickTabBackingBean() { return quickTabBackingBean; }
	public void setQuickTabBackingBean(QuickTabBackingBean qt) { quickTabBackingBean = qt; }


	@Override
	public void init() throws BusinessException {
		super.init();
		quickTabBackingBean.setActiveTab("PolicyAdvancesSlider");
		if(policyAdvancesOverview == null){
			policyAdvancesOverview = (PolicyAdvancesOverview)getBean("policyAdvancesOverview");
			policyAdvancesOverview.init(getUserContext());
			initialize();
		}
	}

	/**
	 * Initialization Block
	 * @throws BusinessObjectException
	 */
	private void initialize() throws BusinessObjectException {

		ServiceParam param = buildServiceParam();
		PolicyAdvancesQTService policyAdvancesQTService = getPolicyAdvancesQTService();
		PolicyCommission polComm = ((PPlusUserContext)getUserContext()).getCurrentPolicy();

		AdvanceModel advanceModel = new AdvanceModelImpl();
		advanceModel.init(getUserContext());
		advanceModel.setCompanyCode(polComm.getCompanyCode());
		advanceModel.setPolicyNumber(DAOUtils.getJustifiedString(polComm.getPolicyNumber(),15));
		List<AdvanceModel> results =null;

		try{
			results = policyAdvancesQTService.findAdvances(advanceModel, param);
		}catch (Exception e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}
		advancesDetailList = new ArrayList<AdvancesDetail>();
		if(results!=null){
			for (Iterator<AdvanceModel> iterator = results.iterator(); iterator.hasNext();) {
				AdvanceModel advModel = iterator.next();
				populateDetails(advModel);
			}
		}
		policyAdvancesOverview.setAdvancesDetail(advancesDetailList);
	}


	/**
	 * Populates the detailed BO with the Model
	 * @param advModel
	 * @param advancesDetail
	 * @throws BusinessObjectException
	 */
	private void populateDetails(AdvanceModel advModel) throws BusinessObjectException {
		AdvancesDetail advanceDetail = (AdvancesDetail)getBean("advancesDetail");
		advanceDetail.init(getUserContext());
		boolean preExists = false;
		for (Iterator<AdvancesDetail> iterator = advancesDetailList.iterator(); iterator.hasNext();) {
			AdvancesDetail existingAdvancesDetailRecord = iterator.next();
			if(existingAdvancesDetailRecord.getProdID().equalsIgnoreCase(advModel.getAgentId()) && existingAdvancesDetailRecord.getProfile().equalsIgnoreCase(advModel.getAgentProfile())){
				advanceDetail.setAdvanceAmt(advModel.getInitialAdvAmt()-advModel.getOffsetRecoupTot()+existingAdvancesDetailRecord.getAdvanceAmt());
				advancesDetailList.remove(existingAdvancesDetailRecord);
				preExists = true;
				break;
			}
		}
		if (!preExists) {
			advanceDetail.setAdvanceAmt(advModel.getInitialAdvAmt() - advModel.getOffsetRecoupTot());
		}
		advanceDetail.setProdID(advModel.getAgentId());
		advanceDetail.setProfile(advModel.getAgentProfile());
		advancesDetailList.add(advanceDetail);
	}
}
