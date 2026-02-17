package com.csc.fsg.life.webapp.pplus.producer;

import java.util.ArrayList;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.PolicyProducerChangeService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyAdvancesInq;
import com.csc.fsg.life.pplus.policy.bo.PolicyAdvancesInqAdvanceArea;
import com.csc.fsg.life.pplus.policy.copyobject.PolicyAdvancesInqCopyObject;
import com.csc.fsg.life.pplus.producer.bo.AgentName;
import com.csc.fsg.life.webapp.pplus.financials.FinancialAdvancesBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class FinancialAdvancesCustomBackingBean extends
		FinancialAdvancesBackingBean {

	String								companyCode;
	String								agentId;
	String								operation	= "Records";
	// contains a copy of all Advances Search
	List<PolicyAdvancesInqAdvanceArea>	advanceList;
	
	// contains all records searched based on input parameters
	List<PolicyAdvancesInqAdvanceArea>	searchList;
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public FinancialAdvancesCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.FinancialAdvancesCustom");
	}

	public void init() throws BusinessException {
		super.init();

		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Producer p = context.getCurrentProducer();
		agentId = p.getProducerId();
		companyCode = p.getCompanyCode();
		fetchAdvances();
	}

	public String fetchAdvances() throws BusinessException {
		try {
			ServiceParam param = buildServiceParam();
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());

			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(agentId);
			if (getSearchOption() != null
					&& getSearchOption().equalsIgnoreCase("applied"))
				return "success";
			policyAdvancesInq = (PolicyAdvancesInqCopyObject) getFinancialAdvancesService()
					.inquire(param, inquiryRequest);
			if (policyAdvancesInq != null) {
				for (int i = 0; i < policyAdvancesInq
						.getPolicyAdvancesInqAdvanceArea().size(); i++) {
					Double offsetRecoupTot = policyAdvancesInq
							.getPolicyAdvancesInqAdvanceArea().get(i)
							.getOffsetRecoupTotal();
					Double initialAdvanceAmt = policyAdvancesInq
							.getPolicyAdvancesInqAdvanceArea().get(i)
							.getInitialAdvanceAmount();
					Double advanceBal = initialAdvanceAmt - offsetRecoupTot;
					policyAdvancesInq.getPolicyAdvancesInqAdvanceArea().get(i)
							.setOffsetRecoupTotal(advanceBal);
				}
			}
			advanceList = new ArrayList<PolicyAdvancesInqAdvanceArea>();
			advanceList.addAll(policyAdvancesInq
					.getPolicyAdvancesInqAdvanceArea());
		} catch (BusinessException e) {
			// e.printStackTrace();
			String errorCode = ((BusinessMessage) (e.getMessages().get(0)))
					.getCode();
			if (!errorCode.equalsIgnoreCase("D211"))
				FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		} finally {
			if (policyAdvancesInq == null) {
				operation = "NoRecords";
				policyAdvancesInq = (PolicyAdvancesInq) getBean("policyAdvancesInq");
				policyAdvancesInq.init(getUserContext());

			}

		}
		return "success";
	}

	public void policyAdvancesInqAdvanceAreaSelectedRowChanged(
			ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());

			if (getPolicyAdvancesInqAdvanceAreaSelectedObject() != null) {
				setDetailFields(getPolicyAdvancesInqAdvanceAreaSelectedObject());
			}
			if (event.getNewValue() == "") {
				setPolicyAdvancesInqAdvanceAreaSelectedRows(String
						.valueOf(event.getOldValue()));
			}

			FacesContext.getCurrentInstance().getApplication()
					.getNavigationHandler().handleNavigation(
							FacesContext.getCurrentInstance(), null,
							"ADVANCESPROD");

			FacesContext.getCurrentInstance().renderResponse();
		}
	}

	public void setDetailFields(
			PolicyAdvancesInqAdvanceArea policyAdvancesInqAdvanceArea) {
		try {
			setAccount(policyAdvancesInqAdvanceArea.getPolicyNumber());
			setCovSeq(policyAdvancesInqAdvanceArea.getCoverageSequenceNo());
			setAdvanceEffDate(policyAdvancesInqAdvanceArea
					.getAdvanceEffectiveDate());
			setProdGp(policyAdvancesInqAdvanceArea.getProducerGroupCode());
			setAdvToDate(policyAdvancesInqAdvanceArea
					.getScheduledRecoupmentDate());
			setProducerRole(policyAdvancesInqAdvanceArea
					.getLevel1AgentRoleCode());
			setOrigAdvAmount(policyAdvancesInqAdvanceArea
					.getInitialAdvanceAmount());
			setWritingProducer(policyAdvancesInqAdvanceArea.getLevel1AgentId()
					+ "-"
					+ policyAdvancesInqAdvanceArea.getLevel1AgentProfile());
			setAdvBalance(policyAdvancesInqAdvanceArea.getOffsetRecoupTotal());
			setWritingProdName(policyAdvancesInqAdvanceArea
					.getWritingAgentName());
			setAdvProducer(policyAdvancesInqAdvanceArea.getAgentId() + "-"
					+ policyAdvancesInqAdvanceArea.getAgentProfile());
			setAdvLevel(policyAdvancesInqAdvanceArea.getHierarchyLevel());
			AgentName agentName = (AgentName) getBean("agentName");
			ServiceParam param = buildServiceParam();
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());

			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(agentId);
			agentName = (AgentName) ((PolicyProducerChangeService) getService("policyProducerChangeService"))
					.inquireAgentName(param, inquiryRequest);
			if (agentName.getSexCode().equalsIgnoreCase("E"))
				setAdvProdName(agentName.getCorporateName());
			else
				setAdvProdName(agentName.getLastName() + " "
						+ agentName.getFirstName());
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return;
		} catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return;
		}

	}

	public String processSearch() {

		if (operation.equalsIgnoreCase("NoRecords"))
			return "failure";

		if (getSearchType().equalsIgnoreCase("A")) {
			policyAdvancesInq.getPolicyAdvancesInqAdvanceArea().clear();
			policyAdvancesInq.getPolicyAdvancesInqAdvanceArea().addAll(
					advanceList);
			return "success";
		}
		if (getSearchType().equalsIgnoreCase("B")) {
			String result = validate();
			if (result.equalsIgnoreCase("success")) {
				if (!getAccountName().trim().equalsIgnoreCase("")
						&& getDateSearchType() == null) { // search
					// by
					// policy
					// number only
					try {
						setSearchOption("applied");
						searchList = new ArrayList<PolicyAdvancesInqAdvanceArea>();
						searchList.clear();
						for (int i = 0; i < advanceList.size(); i++) {
							if (advanceList.get(i).getPolicyNumber().trim()
									.equalsIgnoreCase(getAccountName())) {
								searchList.add(advanceList.get(i));
							}
						}
						policyAdvancesInq.getPolicyAdvancesInqAdvanceArea()
								.clear();
						policyAdvancesInq.getPolicyAdvancesInqAdvanceArea()
								.addAll(searchList);
					} catch (Exception e) {
						e.printStackTrace();

						String message = "Error ocurred while processing: "
								+ e.getMessage();
						FacesUtils.addErrorMessage(message);
						return "failure";
					}

				} else if (!getAccountName().equalsIgnoreCase("")
						&& getStartDate() != null) { // search
					// on
					// base
					// of
					// policy and date
					try {
						setSearchOption("applied");
						searchList = new ArrayList<PolicyAdvancesInqAdvanceArea>();
						searchList.clear();
						if (getEndDate().before(getStartDate())) { // no search
							// records
							// found
							policyAdvancesInq.getPolicyAdvancesInqAdvanceArea()
									.clear();
							return "success";
						} else {
							if (getDateSearchType().equalsIgnoreCase("E")) {
								for (int i = 0; i < advanceList.size(); i++) {
									if (advanceList.get(i).getPolicyNumber()
											.trim().equalsIgnoreCase(
													getAccountName())) {
										int a = advanceList.get(i)
												.getAdvanceEffectiveDate()
												.compareTo(getStartDate());
										int b = advanceList.get(i)
												.getAdvanceEffectiveDate()
												.compareTo(getEndDate());
										if (a >= 0 && b <= 0) {
											searchList.add(advanceList.get(i));
										}
									}
								}
							} else if (getDateSearchType()
									.equalsIgnoreCase("R")) {
								for (int i = 0; i < advanceList.size(); i++) {
									if (advanceList.get(i).getPolicyNumber()
											.trim().equalsIgnoreCase(
													getAccountName())) {
										int a = advanceList.get(i)
												.getScheduledRecoupmentDate()
												.compareTo(getStartDate());
										int b = advanceList.get(i)
												.getScheduledRecoupmentDate()
												.compareTo(getEndDate());
										if (a >= 0 && b <= 0) {
											searchList.add(advanceList.get(i));
										}
									}
								}
							}
						}
						policyAdvancesInq.getPolicyAdvancesInqAdvanceArea()
								.clear();
						policyAdvancesInq.getPolicyAdvancesInqAdvanceArea()
								.addAll(searchList);
					} catch (Exception e) {
						e.printStackTrace();

						String message = "Error ocurred while processing: "
								+ e.getMessage();
						FacesUtils.addErrorMessage(message);
						return "failure";
					}
				} else if (getAccountName().trim().equalsIgnoreCase("")
						&& getStartDate() != null) { // search on date basis
					try {
						setSearchOption("applied");
						searchList = new ArrayList<PolicyAdvancesInqAdvanceArea>();
						searchList.clear();
						if (getEndDate().before(getStartDate())) {
							policyAdvancesInq.getPolicyAdvancesInqAdvanceArea()
									.clear();
							return "success";
						} else {
							if (getDateSearchType().equalsIgnoreCase("E")) {
								for (int i = 0; i < advanceList.size(); i++) {
									int a = advanceList.get(i)
											.getAdvanceEffectiveDate()
											.compareTo(getStartDate());
									int b = advanceList.get(i)
											.getAdvanceEffectiveDate()
											.compareTo(getEndDate());
									if (a >= 0 && b <= 0) {
										searchList.add(advanceList.get(i));
									}
								}
							} else if (getDateSearchType()
									.equalsIgnoreCase("R")) {
								for (int i = 0; i < advanceList.size(); i++) {
									int a = advanceList.get(i)
											.getScheduledRecoupmentDate()
											.compareTo(getStartDate());
									int b = advanceList.get(i)
											.getScheduledRecoupmentDate()
											.compareTo(getEndDate());
									if (a >= 0 && b <= 0) {
										searchList.add(advanceList.get(i));
									}
								}
							}
						}
						policyAdvancesInq.getPolicyAdvancesInqAdvanceArea()
								.clear();
						policyAdvancesInq.getPolicyAdvancesInqAdvanceArea()
								.addAll(searchList);
					} catch (Exception e) {
						e.printStackTrace();

						String message = "Error ocurred while processing: "
								+ e.getMessage();
						FacesUtils.addErrorMessage(message);
						return "failure";
					}
				}
			}
		}
		return "success";
	}

	private String validate() {
		// none of the search parameter is input
		if (getAccountName().trim().equalsIgnoreCase("")
				&& getStartDate() == null && getEndDate() == null) { 
			FacesUtils.addErrorMessage("accountName",errorUtil.getMessage("no_pol_no_or_dtes"));
			return "failure";
		}
		if (getDateSearchType() != null) {
			if (getDateSearchType().equalsIgnoreCase("E")
					|| getDateSearchType().equalsIgnoreCase("R")) {
				if (getStartDate() == null && getEndDate() == null) {
					FacesUtils.addErrorMessage("startDate",	errorUtil.getMessage("invalid_strt_dte_end_dte"));
					return "failure";
				}
				if (getStartDate() != null && getEndDate() == null) {
					FacesUtils.addErrorMessage("startDate",	errorUtil.getMessage("invalid_end_dte"));
					return "failure";
				}
				if (getStartDate() == null && getEndDate() != null) {
					FacesUtils.addErrorMessage("startDate",	errorUtil.getMessage("invalid_strt_dte"));
					return "failure";
				}
			}
		}
		return "success";
	}
}
