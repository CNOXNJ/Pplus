package com.csc.fsg.life.webapp.pplus.producer;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.TreeMap;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.faces.model.SelectItem;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.config.ApplicationEnvironmentBean;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.AppointmentAuthorization;
import com.csc.fsg.life.pplus.arch.bo.AppointmentLoaModel;
import com.csc.fsg.life.pplus.arch.bo.AppointmentLoaModelImpl;
import com.csc.fsg.life.pplus.arch.bo.ApptModel;
import com.csc.fsg.life.pplus.arch.bo.ApptModelImpl;
import com.csc.fsg.life.pplus.arch.bo.ApptloaModel;
import com.csc.fsg.life.pplus.arch.bo.ApptloaModelImpl;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprModelImpl;
import com.csc.fsg.life.pplus.arch.bo.LicenseModel;
import com.csc.fsg.life.pplus.arch.bo.LicenseModelImpl;
import com.csc.fsg.life.pplus.arch.bo.LicloaModel;
import com.csc.fsg.life.pplus.arch.bo.LicloaModelImpl;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.TobdoModel;
import com.csc.fsg.life.pplus.arch.service.AuthorizationAppointmentService;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.arch.service.ProducerAuthorizationLicenseService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AppointmentRecord;
import com.csc.fsg.life.pplus.producer.bo.ProducerAppointmentLoaSegment;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/**
 * Modification ENH905B
 */

public class AuthorizationAppointmentCustomBackingBean extends
		AuthorizationAppointmentBackingBean {

	private String mstrCpyCode;
	private String mstrAgentId;
	private FacesErrorUtil errorUtil = null;
	private String payNameCode;
	private List<LicloaModel> apptLoa = null;
	private List<SelectItem> modalApptLoa;
	private List<SelectItem> ApptLoa;
	private Timestamp timeStampAppt;
	private Timestamp timeStampApptLoa;
	private static String treeState = "";
	private static String treeStatCmpy = "";
	private static String treeLoa = "";
	private static String treeApptType = "";
	private static String treeTermDate = ""; 
	private List<SelectItem> stateCodeAppt;
	private String serviceResult = "fail"; 
	private Boolean speceficLoaStatus;
	private String statCompnyCode_Specefic_Loa;
	private String apptType_Specefic_Loa;
	private String stateCode_Specific_Loa;
	private List<ProducerAppointmentLoaSegment> appointmentLoaList = new ArrayList<ProducerAppointmentLoaSegment>();
	
	/**
	 * Default constructor.
	 */
	public AuthorizationAppointmentCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.pplus.producer.AuthorizationAppointmentCustom");
	}

	public void init() throws BusinessException {
		// Call framework first.
		if(getCaFcStatus()!=null&&ans!=null){
			if(getCaFcStatus().equalsIgnoreCase("CA")&&ans.equalsIgnoreCase("yes"))
			{
				setCaFcStatus("");
				processSubmit();
				appointmentAuthorization.clear();
				inquireAppointments();
			}
		}
		if (isInitialized())
			return;

		super.init();
		speceficLoaStatus=false;
		loaStatus=false;
		setAction(" ");
		
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Producer producer = context.getCurrentProducer();
		AprModel requestData = (AprModelImpl) getBean("aprModel");

		requestData.setCompanyCode(producer.getCompanyCode());
		requestData.setAgentId(DAOUtils.getJustifiedString(producer
				.getProducerId().trim().toUpperCase(), 10));
		AprModel aprModel = ((DetailedSearchService) getService("detailedSearchService"))
				.inquireAPRByCompanyCodeAgentId(requestData,
						(PPlusUserContext) getUserContext());

		mstrCpyCode = aprModel.getMstrCompanyCode();
		mstrAgentId = DAOUtils.getJustifiedString(aprModel.getMstrAgentId()
				.trim().toUpperCase(), 10);
		payNameCode = aprModel.getPayNameCode();

		if (operation == null || operation.equalsIgnoreCase(""))
			setOperation("INQUIRY");

		appointmentRecord = (AppointmentRecord) getBean("appointmentRecord");
		appointmentRecord.init(getUserContext());

		if (operation.equalsIgnoreCase("INQUIRY")) {
// SHK
			setCheckActive(false);
// SHK
// SHK 11/10/2011 121975
			if (context.getUserIdE().equals("CheckActive")) {
				setCheckActive(true);
				context.setUserIdE(context.encrypt(context.getUserId()));
			}
// SHK 11/10/2011 121975
			inquireAppointments();
		}
	}

	/**
	 * Inquires the index
	 * 
	 * @return
	 * @throws BusinessObjectException
	 */
	private String inquireAppointments() throws BusinessObjectException {
		// delegate to business service for fetch processing
		try {
			
			producerAppointmentLoaSegment = (ProducerAppointmentLoaSegment) getBean("producerAppointmentLoaSegment");
			AppointmentLoaModel requestData = (AppointmentLoaModelImpl) getBean("appointmentLoaModel");
			requestData.setMstrCompanyCode(mstrCpyCode);
			requestData.setMstrAgentId(mstrAgentId);
// SHK
			String stateCode = ((PPlusUserContext) getUserContext()).getLicenseStateCode();
			if (stateCode == null) {
				stateCode = "";
			}
			stateCode = stateCode.trim();
// SHK
			List<AppointmentLoaModel> indexList = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
			.selectListFromAppointmentLoa(requestData,
					(PPlusUserContext) getUserContext());
			for (AppointmentLoaModel row : indexList) {
// SHK
				if (!stateCode.equals("")) {
					if (!stateCode.equals(row.getStateCode().trim())) {
						continue;
					}
				}
// SHK
				AppointmentAuthorization appointmentAuthorizationObj = (AppointmentAuthorization) getBean("appointmentAuthorization");
				appointmentAuthorizationObj.setStateCode(row.getStateCode());
				appointmentAuthorizationObj.setStatutoryCompanyCode(row
						.getStatCompanyCode());
				appointmentAuthorizationObj.setAppointmentType(row
						.getApptType());
				appointmentAuthorizationObj.setLOA(row.getLoaCode());
				appointmentAuthorizationObj.setApptEffectiveDate(row
						.getApptLoaEffDate());
				if (row.getApptLoaTermDate().compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd"))==0)
				    {		
		    	    appointmentAuthorizationObj.setApptTermDate(null);
				    }
		        else{
		    	     appointmentAuthorizationObj.setApptTermDate(row.getApptLoaTermDate());
		     	    }				
				
				appointmentAuthorizationObj.setApptStatus(row
						.getApptLoaStatus());
				appointmentAuthorizationObj.setCorporateAgentId(row.getCorporateAgentId());
				appointmentAuthorizationObj.setApptLastChgOper(row.getLastChgOperator());
				appointmentAuthorizationObj.setApptLastChgDate(row.getLastChangeDte());
				appointmentAuthorizationObj.setApptUserArea(row.getUserArea());
				appointmentAuthorizationObj.setLoaTermReason(row.getLoaTermReason());
				appointmentAuthorizationObj.setLoaLastChgOper(row.getLastChangeOper());
				appointmentAuthorizationObj.setLoaLastChgDate(row.getLoaLastChangeDte());
				appointmentAuthorizationObj.setLoaUserArea(row.getLoaUserArea());
				appointmentAuthorizationObj.setApptTimestamp(row.getTimeStamp());
				appointmentAuthorizationObj.setLoaTimestamp(row.getLoaTimeStamp());
// SHK
				appointmentAuthorizationObj.setLoaRenewalDate(row.getLoaRenewalDt());
// SHK
				if (getCheckActive() == true
						&& FacesUtils.getSessionAttribute("selectedTreeChild") == null) {
					if (row.getApptLoaTermDate().after(new Date()))
						appointmentAuthorization.add(appointmentAuthorizationObj);
				} else
					appointmentAuthorization.add(appointmentAuthorizationObj);
			}

			if (FacesUtils.getSessionAttribute("selectedTreeChild") != null) {
				String treeString = FacesUtils.getSessionAttribute(
						"selectedTreeChild").toString();

				List<String> str = new ArrayList<String>();
				if (treeString.length() > 1) {
					while (treeString.indexOf("-") != -1) {
						int i = treeString.indexOf("-");
						str.add(treeString.substring(0, i));
						treeString = treeString.substring(i + 1);
					}
				}
				str.add(treeString);

				treeState = str.get(0);
				treeStatCmpy = str.get(2);
				treeLoa = str.get(3);
				treeApptType = str.get(4);
				treeTermDate = str.get(7);

				for (int i = 0; i < indexList.size(); i++) {
					AppointmentLoaModel model=indexList.get(i);
					if (model.getStateCode().trim().equalsIgnoreCase(treeState)
							&& model.getStatCompanyCode().equalsIgnoreCase(
									treeStatCmpy)
							&& model.getLoaCode().equalsIgnoreCase(treeLoa)
							&& model.getApptType().equalsIgnoreCase(
									treeApptType)
							&& DateHelper.toFormattedString(model.getApptLoaTermDate()).equals(treeTermDate)) {
						setAppointmentAuthorizationSelectedRows("AppointmentAuthorization_"
								+ i);
						stateCodeAppt = SelectHelper.setUpSelectItem(getUserContext(), getProducerAppointmentLoaSegment(), "stateCode", getProducerAppointmentLoaSegment().getStateCode());
						producerAppointmentLoaSegment.setStateCode(model.getStateCode());
						producerAppointmentLoaSegment.setStatutoryCompanyCode(model.getStatCompanyCode());
						producerAppointmentLoaSegment.setAppointmentType(model.getApptType());
						producerAppointmentLoaSegment.setAloaCode(model.getLoaCode());
						producerAppointmentLoaSegment.setAloaEffectiveDate(model.getApptLoaEffDate());
						producerAppointmentLoaSegment.setAloaApptStatus(model.getApptLoaStatus());
						producerAppointmentLoaSegment.setAloaTerminationDate(model.getApptLoaTermDate());
						producerAppointmentLoaSegment.setAloaTerminationReason(model.getLoaTermReason());
						producerAppointmentLoaSegment.setUserArea(model.getLoaUserArea());
						
						producerAppointmentLoaSegment.setLastChangeDate(model.getLoaLastChangeDte());
						producerAppointmentLoaSegment.setLastChangeOperator(model.getLastChangeOper());
// SHK
						producerAppointmentLoaSegment.setLoaRenewalDt(model.getLoaRenewalDt());
// SHK
						appointmentRecord = (AppointmentRecord) getBean("appointmentRecord");
						appointmentRecord.setCorporateAgentId(model.getCorporateAgentId());
						appointmentRecord.setUserArea(model.getUserArea());
						appointmentRecord.setLastChangeDate(model.getLastChangeDte());
						appointmentRecord.setLastChangeOperator(model.getLastChgOperator());
						timeStampAppt = model.getTimeStamp();
						timeStampApptLoa=model.getLoaTimeStamp();
					}
				}
				setOperation("UPDATE");
				FacesUtils.setSessionAttribute("selectedTreeChild", null);
			}

		} catch (Exception e) {
			e.printStackTrace();
			String message = e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}
		return "success";
	}

	/**
	 * Inquires the Details fields
	 * 
	 * @param <TimeStamp>
	 * @param appointmentAuthorization
	 * @return
	 * @throws BusinessObjectException
	 */
	public <TimeStamp> String fetchDetails(
			AppointmentAuthorization appointmentAuthorization)
			throws BusinessObjectException {
		// delegate to business service for fetch processing
		stateCodeAppt = SelectHelper.setUpSelectItem(getUserContext(), getProducerAppointmentLoaSegment(), "stateCode", getProducerAppointmentLoaSegment().getStateCode());
			producerAppointmentLoaSegment.setStateCode(appointmentAuthorization.getStateCode());
			producerAppointmentLoaSegment.setStatutoryCompanyCode(appointmentAuthorization.getStatutoryCompanyCode());
			producerAppointmentLoaSegment.setAppointmentType(appointmentAuthorization.getAppointmentType());
			producerAppointmentLoaSegment.setAloaCode(appointmentAuthorization.getLOA());
			producerAppointmentLoaSegment.setAloaEffectiveDate(appointmentAuthorization.getApptEffectiveDate());
			producerAppointmentLoaSegment.setAloaApptStatus(appointmentAuthorization.getApptStatus());
			producerAppointmentLoaSegment.setAloaTerminationDate(getAppointmentAuthorizationSelectedObject().getApptTermDate());
			producerAppointmentLoaSegment.setAloaTerminationReason(appointmentAuthorization.getLoaTermReason());
			producerAppointmentLoaSegment.setUserArea(appointmentAuthorization.getLoaUserArea());
			producerAppointmentLoaSegment.setLastChangeDate(appointmentAuthorization.getLoaLastChgDate());
			producerAppointmentLoaSegment.setLastChangeOperator(appointmentAuthorization.getLoaLastChgOper());
// SHK
			producerAppointmentLoaSegment.setLoaRenewalDt(appointmentAuthorization.getLoaRenewalDate());
// SHK
			appointmentRecord = (AppointmentRecord) getBean("appointmentRecord");
			appointmentRecord.setCorporateAgentId(appointmentAuthorization.getCorporateAgentId());
			appointmentRecord.setUserArea(appointmentAuthorization.getApptUserArea());
			appointmentRecord.setLastChangeDate(appointmentAuthorization.getApptLastChgDate());
			appointmentRecord.setLastChangeOperator(appointmentAuthorization.getApptLastChgOper());
			timeStampAppt = appointmentAuthorization.getApptTimestamp();
			timeStampApptLoa=appointmentAuthorization.getLoaTimestamp();
		
		return "success";
	}

	/**
	 * Invoked when the selected row is changed
	 * 
	 * @param event
	 * @throws ServiceManagerException
	 * @throws BusinessException
	 */
	public void appointmentAuthorizationSelectedRowChanged(
			ValueChangeEvent event) throws ServiceManagerException,
			BusinessException {

		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (getAppointmentAuthorizationSelectedObject() != null){
			setOperation("UPDATE");
		fetchDetails(getAppointmentAuthorizationSelectedObject());
		setTerminatedCaFc("");
		setUpdateCaFc("");
		
		//checks if the appointment is terminated with CA or FC
			if(getAppointmentAuthorizationSelectedObject().getApptTermDate()!=null){//checks if the record is terminated
				ApptloaModel requestData = (ApptloaModelImpl) getBean("apptloaModel");
				requestData.setMstrCompanyCode(mstrCpyCode);
				requestData.setMstrAgentId(mstrAgentId);
				requestData
						.setStateCode(getAppointmentAuthorizationSelectedObject()
								.getStateCode());
				requestData
						.setStatCompanyCode(getAppointmentAuthorizationSelectedObject()
								.getStatutoryCompanyCode());
				requestData
						.setApptType(getAppointmentAuthorizationSelectedObject()
								.getAppointmentType());
				requestData.setLoaCode(getAppointmentAuthorizationSelectedObject().getLOA());
				
					requestData.setApptLoaTermDt(getAppointmentAuthorizationSelectedObject().getApptTermDate());
					ApptloaModel apptloaModel = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
					.getApptloaDetails(requestData,
							(PPlusUserContext) getUserContext());
				
				if(apptloaModel!=null)
					if(apptloaModel.getLoaTermReason().equalsIgnoreCase("CA")||apptloaModel.getLoaTermReason().equalsIgnoreCase("FC"))
						setTerminatedCaFc("yes");
			}
				
				//checks if the producer is terminated with CA or FC 
				PPlusUserContext context = (PPlusUserContext) getUserContext();
				Producer producer = context.getCurrentProducer();
				AprModel requestAPR = (AprModelImpl) getBean("aprModel");
				requestAPR.setCompanyCode(producer.getCompanyCode());
				requestAPR.setAgentId(DAOUtils.getJustifiedString(producer
						.getProducerId().trim().toUpperCase(), 10));
				AprModel aprModel = ((DetailedSearchService) getService("detailedSearchService"))
				.inquireAPRByCompanyCodeAgentId(requestAPR,
						(PPlusUserContext) getUserContext());
				if(aprModel.getTermReasonCode().equalsIgnoreCase("CA")||aprModel.getTermReasonCode().equalsIgnoreCase("FC"))
				{
					setTerminatedCaFc("yes");
				}
				//Checks if the license is terminated with CA or FC
				List<LicloaModel> licloaList = getLoaList();
				
				for(int i=0;i<licloaList.size();i++)
				{	
					if(licloaList.get(i).getTermLoaReason().equalsIgnoreCase("CA")||licloaList.get(i).getTermLoaReason().equalsIgnoreCase("FC"))
						setTerminatedCaFc("yes");
				}
				
				//Checks if the agreement is terminated with CA orFC
				AcrModel acrMod = (AcrModel)getBean("acrModel");
				acrMod.init(getUserContext());
				
				acrMod.setAgentId(DAOUtils.getJustifiedString(producer
						.getProducerId().trim().toUpperCase(), 10));
				acrMod.setCompanyCode(getUserContext().getCompanyCode());

				List<AcrModel> acrRecords=((ClassicSearchService)getService("classicSearchService")).selectListFromACR(acrMod, getUserContext());
				for(int i=0;i<acrRecords.size();i++)
				{
					if(acrRecords.get(i).getTerminationReason().equalsIgnoreCase("CA")||acrRecords.get(i).getTerminationReason().equalsIgnoreCase("FC"))
						setTerminatedCaFc("yes");
				}
		}

		if (event.getNewValue() == "") {
			setAppointmentAuthorizationSelectedRows(String.valueOf(event
					.getOldValue()));
		}

		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null,
						"APPOINTMENTS");

		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Adds the appointment and calls addLoa function to add Loa
	 * 
	 * @return
	 */
	private void addAppointment() throws Exception {

		// delegate to business service for add processing
		if(!getAction().equalsIgnoreCase("B")){
			appointmentRecord.setMstrAgentId(mstrAgentId);
			appointmentRecord.setMstrCompanyCode(mstrCpyCode);
			appointmentRecord.setStateCode(producerAppointmentLoaSegment
					.getStateCode());
			appointmentRecord
					.setStatutoryCompanyCode(producerAppointmentLoaSegment
							.getStatutoryCompanyCode());
			appointmentRecord.setAppointmentType(producerAppointmentLoaSegment
					.getAppointmentType());
			appointmentRecord.setRecordType("APPT");
			
			if (action.equalsIgnoreCase("A")&&(!producerAppointmentLoaSegment
					.getAppointmentType().equalsIgnoreCase("S"))) {
				apptLoa = getLoaList();
				
				for (int i = 0; i < apptLoa.size(); i++){
					ProducerAppointmentLoaSegment	 appointmentLOA = (ProducerAppointmentLoaSegment) getBean("producerAppointmentLoaSegment");
					 appointmentLOA.setMstrCompanyCode(mstrCpyCode);
					 appointmentLOA.setMstrAgentId(mstrAgentId);
					 appointmentLOA.setStateCode(producerAppointmentLoaSegment.getStateCode());
					 appointmentLOA.setStatutoryCompanyCode(producerAppointmentLoaSegment.getStatutoryCompanyCode());
					 appointmentLOA.setAppointmentType(producerAppointmentLoaSegment.getAppointmentType());
					 appointmentLOA.setAloaTerminationDate(DateHelper.parseDate9s(
							"99999999", "yyyyMMdd"));
					 appointmentLOA.setUserArea(producerAppointmentLoaSegment.getUserArea());
					 appointmentLOA.setAloaEffectiveDate(producerAppointmentLoaSegment.getAloaEffectiveDate());
					 appointmentLOA.setAloaApptStatus(producerAppointmentLoaSegment.getAloaApptStatus());
// SHK
					 appointmentLOA.setLoaRenewalDt(producerAppointmentLoaSegment.getLoaRenewalDt());
// SHK
					 if(apptLoa.get(i).getLicLoaTermDt().after(new Date())){
						appointmentLOA.setAloaCode(apptLoa.get(i)
								.getLicenseLoa());
						appointmentLOA.setRecordType("APPTLOA");
						appointmentLoaList.add(appointmentLOA);
					}
				}
			}
		}
		if(appointmentLoaList.size()==0&&(!producerAppointmentLoaSegment
				.getAppointmentType().equalsIgnoreCase("S")))
		{	
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_loas"));
			serviceResult="fail";
			return;
		}
		ServiceParam param = buildServiceParam();
		getAuthorizationAppointmentService().addAppointments(param,
				appointmentRecord,appointmentLoaList);
		setCaFcStatus("");
		serviceResult="success";
	}

	/**
	 * Adds Loa Records
	 * 
	 * @return
	 */
	private void addLoa() throws Exception {

		// delegate to business service for add processing
		ServiceParam param = buildServiceParam();
		producerAppointmentLoaSegment.setMstrAgentId(mstrAgentId);
		producerAppointmentLoaSegment.setMstrCompanyCode(mstrCpyCode);

	 if (action.equalsIgnoreCase("B")) {
			getAuthorizationAppointmentService().addLoas(param,
					producerAppointmentLoaSegment);
		}
		if (action.equalsIgnoreCase("G")) {
			producerAppointmentLoaSegment
					.setStateCode(getAppointmentAuthorizationSelectedObject()
							.getStateCode());
			producerAppointmentLoaSegment
					.setStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
							.getStatutoryCompanyCode());
			producerAppointmentLoaSegment
					.setAppointmentType(getAppointmentAuthorizationSelectedObject()
							.getAppointmentType());
			producerAppointmentLoaSegment.setAloaTerminationDate(DateHelper.parseDate9s(
					"99999999", "yyyyMMdd"));
			producerAppointmentLoaSegment.setRecordType("APPTLOA");
			getAuthorizationAppointmentService().addLoas(param,
					producerAppointmentLoaSegment);
		}
		// transaction processed successfully
		serviceResult="success";
	}

	/**
	 * Updates the appointment
	 * 
	 * @return
	 */
	private void updateAppointment() throws Exception {

		ServiceParam param = buildServiceParam();
		appointmentRecord.setMstrAgentId(mstrAgentId);
		appointmentRecord.setMstrCompanyCode(mstrCpyCode);
		appointmentRecord
				.setStateCode(getAppointmentAuthorizationSelectedObject()
						.getStateCode());
		appointmentRecord
				.setStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
						.getStatutoryCompanyCode());
// SHK 09/28/2011 121719
		appointmentRecord.setNewStatCompany(getProducerAppointmentLoaSegment().getStatutoryCompanyCode());
// SHK 09/28/2011 121719
		appointmentRecord
				.setAppointmentType(getAppointmentAuthorizationSelectedObject()
						.getAppointmentType());
		appointmentRecord.setTimeStamp(format(timeStampAppt, timeStampAppt.getNanos()));
		appointmentRecord.setRecordType("APPT");
		getAuthorizationAppointmentService().updateAppointments(param,
				appointmentRecord,appointmentLoaList);

		serviceResult="success";
	}

	/**
	 * Updates an loa Record
	 * 
	 * @return
	 */
	private void updateLoa() throws Exception {

		ServiceParam param = buildServiceParam();
		// setting record's old value
		producerAppointmentLoaSegment.setOldMstrAgentId(mstrAgentId);
		producerAppointmentLoaSegment.setOldMstrCompanyCode(mstrCpyCode);
		producerAppointmentLoaSegment
				.setOldStateCode(getAppointmentAuthorizationSelectedObject()
						.getStateCode());
		producerAppointmentLoaSegment
				.setOldStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
						.getStatutoryCompanyCode());
		producerAppointmentLoaSegment
				.setOldAppointmentType(getAppointmentAuthorizationSelectedObject()
						.getAppointmentType());
		producerAppointmentLoaSegment
				.setOldAloaCode(getAppointmentAuthorizationSelectedObject()
						.getLOA());
		if(getAppointmentAuthorizationSelectedObject()
						.getApptTermDate()==null)
			producerAppointmentLoaSegment
			.setOldAloaTerminationDate(DateHelper
					.parseDate9s("99999999", "yyyyMMdd"));
		else
			producerAppointmentLoaSegment
				.setOldAloaTerminationDate(getAppointmentAuthorizationSelectedObject()
						.getApptTermDate());

		// setting record's new value
		producerAppointmentLoaSegment.setMstrAgentId(mstrAgentId);
		producerAppointmentLoaSegment.setMstrCompanyCode(mstrCpyCode);
		producerAppointmentLoaSegment
				.setStateCode(getAppointmentAuthorizationSelectedObject()
						.getStateCode());
		producerAppointmentLoaSegment
				.setStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
						.getStatutoryCompanyCode());
		producerAppointmentLoaSegment
				.setAppointmentType(getAppointmentAuthorizationSelectedObject()
						.getAppointmentType());
		producerAppointmentLoaSegment
				.setAloaCode(getAppointmentAuthorizationSelectedObject()
						.getLOA());
		if (producerAppointmentLoaSegment.getAloaTerminationDate() == null)
			producerAppointmentLoaSegment.setAloaTerminationDate(DateHelper.parseDate9s(
					"99999999", "yyyyMMdd"));
		producerAppointmentLoaSegment.setTimeStamp(format(timeStampApptLoa, timeStampApptLoa.getNanos()));

		producerAppointmentLoaSegment.setRecordType("APPTLOA");
		if(producerAppointmentLoaSegment.getAloaApptStatus().equalsIgnoreCase("A")){
			producerAppointmentLoaSegment.setAloaTerminationDate(DateHelper.parseDate9s(
					"99999999", "yyyyMMdd"));
			producerAppointmentLoaSegment.setAloaTerminationReason("");
		}
		getAuthorizationAppointmentService().updateLoas(param,
				producerAppointmentLoaSegment);
		producerAppointmentLoaSegment.setMstrAgentId(mstrAgentId);
		setCaFcStatus("");
		setTerminatedCaFc("");
		setUpdateCaFc("");
		serviceResult="success";
	}

	/**
	 * Terminates t he appointment and the associated loa's
	 * 
	 * @return
	 */
	private String terminateAppointment() {
		try {

			ServiceParam param = buildServiceParam();
			ApptloaModel requestData = (ApptloaModelImpl) getBean("apptloaModel");
			requestData.setMstrAgentId(mstrAgentId);
			requestData.setMstrCompanyCode(mstrCpyCode);
			requestData
					.setStateCode(getAppointmentAuthorizationSelectedObject()
							.getStateCode());
			requestData
					.setStatCompanyCode(getAppointmentAuthorizationSelectedObject()
							.getStatutoryCompanyCode());
			requestData.setApptType(getAppointmentAuthorizationSelectedObject()
					.getAppointmentType());
			// Inquires the number of loas corresponding to a particular appointment
	
			List<ApptloaModel> loaList = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
					.getAppointmentIndex(requestData,
							(PPlusUserContext) getUserContext());
			
			for (ApptloaModel loa : loaList) {
				if (loa.getApptLoaStatus().equalsIgnoreCase("A")&& (loa.getApptLoaEffDt().equals(producerAppointmentLoaSegment.getAloaTerminationDate()) || loa.getApptLoaEffDt().before(producerAppointmentLoaSegment.getAloaTerminationDate()))) {

					ApptloaModel requestDataAppt = (ApptloaModelImpl) getBean("apptloaModel");

					requestDataAppt.setMstrCompanyCode(mstrCpyCode);
					requestDataAppt.setMstrAgentId(mstrAgentId);
					requestDataAppt
							.setStateCode(getAppointmentAuthorizationSelectedObject()
									.getStateCode());
					requestDataAppt
							.setStatCompanyCode(getAppointmentAuthorizationSelectedObject()
									.getStatutoryCompanyCode());
					requestDataAppt
							.setApptType(getAppointmentAuthorizationSelectedObject()
									.getAppointmentType());
					requestDataAppt.setLoaCode(loa.getLoaCode());
					requestDataAppt.setApptLoaTermDt(DateHelper.parseDate9s(
							"99999999", "yyyyMMdd"));
					//fetching details to the loa record to fetch the timestamp
					ApptloaModel apptloaModel = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
							.getApptloaDetails(requestDataAppt,
									(PPlusUserContext) getUserContext());
					ProducerAppointmentLoaSegment	 appointmentLOA = (ProducerAppointmentLoaSegment) getBean("producerAppointmentLoaSegment");
					
					appointmentLOA.setMstrAgentId(mstrAgentId);
					appointmentLOA.setMstrCompanyCode(mstrCpyCode);
					appointmentLOA
					.setStateCode(getAppointmentAuthorizationSelectedObject()
							.getStateCode());
					appointmentLOA
							.setStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
									.getStatutoryCompanyCode());
					appointmentLOA
							.setAppointmentType(getAppointmentAuthorizationSelectedObject()
									.getAppointmentType());
					appointmentLOA.setAloaCode(loa.getLoaCode());
					appointmentLOA.setAloaApptStatus("T");
					appointmentLOA.setTimeStamp(format(apptloaModel.getTimeStamp(), apptloaModel.getTimeStamp().getNanos()));
// SHK
					appointmentLOA.setLoaRenewalDt(loa.getLoaRenewalDt());
// SHK
					appointmentLOA.setRecordType("APPTLOA");
					
					appointmentLOA.setAloaTerminationDate(producerAppointmentLoaSegment.getAloaTerminationDate());
					appointmentLOA.setAloaTerminationReason(producerAppointmentLoaSegment.getAloaTerminationReason());
					appointmentLOA.setAloaEffectiveDate(getAppointmentAuthorizationSelectedObject().getApptEffectiveDate());
// SHK 11/3/2011 123947
					appointmentLOA.setAloaEffectiveDate(apptloaModel.getApptLoaEffDt());
// SHK 11/3/2011 123947
					appointmentLOA.setUserArea(producerAppointmentLoaSegment.getUserArea());
					// setting record's old value
					appointmentLOA.setOldMstrAgentId(mstrAgentId);
					appointmentLOA.setOldMstrCompanyCode(mstrCpyCode);
					appointmentLOA
							.setOldStateCode(getAppointmentAuthorizationSelectedObject()
									.getStateCode());
					appointmentLOA
							.setOldStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
									.getStatutoryCompanyCode());
					appointmentLOA
							.setOldAppointmentType(getAppointmentAuthorizationSelectedObject()
									.getAppointmentType());
					appointmentLOA.setOldAloaCode(loa.getLoaCode());
					appointmentLOA.setOldAloaTerminationDate(DateHelper
							.parseDate9s("99999999", "yyyyMMdd"));
					
					appointmentLoaList.add(appointmentLOA);
				}
			}
			
			//Checking if there is any change in the Appointment record.
			ApptModel requestApptData = (ApptModelImpl) getBean("apptModel");
			requestApptData.setMstrCompanyCode(mstrCpyCode);
			requestApptData.setMstrAgentId(mstrAgentId);
			requestApptData.setStateCode(getAppointmentAuthorizationSelectedObject()
					.getStateCode());
			requestApptData.setStatCompanyCode(getAppointmentAuthorizationSelectedObject()
					.getStatutoryCompanyCode());
			requestApptData.setApptType(getAppointmentAuthorizationSelectedObject()
					.getAppointmentType());
			ApptModel apptModel = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
					.getApptDetails(requestApptData,
							(PPlusUserContext) getUserContext());
			String comments=apptModel.getUserArea();
			
			//updating appointment
			appointmentRecord.setMstrAgentId(mstrAgentId);
			appointmentRecord.setMstrCompanyCode(mstrCpyCode);
			appointmentRecord
					.setStateCode(getAppointmentAuthorizationSelectedObject()
							.getStateCode());
			appointmentRecord
					.setStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
							.getStatutoryCompanyCode());
			appointmentRecord
					.setAppointmentType(getAppointmentAuthorizationSelectedObject()
							.getAppointmentType());
			appointmentRecord.setTimeStamp(format(timeStampAppt, timeStampAppt.getNanos()));
			appointmentRecord.setRecordType("APPT");
			
			//Service call
			if(!comments.equalsIgnoreCase(appointmentRecord.getUserArea()))
				getAuthorizationAppointmentService().updateAppointments(param,
						appointmentRecord,appointmentLoaList);
			else
				getAuthorizationAppointmentService().updateAppointments(param,appointmentLoaList);
			
			serviceResult="success";

		} catch (ServiceManagerException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			saveMessages();
			serviceResult="fail";
			return "failure";
		} catch (BusinessException e) {
			serviceResult="fail";
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (Exception e) {
			serviceResult="fail";
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
					"transaction_error", e.getMessage()));
			saveMessages();
			return "failure";
		}
		return "success";
	}

	/**
	 * Terminates an loa
	 * 
	 * @return
	 */
	private String terminateLoa() {
		try {
			// setting record's old value
 			producerAppointmentLoaSegment.setOldMstrAgentId(mstrAgentId);
			producerAppointmentLoaSegment.setOldMstrCompanyCode(mstrCpyCode);
			producerAppointmentLoaSegment
					.setOldStateCode(getAppointmentAuthorizationSelectedObject()
							.getStateCode());
			producerAppointmentLoaSegment
					.setOldStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
							.getStatutoryCompanyCode());
			producerAppointmentLoaSegment
					.setOldAppointmentType(getAppointmentAuthorizationSelectedObject()
							.getAppointmentType());
			producerAppointmentLoaSegment
					.setOldAloaCode(getAppointmentAuthorizationSelectedObject()
							.getLOA());
			if(getAppointmentAuthorizationSelectedObject()
					.getApptTermDate()==null)
				producerAppointmentLoaSegment
				
				.setOldAloaTerminationDate(DateHelper
						.parseDate9s("99999999", "yyyyMMdd"));
			else
			producerAppointmentLoaSegment
				.setOldAloaTerminationDate(getAppointmentAuthorizationSelectedObject()
							.getApptTermDate());
			// setting new values
			ServiceParam param = buildServiceParam();
			producerAppointmentLoaSegment.setMstrAgentId(mstrAgentId);
			producerAppointmentLoaSegment.setMstrCompanyCode(mstrCpyCode);
			producerAppointmentLoaSegment
					.setStateCode(getAppointmentAuthorizationSelectedObject()
							.getStateCode());
			producerAppointmentLoaSegment
					.setStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
							.getStatutoryCompanyCode());
			producerAppointmentLoaSegment
					.setAppointmentType(getAppointmentAuthorizationSelectedObject()
							.getAppointmentType());
			producerAppointmentLoaSegment
					.setAloaCode(getAppointmentAuthorizationSelectedObject()
							.getLOA());
			producerAppointmentLoaSegment.setAloaApptStatus("T");
			producerAppointmentLoaSegment.setTimeStamp(format(timeStampApptLoa, timeStampApptLoa.getNanos()));
// SHK
			producerAppointmentLoaSegment.setLoaRenewalDt(getAppointmentAuthorizationSelectedObject().getLoaRenewalDate());
// SHK
			producerAppointmentLoaSegment.setRecordType("APPTLOA");
			getAuthorizationAppointmentService().updateLoas(param,
					producerAppointmentLoaSegment);

			serviceResult="success";
		} catch (ServiceManagerException e) {
			serviceResult="fail";
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (BusinessException e) {
			serviceResult="fail";
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (Exception e) {
			serviceResult="fail";
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
					"transaction_error", e.getMessage()));
			saveMessages();
			return "failure";
		}
		return "success";
	}

	/**
	 * Deletes the selected appointment
	 * 
	 * @return
	 */
	private String deleteAppointment() {
		try {
			ServiceParam param = buildServiceParam();

			appointmentRecord.setMstrAgentId(mstrAgentId);
			appointmentRecord.setMstrCompanyCode(mstrCpyCode);
			appointmentRecord
					.setStateCode(getAppointmentAuthorizationSelectedObject()
							.getStateCode());
			appointmentRecord
					.setStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
							.getStatutoryCompanyCode());
			appointmentRecord
					.setAppointmentType(getAppointmentAuthorizationSelectedObject()
							.getAppointmentType());
			
			appointmentRecord.setRecordType("APPT");
			getAuthorizationAppointmentService().deleteAppointments(param,
					appointmentRecord);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			serviceResult="success";
		} catch (BusinessException e) {
			serviceResult="fail";
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (Exception e) {
			serviceResult="fail";
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
					"transaction_error", e.getMessage()));
			saveMessages();
			return "failure";
		}
		return "success";
	}

	/**
	 * Deletes the Loas
	 * 
	 * @return
	 */
	private void deleteLoa() throws Exception {
		// delegate to business service for update processing
		ApptloaModel requestData = (ApptloaModelImpl) getBean("apptloaModel");
		ServiceParam param = buildServiceParam();
		requestData.setMstrAgentId(mstrAgentId);
		requestData.setMstrCompanyCode(mstrCpyCode);
		requestData.setStateCode(getAppointmentAuthorizationSelectedObject()
				.getStateCode());
		requestData
				.setStatCompanyCode(getAppointmentAuthorizationSelectedObject()
						.getStatutoryCompanyCode());
		requestData.setApptType(getAppointmentAuthorizationSelectedObject()
				.getAppointmentType());

		// Inquires the number of loas corresponding to a particular
		// appointment
		List<ApptloaModel> loasList = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
				.getAppointmentIndex(requestData,
						(PPlusUserContext) getUserContext());

		producerAppointmentLoaSegment.setMstrAgentId(mstrAgentId);
		producerAppointmentLoaSegment.setMstrCompanyCode(mstrCpyCode);
		producerAppointmentLoaSegment
				.setStateCode(getAppointmentAuthorizationSelectedObject()
						.getStateCode());
		producerAppointmentLoaSegment
				.setStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
						.getStatutoryCompanyCode());
		producerAppointmentLoaSegment
				.setAppointmentType(getAppointmentAuthorizationSelectedObject()
						.getAppointmentType());
		producerAppointmentLoaSegment
				.setAloaCode(getAppointmentAuthorizationSelectedObject()
						.getLOA());
		if(getAppointmentAuthorizationSelectedObject()
						.getApptTermDate()==null)
			producerAppointmentLoaSegment
			.setAloaTerminationDate(DateHelper
					.parseDate9s("99999999", "yyyyMMdd"));
		else
		producerAppointmentLoaSegment
				.setAloaTerminationDate(getAppointmentAuthorizationSelectedObject()
						.getApptTermDate());
		producerAppointmentLoaSegment.setRecordType("APPTLOA");
		if (loasList.size() > 1 && getAction().equalsIgnoreCase("I")) {
			getAuthorizationAppointmentService().deleteLoas(
					producerAppointmentLoaSegment, param);
		} else if (loasList.size() == 1 && getAction().equalsIgnoreCase("I")){
			FacesUtils
					.addErrorMessage("Appointment should have atleast one loa");
			serviceResult="fail";
			return;
		}
		serviceResult="success";
	}
	/**
	 * Formats the time stamp
	 * @param date
	 * @return
	 */
	private String format(Date date , int nanos) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd-HH.mm.ss");
// SHK 136870 05/16/2013
		try {
// SHK 136870 05/16/2013
		return dateFormat.format(date) +  "." + String.valueOf(nanos).substring(0, 6);
// SHK 136870 05/16/2013
		} catch (Throwable t) {
			String s = String.valueOf(nanos);
			StringBuffer buf = new StringBuffer();
			for (int i = 0; i < (6 - s.length()); i++) {
				buf.append("0");
			}
			buf.append(s);
			return dateFormat.format(date) +  "." + buf.toString();
		}
// SHK 136870 05/16/2013
	}

	/**
	 * Invoked when Add Loa button is clicked
	 * 
	 * @return
	 */
	public String processAdd() {
		
		if (producerAppointmentLoaSegment.getAppointmentType().equalsIgnoreCase("S")||(getAppointmentAuthorizationSelectedObject()!=null&&
				getAppointmentAuthorizationSelectedObject().getAppointmentType().equalsIgnoreCase("S"))){
			
			FacesUtils.addErrorMessage("action", errorUtil
						.getMessage("act_not_allowed"));
		}
		if(FacesUtils.hasErrorMessages())
			return "fail";
		setOperation("ADD_SPECIFIC_LOA");
		List<LicloaModel> licList = getLoaList();
		List<String> apptLoaList = new ArrayList<String>();
		for (int i = 0; i < licList.size(); i++)
			if(apptLoa.get(i).getLicLoaTermDt().after(new Date()))
				apptLoaList.add(licList.get(i).getLicenseLoa());
		if(modalApptLoa!=null)
			modalApptLoa.clear();
		modalApptLoa = SelectHelper.setUpSelectItem(apptLoaList);
		setEffectiveDate(new Date());
		loaStatus=true;
		return "success";
	}

	/**
	 * Validates the user input
	 * 
	 * @return
	 * @throws BusinessException
	 */
	private Boolean validate() throws BusinessException {

		
		if (producerAppointmentLoaSegment.getAloaApptStatus().equalsIgnoreCase("T")) {

			if (action.equalsIgnoreCase("A")
					|| action.equalsIgnoreCase("B")) {
				FacesUtils.addErrorMessage(
						"producerAppointmentLoaSegmentAloaApptStatus", errorUtil
								.getMessage("C231"));
			}
		}

			if (producerAppointmentLoaSegment.getAloaApptStatus().equalsIgnoreCase("T")) {
				if (producerAppointmentLoaSegment.getAloaTerminationDate() == null) {
					FacesUtils.addErrorMessage(
							"producerAppointmentLoaSegmentAloaTerminationDate",
							errorUtil.getMessage("C067"));
				}
			}

			if (producerAppointmentLoaSegment.getAloaApptStatus().equalsIgnoreCase("T")) {
				if (producerAppointmentLoaSegment.getAloaTerminationReason().trim()
						.length() == 0) {
					FacesUtils.addErrorMessage(
							"producerAppointmentLoaSegmentAloaTerminationReason",
							errorUtil.getMessage("C755"));
				}
			}
			
			if(action.equalsIgnoreCase("E")||action.equalsIgnoreCase("F"))
			{
				if (producerAppointmentLoaSegment.getAloaTerminationReason().trim()
						.length() == 0) {
					FacesUtils.addErrorMessage(
							"producerAppointmentLoaSegmentAloaTerminationReason",
							errorUtil.getMessage("C755"));
				}
				if (producerAppointmentLoaSegment.getAloaTerminationDate() == null) {
					FacesUtils.addErrorMessage(
							"producerAppointmentLoaSegmentAloaTerminationDate",
							errorUtil.getMessage("C067"));
				}
			}

			if (producerAppointmentLoaSegment.getAloaTerminationDate() != null
					&& producerAppointmentLoaSegment.getAloaEffectiveDate() != null) {
				if (producerAppointmentLoaSegment.getAloaTerminationDate().before(
						producerAppointmentLoaSegment.getAloaEffectiveDate())) {
					FacesUtils.addErrorMessage(
							"producerAppointmentLoaSegmentAloaTerminationDate",
							errorUtil.getMessage("C071"));
				}
			}
		
		if (getAction().equalsIgnoreCase("A")
				|| (getAction().equalsIgnoreCase("B")&&speceficLoaStatus==false)) {
			if (producerAppointmentLoaSegment.getStateCode() == null
					|| producerAppointmentLoaSegment.getStateCode().trim().length() == 0) {
				FacesUtils.addErrorMessage("producerAppointmentLoaSegmentStateCode",
						errorUtil.getMessage("no_state"));

			}
			if ((getAction().equalsIgnoreCase("A")
					|| (getAction().equalsIgnoreCase("B")&&speceficLoaStatus==false))&&!(ans.equalsIgnoreCase("yes"))) {
				PPlusUserContext context = (PPlusUserContext) getUserContext();
				Producer producer = context.getCurrentProducer();
				AprModel requestData = (AprModelImpl) getBean("aprModel");
				requestData.setCompanyCode(producer.getCompanyCode());
				requestData.setAgentId(DAOUtils.getJustifiedString(producer
						.getProducerId().trim().toUpperCase(), 10));
				AprModel aprModel = ((DetailedSearchService) getService("detailedSearchService"))
				.inquireAPRByCompanyCodeAgentId(requestData,
						(PPlusUserContext) getUserContext());
				if(aprModel.getTermReasonCode().equalsIgnoreCase("CA")||aprModel.getTermReasonCode().equalsIgnoreCase("FC"))
				{
					setCaFcStatus("CA");
				}
				
				List<LicloaModel> licloaList = getLoaList();
				for(int i=0;i<licloaList.size();i++)
				{	
					if(licloaList.get(i).getTermLoaReason().equalsIgnoreCase("CA")||licloaList.get(i).getTermLoaReason().equalsIgnoreCase("FC"))
						setCaFcStatus("CA");
				}
				
				AcrModel acrMod = (AcrModel)getBean("acrModel");
				acrMod.init(getUserContext());
				
				acrMod.setAgentId(DAOUtils.getJustifiedString(producer
						.getProducerId().trim().toUpperCase(), 10));
				acrMod.setCompanyCode(getUserContext().getCompanyCode());

				List<AcrModel> acrRecords=((ClassicSearchService)getService("classicSearchService")).selectListFromACR(acrMod, getUserContext());
				for(int i=0;i<acrRecords.size();i++)
				{
					if(acrRecords.get(i).getTerminationReason().equalsIgnoreCase("CA")||acrRecords.get(i).getTerminationReason().equalsIgnoreCase("FC"))
						setCaFcStatus("CA");
				}
			}
			
			
			if (producerAppointmentLoaSegment.getAppointmentType() == null
					|| producerAppointmentLoaSegment.getAppointmentType().trim()
							.length() == 0) {
				FacesUtils.addErrorMessage(
						"producerAppointmentLoaSegmentAppointmentType", errorUtil
								.getMessage("no_appt"));
			}
		}
		if (getAction().equalsIgnoreCase("A")
				|| (getAction().equalsIgnoreCase("B")&&speceficLoaStatus==false)
				|| getAction().equalsIgnoreCase("D")) {
			if (producerAppointmentLoaSegment.getAloaApptStatus() == null
					|| producerAppointmentLoaSegment.getAloaApptStatus().trim().length() == 0) {
				FacesUtils.addErrorMessage(
						"producerAppointmentLoaSegmentAloaApptStatus", errorUtil
								.getMessage("no_status"));
			}
		}
		if(getAction().equalsIgnoreCase("G")){
			if(getStatus()== null||getStatus().trim().length()==0)
				FacesUtils.addErrorMessage(
						"status", errorUtil
								.getMessage("no_status"));
		}
		if (getAction().equalsIgnoreCase("A"))
		if (producerAppointmentLoaSegment.getAloaEffectiveDate() == null) {
			FacesUtils.addErrorMessage("producerAppointmentLoaSegmentAloaEffectiveDate",
					errorUtil.getMessage("no_eff_date"));
		}
		if ((getAction().equalsIgnoreCase("G")))
			if (getEffectiveDate() == null) {
				FacesUtils.addErrorMessage("effectiveDate",
						errorUtil.getMessage("no_eff_date"));
			}
		

		if (getAction().equalsIgnoreCase("F"))
			if (getAppointmentAuthorizationSelectedObject().getApptStatus()
					.equalsIgnoreCase("T"))
				FacesUtils.addErrorMessage("actionField", errorUtil
						.getMessage("act_not_allowed"));
		
		if(getAction().equalsIgnoreCase("E")&&!getAppointmentAuthorizationSelectedObject().getAppointmentType().equalsIgnoreCase("S"))
		{	
			ApptloaModel requestData = (ApptloaModelImpl) getBean("apptloaModel");
			requestData.setMstrCompanyCode(mstrCpyCode);
			requestData.setMstrAgentId(mstrAgentId);
			requestData.setMstrCompanyCode(mstrCpyCode);
			requestData.setMstrAgentId(mstrAgentId);
			requestData.setStateCode(getAppointmentAuthorizationSelectedObject().getStateCode());
			requestData.setStatCompanyCode(getAppointmentAuthorizationSelectedObject().getStatutoryCompanyCode());
			requestData.setApptType(getAppointmentAuthorizationSelectedObject().getAppointmentType());
			List<ApptloaModel> indexList = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
			.getAppointmentIndex(requestData,
					(PPlusUserContext) getUserContext());
			int check=0;
			for(int i=0;i<indexList.size();i++)
			{
				if(!indexList.get(i).getApptLoaStatus().equalsIgnoreCase("T"))
					check++;
			}
			if(check==0)
			
				FacesUtils.addErrorMessage("actionField", errorUtil
						.getMessage("act_not_allowed"));	
		}

		if (producerAppointmentLoaSegment.getAppointmentType().equalsIgnoreCase("S")) {
			if (appointmentRecord.getCorporateAgentId() == null
					|| appointmentRecord.getCorporateAgentId()
							.equalsIgnoreCase("")) {
				FacesUtils.addErrorMessage(
						"appointmentRecordCorporateAgentId", errorUtil
								.getMessage("no_corp_prod"));
			}
		}
		
		if(getAction().equalsIgnoreCase("A")||(getAction().equalsIgnoreCase("B")&&speceficLoaStatus==false)){
			TobdoModel tobdoModel = (TobdoModel) getBean("tobdoModel");
			tobdoModel.setCompanyCode(mstrCpyCode);
			tobdoModel.setStateCode(producerAppointmentLoaSegment.getStateCode());
			
			// Inquires the number of loas corresponding to a particular
			// appointment
			
			List<TobdoModel> tobdoList = ((AuthorizationAppointmentService) getService("authorizationAppointmentService")).getTobdoDetails(tobdoModel, getUserContext());
			if(tobdoList.size() == 0)
			{
				FacesUtils.addErrorMessage(errorUtil.getMessage("no_row_found"));
				
			}
				
			for(int i=0; i<tobdoList.size();i++)
			{
				if(tobdoList.get(i).getApptReqmtsInd().equalsIgnoreCase("2"))
				{
					if(tobdoList.get(i).getEffectiveDate().before(producerAppointmentLoaSegment.getAloaEffectiveDate()))
					{
						ApplicationEnvironmentBean environment = ApplicationEnvironmentBean.getEnvironment();
						String str1 = ""; 
						str1 = 	str1.concat(environment.getHighValueChar()+"");
						PPlusUserContext context = (PPlusUserContext) getUserContext();
						Producer producer = context.getCurrentProducer();
						DetailedSearchService detailedSearchService = (DetailedSearchService)getService("detailedSearchService");
						AprModel request = (AprModel)getBean("aprModel");
						request.setCompanyCode(producer.getCompanyCode());
						request.setAgentId(DAOUtils.getJustifiedString(producer.getProducerId(),10));
						AprModel aprModel = (AprModel)detailedSearchService.inquireAPRByCompanyCodeAgentId(request, getUserContext());
						if(tobdoList.get(i).getPayNameCode().equalsIgnoreCase(str1))
						{
							FacesUtils.addErrorMessage(errorUtil.getMessage("appt_nt_reqd"));
							
						}
						else if(tobdoList.get(i).getPayNameCode().equalsIgnoreCase(aprModel.getPayNameCode()))
						{
							FacesUtils.addErrorMessage(errorUtil.getMessage("appt_nt_reqd"));
							
						}
					}
				}
			}
		}
		if (getAction().equalsIgnoreCase("A")
				|| (getAction().equalsIgnoreCase("B")&&speceficLoaStatus==false)) {
			ApptModel requestApptData = (ApptModelImpl) getBean("apptModel");
			requestApptData.setMstrCompanyCode(mstrCpyCode);
			requestApptData.setMstrAgentId(mstrAgentId);
			requestApptData.setStateCode(producerAppointmentLoaSegment.getStateCode());
			requestApptData.setStatCompanyCode(producerAppointmentLoaSegment
					.getStatutoryCompanyCode());
			requestApptData.setApptType(producerAppointmentLoaSegment
					.getAppointmentType());
			ApptModel apptModel = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
					.getApptDetails(requestApptData,
							(PPlusUserContext) getUserContext());
			if (apptModel != null) {
				FacesUtils.addErrorMessage(errorUtil.getMessage("C126"));
			}

			LicenseModel licData = (LicenseModelImpl) getBean("licenseModel");
			licData.setMstrCompanyCode(mstrCpyCode);
			licData.setMstrAgentId(mstrAgentId);
			licData.setStateCode(producerAppointmentLoaSegment.getStateCode());
			licData.setLicenseType(producerAppointmentLoaSegment.getAppointmentType());

			LicenseModel licModel = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
					.getPrimaryLicense(licData,
							(PPlusUserContext) getUserContext());
			if (licModel.getLicExpirationDte() != null) 
			{
				if (getAction().equalsIgnoreCase("A")&&producerAppointmentLoaSegment.getAloaEffectiveDate().after(
						licModel.getLicExpirationDte())) {
					FacesUtils.addInfoMessage(
							"producerAppointmentLoaSegmentAloaEffectiveDate", errorUtil
									.getMessage("effDate_termDate"));
				}
			}
		}

		if (getAction().equalsIgnoreCase("B")
				|| getAction().equalsIgnoreCase("G")) {

			ApptloaModel requestData = (ApptloaModelImpl) getBean("apptloaModel");
			if (getAction().equalsIgnoreCase("G")) {
				requestData.setMstrCompanyCode(mstrCpyCode);
				requestData.setMstrAgentId(mstrAgentId);
				requestData
						.setStateCode(getAppointmentAuthorizationSelectedObject()
								.getStateCode());
				requestData
						.setStatCompanyCode(getAppointmentAuthorizationSelectedObject()
								.getStatutoryCompanyCode());
				requestData
						.setApptType(getAppointmentAuthorizationSelectedObject()
								.getAppointmentType());
				///////////////////////
				requestData.setLoaCode(getLoaCode());
				////////////////////////////////////
				try {
					requestData.setApptLoaTermDt(DateHelper.parseDate9s(
							"99999999", "yyyyMMdd"));
				} catch (ParseException e1) {
					e1.printStackTrace();
					String message =  e1.getMessage();
					FacesUtils.addInfoMessage(message);
				}// send default date i.e.checking for unterminated loa
			} else if (getAction().equalsIgnoreCase("B")&&speceficLoaStatus==false) {

				requestData.setMstrCompanyCode(mstrCpyCode);
				requestData.setMstrAgentId(mstrAgentId);
				requestData.setStateCode(producerAppointmentLoaSegment.getStateCode());
				requestData.setStatCompanyCode(producerAppointmentLoaSegment
						.getStatutoryCompanyCode());
				requestData.setApptType(producerAppointmentLoaSegment
						.getAppointmentType());
				requestData.setLoaCode(getLoaCode());
				try {
					requestData.setApptLoaTermDt(DateHelper.parseDate9s(
							"99999999", "yyyyMMdd"));
				} catch (ParseException e1) {
					e1.printStackTrace();
					String message =e1.getMessage();
					FacesUtils.addInfoMessage(message);
				}
			}
			
			else if (getAction().equalsIgnoreCase("B")&&speceficLoaStatus==true) {
			
				requestData.setMstrCompanyCode(mstrCpyCode);
				requestData.setMstrAgentId(mstrAgentId);
				requestData.setStateCode(stateCode_Specific_Loa);
				requestData.setStatCompanyCode(statCompnyCode_Specefic_Loa);
				requestData.setApptType(apptType_Specefic_Loa);
				requestData.setLoaCode(getLoaCode());
				try {
				requestData.setApptLoaTermDt(DateHelper.parseDate9s(
				"99999999", "yyyyMMdd"));
				} catch (ParseException e1) {
				e1.printStackTrace();
				String message =e1.getMessage();
				FacesUtils.addInfoMessage(message);
				}
			}

			ApptloaModel apptloaModel = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
					.getApptloaDetails(requestData,
							(PPlusUserContext) getUserContext());
			if (apptloaModel != null&&action.equalsIgnoreCase("B")) {
				if (apptloaModel.getApptLoaTermDt().after(
						producerAppointmentLoaSegment.getAloaEffectiveDate())
						|| apptloaModel.getApptLoaTermDt().equals(
								producerAppointmentLoaSegment.getAloaEffectiveDate())) {
					FacesUtils.addErrorMessage("Overlapping Dates");
					
				}
				else
				FacesUtils.addErrorMessage("producerAppointmentLoaSegmentAloaCode",
						errorUtil.getMessage("CC20"));
				
			}
			if (apptloaModel != null&&action.equalsIgnoreCase("G")) {
				if (apptloaModel.getApptLoaTermDt().after(
						getEffectiveDate())
						|| apptloaModel.getApptLoaTermDt().equals(
								getEffectiveDate())) {
					FacesUtils.addErrorMessage("Overlapping Dates");
				}
				else 
				FacesUtils.addErrorMessage("loaCode",
						errorUtil.getMessage("CC20"));
				
			}
			
		}

		if (action.equalsIgnoreCase("A") || action.equalsIgnoreCase("B")) {
			if (producerAppointmentLoaSegment.getAppointmentType().equalsIgnoreCase("B")
					|| producerAppointmentLoaSegment.getAppointmentType()
							.equalsIgnoreCase("C")) {
				FacesUtils.addErrorMessage(
						"producerAppointmentLoaSegmentAppointmentType", errorUtil
								.getMessage("appt_not_allowed"));
				
			}
		}

		if (action.equalsIgnoreCase("A") || action.equalsIgnoreCase("B")
				|| action.equalsIgnoreCase("C")) {
			if (appointmentRecord.getCorporateAgentId().trim()
					.length() != 0) {
				AprModel requestData = (AprModelImpl) getBean("aprModel");
				requestData.setMstrCompanyCode(mstrCpyCode);
				requestData.setMstrAgentId(DAOUtils.getJustifiedString(
						appointmentRecord.getCorporateAgentId()
								.trim().toUpperCase(), 10));
				AprModel aprModel = ((DetailedSearchService) getService("detailedSearchService"))
						.inquireAPRByCompanyCodeAgentId(requestData,
								(PPlusUserContext) getUserContext());
				if (!(aprModel != null && aprModel.getSexCode()
						.equalsIgnoreCase("E")))
					FacesUtils.addErrorMessage(
							"appointmentRecordCorporateAgentId",
							errorUtil.getMessage("no_corp_producer"));

			}
		}
		validateStatus=FacesUtils.hasErrorMessages();
		return FacesUtils.hasErrorMessages();
	}

	/*
	 * A.Add Appointment and All LOAs B.Add Appointment and Specific LOAS
	 * C.Update Appointment Record D.Update LOA Record E.Terminate Appointment
	 * F.Terminate LOA Record G.Add LOA Record H.Delete Appointment Record
	 * I.Delete LOA Record
	 */
	/**
	 * Submits the transaction according to the action selected
	 */
	public String processSubmit() {
		try {
			if (!validate()) {
				if(getCaFcStatus().equalsIgnoreCase("CA")){
					return "failure";
				}
				if (getAction().equalsIgnoreCase("A")) {
					appointmentLoaList.clear();
					addAppointment();
				} else if (getAction().equalsIgnoreCase("B")) {
					//setOperation("ADD SPECIFIC LOA");
					addAppointment();
				} else if (getAction().equalsIgnoreCase("C")) {
					updateAppointment();
				} else if (getAction().equalsIgnoreCase("D")) {
					if(getTerminatedCaFc().equalsIgnoreCase("yes")){
						if(!updateCaFc.equalsIgnoreCase("no"))
							updateLoa();
					}
					else
						updateLoa();
				} else if (getAction().equalsIgnoreCase("E")) {
					appointmentLoaList.clear();
					terminateAppointment();
				} else if (getAction().equalsIgnoreCase("F")) {
					terminateLoa();
				} else if (getAction().equalsIgnoreCase("H")) {
					if(confirm.equalsIgnoreCase("yes")){
						deleteAppointment();
						setConfirm("");
					}
					else
						serviceResult="fail";
					
				} else if (getAction().equalsIgnoreCase("I")) {
					if(confirm.equalsIgnoreCase("yes")){
						deleteLoa();
						setConfirm("");
					}
					else
						serviceResult="fail";
				}
			}
			setConfirm("");
			if(serviceResult.equalsIgnoreCase("success")&&!ans.equalsIgnoreCase("yes")){
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("AuthorizationAppointmentBackingBean");
				setInitialized(false);
// SHK 11/10/2011 121975
				if (getCheckActive()) {
					UserContext context = getUserContext();
					context.setUserIdE("CheckActive");
				}
// SHK 11/10/2011 121975
			}
			else if(serviceResult.equalsIgnoreCase("success")&&ans.equalsIgnoreCase("yes")){
				setAns("");
				return "success";
			}
			else 
				return "failure";
			
		} catch (BusinessException e1) {
			e1.printStackTrace();
			String message = e1.getMessages().get(0).getCode() +":"
					+ e1.getMessage();
			FacesUtils.addInfoMessage(message);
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

	/**
	 * Cancels a transacction and resets the bean
	 * 
	 * @return
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("AuthorizationAppointmentBackingBean");

		return "APPOINTMENTS";
	}

	public void onTermReasonChange(ValueChangeEvent event)
			throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();

		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getAction().equalsIgnoreCase("D"))
			if (event.getOldValue().toString().equalsIgnoreCase("CA")
					|| event.getOldValue().toString().equalsIgnoreCase("FC"))
				FacesUtils.addErrorMessage("Producer terminated for cause");
		event.getNewValue();
		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null,
						"APPOINTMENTS");
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * invoked when the Action seleted is changed
	 * 
	 * @param event
	 * @throws BusinessObjectException 
	 */
	public void onActionChange(ValueChangeEvent event) throws BusinessObjectException {

		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (event.getNewValue() != null
				&& !event.getNewValue().toString().trim().equalsIgnoreCase("")) {
			if((!getAction().equalsIgnoreCase("A")) && (!getAction().equalsIgnoreCase("B")))
			{	if(getAppointmentAuthorizationSelectedObject()!=null)
					producerAppointmentLoaSegment.setAloaTerminationDate(getAppointmentAuthorizationSelectedObject().getApptTermDate());
			}
				
			speceficLoaStatus=false;
			loaStatus=false;
			
			if (getAction().equalsIgnoreCase("G")
					&& getAppointmentAuthorizationSelectedObject() != null) {
			setOperation("ADD_SPECIFIC_LOA");
			List<LicloaModel> licList = getLoaList();
			List<String> apptLoaList = new ArrayList<String>();
			for (int i = 0; i < licList.size(); i++)
				if(apptLoa.get(i).getLicLoaTermDt().after(new Date()))
					apptLoaList.add(licList.get(i).getLicenseLoa());
			if(modalApptLoa!=null)
				modalApptLoa.clear();
			modalApptLoa = SelectHelper.setUpSelectItem(apptLoaList);
			setEffectiveDate(new Date());
			}
			//populating state Code DropDown
			
			if(getAction().equalsIgnoreCase("A")||getAction().equalsIgnoreCase("B"))
			{
				getLicenseState();
				try {
					producerAppointmentLoaSegment.setStateCode("");
					producerAppointmentLoaSegment.setStatutoryCompanyCode("");
					producerAppointmentLoaSegment.setAppointmentType("");
					producerAppointmentLoaSegment.setAloaCode("");
					producerAppointmentLoaSegment.setAloaEffectiveDate(new Date(System.currentTimeMillis()));
					producerAppointmentLoaSegment.setAloaApptStatus("");
					appointmentRecord.setCorporateAgentId("");
					producerAppointmentLoaSegment.setAloaTerminationDate(null);
					producerAppointmentLoaSegment.setAloaTerminationReason("");
					appointmentRecord.setCorporateAgentLicenseNo("");
					setResident("");
					appointmentRecord.setUserArea("");
					producerAppointmentLoaSegment.setUserArea("");
					appointmentRecord.setLastChangeOperator("");
					producerAppointmentLoaSegment.setLastChangeOperator("");
					appointmentRecord.setLastChangeDate(null);
					producerAppointmentLoaSegment.setLastChangeDate(null);
// SHK
					producerAppointmentLoaSegment.setLoaRenewalDt(null);
// SHK
					setAppointmentAuthorizationSelectedRows("");
				} catch (BusinessObjectException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
			if(getAction().equalsIgnoreCase("A")){
				operation = "ADD_ALL_LOA";
				try {
					producerAppointmentLoaSegment.setAloaEffectiveDate(new Date());
				} catch (BusinessObjectException e) {
					serviceResult="fail";
					e.printStackTrace();
					FacesUtils.addErrorMessages(e);
					saveMessages();
				}
			}
			if(getAction().equalsIgnoreCase("E")||getAction().equalsIgnoreCase("F"))
			{
				producerAppointmentLoaSegment.setAloaTerminationDate(new Date(System.currentTimeMillis()));
			}
			
			if ( getAction().equalsIgnoreCase("C")
					|| getAction().equalsIgnoreCase("D")
					||getAction().equalsIgnoreCase("E")
					|| getAction().equalsIgnoreCase("F")
					|| getAction().equalsIgnoreCase("G")){	
				if (producerAppointmentLoaSegment.getAppointmentType().equalsIgnoreCase("S")||(getAppointmentAuthorizationSelectedObject()!=null&&
					getAppointmentAuthorizationSelectedObject().getAppointmentType().equalsIgnoreCase("S"))){
					
					FacesUtils.addErrorMessage("action", errorUtil
							.getMessage("act_not_allowed"));
				}
			}
			if (getAction().equalsIgnoreCase("I")){
				if (getAppointmentAuthorizationSelectedObject()!=null&&
						getAppointmentAuthorizationSelectedObject().getAppointmentType().equalsIgnoreCase("S")){
					FacesUtils.addErrorMessage("action", errorUtil
							.getMessage("act_not_allowed"));
				}
			}	
		}
		event.getNewValue();
		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null,
						"APPOINTMENTS");
		FacesContext.getCurrentInstance().renderResponse();
	}

	public void onCheckActiveChange(ValueChangeEvent event)
			throws BusinessObjectException {

		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if (event.getNewValue().toString().equalsIgnoreCase(
				Boolean.toString(true))
				&& event.getOldValue().toString().equalsIgnoreCase(
						Boolean.toString(false))) {
			setCheckActive(true);
			for (int i = 0; i < appointmentAuthorization.size(); i++) {
				appointmentAuthorization
						.remove(appointmentAuthorization.get(i));
				i--;
			}
			inquireAppointments();
		}
		if (event.getNewValue().toString().equalsIgnoreCase(
				Boolean.toString(false))
				&& event.getOldValue().toString().equalsIgnoreCase(
						Boolean.toString(true))) {
			setCheckActive(false);
			for (int i = 0; i < appointmentAuthorization.size(); i++) {
				appointmentAuthorization
						.remove(appointmentAuthorization.get(i));
				i--;
			}
			inquireAppointments();
		}

// SHK 09/28/2011 121975
		appointmentAuthorizationDataClearSelectedPage();
// SHK 09/28/2011 121975		
		event.getNewValue();
		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null,
						"APPOINTMENTS");

		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * Populates state code dropdown
	 */
	public List<SelectItem> getProducerAppointmentLoaSegmentStateCodeOptions()
	{	
		List<SelectItem> displayValue=super.getProducerAppointmentLoaSegmentStateCodeOptions();
		
		displayValue.get(0).getLabel();
		displayValue.get(0).getValue();
		if(stateCodeAppt==null)
		return(new ArrayList<SelectItem>());
		else{
		/*return stateCodeAppt;*/
		TreeMap<String, String> actionMap = new TreeMap<String, String>();
		for(int i=0;i<stateCodeAppt.size();i++)
		{
			for(int j=0;j<displayValue.size();j++){
				if(displayValue.get(j).getValue().equals(stateCodeAppt.get(i).getValue().toString()))
						{
							actionMap.put( displayValue.get(j).getValue().toString(),displayValue.get(j).getLabel());
						}
			}
		}
		return SelectHelper.setUpSelectItem(actionMap);

		}
	}
	
	private void getLicenseState()
	{
		LicenseModel licRequest = (LicenseModel)getBean("licenseModel");
		licRequest.setMstrCompanyCode(mstrCpyCode);
		licRequest.setMstrAgentId(mstrAgentId);
		List<LicenseModel> licenseList = ((ProducerAuthorizationLicenseService) getService("producerAuthorizationLicenseService")).inquireSelectListFromLICENSE(licRequest,getUserContext());
		
		List<String> stateList = new ArrayList<String>();
		for (int i = 0; i < licenseList.size(); i++)
			if(licenseList.get(i).getLicExpirationDte().after(new Date()))
				if(!stateList.contains(licenseList.get(i).getStateCode()))
						stateList.add(licenseList.get(i).getStateCode());

		stateCodeAppt = SelectHelper.setUpSelectItem(stateList);
	}

	/**
	 * Retrieves the loa list for a particular state and license type
	 * 
	 * @return
	 */
	public List<LicloaModel> getLoaList() {

		LicloaModel requestData = (LicloaModelImpl) getBean("licloaModel");
		requestData.setMstrAgentId(mstrAgentId);
		requestData.setMstrCompanyCode(mstrCpyCode);
		if(action.equalsIgnoreCase("B")&&speceficLoaStatus==true)
		{
			requestData.setLicenseType(apptType_Specefic_Loa);
			requestData.setStateCode(stateCode_Specific_Loa);
		}
		else
		{
			requestData.setLicenseType(producerAppointmentLoaSegment.getAppointmentType());
			requestData.setStateCode(producerAppointmentLoaSegment.getStateCode());
		}

		apptLoa = ((AuthorizationAppointmentService) getService("authorizationAppointmentService"))
				.getApptLoaList(requestData,
						(PPlusUserContext) getUserContext());
		return apptLoa;
	}
	/**
	 * Submits the modal dialog
	 * 
	 * @return
	 * @throws BusinessException 
	 * @throws ParseException 
	 */
	public String submitModalDialog() throws BusinessException, ParseException {
		////////////////////////////////////
		if(action.equalsIgnoreCase("G"))
		{	
			if(!validate()){
			ServiceParam param = buildServiceParam();
			
			producerAppointmentLoaSegment.setMstrAgentId(mstrAgentId);
			producerAppointmentLoaSegment.setMstrCompanyCode(mstrCpyCode);
			producerAppointmentLoaSegment
			.setStateCode(getAppointmentAuthorizationSelectedObject()
					.getStateCode());
			producerAppointmentLoaSegment
			.setStatutoryCompanyCode(getAppointmentAuthorizationSelectedObject()
					.getStatutoryCompanyCode());
			producerAppointmentLoaSegment
			.setAppointmentType(getAppointmentAuthorizationSelectedObject()
					.getAppointmentType());
			producerAppointmentLoaSegment.setAloaTerminationDate(DateHelper.parseDate9s(
			"99999999", "yyyyMMdd"));
			
			producerAppointmentLoaSegment.setAloaCode(getLoaCode());
			producerAppointmentLoaSegment.setAloaEffectiveDate(getEffectiveDate());
			producerAppointmentLoaSegment.setAloaApptStatus(getStatus());
			producerAppointmentLoaSegment.setUserArea(getComments());
			producerAppointmentLoaSegment.setRecordType("APPTLOA");
// SHK
			producerAppointmentLoaSegment.setAloaTerminationReason(" ");
			producerAppointmentLoaSegment.setLoaRenewalDt(getRenewalDate());
			try {
// SHK
			getAuthorizationAppointmentService().addLoas(param,
			producerAppointmentLoaSegment);
			serviceResult="success";
// SHK
			}
			catch (BusinessException t) {
				BusinessMessage m = t.getMessages().get(0);
				FacesUtils.addErrorMessage("loaCode", m.getCode() + " " + m.getMessage());
				serviceResult="fail";
			}
// SHK
			}
			else{
				serviceResult="fail";
			}
			if(serviceResult.equalsIgnoreCase("success")){
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("AuthorizationAppointmentBackingBean");
				setInitialized(false);	
			}
			else return "failure";
		}
		else{
		
		
		if(!validate()){
			serviceResult="success";
			try {
				
					if(speceficLoaStatus==false){
						appointmentLoaList.clear();
						appointmentRecord.setMstrAgentId(mstrAgentId);
						appointmentRecord.setMstrCompanyCode(mstrCpyCode);
						appointmentRecord.setStateCode(producerAppointmentLoaSegment
								.getStateCode());
						appointmentRecord
								.setStatutoryCompanyCode(producerAppointmentLoaSegment
										.getStatutoryCompanyCode());
						appointmentRecord.setAppointmentType(producerAppointmentLoaSegment
								.getAppointmentType());
						appointmentRecord.setRecordType("APPT");
						
					}
					
					ServiceParam param = buildServiceParam();
					ProducerAppointmentLoaSegment	 appointmentLOA = (ProducerAppointmentLoaSegment) getBean("producerAppointmentLoaSegment");
					appointmentLOA.setMstrAgentId(mstrAgentId);
					appointmentLOA.setMstrCompanyCode(mstrCpyCode);
					appointmentLOA.setAloaApptStatus(getStatus());
					appointmentLOA.setAloaCode(getLoaCode());
					appointmentLOA.setAloaEffectiveDate(getEffectiveDate());
					appointmentLOA.setUserArea(getComments());
					appointmentLOA.setAloaTerminationDate(DateHelper.parseDate9s(		
							"99999999", "yyyyMMdd"));
					appointmentLOA.setStateCode(producerAppointmentLoaSegment.getStateCode());
					appointmentLOA.setStatutoryCompanyCode(producerAppointmentLoaSegment.getStatutoryCompanyCode());
					appointmentLOA.setAppointmentType(producerAppointmentLoaSegment.getAppointmentType());
					appointmentLOA.setRecordType("APPTLOA");
// SHK 8/23/2011
					appointmentLOA.setLoaRenewalDt(getRenewalDate());
// SHK 8/23/2011
					if(speceficLoaStatus==true){
						appointmentLOA.setStatutoryCompanyCode(statCompnyCode_Specefic_Loa);
						appointmentLOA.setAppointmentType(apptType_Specefic_Loa);
						appointmentLOA.setStateCode(stateCode_Specific_Loa);
					}
					for(int i=0;i<appointmentLoaList.size();i++)
					{
						if(appointmentLoaList.get(i).getStateCode().equalsIgnoreCase(appointmentLOA.getStateCode())
								&&appointmentLoaList.get(i).getStatutoryCompanyCode().equalsIgnoreCase(appointmentLOA.getStatutoryCompanyCode())
								&&appointmentLoaList.get(i).getAloaCode().equalsIgnoreCase(appointmentLOA.getAloaCode())){
								FacesUtils.addErrorMessage("loaCode",
										errorUtil.getMessage("CC20"));
								serviceResult="fail";
						}
					}
					if(serviceResult.equalsIgnoreCase("success"))
						appointmentLoaList.add(appointmentLOA);
					
					// transaction processed successfully
					setFieldChangeInd(false);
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
			}
			else
				serviceResult="fail";
			setOperation("Check");
				
			if(serviceResult.equalsIgnoreCase("success"))
			{
				
				
				if(speceficLoaStatus==false){
				statCompnyCode_Specefic_Loa=producerAppointmentLoaSegment.getStatutoryCompanyCode();
				apptType_Specefic_Loa=producerAppointmentLoaSegment.getAppointmentType();
				stateCode_Specific_Loa=producerAppointmentLoaSegment.getStateCode();
				}
				speceficLoaStatus=true;
				
				setInitialized(true);
				
				AppointmentAuthorization appointmentAuthorizationObj = (AppointmentAuthorization) getBean("appointmentAuthorization");
				appointmentAuthorizationObj.setStateCode(stateCode_Specific_Loa);
				appointmentAuthorizationObj.setStatutoryCompanyCode(statCompnyCode_Specefic_Loa);
				appointmentAuthorizationObj.setAppointmentType(apptType_Specefic_Loa);
				appointmentAuthorizationObj.setLOA(getLoaCode());
				appointmentAuthorizationObj.setApptEffectiveDate(getEffectiveDate());
// SHK 8/23/2011
				appointmentAuthorizationObj.setLoaRenewalDate(getRenewalDate());
// SHK 8/23/2011
				try {
					appointmentAuthorizationObj.setApptTermDate(DateHelper.parseDate9s(		
							"99999999", "yyyyMMdd"));
				} catch (ParseException e) {
					e.printStackTrace();
				}
				appointmentAuthorizationObj.setApptStatus(getStatus());
				appointmentAuthorization.add(appointmentAuthorizationObj);
				return "success";
			}
			
			 return "failure";
		}
		return "success";
	}

	/**
	 * Resets the Bean when the Modal Dialog is Cancelled
	 * 
	 * @return
	 */
	public String cancelModalDialog() {
		if(speceficLoaStatus==true)
		loaStatus=true;
		else 
		loaStatus=false;
		setOperation("Check");
		return "APPOINTMENTS";

	}

}
