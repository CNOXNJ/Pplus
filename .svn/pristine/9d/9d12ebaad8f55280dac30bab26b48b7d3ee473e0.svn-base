package com.csc.fsg.life.webapp.pplus.financials;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;

import javax.faces.model.SelectItem;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.CgrpModel;
import com.csc.fsg.life.pplus.arch.bo.DistModel;
import com.csc.fsg.life.pplus.arch.bo.Dists1Model;
import com.csc.fsg.life.pplus.arch.bo.PrhiModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.Vvsova1;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.arch.service.CompensationElementTableIndexService;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.arch.service.ProductHierarchyIndexService;
import com.csc.fsg.life.pplus.biz.audit.AuditManager;
import com.csc.fsg.life.pplus.biz.audit.PPlusBaseBusinessObject;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;
import com.ibatis.common.jdbc.exception.NestedSQLException;

public class ProducerDistributionTableIndexCustomBackingBean extends
		ProducerDistributionTableIndexBackingBean {

	DistModel dist = (DistModel) getBean("distModel");
	Dists1Model dists1 = (Dists1Model) getBean("dists1Model");
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public ProducerDistributionTableIndexCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.financials.ProducerDistributionTableIndexCustom");
	}
	
	public void init() throws BusinessException {

		boolean isInitialized = isInitialized();
		if (!isInitialized) {
			super.init();
			setPage("ProducerDistributionTableIndex");
		}

		PPlusUserContext pplusUserContext = (PPlusUserContext) getUserContext();
		Producer p = pplusUserContext.getCurrentProducer();

		if (getPage().equalsIgnoreCase("ProducerDistributionTableIndex")) {

			dist = (DistModel) getBean("distModel");
			dist.setCompanyCode(p.getCompanyCode());
			dist.setAgentId(p.getProducerId());
			try {
				distModel = getProducerDistributionTableIndexService().selectListFromDIST(getUserContext(),dist);
			} catch (DataAccessException e) {
				String sqlState = ((NestedSQLException) e.getCause())
						.getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			}
			setDistModelSelectedRows("");

		} else if (getPage().equalsIgnoreCase(
				"ProducerDistributionIndexMaintenance")) {
			if(!getFieldChangeInd()){
				if(getDistModelSelectedObject()==null){		// Add
					dist = (DistModel) getBean("distModel");
					dist.setCompanyCode(p.getCompanyCode());
					dist.setAgentId(p.getProducerId());

					dist.setDistTableId(tableNumber);

					if ("UPDATE".equalsIgnoreCase(indMainDetailMode)) {
						dist.setSerialKeyNo(Integer.valueOf("1"));
						try {
							dist = getProducerDistributionTableIndexService().selectByPrimaryKey(getUserContext(), dist);
						} catch (DataAccessException e) {
							String sqlState = ((NestedSQLException) e.getCause())
									.getSQLState();
							FacesUtils.addErrorMessage(sqlErrorUtil
									.getMessage(sqlState));
						}
						fillDISTS1Table(dist);
						
					} else {
						setIndMainDetailMode("ADD");

						if (terminationDate != null) {
							dist.setTerminationDte(terminationDate);
						} else {
							try {
								dist.setTerminationDte(DateHelper.parseDate9s(
										"99999999", "yyyyMMdd"));
							} catch (ParseException e) {
								FacesUtils.addErrorMessage(e.getMessage());
								e.printStackTrace();
							}
						}
					}
				} else {
					copyDistModel(getDistModelSelectedObject(), dist);
					setIndMainDetailMode("UPDATE");
					/**
					 * DISTS1 TABLE INDEX
					 */
					fillDISTS1Table(dist);
//					try {
//						setValidationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
//						} catch (ParseException e) {
//							FacesUtils.addErrorMessage(e.getMessage());
//							e.printStackTrace();
//						}
					setValidationDte(dist.getValidationDte());
					setLastChangeDte(dist.getLastChangeDte());
				}
				setDistTableId(dist.getDistTableId());
				setTerminationDte(dist.getTerminationDte());
				if(dist.getLastChgOperator()!=null)
					setLastChgOperator(dist.getLastChgOperator().toUpperCase());
				if(dist.getLastChangeDte()!=null)
				setLastChangeDte(dist.getLastChangeDte());
			}
		} else if (getPage().equalsIgnoreCase("ProducerDistributionMaintenance")) {
			
			if(!getFieldChangeInd()){
				if (getDists1ModelSelectedObject() == null) { // ADD
					setMainDetailMode("ADD");
					dists1 = (Dists1Model) getBean("dists1Model");
					dists1.setCompanyCode(p.getCompanyCode());
					dists1.setDistTableId(dist.getDistTableId());
					dists1.setTerminationDte(dist.getTerminationDte());
					dists1.setAgentId(dist.getAgentId());
					dists1.setSerialKeyNo(dist.getSerialKeyNo());
					dists1.setCredtPyeeAgtId((dists1.getAgentId()).trim());
					
					setDefaultValues();

				} else {			//UPDATE
					copyDists1Model(getDists1ModelSelectedObject(),dists1);
					dists1.setCredtPyeeAgtId(dists1.getCredtPyeeAgtId().trim());

					setCompElemntOrGrp(dists1.getCompElemntOrGrp());
					setProductOrGroup(dists1.getProductOrGroup());
					setMainDetailMode("UPDATE");

					setPercentSplit(dists1.getPercentSplit().doubleValue());
					setCompStartDte(dists1.getCompStartDte());
					try {
						if(dists1.getCompEndDte().compareTo(DateHelper.parseDate9s("99999999","yyyyMMdd"))!=0)
							setCompEndDte(dists1.getCompEndDte());
					} catch (ParseException e) {
						e.printStackTrace();
					}
					setCredtAgtAcctId(dists1.getCredtAgtAcctId());
					setLastChangeDte(dists1.getLastChangeDte());
					setLastChgOperator(dists1.getLastChgOperator().toUpperCase());
				}
				setCredtPyeeAgtId(dists1.getCredtPyeeAgtId());
			}
		} else if (getPage().equalsIgnoreCase("TemplateSelection")) {

			List<DistModel> distList = getTemplates();
			aprModel.clear();

			setAprModelSelectedRows("");
			if (distList != null && !distList.isEmpty()) {

				Iterator<DistModel> distListI = distList.iterator();
				while (distListI.hasNext()) {
					DistModel tempDist = distListI.next();
					AprModel apr = (AprModel) getBean("aprModel");
					apr.setAgentId(tempDist.getAgentId().trim());
					apr.setCorporateName(tempDist.getTemplateName());
					aprModel.add(apr);
				}
			}
		}
	}

	private void copyDistModel(DistModel source, DistModel destination) {
		destination.setAgentId(source.getAgentId()) ;
		destination.setAuthorInd(source.getAuthorInd());
		destination.setAuthorOperator(source.getAuthorOperator());
		destination.setCompanyCode(source.getCompanyCode());
		destination.setCreateDte(source.getCreateDte());
		destination.setDistTableId(source.getDistTableId());
		destination.setLastChangeDte(source.getLastChangeDte());
		destination.setLastChgOperator(source.getLastChgOperator().toUpperCase());
		destination.setSerialKeyNo(source.getSerialKeyNo());
		destination.setTemplateId(source.getTemplateId());
		destination.setTemplateName(source.getTemplateName());
		destination.setTerminationDte(source.getTerminationDte());
		destination.setTimeStamp(source.getTimeStamp());
		destination.setValidationDte(source.getValidationDte());
		destination.setUserContext(getUserContext());
		fixupSelectColumns(destination);
	}

	private void copyDists1Model(Dists1Model source, Dists1Model destination) {
		destination.setAgentId(source.getAgentId());
		destination.setCompanyCode(source.getCompanyCode());
		destination.setCompElemntOrGrp(source.getCompElemntOrGrp());
		destination.setCompStartDte(source.getCompStartDte());
		destination.setCompEndDte(source.getCompEndDte());
		destination.setCredtAgtAcctId(source.getCredtAgtAcctId());
		destination.setCredtPyeeAgtId(source.getCredtPyeeAgtId());
		destination.setDebitAgtAcctId(source.getDebitAgtAcctId());
		destination.setDebitPyeeAgtId(source.getDebitPyeeAgtId());
		destination.setDistTableId(source.getDistTableId());
		destination.setLastChangeDte(source.getLastChangeDte());
		destination.setLastChgOperator(source.getLastChgOperator().toUpperCase());
		destination.setPercentSplit(source.getPercentSplit());
		destination.setProductOrGroup(source.getProductOrGroup());
		destination.setSerialKeyNo(source.getSerialKeyNo());
		destination.setSerialKeyNoChld(source.getSerialKeyNoChld());
		destination.setTemplateInd(source.getTemplateInd());
		destination.setTerminationDte(source.getTerminationDte());
		destination.setTimeStamp(source.getTimeStamp());
		destination.setUserContext(getUserContext());
		fixupSelectColumns(destination);
	}

	/**
	 * set default values for fields of 
	 * ProducerDistributionMaintenance
	 */
	private void setDefaultValues() {
		setCompElemntOrGrp("");
		setProductOrGroup("");

		setPercentSplit(0.0);
		setCompStartDte(null);
		setCompEndDte(null);
		setCredtAgtAcctId(null);
		setLastChangeDte(null);
		setLastChgOperator("");
	}

	/**
	 * get Templates for Template Selection page
	 * @return
	 */
	private List<DistModel> getTemplates() {
		DistModel dist = (DistModel) getBean("distModel");
		dist.setCompanyCode(getUserContext().getCompanyCode());
		dist.setTemplateInd("Y");
		List<DistModel> distList = null;
		try {
			distList = getProducerDistributionTableIndexService().selectTemplatesFromDIST(getUserContext(), dist);
		} catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			return null;
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage("Error Occured: " + e.getMessage());
			return null;
		}
		return distList;
	}

	/**
	 * process the maintain button 
	 * event click
	 * @return
	 */
	public String processMaintain() {
		if (getPage().equalsIgnoreCase("ProducerDistributionTableIndex")) {
			setPage("ProducerDistributionIndexMaintenance");
			setFieldChangeInd(false);
			setTemplateId(null);
			setTemplateName(null);
			return "DIST_MAIN_IND";
		} else {
			setPage("ProducerDistributionMaintenance");
			setFieldChangeInd(false);
			return "DIST_MAIN";
		}
	}

	private void resetMain() {
		setDists1ModelSelectedRows("");
		dists1 = (Dists1Model) getBean("dists1Model");
		setLastChangeDte(null);
		setLastChgOperator("");
	}

	/**
	 * process the add button 
	 * event click
	 * @return
	 */
	public String processAdd() {
		if (getPage().equalsIgnoreCase("ProducerDistributionTableIndex")) {
			setPage("ProducerDistributionIndexMaintenance");
			setDistModelSelectedRows("");
			setFieldChangeInd(false);
			setTemplateId(null);
			setTemplateName(null);
			return "DIST_MAIN_IND";
		} else {
			setPage("ProducerDistributionMaintenance");
			setFieldChangeInd(false);
			setDists1ModelSelectedRows("");
			return "DIST_MAIN";
		}
	}

	/**
	 * clone the Distribution table
	 * @return
	 * @throws BusinessObjectException
	 */
	public String processIndexClone() throws BusinessObjectException {
		dist = getDistModelSelectedObject();

		String tempTableId = dist.getDistTableId();
		dist.setDistTableId(tableNumber);
		tableNumber = "";

		try {
			if (getTerminationDate() == null) {
				dist.setTerminationDte(DateHelper.parseDate9s("99999999","yyyyMMdd"));
			} else {
				dist.setTerminationDte(terminationDate);
			}

			UserContext userContext = getUserContext();
			dist.setCreateDte(new Date());
			dist.setAuthorOperator(userContext.getUserId());
			dist.setValidationDte(new Date());
			dist.setLastChgOperator(userContext.getUserId().toUpperCase());
			dist.setLastChangeDte(new Date());

			indexSerialKeyNo = dist.getSerialKeyNo().longValue();
			dist.setSerialKeyNo(getDISTMaxSerialKeyNo(dist));

			getProducerDistributionTableIndexService().insertDIST(getUserContext(), dist);
			dist.setUserContext(getUserContext());
			AuditManager.audit("INSERT", (PPlusBaseBusinessObject)dist);
			Dists1Model dists1 = (Dists1Model) getBean("dists1Model");

			dists1.setCompanyCode(dist.getCompanyCode());
			dists1.setAgentId(dist.getAgentId());
			dists1.setDistTableId(tempTableId);
			dists1.setSerialKeyNo(indexSerialKeyNo.intValue());

			List<Dists1Model> dists1List = new ArrayList<Dists1Model>();

			dists1List = getProducerDistributionTableIndexService().selectListFromDISTS1(getUserContext(), dists1);

			if (dists1List.isEmpty()) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_child_dist_table_clone_error"));
			} else {
				for (int i = 0; i < dists1List.size(); i++) {
					Dists1Model dists1Model = (dists1List.get(i));
					dists1Model.setDistTableId(dist.getDistTableId());
					dists1Model.setSerialKeyNo(dist.getSerialKeyNo());
					dists1Model.setSerialKeyNoChld(Integer.valueOf(String
							.valueOf(i + 1)));
					dists1Model.setTerminationDte(dist.getTerminationDte());
					dists1Model.setLastChgOperator(userContext.getUserId().toUpperCase());
					dists1Model.setLastChangeDte(new Date());
					getProducerDistributionTableIndexService().insertDISTS1(getUserContext(), dists1Model);
					dists1Model.setTimeStamp(null);
					Dists1Model newDists1=getProducerDistributionTableIndexService().selectListFromDISTS1(getUserContext(), dists1Model).get(0);
					newDists1.setUserContext(getUserContext());
					AuditManager.audit("INSERT", (PPlusBaseBusinessObject)newDists1);
				}
			}
		} catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			return "failure";
		} catch (ParseException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
			return "failure";
		}
		FacesUtils.addInfoMessage(errorUtil.getMessage("dist_clone"));

		return "DISTRIBUTIONTAB";
	}

	/**
	 * Terminate the Distribution table
	 * @return
	 * @throws BusinessObjectException
	 */
	public String processIndexTerminate() throws BusinessObjectException {

		DistModel dist = getDistModelSelectedObject();
		DistModel distOrig = (DistModel) getBean("distModel");
		if(getDistModelSelectedObject()!=null){
			copyDistModel(getDistModelSelectedObject(), distOrig);
		}
		dist.setTerminationDte(terminationDate);

		try {
			UserContext userContext = getUserContext();
			
			dist.setLastChgOperator(userContext.getUserId().toUpperCase());
			dist.setLastChangeDte(new Date());

			getProducerDistributionTableIndexService().updateTermDIST(getUserContext(), dist);
			dist.setUserContext(getUserContext());
			AuditManager.audit("ORIGINAL", (PPlusBaseBusinessObject)distOrig);
			AuditManager.audit("UPDATE", (PPlusBaseBusinessObject)dist);

			Dists1Model dists1 = (Dists1Model) getBean("dists1Model");
			List<Dists1Model> dists1List = new ArrayList<Dists1Model>();

			dists1List = getProducerDistributionTableIndexService().selectListFromDISTS1(getUserContext(), dists1);

			if (dists1List.isEmpty()) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_child_dist_table_term_error"));
				return "DISTRIBUTIONTAB";
			}
						
			dists1.setCompanyCode(dist.getCompanyCode());
			dists1.setAgentId(dist.getAgentId());
			dists1.setDistTableId(dist.getDistTableId());
			dists1.setSerialKeyNo(Integer.valueOf(String.valueOf(dist.getSerialKeyNo())));
			dists1.setTerminationDte(dist.getTerminationDte());
			dists1.setLastChgOperator(dist.getLastChgOperator().toUpperCase());
			dists1.setLastChangeDte(dist.getLastChangeDte());
			getProducerDistributionTableIndexService().updateTermDISTS1(getUserContext(), dists1);
			dists1.setTimeStamp(null);
			Dists1Model newDists1 = dists1List.get(0);
			newDists1.setUserContext(getUserContext());
			AuditManager.audit("ORIGINAL", (PPlusBaseBusinessObject)newDists1);
			AuditManager.audit("UPDATE", (PPlusBaseBusinessObject)newDists1);

			FacesUtils.addInfoMessage(errorUtil.getMessage("terminated_successfully"));
			setTerminationDate(null);
		} catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			return "failure";
		}
		return "DISTRIBUTIONTAB";
	}

	/**
	 * process the delete button 
	 * event click
	 * @return
	 */
	public String processDelete() throws BusinessObjectException {
		
		String outcome=null;
		
		try {
			if (getPage().equalsIgnoreCase("ProducerDistributionTableIndex")) {
				
				outcome ="DISTRIBUTIONTAB";
				DistModel dist = getDistModelSelectedObject();

				AcrModel acr = (AcrModel)getBean("acrModel");
				acr.setCompanyCode(dist.getCompanyCode());
				acr.setAgentId(dist.getAgentId());
				acr.setDistTableId(dist.getDistTableId());
				List<AcrModel> acrList = ((ClassicSearchService)getService("classicSearchService")).selectAgentProfileFromACR(getUserContext(), acr);

				if (acrList != null && !acrList.isEmpty()) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("acr_exixts"));
					return "ERROR";
				} else {
					Dists1Model dists1 = (Dists1Model) getBean("dists1Model");
					dists1.setCompanyCode(dist.getCompanyCode());
					dists1.setAgentId(dist.getAgentId());
					dists1.setDistTableId(dist.getDistTableId());
					dists1.setSerialKeyNo(Integer.valueOf(String.valueOf(dist
							.getSerialKeyNo())));

					
					List<Dists1Model> dists1List = new ArrayList<Dists1Model>();

					dists1List = getProducerDistributionTableIndexService().selectListFromDISTS1(getUserContext(), dists1);

					if (dists1List.size() == 0) {
						FacesUtils.addErrorMessage(errorUtil.getMessage("no_child_dist_table_delete_error"));
						return "ERROR";
					} 
					
					Dists1Model newDists1 = dists1List.get(0);
					/*dists1.setCompanyCode(dist.getCompanyCode());
					dists1.setAgentId(dist.getAgentId());
					dists1.setDistTableId(dist.getDistTableId());
					dists1.setSerialKeyNo(Integer.valueOf(String.valueOf(dist
							.getSerialKeyNo())));*/
					newDists1.setUserContext(getUserContext());
					AuditManager.audit("DELETE", (PPlusBaseBusinessObject)newDists1);
					getProducerDistributionTableIndexService().deleteDISTS1(getUserContext(), dists1);

					getProducerDistributionTableIndexService().deleteDIST(getUserContext(), dist);
					dist.setUserContext(getUserContext());
					AuditManager.audit("DELETE", (PPlusBaseBusinessObject)dist);
				}

				FacesUtils.addInfoMessage("deleted successfully");

			} else {					
				dists1 = getDists1ModelSelectedObject();
				outcome="DIST_MAIN_IND";
				if(!updateDist())
					return "ERROR";

				dists1.setUserContext(getUserContext());
				AuditManager.audit("DELETE", (PPlusBaseBusinessObject)dists1);
				
				getProducerDistributionTableIndexService().delete2DISTS1(getUserContext(), dists1);
				setFieldChangeInd(false);
				setPage("ProducerDistributionIndexMaintenance");
			}
		} catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
		
		return outcome;
	}

	/**
	 * fill dists1Model list
	 * @param dist
	 */
	private void fillDISTS1Table(DistModel dist) {
		Dists1Model dists1 = (Dists1Model) getBean("dists1Model");
		dists1.setCompanyCode(dist.getCompanyCode());
		dists1.setAgentId(dist.getAgentId());
		dists1.setDistTableId(dist.getDistTableId());
		dists1.setSerialKeyNo(Integer.valueOf(String.valueOf(dist
				.getSerialKeyNo())));
		dists1.setTerminationDte(dist.getTerminationDte());

		try {
			dists1Model = getProducerDistributionTableIndexService().selectListFromDISTS1(getUserContext(), dists1);
		} catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
	}

	/**
	 * process the Back to index button 
	 * event click
	 * @return
	 */
	public String processBackToIndex() throws BusinessException {
		if (getPage().equalsIgnoreCase("ProducerDistributionMaintenance")) {
			setPage("ProducerDistributionIndexMaintenance");
			resetMain();
			setFieldChangeInd(false);
			return "DIST_MAIN_IND";
		} else {
			setPage("ProducerDistributionTableIndex");
			setFieldChangeInd(false);
			resetIndMain();
			return "DISTRIBUTIONTAB";
		}
	}

	/**
	 * process the Select Template button 
	 * event click
	 * @return
	 */
	public String selectTemplate() {
		setPage("TemplateSelection");
		setDists1ModelSelectedRows("");
		setTemplateType("DISTRIBUTION TABLES");
		return "DIST_TEMP_SEL";
	}

	/**
	 * process the Use Template button 
	 * event click
	 * @return
	 */
	public String processTemplate() throws BusinessObjectException {

		if (getTemplateId() == null
				|| getTemplateId().trim().equalsIgnoreCase("")) {
			FacesUtils.addErrorMessage("templateId", errorUtil.getMessage("no_temp_id"));
			return "ERROR";
		}

		try {

			DistModel requestModel = (DistModel) getBean("distModel");
			requestModel.setAgentId(getTemplateId());
			requestModel.setCompanyCode(getUserContext().getCompanyCode());
			requestModel.setTemplateInd("Y");
			DistModel distModel = (DistModel)getProducerDistributionTableIndexService().selectTemplateFromDIST(getUserContext(), requestModel);
			if(distModel == null){
				FacesUtils.addErrorMessage(errorUtil.getMessage("record_not_found")+" "+getTemplateId());
				return "ERROR";
			}
				
			setTemplateName(distModel.getTemplateName());

			if (getTemplateName() == null) {
				FacesUtils.addErrorMessage("templateId", errorUtil.getMessage("non_existing_temp_id"));
				return "ProducerDistributionIndexMaintenance";
			}
			dists1 = (Dists1Model) getBean("dists1Model");
			dists1.setCompanyCode(dist.getCompanyCode());
			dists1.setAgentId(getTemplateId());
			dists1.setDistTableId("999");
			dists1.setSerialKeyNo(Integer.valueOf("1"));
			requestModel = (DistModel) getBean("distModel");
			requestModel.init(getUserContext());
			
			List<Dists1Model> dists1List = getProducerDistributionTableIndexService()
					.selectListFromDISTS1(getUserContext(), dists1);
			if (dists1List.isEmpty()) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("orig_record_not_found"));
				return "ProducerDistributionIndexMaintenance";
			}
			String distModelProcess = "ADD";

			if (dist.getSerialKeyNo() == null)
				dist.setSerialKeyNo(getDISTMaxSerialKeyNo(dist));
			else {
				distModelProcess = "UPDATE";
				copyDistModel(dist, requestModel);
			}
			dist.setTemplateId(getTemplateId());
			dist.setTemplateInd("N");
			dist.setTemplateName(getTemplateName());
			if (distModelProcess.equalsIgnoreCase("ADD")) {
				dist.setAuthorInd("");
				dist.setAuthorOperator("");
				dist.setTerminationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				dist.setCreateDte(new Date());
			}
			dist.setValidationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			dist.setLastChgOperator(getUserContext().getUserId().toUpperCase());
			dist.setLastChangeDte(new Date());

			if (distModelProcess.equals("ADD")){
				getProducerDistributionTableIndexService().insertDIST(getUserContext(), dist);
				dist.setUserContext(getUserContext());
				AuditManager.audit("INSERT", (PPlusBaseBusinessObject)dist);
			}
			else{
				getProducerDistributionTableIndexService().updateDIST(getUserContext(), dist);
				dist.setUserContext(getUserContext());
				AuditManager.audit("ORIGINAL", (PPlusBaseBusinessObject)requestModel);
				AuditManager.audit("UPDATE", (PPlusBaseBusinessObject)dist);
			}

			for (int i = 0; i < dists1List.size(); i++) {
				Dists1Model dists1Model = dists1List.get(i);
				dists1Model.setAgentId(dist.getAgentId());
				dists1Model.setDistTableId(dist.getDistTableId());
				dists1Model.setSerialKeyNo(dist.getSerialKeyNo());
				dists1Model.setSerialKeyNoChld(getDISTS1MaxSerialKeyNoChld(dists1Model));
				dists1Model.setTerminationDte(dist.getTerminationDte());
				dists1Model.setLastChgOperator(getUserContext().getUserId().toUpperCase());
				dists1Model.setLastChangeDte(new Date());
				dists1Model.setTemplateInd("Y");
				getProducerDistributionTableIndexService().insertDISTS1(getUserContext(), dists1Model);
				dists1Model.setTimeStamp(null);
				Dists1Model newDists1=getProducerDistributionTableIndexService().selectListFromDISTS1(getUserContext(), dists1Model).get(0);
				newDists1.setUserContext(getUserContext());
				AuditManager.audit("INSERT", (PPlusBaseBusinessObject)newDists1);
			}
		} catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			return "ERROR";
		} catch (ParseException e) {
			e.printStackTrace();
			return "ERROR";
		}
		setFieldChangeInd(false);
		setIndMainDetailMode("UPDATE");
		
		return "DIST_MAIN_IND";
	}

	/**
	 * Validate the dists1 record
	 * @return
	 */
	public String processValidate() throws BusinessObjectException {

		validateAgent();
		if(FacesUtils.hasErrorMessages())
			return "ERROR";
		
		Vvsova1 validate = (Vvsova1)getBean("vvsova1");
		validate.init(getUserContext());
		
		validate.setInputCompanyCode(dist.getCompanyCode());
		validate.setInputAgentId(DAOUtils.getJustifiedString(dist.getAgentId().trim(),10));
		validate.setInputTableId(dist.getDistTableId());
		validate.setInputTerminationDate(dist.getTerminationDte());
		
		ServiceParam param = buildServiceParam();
		
		try {
			validate = (Vvsova1) getProducerDistributionTableIndexService().validate(param , validate);
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
			return "ERROR";
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "ERROR";
		}
		
		if (validate.getReturnValidationStatusInd() != null){
			if( validate.getReturnValidationStatusInd().equals("Y")) {
				
				DistModel requestModel = (DistModel) getBean("distModel");
				copyDistModel(dist, requestModel);

				dist.setAuthorInd(validate.getReturnAuthRequiredInd());
				dist.setValidationDte(new Date());
				dist.setLastChgOperator(getUserContext().getUserId().toUpperCase());
				dist.setLastChangeDte(new Date());
				dist.setTemplateInd("N");
				try {
					getProducerDistributionTableIndexService().updateDIST(getUserContext(), dist);
					dist.setUserContext(getUserContext());
					AuditManager.audit("ORIGINAL", (PPlusBaseBusinessObject)requestModel);
					AuditManager.audit("UPDATE", (PPlusBaseBusinessObject)dist);
				} catch (DataAccessException e) {
					String sqlState = ((NestedSQLException) e.getCause())
							.getSQLState();
					FacesUtils.addErrorMessage(sqlErrorUtil
							.getMessage(sqlState));
				}
				FacesUtils.addInfoMessage(errorUtil.getMessage("successful_validation"));
			} else {
				System.out.println(" **** Returned Validation Indicator : "+ validate.getReturnValidationStatusInd());
				System.out.println(" **** Length of Returned Validation Indicator : "
								+ (validate.getReturnValidationStatusInd() != null ? validate.getReturnValidationStatusInd().length(): 0));
				if (validate.getReturnErrorAreaText() == null || validate.getReturnErrorAreaLen().compareTo(0L)==0)
					FacesUtils.addErrorMessage(errorUtil.getMessage("val_ind")+" "+ validate.getReturnValidationStatusInd());
				else
					FacesUtils.addErrorMessage(validate.getReturnErrorAreaText());
			}
		}
		return "DIST_MAIN_IND";
	}

	/**
	 * Validate the Agent ID
	 */
	private void validateAgent() {
		AprModel request = (AprModel)getBean("aprModel");
		request.setCompanyCode(dist.getCompanyCode());
		request.setAgentId(dist.getAgentId());
		try{
			AprModel aprModel = ((DetailedSearchService)getService("detailedSearchService")).inquireAPRByCompanyCodeAgentId(request, getUserContext());
			if(aprModel!=null){
				String agentStatus =  aprModel.getAgentStatus();
				if(agentStatus.equalsIgnoreCase("T")||agentStatus.equalsIgnoreCase("I")){
					FacesUtils.addErrorMessage(dist.getAgentId() +" "+ errorUtil.getMessage("agt_terminated"));
				}
			}else
				FacesUtils.addErrorMessage(dist.getAgentId()+" "+ errorUtil.getMessage("agt_not_found"));
			
		}catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
	}

	/**
	 * Update Dist Model
	 * @return
	 * @throws DataAccessException
	 */
	private boolean updateDist() throws DataAccessException{
		DistModel requestModel = (DistModel) getBean("distModel");
		
		requestModel.setCompanyCode(dists1.getCompanyCode());
		requestModel.setAgentId(dists1.getAgentId());
		requestModel.setDistTableId(dists1.getDistTableId());
		requestModel.setSerialKeyNo(dists1.getSerialKeyNo());
		DistModel distModel = getProducerDistributionTableIndexService().selectByPrimaryKey(getUserContext(), requestModel);

		copyDistModel(distModel, requestModel);
		
		try {
			distModel.setValidationDte(DateHelper.parseDate9s(
					"99999999", "yyyyMMdd"));
		} catch (ParseException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
			return false;
		}
		distModel.setLastChgOperator(getUserContext().getUserId().toUpperCase());
		distModel.setLastChangeDte(new Date());
		getProducerDistributionTableIndexService().updateDIST(getUserContext(), distModel);
		distModel.setUserContext(getUserContext());
		AuditManager.audit("ORIGINAL", (PPlusBaseBusinessObject)requestModel);
		AuditManager.audit("UPDATE", (PPlusBaseBusinessObject)distModel);
		dist = distModel;
		return true;
	}

	/**
	 * process the submit button
	 * event clicked
	 * @return
	 */
	public String processSubmit() {
		boolean result = true;
		if (mainDetailMode.equalsIgnoreCase("ADD"))
			result = processMainAdd();
		else if (mainDetailMode.equalsIgnoreCase("UPDATE"))
			result = processUpdate();

		if (result) {
			setFieldChangeInd(false);
			setPage("ProducerDistributionIndexMaintenance");
			return "DIST_MAIN_IND";
		} else
			return "DIST_MAIN";
	}

	/**
	 * Add Dists1 record
	 * @return
	 */
	private boolean processMainAdd() {

		if (!validateData())
			return false;
		try {
			DistModel distModel = (DistModel) getBean("distModel");
			DistModel distModelPrev = (DistModel) getBean("distModel");

			distModel.setCompanyCode(dists1.getCompanyCode());
			distModel.setAgentId(dists1.getAgentId());
			distModel.setDistTableId(dists1.getDistTableId());
			String distModelProcess = "ADD";
			if (dists1.getSerialKeyNo() == null)
				distModel.setSerialKeyNo(getDISTMaxSerialKeyNo(distModel));
			else {
				distModel.setSerialKeyNo(dists1.getSerialKeyNo());
				List<DistModel> distList = getProducerDistributionTableIndexService()
						.selectListFromDIST(getUserContext(), distModel);
				if (!distList.isEmpty()) {
					distModel = distList.get(0);
					distModelProcess = "UPDATE";
					copyDistModel(distModel, distModelPrev);
				}
			}
			distModel.setTemplateId("");
			distModel.setTemplateInd("N");
			distModel.setTemplateName("");
			if (distModel.getTerminationDte() == null)
				distModel.setTerminationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));

			distModel.setValidationDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			distModel.setCreateDte(new Date());
			distModel.setAuthorInd("N");
			distModel.setAuthorOperator(" ");

			distModel.setLastChgOperator(getUserContext().getUserId().toUpperCase());
			distModel.setLastChangeDte(new Date());
			if (distModelProcess.equals("ADD")){
				getProducerDistributionTableIndexService().insertDIST(getUserContext(), distModel);
				distModel.setUserContext(getUserContext());
				AuditManager.audit("INSERT", (PPlusBaseBusinessObject)distModel);
			}
			else{
				getProducerDistributionTableIndexService().updateDIST(getUserContext(), distModel);
				distModel.setUserContext(getUserContext());
				AuditManager.audit("ORIGINAL", (PPlusBaseBusinessObject)distModelPrev);
				AuditManager.audit("UPDATE", (PPlusBaseBusinessObject)distModel);
			}
			dist = 	distModel;

			dists1.setSerialKeyNo(distModel.getSerialKeyNo());
			dists1.setSerialKeyNoChld(getDISTS1MaxSerialKeyNoChld(dists1));
			dists1.setCompElemntOrGrp(getCompElemntOrGrp());
			dists1.setProductOrGroup(getProductOrGroup());
			
			setDists1Fields(dists1);

			dists1.setTerminationDte(distModel.getTerminationDte());

			getProducerDistributionTableIndexService().insertDISTS1(getUserContext(), dists1);
			dists1.setTimeStamp(null);
			Dists1Model newDists1=getProducerDistributionTableIndexService().selectListFromDISTS1(getUserContext(), dists1).get(0);
			newDists1.setUserContext(getUserContext());
			AuditManager.audit("INSERT", (PPlusBaseBusinessObject)newDists1);
			setMainDetailMode("UPDATE");
			setIndMainDetailMode("UPDATE");
		} catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			return false;
		} catch (ParseException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
			return false;
		} 
		return true;
	}

	/**
	 * validate the entered data
	 * @return
	 */
	private boolean validateData() {

		if (getCompElemntOrGrp().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("compElemntOrGrp",
					errorUtil.getMessage("invalid_comp_element"));
		if (getProductOrGroup().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("productOrGroup",
					errorUtil.getMessage("invalid_plan_product"));

		if (getCompStartDte() == null
				|| getCompStartDte().toString().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("mainform:compStartDte",
					errorUtil.getMessage("no_strt_dte"));
		else if (getCompEndDte() != null
				&& !getCompEndDte().toString().trim().equalsIgnoreCase("")) {
			if (getCompEndDte().before(getCompStartDte()))
				FacesUtils.addErrorMessage("mainform:compEndDte",
						errorUtil.getMessage("end_dte_lt_strt_dte"));
		}
		if (getCredtAgtAcctId().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("credtAgtAcctId",
					errorUtil.getMessage("invalid_prod_credit_acc"));
		if (getCredtPyeeAgtId().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("credtPyeeAgtId",
					errorUtil.getMessage("invalid__payee_credit_prod_id"));

		if (FacesUtils.hasErrorMessages())
			return false;

		return true;
	}

	/**
	 * get Maximum SerialKeyNoChld
	 * for DISTS1
	 * @param dists1
	 * @param getProducerDistributionTableIndexService()
	 * @return
	 * @throws DataAccessException
	 */
	private Integer getDISTS1MaxSerialKeyNoChld(Dists1Model dists1) throws DataAccessException{

		Dists1Model dists1M = (Dists1Model) getBean("dists1Model");
		dists1M.setCompanyCode(dists1.getCompanyCode());
		dists1M.setAgentId(dists1.getAgentId());
		dists1M.setDistTableId(dists1.getDistTableId());
		dists1M.setSerialKeyNo(dists1.getSerialKeyNo());

		List<Dists1Model> list = new ArrayList<Dists1Model>();
		list = getProducerDistributionTableIndexService().selectListFromDISTS1(getUserContext(), dists1M);

		int maxSerialKeyNoChld = Integer.valueOf("1");
		if (!list.isEmpty()) {
			for (int i = 0; i < list.size(); i++) {
				if (list.get(i).getSerialKeyNoChld() != null) {
					int check = list.get(i).getSerialKeyNoChld().intValue();
					if (check > maxSerialKeyNoChld) {
						maxSerialKeyNoChld = check;
					}
				}
			}
			maxSerialKeyNoChld++;
		}

		return Integer.valueOf(String.valueOf(maxSerialKeyNoChld));
	}

	/**
	 * get Maximum SerialKeyNoChld
	 * for DIST
	 * @param dist
	 * @return
	 * @throws DataAccessException
	 */
	private Integer getDISTMaxSerialKeyNo(DistModel dist)
			throws DataAccessException {

		DistModel distM = (DistModel) getBean("distModel");
		distM.setCompanyCode(dist.getCompanyCode());
		distM.setAgentId(dist.getAgentId());
		distM.setDistTableId(dist.getDistTableId());
		distM.setSerialKeyNo(dist.getSerialKeyNo());

		List<DistModel> list = new ArrayList<DistModel>();
		list = getProducerDistributionTableIndexService().selectListFromDIST(getUserContext(), distM);

		int maxSerialKeyNo = Integer.valueOf("1");
		if (!list.isEmpty()) {
			for (int i = 0; i < list.size(); i++) {
				if (list.get(i).getSerialKeyNo() != null) {
					int check = list.get(i).getSerialKeyNo().intValue();
					if (check > maxSerialKeyNo) {
						maxSerialKeyNo = check;
					}
				}
			}
			maxSerialKeyNo++;
		}

		return Integer.valueOf(String.valueOf(maxSerialKeyNo));
	}

	/**
	 * Update Dist and Dists1
	 * @return
	 */
	private boolean processUpdate() {

		if (!validateData())
			return false;

		try {
			updateDist();
			Dists1Model dists1Model = (Dists1Model) getBean("dists1Model");
			copyDists1Model(dists1, dists1Model);

			setDists1Fields(dists1);
			
			getProducerDistributionTableIndexService().updateDISTS1(getUserContext(), dists1);
			dists1.setUserContext(getUserContext());
			AuditManager.audit("ORIGINAL", (PPlusBaseBusinessObject)dists1Model);
			AuditManager.audit("UPDATE", (PPlusBaseBusinessObject)dists1);
			setDists1ModelSelectedRows("");
		} catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			return false;
		} catch (ParseException e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}
	
	private void setDists1Fields(Dists1Model model) throws ParseException{
		
		model.setTemplateInd("N");
		model.setLastChgOperator(getUserContext().getUserId().toUpperCase());
		model.setLastChangeDte(new Date());
		
		if (getPercentSplit() == null)
			model.setPercentSplit(-100);
		else
			model.setPercentSplit(getPercentSplit().intValue());
		
		if (getCredtPyeeAgtId() == null || getCredtPyeeAgtId().trim().length() == 0)
			model.setCredtPyeeAgtId("");
		else
			model.setCredtPyeeAgtId(getCredtPyeeAgtId());
		if (getCredtAgtAcctId() == null || getCredtAgtAcctId().trim().length() == 0)
			model.setCredtAgtAcctId("");
		else
			model.setCredtAgtAcctId(getCredtAgtAcctId());

		if (model.getDebitAgtAcctId() == null || model.getDebitAgtAcctId().trim().length() == 0)
			model.setDebitAgtAcctId("");
		if (dists1.getDebitPyeeAgtId() == null || dists1.getDebitPyeeAgtId().trim().length() == 0)
			dists1.setDebitPyeeAgtId("");

		model.setCompStartDte(getCompStartDte());
		if(getCompEndDte()==null)
			model.setCompEndDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
		else
			model.setCompEndDte(getCompEndDte());
		
		fixupSelectColumns(model);
	}

	/**
	 * Build list of choices for compElemntOrGrp.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompElemntOrGrpOptions() {
		CgrpModel cgrp = (CgrpModel)getBean("cgrpModel");
		cgrp.setCompanyCode(dists1.getCompanyCode());
		List<CgrpModel> cgrpList = ((CompensationElementTableIndexService)getService("compensationElementTableIndexService")).selectListFromCGRP(getUserContext(), cgrp);
		TreeMap<String, String> compElmtOrGrp = new TreeMap<String, String>();
		compElmtOrGrp.put(" ", " ");
		if (!cgrpList.isEmpty()) {
			for (int i = 0; i < cgrpList.size(); i++) {
				cgrp = cgrpList.get(i);
				if (cgrp.getCompElement() != null
						&& !cgrp.getCompElement().equalsIgnoreCase("")) {
					String compElmnt = cgrp.getCompElement();
					String compElmntDesc = cgrp.getCompElementDesc();
					String value = compElmnt + "-" + compElmntDesc;
					compElmtOrGrp.put(compElmnt, value);
				}
			}
		}
		return SelectHelper.setUpSelectItem(compElmtOrGrp);
	}

	/**
	 * Build list of choices for productOrGroup.
	 * 
	 * @return the list of choices.
	 */
	public List<SelectItem> getProductOrGroupOptions() {
		PrhiModel prhi = (PrhiModel)getBean("prhiModel");
		prhi.setCompanyCode(dists1.getCompanyCode());
		prhi.setDetailGroupInd("G");
		List<PrhiModel> prhiList = ((ProductHierarchyIndexService)getService("productHierarchyIndexService")).selectListFromPRHI(getUserContext(), prhi);
		TreeMap<String, String> pdtOrGp = new TreeMap<String, String>();
		pdtOrGp.put("", "");
		if (!prhiList.isEmpty()) {
			for (int i = 0; i < prhiList.size(); i++) {
				prhi = prhiList.get(i);
				String productOrGroup = prhi.getProductOrGroup();
				pdtOrGp.put(productOrGroup, productOrGroup);
			}
		}

		return SelectHelper.setUpSelectItem(pdtOrGp);
	}

	private void resetIndMain() {
		dist = (DistModel) getBean("distModel");
		setDistModelSelectedRows("");
		setDists1ModelSelectedRows("");
		dists1Model.clear();
		distModel.clear();
		setIndMainDetailMode(null);
		setTerminationDate(null);
		setTerminationDte(null);
	}

	/**
	 * Select a template and move to 
	 * ProducerDistributionIndexMaintenance
	 * @return
	 */
	public String processSelect() {
		setTemplateId(getAprModelSelectedObject().getAgentId());
		setTemplateName(getAprModelSelectedObject().getCorporateName());
		setPage("ProducerDistributionIndexMaintenance");
		return "DIST_MAIN_IND";
	}

	/**
	 * Cancel "Select a template" operation and move to 
	 * ProducerDistributionIndexMaintenance
	 * @return
	 */
	public String cancelTemplate() {
		setPage("ProducerDistributionIndexMaintenance");
		setAprModelSelectedRows("");
		return "DIST_MAIN_IND";
	}
	
	/**
	 * reset ProducerDistributionMaintenance page
	 * @return
	 */
	public String processCancel() {
		setDefaultValues();
		setCredtPyeeAgtId(dists1.getCredtPyeeAgtId());
		return "DIST_MAIN";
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