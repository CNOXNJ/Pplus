/**
 * 
 */
package com.csc.fsg.life.webapp.pplus.policy;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.PolhierPprModel;
import com.csc.fsg.life.pplus.arch.bo.PolhierPprModelImpl;
import com.csc.fsg.life.pplus.arch.bo.PolicyProducerDetails;
import com.csc.fsg.life.pplus.arch.bo.PolicyProducerOverview;
import com.csc.fsg.life.pplus.arch.service.PolicyProducerQTService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;

public class PolicyProducerQTCustomBackingBean extends
PolicyProducerQTBackingBean {
	
	private List<PolhierPprModel> results =null;
	private QuickTabBackingBean quickTabBackingBean;
	public QuickTabBackingBean getQuickTabBackingBean() { return quickTabBackingBean; }
	public void setQuickTabBackingBean(QuickTabBackingBean qt) { quickTabBackingBean = qt; }

	@Override
	public void init() throws BusinessException {
		if(!isInitialized()){
			super.init();
			quickTabBackingBean.setActiveTab("PolicyProducerSlider");
			if(policyProducerOverview == null){
				loadDefaultValues();
				try {
					initialize();
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
	}

	/**
	 * Loads the default values on startup
	 * @throws BusinessObjectException 
	 */
	private void loadDefaultValues() throws BusinessObjectException{
		if(policyProducerOverview == null){
			policyProducerOverview = (PolicyProducerOverview)getBean("policyProducerOverview");
			policyProducerOverview.init(getUserContext());
		}
		if(policyProducerDetails == null){
			policyProducerDetails = (PolicyProducerDetails)getBean("policyProducerDetails");
			policyProducerDetails.init(getUserContext());
		}
	}

	/**
	 * Initialization Block
	 * @throws BusinessObjectException	 * 
	 */
	private void initialize() throws BusinessObjectException, ParseException {

		ServiceParam param = buildServiceParam();
		PolicyProducerQTService policyProducerQTService = getPolicyProducerQTService();
		PolicyCommission policyCommission = ((PPlusUserContext)getUserContext()).getCurrentPolicy();

		PolhierPprModel polhierPprModel = new PolhierPprModelImpl();
		polhierPprModel.init(getUserContext());
		polhierPprModel.setCompanyCode(policyCommission.getCompanyCode());
		polhierPprModel.setPolicyNumber(DAOUtils.getJustifiedString(policyCommission.getPolicyNumber(),15));
		
		try{
			results = policyProducerQTService.findPolicyProducer(polhierPprModel, param);
		}catch (DataAccessException e) {
			String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}catch(Exception e){
			FacesUtils.addErrorMessage(e.getMessage());
		}
		populateDetails();
	}

	/**
	 * Populates the detailed BO with the Model
	 * @throws BusinessObjectException
	 * @throws ParseException 
	 */
	private void populateDetails() throws BusinessObjectException, ParseException {
		List<PolicyProducerDetails> policyProducerDetailsList = null;; 

		if(results!=null){
			policyProducerDetailsList = new ArrayList<PolicyProducerDetails>();
			for (Iterator<PolhierPprModel> iterator = results.iterator(); iterator.hasNext();) {
				PolhierPprModel resultPolhierPprModel = (PolhierPprModel) iterator.next();
				
				if(resultPolhierPprModel.getTerminationDte().equals(DateHelper.parseDate("12/31/9999", "mmddyyyy")))
					resultPolhierPprModel.setTerminationDte(null);							
				{
					PolicyProducerDetails policyProducerDetailsLocal = (PolicyProducerDetails)getBean("policyProducerDetails");
					policyProducerDetailsLocal.setFySplit(resultPolhierPprModel.getCommPctSplit1st().longValue());
					policyProducerDetailsLocal.setLevel(resultPolhierPprModel.getHierarchyLevel());
					policyProducerDetailsLocal.setProducerGroup(resultPolhierPprModel.getProducerGrpCode());
					policyProducerDetailsLocal.setProducerID(resultPolhierPprModel.getAgentId());
					policyProducerDetailsLocal.setProfile(resultPolhierPprModel.getAgentProfile());
					policyProducerDetailsLocal.setRenSplit(resultPolhierPprModel.getCommPctSplitRnl().longValue());
					policyProducerDetailsLocal.setRole(resultPolhierPprModel.getLvl1AgentRoleCd());
					policyProducerDetailsLocal.setWaProducerID(resultPolhierPprModel.getLevel1AgentId());
					policyProducerDetailsLocal.setWaProfile(resultPolhierPprModel.getLevel1AgentPro());				
					
					policyProducerDetailsLocal.setAbcCommisions(resultPolhierPprModel.getAssetBasedComm());
				    policyProducerDetailsLocal.setCoiCommissions(resultPolhierPprModel.getCoiCommissions());			    			
					policyProducerDetailsLocal.setCommRateOverride(resultPolhierPprModel.getCommRate().toString());
					policyProducerDetailsLocal.setExpenseAllowance(resultPolhierPprModel.getExpenseAllowances());
					Double fyCommissions = resultPolhierPprModel.getCat1Comm()+resultPolhierPprModel.getCat2Comm()+resultPolhierPprModel.getCat3Comm()+resultPolhierPprModel.getDumpInComm();
					policyProducerDetailsLocal.setFyCommissions(fyCommissions);
					Double renCommissions = resultPolhierPprModel.getRenewCat1Comm()+resultPolhierPprModel.getRenewCat2Comm()+resultPolhierPprModel.getRenewCat3Comm()+resultPolhierPprModel.getRenewDumpinComm();
					policyProducerDetailsLocal.setRenCommissions(renCommissions);
					Double serviceFees = resultPolhierPprModel.getSfeeCat1Comm()+resultPolhierPprModel.getSfeeCat2Comm()+resultPolhierPprModel.getSfeeCat3Comm()+resultPolhierPprModel.getSfeeDumpInComm();
					policyProducerDetailsLocal.setServiceFees(serviceFees);
					policyProducerDetailsLocal.setSurrenderedCommissions(resultPolhierPprModel.getSurrenderedComm());
					policyProducerDetailsLocal.setSurrenderedExpAllowance(resultPolhierPprModel.getSurrExpAllowance());
					policyProducerDetailsLocal.setTableEntryOverride(resultPolhierPprModel.getTblEntryOride());
				
					policyProducerDetailsList.add(policyProducerDetailsLocal);
				}
			}
		}
		policyProducerOverview.setPolicyProducerDetails(policyProducerDetailsList);
	}

	/**
	 * Value Change Event for the Row clicked by user.
	 * 
	 * @param ValueChangeEvent
	 * @throws ServiceManagerException,
	 *             BusinessException
	 */
	public void policyProducerDetailsSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if(getPolicyProducerDetailsSelectedObject()!=null)
		{
			PolicyProducerDetails policyProducerDetailsLocal = getPolicyProducerDetailsSelectedObject();
			policyProducerDetails.setAbcCommisions(policyProducerDetailsLocal.getAbcCommisions());
			policyProducerDetails.setCoiCommissions(policyProducerDetailsLocal.getCoiCommissions());
			policyProducerDetails.setCommRateOverride(policyProducerDetailsLocal.getCommRateOverride());
			policyProducerDetails.setExpenseAllowance(policyProducerDetailsLocal.getExpenseAllowance());
			policyProducerDetails.setFyCommissions(policyProducerDetailsLocal.getFyCommissions());
			policyProducerDetails.setRenCommissions(policyProducerDetailsLocal.getRenCommissions());
			policyProducerDetails.setServiceFees(policyProducerDetailsLocal.getServiceFees());
			policyProducerDetails.setSurrenderedCommissions(policyProducerDetailsLocal.getSurrenderedCommissions());
			policyProducerDetails.setSurrenderedExpAllowance(policyProducerDetailsLocal.getSurrenderedExpAllowance());
			policyProducerDetails.setTableEntryOverride(policyProducerDetailsLocal.getTableEntryOverride());
			
		}
		if(event.getNewValue()==""){
			setPolicyProducerDetailsSelectedRows(String.valueOf(event.getOldValue()));
		}

		FacesContext.getCurrentInstance().renderResponse();
	}
}
