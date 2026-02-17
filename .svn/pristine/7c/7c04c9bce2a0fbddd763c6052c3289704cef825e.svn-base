package com.csc.fsg.life.webapp.pplus.template;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

import javax.faces.model.SelectItem;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.dao.exceptions.BusinessObjectException;
import com.csc.fsg.life.pplus.arch.bo.CgrpModel;
import com.csc.fsg.life.pplus.arch.bo.DistModel;
import com.csc.fsg.life.pplus.arch.bo.Dists1Model;
import com.csc.fsg.life.pplus.arch.bo.PrhiModel;
import com.csc.fsg.life.pplus.arch.service.CompensationElementTableIndexService;
import com.csc.fsg.life.pplus.arch.service.ProducerDistributionTableIndexService;
import com.csc.fsg.life.pplus.arch.service.ProductHierarchyIndexService;
import com.csc.fsg.life.pplus.biz.audit.AuditManager;
import com.csc.fsg.life.pplus.biz.audit.PPlusBaseBusinessObject;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;
import com.ibatis.common.jdbc.exception.NestedSQLException;

public class TemplateDistributionIndexCustomBackingBean extends
		TemplateDistributionIndexBackingBean {

	private String agentId;
	Dists1Model dists1 ;

	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public TemplateDistributionIndexCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.template.TemplateDistributionIndexCustom");
	}
	public void init() throws BusinessException {

		if (!isInitialized()) {
			super.init();
			setPage("TemplateDistributionIndex");
		}

		AgentTemplate agentTemplate = ((PPlusUserContext) getUserContext()).getCurrentAgentTemplate();

		if (getPage().equalsIgnoreCase("TemplateDistributionIndex")) {

			agentId = agentTemplate.getAgentId();

			dists1 = (Dists1Model)getBean("dists1Model");
			dists1.setCompanyCode(getUserContext().getCompanyCode());
			dists1.setAgentId(agentId);

			try{
				dists1Model = ((ProducerDistributionTableIndexService)getService("producerDistributionTableIndexService")).selectListFromDISTS1(getUserContext(), dists1);
				}catch (DataAccessException e) {
					String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
					FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				}catch(Exception e){
					e.printStackTrace();
				}
			setDists1ModelSelectedRows("");

		} else if (getPage().equalsIgnoreCase("TemplateDistributionDetail")) {
			if (getDists1ModelSelectedObject() == null) { // ADD
				setDetailMode("ADD");
			} else {
				copyDists1Model(getDists1ModelSelectedObject(),dists1);
				
				setCompElemntOrGrp(dists1.getCompElemntOrGrp());
				setProductOrGroup(dists1.getProductOrGroup());
				setDetailMode("UPDATE");

				setPercentSplit(Double.valueOf(String.valueOf(dists1
						.getPercentSplit())));
				setCompStartDte(dists1.getCompStartDte());
				setCompEndDte(dists1.getCompEndDte());
				setCredtAgtAcctId(dists1.getCredtAgtAcctId());
				setLastChangeDte(dists1.getLastChangeDte());
				setLastChgOperator(dists1.getLastChgOperator());
				setCredtPyeeAgtId(dists1.getCredtPyeeAgtId().trim());
			}
		}
	}

	private void copyDistModel(DistModel distModel, DistModel model) {
		model.setAgentId(distModel.getAgentId()) ;
		model.setAuthorInd(distModel.getAuthorInd());
		model.setAuthorOperator(distModel.getAuthorOperator());
		model.setCompanyCode(distModel.getCompanyCode());
		model.setCreateDte(distModel.getCreateDte());
		model.setDistTableId(distModel.getDistTableId());
		model.setLastChangeDte(distModel.getLastChangeDte());
		model.setLastChgOperator(distModel.getLastChgOperator());
		model.setSerialKeyNo(distModel.getSerialKeyNo());
		model.setTemplateId(distModel.getTemplateId());
		model.setTemplateName(distModel.getTemplateName());
		model.setTerminationDte(distModel.getTerminationDte());
		model.setTimeStamp(distModel.getTimeStamp());
		model.setValidationDte(distModel.getValidationDte());
		model.setUserContext(getUserContext());
		model.setUserContext(getUserContext());
		fixupSelectColumns(model);
	}

	private void copyDists1Model(Dists1Model dists1ModelSelectedObject,
			Dists1Model model) {
		model.setAgentId(dists1ModelSelectedObject.getAgentId());
		model.setCompanyCode(dists1ModelSelectedObject.getCompanyCode());
		model.setCompElemntOrGrp(dists1ModelSelectedObject.getCompElemntOrGrp());
		model.setCompStartDte(dists1ModelSelectedObject.getCompStartDte());
		model.setCompEndDte(dists1ModelSelectedObject.getCompEndDte());
		model.setCredtAgtAcctId(dists1ModelSelectedObject.getCredtAgtAcctId());
		model.setCredtPyeeAgtId(dists1ModelSelectedObject.getCredtPyeeAgtId());
		model.setDebitAgtAcctId(dists1ModelSelectedObject.getDebitAgtAcctId());
		model.setDebitPyeeAgtId(dists1ModelSelectedObject.getDebitPyeeAgtId());
		model.setDistTableId(dists1ModelSelectedObject.getDistTableId());
		model.setLastChangeDte(dists1ModelSelectedObject.getLastChangeDte());
		model.setLastChgOperator(dists1ModelSelectedObject.getLastChgOperator());
		model.setPercentSplit(dists1ModelSelectedObject.getPercentSplit());
		model.setProductOrGroup(dists1ModelSelectedObject.getProductOrGroup());
		model.setSerialKeyNo(dists1ModelSelectedObject.getSerialKeyNo());
		model.setSerialKeyNoChld(dists1ModelSelectedObject.getSerialKeyNoChld());
		model.setTemplateInd(dists1ModelSelectedObject.getTemplateInd());
		model.setTerminationDte(dists1ModelSelectedObject.getTerminationDte());
		model.setTimeStamp(dists1ModelSelectedObject.getTimeStamp());
		model.setUserContext(getUserContext());
		fixupSelectColumns(model);
	}

	public String processMaintain() {
		setPage("TemplateDistributionDetail");
		return "TEMP_DIST_DET";
	}

	private void resetMain() {
		setDists1ModelSelectedRows("");
		dists1 = (Dists1Model)getBean("dists1Model");
		setCompElemntOrGrp("");
		setProductOrGroup("");
		setPercentSplit(null);
		setCompStartDte(null);
		setCompEndDte(null);
		setCredtPyeeAgtId("");
		setCredtAgtAcctId("");
		setLastChangeDte(null);
		setLastChgOperator("");
	}

	public String processAdd() {
		setPage("TemplateDistributionDetail");
		return "TEMP_DIST_DET";
	}

	public String processBackToIndex() throws BusinessException {
		setPage("TemplateDistributionIndex");
		resetMain();
		return "TEMP_DIST_IND";
	}

	public String processSubmit() throws BusinessObjectException {
		if (!validate())
			return "TEMP_DIST_DET";
		boolean processed = false;
		if (getDetailMode().equalsIgnoreCase("ADD"))
			processed = processMainAdd();
		else if (getDetailMode().equalsIgnoreCase("UPDATE"))
			processed = processUpdate();
		if(!processed)
			return "TEMP_DIST_DET";
		
		resetMain();
		FacesUtils.resetManagedBean("TemplateDistributionIndexBackingBean");
		
		return "TEMP_DIST_IND";
	}

	private boolean processUpdate() {
		try{
			DistModel distModel = (DistModel)getBean("distModel");
			DistModel distModelPrev = (DistModel)getBean("distModel");
			Dists1Model dists1Prev= (Dists1Model)getBean("dists1Model");
			distModel.setCompanyCode(getUserContext().getCompanyCode());
			distModel.setAgentId(agentId);
			distModel.setDistTableId("999");
			distModel.setSerialKeyNo(dists1.getSerialKeyNo());
			List<DistModel> distList = ((ProducerDistributionTableIndexService)getService("producerDistributionTableIndexService")).selectListFromDIST(getUserContext(), distModel);
			
			if (distList.size() > 0)
				distModel = distList.get(0);
			else{
				FacesUtils.addErrorMessage(errorUtil.getMessage("record_not_found"));
				return false;
			}
			copyDistModel(distModel, distModelPrev);

			distModel.setAuthorOperator(getUserContext().getUserId());
			distModel.setLastChgOperator(getUserContext().getUserId());
			distModel.setLastChangeDte(new java.sql.Date(System.currentTimeMillis()));
			
			((ProducerDistributionTableIndexService)getService("producerDistributionTableIndexService")).updateDIST(getUserContext(), distModel);
			
			distModel.setUserContext(getUserContext());
			
			AuditManager.audit("ORIGINAL", (PPlusBaseBusinessObject)distModelPrev);
			AuditManager.audit("UPDATE", (PPlusBaseBusinessObject)distModel);
			
			copyDists1Model(dists1, dists1Prev);
			
			dists1.setLastChgOperator(getUserContext().getUserId());
			dists1.setLastChangeDte(new java.sql.Date(System.currentTimeMillis()));
			dists1.setPercentSplit(getPercentSplit().intValue());

			if (getCompStartDte() == null) {
				java.util.Date startDate = DateHelper.parseDate("01/01/2000");
				dists1.setCompStartDte(new java.sql.Date(startDate.getTime()));
			}
			else
				dists1.setCompStartDte(getCompStartDte());
			
			if (getCompEndDte() == null) {
				java.util.Date endDate = DateHelper.parseDate("12/31/9999");
				dists1.setCompEndDte(new java.sql.Date(endDate.getTime()));
			}
			else
				dists1.setCompEndDte(getCompEndDte());
			
			dists1.setCredtPyeeAgtId(getCredtPyeeAgtId());		
			dists1.setCredtAgtAcctId(getCredtAgtAcctId());

			if (dists1.getDebitPyeeAgtId() == null || dists1.getDebitPyeeAgtId().trim().length() == 0)
				dists1.setDebitPyeeAgtId("");
			if (dists1.getDebitAgtAcctId() == null || dists1.getDebitAgtAcctId().trim().length() == 0)
				dists1.setDebitAgtAcctId("");
			
			dists1.setCompElemntOrGrp(getCompElemntOrGrp());
			dists1.setProductOrGroup(getProductOrGroup());
			
			((ProducerDistributionTableIndexService)getService("producerDistributionTableIndexService")).updateDISTS1(getUserContext(), dists1);
			
			dists1.setUserContext(getUserContext());
			
			AuditManager.audit("ORIGINAL", (PPlusBaseBusinessObject)dists1Prev);
			AuditManager.audit("UPDATE", (PPlusBaseBusinessObject)dists1);
			
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		}catch (DataAccessException e) {
			String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			return false;
		}catch(Exception e){
			e.printStackTrace();
			return false;
		}
		return true;
	}

	private boolean processMainAdd() {
		try{
			DistModel distModel = (DistModel)getBean("distModel");
			DistModel distModelPrev = (DistModel)getBean("distModel");
			distModel.setCompanyCode(dists1.getCompanyCode());
			distModel.setAgentId(dists1.getAgentId());
			distModel.setDistTableId("999");
			distModel.setSerialKeyNo(Integer.valueOf("1"));
			String distModelProcess = "ADD";
			List<DistModel> distList = ((ProducerDistributionTableIndexService)getService("producerDistributionTableIndexService")).selectListFromDIST(getUserContext(), distModel);
			if (!distList.isEmpty()) {
				distModel = distList.get(0);
				distModelProcess = "UPDATE";
				copyDistModel(distModel, distModelPrev);
			}
			distModel.setTemplateId("");
			distModel.setTemplateName("");
			distModel.setTemplateInd("Y");
			distModel.setTerminationDte(new java.sql.Date(System
					.currentTimeMillis()));
			distModel.setCreateDte(new java.sql.Date(System.currentTimeMillis()));
			distModel.setAuthorInd("");
			distModel.setAuthorOperator(getUserContext().getUserId());
			distModel.setValidationDte(new java.sql.Date(System.currentTimeMillis()));
			distModel.setLastChgOperator(getUserContext().getUserId());
			distModel.setLastChangeDte(new java.sql.Date(System.currentTimeMillis()));
			if (distModelProcess.equals("ADD")){
				((ProducerDistributionTableIndexService)getService("producerDistributionTableIndexService")).insertDIST(getUserContext(), distModel);
				distModel.setUserContext(getUserContext());
				AuditManager.audit("INSERT", (PPlusBaseBusinessObject)distModel);
			}
			else{
				((ProducerDistributionTableIndexService)getService("producerDistributionTableIndexService")).updateDIST(getUserContext(),distModel);
				distModel.setUserContext(getUserContext());
				
				AuditManager.audit("ORIGINAL", (PPlusBaseBusinessObject)distModelPrev);
				AuditManager.audit("UPDATE", (PPlusBaseBusinessObject)distModel);
			}
			dists1.setDistTableId("999");
			dists1.setSerialKeyNo(distModel.getSerialKeyNo());
			dists1.setSerialKeyNoChld(getDISTS1MaxSerialKeyNoChld());
			dists1.setTerminationDte(distModel.getTerminationDte());
			dists1.setTemplateInd("Y");
			dists1.setLastChgOperator(getUserContext().getUserId());
			dists1.setLastChangeDte(new java.sql.Date(System.currentTimeMillis()));
			dists1.setPercentSplit(getPercentSplit().intValue());
			
			if (getCompStartDte() == null) {
				java.util.Date startDate = DateHelper.parseDate("01/01/2000");
				dists1.setCompStartDte(new java.sql.Date(startDate.getTime()));
			}
			else
				dists1.setCompStartDte(getCompStartDte());
			
			if (getCompEndDte() == null) {
				java.util.Date endDate = DateHelper.parseDate("12/31/9999");
				dists1.setCompEndDte(new java.sql.Date(endDate.getTime()));
			}
			else
				dists1.setCompEndDte(getCompEndDte());
			
			dists1.setCredtPyeeAgtId(getCredtPyeeAgtId());
			dists1.setCredtAgtAcctId(getCredtAgtAcctId());
			if (dists1.getDebitPyeeAgtId() == null || dists1.getDebitPyeeAgtId().trim().length() == 0)
				dists1.setDebitPyeeAgtId("");
			if (dists1.getDebitAgtAcctId() == null || dists1.getDebitAgtAcctId().trim().length() == 0)
				dists1.setDebitAgtAcctId("");
			
			dists1.setCompElemntOrGrp(getCompElemntOrGrp());
			dists1.setProductOrGroup(getProductOrGroup());
			
			((ProducerDistributionTableIndexService)getService("producerDistributionTableIndexService")).insertDISTS1(getUserContext(), dists1);
			dists1.setTimeStamp(null);
			Dists1Model newDists1=((ProducerDistributionTableIndexService)getService("producerDistributionTableIndexService")).selectListFromDISTS1(getUserContext(), dists1).get(0);
			newDists1.setUserContext(getUserContext());
			AuditManager.audit("INSERT", (PPlusBaseBusinessObject)newDists1);
			
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		}catch (DataAccessException e) {
			String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			return false;
		}catch(Exception e){
			e.printStackTrace();
			return false;
		}
		return true;
	}

	public Integer getDISTS1MaxSerialKeyNoChld() throws DataAccessException{
		Dists1Model model = (Dists1Model)getBean("dists1Model");
		model.setCompanyCode(getUserContext().getCompanyCode());
		model.setAgentId(agentId);
		model.setDistTableId("999");
		model.setSerialKeyNo(Integer.valueOf("1"));
		
		List<Dists1Model> dists1List= ((ProducerDistributionTableIndexService)getService("producerDistributionTableIndexService")).selectListFromDISTS1(getUserContext(), model);
		
		int maxSerialKeyNoChld=Integer.valueOf("1");
		if(!dists1List.isEmpty()){
			for(int i=0;i<dists1List.size();i++){
				if(((Dists1Model)dists1List.get(i)).getSerialKeyNoChld() != null){
					int check = ((Dists1Model)dists1List.get(i)).getSerialKeyNoChld().intValue();
					if(check>maxSerialKeyNoChld){
						maxSerialKeyNoChld=check;
					}
				}
			}
			maxSerialKeyNoChld++;
		}
		
		return Integer.valueOf(String.valueOf(maxSerialKeyNoChld));
	}

	public String processDelete() throws BusinessObjectException {
		try{
			dists1 = getDists1ModelSelectedObject();
			dists1.setUserContext(getUserContext());
			
			((ProducerDistributionTableIndexService)getService("producerDistributionTableIndexService")).delete2DISTS1(getUserContext(), dists1);
			
			AuditManager.audit("DELETE", (PPlusBaseBusinessObject)dists1);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("TemplateDistributionIndexBackingBean");
		}catch (DataAccessException e) {
			String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			return "TEMP_DIST_DET";
		}catch(Exception e){
			e.printStackTrace();
			return "TEMP_DIST_DET";
		}
		return "TEMP_DIST_IND";
	}

	/**
	 * Build list of choices for compElemntOrGrp.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompElemntOrGrpOptions()
	{
		CgrpModel cgrp = (CgrpModel)getBean("cgrpModel");
		cgrp.setCompanyCode(dists1.getCompanyCode());
		List<CgrpModel> cgrpList = ((CompensationElementTableIndexService)getService("compensationElementTableIndexService")).selectListFromCGRP(getUserContext(), cgrp);
		TreeMap<String, String> compElmtOrGrp = new TreeMap<String, String>();
		if(!cgrpList.isEmpty()){
			for(int i=0;i<cgrpList.size();i++){
				cgrp = (CgrpModel) cgrpList.get(i);
				if(cgrp.getCompElement()!=null && !cgrp.getCompElement().equalsIgnoreCase("")){
					String compElmnt = cgrp.getCompElement();
					String compElmntDesc = cgrp.getCompElementDesc();
					String value = compElmnt + "-" + compElmntDesc;
					compElmtOrGrp.put(compElmnt, value);
				}
				compElmtOrGrp.put(" ", " " );
			}
		}else{
			compElmtOrGrp.put("", "");
		}
		return SelectHelper.setUpSelectItem(compElmtOrGrp);
	}
	
	/**
	 * Build list of choices for productOrGroup.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProductOrGroupOptions()
	{
		PrhiModel prhi = (PrhiModel)getBean("prhiModel");
		prhi.setCompanyCode(dists1.getCompanyCode());
		List<PrhiModel> prhiList = ((ProductHierarchyIndexService)getService("productHierarchyIndexService")).selectListFromPRHI(getUserContext(), prhi);
		List<SelectItem> pdtOrGp = new ArrayList<SelectItem>();
		SelectItem element1 = new SelectItem();
		element1.setValue(" ");
		element1.setLabel(" ");
		pdtOrGp.add(element1);
		if(!prhiList.isEmpty()){
			for(int i=0;i<prhiList.size();i++){
				prhi = (PrhiModel) prhiList.get(i);
				if(prhi.getProductOrGroup()!=null && !prhi.getProductOrGroup().equalsIgnoreCase("")){
					if(prhi.getDetailGroupInd().equalsIgnoreCase("G")){
						SelectItem element = new SelectItem();
						String productOrGroup = prhi.getProductOrGroup();
						String productOrGroupDesc= prhi.getProdOrGrpDsc();
						String value= productOrGroup + "-" + productOrGroupDesc;
						element.setValue(productOrGroup);
						element.setLabel(value);
						pdtOrGp.add(element);
					}
				}
			}
		}
		
		return pdtOrGp;
	}

	private boolean validate(){
		if(getCompEndDte()!=null && getCompStartDte()!=null)
			if (getCompEndDte().before(getCompStartDte())){
				FacesUtils.addErrorMessage("compEndDte",errorUtil.getMessage("end_dte_lt_strt_dte"));
			}
		
		if (getCompElemntOrGrp().trim().equalsIgnoreCase("")){
			FacesUtils.addErrorMessage("compElemntOrGrp",errorUtil.getMessage("no_comp_element"));
		}
		
		if (getProductOrGroup().trim().equalsIgnoreCase("")){
			FacesUtils.addErrorMessage("productOrGroup",errorUtil.getMessage("no_product_or_plan"));
		}
		
		if(FacesUtils.hasErrorMessages())
			return false ;
		else
			return true;
	}
	
	public String processCancel(){
		return "TEMP_DIST_DET";
	}
	
	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *        The object to fixup values in.
	 */
	private void fixupSelectColumns(DistModel model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
	}
 
	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *        The object to fixup values in.
	 */
	private void fixupSelectColumns(Dists1Model model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
		
		String credtAgtAcctId = model.getCredtAgtAcctId();
		if(StringUtils.hasText(credtAgtAcctId))
			model.setCredtAgtAcctId(DAOUtils.getJustifiedString(credtAgtAcctId.trim(), 6).toUpperCase());

		String debitAgtAcctId = model.getDebitAgtAcctId();
		if(StringUtils.hasText(debitAgtAcctId))
			model.setDebitAgtAcctId(DAOUtils.getJustifiedString(debitAgtAcctId.trim(), 6).toUpperCase());

		String credtPyeeAgtId = model.getCredtPyeeAgtId();
		if(StringUtils.hasText(credtPyeeAgtId))
			model.setCredtPyeeAgtId(DAOUtils.getJustifiedString(credtPyeeAgtId.trim(), 10).toUpperCase());

		String debitPyeeAgtId = model.getDebitPyeeAgtId();
		if(StringUtils.hasText(debitPyeeAgtId))
			model.setDebitPyeeAgtId(DAOUtils.getJustifiedString(debitPyeeAgtId.trim(), 6).toUpperCase());
	}
}