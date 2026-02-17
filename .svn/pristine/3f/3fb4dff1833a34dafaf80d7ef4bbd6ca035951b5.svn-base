package com.csc.fsg.life.webapp.pplus.producer;

import java.text.ParseException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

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
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AchievementArea;
import com.csc.fsg.life.pplus.arch.bo.AchievementAreaImpl;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.OfficeGoals;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.OfficeGoalsService;
import com.csc.fsg.life.pplus.arch.service.ProducerInqChgDelService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAchievementArea;
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalIndex;
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalIndexGoalAchievementOccurs;
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalRecord;
import com.csc.fsg.life.pplus.producer.copyobject.AgentPersonalAchievementAreaCopyObject;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

public class ProducerAchievementsCustomBackingBean extends ProducerAchievementsBackingBean{

	InquiryRequest inquiryRequest;

	private String cpyCode;
	private String agentId;
	private String result;
	private String mstrAgentId;
	AgentPersonal agentPersonal;
	
	OfficeGoals officeGoals;
	
	
	
	FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public ProducerAchievementsCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerAchievementsCustom");
	}
	
	public void init() throws BusinessException {
		// Call framework first.
		if(isInitialized())
			return;
			
			super.init();
		
			if(FacesUtils.getSessionAttribute("selectedPanel")==null)
				setSelectedPanel("goals");
			else{
				setSelectedPanel((String)FacesUtils.getSessionAttribute("selectedPanel"));
				FacesUtils.removeSessionAttribute("selectedPanel");
			}
		
		
		
			PPlusUserContext context = (PPlusUserContext) getUserContext();
			Producer p = ((PPlusUserContext)getUserContext()).getCurrentProducer();
			Agency office = context.getCurrentAgency();
			cpyCode = p.getCompanyCode();
			agentId = p.getProducerId();
			mstrAgentId = p.getMstrAgentId();

			if (operation == null)
				setOperation("INQUIRY");
			if (getOperation().equalsIgnoreCase("INQUIRY"))
				fetchProducer();
			
			if (operationGoal == null)
				setOperationGoal("INQUIRY");
			if (getOperationGoal().equalsIgnoreCase("INQUIRY"))
				doInquiry();
			
			//Do not display 12/31/9999 if data is blank
			try{
			for (Iterator<ProducerGoalIndexGoalAchievementOccurs> iterator =  producerGoalIndex.getProducerGoalIndexGoalAchievementOccurs().iterator(); iterator.hasNext();){
				ProducerGoalIndexGoalAchievementOccurs goalObj= iterator.next();
				if(goalObj.getAchievementDate()!=null  && 
						goalObj.getAchievementDate().equals( DateHelper.parseDate9s("99999999", "yyyyMMdd")))
					goalObj.setAchievementDate(null);
				if(goalObj.getStatusDate()!=null  && 
						goalObj.getStatusDate().equals( DateHelper.parseDate9s("99999999", "yyyyMMdd")))
					goalObj.setStatusDate(null);
						
			}
			}catch (ParseException e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
				
			}
	}

	private String doInquiry() throws BusinessObjectException {
		try{
			ServiceParam param = buildServiceParam();
		    inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(cpyCode);
			inquiryRequest.setAgentId(agentId);
			inquiryRequest.setGoalLevel("02");
			
			producerGoalIndex =  (ProducerGoalIndex)((OfficeGoalsService) getService("officeGoalsService")).inquireAgents(param, inquiryRequest);			
				
			}catch (BusinessObjectException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "failure";
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "failure";
		} catch (BusinessException e) {
			String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
			if(!errorCode.equalsIgnoreCase("CE06"))
				FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "failure";
		}finally{
			initializeCopyObjects();
			setOperationGoal("INQUIRY");
		}
		return "success";
		
	}
	
	private void initializeCopyObjects() throws BusinessObjectException{
		if(producerGoalIndex==null){
			producerGoalIndex = (ProducerGoalIndex)getBean("producerGoalIndex");
			producerGoalIndex.init(getUserContext());
		}
		if(producerGoalRecord==null){
			producerGoalRecord = (ProducerGoalRecord)getBean("producerGoalRecord");
			producerGoalRecord.init(getUserContext());
		}
		}
	
	public String fetchProducer() throws BusinessObjectException {
		achievementArea.clear();
		Map<String,String> map = new HashMap<String, String>();
		map.put("01","January, ");
		map.put("02","February, ");
		map.put("03","March, ");
		map.put("04","April, ");
		map.put("05","May, ");
		map.put("06","June, ");
		map.put("07","July, ");
		map.put("08","August, ");
		map.put("09","September, ");
		map.put("10","October, ");
		map.put("11","November, ");
		map.put("12","December, ");
		// delegate to business service for fetch processing
		try {
			ServiceParam param = buildServiceParam();
			
			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());

			agentPersonal = (AgentPersonal)getBean("agentPersonal");
			agentPersonal.init(getUserContext());
			inquiryRequest.setCompanyCode(cpyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
			agentPersonal = (AgentPersonal) ((ProducerTemplateAddInitService) getService("producerTemplateAddInitService"))
					.inquireAgent(param, inquiryRequest);
			if(agentPersonal.getAgentPersonalAchievementArea().size()>0)
			{
				for(int j=0; j<agentPersonal.getAgentPersonalAchievementArea().size();j++)
				{
					String str = agentPersonal.getAgentPersonalAchievementArea().get(j).getAchievementDate().substring(4, 6);
					AchievementArea achievement = new AchievementAreaImpl();
					Iterator i = map.entrySet().iterator();
					while(i.hasNext())
					{
						Map.Entry<String, String> me = (Map.Entry) i.next();
						if(me.getKey().toString().equalsIgnoreCase(str))
						{
							String dte = me.getValue().toString()+ agentPersonal.getAgentPersonalAchievementArea().get(j).getAchievementDate().substring(0, 4);
							achievement.setAchievementDate(dte);
						}
					}
					achievement.setAchievementCode(agentPersonal.getAgentPersonalAchievementArea().get(j).getAchievementCode());
					achievement.setAchievementMm(agentPersonal.getAgentPersonalAchievementArea().get(j).getAchievementMm().toString());
					achievement.setAchievementYears(agentPersonal.getAgentPersonalAchievementArea().get(j).getAchievementYears());
					achievement.setAchievementYyyy(agentPersonal.getAgentPersonalAchievementArea().get(j).getAchievementYyyy().toString());
					achievement.setAchievementYyyyR(agentPersonal.getAgentPersonalAchievementArea().get(j).getAchievementYyyyR());
					achievement.setAchievementMmR(agentPersonal.getAgentPersonalAchievementArea().get(j).getAchievementMmR());
					achievementArea.add(achievement);
				}
			}
			setOperation("INQUIRY");

		} catch (BusinessException e) {
			
	 		String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
	 		if(!errorCode.equalsIgnoreCase("C075"))
	 			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return "failure";
		} finally {
			if (agentPersonal == null) {
				agentPersonal = (AgentPersonal)getBean("agentPersonal");
				agentPersonal.init(getUserContext());
			}
			agentPersonalAchievementArea = agentPersonal
					.createAgentPersonalAchievementArea();
			agentPersonalAchievementArea.init(getUserContext());
			if(agentPersonalAchievementArea.getAchievementMmR().equalsIgnoreCase("00"))
				setAchievementMmR(" ");
			if(agentPersonalAchievementArea.getAchievementYyyyR().equalsIgnoreCase("0000"))
				setAchievementYyyyR(" ");
					
			
		}
		return "success";
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void achievementAreaSelectedRowChanged(
			ValueChangeEvent event) throws ServiceManagerException,
			BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getAchievementAreaSelectedObject() != null)
		{	setOperation("ACH_ROW_SELECTED");
			setOperationGoal("");
			setAchievementCode(getAchievementAreaSelectedObject().getAchievementCode());
			agentPersonalAchievementArea.setAchievementYears(getAchievementAreaSelectedObject().getAchievementYears());
			setAchievementYyyyR(getAchievementAreaSelectedObject().getAchievementYyyyR());
			setAchievementMmR(getAchievementAreaSelectedObject().getAchievementMmR());
		}
		else
		{	setOperation("ACH_ROW_UNSELECTED");				
			// To clear the detail fields
			agentPersonalAchievementArea = (AgentPersonalAchievementArea)getBean("agentPersonalAchievementArea");
			agentPersonalAchievementArea.init(getUserContext());
			setAchievementYyyyR("");
			setAchievementMmR("");
		}
		
		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(
						FacesContext.getCurrentInstance(), null,
						"ACHIEVEMENTS");
		setSelectedPanel("achievements");
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	private void mapValues(ProducerGoalIndexGoalAchievementOccurs record) throws BusinessObjectException{
		if(record!=null){
			producerGoalRecord = (ProducerGoalRecord)getBean("producerGoalRecord");
			producerGoalRecord.setGoalLevel(record.getGoalLevel());
			producerGoalRecord.setAgentId(record.getAgentId());
			producerGoalRecord.setAgentProfile(record.getAgentProfile());
			producerGoalRecord.setGoalType(record.getGoalType());
			producerGoalRecord.setGoalAmount(record.getGoalAmount());
			producerGoalRecord.setBeginDate(record.getBeginDate());
			producerGoalRecord.setTargetDate(record.getTargetDate());
			producerGoalRecord.setActualAmount(record.getActualAmount());
			producerGoalRecord.setStatusDate(record.getStatusDate());
			producerGoalRecord.setAchievementDate(record.getAchievementDate());
			producerGoalRecord.setLastChangeDate(record.getLastChangeDate());
			producerGoalRecord.setLastChangeOperator(record.getLastChangeOperator());
			producerGoalRecord.setCompanyCode(record.getCompanyCode());
			producerGoalRecord.setTimeStamp(record.getTimeStamp());
			}
	}
	

	/**
	 * Value Change Event for the Goals Row clicked by user.
	 */
	public void producerGoalIndexGoalAchievementOccursSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException 
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getProducerGoalIndexGoalAchievementOccursSelectedObject() != null)
		{	
			mapValues(getProducerGoalIndexGoalAchievementOccursSelectedObject());			
		}
		
		if (event.getNewValue() == "") {
			setProducerGoalIndexGoalAchievementOccursSelectedRows(String.valueOf(event
					.getOldValue()));
		}
		//check if last changed is Bonus, system generated
		if(producerGoalRecord.getLastChangeOperator().equals("BONUS")){
			setWarning("WARN"); 	
		}
		setOperationGoal("GOAL_ROW_SELECTED");
		setSelectedPanel("goals");
		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(
						FacesContext.getCurrentInstance(), null,
						"ACHIEVEMENTS");

		FacesContext.getCurrentInstance().renderResponse();
	}
	
	public String processDelete() throws BusinessObjectException {
		setOperation("DELETE");
		if(getSelectedPanel().equalsIgnoreCase("achievements")){
		result = processSubmit();
		}else{
			if(producerGoalRecord.getGoalLevel().equalsIgnoreCase("01")){
				producerGoalRecord.setCompanyCode("TCC");
				producerGoalRecord.setMstrAgentId(mstrAgentId);
				producerGoalRecord.setLastChangeDate(new Date(System.currentTimeMillis()));
				//producerGoalRecord.setLastChangeOperator(getUserContext().getUserId());
			}
			if(producerGoalRecord.getLastChangeOperator().equals("BONUS")){
				if(confirm.equalsIgnoreCase("yes")){
					setConfirm("");
				result = delete();
				
				}else
					result = "failure";
			}else			
					result = delete();
		}
		if (result.equalsIgnoreCase("success"))
			FacesUtils.resetManagedBean("ProducerAchievementsBackingBean");
		else
			result.equalsIgnoreCase("failure");
			FacesUtils.resetManagedBean("ProducerAchievementsBackingBean");
		return result;
	}

	public String processSubmit() throws BusinessObjectException {
		
		boolean processed=true;
		if(getSelectedPanel().equalsIgnoreCase("achievements"))
			processed = processSubmitAchievements();
		if(getSelectedPanel().equalsIgnoreCase("goals"))
			processed = processSubmitGoals();
			
		if(processed){
			FacesUtils.setSessionAttribute("selectedPanel", getSelectedPanel());
		//	FacesUtils.resetManagedBean("ProducerAchievementsBackingBean");
			}
		
		return "ACHIEVEMENTS";
	}
		
	//process for the achievements panel
	private boolean processSubmitAchievements() throws BusinessObjectException {
		if(getOperation().equalsIgnoreCase("ADD") || getOperation().equalsIgnoreCase("ACH_ROW_SELECTED")){
			result = validate();
		if(result.equalsIgnoreCase("failure"))
			return false;
	}
		
		try {
			
				if(!getAchievementAreaSelectedRows().equalsIgnoreCase(""))
				{
					AgentPersonalAchievementArea achievement =  new AgentPersonalAchievementAreaCopyObject();
					achievement.init(getUserContext());
					achievement.setAchievementDate(getAchievementAreaSelectedObject().getAchievementYyyyR()+getAchievementAreaSelectedObject().getAchievementMmR());
					achievement.setAchievementCode(getAchievementAreaSelectedObject().getAchievementCode());
					achievement.setAchievementMm(Long.valueOf(getAchievementAreaSelectedObject().getAchievementMm()));
					achievement.setAchievementMmR(getAchievementAreaSelectedObject().getAchievementMmR());
					achievement.setAchievementYears(getAchievementAreaSelectedObject().getAchievementYears());
					achievement.setAchievementYyyy(Long.valueOf(getAchievementAreaSelectedObject().getAchievementYyyy()));
					achievement.setAchievementYyyyR(getAchievementAreaSelectedObject().getAchievementYyyyR());
					for( int i=0;i<agentPersonal.getAgentPersonalAchievementArea().size();i++)
					{
						if(agentPersonal.getAgentPersonalAchievementArea().get(i).getAchievementCode().equalsIgnoreCase(achievement.getAchievementCode()) &&
						   agentPersonal.getAgentPersonalAchievementArea().get(i).getAchievementDate().equalsIgnoreCase(achievement.getAchievementDate()) &&
						   agentPersonal.getAgentPersonalAchievementArea().get(i).getAchievementMm().compareTo(achievement.getAchievementMm())==0 &&
						   agentPersonal.getAgentPersonalAchievementArea().get(i).getAchievementMmR().equalsIgnoreCase(achievement.getAchievementMmR()) &&
						   agentPersonal.getAgentPersonalAchievementArea().get(i).getAchievementYears().compareTo(achievement.getAchievementYears())==0 &&
     					   agentPersonal.getAgentPersonalAchievementArea().get(i).getAchievementYyyyR().equalsIgnoreCase(achievement.getAchievementYyyyR()) &&
     					   agentPersonal.getAgentPersonalAchievementArea().get(i).getAchievementYyyy().compareTo(achievement.getAchievementYyyy())==0)
						{
							agentPersonal.getAgentPersonalAchievementArea().remove(agentPersonal.getAgentPersonalAchievementArea().get(i));
						}
					}
				}
			
		
			if(getOperation().equalsIgnoreCase("ADD") || getOperation().equalsIgnoreCase("ACH_ROW_SELECTED")){
				agentPersonalAchievementArea.setAchievementCode(getAchievementCode());
				agentPersonalAchievementArea.setAchievementYyyyR(getAchievementYyyyR());
				agentPersonalAchievementArea.setAchievementMmR(getAchievementMmR());
				agentPersonal.getAgentPersonalAchievementArea().add(agentPersonalAchievementArea);
			}
			update();
			setFieldChangeInd(false);
			FacesUtils.resetManagedBean("ProducerAchievementsBackingBean");
				
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return false;
		} catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return false;
		}
		return true;
	}
		
	//process submit for goals panel
	private boolean processSubmitGoals() throws BusinessObjectException {
		if(getSelectedPanel().equalsIgnoreCase("goals"))
				result = validateGoals();
		try{	
		if(result.equalsIgnoreCase("failure"))
					return false;
			
			if (getOperationGoal().equalsIgnoreCase("GOAL_ROW_SELECTED")){
				producerGoalRecord.setLastChangeDate(new Date(System.currentTimeMillis()));
				//producerGoalRecord.setLastChangeOperator(getUserContext().getUserId());
				if(getProducerGoalIndexGoalAchievementOccursSelectedObject()!=null){ 		//update
					if(producerGoalRecord.getGoalLevel().equalsIgnoreCase("01")){		
						producerGoalRecord.setMstrAgentId(mstrAgentId);
					}
					
					if(producerGoalRecord.getStatusDate()==null){
						{
					        producerGoalRecord.setStatusDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
					     }
					}
						if(producerGoalRecord.getAchievementDate()==null){
							{
						        producerGoalRecord.setAchievementDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
						     }
						}
						
						if(producerGoalRecord.getLastChangeOperator().equals("BONUS")){
							if(confirm.equalsIgnoreCase("yes")){
								setConfirm("");
								//producerGoalRecord.setLastChangeOperator(getUserContext().getUserId());
								result = updateGoal();
							}else{
								FacesContext.getCurrentInstance().getApplication()
								.getNavigationHandler().handleNavigation(
										FacesContext.getCurrentInstance(), null,
										"OFFICEGOALS");

						FacesContext.getCurrentInstance().renderResponse();
							}
					}else{
						producerGoalRecord.setLastChangeOperator(getUserContext().getUserId());
						result = updateGoal();
					}
				}
			}else if(getOperationGoal().equalsIgnoreCase("ADDGOAL")){							//add
				if(producerGoalRecord.getStatusDate()==null){
					{
				        producerGoalRecord.setStatusDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				     }
				}
					if(producerGoalRecord.getAchievementDate()==null){
						{
					        producerGoalRecord.setAchievementDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
					     }
					}
				if(producerGoalRecord.getGoalLevel().equalsIgnoreCase("01")){
					producerGoalRecord.setCompanyCode("TCC");
					producerGoalRecord.setMstrAgentId(mstrAgentId);
					producerGoalRecord.setLastChangeDate(new Date(System.currentTimeMillis()));
					producerGoalRecord.setLastChangeOperator(getUserContext().getUserId());
				}
				
				if(producerGoalRecord.getGoalLevel().equalsIgnoreCase("02")){
					producerGoalRecord.setCompanyCode(cpyCode);
					//producerGoalRecord.setAgentId(agentId);
					producerGoalRecord.setLastChangeDate(new Date(System.currentTimeMillis()));
					producerGoalRecord.setLastChangeOperator(getUserContext().getUserId());
				}
				
				if(producerGoalRecord.getGoalLevel().equalsIgnoreCase("03")){
					producerGoalRecord.setCompanyCode(cpyCode);
					//producerGoalRecord.setAgentId(agentId);
					producerGoalRecord.setLastChangeDate(new Date(System.currentTimeMillis()));
					producerGoalRecord.setLastChangeOperator(getUserContext().getUserId());
				}
				result = addGoal();
				setSelectedPanel("goals");
			}
		}catch (ParseException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
			return false;
		}
			if(result.equalsIgnoreCase("success"))
				FacesUtils.resetManagedBean("ProducerAchievementsBackingBean");
			
			return true;
	}

	
	//Achievement Validation
	private String validate() {

		if (getOperation().equalsIgnoreCase("ADD")
				&& agentPersonal.getAgentPersonalAchievementArea()
						.size() >= 15) {
			FacesUtils
					.addErrorMessage(errorUtil.getMessage("max_achievement"));
			setOperation("MaxAchievements");
			return "failure";
		}

		if (getAchievementCode().trim()
				.equalsIgnoreCase("")) {
			FacesUtils
					.addErrorMessage("achievementCode" , errorUtil.getMessage("invalid_achievement_cde"));
		} 
		
		if (agentPersonalAchievementArea.getAchievementYears().equals(Long.valueOf("0")))
				 {
			FacesUtils
					.addErrorMessage("agentPersonalAchievementAreaAchievementYears" , errorUtil.getMessage("no_yrs_of_achievement"));
		}

		if (getAchievementYyyyR().trim().equalsIgnoreCase(""))
				 {
			FacesUtils
					.addErrorMessage("achievementYyyyR" , errorUtil.getMessage("invalid_desig_yrs"));
		}
		
		if (getAchievementMmR().trim().equalsIgnoreCase(""))
		 {
			FacesUtils
			.addErrorMessage("achievementMmR" , errorUtil.getMessage("invalid_desig_mon"));
		 }

		if(FacesUtils.hasErrorMessages())
			return "failure";
		else
			return "success";
	}
	
	
	//Goal Validation
	private String validateGoals() {
	
		//Validate Goal Type has been filled
		if(producerGoalRecord.getGoalType().equalsIgnoreCase("")){
			{
		        FacesUtils.addErrorMessage("producerGoalRecordGoalType",errorUtil.getMessage("goal_type"));    
			}
		}	
				
		//Validation for Goal Amount
		if(producerGoalRecord.getGoalAmount().equals(0.0)){
			{
		        FacesUtils.addErrorMessage("producerGoalRecordGoalAmount",errorUtil.getMessage("goal_amnt"));    
			}
		}
		
		//Begin date needs to be entered 
		if(producerGoalRecord.getBeginDate()==null){
			{
		        FacesUtils.addErrorMessage("producerGoalRecordBeginDate",errorUtil.getMessage("bgn_date"));    
			}
		}	
		
		
		//Target Date must be entered
		if(producerGoalRecord.getTargetDate()==null){
			{
		        FacesUtils.addErrorMessage("producerGoalRecordTargetDate",errorUtil.getMessage("trgt_date"));    
			}
		}	
		
		//Validate if Goal-Level is 02
		if(producerGoalRecord.getGoalLevel().equalsIgnoreCase("02")){
			if(producerGoalRecord.getAgentId().trim().equalsIgnoreCase("")){
				{
			        FacesUtils.addErrorMessage("producerGoalRecordAgentId",errorUtil.getMessage("no_prdcr_id"));    
				}
			}		
		}
		//Validate if Goal-Level is 03
		if(producerGoalRecord.getGoalLevel().equalsIgnoreCase("03")){
			if(producerGoalRecord.getAgentId().trim().equalsIgnoreCase("")){
				{
			        FacesUtils.addErrorMessage("producerGoalRecordAgentId",errorUtil.getMessage("no_prdcr_id"));    
				}
			}	
			if(producerGoalRecord.getAgentProfile().trim().equalsIgnoreCase("")){
				{
			        FacesUtils.addErrorMessage("producerGoalRecordAgentProfile",errorUtil.getMessage("no_prfle"));    
				}
			}
		}
		
		/*Validate that the Max goals have not been entered
		if (getOperationGoal().equalsIgnoreCase("ADDGOAL")
				&& producerGoalIndex.getProducerGoalIndexGoalAchievementOccurs().size()>15) {
			FacesUtils
					.addErrorMessage(errorUtil.getMessage("max_goals"));
			setOperationGoal("MaxGoals");
			return "failure";
		}*/
		
		// Validation for beginning Date
		if(producerGoalRecord.getBeginDate()!=null && producerGoalRecord.getTargetDate()!=null &&
				producerGoalRecord.getStatusDate()!=null && producerGoalRecord.getAchievementDate()!=null){
			if( producerGoalRecord.getBeginDate().after((producerGoalRecord.getTargetDate())) ||
					producerGoalRecord.getBeginDate().after((producerGoalRecord.getStatusDate()))||
					producerGoalRecord.getBeginDate().after((producerGoalRecord.getAchievementDate()))){
		        FacesUtils.addErrorMessage("producerGoalRecordBeginDate",errorUtil.getMessage("bgn_date_gtr"));    
			}
		}
		
		if(FacesUtils.hasErrorMessages())
			return "failure";
		else
			return "success";
	}
	

	public String processAdd() throws BusinessObjectException {
		setSelectedPanel("achievements");
		agentPersonalAchievementArea = agentPersonal
				.createAgentPersonalAchievementArea();
		setOperation("ADD");
		setAchievementAreaSelectedRows("");
		setAchievementMmR(" ");
		setAchievementYyyyR(" ");
		return "ACHIEVEMENTS";
	}

	public String processAddGoal() throws BusinessObjectException {
		setSelectedPanel("goals");
		producerGoalRecord = (ProducerGoalRecord)getBean("producerGoalRecord");
		producerGoalRecord.init(getUserContext());
		setOperationGoal("ADDGOAL");
		setProducerGoalIndexGoalAchievementOccursSelectedRows("");
		
		return "ACHIEVEMENTS";
	}
	
	public List<SelectItem> getAchievementYyyyROptions()
	{
		List<SelectItem> dodYear=SelectHelper.setUpSelectItem(getUserContext(), "DodYear");
		SelectItem spaceValue = new SelectItem();
		spaceValue.setLabel(" ");
		spaceValue.setValue(" ");
		dodYear.set(0, spaceValue);
		return dodYear;
	}
	
	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("ProducerAchievementsBackingBean");
		return "ACHIEVEMENTS";
	}
	/**
	 * Invoke the business service to perform the update.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String update() {
		
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
 			((ProducerInqChgDelService)getService("producerInqChgDelService")).update(param, agentPersonal);
			// transaction processed successfully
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
	 * Invoke the business service to perform the update.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
		public String updateGoal() {
		
			// delegate to business service for update processing
			try {
				ServiceParam param = buildServiceParam();
					
				((OfficeGoalsService) getService("officeGoalsService")).update(param, producerGoalRecord);
		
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
		 * Invoke the business service to perform the add.
		 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
		 * error, and 'success' on success.
		 */
			public String addGoal() {
				
				// delegate to business service for add processing
				try {
					ServiceParam param = buildServiceParam();
						
					((OfficeGoalsService) getService("officeGoalsService")).add(param, producerGoalRecord);
			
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
			 * Invoke the business service to perform the delete.
			 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
			 * error, and 'success' on success.
			 */
			public String delete() {
				
				// delegate to business service for delete processing
		 		try {
		 			ServiceParam param = buildServiceParam();
		 			
		 			((OfficeGoalsService)getService("officeGoalsService")).delete(param, producerGoalRecord);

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
	
}
