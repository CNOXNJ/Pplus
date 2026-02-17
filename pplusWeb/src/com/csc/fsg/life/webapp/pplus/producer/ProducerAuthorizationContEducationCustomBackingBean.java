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
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.ContedModel;
import com.csc.fsg.life.pplus.arch.bo.ContedModelImpl;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.ProducerEducation;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.arch.service.ProducerAuthorizationContEducationService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.copyobject.ProducerContEducationSegmentCopyObject;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class ProducerAuthorizationContEducationCustomBackingBean extends
ProducerAuthorizationContEducationBackingBean {
	
	private String mstrCpyCode;
	private String mstrAgentId;
	private FacesErrorUtil errorUtil = null;
	private String result;
	private Timestamp timestamp;
	
	/**
	 * Default constructor.
	 */
	public ProducerAuthorizationContEducationCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerAuthorizationContEducationCustom");
	}

	public void init()
	throws BusinessException
	{
		// Call framework first.
		if (isInitialized())
			return;
		if(getOperation() == null ||getOperation().equalsIgnoreCase(""))
			setOperation("INQUIRY");
		if(!isInitialized())
			super.init();
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Producer producer = context.getCurrentProducer();
		mstrCpyCode = producer.getCompanyCode();
		mstrAgentId = producer.getProducerId();
		AprModel requestData = (AprModel)getBean("aprModel");
		requestData.setCompanyCode(mstrCpyCode);
		requestData.setAgentId(mstrAgentId);
		DetailedSearchService detailedSearchService = (DetailedSearchService)getService("detailedSearchService");
		AprModel aprModel = (AprModel)detailedSearchService.inquireAPRByCompanyCodeAgentId(requestData, getUserContext());
		
		mstrCpyCode=aprModel.getMstrCompanyCode();
		mstrAgentId=aprModel.getMstrAgentId();
		producerContEducationSegment=new ProducerContEducationSegmentCopyObject();
		producerContEducationSegment.setMstrCompanyCode(mstrCpyCode);
		producerContEducationSegment.setMstrAgentId(mstrAgentId);
		
		inquireIndex();
	}
	
	/**
	 * Inquires the index 
	 * @return
	 * @throws BusinessObjectException
	 */
	public String inquireIndex() throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		try {
			List<String> str = new ArrayList<String>();
			ContedModelImpl requestData = new ContedModelImpl();
			requestData.setMstrCompanyCode(mstrCpyCode);
			requestData.setMstrAgentId(mstrAgentId);
			List<ContedModel> indexList=((ProducerAuthorizationContEducationService) getService("producerAuthorizationContEducationService")).getContedIndex(requestData,(PPlusUserContext)getUserContext());
			if(indexList!=null){
				for (int i=0;i<indexList.size();i++){
					ProducerEducation producerEducationObj= (ProducerEducation)getBean("producerEducation");
					producerEducationObj.setState(indexList.get(i).getStateCode());
					producerEducationObj.setProductTraining(indexList.get(i).getProductTraining());
					producerEducationObj.setHours(indexList.get(i).getCourseHours().toString());
					producerEducationObj.setEffDate(indexList.get(i).getCeuEffectiveDt());
					producerEducationObj.setTermDate(indexList.get(i).getCeuExpirationDt());
// SHK
					producerEducationObj.setCourseNumber(indexList.get(i).getCourseNumber());
// SHK
					producerEducation.add(producerEducationObj);
				}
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
				
				for(int i=0; i<producerEducation.size();i++)
				{
					ProducerEducation model = (ProducerEducation)producerEducation.get(i);
					
					if(model.getTermDate()==null)
					{
						
						try {
							model.setTermDate(DateHelper.parseDate9s("99999999",null));
						} catch (ParseException e) {
							e.printStackTrace();
						}
					}
						
					
					if(model.getHours().equalsIgnoreCase(str.get(3).toString()) &&
					   model.getState().equalsIgnoreCase(str.get(0).toString())&&
					   DateHelper.toFormattedString(model.getEffDate()).equals(str.get(4).toString())&&
					   model.getProductTraining().equalsIgnoreCase(str.get(2).toString())&&
					   DateHelper.toFormattedString(model.getTermDate()).equals(str.get(5).toString()))
					{
						setProducerEducationSelectedRows("ProducerEducation_"+i);
						producerContEducationSegment.setStateCode(model.getState());
						producerContEducationSegment.setProductTraining(model.getProductTraining());
						producerContEducationSegment.setCourseHours(Long.parseLong(model.getHours()));
						producerContEducationSegment.setCeuEffectiveDate(model.getEffDate());
						producerContEducationSegment.setCeuExpirationDate(model.getTermDate());
// SHK
						producerContEducationSegment.setCourseNumber(model.getCourseNumber());
// SHK
					}
				}
				setOperation("UPDATE");
				FacesUtils.setSessionAttribute("selectedTreeChild", null);
			}
		} catch (BusinessException e) {
	 		String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
	 		if(!errorCode.equalsIgnoreCase("S888"))
	 			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}
		return "success";
	}
	
	/**
	 * Populates the detail fields when a row is selected
	 * @param producerEducation
	 * @return
	 * @throws BusinessObjectException
	 */
	public String fetchDetails(ProducerEducation producerEducation) throws BusinessObjectException
	{
		// delegate to business service for fetch processing
		try {	
			//Inquiring Details from CONTED Table
			ContedModelImpl requestData = new ContedModelImpl();
			requestData.setMstrCompanyCode(mstrCpyCode);
			requestData.setMstrAgentId(mstrAgentId);
			requestData.setStateCode(producerEducation.getState());
			requestData.setProductTraining(producerEducation.getProductTraining());
			requestData.setCeuEffectiveDt(producerEducation.getEffDate());
// SHK
			requestData.setCourseNumber(producerEducation.getCourseNumber());
// SHK
			ContedModel contedModel=((ProducerAuthorizationContEducationService) getService("producerAuthorizationContEducationService")).getContedDetails(requestData, (PPlusUserContext)getUserContext());
			producerContEducationSegment.setStateCode(contedModel.getStateCode());
			producerContEducationSegment.setProductTraining(contedModel.getProductTraining());
			producerContEducationSegment.setCourseHours(contedModel.getCourseHours().longValue());
			producerContEducationSegment.setCeuEffectiveDate(contedModel.getCeuEffectiveDt());
			producerContEducationSegment.setLastChangeDate(contedModel.getLastChangeDte());
			producerContEducationSegment.setLastChangeOperator(contedModel.getLastChangeOper());
			if(contedModel.getCeuExpirationDt().equals(DateHelper.parseDate("12/31/9999", "mmddyyyy")))
				producerContEducationSegment.setCeuExpirationDate(null);
				else
					producerContEducationSegment.setCeuExpirationDate(contedModel.getCeuExpirationDt());
			timestamp = contedModel.getTimeStamp();
// SHK
			producerContEducationSegment.setCourseNumber(contedModel.getCourseNumber());
// SHK
			
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		}
		return "success";
	}

	/**
	 * Invoked when Selected row is changed
	 */
	public void producerEducationSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}
			if (getProducerEducationSelectedObject() != null)
			{
				producerContEducationSegment.setOldCeuEffectiveDate(getProducerEducationSelectedObject().getEffDate());
				producerContEducationSegment.setOldMstrAgentId(mstrAgentId);
				producerContEducationSegment.setOldMstrCompanyCode(mstrCpyCode);
				producerContEducationSegment.setOldProductTraining(getProducerEducationSelectedObject().getProductTraining());
				producerContEducationSegment.setOldStateCode(getProducerEducationSelectedObject().getState());
				fetchDetails(getProducerEducationSelectedObject());
			}
				
			setOperation("UPDATE");
			if (event.getNewValue() == "") {
				setProducerEducationSelectedRows(String.valueOf(event
						.getOldValue()));
			}
			FacesContext.getCurrentInstance().getApplication()
					.getNavigationHandler().handleNavigation(
							FacesContext.getCurrentInstance(), null,
							"CETRAINING");

			FacesContext.getCurrentInstance().renderResponse();
	}
	/**
	 * Validates the User's input
	 * @return
	 */
	private String validate()
	{	
		String validationResult="pass";
		if(producerContEducationSegment.getCeuEffectiveDate()== null)
		{
			FacesUtils.addErrorMessage("producerContEducationSegmentCeuEffectiveDate",errorUtil.getMessage("no_eff_dte"));
			validationResult = "fail" ;
		}
		if(getOperation().equalsIgnoreCase("ADD")){
			if(producerContEducationSegment.getStateCode().equalsIgnoreCase(""))
			{
				FacesUtils.addErrorMessage("producerContEducationSegmentStateCode",errorUtil.getMessage("no_state"));
				validationResult = "fail" ;
			}
			if(producerContEducationSegment.getProductTraining().equalsIgnoreCase(""))
			{
				FacesUtils.addErrorMessage("producerContEducationSegmentProductTraining",errorUtil.getMessage("no_prd_trng"));
				validationResult = "fail" ;
			}
			if(producerContEducationSegment.getCourseHours()==0)
			{
				FacesUtils.addErrorMessage("courseHours",errorUtil.getMessage("no_course_hours"));
				validationResult = "fail" ;
			}
		
			if(producerContEducationSegment.getCourseHours()<=0 ||producerContEducationSegment.getCourseHours()>99)
			{
				FacesUtils.addErrorMessage("courseHours",errorUtil.getMessage("invalid_course_hours"));
				validationResult = "fail" ;
			}
			
		}
		if(producerContEducationSegment.getCeuEffectiveDate()!= null && producerContEducationSegment.getCeuExpirationDate()!= null)
		{
			if(producerContEducationSegment.getCeuExpirationDate().before(producerContEducationSegment.getCeuEffectiveDate()))
			{
				FacesUtils.addErrorMessage("producerContEducationSegmentCeuExpirationDate",errorUtil.getMessage("invalid_term_date"));
				validationResult = "fail" ;
			}
		}
		if(producerContEducationSegment.getCeuExpirationDate()== null)
		{
			try {
				producerContEducationSegment.setCeuExpirationDate(DateHelper.parseDate9s("99991231","yyyyMMdd"));
			} catch (BusinessObjectException e) {
				e.printStackTrace();
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		
		return validationResult ; 
	}
	
	/**
	 * Adds a CE/Training Record
	 * @return
	 */
	public void processAdd()
	{	
		try {
			if (!(confirm.equalsIgnoreCase("no"))) {
				producerContEducationSegment.setCeuEffectiveDate(null);
				producerContEducationSegment.setCeuExpirationDate(null);
				producerContEducationSegment.setCourseHours(null);
				producerContEducationSegment.setProductTraining("");
				producerContEducationSegment.setStateCode("");
// SHK
				producerContEducationSegment.setCourseNumber("");
// SHK
				setOperation("ADD");
				setProducerEducationSelectedRows("");
			}
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
	}
	
	public String add()
	{
		try {
			ServiceParam param = buildServiceParam();
			((ProducerAuthorizationContEducationService)getService("producerAuthorizationContEducationService")).add(param, producerContEducationSegment);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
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
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
            return "failure";
		}
		return "success";
	}
	
	/**
	 * Refreshes the page
	 * @return
	 */
	public String processCancel()
	{
		FacesUtils.resetManagedBean("ProducerAuthorizationContEducationBackingBean");
		return "CETRAINING";
	}
	
	/**
	 * Deletes a CE/Training Record
	 * @return
	 */
	public String processDelete()
	{
		try {
			producerContEducationSegment.setOldCeuEffectiveDate(null);
			producerContEducationSegment.setOldMstrAgentId("");
			producerContEducationSegment.setOldMstrCompanyCode("");
			producerContEducationSegment.setOldProductTraining("");
			producerContEducationSegment.setOldStateCode("");
			producerContEducationSegment.setStateCode(getProducerEducationSelectedObject().getState());
			producerContEducationSegment.setProductTraining(getProducerEducationSelectedObject().getProductTraining());
			producerContEducationSegment.setCeuEffectiveDate(getProducerEducationSelectedObject().getEffDate());
// SHK
			producerContEducationSegment.setCourseNumber(getProducerEducationSelectedObject().getCourseNumber());
// SHK
			ServiceParam param = buildServiceParam();
			((ProducerAuthorizationContEducationService)getService("producerAuthorizationContEducationService")).delete(param, producerContEducationSegment);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			FacesUtils.resetManagedBean("ProducerAuthorizationContEducationBackingBean");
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
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
            return "failure";
		}
		return "success";
	}
	
	/**
	 * Updates the CE/Training record
	 * @return
	 */
	public String update()
	{
		try {
			
			ServiceParam param = buildServiceParam();
			producerContEducationSegment.setStateCode(getProducerEducationSelectedObject().getState());
			producerContEducationSegment.setProductTraining(getProducerEducationSelectedObject().getProductTraining());
// SHK 03/27/2012 126178
//			producerContEducationSegment.setCeuEffectiveDate(getProducerEducationSelectedObject().getEffDate());
//			producerContEducationSegment.setCourseHours(new Long(getProducerEducationSelectedObject().getHours()));
// SHK 03/27/2012 126178
			producerContEducationSegment.setTimeStamp(format(timestamp, timestamp.getNanos()));
			((ProducerAuthorizationContEducationService)getService("producerAuthorizationContEducationService")).update(param, producerContEducationSegment);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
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
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
            return "failure";
		}
		return "success";
	}
	
	public String processSubmit()
	{	
		
		if(validate().equalsIgnoreCase("pass")) {
			if(getOperation().equalsIgnoreCase("ADD"))
				result=add();
			if(getOperation().equalsIgnoreCase("UPDATE"))
				result=update();
			if(result.equalsIgnoreCase("success"))	
				FacesUtils.resetManagedBean("ProducerAuthorizationContEducationBackingBean");
			return result;
		}else
			return "failure";
	}
	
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
}
