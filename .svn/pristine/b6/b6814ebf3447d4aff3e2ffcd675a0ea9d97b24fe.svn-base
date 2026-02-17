package com.csc.fsg.life.webapp.pplus.organization;

import java.util.Calendar;
import java.util.logging.Logger;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.arch.service.OfficeService;
import com.csc.fsg.life.pplus.arch.service.PolicyProducerChangeService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.office.bo.AgencyCB;
import com.csc.fsg.life.pplus.producer.bo.AgentMassChange;
import com.csc.fsg.life.pplus.producer.bo.AgentName;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/**
 * Basic backing bean for the MassProducerOfficeChange event.
 */
public class MassProducerOfficeChangeCustomBackingBean extends
		MassProducerOfficeChangeBackingBean {
	private static final Logger log = Logger.getLogger(MassProducerOfficeChangeCustomBackingBean.class.getName());
	private FacesErrorUtil errorUtil = null;
	private Object pendingEventTrxObject;

	public Object getPendingEventTrxObject() {
		return pendingEventTrxObject;
	}

	public void setPendingEventTrxObject(Object trxObj) {
		pendingEventTrxObject = trxObj;
	}

	private Object errorEventTrxObject;

	public Object getErrorEventTrxObject() {
		return errorEventTrxObject;
	}

	public void setErrorEventTrxObject(Object trxObj) {
		errorEventTrxObject = trxObj;
	}

	public MassProducerOfficeChangeCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.pplus.organization.MassProducerOfficeChangeCustom");
	}

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @throws BusinessException
	 *             If there is an exception during initialization.
	 */
	public void init() throws BusinessException {
		if (isInitialized())
			return;

		/**
		 * To avoid rendering of unwanted Summary Bar, clear context
		 */
		((PPlusUserContext)getUserContext()).clearContext();	
		super.init();

		initAgentMassChangeBO();

		if (operation == null)
			setOperation("ADD");

		if (getPendingEventTrxObject() != null || getErrorEventTrxObject() != null) {
			operation = "Pending_Events";
			if (getErrorEventTrxObject() != null)
				agentMassChange = (AgentMassChange) getErrorEventTrxObject();
			else
				agentMassChange = (AgentMassChange) getPendingEventTrxObject();
			String newAgentId = agentMassChange
					.getAgentMassChangeTransactionInformation().getNewAgentId();
			String oldAgentId = agentMassChange
					.getAgentMassChangeTransactionInformation().getOldAgentId();
			String newAgentProfile = agentMassChange
					.getAgentMassChangeTransactionInformation()
					.getNewAgentProfile();
			String oldAgentProfile = agentMassChange
					.getAgentMassChangeTransactionInformation()
					.getOldAgentProfile();
			String oldServicingAgentId = agentMassChange
					.getAgentMassChangeTransactionInformation()
					.getOldServicingAgentId();
			String newServicingAgentId = agentMassChange
					.getAgentMassChangeTransactionInformation()
					.getNewServicingAgentId();

			if (newAgentId != null && !newAgentId.equals("")
					&& oldAgentId != null && !oldAgentId.equals("")
					&& newAgentProfile != null && !newAgentProfile.equals("")
					&& oldAgentProfile != null && !oldAgentProfile.equals("")) {
				typeOfChng = "1";
				if (agentMassChange.getAgentMassChangeTransactionInformation()
						.getReplacementHierInd().equalsIgnoreCase("Y"))
					setReplacementHierInd(true);
				else
					setReplacementHierInd(false);
			} else if (oldServicingAgentId != null
					&& newServicingAgentId != null
					&& !oldServicingAgentId.equals("")
					&& !newServicingAgentId.equals("")) {
				typeOfChng = "2";
			} else
				typeOfChng = "3";

			setOperation("UPDATE");
			if (agentMassChange.getReversalCode().equalsIgnoreCase("R"))
				setReversalCode(true);
			else
				setReversalCode(false);
		}

	}

	private void initAgentMassChangeBO() throws CopyObjectException,
			BusinessObjectException {
		agentMassChange = (AgentMassChange) getBean("agentMassChange");
		agentMassChange.init(getUserContext());
		agentMassChange.setCompanyCode(getUserContext().getCompanyCode());
		typeOfChng = "1";
	}

	public String verify_1() {
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		ServiceParam param = buildServiceParam();
		try {
			if (getTypeOfChng().equalsIgnoreCase("1")) {
				String newAgentId = agentMassChange
						.getAgentMassChangeTransactionInformation()
						.getNewAgentId();
				String oldAgentId = agentMassChange
						.getAgentMassChangeTransactionInformation()
						.getOldAgentId();
				String newAgentProfile = agentMassChange
						.getAgentMassChangeTransactionInformation()
						.getNewAgentProfile();
				String oldAgentProfile = agentMassChange
						.getAgentMassChangeTransactionInformation()
						.getOldAgentProfile();
				inquiryRequest
						.setCompanyCode(getUserContext().getCompanyCode());

				// Inquire for NewAgentName
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(
						newAgentId, 10));
				inquiryRequest.setAgentProfile(newAgentProfile);

				AgentName agtName = (AgentName) ((PolicyProducerChangeService) getService("policyProducerChangeService"))
						.inquireAgentName(param, inquiryRequest);
				setNewAgentName(buildAgentDisplayName(agtName));

				// Inquire for OldAgentName
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(
						oldAgentId, 10));
				inquiryRequest.setAgentProfile(oldAgentProfile);

				agtName = (AgentName) ((PolicyProducerChangeService) getService("policyProducerChangeService"))
						.inquireAgentName(param, inquiryRequest);
				setOldAgentName(buildAgentDisplayName(agtName));
			}

			else if (getTypeOfChng().equalsIgnoreCase("2")) {
				String oldServicingAgentId = agentMassChange
						.getAgentMassChangeTransactionInformation()
						.getOldServicingAgentId();
				String newServicingAgentId = agentMassChange
						.getAgentMassChangeTransactionInformation()
						.getNewServicingAgentId();

				/* Processing Inquiry to fetch old/new Servicing Producers name */
				inquiryRequest
						.setCompanyCode(getUserContext().getCompanyCode());
				// Begin ** SPR 106 ** VA ** 7/29/2008 ** Rel 8.02
				// Service ser =
				// getService("producerTemplateMaintenanceInitService");
				// if (ser instanceof ProducerTemplateMaintenanceInitService) {
				// ProducerTemplateMaintenanceInitService agentService =
				// (ProducerTemplateMaintenanceInitService) ser;
				//					
				// inquiryRequest.setAgentId(DAOUtils.getJustifiedString(newServicingAgentId,
				// 10));
				// AgentPersonal agtPrsnl =
				// (AgentPersonal)agentService.inquire(param, inquiryRequest);
				Service ser = getService("producerTemplateAddInitService");
				if (ser instanceof ProducerTemplateAddInitService) {
					ProducerTemplateAddInitService agentService = (ProducerTemplateAddInitService) ser;

					inquiryRequest.setAgentId(DAOUtils.getJustifiedString(
							newServicingAgentId, 10));
					AgentPersonal agtPrsnl = (AgentPersonal) agentService
							.inquireAgent(param, inquiryRequest);
					// End ** SPR 106 ** VA ** 7/29/2008 ** Rel 8.02
					if (agtPrsnl.getSexCode().equalsIgnoreCase("E"))
						setNewServicingAgentName(agtPrsnl.getCorporateName());
					else
						setNewServicingAgentName(agtPrsnl.getFirstName() + " "
								+ agtPrsnl.getLastName());

					inquiryRequest.setAgentId(DAOUtils.getJustifiedString(
							oldServicingAgentId, 10));
					// Begin ** SPR 106 ** VA ** 7/29/2008 ** Rel 8.02
					// agtPrsnl = (AgentPersonal)agentService.inquire(param,
					// inquiryRequest);
					agtPrsnl = (AgentPersonal) agentService.inquireAgent(param,
							inquiryRequest);
					// End ** SPR 102 ** VA ** 7/29/2008 ** Rel 8.02
					if (agtPrsnl.getSexCode().equalsIgnoreCase("E"))
						setOldServicingAgentName(agtPrsnl.getCorporateName());
					else
						setOldServicingAgentName(agtPrsnl.getFirstName() + " "
								+ agtPrsnl.getLastName());
				}
			}

			else if (getTypeOfChng().equalsIgnoreCase("3")) {
				String oldServicingAgency = agentMassChange
						.getAgentMassChangeTransactionInformation()
						.getOldServicingAgency();
				String newServicingAgency = agentMassChange
						.getAgentMassChangeTransactionInformation()
						.getNewServicingAgency();

				/* Processing Inquiry to fetch old/new Servicing Agency name */

				inquiryRequest
						.setCompanyCode(getUserContext().getCompanyCode());

				inquiryRequest.setAgencyId(DAOUtils.getJustifiedString(
						newServicingAgency, 6));
				AgencyCB agency = (AgencyCB) ((OfficeService) getService("officeService"))
						.inquire(param, inquiryRequest);
				setNewServicingAgencyName(agency.getAgencyName());

				inquiryRequest.setAgencyId(DAOUtils.getJustifiedString(
						oldServicingAgency, 6));
				agency = (AgencyCB) ((OfficeService) getService("officeService"))
						.inquire(param, inquiryRequest);
				setOldServicingAgencyName(agency.getAgencyName());

			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
					"transaction_error", e.getMessage()));
			saveMessages();

			return "failure";

		}

		return "success";
	}

	// this is action for 'verify' button click, in Selection Criteria Area
	public String verify_2() {
		AgentName agtName;
		AgentPersonal agtPersonal;
		String agentId = agentMassChange
				.getAgentMassChangeTransactionInformation().getAgentId();
		String agentProfile = agentMassChange
				.getAgentMassChangeTransactionInformation().getAgentProfile();
		String servicingAgent = agentMassChange
				.getAgentMassChangeTransactionInformation().getServicingAgent();
		String servicingAgency = agentMassChange
				.getAgentMassChangeTransactionInformation()
				.getServicingAgency();
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		ServiceParam param = buildServiceParam();

		try {
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());

			if (agentId.trim().length() != 0
					&& agentProfile.trim().length() != 0) {
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId,
						10));
				inquiryRequest.setAgentProfile(agentProfile);
				agtName = (AgentName) ((PolicyProducerChangeService) getService("policyProducerChangeService"))
						.inquireAgentName(param, inquiryRequest);
				setAgentName(buildAgentDisplayName(agtName));
			} else {
				setAgentName("");
			}

			if (servicingAgent.trim().length() != 0) {
				// Begin ** SPR 106 ** VA ** 7/29/2008 ** Rel 8.02
				// Service ser =
				// getService("producerTemplateMaintenanceInitService");
				// if (ser instanceof ProducerTemplateMaintenanceInitService) {
				// ProducerTemplateMaintenanceInitService agentService =
				// (ProducerTemplateMaintenanceInitService) ser;
				// inquiryRequest.setAgentId(DAOUtils.getJustifiedString(servicingAgent,
				// 10));
				//					
				// agtPersonal = (AgentPersonal)agentService.inquire(param,
				// inquiryRequest);

				Service ser = getService("producerTemplateAddInitService");
				if (ser instanceof ProducerTemplateAddInitService) {
					ProducerTemplateAddInitService agentService = (ProducerTemplateAddInitService) ser;
					inquiryRequest.setAgentId(DAOUtils.getJustifiedString(
							servicingAgent, 10));

					agtPersonal = (AgentPersonal) agentService.inquireAgent(
							param, inquiryRequest);
					// End ** SPR 106 ** VA ** 7/29/2008 ** Rel 8.02
					if (agtPersonal.getSexCode().equalsIgnoreCase("E"))
						setServicingAgentName(agtPersonal.getCorporateName());
					else
						setServicingAgentName(agtPersonal.getLastName());
				}
			} else {
				setServicingAgentName("");
			}

			if (servicingAgency.trim().length() != 0) {
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(
						servicingAgency, 6));
				AgencyCB agency = (AgencyCB) ((OfficeService) getService("officeService"))
						.inquire(param, inquiryRequest);
				setServicingAgencyName(agency.getAgencyName());
			} else {
				setServicingAgencyName("");
			}

		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
					"transaction_error", e.getMessage()));
			saveMessages();
			return "failure";
		}
		return "success";
	}

	public String processSubmit() {
		// delegate to business service for add processing
		try {
			if (validate().equalsIgnoreCase("fail"))
				return FacesUtils.getCurrentViewId();
			ServiceParam param = buildServiceParam();
			PPlusUserContext pplusContext = (PPlusUserContext) (getUserContext());

			preSubmitHook(pplusContext);
			// Start ** SPR 102 ** VA ** 7/28/2008 ** Rel 8.02
			if (operation.equals("ADD")) {
				justifyFields();
				agentMassChange.setActionInd("A");
				getMassProducerOfficeChangeService()
						.add(param, agentMassChange);
			} else {
				justifyFields();
				agentMassChange.setActionInd("R");
				getMassProducerOfficeChangeService().update(param,
						agentMassChange);
				/*ITSR- 33937; AR 160694 changes start*/
				String userName = "UNKNOWN";
		        try {
		            userName = getUserContext().getUserId().toUpperCase();
		            log.info("User Name in PolicyProducerChangeCustomBackingBean - preSubmitHook(): "+ userName);
		        }
		        catch (Exception e) {
		            e.printStackTrace();
		        }
		        agentMassChange.setOriginatorCode(userName);
				
				 RtrxModel rtrxModel = (RtrxModel)getBean("rtrxModel");
					rtrxModel.setCompanyCd(agentMassChange.getCompanyCode());
					rtrxModel.setPolicyNum(DAOUtils.getJustifiedString(agentMassChange.getPolicyNumber(), 15));
					rtrxModel.setAgentId(DAOUtils.getJustifiedString(agentMassChange.getAgentId().trim(), 10));
					rtrxModel.setAgentProfile(agentMassChange.getAgentProfile());
					rtrxModel.setTrxCd(agentMassChange.getTrxCode());
					rtrxModel.setEffDtR(agentMassChange.getOrigEffectiveDate());
					if (agentMassChange.getOrigEffectiveDate() == null) {
						Calendar nullDate = Calendar.getInstance();
						nullDate.set(Calendar.YEAR, 1);
						nullDate.set(Calendar.MONTH, 0);
						nullDate.set(Calendar.DAY_OF_MONTH, 1);
						rtrxModel.setEffDtR(nullDate.getTime());
					}
					rtrxModel.setDtProcessed(agentMassChange.getDateProcessed().intValue());
					
					long millis = System.currentTimeMillis();
					Calendar c = Calendar.getInstance();
					c.setTimeInMillis(millis);	
					int hours = c.get(Calendar.HOUR_OF_DAY);
					int minutes = c.get(Calendar.MINUTE);
					int seconds = c.get(Calendar.SECOND);
					
					String min = String.valueOf(minutes);
					String sec = String.valueOf(seconds);
					if(minutes < 10)
						min = "0" + String.valueOf(minutes);
					if(seconds < 10)
						sec = "0" + String.valueOf(seconds);
						 
					String time = String.valueOf(hours)+ min + sec + "9";
					log.info("time:::"+Integer.parseInt(time));
					
					rtrxModel.setTimeProcessed(Integer.parseInt(time));
					rtrxModel.setErrArea(agentMassChange.getAgentMassChangeErrorCode().get(0).getErrorCode());
					rtrxModel.setCovSeqNo(agentMassChange.getCoverageSequenceNo());
					rtrxModel.setTrxAmt(agentMassChange.getTrxAmount());
					rtrxModel.setGroupProcessInd(agentMassChange.getGroupProcessIndicator());
					rtrxModel.setOriginatorCd(userName);
					rtrxModel.setOnlineDelRevInd(agentMassChange.getActionInd());
					
					getMassProducerOfficeChangeService().updateTrxFromRtrx(rtrxModel, getUserContext());
					
					log.info("Originator_CD Value in DB updated PolicyProducerChangeCustomBackingBean - updateCoverageAdd : "+ userName);
				/*ITSR- 33937; AR 160694 changes end*/
			}
			// End ** SPR 102 ** VA ** 7/28/2008 ** Rel 8.02
			FacesUtils.resetManagedBean("MassProducerOfficeChangeBackingBean");

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil
					.getMessage("transaction_successful"));

			initAgentMassChangeBO();

		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
					"transaction_error", e.getMessage()));
			saveMessages();
			return "failure";
		}

		return FacesUtils.getCurrentViewId();
	}

	private void justifyFields() throws BusinessObjectException {

		if (agentMassChange.getAgentMassChangeTransactionInformation()
				.getAgentId() != null
				&& !agentMassChange.getAgentMassChangeTransactionInformation()
						.getAgentId().equalsIgnoreCase(""))
			agentMassChange.getAgentMassChangeTransactionInformation()
					.setAgentId(
							DAOUtils.getJustifiedString(agentMassChange
									.getAgentMassChangeTransactionInformation()
									.getAgentId().trim(), 10));

		if (agentMassChange.getAgentMassChangeTransactionInformation()
				.getServicingAgency() != null
				&& !agentMassChange.getAgentMassChangeTransactionInformation()
						.getServicingAgency().equalsIgnoreCase(""))
			agentMassChange.getAgentMassChangeTransactionInformation()
					.setServicingAgency(
							DAOUtils.getJustifiedString(agentMassChange
									.getAgentMassChangeTransactionInformation()
									.getServicingAgency(), 6));

		if (agentMassChange.getAgentMassChangeTransactionInformation()
				.getServicingAgent() != null
				&& !agentMassChange.getAgentMassChangeTransactionInformation()
						.getServicingAgent().equalsIgnoreCase(""))
			agentMassChange.getAgentMassChangeTransactionInformation()
					.setServicingAgent(
							DAOUtils.getJustifiedString(agentMassChange
									.getAgentMassChangeTransactionInformation()
									.getServicingAgent(), 10));

		if (agentMassChange.getAgentMassChangeTransactionInformation()
				.getPolicyFromNumber() != null
				&& !agentMassChange.getAgentMassChangeTransactionInformation()
						.getPolicyFromNumber().equalsIgnoreCase(""))
			agentMassChange.getAgentMassChangeTransactionInformation()
					.setPolicyFromNumber(
							DAOUtils.getJustifiedString(agentMassChange
									.getAgentMassChangeTransactionInformation()
									.getPolicyFromNumber(), 15));

		if (agentMassChange.getAgentMassChangeTransactionInformation()
				.getPolicyThruNumber() != null
				&& !agentMassChange.getAgentMassChangeTransactionInformation()
						.getPolicyThruNumber().equalsIgnoreCase(""))
			agentMassChange.getAgentMassChangeTransactionInformation()
					.setPolicyThruNumber(
							DAOUtils.getJustifiedString(agentMassChange
									.getAgentMassChangeTransactionInformation()
									.getPolicyThruNumber(), 15));
	}

	private String validate() {
		String validationResult = "pass";
		if (agentMassChange.getEffectiveDate() == null) {
			FacesUtils.addErrorMessage("agentMassChangeEffectiveDate",
					errorUtil.getMessage("no_eff_date"));
			validationResult = "fail";
		}
		if (agentMassChange.getAgentMassChangeTransactionInformation()
				.getPolicyThruDate() == null
				&& agentMassChange.getAgentMassChangeTransactionInformation()
						.getPolicyFromDate() != null) {
			FacesUtils
					.addErrorMessage(
							"agentMassChangeAgentMassChangeTransactionInformationPolicyThruDate",
							errorUtil.getMessage("no_pol_num_to_dte"));
			validationResult = "fail";
		}
		if (agentMassChange.getAgentMassChangeTransactionInformation()
				.getPolicyFromDate() == null
				&& agentMassChange.getAgentMassChangeTransactionInformation()
						.getPolicyThruDate() != null) {
			FacesUtils
					.addErrorMessage(
							"agentMassChangeAgentMassChangeTransactionInformationPolicyFromDate",
							errorUtil.getMessage("no_pol_num_from_dte"));
			validationResult = "fail";
		}
		if (agentMassChange.getAgentMassChangeTransactionInformation()
				.getPolicyThruDate() != null
				&& agentMassChange.getAgentMassChangeTransactionInformation()
						.getPolicyFromDate() != null) {
			if (agentMassChange.getAgentMassChangeTransactionInformation()
					.getPolicyThruDate().before(
							agentMassChange
									.getAgentMassChangeTransactionInformation()
									.getPolicyFromDate())) {
				FacesUtils
						.addErrorMessage(
								"agentMassChangeAgentMassChangeTransactionInformationPolicyThruDate",
								errorUtil.getMessage("pol_dte_to_bef_frm"));
				validationResult = "fail";
			}
		}
		if (validateMainSelectionCriteria().equalsIgnoreCase("fail"))
			validationResult = "fail";
		if (!verify_1().equalsIgnoreCase("success")) {
			validationResult = "fail";
		}
		if (!verify_2().equalsIgnoreCase("success")) {
			validationResult = "fail";
		}

		return validationResult;
	}

	// This will validate the main selection criteria ;
	private String validateMainSelectionCriteria() {
		if (getTypeOfChng().equalsIgnoreCase("1")) {
			if (agentMassChange.getAgentMassChangeTransactionInformation()
					.getOldAgentId().trim().length() == 0
					|| agentMassChange
							.getAgentMassChangeTransactionInformation()
							.getOldAgentId() == null
					|| agentMassChange
							.getAgentMassChangeTransactionInformation()
							.getOldAgentProfile().trim().length() == 0
					|| agentMassChange
							.getAgentMassChangeTransactionInformation()
							.getOldAgentProfile() == null) {
				setOldAgentName("");
				setNewAgentName("");
				FacesUtils
						.addErrorMessage(
								"agentMassChangeAgentMassChangeTransactionInformationOldAgent",
								errorUtil.getMessage("no_curr_prod_pro"));
				return "fail";
			}
			if (agentMassChange.getAgentMassChangeTransactionInformation()
					.getNewAgentId().trim().length() == 0
					|| agentMassChange
							.getAgentMassChangeTransactionInformation()
							.getNewAgentId() == null
					|| agentMassChange
							.getAgentMassChangeTransactionInformation()
							.getNewAgentProfile().trim().length() == 0
					|| agentMassChange
							.getAgentMassChangeTransactionInformation()
							.getNewAgentProfile() == null) {
				setOldAgentName("");
				setNewAgentName("");
				FacesUtils
						.addErrorMessage(
								"agentMassChangeAgentMassChangeTransactionInformationNewAgentId",
								errorUtil.getMessage("no_new_prod_pro"));
				return "fail";
			}

			String oldAgentID = agentMassChange
					.getAgentMassChangeTransactionInformation().getOldAgentId();
			String newAgentID = agentMassChange
					.getAgentMassChangeTransactionInformation().getNewAgentId();
			String oldAgentProfile = agentMassChange
					.getAgentMassChangeTransactionInformation()
					.getOldAgentProfile();
			String newAgentProfile = agentMassChange
					.getAgentMassChangeTransactionInformation()
					.getNewAgentProfile();

			if (oldAgentID.concat(oldAgentProfile).equalsIgnoreCase(
					newAgentID.concat(newAgentProfile))) {
				FacesUtils
						.addErrorMessage(
								"agentMassChangeAgentMassChangeTransactionInformationOldAgent",
								errorUtil.getMessage("curr_new_same"));
				return "fail";
			}
			if (agentMassChange.getAgentMassChangeTransactionInformation()
					.getAgentId().trim().length() == 0
					&& agentMassChange
							.getAgentMassChangeTransactionInformation()
							.getAgentProfile().trim().length() != 0) {
				FacesUtils
						.addErrorMessage(
								"agentMassChangeAgentMassChangeTransactionInformationAgentId",
								errorUtil.getMessage("no_prod"));
				return "fail";
			}
			if (agentMassChange.getAgentMassChangeTransactionInformation()
					.getAgentId().trim().length() != 0
					|| agentMassChange
							.getAgentMassChangeTransactionInformation()
							.getAgentProfile().trim().length() != 0) {
				if (agentMassChange.getAgentMassChangeTransactionInformation()
						.getAgentId().trim().length() != 0
						&& !agentMassChange
								.getAgentMassChangeTransactionInformation()
								.getOldAgentId()
								.trim()
								.equalsIgnoreCase(
										agentMassChange
												.getAgentMassChangeTransactionInformation()
												.getAgentId().trim())) {
					FacesUtils
							.addErrorMessage(
									"agentMassChangeAgentMassChangeTransactionInformationAgentId",
									errorUtil
											.getMessage("curr_serv_prod_id_diff"));
					return "fail";
				}
				if (agentMassChange.getAgentMassChangeTransactionInformation()
						.getAgentProfile().trim().length() != 0
						&& !agentMassChange
								.getAgentMassChangeTransactionInformation()
								.getOldAgentProfile()
								.trim()
								.equalsIgnoreCase(
										agentMassChange
												.getAgentMassChangeTransactionInformation()
												.getAgentProfile().trim())) {
					FacesUtils
							.addErrorMessage(
									"agentMassChangeAgentMassChangeTransactionInformationAgentProfile",
									errorUtil
											.getMessage("curr_serv_prod_prof_diff"));
					return "fail";
				}
			}
		} else if (getTypeOfChng().equalsIgnoreCase("2")) {
			if (agentMassChange.getAgentMassChangeTransactionInformation()
					.getOldServicingAgentId().trim().length() == 0
					|| agentMassChange
							.getAgentMassChangeTransactionInformation()
							.getOldServicingAgentId() == null) {
				setOldServicingAgentName("");
				setNewServicingAgentName("");
				FacesUtils
						.addErrorMessage(
								"agentMassChangeAgentMassChangeTransactionInformationOldServicingAgentId",
								errorUtil.getMessage("no_curr_ser_prod"));
				return "fail";
			}
			if (agentMassChange.getAgentMassChangeTransactionInformation()
					.getNewServicingAgentId().trim().length() == 0
					|| agentMassChange
							.getAgentMassChangeTransactionInformation()
							.getNewServicingAgentId() == null) {
				setOldServicingAgentName("");
				setNewServicingAgentName("");
				FacesUtils
						.addErrorMessage(
								"agentMassChangeAgentMassChangeTransactionInformationNewServicingAgentId",
								errorUtil.getMessage("no_new_ser_prod"));
				return "fail";
			}
			if (agentMassChange.getAgentMassChangeTransactionInformation()
					.getServicingAgent().trim().length() != 0) {
				if (!agentMassChange
						.getAgentMassChangeTransactionInformation()
						.getOldServicingAgentId()
						.trim()
						.equalsIgnoreCase(
								agentMassChange
										.getAgentMassChangeTransactionInformation()
										.getServicingAgent().trim())) {
					FacesUtils
							.addErrorMessage(
									"agentMassChangeAgentMassChangeTransactionInformationServicingAgent",
									errorUtil.getMessage("curr_ser_agt_diff"));
					return "fail";

				}
			}

		} else if (getTypeOfChng().equalsIgnoreCase("3")) {
			if (agentMassChange.getAgentMassChangeTransactionInformation()
					.getOldServicingAgency().trim().length() == 0
					|| agentMassChange
							.getAgentMassChangeTransactionInformation()
							.getOldServicingAgency() == null) {
				setOldServicingAgencyName("");
				setNewServicingAgencyName("");
				FacesUtils
						.addErrorMessage(
								"agentMassChangeAgentMassChangeTransactionInformationOldServicingAgency",
								errorUtil.getMessage("no_curr_ser_agncy"));
				return "fail";
			}
			if (agentMassChange.getAgentMassChangeTransactionInformation()
					.getNewServicingAgency().trim().length() == 0
					|| agentMassChange
							.getAgentMassChangeTransactionInformation()
							.getNewServicingAgency() == null) {
				setOldServicingAgencyName("");
				setNewServicingAgencyName("");
				FacesUtils
						.addErrorMessage(
								"agentMassChangeAgentMassChangeTransactionInformationNewServicingAgency",
								errorUtil.getMessage("no_new_ser_agncy"));
				return "fail";
			}
		}

		return "pass";
	}

	private void preSubmitHook(PPlusUserContext context)
			throws BusinessException {
		InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
		ServiceParam param = buildServiceParam();
		AgentName agtName;
		inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
		if (getReversalCode())
			agentMassChange.setReversalCode("R");
		else
			agentMassChange.setReversalCode(" ");

		if (getReplacementHierInd())
			agentMassChange.getAgentMassChangeTransactionInformation()
					.setReplacementHierInd("Y");
		else
			agentMassChange.getAgentMassChangeTransactionInformation()
					.setReplacementHierInd("N");

		if (getTypeOfChng().equalsIgnoreCase("1")) {
			String newAgentId = agentMassChange
					.getAgentMassChangeTransactionInformation().getNewAgentId();
			String oldAgentId = agentMassChange
					.getAgentMassChangeTransactionInformation().getOldAgentId();

			// Inquire for NewAgentName
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(newAgentId,
					10));

			agtName = (AgentName) ((PolicyProducerChangeService) getService("policyProducerChangeService"))
					.inquireAgentName(param, inquiryRequest);

			if (agtName.getSexCode().equalsIgnoreCase("E"))
				agentMassChange
						.getAgentMassChangeTransactionInformation()
						.setNewAgentName(
								agtName.getCorporateName().length() > 5 ? agtName
										.getCorporateName().substring(0, 5)
										: agtName.getCorporateName());
			else
				agentMassChange.getAgentMassChangeTransactionInformation()
						.setNewAgentName(
								agtName.getLastName().length() > 5 ? agtName
										.getLastName().substring(0, 5)
										: agtName.getLastName());

			// Inquire for OldAgentName
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(oldAgentId,
					10));

			agtName = (AgentName) ((PolicyProducerChangeService) getService("policyProducerChangeService"))
					.inquireAgentName(param, inquiryRequest);
			if (agtName.getSexCode().equalsIgnoreCase("E"))
				agentMassChange
						.getAgentMassChangeTransactionInformation()
						.setOldAgentName(
								agtName.getCorporateName().length() > 5 ? agtName
										.getCorporateName().substring(0, 5)
										: agtName.getCorporateName());
			else
				agentMassChange.getAgentMassChangeTransactionInformation()
						.setOldAgentName(
								agtName.getLastName().length() > 5 ? agtName
										.getLastName().substring(0, 5)
										: agtName.getLastName());

			if (getReplacementHierInd())
				agentMassChange.getAgentMassChangeTransactionInformation()
						.setReplacementHierInd("Y");
			else
				agentMassChange.getAgentMassChangeTransactionInformation()
						.setReplacementHierInd("N");

		}

		else if (getTypeOfChng().equalsIgnoreCase("2")) {
			String oldServicingAgentId = agentMassChange
					.getAgentMassChangeTransactionInformation()
					.getOldServicingAgentId();
			String newServicingAgentId = agentMassChange
					.getAgentMassChangeTransactionInformation()
					.getNewServicingAgentId();

			/* Processing Inquiry to fetch old/new Servicing Producers name */

			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(
					newServicingAgentId, 10));
			agtName = (AgentName) ((PolicyProducerChangeService) getService("policyProducerChangeService"))
					.inquireAgentName(param, inquiryRequest);
			if (agtName.getSexCode().equalsIgnoreCase("E"))
				agentMassChange
						.getAgentMassChangeTransactionInformation()
						.setOldAgentName(
								agtName.getCorporateName().length() > 5 ? agtName
										.getCorporateName().substring(0, 5)
										: agtName.getCorporateName());
			else
				agentMassChange.getAgentMassChangeTransactionInformation()
						.setOldAgentName(
								agtName.getLastName().length() > 5 ? agtName
										.getLastName().substring(0, 5)
										: agtName.getLastName());

			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(
					oldServicingAgentId, 10));
			agtName = (AgentName) ((PolicyProducerChangeService) getService("policyProducerChangeService"))
					.inquireAgentName(param, inquiryRequest);
			if (agtName.getSexCode().equalsIgnoreCase("E"))
				agentMassChange
						.getAgentMassChangeTransactionInformation()
						.setOldAgentName(
								agtName.getCorporateName().length() > 5 ? agtName
										.getCorporateName().substring(0, 5)
										: agtName.getCorporateName());
			else
				agentMassChange.getAgentMassChangeTransactionInformation()
						.setOldAgentName(
								agtName.getLastName().length() > 5 ? agtName
										.getLastName().substring(0, 5)
										: agtName.getLastName());
			agentMassChange.getAgentMassChangeTransactionInformation()
					.setReplacementHierInd("");
		}

		else if (getTypeOfChng().equalsIgnoreCase("3")) {
			String oldServicingAgency = agentMassChange
					.getAgentMassChangeTransactionInformation()
					.getOldServicingAgency();
			String newServicingAgency = agentMassChange
					.getAgentMassChangeTransactionInformation()
					.getNewServicingAgency();

			/* Processing Inquiry to fetch old/new Servicing Agency name */

			inquiryRequest.setAgencyId(DAOUtils.getJustifiedString(
					newServicingAgency, 6));
			AgencyCB agency = (AgencyCB) ((OfficeService) getService("officeService"))
					.inquire(param, inquiryRequest);
			agentMassChange.getAgentMassChangeTransactionInformation()
					.setOldAgentName(
							agency.getAgencyName().length() > 5 ? agency
									.getAgencyName().substring(0, 5) : agency
									.getAgencyName());

			inquiryRequest.setAgencyId(DAOUtils.getJustifiedString(
					oldServicingAgency, 6));
			agency = (AgencyCB) ((OfficeService) getService("officeService"))
					.inquire(param, inquiryRequest);
			agentMassChange.getAgentMassChangeTransactionInformation()
					.setOldAgentName(
							agency.getAgencyName().length() > 5 ? agency
									.getAgencyName().substring(0, 5) : agency
									.getAgencyName());
			agentMassChange.getAgentMassChangeTransactionInformation()
					.setReplacementHierInd("");
		}

		agentMassChange.setTrxCode("CPM");

	}

	public void resetFields(ValueChangeEvent event)
			throws BusinessObjectException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		agentMassChange = (AgentMassChange) getBean("agentMassChange");
		agentMassChange.init(getUserContext());
		agentMassChange.setCompanyCode(getUserContext().getCompanyCode());

		setOriginationDate(null);
		setOldAgentName("");
		setNewAgentName("");
		setReplacementHierInd(false);
		setOldServicingAgentName("");
		setNewServicingAgentName("");
		setOldServicingAgencyName("");
		setNewServicingAgencyName("");
		setAgentName("");
		setServicingAgentName("");
		setServicingAgencyName("");
		setReversalCode(false);

		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(
						FacesContext.getCurrentInstance(), null, "mass_office");
		FacesContext.getCurrentInstance().renderResponse();
	}

	// begin ** SPR 103 ** VA ** 7/28/2008 ** Rel 8.02
	/**
	 * Reset the page to its initial state
	 */
	public String processCancel() {
		if (super.isInitialized() && operation.equals("ADD")) {
			FacesUtils.resetManagedBean("MassProducerOfficeChangeBackingBean");
		}
		return "mass_office";
	}

	// end ** SPR 103 ** VA ** 7/28/2008 ** Rel 8.02
	// Start ** SPR 102 ** VA ** 7/28/2008 ** Rel 8.02
	public String processDelete() {
		try {
			ServiceParam param = buildServiceParam();
			PPlusUserContext pplusContext = (PPlusUserContext) (getUserContext());
			preSubmitHook(pplusContext);
			agentMassChange = (AgentMassChange) getPendingEventTrxObject();
			agentMassChange.setTrxCode("CPM");
			agentMassChange.setActionInd("D");
			getMassProducerOfficeChangeService().update(param, agentMassChange);
			FacesUtils.resetManagedBean("MassProducerOfficeChangeBackingBean");
			((PPlusUserContext) getUserContext())
					.setMassOfficeFromPending_ErrorEvent(false);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil
					.getMessage("deletion_pending"));

			initAgentMassChangeBO();
		} catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}
		return "success";
	}

	// end ** SPR 102 ** VA ** 7/28/2008 ** Rel 8.02

	/**
	 * @return The information in the given <em>name</em>, formatted for
	 *         display.
	 */
	private String buildAgentDisplayName(AgentName name) {
		if (name.getSexCode().equalsIgnoreCase("E"))
			return name.getCorporateName();

		String firstName = name.getFirstName();
		String lastName = name.getLastName();

		StringBuffer buf = new StringBuffer();

		if (StringUtils.hasText(name.getFirstName())) {
			buf.append(firstName.trim());
			buf.append(' ');
		}

		if (StringUtils.hasText(lastName))
			buf.append(lastName.trim());

		return buf.toString();
	}
}