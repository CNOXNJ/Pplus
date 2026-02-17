package com.csc.fsg.life.webapp.pplus.rules;

import java.util.List;
import java.util.TreeMap;

import javax.faces.model.SelectItem;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.pplus.arch.bo.CgrpModel;
import com.csc.fsg.life.pplus.arch.bo.Cgrps1Model;
import com.csc.fsg.life.pplus.arch.bo.CompfaModel;
import com.csc.fsg.life.pplus.arch.service.CompanyFinancialAccountService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;
import com.ibatis.common.jdbc.exception.NestedSQLException;

public class CompensationElementTableIndexCustomBackingBean extends
	CompensationElementTableIndexBackingBean {

	private FacesErrorUtil errorUtil = null;
	CgrpModel cgrp ;
	Cgrps1Model cgrps1 ;
	public String result = "success";

	public CompensationElementTableIndexCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.rules.CompensationElementTableIndexCustom");
	}

	public void init() throws BusinessException {

		boolean isInitialized = isInitialized();
		if (!isInitialized) {

			/**
			 * To avoid rendering of unwanted Summary Bar, clear context
			 */
			((PPlusUserContext)getUserContext()).clearContext();		
			super.init();

			setPage("CompanyCompensationElementEventIndex");
		}

		if (getPage().equalsIgnoreCase("CompanyCompensationElementEventIndex")) {
			CgrpModel requestModel = (CgrpModel) getBean("cgrpModel");
			requestModel.setCompanyCode(getUserContext().getCompanyCode());

			try{
				cgrpModel = getCompensationElementTableIndexService().selectListFromCGRP(getUserContext(), requestModel);
			}catch (DataAccessException e) {
				String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			}catch(Exception e){
				e.printStackTrace();
			}
			
			setCgrpModelSelectedRows("");
		} else if (getPage().equalsIgnoreCase("CompensationElementTableIndexMaintenance")) {
			cgrp = getCgrpModelSelectedObject();

			if (cgrp == null) { // Add
				setTableModelEmpty("EMPTY");
				setDetailMode("ADD");
				cgrp = (CgrpModel) getBean("cgrpModel");
				cgrp.setCompanyCode(getUserContext().getCompanyCode());

			} else {
				setDetailMode("UPDATE");
				fillCGRPS1Table(cgrp);
			
			setCompElement2(cgrp.getCompElement());
			setCompEleShrtDesc(cgrp.getCompEleShrtDesc());
			setCompElementDesc(cgrp.getCompElementDesc());
			setDetailGroupInd(cgrp.getDetailGroupInd());
			if (cgrp.getDistributableInd().equalsIgnoreCase("Y"))
				setDistributableInd(true);
			else
				setDistributableInd(false);

			setNonDistAcctId(cgrp.getNonDistAcctId());
			setLastChgOperator(cgrp.getLastChgOperator());
			setLastChangeDte(cgrp.getLastChangeDte());
			setCgrps1ModelSelectedRows("");
			}
		} else if (getPage().equalsIgnoreCase("CompensationElementTableIndexMaintenanceGroup")) {
			cgrps1 = getCgrps1ModelSelectedObject();

			if (cgrps1 == null) {
				setMainDetailMode("ADD");
				cgrps1 = (Cgrps1Model) getBean("cgrps1Model");
				setCompElement1(cgrp.getCompElement());
				setCompEleShrtDesc1(cgrp.getCompEleShrtDesc());
				cgrps1.setCompanyCode(getUserContext().getCompanyCode());
			} else {
				if(result.equalsIgnoreCase("success")){
				setMainDetailMode("UPDATE");
				setCompElement1(cgrp.getCompElement());
				setCompEleShrtDesc1(cgrp.getCompEleShrtDesc());
				setLastChangeDte1(cgrps1.getLastChangeDte());
				setLastChgOperator1(cgrps1.getLastChgOperator());
				setGroupPriority(cgrps1.getGroupPriority().longValue());
				setDistGroup(cgrps1.getDistGroup());
				}
			}
		}
		setInitialized(true);
	}

	public String processMaintain() {
		if (getPage().equalsIgnoreCase("CompanyCompensationElementEventIndex")) {
			setPage("CompensationElementTableIndexMaintenance");
			return "COMP_ELE_MAIN";
		} else {
			setPage("CompensationElementTableIndexMaintenanceGroup");
			return "COMP_ELE_GROUP";
		}
	}

	private void fillCGRPS1Table(CgrpModel cgrp) {
		Cgrps1Model cgrps1 = (Cgrps1Model) getBean("cgrps1Model");
		cgrps1.setCompanyCode(cgrp.getCompanyCode());
		cgrps1.setCompElement(cgrp.getCompElement());
		try{
			cgrps1Model = getCompensationElementTableIndexService().selectListFromCGRPS1(getUserContext(), cgrps1);
		}
		catch (DataAccessException e) {
			String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}catch(Exception e){
			e.printStackTrace();
		}
		if (cgrps1Model== null){
			setTableModelEmpty("EMPTY");
		}
	}

	public String processAdd() {
		if (getPage().equalsIgnoreCase("CompanyCompensationElementEventIndex")) {
			setPage("CompensationElementTableIndexMaintenance");
			setCgrpModelSelectedRows("");
			resetMain();
			return "COMP_ELE_MAIN";
		} else {
			setPage("CompensationElementTableIndexMaintenanceGroup");
			setCgrps1ModelSelectedRows("");
			resetGroup();
			return "COMP_ELE_GROUP";
		}
	}

	public String processSubmit() {
		try{
			if (getPage().equalsIgnoreCase("CompensationElementTableIndexMaintenance")) {
				String result1 = validateMaintain();
				if (result1.equalsIgnoreCase(("success"))){
					cgrp.setCompElement(getCompElement2());
					cgrp.setCompEleShrtDesc(getCompEleShrtDesc());
					cgrp.setCompElementDesc(getCompElementDesc());
					cgrp.setDetailGroupInd(getDetailGroupInd());
					if (getDistributableInd()) {
						cgrp.setDistributableInd("Y");
					} else {
						cgrp.setDistributableInd("N");
					}
					if(getNonDistAcctId()!= null)
						cgrp.setNonDistAcctId(getNonDistAcctId());
					else
						cgrp.setNonDistAcctId("");
					cgrp.setLastChgOperator(getUserContext().getUserId());
					cgrp.setLastChangeDte(new java.sql.Date(System.currentTimeMillis()));
					if (getDetailMode().equalsIgnoreCase("ADD")) {
						getCompensationElementTableIndexService().insertCGRP(getUserContext(), cgrp);
						FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
					} else{
						getCompensationElementTableIndexService().updateCGRP(getUserContext(),cgrp);
						FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
					}
					setPage("CompanyCompensationElementEventIndex");
					return "CompensationElementTableIndex";
				}
				return result1;
			}else {
				result = validate();
				if (result.equalsIgnoreCase("success")){
					
					cgrps1.setCompanyCode(cgrp.getCompanyCode());
					cgrps1.setCompElement(cgrp.getCompElement());
					cgrps1.setDistGroup(getDistGroup());
					cgrps1.setGroupPriority(getGroupPriority().intValue());
					cgrps1.setLastChgOperator(getUserContext().getUserId());
					cgrps1.setLastChangeDte(new java.sql.Date(System.currentTimeMillis()));
					if(getCgrps1ModelSelectedObject()!=null)
					cgrps1.setTimeStamp(getCgrps1ModelSelectedObject().getTimeStamp());
					if(getMainDetailMode().equalsIgnoreCase("ADD")){
						getCompensationElementTableIndexService().insertCGRPS1(getUserContext(), cgrps1);
						FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
					}else{
						getCompensationElementTableIndexService().updateCGRPS1(getUserContext(), cgrps1);
						FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
					}
					setPage("CompensationElementTableIndexMaintenance");
					return "COMP_ELE_MAIN";
				}
				return result;
			}
		}catch (DataAccessException e) {
			String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			return "failure";
		}catch(Exception e){
			e.printStackTrace();
			return "failure";
		}
	}

	private String validateMaintain() {
		if(getCompElement2().trim().equalsIgnoreCase("")){
			FacesUtils.addErrorMessage("compElement2",errorUtil.getMessage("no_compensation_element"));
			return "failure";
		}
		if(getDetailGroupInd()== null){
			FacesUtils.addErrorMessage("detailGroupInd",errorUtil.getMessage("no_radio_button_sel"));
			return "failure";
		}
		if(!getDistributableInd()){
			if(getNonDistAcctId().trim().equalsIgnoreCase("")){
				FacesUtils.addErrorMessage("nonDistAcctId",errorUtil.getMessage("invald_non_dist_acc_id"));
				return "failure";
			}
		}
		return "success";
	}

	private String validate() {
		if(getDistGroup().trim().equalsIgnoreCase("")){
			FacesUtils.addErrorMessage("distGroup",errorUtil.getMessage("invalid_dist_grp"));
			return "failure";
		}
		if(getGroupPriority().toString().trim().equalsIgnoreCase("0")){
			FacesUtils.addErrorMessage("groupPriority",errorUtil.getMessage("invalid_process_priority"));
			return "failure";
		}
		if(getCompElement1().equalsIgnoreCase(getDistGroup())){
			FacesUtils.addErrorMessage("compElement1",errorUtil.getMessage("associated_comp_elemnt_equal_detail_comp_ele"));
			return "failure";
		}
		
		CgrpModel cgrpMod = (CgrpModel) getBean("cgrpModel");
		cgrpMod.setCompanyCode(getUserContext().getCompanyCode());
		List<CgrpModel> cgrpList = getCompensationElementTableIndexService().selectListFromCGRP(getUserContext(), cgrpMod);
		String selectedDistGp = getDistGroup();
		for(int i=0; i< cgrpList.size(); i++){
			if(cgrpList.get(i).getCompElement().equalsIgnoreCase(selectedDistGp)){
				String detGpInd = cgrpList.get(i).getDetailGroupInd();
				if(detGpInd.equalsIgnoreCase("D")){
					FacesUtils.addErrorMessage("distGroup",errorUtil.getMessage("wrong_association"));
					return "failure";
				}
			}
		}
		
		return "success";
	}

	public List<SelectItem> getNonDistAcctIdOptions() {
		CompfaModel compfa = (CompfaModel) getBean("compfaModel");
		compfa.setCompanyCode(getUserContext().getCompanyCode());
		TreeMap<String, String> compfaTable = new TreeMap<String, String>();
		try{
			List<CompfaModel> compfaList = ((CompanyFinancialAccountService)getService("companyFinancialAccountService")).selectListFromCOMPFA(compfa, getUserContext());
			compfaTable.put(" ", " ");
			if (!compfaList.isEmpty()) {
				for (int i = 0; i < compfaList.size(); i++) {
					compfa = compfaList.get(i);
					if (compfa.getStatusCd() != null
							&& compfa.getStatusCd().equalsIgnoreCase("A")
							&& compfa.getAcctTypeCode().equalsIgnoreCase("N")) {
						String agtAcctId = compfa.getAgtAcctId();
						String acctAbrevDescrip = compfa.getAcctAbrevDescrip();
						acctAbrevDescrip = agtAcctId + "-" + acctAbrevDescrip;
						compfaTable.put(agtAcctId, acctAbrevDescrip);
					}
				}
			}
		}catch (DataAccessException e) {
			String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}catch(Exception e){
			e.printStackTrace();
		}
		return SelectHelper.setUpSelectItem(compfaTable);
	}
	
	public List<SelectItem> getDistGroupOptions(){
		CgrpModel cgrpMod = (CgrpModel) getBean("cgrpModel");
		cgrpMod.setCompanyCode(getUserContext().getCompanyCode());
		TreeMap<String, String> cgrpTable = new TreeMap<String, String>();
		try{
			List<CgrpModel> cgrpList = getCompensationElementTableIndexService().selectListFromCGRP(getUserContext(), cgrpMod);
			cgrpTable.put(" ", " ");
			if (!cgrpList.isEmpty()){
				for(int i=0; i<cgrpList.size(); i++){
					cgrpMod= cgrpList.get(i);
					String compEle = cgrpMod.getCompElement();
					String compEleDes = cgrpMod.getCompElementDesc();
					compEleDes = compEle + "-" + compEleDes;
					cgrpTable.put(compEle, compEleDes);
				}
			}
		}catch (DataAccessException e) {
			String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}catch(Exception e){
			e.printStackTrace();
		}
		return SelectHelper.setUpSelectItem(cgrpTable);
	}
	
	public String backBtnClick(){
		if (getPage().equalsIgnoreCase("CompensationElementTableIndexMaintenance")){
			setPage("CompanyCompensationElementEventIndex");
			resetMain();
			return "CompensationElementTableIndex";
		}else{
			setPage("CompensationElementTableIndexMaintenance");
			resetGroup();
			return "COMP_ELE_MAIN";
		}
	}
	
	private void resetGroup() {
		cgrps1 = (Cgrps1Model) getBean("cgrps1Model");
		setCgrps1ModelSelectedRows("");
		setMainDetailMode(null);
		setCompElement1(null);
		setCompEleShrtDesc1(null);
		setLastChangeDte1(null);
		setLastChgOperator1(null);
		setGroupPriority(null);
		setDistGroup(" ");
	}

	private void resetMain() {
		cgrp = (CgrpModel) getBean("cgrpModel");
		setCgrpModelSelectedRows("");
		setCgrps1ModelSelectedRows("");
		cgrpModel.clear();
		cgrps1Model.clear();
		setDetailMode(null);
		setCompElement2(null);
		setCompEleShrtDesc(null);
		setCompElementDesc(null);
		setDetailGroupInd(null);
		setDistributableInd(false);
		setNonDistAcctId(" ");
		setLastChgOperator(null);
		setLastChangeDte(null);
	}

	public String processDelete() {
		try{
			if (getPage().equalsIgnoreCase("CompanyCompensationElementEventIndex")
					|| getPage().equalsIgnoreCase("CompensationElementTableIndexMaintenance")) {
				CgrpModel cgrpDel = getCgrpModelSelectedObject();
				cgrpDel = getCgrpModelSelectedObject();
				
				String compElementTemp= cgrpDel.getCompElement();
				Cgrps1Model cgrps1 = (Cgrps1Model) getBean("cgrps1Model");
				cgrps1.setCompanyCode(cgrpDel.getCompanyCode());
				cgrps1.setDistGroup(compElementTemp);
				
				try{
					List<Cgrps1Model> cgrps1ModelTemp = getCompensationElementTableIndexService().selectListFromCGRPS1(getUserContext(), cgrps1);
					if(cgrps1ModelTemp!=null){
						for(int i=0; i<cgrps1ModelTemp.size(); i++){
							if(cgrps1ModelTemp.get(i).getDistGroup().equalsIgnoreCase(compElementTemp)){
							FacesUtils.addErrorMessage(errorUtil.getMessage("association_with") + cgrps1ModelTemp.get(i).getCompElement() + " Compensation Element");
							return "failure";
							}
						}
					}
				}
				catch (DataAccessException e) {
					String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
					FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				}catch(Exception e){
					e.printStackTrace();
				}
				
				getCompensationElementTableIndexService().deleteCGRP(getUserContext(), cgrpDel);
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				if (getPage().equalsIgnoreCase("CompensationElementTableIndexMaintenance")) {
					setPage("CompanyCompensationElementEventIndex");
					resetMain();
				}
				return "CompensationElementTableIndex";
			} else {
				Cgrps1Model cgrps1Del = (Cgrps1Model) getBean("cgrps1Model");
				cgrps1Del = getCgrps1ModelSelectedObject();
				getCompensationElementTableIndexService().deleteCGRPS1(getUserContext(), cgrps1Del);
				setPage("CompensationElementTableIndexMaintenance");
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				resetGroup();
				return "COMP_ELE_MAIN";
			}
		}catch (DataAccessException e) {
			String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			return "failure";
		}catch(Exception e){
			e.printStackTrace();
			return "failure";
		}
	}
	
	public String processCancel(){
		if(getPage().equalsIgnoreCase("CompensationElementTableIndexMaintenance"))
		return "COMP_ELE_MAIN";
		if(getPage().equalsIgnoreCase("CompensationElementTableIndexMaintenanceGroup"))
		return "COMP_ELE_GROUP";
		return "";
	}
}

