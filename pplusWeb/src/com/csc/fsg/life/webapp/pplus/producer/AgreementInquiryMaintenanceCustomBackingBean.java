package com.csc.fsg.life.webapp.pplus.producer;

import static com.csc.fsg.life.webapp.pplus.hierarchy.HierarchyManagementBackingBean.INITIAL_SOURCE_PROFILE;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.faces.model.SelectItem;

import org.apache.myfaces.custom.datascroller.HtmlDataScroller;
import org.springframework.beans.support.MutableSortDefinition;
import org.springframework.beans.support.PropertyComparator;
import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.avm.RulesManagerAvmImpl;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceHistoryItem;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.Acrs1Model;
import com.csc.fsg.life.pplus.arch.bo.AppointmentLoaModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.ContractModel;
import com.csc.fsg.life.pplus.arch.bo.ContractModelImpl;
import com.csc.fsg.life.pplus.arch.bo.DistModel;
import com.csc.fsg.life.pplus.arch.bo.IdChange;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.Tob2oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob3oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob4oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob5oModel;
import com.csc.fsg.life.pplus.arch.bo.TobaoModel;
import com.csc.fsg.life.pplus.arch.bo.TobcoModel;
import com.csc.fsg.life.pplus.arch.bo.TobeoModel;
import com.csc.fsg.life.pplus.arch.bo.TobvrModel;
import com.csc.fsg.life.pplus.arch.dao.ContractDAO;
import com.csc.fsg.life.pplus.arch.dao.ContractDAOImpl;
import com.csc.fsg.life.pplus.arch.service.CompensationRuleLookupService;
import com.csc.fsg.life.pplus.arch.service.ContractsMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.arch.service.IdChangeService;
import com.csc.fsg.life.pplus.arch.service.ProducerDistributionTableIndexService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.AgentCommission;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionPlanTableOverrideData;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissions;
import com.csc.fsg.life.pplus.producer.bo.ContractInq;
import com.csc.fsg.life.pplus.producer.bo.ContractInqPplusContract;
import com.csc.fsg.life.pplus.producer.bo.HierValidation;
import com.csc.fsg.life.pplus.producer.copyobject.ContractInqPplusContractCopyObject;
import com.csc.fsg.life.rules.IRulesManager;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;
import com.ibatis.common.jdbc.exception.NestedSQLException;

public class AgreementInquiryMaintenanceCustomBackingBean extends
		AgreementInquiryMaintenanceBackingBean {
	private FacesErrorUtil							errorUtil					= null;
// SHK 07/24/2012 128439
//	ContractInq										contractInq;
	List<ContractModel> contractInq = new ArrayList<ContractModel>();
// SHK 07/24/2012 128439
	Date											oldTermDate;

	private String									agentId;
	private ProducerAgreementQTCustomBackingBean	producerAgreementQTBackingBean;
	AgentCommissionPlanTableOverrideData			agentCommissionPlanTableOverrideDataLocal;

	private List<SelectItem>						rulesLookupPlanCodeOptions	= null;
	private boolean									isAdvancePlanFound			= false;

	/**
	 * Constructor
	 */
	public AgreementInquiryMaintenanceCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.AgreementInquiryMaintenanceCustom");
	}
	
	public AgentCommissionPlanTableOverrideData getAgentCommissionPlanTableOverrideDataLocal() {
		return agentCommissionPlanTableOverrideDataLocal;
	}
	public void setAgentCommissionPlanTableOverrideDataLocal(
			AgentCommissionPlanTableOverrideData agentCommissionPlanTableOverrideDataLocal) {
		this.agentCommissionPlanTableOverrideDataLocal = agentCommissionPlanTableOverrideDataLocal;
	}
	public ProducerAgreementQTCustomBackingBean getProducerAgreementQTBackingBean() { return producerAgreementQTBackingBean; }
	public void setProducerAgreementQTBackingBean(ProducerAgreementQTCustomBackingBean qt) { producerAgreementQTBackingBean = qt; }
	String comp;//C55964 START
	String savedTerminationDate = null;
	boolean isPlancodereq = false;
	public void init()
	throws BusinessException
	{
		// Call framework first.
		super.init();
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Producer p = context.getCurrentProducer();
		comp = context.getCompanyCode();//C55964 START
		agentId = p.getProducerId();
// SHK 09/22/2011 122389
		try {
			String saveDisplayAgreement = getUserContext().getUserIdE();
			if (saveDisplayAgreement.substring(0, 3).equalsIgnoreCase("DAA")
			 || saveDisplayAgreement.substring(0, 3).equalsIgnoreCase("DTA")
			 || saveDisplayAgreement.substring(0, 3).equalsIgnoreCase("ALL")) {
				context.setUserIdE(context.encrypt(context.getUserId()));
				setDisplayAgreement(saveDisplayAgreement.substring(0, 3));
				getAcrHindexModelData().setFirst(Integer.parseInt(saveDisplayAgreement.substring(3)));
			}
		} catch (Throwable t) {
			// do nothing
		}
// SHK 09/22/2011 122389
		setChangeType("Profile Change");
		
		if (operation == null)
			setOperation("INQUIRY");

		if (getOperation().equalsIgnoreCase("INQUIRY")){
			fetchAgreements();
			if(!producerAgreementQTBackingBean.getAcrHindexModelSelectedRows().equalsIgnoreCase("")){
				if(producerAgreementQTBackingBean.getAcrHindexModelSelectedObject().getTerminationDte()==null){
					try {
						producerAgreementQTBackingBean.getAcrHindexModelSelectedObject().setTerminationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
					} catch (ParseException e) {
						e.printStackTrace();
					}
				}
				
				getAcrHindexModelTableModel();
				for(int i=0;i<acrHindexModelTableModel.size();i++){
					AcrHindexModel newAcrHindexModel = (AcrHindexModel)getBean("acrHindexModel");
					newAcrHindexModel = (AcrHindexModel)acrHindexModelTableModel.get(i);
					if(newAcrHindexModel.getAgentProfile().equalsIgnoreCase(producerAgreementQTBackingBean.getAcrHindexModelSelectedObject().getAgentProfile())){
						setAcrHindexModelSelectedRows("AcrHindexModel_" + i);
						break;
					}
				}
				fetchAgentCommission(producerAgreementQTBackingBean.getAcrHindexModelSelectedObject());
				producerAgreementQTBackingBean.setAcrHindexModelSelectedRows("");

				setDetailFields();
			}
		}
		if(producerAgreementQTBackingBean.getAcrHindexModelSelectedObject() != null) {
			Date terminationDate = producerAgreementQTBackingBean.getAcrHindexModelSelectedObject().getTerminationDte();
			SimpleDateFormat dt = new SimpleDateFormat();
			String dts = dt.format(terminationDate);
			savedTerminationDate = dts;
		}
	}
	
	public String fetchAgreements() throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		
		try{
			AcrHindexModel acrHindexMod = (AcrHindexModel)getBean("acrHindexModel");
			acrHindexMod.init(getUserContext());
			savedCompanyCode = comp;//C55964 
			acrHindexMod.setAgentId(agentId);
			acrHindexMod.setCompanyCode(getUserContext().getCompanyCode());
			acrHindexMod.setRecordType("CX");

			try 
			{
				acrHindexModel= getAgreementInquiryMaintenanceService().inquireACRHINDEX(acrHindexMod, getUserContext());//acrHindexDao.selectListFromAcrHindex(acrHindexMod);
			}
			catch (DataAccessException e) {
				String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			}
			
			
		}
		catch (BusinessException e)
		{
			e.printStackTrace();
	 		String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
	 		if(!errorCode.equalsIgnoreCase("C050"))
	 			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch (Exception e)
		{
			e.printStackTrace();

			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}finally{
			if(agentCommission==null){
				agentCommission = (AgentCommission)getBean("agentCommission");
				agentCommission.init(getUserContext());
			}

// SHK 07/24/2012 128439
			ContractModel contractModel = new ContractModelImpl();
			contractModel.setCompanyCode(getUserContext().getCompanyCode());
			contractModel.setAgentId(agentId);
			ContractDAO contractDAO = new ContractDAOImpl(getUserContext());
			List<ContractModel> contractList = contractDAO.selectListFromCONTRACT(contractModel);
			contractInq.clear();
			contractInq.addAll(contractList);
/*
			try {
				ServiceParam param = buildServiceParam();
				InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
					inquiryRequest.init(getUserContext());
					
					inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
					inquiryRequest.setAgentId(agentId);
				contractInq = (ContractInq)((ContractsMaintenanceService)getService("contractsMaintenanceService")).inquireContracts(param, inquiryRequest);
			} catch (ServiceManagerException e) {
				e.printStackTrace();
			} catch (BusinessException e) {
				e.printStackTrace();
			}finally{
				if(contractInq==null){
					contractInq = (ContractInq)getBean("contractInq");
					contractInq.init(getUserContext());
					setOperation("NoContracts");
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_cotracts_agreemnt"));
				}
			}
*/
// SHK 07/24/2012 128439
		}

		return "success";
	}

	public String processSubmit() throws BusinessObjectException{
		if(validate().equalsIgnoreCase("success")){
			agentCommission.setLastChangeDate(new Date(System.currentTimeMillis()));
			agentCommission.setLastChangeOperator(getUserContext().getUserId());
			agentCommission.getAgentCommissionAgentCommissionData().setLastChangeDate(new Date(System.currentTimeMillis()));
			agentCommission.getAgentCommissionAgentCommissionData().setLastChangeOperator(getUserContext().getUserId());
			agentCommission.getAgentCommissionAgentCommissionData().setTemplateInd("N");
			agentCommission.getAgentCommissionAgentCommissionData().setAgentId(agentId);
			agentCommission.getAgentCommissionAgentCommissionData().setCompanyCode(getUserContext().getCompanyCode());
			//Begin - Rel 8.2 SPR# 24 07/16/2008  - Vaibhav Bhardwaj
			agentCommission.setSuperiorAgentId(DAOUtils.getJustifiedString(agentCommission.getSuperiorAgentId(), 10));
			//End - Rel 8.2 SPR# 24 07/16/2008  - Vaibhav Bhardwaj
			if(getAcrHindexModelSelectedObject()!=null){ 		// update
				processDetail();
// SHK 09/22/2011 122389
				if (update()) {
					getUserContext().setUserIdE(getDisplayAgreement() + getAcrHindexModelDataScroller().getRows() * (getAcrHindexModelDataScroller().getPageIndex() - 1));
// SHK 09/22/2011 122389
					FacesUtils.resetManagedBean("AgreementInquiryMaintenanceBackingBean");
// SHK 09/22/2011 122389
				}
// SHK 09/22/2011 122389
			}else{														// add
				
				agentCommission.setAgentId(agentId);
				agentCommission.setCompanyCode(getUserContext().getCompanyCode());
				processDetail();
// SHK 09/22/2011 122389
				if (add()) {
					getUserContext().setUserIdE(getDisplayAgreement() + getAcrHindexModelDataScroller().getRows() * (getAcrHindexModelDataScroller().getPageIndex() - 1));
// SHK 09/22/2011 122389
					FacesUtils.resetManagedBean("AgreementInquiryMaintenanceBackingBean");
// SHK 09/22/2011 122389
				}
// SHK 09/22/2011 122389
			}
			
		}
		return "AGREEMENTS";
	}
	
	private String validate() throws BusinessObjectException {

	    // Validation for Agent Profile field
	    if(getAgentCommission().getAgentProfile()==null || getAgentCommission().getAgentProfile().trim().length()==0){
	    	FacesUtils.addErrorMessage("agentCommissionAgentProfile",errorUtil.getMessage("no_prof"));
			
	    }
		// Validation to Prepend 0's for Agent Profile Length less than 3
	    else if(getAgentCommission().getAgentProfile().trim().length() > 0 && getAgentCommission().getAgentProfile().trim().length()< 3) {
			if(getAgentCommission().getAgentProfile().trim().length() == 1)
				getAgentCommission().setAgentProfile("00" + getAgentCommission().getAgentProfile().trim());
			else
				getAgentCommission().setAgentProfile("0" + getAgentCommission().getAgentProfile().trim()) ;
		}

	    
		if(getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate()==null){
			FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataEffectiveDate",errorUtil.getMessage("invalid_eff_dte"));
			
		}
	    
	    // Validation for Agent Hierarchy Level
// SHK
		if ((getAgentCommission().getAgentCommissionAgentCommissionData().getHierarchyLevel() < 1) || (getAgentCommission().getAgentCommissionAgentCommissionData().getHierarchyLevel()> 99) ){
// SHK
	    	FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataHierarchyLevel",errorUtil.getMessage("invalid_lvl"));
			
	    }

// SHK
		if (getNoSuperiorAgent()) {
			getAgentCommission().setSuperiorAgentId("**********");
			getAgentCommission().setSuperiorAgentProfile("***");
		}
// SHK
		// Validation for Agent superior ID
	    if (getAgentCommission().getSuperiorAgentId()==null ||getAgentCommission().getSuperiorAgentId().trim().length()== 0 ){
	    	FacesUtils.addErrorMessage("agentCommissionSuperiorAgentId",errorUtil.getMessage("no_sup_prod_id"));
			
	    }

	    // Validation for Agent superior ID
	    if (getAgentCommission().getSuperiorAgentProfile()==null || getAgentCommission().getSuperiorAgentProfile().trim().length()==0){
	    	FacesUtils.addErrorMessage("agentCommissionSuperiorAgentProfile",errorUtil.getMessage("no_prof"));
			
	    }

	    // Validation to Prepend 0's for Superior Agent Profile Length less than 3
		if (getAgentCommission().getSuperiorAgentProfile().trim().length() > 0 && getAgentCommission().getSuperiorAgentProfile().trim().length() < 3) {
			if(getAgentCommission().getSuperiorAgentProfile().trim().length() == 1)
				getAgentCommission().setSuperiorAgentProfile("00" + getAgentCommission().getSuperiorAgentProfile());
			else
				getAgentCommission().setSuperiorAgentProfile("0" + getAgentCommission().getSuperiorAgentProfile());
		}
		
	    // Validation for Net commission eligibility Date field
		 if(getNetCommissionInd()){
	            if (getAgentCommission().getAgentCommissionAgentCommissionData().getNetCommEligibilityDate()==null){
	            	FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataNetCommEligibilityDate",errorUtil.getMessage("C479"));
	            	
	            }
		    }
		
	    if(getNetCommissionInd()){
	    	if(getAgentCommission().getAgentCommissionAgentCommissionData().getNetCommEligibilityDate()!=null&& getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate()!=null){
	    		if (getAgentCommission().getAgentCommissionAgentCommissionData().getNetCommEligibilityDate().before(getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate())){
	            	FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataNetCommEligibilityDate",errorUtil.getMessage("net_comm_dte_lt_eff_dte"));
	            	
	            }	    		
	    	}
	    }

	    // Validation for termination Date
	    //begin ** SPR 79 ** VA ** 7/23/2008 ** Rel 8.02
	    //if(getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationDate()!=null){
	    //begin ** SPR 113 ** VA ** 7/29/2008 ** Rel 8.02
	    //if(getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationDate()!=null && !getOperation().equalsIgnoreCase("ADD")){
	    if(getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationDate()!=null && !getOperation().equalsIgnoreCase("ADD") && getReplacementInd()&& getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate()!=null){
	    //end ** SPR 113 ** VA ** 7/29/2008 ** Rel 8.02
	    //end ** SPR 79 ** VA ** 7/23/2008 ** Rel 8.02
	    	if ( getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationDate().compareTo(getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate())<=0) {
            	FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataTerminationDate",errorUtil.getMessage("term_dte_lt_eff_dte"));
            	
            }
            
         // Validation for termination reason
    		if(getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationReason()!=null){
    			if(!comp.equalsIgnoreCase("CAF")) {
    				validUpdateRecord();
    			}
    		        
    		}
    		if(getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationReason().trim().length()==0){
    			FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataTerminationReason",errorUtil.getMessage("no_term_reason"));
            	
    		}

            if(getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationReason().equalsIgnoreCase("M1")|| getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationReason().equalsIgnoreCase("M1") || getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationReason().equalsIgnoreCase("ST")){
            	if(!comp.equalsIgnoreCase("CAF")) {
            		FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataTerminationReason",errorUtil.getMessage("sys_gen_reason_entered"));
            	}
            	
            }
            
            //Begin ** SPR 25 ** VA ** Rel 8.02 ** 7/22/2008
            if(getAgentCommission().getAgentCommissionAgentCommissionData().getReversionCode().equals(""))
            {
                FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataReversionCode",errorUtil.getMessage("no_rev_cde"));
               // return "failure";
            }
          //End ** SPR 25 ** VA ** Rel 8.02 ** 7/22/2008
	    }else{
	    	
	    	if(!getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationReason().equalsIgnoreCase("")){
	    		FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataTerminationReason",errorUtil.getMessage("no_term_dte"));
	        	
	    	}
	    }

	    // Checking Access Effective Date must be lesser than Access Termination Date
        if( getAgentCommission().getAgentCommissionAgentCommissionData().getDartEffectiveDate()== null){
        	if(getAgentCommission().getAgentCommissionAgentCommissionData().getDartTerminDate()!= null){
        		FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataDartTerminDate",errorUtil.getMessage("acc_term_dte_entered"));
	        	
        	}
        }else{
	        if(getAgentCommission().getAgentCommissionAgentCommissionData().getDartTerminDate()!= null && getAgentCommission().getAgentCommissionAgentCommissionData().getDartEffectiveDate()!=null){
	            if(getAgentCommission().getAgentCommissionAgentCommissionData().getDartEffectiveDate().before(getAgentCommission().getAgentCommissionAgentCommissionData().getDartTerminDate())){
	            	FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataDartTerminDate",errorUtil.getMessage("acc_tern_dte_lt_acc_eff_dte"));
		        	
	            }
	        }
        }

	    if(getNoSuperiorAgent()){
	        if(getAgentCommission().getAgentCommissionAgentCommissionData().getReversionCode().equalsIgnoreCase("N") || getAgentCommission().getAgentCommissionAgentCommissionData().getReversionCode().equalsIgnoreCase("L")){
	        	FacesUtils.addErrorMessage("noSuperiorAgent",errorUtil.getMessage("rev_sel_without_sup_prod"));
	        	
	        }
	    }else
	    {
	    	ServiceParam param = buildServiceParam();
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
				inquiryRequest.init(getUserContext());
				
				inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentCommission.getSuperiorAgentId(), 10));
				inquiryRequest.setAgentProfile(agentCommission.getSuperiorAgentProfile());
				inquiryRequest.setPplusDateKey(getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate());
				
				AgentCommissions activeAcr = null;
				try {
					activeAcr = (AgentCommissions)(getAgreementInquiryMaintenanceService().findActiveAcr(param, inquiryRequest));
				} catch (ServiceManagerException e) {
					e.printStackTrace();
				} catch (BusinessException e) {
					e.printStackTrace();
				}
	    	if(activeAcr!=null)
	    	{
	    		if(activeAcr.getAgentCommissionsAcrArea().get(0).getHierarchyLevel().intValue() <= getAgentCommission().getAgentCommissionAgentCommissionData().getHierarchyLevel().intValue())
	    			FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataHierarchyLevel",errorUtil.getMessage("C416"));
	    	}
	    }

	    // Validation for Revert Level
	    if(getAgentCommission().getAgentCommissionAgentCommissionData().getReversionCode().equalsIgnoreCase("L")){
// SHK
	    	if (getAgentCommission().getAgentCommissionAgentCommissionData().getRevertLevel()<=0 || getAgentCommission().getAgentCommissionAgentCommissionData().getRevertLevel()>99){
// SHK
	    		FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataRevertLevel",errorUtil.getMessage("invalid_level"));
	        	
	        }
	    }
// SHK
	    if (!getAgentCommission().getAgentCommissionAgentCommissionData().getReversionCode().equalsIgnoreCase("L")) {
	    	agentCommission.getAgentCommissionAgentCommissionData().setRevertLevel(0L);
	    }
	    if(!comp.equalsIgnoreCase("CAF")) {
		    if (!(getAgentCommission().getAgentCommissionAgentCommissionData().getReversionCode().equalsIgnoreCase("O")
		     || getAgentCommission().getAgentCommissionAgentCommissionData().getReversionCode().equalsIgnoreCase("5")
		     || getAgentCommission().getAgentCommissionAgentCommissionData().getReversionCode().equalsIgnoreCase("8"))) {
		    	agentCommission.getAgentCommissionAgentCommissionData().setRevertAgentId("");
		    	agentCommission.getAgentCommissionAgentCommissionData().setRevertAgentPro("");
		    }
	    }
// SHK
	    //Validation for Duplicate Agent Profile
	    if (getOperation().equalsIgnoreCase("ADD") && (getAgentCommission().getAgentProfile()!= null || !getAgentCommission().getAgentProfile().trim().equalsIgnoreCase(""))) {
			if(!acrHindexModel.isEmpty()){
				for (Iterator<AcrHindexModel> iterator = acrHindexModel.iterator(); iterator
						.hasNext();) {
					AcrHindexModel acrHindex = (AcrHindexModel) iterator.next();
					if(getAgentCommission().getAgentProfile().equalsIgnoreCase(acrHindex.getAgentProfile())){
						FacesUtils.addErrorMessage("agentCommissionAgentProfile",errorUtil.getMessage("duplicate_prof"));
			        	
					}
				}
			}
	    }
	
	    getAgentCommission().setAgentProfile(getAgentCommission().getAgentProfile().toUpperCase());
	    
	    if(getAgentCommission().getAgentCommissionAgentCommissionData().getServiceDate()==null){
	    	getAgentCommission().getAgentCommissionAgentCommissionData().setServiceDate(getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate());
	    }
		if(getOperation().equals("ADD") && getAgentCommission().getAgentCommissionAgentCommissionData().getReversionCode()==null){
			getAgentCommission().getAgentCommissionAgentCommissionData().setReversionCode(" ");
		}
		if(getAgentCommission().getAgentCommissionAgentCommissionData().getRevertAgentId()==null){
			getAgentCommission().getAgentCommissionAgentCommissionData().setRevertAgentId(" ");
		}
		if(getAgentCommission().getAgentCommissionAgentCommissionData().getRevertAgentPro()==null){
			getAgentCommission().getAgentCommissionAgentCommissionData().setRevertAgentPro(" ");
		}
		if(getAgentCommission().getAgentCommissionAgentCommissionData().getOtherBdCode()==null){
			getAgentCommission().getAgentCommissionAgentCommissionData().setOtherBdCode(" ");
		}
		if(getAgentCommission().getAgentCommissionAgentCommissionData().getOsjInd() == null){
			getAgentCommission().getAgentCommissionAgentCommissionData().setOsjInd(" ");
		}
		if(getAgentCommission().getAgentCommissionAgentCommissionData().getBdBranchNum() == null){
			getAgentCommission().getAgentCommissionAgentCommissionData().setBdBranchNum(" ");
		}
		if(getAgentCommission().getAgentCommissionAgentCommissionData().getBrokerDealerNum() == null){
			getAgentCommission().getAgentCommissionAgentCommissionData().setBrokerDealerNum(" ");
		}
		if(getAgentCommission().getAgentCommissionAgentCommissionData().getTemplateId() == null){
			getAgentCommission().getAgentCommissionAgentCommissionData().setTemplateId(" ");
		}
		if(getAgentCommission().getAgentCommissionAgentCommissionData().getRevertLevel() == null){
			getAgentCommission().getAgentCommissionAgentCommissionData().setRevertLevel(new Long(0));
		}
		if(getAgentCommission().getAgentCommissionAgentCommissionData().getNetCommEligibilityDate()==null){
			getAgentCommission().getAgentCommissionAgentCommissionData().setNetCommEligibilityDate(getAgentCommission().getAgentCommissionAgentCommissionData().getEffectiveDate());
		}
		if (FacesUtils.hasErrorMessages())
			return "failure";

		return "success";
	}

	public boolean validUpdateRecord() {
	    if(getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationReason().equalsIgnoreCase("M1") || getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationReason().equalsIgnoreCase("M2") || getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationReason().equalsIgnoreCase("ST")){
	        if(getOperation().equalsIgnoreCase("UPDATE")){
	        	FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataTerminationReason",errorUtil.getMessage("chng_valid_for_last_record"));
        		return false;
	        }else{
	        	FacesUtils.addErrorMessage("agentCommissionAgentCommissionAgentCommissionDataTerminationReason",errorUtil.getMessage("del_valid_for_last_record"));
	        	return false;
	        }
	    }
	    return true;
	}	

	public String processDelete(){
		
		if (delete().equalsIgnoreCase("success"))
			FacesUtils.resetManagedBean("AgreementInquiryMaintenanceBackingBean");
		return "AGREEMENTS";
	}

	/**
	 * Build list of choices for contractTypeCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataContractTypeCodeOptions(){
		List<SelectItem> selectedList = SelectHelper.setUpSelectItem(getUserContext(), "ContractTypeCode");
		List<SelectItem> contractList =new ArrayList<SelectItem>();
		if(contractInq!=null){
// SHK 07/24/2012 128439
//			List<ContractInqPplusContract> contracts = contractInq.getContractInqPplusContract();
//			for(int i=0;i<contractInq.getContractInqPplusContract().size();i++){
			List<ContractModel> contracts = new ArrayList<ContractModel>(); 
			contracts.addAll(contractInq);
			for(int i=0;i<contracts.size();i++){
				ContractModel contract = contracts.get(i);
// SHK 07/24/2012 128439
				String contractTypeCode = contract.getContractType();
				for(int j=0;j<selectedList.size();j++){
					SelectItem item = selectedList.get(j);
					if(contractTypeCode.equalsIgnoreCase((String)item.getValue())){
						contractList.add(item);
						break;
					}
				}
			}
			selectedList = new ArrayList<SelectItem>();
			SelectItem spaces = new SelectItem();
			spaces.setLabel(" ");
			spaces.setValue(" ");
			selectedList.add(spaces);
			selectedList.addAll(contractList);
		}
		return selectedList;
	}

	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void acrHindexModelSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		setOperation("UPDATE");
		
		if(getAcrHindexModelSelectedObject()!=null){
			fetchAgentCommission(getAcrHindexModelSelectedObject());
		}
		if(event.getNewValue()==""){
			setAcrHindexModelSelectedRows(String.valueOf(event.getOldValue()));
		}
		setDetailFields();
		setReplacementInd(false);
		resetCompRulesSearchCriteria();
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"AGREEMENTS");
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Reset input fields in the Business Rules Lookup 
	 * Search Criteria modal dialog. 
	 */
	private void resetCompRulesSearchCriteria()
	{
		rulesLookupEffDate = new Date();
		rulesLookupProductCode = null;
		rulesLookupPlanCode = null;
		rulesLookupIssueState = null;
		rulesLookupCommOption = null;
		rulesLookupRole = null;
	}
	
	private String fetchAgentCommission(
			AcrHindexModel acrHindexModelSelectedObject) {
		try {
			ServiceParam param = buildServiceParam();
			
			if(acrHindexModelSelectedObject.getSuperiorAgentId().equalsIgnoreCase("**********"))
				setSupAgtInd("noSupAgt");
			else	setSupAgtInd("SupAgt");
			
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(agentId);
			inquiryRequest.setAgentProfile(acrHindexModelSelectedObject.getAgentProfile());
// SHK 09/08/2011 122389
			Date terminationDte = acrHindexModelSelectedObject.getTerminationDte();
			if (terminationDte == null) {		
				terminationDte = DateHelper.parseDate9s("99999999", "yyyyMMdd");
			}
			inquiryRequest.setPplusTermDate(terminationDte);
// SHK 09/08/2011 122389
			agentCommission = (AgentCommission) getAgreementInquiryMaintenanceService().inquireAgentCommission(param,
					inquiryRequest);

			setOperation("UPDATE");
			if(agentCommission.getAgentCommissionAgentCommissionData().getDartTerminDate().compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd"))==0)
				agentCommission.getAgentCommissionAgentCommissionData().setDartTerminDate(null);
			oldTermDate= agentCommission.getAgentCommissionAgentCommissionData().getTerminationDate();
			if(oldTermDate == null){
				oldTermDate = DateHelper.parseDate9s("99999999", "yyyyMMdd");
			}
			if(agentCommission.getAgentCommissionAgentCommissionData().getTemplateId()!=null && !agentCommission.getAgentCommissionAgentCommissionData().getTemplateId().trim().equalsIgnoreCase("")){
				AprModel request = (AprModel) getBean("aprModel");
				request.setCompanyCode(getUserContext().getCompanyCode());
				request.setAgentId(DAOUtils.getJustifiedString(agentCommission.getAgentCommissionAgentCommissionData().getTemplateId().trim(),10));
				AprModel apr = getAgreementInquiryMaintenanceService().inquireTemplateNameFromAPR(request, getUserContext());
				setTemplateName(apr.getCorporateName());
			}
			
		} catch (BusinessException e) {
			// e.printStackTrace();
			String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
			if(!errorCode.equalsIgnoreCase("C050"))
			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (Exception e) {
			// e.printStackTrace();
			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		}
		return "success";
		
		
	}

	public void filterAgreements(ValueChangeEvent event) 
		throws BusinessObjectException
	{
		UIComponent component = event.getComponent();
		if(component instanceof UIInput) {
			UIInput input = (UIInput)component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		agentCommission = (AgentCommission)getBean("agentCommission");
		agentCommission.init(getUserContext());
		setAcrHindexModelSelectedRows("");
// SHK 09/22/2011 121975
		acrHindexModelDataClearSelectedPage();
// SHK 09/22/2011 121975		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"AGREEMENTS");
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Set the values of the Row clicked by user in the detail fields.
	 * @throws BusinessObjectException
	 */
	public void setDetailFields()throws BusinessObjectException
	{	
		if(agentCommission!=null){
			
			if(agentCommission.getSuperiorAgentProfile().equalsIgnoreCase("***"))
				setNoSuperiorAgent(true);
			else
				setNoSuperiorAgent(false);
			if(agentCommission.getAgentCommissionAgentCommissionData().getReferralFeeInd().equalsIgnoreCase("Y"))
				setReferralFeeInd(true);
			else
				setReferralFeeInd(false);
			if(agentCommission.getAgentCommissionAgentCommissionData().getExpenseAllowanceInd().equalsIgnoreCase("Y"))
				setExpenseAllowanceInd(true);
			else
				setExpenseAllowanceInd(false);
			if(agentCommission.getAgentCommissionAgentCommissionData().getServiceFeeInd().equalsIgnoreCase("Y"))
				setServiceFeeInd(true);
			else
				setServiceFeeInd(false);
			if(agentCommission.getAgentCommissionAgentCommissionData().getNetCommissionInd().equalsIgnoreCase("Y"))
				setNetCommissionInd(true);
			else
				setNetCommissionInd(false);
			if(agentCommission.getAgentCommissionAgentCommissionData().getHouseAccount().equalsIgnoreCase("Y"))
				setHouseAccount(true);
			else
				setHouseAccount(false);
			if(agentCommission.getAgentCommissionAgentCommissionData().getFicaInd().equalsIgnoreCase("Y"))
				setFicaInd(true);
			else
				setFicaInd(false);

		}
		
	}

	/**
	 * Process the detail fields.
	 * @throws BusinessObjectException 
	 * @throws BusinessObjectException
	 */
	public void processDetail() throws BusinessObjectException
	{
		if(getReferralFeeInd())
			agentCommission.getAgentCommissionAgentCommissionData().setReferralFeeInd("Y");
		else
			agentCommission.getAgentCommissionAgentCommissionData().setReferralFeeInd("N");
		if(getExpenseAllowanceInd())
			agentCommission.getAgentCommissionAgentCommissionData().setExpenseAllowanceInd("Y");
		else
			agentCommission.getAgentCommissionAgentCommissionData().setExpenseAllowanceInd("N");
		if(getServiceFeeInd())
			agentCommission.getAgentCommissionAgentCommissionData().setServiceFeeInd("Y");
		else
			agentCommission.getAgentCommissionAgentCommissionData().setServiceFeeInd("N");
		if(getNetCommissionInd())
			agentCommission.getAgentCommissionAgentCommissionData().setNetCommissionInd("Y");
		else
			agentCommission.getAgentCommissionAgentCommissionData().setNetCommissionInd("N");

		if(operation.equalsIgnoreCase("UPDATE")){
			if(getReplacementInd()){
				agentCommission.setReplaceInd("Y");
			}else agentCommission.setReplaceInd("N");
			if(agentCommission.getAgentCommissionAgentCommissionData().getTerminationDate() == null)
				try {
					agentCommission.setNewTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				} catch (ParseException e) {
					e.printStackTrace();
				}else
				agentCommission.setNewTerminationDate(agentCommission.getAgentCommissionAgentCommissionData().getTerminationDate());	
			agentCommission.getAgentCommissionAgentCommissionData().setTerminationDate(oldTermDate);
		}
		if(!agentCommission.getAgentCommissionAgentCommissionData().getReversionCode().equalsIgnoreCase("L"))
			agentCommission.getAgentCommissionAgentCommissionData().setRevertLevel(new Long(0));
	}

	public String processAdd() throws BusinessObjectException{
		setOperation("ADD");
		setAcrHindexModelSelectedRows("");
		agentCommission = (AgentCommission)getBean("agentCommission");
		agentCommission.init(getUserContext());
		setNoSuperiorAgent(false);
		setReferralFeeInd(false);
		setExpenseAllowanceInd(false);
		setFicaInd(false);
		setServiceFeeInd(false);
		setNetCommissionInd(false);
		setHouseAccount(false);
		setReplacementInd(false);
		return "AGREEMENTS";
	}
	
	/**
	 * Build list of choices for distTableId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataDistTableIdOptions()
	{
		DistModel dist = (DistModel)getBean("distModel");
		dist.setCompanyCode(getUserContext().getCompanyCode());
		dist.setAgentId(agentId);
		ProducerDistributionTableIndexService producerDistributionTableIndexService = (ProducerDistributionTableIndexService)getBean("producerDistributionTableIndexService");
		List<DistModel> distList = null;
		try 
		{
			distList = producerDistributionTableIndexService.selectDistIDFromDIST(getUserContext(), dist);
		}
		catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
		
		TreeMap<String, String> distTable = new TreeMap<String, String>();
		distTable.put(" ", " ");
		if(!distList.isEmpty()){
			for(int i=0;i<distList.size();i++){
				dist = distList.get(i);
					String distId = dist.getDistTableId();
					distTable.put(distId, distId);
			}
		}
		return SelectHelper.setUpSelectItem(distTable);
	}
	
	/**
	 * Invoke the business service to perform the add.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public boolean add() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
			getAgreementInquiryMaintenanceService().add(param, agentCommission);
			// transaction processed successfully
			Map quickTabValues = (HashMap) FacesUtils.getSessionAttribute("quickTabValues");
			quickTabValues.remove("agreementDetail_SelectedRow_Pos");

			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			return true;
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
            return false;
		} catch (Exception e) {
			e.printStackTrace();
			
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
            return false;
		}
	}

	/**
	 * Invoke the business service to perform the update.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public boolean update() {
		
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			getAgreementInquiryMaintenanceService().update(param, agentCommission);
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
	
	 		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 		return true;
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
            return false;
		} catch (Exception e) {
			e.printStackTrace();
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
            return false;
		}
	}

	/**
	 * Invoke the business service to perform the delete.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String delete() {
		
		// delegate to business service for delete processing
 		try {
 			ServiceParam param = buildServiceParam();
// SHK
 			agentCommission.setC763OverideInd(getOverrideC763());
// SHK
			getAgreementInquiryMaintenanceService().delete(param, agentCommission);
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return "failure";
		}
 		
		return "success";
	}
	
    /**
	 * Returns the data model for the acrHindexModel table.
	 * @return the data model for the acrHindexModel table.
	 */
	public List<AcrHindexModel> getAcrHindexModelTableModel()
	{	
		List<AcrHindexModel> valuesBO = getAcrHindexModel();

		// Build a new list so sorting doesn't affect business object.
		acrHindexModelTableModel = new ArrayList<AcrHindexModel>();
		for(int i = 0; i < valuesBO.size(); i++) {
			AcrHindexModel acrHindModel = valuesBO.get(i);
			if(acrHindModel.getTerminationDte()==null)
				try {
					acrHindModel.setTerminationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				} catch (ParseException e1) {
					e1.printStackTrace();
				}
			if(getDisplayAgreement().equalsIgnoreCase("DAA")){			//Active
				try {
					if(acrHindModel.getTerminationDte()==null || acrHindModel.getTerminationDte().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd")))
						acrHindexModelTableModel.add(acrHindModel);
				} catch (ParseException e) {
					e.printStackTrace();
				}
			}else if(getDisplayAgreement().equalsIgnoreCase("DTA")){	//Terminated
				try {
					if(acrHindModel.getTerminationDte()!=null && !acrHindModel.getTerminationDte().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd")))
						acrHindexModelTableModel.add(acrHindModel);
				} catch (ParseException e) {
					e.printStackTrace();
				}
			}else if(getDisplayAgreement().equalsIgnoreCase("ALL")){	//All
				acrHindexModelTableModel.add(acrHindModel);
			}
		}

		// Sort list
		acrHindexModelSorter.sort(acrHindexModelTableModel);

		return acrHindexModelTableModel;
	}
	
	/**
	 * Respond to a click on the <em>Display Hierarchy</em> 
	 * button by navigating to the Hierarchy Management page, 
	 * and passing current Producer Id and Profile selection.
	 * 
	 * @return A String literal used for JSF navigation.
	 */
	public String displayHierarchy(){
		AcrHindexModel row = getAcrHindexModelSelectedObject();
// SHK
/*		Map<String, String> parameters = new HashMap<String, String>();
		parameters.put(INITIAL_SOURCE_PROFILE, row.getAgentProfile());
		bindParametersMap(parameters);
		
		return "HIERARCHY_MANAGEMENT";
*/
		boolean done = false;
		List<AcrHindexModel> hier = (List<AcrHindexModel>) getDisplayHierarchy();
		hier.clear();

		Date effDate = getDisplayHierarchyEffectiveDate();
		if (effDate == null) {
			effDate = row.getEffectiveDte();
			setDisplayHierarchyEffectiveDate(effDate);
		} else {
			try {
				AcrHindexModel model = (AcrHindexModel) getBean("acrHindexModel");
				model.init(getUserContext());
				model.setCompanyCode(getUserContext().getCompanyCode());
				model.setAgentId(row.getAgentId());
				model.setAgentProfile(row.getAgentProfile());
				model.setRecordType("CX");
				model.setEffectiveDte(effDate);
				List<AcrHindexModel> modelList = getAgreementInquiryMaintenanceService().inquireHierarchy(model, getUserContext());
				Iterator<AcrHindexModel> iter = modelList.iterator();
				if (iter.hasNext()) {
					row = iter.next();
				} else {
			 		FacesUtils.addErrorMessage(errorUtil.getMessage("hierarchy_warning"));
					done = true;
				}
			}
			catch (Throwable t) {
		 		FacesUtils.addErrorMessage(errorUtil.getMessage("hierarchy_error") + ":" + t.getMessage());
				done = true;
			}
		}
		this.getAgentName(row);
		hier.add(row);

		while (!done) {
			if (row.getSuperiorAgentId().equals("**********")) {
				done = true;
			} else {
				try {
					AcrHindexModel model = (AcrHindexModel) getBean("acrHindexModel");
					model.init(getUserContext());
					model.setCompanyCode(getUserContext().getCompanyCode());
					model.setAgentId(row.getSuperiorAgentId());
					model.setAgentProfile(row.getSuperiorAgtPro());
					model.setRecordType("CX");
					model.setEffectiveDte(effDate);
					List<AcrHindexModel> modelList = getAgreementInquiryMaintenanceService().inquireHierarchy(model, getUserContext());
					Iterator<AcrHindexModel> iter = modelList.iterator();
					if (iter.hasNext()) {
						row = iter.next();
						this.getAgentName(row);
						hier.add(row);
					} else {
				 		FacesUtils.addErrorMessage(errorUtil.getMessage("hierarchy_warning"));
						done = true;
					}
				}
				catch (Throwable t) {
			 		FacesUtils.addErrorMessage(errorUtil.getMessage("hierarchy_error") + ":" + t.getMessage());
					done = true;
				}
			}
		}

		isDisplayHierarchyPageVisible = true;
		return "DISPLAY_HIERARCHY";
// SHK
	}

	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("AgreementInquiryMaintenanceBackingBean");
		return "AGREEMENTS";
	}

	/**
	 * Respond to click on the OK button in the modal dialog.
	 * 
	 * @return String
	 * 			String constant used for JSF navigation.
	 * @throws BusinessObjectException 
	 */
	public String submitModalDialog() throws BusinessObjectException
	{
		if (isRulesLookupInputDialogVisible)
		{
			if (isBusinessRulesLookupDataValid())
			{
				isRulesLookupInputDialogVisible = false;
				isRulesLookupPageVisible = true;
				//setSelectedPanel(null);
				retrieveIndicatedBusinessRules();
				return "COMPENSATION_BUSINESS_RULE_LOOKUP";
			}
			else
			{
				return null;
			}
		}
		
		if(getIdChangeDisplay()){

			if(idChange.getNewAgentProfile()==null || idChange.getNewAgentProfile().trim().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("idChangeNewAgentProfile", errorUtil.getMessage("missing_prof"));
			else if(idChange.getOldAgentProfile().trim().equalsIgnoreCase(idChange.getNewAgentProfile()))
				FacesUtils.addErrorMessage("idChangeNewAgentProfile", errorUtil.getMessage("same_old_new_prof"));

			if(FacesUtils.hasErrorMessages())
				return "failure";
			else{
				if(idChange.getNewAgentProfile().trim().length()!=3){
					if(idChange.getNewAgentProfile().trim().length()==1)
						idChange.setNewAgentProfile("00"+idChange.getNewAgentProfile());
					else if(idChange.getNewAgentProfile().trim().length()==2)
						idChange.setNewAgentProfile("0"+idChange.getNewAgentProfile());
				}
				idChange.setActionInd("A");
				idChange.setEffectiveDate(new Date(System.currentTimeMillis()));
				ServiceParam param = buildServiceParam();
				try {
					((IdChangeService)getService("idChangeService")).add(param, idChange);
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("add_pending"));
					setIdChangeDisplay(false);
				} catch (ServiceManagerException e) {
					FacesUtils.addInfoMessage("Error occured: "+e);
					e.printStackTrace();
				} catch (BusinessException e) {
					FacesUtils.addErrorMessages(e);
					e.printStackTrace();
				}
			}
			return "success";
		}else if(validateOverrides()){
			if (getRateOverrideDisplayMode().equalsIgnoreCase("A"))
			{
				setAgentCommissionPlanTableOverrideDataSelectedRows("");
				List<AgentCommissionPlanTableOverrideData> rateOverRideList = getAgentCommission().getAgentCommissionPlanTableOverrideData();
				try
				{
					agentCommissionPlanTableOverrideDataLocal = (AgentCommissionPlanTableOverrideData)getBean("agentCommissionPlanTableOverrideData");
					agentCommissionPlanTableOverrideDataLocal.init(getUserContext());
					agentCommissionPlanTableOverrideDataLocal.setCoveragePlanCode(getCoveragePlanCode());
					agentCommissionPlanTableOverrideDataLocal.setProductCode(getProductCode());
					if(getCommissionRateOverride()!=null){
						agentCommissionPlanTableOverrideDataLocal.setOverrideIndicator("R");
					}
					if(getTableEntryOverride()!=null && !getTableEntryOverride().trim().equals("")){
						agentCommissionPlanTableOverrideDataLocal.setOverrideIndicator("T");
					}
					agentCommissionPlanTableOverrideDataLocal.setCommissionRateOverride(getCommissionRateOverride());
					agentCommissionPlanTableOverrideDataLocal.setTableEntryOverride(getTableEntryOverride());
					rateOverRideList.add(agentCommissionPlanTableOverrideDataLocal);
				}
				catch (ArrayIndexOutOfBoundsException e)
				{
					setRateOverrideDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
				catch (BusinessException e)
				{
					setRateOverrideDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
			}

			if (getRateOverrideDisplayMode().equals("U"))
			{
				try
				{			
					agentCommissionPlanTableOverrideDataLocal = getAgentCommissionPlanTableOverrideDataSelectedObject();
					agentCommissionPlanTableOverrideDataLocal.setCoveragePlanCode(getCoveragePlanCode());
					agentCommissionPlanTableOverrideDataLocal.setProductCode(getProductCode());
					agentCommissionPlanTableOverrideDataLocal.setCommissionRateOverride(getCommissionRateOverride());
					agentCommissionPlanTableOverrideDataLocal.setTableEntryOverride(getTableEntryOverride());
					if(getCommissionRateOverride()!=null){
						agentCommissionPlanTableOverrideDataLocal.setOverrideIndicator("R");
					}
					if(getTableEntryOverride()!=null && !getTableEntryOverride().trim().equals("")){
						agentCommissionPlanTableOverrideDataLocal.setOverrideIndicator("T");
					}
				}
				catch (BusinessException e)
				{
					setRateOverrideDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
			}
			setRateOverrideDisplayMode("");
			setFieldChangeInd(true);
			return "success";
		}else{
			return "failure";
		}
	}

	/**
	 * Respond to user clicking on the Cancel button in 
	 * a modal dialog.
	 * 
	 * @return String 
	 *          String constant used for JSF navigation.
	 * @throws BusinessObjectException 
	 */
	public String cancelModalDialog()
	{
		if (isRulesLookupInputDialogVisible)
		{
			isRulesLookupInputDialogVisible = false;
			return null;
		}
		
		setIdChangeDisplay(false);

		setRateOverrideDisplayMode("");
		FacesContext context = FacesContext.getCurrentInstance();
		UIComponent modalDialogForm = null;

		modalDialogForm = context.getViewRoot().findComponent("rateOverRideDetailModalDialogModalDialogForm");
		if (modalDialogForm != null)
			modalDialogForm.getChildren().clear();

		return "success";

	} 

	public String linkToIdChange() throws BusinessObjectException{
		idChange = (IdChange)getBean("idChange");
		idChange.init(getUserContext());
		idChange.setCompanyCode(getUserContext().getCompanyCode());
		idChange.setOldAgentId(agentCommission.getAgentId());
		idChange.setTrxCode("Ckcc");
		idChange.setAgentId(agentCommission.getAgentId());
		idChange.setNewAgentId(agentCommission.getAgentId());
		idChange.setOldAgentProfile(agentCommission.getAgentProfile());
		setIdChangeDisplay(true);
		return "success";
	}

	/**
	 * Return a flag indicating whether the ID Change group should be rendered.
	 * 
	 * @return boolean
	 */
	public boolean isIdChangeRendered(){
		if(getIdChangeDisplay())
			return true;
		else
			return false;
	}


	/**
	 * Create a new instance of copy object used to encapsulate Rate Override information.
	 * 
	 * @return String
	 * 			String constant used for JSF navigation.
	 */
	public String addRateOverride() 
	{
		try 
		{
			setRateOverrideDisplayMode("A");
			setAgentCommissionPlanTableOverrideDataSelectedRows("");
			clearDetailFields();
			getAgentCommission().createAgentCommissionPlanTableOverrideData();
		} 
		catch (BusinessException e) 
		{
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch (ArrayIndexOutOfBoundsException e) 
		{
			e.printStackTrace();			
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("table_overflow"));
			return "failure";
		}

		return "success";
	}

	/**
	 * Create a new instance of copy object used to encapsulate Rate Override information.
	 * 
	 * @return String
	 * 			String constant used for JSF navigation.
	 * @throws BusinessObjectException 
	 */
	public String updateRateOverride() throws BusinessObjectException 
	{
		setRateOverrideDisplayMode("U");
		agentCommissionPlanTableOverrideDataLocal = getAgentCommissionPlanTableOverrideDataSelectedObject();		
		mapDetailWithSelectedIndexRow();
		return "success";
	}

	/**
	 * Create a new instance of copy object used to encapsulate Rate Override information.
	 * 
	 * @return String
	 * 			String constant used for JSF navigation.
	 */
	public String deleteRateOverride() 
	{

		try
		{
			setRateOverrideDisplayMode("");
			getAgentCommission().removeAgentCommissionPlanTableOverrideData(getAgentCommissionPlanTableOverrideDataSelectedObject());
		} 
		catch(BusinessException e) 
		{
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch(ArrayIndexOutOfBoundsException e) 
		{
			e.printStackTrace();			
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("table_underflow"));
			return "failure";
		}

		setAgentCommissionPlanTableOverrideDataSelectedRows("");
		setFieldChangeInd(true);
		return "success";
	}

	void clearDetailFields()

	{
		setCoveragePlanCode("");
		setCommissionRateOverride(0.0);
		setProductCode("");
		setTableEntryOverride("");
	}	

	void mapDetailWithSelectedIndexRow()
	{
		setCoveragePlanCode(agentCommissionPlanTableOverrideDataLocal.getCoveragePlanCode());
		setCommissionRateOverride(agentCommissionPlanTableOverrideDataLocal.getCommissionRateOverride());
		setProductCode(agentCommissionPlanTableOverrideDataLocal.getProductCode());
		setTableEntryOverride(agentCommissionPlanTableOverrideDataLocal.getTableEntryOverride());
	}

	/**
	 * Return a flag indicating whether the Co-Owner Detail group should be rendered.
	 * 
	 * @return boolean
	 */
	public boolean isRateOverRideDetailModalDialogRendered() 
	{
		return getAgentCommission().getAgentCommissionPlanTableOverrideData() != null;
	}

	private boolean validateOverrides() {

		boolean isCorrectFlag = true;
		if(getProductCode() == null || getProductCode().trim().equals("")){
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("productCode",errorUtil.getMessage("no_product_cde"));
		}
		if(getCoveragePlanCode() == null || getCoveragePlanCode().trim().equals("")){
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("coveragePlanCode",errorUtil.getMessage("no_plan_cde"));
		}
		if((getCommissionRateOverride()==null || getCommissionRateOverride().equals(0.0)) && (getTableEntryOverride() == null || getTableEntryOverride().trim().equals(""))){
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("commissionRateOverride",errorUtil.getMessage("no_comm_rte_or_tbl_entry"));
		}else if(getCommissionRateOverride()!=null && !getCommissionRateOverride().equals(0.0) && getTableEntryOverride() != null && !getTableEntryOverride().trim().equals("")){
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("commissionRateOverride",errorUtil.getMessage("both_comm_rte_and_tbl_entry"));
		}

		if(getCommissionRateOverride()!=null && (getCommissionRateOverride() < 0.00 || getCommissionRateOverride() > 200.00)){
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("commissionRateOverride",errorUtil.getMessage("invalid_comm_rte"));
		}

		if(getTableEntryOverride()!=null && !getTableEntryOverride().trim().equals("") && (getTableEntryOverride().length() < 3 )){
			isCorrectFlag = false;
			FacesUtils.addErrorMessage("tableEntryOverride()",errorUtil.getMessage("invalid_table_rte"));
		}		
		
		for (Iterator<AgentCommissionPlanTableOverrideData> iterator = agentCommission.getAgentCommissionPlanTableOverrideData().iterator(); iterator.hasNext();) {
			AgentCommissionPlanTableOverrideData existingList = iterator.next();
			if(!(getRateOverrideDisplayMode().equalsIgnoreCase("U") && existingList.equals(getAgentCommissionPlanTableOverrideDataSelectedObject()))){
				if(existingList.getCoveragePlanCode().equalsIgnoreCase(getCoveragePlanCode()) && existingList.getProductCode().equalsIgnoreCase(getProductCode())){
					isCorrectFlag = false;
					FacesUtils.addErrorMessage("coveragePlanCode",errorUtil.getMessage("plan_cde_product_cde_comb_exists"));
				}
			}
		}
		return isCorrectFlag;
	}

	/**
	 * @return A flag indicating whether <em>Comp Rules</em> 
	 *         button should be rendered in disabled state.
	 */
	public boolean isCompensationRulesLookupDisabled()
	{
		if (operation == null || !operation.equalsIgnoreCase("UPDATE"))
			return true;
		
		return getAcrHindexModelSelectedObject() == null;
	}
	
	/**
	 * Respond to a click on the <em>Comp Rules</em> button.
	 * 
	 * @return A String literal  used for JSF navigation.
	 */
	public String lookupCompensationBusinessRules()
	{
		isRulesLookupInputDialogVisible = true;
		isPlancodereq = true;
		//getRulesLookupPlanCodeOptionsOnCompRuleClick();
		return null;
	}

	/**
	 * @return A list of options to populate the <em>Plan Code</em>
	 *         dropdown in the <em>Comp rule Lookup</em> modal dialog. 
	 */
	//@Override
	/*
	 * public List<SelectItem> getRulesLookupPlanCodeOptionsOnCompRuleClick() { //if
	 * (rulesLookupPlanCodeOptions != null && !rulesLookupPlanCodeOptions.isEmpty())
	 * // return rulesLookupPlanCodeOptions;
	 * 
	 * rulesLookupPlanCodeOptions = new ArrayList<SelectItem>(); ServiceParam param
	 * = buildServiceParam(); Tob2oModel model = (Tob2oModel) getBean("tob2oModel");
	 * model.setCompanyCode(getUserContext().getCompanyCode());
	 * 
	 * try { CompensationRuleLookupService service =
	 * getCompensationRuleLookupService(); List<String> planCodes =
	 * service.getPlanCodes(param, model); this.isPlancodereq = false; if
	 * (!planCodes.isEmpty()) { planCodes.remove(""); Collections.sort(planCodes);
	 * rulesLookupPlanCode = planCodes.get(0); for (String planCode : planCodes)
	 * rulesLookupPlanCodeOptions.add(new SelectItem(planCode)); } } catch
	 * (BusinessException e) { FacesUtils.addErrorMessages(e); e.printStackTrace();
	 * }
	 * 
	 * return rulesLookupPlanCodeOptions; }
	 */
	
	  public List<SelectItem> getRulesLookupPlanCodeOptions() {
		    if (!this.isPlancodereq) {
		      this.rulesLookupPlanCodeOptions = new ArrayList<SelectItem>();
		      ServiceParam param = buildServiceParam();
		      Tob2oModel model = (Tob2oModel)getBean("tob2oModel");
		      model.setCompanyCode(getUserContext().getCompanyCode());
		      List<String> planCodes = new ArrayList<String>();
		      planCodes.add("****");
		      if (!planCodes.isEmpty()) {
		        planCodes.remove("");
		        Collections.sort(planCodes);
		        this.rulesLookupPlanCode = planCodes.get(0);
		        for (String planCode : planCodes)
		          this.rulesLookupPlanCodeOptions.add(new SelectItem(planCode)); 
		      } 
		    } else {
		      this.rulesLookupPlanCodeOptions = new ArrayList<SelectItem>();
		      ServiceParam param = buildServiceParam();
		      Tob2oModel model = (Tob2oModel)getBean("tob2oModel");
		      model.setCompanyCode(getUserContext().getCompanyCode());
		      try {
		        CompensationRuleLookupService service = getCompensationRuleLookupService();
		        List<String> planCodes = service.getPlanCodes(param, model);
		        this.isPlancodereq = false;
		        if (!planCodes.isEmpty()) {
		          planCodes.remove("");
		          Collections.sort(planCodes);
		          this.rulesLookupPlanCode = planCodes.get(0);
		          for (String planCode : planCodes)
		            this.rulesLookupPlanCodeOptions.add(new SelectItem(planCode)); 
		        } 
		      } catch (BusinessException e) {
		        FacesUtils.addErrorMessages(e);
		        e.printStackTrace();
		      } 
		    } 
		    return this.rulesLookupPlanCodeOptions;
		  }
	
	/**
	 * @return A flag indicating whether the data entered in the 
	 *         Business Rules Lookup input dialog is valid. 
	 */
	private boolean isBusinessRulesLookupDataValid()
	{
		boolean isValid = true;
		
		if (!StringUtils.hasText(rulesLookupProductCode))
		{
			isValid = false;
			String message = errorUtil.getMessage("enter_required_value");
			FacesUtils.addErrorMessage("rulesLookupProductCode", message);
		}
		
		if (!StringUtils.hasText(rulesLookupIssueState))
		{
			isValid = false;
			String message = errorUtil.getMessage("enter_required_value");
			FacesUtils.addErrorMessage("rulesLookupIssueState", message);
		}

		return isValid;
	}
	
	/**
	 * An override of the generated method is necessary to support 
	 * preservation of the panel bar panel selection. 
	 */
	@Override @SuppressWarnings("unchecked")
	public List<Tob3oModel> getOb3RulesTableModel()
	{
		//setSelectedPanel(FacesUtils.getRequestParameter("selectedPanel"));
		return super.getOb3RulesTableModel();
	}
	
	/**
	 * Retrieve business rules matching the input criteria 
	 * indicated in the Rules Lookup Input modal dialog.
	 */
	private void retrieveIndicatedBusinessRules()
	{
		// By default show OB4, and do not display 
		// the related advisory message.
		isAdvancePlanFound = true;
		
		AcrHindexModel pointInTimeAgreement = getPointInTimeAgreement();
		if (pointInTimeAgreement == null)
			clearBusinessRulesContentsDisplay();
		else
			buildBusinessRulesContentsDisplay(pointInTimeAgreement);
		
		buildRulesMessages(pointInTimeAgreement);
	}
	
	/**
	 * Empty contents of all tables used to render 
	 * Business Rules Lookup page.
	 */
	private void clearBusinessRulesContentsDisplay()
	{
		ob2Rules = new ArrayList<Tob2oModel>();
		ob3Rules = new ArrayList<Tob3oModel>();
		ob4Rules = new ArrayList<Tob4oModel>();
		ob5Rules = new ArrayList<Tob5oModel>();
		obaRules = new ArrayList<TobaoModel>();
		obcRules = new ArrayList<TobcoModel>();
		obeRules = new ArrayList<TobeoModel>();
		obvRules = new ArrayList<TobvrModel>();
		rateOverrides = new ArrayList<Acrs1Model>();
// SHK
		displayHierarchy = new ArrayList<AcrHindexModel>();
// SHK
	}
	
	/**
	 * Build contents of all tables used to render 
	 * Business Rules Lookup page.
	 */
	private void buildBusinessRulesContentsDisplay(AcrHindexModel pointInTimeAgreement)
	{
		ServiceParam param = buildServiceParam();
		CompensationRuleLookupService service = getCompensationRuleLookupService();
		
		ob2Rules = lookupOb2Rules(pointInTimeAgreement, param, service);
		ob4Rules = lookupOb4Rules(pointInTimeAgreement, param, service);
		ob5Rules = lookupOb5Rules(pointInTimeAgreement, param, service);
		obaRules = lookupObaRules(pointInTimeAgreement, param, service);
		obcRules = lookupObcRules(pointInTimeAgreement, param, service);
		obeRules = lookupObeRules(pointInTimeAgreement, param, service);
		obvRules = lookupObvRules(pointInTimeAgreement, param, service);
		rateOverrides = lookupRateOverrides(pointInTimeAgreement, param, service);
	
		Collection<String> ob3Subsets = buildOb3Subsets(); 
		ob3Rules = lookupOb3Rules(pointInTimeAgreement, param, service, ob3Subsets);
	}
	
	/**
	 * For Business Rule Lookup page purposes, the agreement selected
	 * in the index table is not necessarily valid source of key data.
	 * That's because the user has capability to display business rules 
	 * for an arbitrary effective date, even one that corresponds to 
	 * time before the agreement selected in the index has become active,
	 * or after it was terminated.
	 * 
	 * @return An agreement matching company code, producer, and profile
	 *         in the selected agreement, but whose termination date
	 *         reflects the effective date used for Business Rules Lookup.
	 */
	private AcrHindexModel getPointInTimeAgreement()
	{
		// Determine the selected agreement's profile.
		AcrHindexModel selectedRow = getAcrHindexModelSelectedObject();
		String selectedProfile = selectedRow.getAgentProfile();
		
		// Build a list of agreements with the matching 
		// producer id and profile.
		List<AcrHindexModel> matchingAgreements = new ArrayList<AcrHindexModel>();
		
		for (int i = 0;  i < acrHindexModel.size(); i++){
			AcrHindexModel acrArea = (AcrHindexModel)acrHindexModel.get(i);
			if (acrArea.getAgentProfile().equals(selectedProfile) 
			&& !acrArea.getEffectiveDte().after(rulesLookupEffDate))
				matchingAgreements.add(acrArea);
		}
			
		
		// Sort the list of matching agreements by 
		// descending termination date. 
    	PropertyComparator.sort(matchingAgreements, new MutableSortDefinition("terminationDate", true, true));

    	// Return first agreement, whose termination date 
    	// is greater than the specified effective date. 
		for (int i = 0, n = matchingAgreements.size(); i < n; i++)
		{
			AcrHindexModel matchingAgreement = matchingAgreements.get(i); 
			if (matchingAgreement.getTerminationDte().after(rulesLookupEffDate))
				return matchingAgreement;
		}
				
		return null;
	}
	
	/**
	 * @return Value of <em>Commission Option</em> translated to value taking a
	 *         possible blank selection into consideration.
	 */
	private String getCommissionOptionSelection()
	{
		if (StringUtils.hasText(rulesLookupCommOption))
			return rulesLookupCommOption;
		else
			return "****";
	}

	/**
	 * @return Value of <em>Role</em> translated to value taking a possible
	 *         blank selection into consideration.
	 */
	private String getRoleSelection()
	{
		if (StringUtils.hasText(rulesLookupRole))
			return rulesLookupRole;
		else
			return "**";
	}

	/**
	 * @return A list of business rules in the table TOB2O, 
	 *         matching user input in Rules Lookup Input 
	 *         modal dialog. 
	 */
	private List<Tob2oModel> lookupOb2Rules(AcrHindexModel acr, ServiceParam param, CompensationRuleLookupService service)
	{
		Tob2oModel input = (Tob2oModel) getBean("tob2oModel"); 
		List<Tob2oModel> results = null;
		
		input.setCompanyCode(acr.getCompanyCode());
		
		if (rulesLookupProductCode.length() > 0)
			input.setVariationCode1(rulesLookupProductCode.substring(0, 1));
		if (rulesLookupProductCode.length() > 1)
			input.setVariationCode2(rulesLookupProductCode.substring(1));
		
		input.setBaseCovPlanCd(rulesLookupPlanCode);
		input.setContractType(acr.getContractTypeCode());
		input.setLevelIndicator(new Integer(acr.getHierarchyLevel().intValue()));
		input.setCommOption(getCommissionOptionSelection());
		input.setAgentRoleCode(getRoleSelection());
		input.setIssueState(rulesLookupIssueState);
		input.setEffectiveDate(rulesLookupEffDate);
		input.setUserArea("");
		
		try
		{
			results = service.lookupOb2Rules(param, input);
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		
		if (results == null)
			return new ArrayList<Tob2oModel>();
		else
			return results;
	}
	
	/**
	 * @return A list of business rules in the table TOB3O, 
	 *         matching user input in Rules Lookup Input 
	 *         modal dialog.
	 */
	private List<Tob3oModel> lookupOb3Rules(AcrHindexModel acr, ServiceParam param, CompensationRuleLookupService service, Collection<String> ob3Subsets)
	{
		Tob3oModel input = (Tob3oModel) getBean("tob3oModel"); 
		List<Tob3oModel> results = null;
		
		input.setCompanyCode(acr.getCompanyCode());
		input.setEffectiveDate(rulesLookupEffDate);
		input.getTableSubsetList().addAll(ob3Subsets);
		
		try
		{
			results = service.lookupOb3Rules(param, input);
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		
		if (results == null)
			return new ArrayList<Tob3oModel>();
		else
			return results;
	}
	
	/**
	 * @return A list of business rules in the table TOB4O, 
	 *         matching user input in Rules Lookup Input 
	 *         modal dialog. 
	 */
	private List<Tob4oModel> lookupOb4Rules(AcrHindexModel acr, ServiceParam param, CompensationRuleLookupService service)
	{
		Tob4oModel input = (Tob4oModel) getBean("tob4oModel"); 
		List<Tob4oModel> results = null;
		
		input.setCompanyCode(acr.getCompanyCode());
		
		if (rulesLookupProductCode.length() > 0)
			input.setVariationCode1(rulesLookupProductCode.substring(0, 1));
		if (rulesLookupProductCode.length() > 1)
			input.setVariationCode2(rulesLookupProductCode.substring(1));
		
		input.setAdvPlanCode(acr.getAdvancePlanCode());
		input.setEffectiveDate(rulesLookupEffDate);
		input.setCovPlanCode(rulesLookupPlanCode);
		input.setLevelCode(new Integer(acr.getHierarchyLevel().intValue()));
		input.setAgentRoleCode(getRoleSelection());
		input.setUserArea("");
		
		try
		{
			results = service.lookupOb4Rules(param, input);
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		
		if (results == null)
			return new ArrayList<Tob4oModel>();
		else
			return results;
	}
	
	/**
	 * @return A list of business rules in the table TOB5O, 
	 *         matching user input in Rules Lookup Input 
	 *         modal dialog. 
	 */
	private List<Tob5oModel> lookupOb5Rules(AcrHindexModel acr, ServiceParam param, CompensationRuleLookupService service)
	{
		Tob5oModel input = (Tob5oModel) getBean("tob5oModel"); 
		List<Tob5oModel> results = null;
		
		input.setCompanyCode(acr.getCompanyCode());
		
		if (rulesLookupProductCode.length() > 0)
			input.setVariationCode1(rulesLookupProductCode.substring(0, 1));
		if (rulesLookupProductCode.length() > 1)
			input.setVariationCode2(rulesLookupProductCode.substring(1));
		
		input.setBaseCovPlanCd(rulesLookupPlanCode);
		input.setContractType(acr.getContractTypeCode());
		input.setLevelIndicator(new Integer(acr.getHierarchyLevel().intValue()));
		input.setEffectiveDate(rulesLookupEffDate);
		input.setUserArea("");
		
		try
		{
			results = service.lookupOb5Rules(param, input);
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		
		if (results == null)
			return new ArrayList<Tob5oModel>();
		else
			return results;
	}
	
	/**
	 * @return A list of business rules in the table TOBAO, 
	 *         matching user input in Rules Lookup Input 
	 *         modal dialog. 
	 */
	private List<TobaoModel> lookupObaRules(AcrHindexModel acr, ServiceParam param, CompensationRuleLookupService service)
	{
		TobaoModel input = (TobaoModel) getBean("tobaoModel"); 
		List<TobaoModel> results = null;
		
		input.setCompanyCode(acr.getCompanyCode());
		
		if (rulesLookupProductCode.length() > 0)
			input.setVariationCode1(rulesLookupProductCode.substring(0, 1));
		if (rulesLookupProductCode.length() > 1)
			input.setVariationCode2(rulesLookupProductCode.substring(1));
		
		input.setBasePlanCode(rulesLookupPlanCode);
		input.setEffectiveDate(rulesLookupEffDate);
		input.setUserArea("");
		
		try
		{
			results = service.lookupObaRules(param, input);
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		
		if (results == null)
			return new ArrayList<TobaoModel>();
		else
			return results;
	}
	
	/**
	 * @return A list of business rules in the table TOBCO, 
	 *         matching user input in Rules Lookup Input 
	 *         modal dialog. 
	 */
	private List<TobcoModel> lookupObcRules(AcrHindexModel acr, ServiceParam param, CompensationRuleLookupService service)
	{
		TobcoModel input = (TobcoModel) getBean("tobcoModel"); 
		List<TobcoModel> results = null;
		
		input.setCompanyCode(acr.getCompanyCode());
		
		if (rulesLookupProductCode.length() > 0)
			input.setVariationCode1(rulesLookupProductCode.substring(0, 1));
		if (rulesLookupProductCode.length() > 1)
			input.setVariationCode2(rulesLookupProductCode.substring(1));
		
		input.setBaseCovPlanCd(rulesLookupPlanCode);
		input.setContractType(acr.getContractTypeCode());
		input.setLevelIndicator(new Integer(acr.getHierarchyLevel().intValue()));
		input.setCommOption(getCommissionOptionSelection());
		input.setAgentRoleCode(getRoleSelection());
		input.setIssueState(rulesLookupIssueState);
		input.setEffectiveDate(rulesLookupEffDate);
		input.setUserArea("");
		
		try
		{
			results = service.lookupObcRules(param, input);
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		
		if (results == null)
			return new ArrayList<TobcoModel>();
		else
			return results;
	}
	
	/**
	 * @return A list of business rules in the table TOBEO, 
	 *         matching user input in Rules Lookup Input 
	 *         modal dialog. 
	 */
	private List<TobeoModel> lookupObeRules(AcrHindexModel acr, ServiceParam param, CompensationRuleLookupService service)
	{
		TobeoModel input = (TobeoModel) getBean("tobeoModel"); 
		List<TobeoModel> results = null;
		
		input.setCompanyCode(acr.getCompanyCode());
		
		if (rulesLookupProductCode.length() > 0)
			input.setVariationCode1(rulesLookupProductCode.substring(0, 1));
		if (rulesLookupProductCode.length() > 1)
			input.setVariationCode2(rulesLookupProductCode.substring(1));

		input.setCovPlanCode(rulesLookupPlanCode);
		input.setEffectiveDate(rulesLookupEffDate);
		input.setCommOption(getCommissionOptionSelection());
		input.setUserArea("");
		
		try
		{
			results = service.lookupObeRules(param, input);
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		
		if (results == null)
			return new ArrayList<TobeoModel>();
		else
			return results;
	}
	
	/**
	 * @return A list of business rules in the table TOBVR, 
	 *         matching user input in Rules Lookup Input 
	 *         modal dialog. 
	 */
	private List<TobvrModel> lookupObvRules(AcrHindexModel acr, ServiceParam param, CompensationRuleLookupService service)
	{
		TobvrModel input = (TobvrModel) getBean("tobvrModel"); 
		List<TobvrModel> results = null;
		
		input.setCompanyCode(acr.getCompanyCode());
		
		if (rulesLookupProductCode.length() > 0)
			input.setVariationCode1(rulesLookupProductCode.substring(0, 1));
		if (rulesLookupProductCode.length() > 1)
			input.setVariationCode2(rulesLookupProductCode.substring(1));

		input.setPlanCode(rulesLookupPlanCode);
		input.setContractType(acr.getContractTypeCode());
		
		DecimalFormat formatter = new DecimalFormat("00");
		input.setLevel(formatter.format(acr.getHierarchyLevel().intValue()));
		
		input.setRole(getRoleSelection());
		input.setEffectiveDate(rulesLookupEffDate);
		input.setUserArea("");
		
		try
		{
			results = service.lookupObvRules(param, input);
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		
		if (results == null)
			return new ArrayList<TobvrModel>();
		else
			return results;
	}

	/**
	 * Use the available contents of tables OB2, OBC, and ACRS1 
	 * to construct a collection of applicable table subsets,
	 * which will be used to access table OB3.
	 */
	@SuppressWarnings("unchecked")
	private Collection<String> buildOb3Subsets()
	{
		Set<String> ob3Subsets = new HashSet<String>();
		
		for (Tob2oModel ob2Rule : (List<Tob2oModel>) ob2Rules)
		{
			ob3Subsets.add(ob2Rule.getCommRateTbl1());
			ob3Subsets.add(ob2Rule.getCommRateTbl2());
			ob3Subsets.add(ob2Rule.getCommRateTbl3());
			ob3Subsets.add(ob2Rule.getExpAllowTbl());
		}
		
		for (TobcoModel obcRule : (List<TobcoModel>) obcRules)
		{
			ob3Subsets.add(obcRule.getCommRateTbl1());
			ob3Subsets.add(obcRule.getCommRateTbl2());
			ob3Subsets.add(obcRule.getCommRateTbl3());
		}
		
		for (Acrs1Model rateOverride : (List<Acrs1Model>) rateOverrides)
			ob3Subsets.add(rateOverride.getTblEntOride());
		
		ob3Subsets.remove("");
		return ob3Subsets;
	}
	
	/**
	 * @return A list of Table Overrides from ACRS1, matching 
	 *         the currently selected agreement and effective Date.
	 */
	private List<Acrs1Model> lookupRateOverrides(AcrHindexModel acr, ServiceParam param, CompensationRuleLookupService service)
	{
		Acrs1Model input = (Acrs1Model) getBean("acrs1Model"); 
		List<Acrs1Model> results = null;
		
		input.setCompanyCode(acr.getCompanyCode());
		input.setAgentId(acr.getAgentId());
		input.setAgentProfile(acr.getAgentProfile());
		
		Date termDate = acr.getTerminationDte();
//		String stringTermDate = DateHelper.toFormattedNumericString9s(termDate);
//		input.setTerminationDte(Integer.valueOf(stringTermDate));
		input.setTerminationDte(termDate);
		
		input.setCoveragePlanCode(rulesLookupPlanCode);
		input.setProductCode(rulesLookupProductCode);
		
		try
		{
			results = service.lookupCommissionRateOverrides(param, input);
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}
		
		if (results == null)
			return new ArrayList<Acrs1Model>();
		else
			return results;
	}
	
	/**
	 * Build customized messages for the applicable rules table display.
	 */
	private void buildRulesMessages(AcrHindexModel acr)
	{
		ob2RulesMessage = null;
		
		@SuppressWarnings("unchecked") 
		List<Tob2oModel> ob2BusinessRules = (List<Tob2oModel>) ob2Rules;
		for (Tob2oModel ob2Rule : ob2BusinessRules)
		{
			if (!ob2Rule.getCommCalcRule().equals("A"))
			{
				ob2RulesMessage = errorUtil.getMessage("residual_rates_found");
				break;
			}
		}
		
		ob3RulesMessage = null;
		if (rateOverrides != null)
		{
			@SuppressWarnings("unchecked")
			List<Acrs1Model> overrides = (List<Acrs1Model>) rateOverrides;
			for (Acrs1Model override : overrides)
			{
				String overrideProduct = override.getProductCode().trim();
				String overridePlan = override.getCoveragePlanCode().trim();
				
				if (rulesLookupProductCode.trim().equalsIgnoreCase(overrideProduct)
				 && rulesLookupPlanCode.trim().equalsIgnoreCase(overridePlan))
				 {
						ob3RulesMessage = errorUtil.getMessage("overrides_exist");
						break;
				 }
			}
		}
		
		ob4RulesMessage = null;
		if (acr != null && !StringUtils.hasText(acr.getAdvancePlanCode()))
		{
			isAdvancePlanFound = false;
			ob4RulesMessage = errorUtil.getMessage("no_advance_plan");
		}
	}
	
	/**
	 * @return A flag indicating whether Advance Plan information is found
	 *         in the currently selected agreement.
	 */
	public boolean isAdvancePlanFound()
	{
		return isAdvancePlanFound;
	}
	
	/**
	 * @return An instance of <code>CompensationRuleLookupService</code>.
	 */
	private CompensationRuleLookupService getCompensationRuleLookupService()
	{
		CompensationRuleLookupService service = (CompensationRuleLookupService) getService("compensationRuleLookupService");
		return service;
	}
	
	/**
	 * @return A flag indicating whether there is a message 
	 *         associated with table TOB2O. 
	 */
	public boolean isOb2RulesTableMessageFound()
	{
		return StringUtils.hasText(ob2RulesMessage);
	}
	
	/**
	 * @return A flag indicating whether there is a message 
	 *         associated with table TOB3O. 
	 */
	public boolean isOb3RulesTableMessageFound()
	{
		return StringUtils.hasText(ob3RulesMessage);
	}

	/**
	 * @return A flag indicating whether there is a message 
	 *         associated with table TOB4O. 
	 */
	public boolean isOb4RulesTableMessageFound()
	{
		return StringUtils.hasText(ob4RulesMessage);
	}

	/**
	 * Make sure that the <em>Submit</em> button is enabled 
	 * only when applicable.  Keep it disabled when 
	 * <em>Compensation Rules Lookup</em> page is displayed. 
	 * 
	 * @return A flag indicating whether the <em>Submit</em> 
	 *         button should be enabled.
	 */
	@Override
	public boolean isSubmitRendered() 
	{	
		if (isRulesLookupPageVisible)
			return false;
		else
			return super.isSubmitRendered(); 
	}
	
	/**
	 * Make sure that the <em>Delete</em> button is enabled 
	 * only when applicable.  Keep it disabled when 
	 * <em>Compensation Rules Lookup</em> page is displayed.
	 *  
	 * @return A flag indicating whether the <em>Delete</em> 
	 *         button should be enabled.
	 */
	@Override
	public boolean isDeleteRendered() 
	{	
		if (isRulesLookupPageVisible)
			return false;
		else
			return super.isDeleteRendered(); 
	}

	/**
	 * Use the navigation mechanism to change display from 
	 * Business Rules Lookup page back to the Agreements Inquiry.
	 * 
	 * @return A String literal  used for JSF navigation.
	 */
	public String returnFromBusinessRuleLookup()
	{
		isRulesLookupPageVisible = false;
		return "AGREEMENTS";
	}
	
	public String validateUpline()
	{
		String str;
		if(getAcrHindexModelSelectedObject() == null)
		{
			FacesUtils.addErrorMessage("no_row_sel");
			return "failure";
		}
		else
		{
			ServiceParam param = buildServiceParam();
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			HierValidation hierValidation = (HierValidation)getBean("hierValidation");
			try 
			{
				inquiryRequest.init(getUserContext());
				inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(getAcrHindexModelSelectedObject().getAgentId(),10));
				inquiryRequest.setAgentProfile(getAcrHindexModelSelectedObject().getAgentProfile());
				inquiryRequest.setEffectiveDate(getAcrHindexModelSelectedObject().getEffectiveDte());
				hierValidation = (HierValidation)getAgreementInquiryMaintenanceService().uplineValidation(param, inquiryRequest);
				if(hierValidation.getHierValidationChErrorMsgArea().size()>0)
				{
					for(int i = 0; i<hierValidation.getHierValidationChErrorMsgArea().size();i++)
					{
						if(hierValidation.getHierValidationChErrorMsgArea().get(i).getChErrorMsgTxt().contains("WJ06"))
						{
							String countyCode = hierValidation.getHierValidationChErrorMsgArea().get(i).getChErrorMsgTxt().substring(hierValidation.getHierValidationChErrorMsgArea().get(i).getChErrorMsgTxt().length()-2, hierValidation.getHierValidationChErrorMsgArea().get(i).getChErrorMsgTxt().length());
							str = hierValidation.getHierValidationChErrorMsgArea().get(i).getChErrorMsgTxt().substring(0, hierValidation.getHierValidationChErrorMsgArea().get(i).getChErrorMsgTxt().length()-2);
							Map<String, String> keys = AllowableValuesHelper.createKeys(getUserContext(), false);
							// get the RulesManagerImpl from the Current Context
							IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
							Map<String, String> coreAndDisplayDomain = rulesManager.getCoreAndDisplayValues("IssueCounty", keys);
							
							Iterator j = coreAndDisplayDomain.entrySet().iterator();
							while(j.hasNext())
							{
								Map.Entry<String, String> me = (Map.Entry) j.next();
								if(me.getKey().toString().equalsIgnoreCase(countyCode))
								{
									//setChangeType(me.getKey().toString());
									str = str.concat(me.getValue().toString());
								}
								
							}
							FacesUtils.addErrorMessage(str);
						}
						else
						{
							FacesUtils.addErrorMessage(hierValidation.getHierValidationChErrorMsgArea().get(i).getChErrorMsgTxt());
						}
					}
					
				}
				else
				{
					FacesUtils.addErrorMessage("Validation Successful");
				}
				
				setOperation("VALIDATE");
				return "validation";
			} catch (BusinessObjectException e) {
				e.printStackTrace();
			} catch (ServiceManagerException e) {
				e.printStackTrace();
			} catch (BusinessException e) {
				e.printStackTrace();
			}
		}
		return "success";
	}
	
	public String processEvent()
	{
		setOperation("UPDATE");
		return "AGREEMENTS";
	}
// SHK
	public String returnFromDisplayHierarchy() {
		displayHierarchy = new ArrayList<AcrHindexModel>();
		isDisplayHierarchyPageVisible = false;
		setDisplayHierarchyEffectiveDate(null);
		return "AGREEMENTS";
	}
	public String submit() {
		return displayHierarchy();
	}
	private void getAgentName(AcrHindexModel row) {
		AprModel request = (AprModel) getBean("aprModel");
		request.setCompanyCode(getUserContext().getCompanyCode());
		request.setAgentId(row.getAgentId());
		try {
			AprModel aprModel = ((DetailedSearchService) getService("detailedSearchService")).inquireAPRByCompanyCodeAgentId(request, getUserContext());
			if (aprModel == null) {
				row.setAgentName("agent not found");
			} else {
				if (aprModel.getPayNameCode().equalsIgnoreCase("C")) {
					row.setAgentName(aprModel.getCorporateName());
				} else {
					row.setAgentName(aprModel.getFirstName() + " " + aprModel.getLastName());
				}
			}
		}
		catch (DataAccessException e) {
			row.setAgentName("error finding agent");
		}
	}
// SHK
}
