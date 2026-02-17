package com.csc.fsg.life.webapp.pplus.producer;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.ApptModel;
import com.csc.fsg.life.pplus.arch.bo.ApptModelImpl;
import com.csc.fsg.life.pplus.arch.bo.ApptctyModel;
import com.csc.fsg.life.pplus.arch.bo.ApptctyModelImpl;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.AprModelImpl;
import com.csc.fsg.life.pplus.arch.bo.CountyIndex;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.arch.service.ProducerAuthorizationCountyService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ProducerCountyAppointmentSegment;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/**
 *  Modification ENH905B
 */

public class ProducerAuthorizationCountyCustomBackingBean extends
		ProducerAuthorizationCountyBackingBean {
	private FacesErrorUtil errorUtil = null;
	private String mstrCpyCode;
	private String mstrAgentId;
	private Timestamp timeStampCty;

	/**
	 * TerminationReason Default constructor.
	 */
	public ProducerAuthorizationCountyCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.pplus.producer.ProducerAuthorizationCountyCustom");
	}

	public void init() throws BusinessException {
		if (isInitialized())
			return;

		super.init();

		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Producer producer = context.getCurrentProducer();
		String cpyCode = producer.getCompanyCode();
		String agentId = DAOUtils.getJustifiedString(producer.getProducerId().trim().toUpperCase(), 10);
		AprModel requestData = (AprModelImpl)getBean("aprModel");
		requestData.setCompanyCode(cpyCode);
		requestData.setAgentId(agentId);
		AprModel aprModel=((DetailedSearchService) getService("detailedSearchService")).inquireAPRByCompanyCodeAgentId(requestData,(PPlusUserContext)getUserContext());
		mstrCpyCode=aprModel.getMstrCompanyCode();
		mstrAgentId= DAOUtils.getJustifiedString(aprModel.getMstrAgentId().trim().toUpperCase(), 10);

		if (getOperation() == null || getOperation().equalsIgnoreCase(""))
			operation = "INQUIRY";

		if (operation.equalsIgnoreCase("INQUIRY")) {
			fetchRecord();

		}
	}

	/**
	 * Fetches the Index on page load
	 * 
	 * @param cpyCde
	 * @param agentId
	 */
	private void fetchRecord() 
	{
		List<String> str = new ArrayList<String>();
		producerCountyAppointmentSegment = (ProducerCountyAppointmentSegment) getBean("producerCountyAppointmentSegment");
		
		ApptctyModel apptctyRequest = (ApptctyModel) getBean("apptctyModel");
		apptctyRequest.setMstrCompanyCode(mstrCpyCode);
		apptctyRequest.setMstrAgentId(mstrAgentId);
		List<ApptctyModel> apptctyList = getProducerAuthorizationCountyService()
				.inquireSelectListFromAPPTCTY(apptctyRequest, getUserContext());
		for (int i = 0; i < apptctyList.size(); i++) {
			CountyIndex record = (CountyIndex) getBean("countyIndex");
			record = setBOforCTY(record, apptctyList.get(i));
			countyIndex.add(record);

		}
		

		if(FacesUtils.getSessionAttribute("selectedTreeChild")!=null)
		{
			String row = FacesUtils.getSessionAttribute("selectedTreeChild").toString();
			
			if(row.length()>1)
			{
				while(row.indexOf("-")!=-1)
				{
					int i = row.indexOf("-");
					str.add(row.substring(0, i));
					row = row.substring(i+1);
				}
			}
			str.add(row);
			
			for(int i=0; i<countyIndex.size();i++)
			{
				CountyIndex model = (CountyIndex)countyIndex.get(i);
				
				if(model.getTermDate()==null)
				{
					
					try {
						model.setTermDate(DateHelper.parseDate9s("99999999",null));
					} catch (ParseException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
					
				
				if(model.getCounty().equalsIgnoreCase(str.get(2).toString()) &&
				   model.getState().equalsIgnoreCase(str.get(0).toString())&&
				   DateHelper.toFormattedString(model.getEffDate()).equals(str.get(3).toString())&&
				   DateHelper.toFormattedString(model.getTermDate()).equals(str.get(4).toString()))
				{
					setCountyIndexSelectedRows("CountyIndex_"+i);
					populateDetailFields(model);
				}
			}
			setOperation("UPDATE");
			FacesUtils.setSessionAttribute("selectedTreeChild", null);
		}

	}

	/**
	 * invoked when a row is selected
	 * 
	 * @param event
	 * @throws ServiceManagerException
	 * @throws BusinessException
	 */
	public void countyIndexSelectedRowChanged(ValueChangeEvent event)
			throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		setOperation("UPDATE");
		populateDetailFields(getCountyIndexSelectedObject());

		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(
						FacesContext.getCurrentInstance(), null, "COUNTY");

		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Populates the Detail fields
	 * 
	 * @param countyIndexx
	 */
	private void populateDetailFields(CountyIndex countyIndexx) {

		ApptctyModel requestData =(ApptctyModelImpl)getBean("apptctyModel");
		requestData.setMstrCompanyCode(mstrCpyCode);
		requestData.setMstrAgentId(mstrAgentId);
		requestData.setStateCode(countyIndexx.getState());
		requestData.setStatCompanyCode(countyIndexx.getStatCompany());
		requestData.setApptType(countyIndexx.getAppointmentType());
		requestData.setCountyCode(countyIndexx.getCounty());
		requestData.setCountyTermDt(countyIndexx.getTermDate());

		try {
			ApptctyModel apptctyModel = ((ProducerAuthorizationCountyService) getService("producerAuthorizationCountyService"))
					.getApptctyPrimaryDetails(requestData,
							(PPlusUserContext) getUserContext());
			producerCountyAppointmentSegment.setStateCode(apptctyModel
					.getStateCode());
			producerCountyAppointmentSegment
					.setStatutoryCompanyCode(apptctyModel.getStatCompanyCode());
			producerCountyAppointmentSegment.setAppointmentType(apptctyModel
					.getApptType());
			producerCountyAppointmentSegment.setCountyCode(apptctyModel
					.getCountyCode());
			producerCountyAppointmentSegment.setCountyEffDate(apptctyModel
					.getCountyEffDt());
			producerCountyAppointmentSegment.setCountyStatus(apptctyModel
					.getCountyStatus());
			try {
				if (apptctyModel.getCountyTermDt().equals(
						DateHelper.parseDate("12/31/9999", "mmddyyyy")))
					producerCountyAppointmentSegment.setCountyTermDate(null);
				else
					producerCountyAppointmentSegment
							.setCountyTermDate(apptctyModel.getCountyTermDt());
			} catch (ParseException e1) {
				e1.printStackTrace();
				String message = "Error ocurred while processing: "
						+ e1.getMessage();
				FacesUtils.addInfoMessage(message);
			}
			producerCountyAppointmentSegment
					.setCountyTermReasonCode(apptctyModel.getCountyTermReason());
			producerCountyAppointmentSegment.setLastChangeDate(apptctyModel
					.getLastChangeDte());
			producerCountyAppointmentSegment.setLastChangeOperator(apptctyModel
					.getLastChangeOper());
			producerCountyAppointmentSegment.setUserArea(apptctyModel
					.getUserArea());
			
			timeStampCty = apptctyModel.getTimeStamp();
		} catch (BusinessException e1) {

			e1.printStackTrace();
			String message = "Error ocurred while processing: "
					+ e1.getMessage();
			FacesUtils.addInfoMessage(message);
		}

	}

	/**sets the index rows
	 * 
	 * @param record
	 * @param ApptctyModel
	 * @return
	 */
	private CountyIndex setBOforCTY(CountyIndex record,
			ApptctyModel ApptctyModel) {

		record.setState(ApptctyModel.getStateCode());
		record.setStatCompany(ApptctyModel.getStatCompanyCode());
		record.setAppointmentType(ApptctyModel.getApptType());
		record.setStatus(ApptctyModel.getCountyStatus());
		record.setEffDate(ApptctyModel.getCountyEffDt());
		record.setTermDate(ApptctyModel.getCountyTermDt());
		record.setTermReason(ApptctyModel.getCountyTermReason());
		record.setCounty(ApptctyModel.getCountyCode());

		return record;
	}

	/**
	 * sets the various parameters when Add County Button is clicked
	 * 
	 * @return
	 */
	public String processAdd() 
	{
		try {
			if (!(confirm.equalsIgnoreCase("no"))) {
				producerCountyAppointmentSegment.setStateCode("");
				producerCountyAppointmentSegment.setStatutoryCompanyCode("");
				producerCountyAppointmentSegment.setAppointmentType("");
				producerCountyAppointmentSegment.setCountyCode("");
				producerCountyAppointmentSegment.setCountyEffDate(new Date());
				producerCountyAppointmentSegment.setCountyStatus("");
				producerCountyAppointmentSegment.setCountyTermDate(null);
				producerCountyAppointmentSegment.setCountyTermReasonCode("");
				producerCountyAppointmentSegment.setLastChangeDate(new Date());
				producerCountyAppointmentSegment.setLastChangeOperator("");
				producerCountyAppointmentSegment.setUserArea("");
				setOperation("ADD");
				setCountyIndexSelectedRows("");
			}
		} catch (BusinessObjectException e1) {
			e1.printStackTrace();
			String message = "Error ocurred while processing: "
					+ e1.getMessage();
			FacesUtils.addInfoMessage(message);
		}

		return "success";
	}

	/**
	 * Adds a record
	 */
	private String add() {
		try {
			ServiceParam param = buildServiceParam();
			if (!(producerCountyAppointmentSegment.getCountyStatus()
					.equalsIgnoreCase("T")))
				try {
					producerCountyAppointmentSegment
							.setCountyTermDate(DateHelper.parseDate9s(
									"99999999", "yyyyMMdd"));
					producerCountyAppointmentSegment
							.setCountyTermReasonCode("");
				} catch (BusinessObjectException e1) {
					e1.printStackTrace();
					String message = "Error ocurred while processing: "
							+ e1.getMessage();
					FacesUtils.addInfoMessage(message);
				}
			producerCountyAppointmentSegment.setMstrAgentId(mstrAgentId);
			getProducerAuthorizationCountyService().add(param,
					producerCountyAppointmentSegment);
			FacesUtils.addInfoMessage(baseErrorUtil
					.getMessage("transaction_successful"));
		} catch (ServiceManagerException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (BusinessException e) {
			e.printStackTrace();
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
		FacesUtils.resetManagedBean("ProducerAuthorizationCountyBackingBean");
		setConfirm("");
		return "COUNTY";
	}

	/**
	 * Refreshes the page
	 * 
	 * @return
	 */
	public String processCancel() {
		FacesUtils.resetManagedBean("ProducerAuthorizationCountyBackingBean");
		return "COUNTY";
	}

	/**
	 * Deletes a County Record
	 * 
	 * @return
	 */
	public String processDelete() {
		try {
			ServiceParam param = buildServiceParam();
			producerCountyAppointmentSegment.setMstrAgentId(mstrAgentId);
			producerCountyAppointmentSegment
					.setStateCode(getCountyIndexSelectedObject().getState());
			producerCountyAppointmentSegment
					.setStatutoryCompanyCode(getCountyIndexSelectedObject()
							.getStatCompany());
			producerCountyAppointmentSegment
					.setAppointmentType(getCountyIndexSelectedObject()
							.getAppointmentType());
			producerCountyAppointmentSegment
					.setCountyCode(getCountyIndexSelectedObject().getCounty());
			if (getCountyIndexSelectedObject().getTermDate().equals(
					DateHelper.parseDate("12/31/9999", "mmddyyyy")))
				producerCountyAppointmentSegment.setCountyTermDate(DateHelper
						.parseDate("12/31/9999", "mmddyyyy"));
			getProducerAuthorizationCountyService().delete(param,
					producerCountyAppointmentSegment);
			FacesUtils.addInfoMessage(baseErrorUtil
					.getMessage("transaction_successful"));
		} catch (ServiceManagerException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (BusinessException e) {
			e.printStackTrace();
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
		FacesUtils.resetManagedBean("ProducerAuthorizationCountyBackingBean");
		return "success";
	}

	/**
	 * Updates the County record
	 * 
	 * @return
	 */
	private String update() {
		try {
			//setting old record
			ServiceParam param = buildServiceParam();
			producerCountyAppointmentSegment.setMstrCompanyCode(mstrCpyCode);
			producerCountyAppointmentSegment.setOldMstrAgentId(mstrAgentId);
			producerCountyAppointmentSegment
					.setOldStateCode(getCountyIndexSelectedObject().getState());
			producerCountyAppointmentSegment
					.setOldStatutoryCompanyCode(getCountyIndexSelectedObject()
							.getStatCompany());
			producerCountyAppointmentSegment
					.setOldAppointmentType(getCountyIndexSelectedObject()
							.getAppointmentType());
			producerCountyAppointmentSegment
					.setOldCountyCode(getCountyIndexSelectedObject().getCounty());
			producerCountyAppointmentSegment
					.setOldCountyTermDate(getCountyIndexSelectedObject()
							.getTermDate());
			//setting updated record
			producerCountyAppointmentSegment.setMstrAgentId(mstrAgentId);
			producerCountyAppointmentSegment
					.setStateCode(getCountyIndexSelectedObject().getState());
			producerCountyAppointmentSegment
					.setStatutoryCompanyCode(getCountyIndexSelectedObject()
							.getStatCompany());
			producerCountyAppointmentSegment
					.setAppointmentType(getCountyIndexSelectedObject()
							.getAppointmentType());
			producerCountyAppointmentSegment
					.setCountyCode(getCountyIndexSelectedObject().getCounty());
			producerCountyAppointmentSegment.setTimeStamp(format(timeStampCty, timeStampCty.getNanos()));
			
			if (!(producerCountyAppointmentSegment.getCountyStatus()
					.equalsIgnoreCase("T")))
			{
				try {
					producerCountyAppointmentSegment
							.setCountyTermDate(DateHelper.parseDate9s(
									"99999999", "yyyyMMdd"));
					producerCountyAppointmentSegment
							.setCountyTermReasonCode("");
				} catch (BusinessObjectException e1) {
					e1.printStackTrace();
					String message = "Error ocurred while processing: "
							+ e1.getMessage();
					FacesUtils.addInfoMessage(message);
				}
			}
				
			getProducerAuthorizationCountyService().update(param,
					producerCountyAppointmentSegment);
			FacesUtils.addInfoMessage(baseErrorUtil
					.getMessage("transaction_successful"));
		} catch (ServiceManagerException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "failure";
		} catch (BusinessException e) {
			e.printStackTrace();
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
		FacesUtils.resetManagedBean("ProducerAuthorizationCountyBackingBean");

		return "COUNTY";
	}

	/**
	 * Submits the Transaction
	 * 
	 * @return
	 */
	public String processSubmit() {
		if(validate()==true) 
		{
			if(getOperation().equalsIgnoreCase("ADD"))
				return add();
			else if(getOperation().equalsIgnoreCase("UPDATE"))
				return update();
			else return "failure";
		
		}
		else
			return "failure";
	}
	

	/**
	 * Validates the User's entry before submit
	 * 
	 * @return
	 */
	private Boolean validate() {
		Boolean result = true;
		if (operation.equalsIgnoreCase("ADD")) {
			if (producerCountyAppointmentSegment.getAppointmentType() != null) {
				if (producerCountyAppointmentSegment.getAppointmentType()
						.equalsIgnoreCase("")
						|| producerCountyAppointmentSegment
								.getAppointmentType().equalsIgnoreCase(" ")) {
					FacesUtils.addInfoMessage(
							"producerCountyAppointmentSegmentAppointmentType",
							errorUtil.getMessage("no_appt_type"));
					result = false;
				}
			}
			if (producerCountyAppointmentSegment.getCountyCode()
					.equalsIgnoreCase("")) {

				FacesUtils.addInfoMessage(
						"producerCountyAppointmentSegmentCountyCode", errorUtil
								.getMessage("no_County"));
				result = false;

			}
		}
		if (operation.equalsIgnoreCase("ADD")) {
			if (producerCountyAppointmentSegment.getStateCode() != null) {
				if (producerCountyAppointmentSegment.getStateCode()
						.equalsIgnoreCase("")
						|| producerCountyAppointmentSegment.getStateCode()
								.equalsIgnoreCase(" ")) {
					FacesUtils.addInfoMessage(
							"producerCountyAppointmentSegmentStateCode",
							errorUtil.getMessage("no_state"));
					result = false;
				}
			}
		}


		if (producerCountyAppointmentSegment.getCountyStatus() != null) {
			if (producerCountyAppointmentSegment.getCountyStatus()
					.equalsIgnoreCase("")
					|| producerCountyAppointmentSegment.getCountyStatus()
							.equalsIgnoreCase(" ")) {
				FacesUtils.addInfoMessage(
						"producerCountyAppointmentSegmentCountyStatus",
						errorUtil.getMessage("C231"));
				result = false;
			}
		}
		if (operation.equalsIgnoreCase("ADD")) {
			if (producerCountyAppointmentSegment.getCountyStatus()
					.equalsIgnoreCase("T")) {
				FacesUtils.addInfoMessage(
						"producerCountyAppointmentSegmentCountyStatus",
						errorUtil.getMessage("C231"));
				result = false;

			}
		}

		if (producerCountyAppointmentSegment.getCountyStatus()
				.equalsIgnoreCase("T")) {
			if (producerCountyAppointmentSegment.getCountyTermDate() == null) {
				FacesUtils.addErrorMessage(
						"producerCountyAppointmentSegmentCountyTermDate",
						errorUtil.getMessage("C067"));
				result = false;
			}
		}

		if (producerCountyAppointmentSegment.getCountyStatus()
				.equalsIgnoreCase("T")) {
			if (producerCountyAppointmentSegment.getCountyTermReasonCode() == null) {
				FacesUtils.addErrorMessage(
						"producerCountyAppointmentSegmentCountyTermReasonCode",
						errorUtil.getMessage("C755"));
				result = false;
			}
		}

		if (producerCountyAppointmentSegment.getCountyTermDate() != null
				&& producerCountyAppointmentSegment.getCountyEffDate() != null) {
			if (producerCountyAppointmentSegment.getCountyTermDate().before(
					producerCountyAppointmentSegment.getCountyEffDate())) {
				FacesUtils.addErrorMessage(
						"producerCountyAppointmentSegmentCountyTermDate",
						errorUtil.getMessage("C071"));
				result = false;
			}
		}

		if (producerCountyAppointmentSegment.getCountyEffDate() == null) {
			FacesUtils.addErrorMessage(
					"producerCountyAppointmentSegmentCountyEffDate", errorUtil
							.getMessage("A002"));
			result = false;
		}

		if (operation.equalsIgnoreCase("ADD")) {
			ApptctyModel requestApptctyData =(ApptctyModelImpl)getBean("apptctyModel");
			requestApptctyData.setMstrCompanyCode(mstrCpyCode);
			requestApptctyData.setMstrAgentId(mstrAgentId);
			requestApptctyData.setStateCode(producerCountyAppointmentSegment
					.getStateCode());
			requestApptctyData
					.setStatCompanyCode(producerCountyAppointmentSegment
							.getStatutoryCompanyCode());
			requestApptctyData.setApptType(producerCountyAppointmentSegment
					.getAppointmentType());
			requestApptctyData.setCountyCode(producerCountyAppointmentSegment
					.getCountyCode());
			requestApptctyData.setCountyTermDt(producerCountyAppointmentSegment
					.getCountyTermDate());
			try {
				requestApptctyData.setCountyTermDt(DateHelper.parseDate9s(
						"99999999", "yyyyMMdd"));
			} catch (ParseException e1) {
				e1.printStackTrace();
				String message = "Error ocurred while processing: "
						+ e1.getMessage();
				FacesUtils.addInfoMessage(message);
			}
			try {
				ApptctyModel apptctyModel = ((ProducerAuthorizationCountyService) getService("producerAuthorizationCountyService"))
						.getApptctyPrimaryDetails(requestApptctyData,
								(PPlusUserContext) getUserContext());
				if (apptctyModel != null) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("C126"));
					return false;
				}
			} catch (BusinessException e1) {
				e1.printStackTrace();
				String message = "Error ocurred while processing: "
						+ e1.getMessage();
				FacesUtils.addInfoMessage(message);
			}
		}
		if (operation.equalsIgnoreCase("ADD")) {
			ApptModel requestApptData =(ApptModelImpl)getBean("apptModel");
			requestApptData.setMstrCompanyCode(mstrCpyCode);
			requestApptData.setMstrAgentId(mstrAgentId);
			requestApptData.setStateCode(producerCountyAppointmentSegment
					.getStateCode());
			requestApptData.setStatCompanyCode(producerCountyAppointmentSegment
					.getStatutoryCompanyCode());
			requestApptData.setApptType(producerCountyAppointmentSegment
					.getAppointmentType());

			try {
				List<ApptModel> apptList = ((ProducerAuthorizationCountyService) getService("producerAuthorizationCountyService"))
						.inquireAPPT(requestApptData,
								(PPlusUserContext) getUserContext());
				if (apptList.size() == 0) {
					FacesUtils.addErrorMessage(errorUtil.getMessage("no_appt"));
					return false;
				}
			} catch (Exception e) {
				e.printStackTrace();
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
						"transaction_error", e.getMessage()));
				saveMessages();
				return false;
			}
		}

		return result;
	}

	private String format(Date date , int nanos) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd-HH.mm.ss");
		return dateFormat.format(date) +  "." + String.valueOf(nanos).substring(0, 6);
		
	}
}
