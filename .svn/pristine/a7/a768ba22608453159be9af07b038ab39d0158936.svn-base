package com.csc.fsg.life.webapp.pplus.producer;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.faces.context.FacesContext;
import javax.faces.event.ActionEvent;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.richfaces.component.UITree;
import org.richfaces.component.html.HtmlTree;
import org.richfaces.model.ListRowKey;
import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.pplus.arch.bo.ApptctyModel;
import com.csc.fsg.life.pplus.arch.bo.ApptloaModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.ContedModel;
import com.csc.fsg.life.pplus.arch.bo.FinraModel;
import com.csc.fsg.life.pplus.arch.bo.LicloaModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.RevalModel;
import com.csc.fsg.life.pplus.arch.dao.RevalDAO;
import com.csc.fsg.life.pplus.arch.dao.RevalDAOImpl;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.arch.service.ProducerLicenseQTService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.pplus.common.PPlusBaseBackingBean;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;


public class ProducerLicenseQTBackingBean
	extends PPlusBaseBackingBean 
	implements LifeInitBean 
{
	
	 /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "";
	

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	
	private QuickTabBackingBean quickTabBackingBean;

	public QuickTabBackingBean getQuickTabBackingBean() { return quickTabBackingBean; }
	
	public void setQuickTabBackingBean(QuickTabBackingBean qt) { quickTabBackingBean = qt; }
	
	private SimpleTreeBean simpleTreeBean;

	public SimpleTreeBean getSimpleTreeBean() { return simpleTreeBean; }
	public void setSimpleTreeBean(SimpleTreeBean stb) { simpleTreeBean = stb; }
	
	private  String processMessage = "" ; 
	
	public void init()
		throws BusinessException
	{
		if(!isInitialized()){
			super.init();
			quickTabBackingBean.setActiveTab("LicensesSlider");

			/**
			 *	License
			 */
			PPlusUserContext puc= (PPlusUserContext)getUserContext();
			Producer producer = puc.getCurrentProducer();
			String mstrAgntId="";	
			
			//
			// Get APR record cause we need the MSTR_AGENT_ID for the license find
			//
			AprModel requestData = (AprModel)getBean("aprModel");
			requestData.setCompanyCode(producer.getCompanyCode());
			requestData.setAgentId(producer.getProducerId());
			try {
				AprModel aprData = ((DetailedSearchService)getService("detailedSearchService")).inquireAPRByCompanyCodeAgentId(requestData, getUserContext());
				
				mstrAgntId = aprData.getMstrAgentId();
				
			} catch (DataAccessException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessage(e.getMessage());
			}

			LicloaModel liclaoModel = (LicloaModel) getBean("licloaModel");
			ApptloaModel apptloaModel = (ApptloaModel) getBean("apptloaModel");
			FinraModel finraModel = (FinraModel) getBean("finraModel");
			ContedModel contedModel = (ContedModel)getBean("contedModel");
			ApptctyModel apptctyModel = (ApptctyModel)getBean("apptctyModel");

			List <LicloaModel> licloaList= new ArrayList <LicloaModel>();
			List <ApptloaModel> apptloaList= new ArrayList <ApptloaModel>();
			List <FinraModel> finraList= new ArrayList <FinraModel>();
			List <ContedModel> contedList= new ArrayList <ContedModel>();
			List <ApptctyModel> apptctyList= new ArrayList <ApptctyModel>();
			
			liclaoModel.setMstrAgentId(mstrAgntId);
			apptloaModel.setMstrAgentId(mstrAgntId);
			finraModel.setMstrAgentId(mstrAgntId);
			contedModel.setMstrAgentId(mstrAgntId);
			apptctyModel.setMstrAgentId(mstrAgntId);
			
			licloaList= ((ProducerLicenseQTService)getService("producerLicenseQTService")).selectListFromLICLOA(getUserContext(),liclaoModel );
			apptloaList= ((ProducerLicenseQTService)getService("producerLicenseQTService")).selectListFromAPPTLOA(getUserContext(),apptloaModel );
			finraList= ((ProducerLicenseQTService)getService("producerLicenseQTService")).selectListFromFINRA(getUserContext(),finraModel );
			contedList= ((ProducerLicenseQTService)getService("producerLicenseQTService")).selectListFromCONTED(getUserContext(),contedModel );
			apptctyList= ((ProducerLicenseQTService)getService("producerLicenseQTService")).selectListFromAPPTCTY(getUserContext(),apptctyModel );
			
			Map <String, AuthorityNodeData> licMap = new TreeMap<String, AuthorityNodeData>();
			Map <String, Integer> stateMap = new TreeMap<String, Integer>();
			Map <String, Integer> stateMapMain = new TreeMap<String, Integer>();
			
			
			int nodeIndex=0;
			int nodeIndex2=0;
			int childIndex=0;
		
			//Used to Alphabetize the state order before Tree is built
			if(contedList.size()>0){
				for(ContedModel conted : contedList){
					String contedState=conted.getStateCode();
					if(!stateMapMain.containsKey(contedState)){
						nodeIndex2++;
						stateMapMain.put(contedState.toUpperCase(), nodeIndex2);
					}
				}
			}
			if(licloaList.size()>0){
				for(LicloaModel licLoa : licloaList){
					String licloaState=licLoa.getStateCode();
					if(!stateMapMain.containsKey(licloaState)){
						nodeIndex2++;
						stateMapMain.put(licloaState, nodeIndex2);
					}
				}
			}
			if(apptloaList.size()>0){
				for(ApptloaModel apptLoa: apptloaList){
					String apptloaState=apptLoa.getStateCode();
					if(!stateMapMain.containsKey(apptloaState)){
						nodeIndex2++;stateMapMain.put(apptloaState.toUpperCase(), nodeIndex2);
					}
				}
			}
			if(finraList.size()>0){
				for(FinraModel finra : finraList){
					String finraState=finra.getStateCode();
					if(!stateMapMain.containsKey(finraState)){
						nodeIndex2++;
						stateMapMain.put(finraState.toUpperCase(), nodeIndex2);
					}
				}
			}
			if(apptctyList.size()>0){
				for(ApptctyModel apptCty: apptctyList){
					String apptctyState=apptCty.getStateCode();
					if(!stateMapMain.containsKey(apptctyState)){
						nodeIndex2++;
						stateMapMain.put(apptctyState.toUpperCase(), nodeIndex2);
					}
				}
			}
			//build List based on states
			List<String> stateMapKeys = new ArrayList<String>(stateMapMain.keySet());
			//reset stateMapMain to be used when building the tree
			stateMapMain.clear();
			
			//build tree
			for (int p = 0; p< stateMapKeys.size(); p++) {
				
			if(licloaList.size()>0){
				for(LicloaModel licLoa : licloaList){
					String licloaState=licLoa.getStateCode();
					if(stateMapKeys.get(p).equals(licLoa.getStateCode()))
					{
					if(!stateMapMain.containsKey(licloaState)){
						nodeIndex++;
						AuthorityNodeData stateNode = new AuthorityNodeData(licloaState, AuthorityNodeData.NodeFaceType.STATE_CODE, "STATE");
						stateNode.setMstrAgntId(mstrAgntId);
						licMap.put(Integer.toString(nodeIndex), stateNode);
						
						stateMapMain.put(licloaState, nodeIndex);
						
						childIndex=1;

						StringBuilder licloaEffDate = new StringBuilder(new SimpleDateFormat("MM/dd/yyyy").format(licLoa.getLicLoaEffDt()));
						StringBuilder licloaTermDate = new StringBuilder(new SimpleDateFormat("MM/dd/yyyy").format(licLoa.getLicLoaTermDt()));
						
						String childTreeIndex= Integer.toString(nodeIndex) + "." + Integer.toString(childIndex);
						
						String licloaRecord = "LICENSE" + "-" + licLoa.getLicenseType()+ "-"+licLoa.getLicenseLoa() + "-" + 
						licLoa.getLicenseLoaStatus() + "-" + licloaEffDate +
						"-" + licloaTermDate;
						AuthorityNodeData licNode = new AuthorityNodeData(licloaRecord, AuthorityNodeData.NodeFaceType.CHILD_RECORD, "LICENSES", licloaState);
						licMap.put(childTreeIndex, licNode);
						childIndex++;
						stateMap.put(licloaState, childIndex);
						
					}else{
						int index= stateMap.get(licloaState);
						
						StringBuilder licloaEffDate = new StringBuilder(new SimpleDateFormat("MM/dd/yyyy").format(licLoa.getLicLoaEffDt()));
						StringBuilder licloaTermDate = new StringBuilder(new SimpleDateFormat("MM/dd/yyyy").format(licLoa.getLicLoaTermDt()));
												
						String licloaRecord = "LICENSE" + "-" + licLoa.getLicenseType()+ "-"+licLoa.getLicenseLoa() + "-" + 
						licLoa.getLicenseLoaStatus() + "-" + licloaEffDate +
						"-" + licloaTermDate;
						
						//nodeIndex = stateMapMain.get((licloaState));
						
						String childTreeIndex= Integer.toString(stateMapMain.get((licloaState))) + "." + Integer.toString(index);
						
						index++;

						AuthorityNodeData licNode = new AuthorityNodeData(licloaRecord, AuthorityNodeData.NodeFaceType.CHILD_RECORD, "LICENSES", licloaState);
						licMap.put(childTreeIndex, licNode);
						stateMap.put(licloaState, index);
					}
					}
				}
			}
			
			if(apptloaList.size()>0){
				for(ApptloaModel apptLoa: apptloaList){
					String apptloaState=apptLoa.getStateCode();
					if(stateMapKeys.get(p).equals(apptLoa.getStateCode()))
					{
					if(!stateMapMain.containsKey(apptloaState)){
						nodeIndex++;
						AuthorityNodeData stateNode = new AuthorityNodeData(apptloaState, AuthorityNodeData.NodeFaceType.STATE_CODE, "STATE");
						stateNode.setMstrAgntId(mstrAgntId);
						licMap.put(Integer.toString(nodeIndex), stateNode);
						
						stateMapMain.put(apptloaState.toUpperCase(), nodeIndex);
						
						childIndex=1;
												
						StringBuilder apptloaEffDate = new StringBuilder(new SimpleDateFormat("MM/dd/yyyy").format(apptLoa.getApptLoaEffDt()));
						StringBuilder apptloaTermDate = new StringBuilder(new SimpleDateFormat("MM/dd/yyyy").format(apptLoa.getApptLoaTermDt()));
						
						String childTreeIndex= Integer.toString(nodeIndex) + "." + Integer.toString(childIndex);
						
						String apptloaRecord = "APPT" + "-" + apptLoa.getStatCompanyCode() + "-" +
						apptLoa.getLoaCode() + "-" + apptLoa.getApptType() + "-" +
						apptLoa.getApptLoaStatus() + "-" + apptloaEffDate +
						"-" + apptloaTermDate;

						AuthorityNodeData apptNode = new AuthorityNodeData(apptloaRecord, AuthorityNodeData.NodeFaceType.CHILD_RECORD, "APPOINTMENTS", apptloaState);
						licMap.put(childTreeIndex, apptNode);

						childIndex++;
						stateMap.put(apptloaState, childIndex);
						
					}else{
						int index= stateMap.get(apptloaState);
						
						StringBuilder apptloaEffDate = new StringBuilder(new SimpleDateFormat("MM/dd/yyyy").format(apptLoa.getApptLoaEffDt()));
						StringBuilder apptloaTermDate = new StringBuilder(new SimpleDateFormat("MM/dd/yyyy").format(apptLoa.getApptLoaTermDt()));
												
						String apptloaRecord = "APPT" + "-" + apptLoa.getStatCompanyCode() + "-" +
						apptLoa.getLoaCode() + "-" + apptLoa.getApptType() + "-" +
						apptLoa.getApptLoaStatus() + "-" + apptloaEffDate +
						"-" + apptloaTermDate;
						
						//nodeIndex = stateMapMain.get((apptloaState));
						
						
						String childTreeIndex= Integer.toString(stateMapMain.get((apptloaState))) + "." + Integer.toString(index);
						
						index++;
						
						AuthorityNodeData apptNode = new AuthorityNodeData(apptloaRecord, AuthorityNodeData.NodeFaceType.CHILD_RECORD, "APPOINTMENTS", apptloaState);
						licMap.put(childTreeIndex, apptNode);

						stateMap.put(apptloaState, index);
					}
					}
				}
			}
			
			if(finraList.size()>0){
				for(FinraModel finra : finraList){
					String finraState=finra.getStateCode();
					if(stateMapKeys.get(p).equals(finra.getStateCode()))
					{
					if(!stateMapMain.containsKey(finraState)){
						nodeIndex++;
						AuthorityNodeData stateNode = new AuthorityNodeData(finraState, AuthorityNodeData.NodeFaceType.STATE_CODE, "STATE");
						stateNode.setMstrAgntId(mstrAgntId);
						licMap.put(Integer.toString(nodeIndex), stateNode);
						
						stateMapMain.put(finraState.toUpperCase(), nodeIndex);
						
						childIndex=1;
												
						StringBuilder finraEffDate = new StringBuilder(new SimpleDateFormat("MM/dd/yyyy").format(finra.getFinraEffDt()));
						StringBuilder finraTermDate = new StringBuilder(new SimpleDateFormat("MM/dd/yyyy").format(finra.getFinraTermDt()));
						
						String childTreeIndex= Integer.toString(nodeIndex) + "." + Integer.toString(childIndex);
						
						String finraRecord = "FINRA" + "-" + finra.getFinraSeriesCode() + "-" +
						"-" + finraEffDate +
						"-" + finraTermDate;
						
						AuthorityNodeData apptNode = new AuthorityNodeData(finraRecord, AuthorityNodeData.NodeFaceType.CHILD_RECORD, "FINRA", finraState);
						licMap.put(childTreeIndex, apptNode);

						childIndex++;
						stateMap.put(finraState, childIndex);
						
					}else{
						int index= stateMap.get(finraState);
						
						StringBuilder finraEffDate = new StringBuilder(new SimpleDateFormat("MM/dd/yyyy").format(finra.getFinraEffDt()));
						StringBuilder finraTermDate = new StringBuilder(new SimpleDateFormat("MM/dd/yyyy").format(finra.getFinraTermDt()));
												
						String finraRecord = "FINRA" + "-" + finra.getFinraSeriesCode() + "-" +
						"-" + finraEffDate +
						"-" + finraTermDate;
						
						//nodeIndex = stateMapMain.get((finraState));
						
						String childTreeIndex= Integer.toString(stateMapMain.get((finraState))) + "." + Integer.toString(index);
						
						index++;
						
						AuthorityNodeData apptNode = new AuthorityNodeData(finraRecord, AuthorityNodeData.NodeFaceType.CHILD_RECORD, "FINRA", finraState);
						licMap.put(childTreeIndex, apptNode);

						stateMap.put(finraState, index);
					}
					}
				}
			}
			
			if(apptctyList.size()>0){
				for(ApptctyModel apptCty: apptctyList){
					String apptctyState=apptCty.getStateCode();
					if(stateMapKeys.get(p).equals(apptCty.getStateCode()))
					{
					if(!stateMapMain.containsKey(apptctyState)){
						nodeIndex++;
						AuthorityNodeData stateNode = new AuthorityNodeData(apptctyState, AuthorityNodeData.NodeFaceType.STATE_CODE, "STATE");
						stateNode.setMstrAgntId(mstrAgntId);
						licMap.put(Integer.toString(nodeIndex), stateNode);
						
						stateMapMain.put(apptctyState.toUpperCase(), nodeIndex);
						
						childIndex=1;
												
						StringBuilder apptctyEffDate = new StringBuilder(new SimpleDateFormat("MM/dd/yyyy").format(apptCty.getCountyEffDt()));
						StringBuilder apptctyTermDate = new StringBuilder(new SimpleDateFormat("MM/dd/yyyy").format(apptCty.getCountyTermDt()));
						
						String childTreeIndex= Integer.toString(nodeIndex) + "." + Integer.toString(childIndex);
						
						String apptctyRecord = "CTY" + "-" + apptCty.getCountyCode() + "-" +
						apptctyEffDate + "-" + apptctyTermDate;
						
						AuthorityNodeData apptNode = new AuthorityNodeData(apptctyRecord, AuthorityNodeData.NodeFaceType.CHILD_RECORD, "COUNTY", apptctyState);
						licMap.put(childTreeIndex, apptNode);

						childIndex++;
						stateMap.put(apptctyState, childIndex);
						
					}else{
						int index= stateMap.get(apptctyState);
						
						StringBuilder apptctyEffDate = new StringBuilder(new SimpleDateFormat("MM/dd/yyyy").format(apptCty.getCountyEffDt()));
						StringBuilder apptctyTermDate = new StringBuilder(new SimpleDateFormat("MM/dd/yyyy").format(apptCty.getCountyTermDt()));
												
						String apptctyRecord = "CTY" + "-" + apptCty.getCountyCode() + "-" +
						apptctyEffDate + "-" + apptctyTermDate;
						
						//nodeIndex = stateMapMain.get((apptctyState));
						
						String childTreeIndex= Integer.toString(stateMapMain.get((apptctyState))) + "." + Integer.toString(index);
						
						index++;
						
						AuthorityNodeData apptNode = new AuthorityNodeData(apptctyRecord, AuthorityNodeData.NodeFaceType.CHILD_RECORD, "COUNTY", apptctyState);
						licMap.put(childTreeIndex, apptNode);

						stateMap.put(apptctyState, index);
					}	
					}
				}
			}
			
			if(contedList.size()>0){
				for(ContedModel conted : contedList){
					String contedState=conted.getStateCode();
					if(stateMapKeys.get(p).equals(conted.getStateCode()))
					{
					if(!stateMapMain.containsKey(contedState)){
						nodeIndex++;
						AuthorityNodeData stateNode = new AuthorityNodeData(contedState, AuthorityNodeData.NodeFaceType.STATE_CODE, "STATE");
						stateNode.setMstrAgntId(mstrAgntId);
						licMap.put(Integer.toString(nodeIndex), stateNode);

						stateMapMain.put(contedState.toUpperCase(), nodeIndex);
						
						childIndex=1;
												
						StringBuilder contedEffDate = new StringBuilder(new SimpleDateFormat("MM/dd/yyyy").format(conted.getCeuEffectiveDt()));
						StringBuilder contedTermDate = new StringBuilder(new SimpleDateFormat("MM/dd/yyyy").format(conted.getCeuExpirationDt()));
						
						String childTreeIndex= Integer.toString(nodeIndex) + "." + Integer.toString(childIndex);
						
						String contedRecord = "CONTED" + "-" + conted.getProductTraining() + "-" +
						conted.getCourseHours() + "-" + contedEffDate +
						"-" + contedTermDate;
						
						AuthorityNodeData apptNode = new AuthorityNodeData(contedRecord, AuthorityNodeData.NodeFaceType.CHILD_RECORD, "CETRAINING", contedState);
						licMap.put(childTreeIndex, apptNode);

						childIndex++;
						stateMap.put(contedState, childIndex);
					}else{
						int index= stateMap.get(contedState);
						
						StringBuilder contedEffDate = new StringBuilder(new SimpleDateFormat("MM/dd/yyyy").format(conted.getCeuEffectiveDt()));
						StringBuilder contedTermDate = new StringBuilder(new SimpleDateFormat("MM/dd/yyyy").format(conted.getCeuExpirationDt()));
												
						String contedRecord = "CONTED" + "-" + conted.getProductTraining() + "-" +
						conted.getCourseHours() + "-" + contedEffDate +
						"-" + contedTermDate;
						
						//nodeIndex = stateMapMain.get((contedState));
						
						String childTreeIndex= Integer.toString(stateMapMain.get((contedState))) + "." + Integer.toString(index);
						
						index++;
						
						AuthorityNodeData apptNode = new AuthorityNodeData(contedRecord, AuthorityNodeData.NodeFaceType.CHILD_RECORD, "CETRAINING", contedState);
						licMap.put(childTreeIndex, apptNode);

						stateMap.put(contedState, index);
					}
					}
				}
			}
			}
			FacesUtils.setSessionAttribute("licMap", licMap);
		}
	}

	/**
	 * This method is used to indicate that the page is displayed 
	 * in a quick view tab.
	 * 
	 * @return A flag indicating that the page supported by this  
	 *         backing bean is rendered in a quick view tab.
	 */
	@Override
	protected boolean isQuickView()
	{
		return true;
	}

	/**
	 * Gets the ProducerLicenseQTService business service.
	 * @return The service.
	 */
	public ProducerLicenseQTService getProducerLicenseQTService()
	{
		return (ProducerLicenseQTService)getService("producerLicenseQTService");
	}

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the submit button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isSubmitRendered() {	return !isSuccessful(); }

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the delete button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isDeleteRendered() {	return !isSuccessful(); }

    /**
	 * Returns the functional identifier used for security for this event.
	 * @return the functional identifier used for security for this event.
	 */
	public String getFunctionalIdentifier()
	{
		return functionalIdentifier;
	}

    /**
	 * Returns the business event type for this event.
	 * @return the business event type for this event.
	 */
	public String getBusinessEventType()
	{
		return businessEventType;
	}

	@SuppressWarnings("unchecked")
	public void viewDetail(ActionEvent event){
		setProcessMessage("");
		HtmlTree tree = (HtmlTree)(event.getComponent().getParent().getParent().getParent());
		String rowKey = ((ListRowKey<Integer>)tree.getRowKey()).get(0).toString();
		AuthorityNodeData obj = (AuthorityNodeData)tree.getRowData();
		FacesUtils.setSessionAttribute("selectedTreeChild", obj.getStateCode()+ "-" +obj.getValue());
		FacesUtils.setSessionAttribute("rowKey", rowKey);
		String selectedNode= obj.getNodeType();
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(), null, selectedNode);
		FacesContext.getCurrentInstance().renderResponse();	
	}

	/**
	 * @return the processMessage
	 */
	public String getProcessMessage() {
		return processMessage;
	}

	/**
	 * @param processMessage the processMessage to set
	 */
	public void setProcessMessage(String processMessage) {
		this.processMessage = processMessage;
	}
	
	public void revalidate(ActionEvent event){
		HtmlTree tree = (HtmlTree)(event.getComponent().getParent().getParent().getParent());
		AuthorityNodeData obj = (AuthorityNodeData)tree.getRowData();
		String rowKey = ((ListRowKey<Integer>)tree.getRowKey()).get(0).toString();
		FacesUtils.setSessionAttribute("rowKey", rowKey);
		RevalModel revalModel = (RevalModel) getBean("revalModel");
		RevalDAO revalDao = new RevalDAOImpl(getUserContext());
		
		revalModel.setMstrAgentId(obj.getMstrAgntId());
		revalModel.setStateCode(obj.getStateCode());
		
		List<RevalModel>revalList = new ArrayList<RevalModel>();
		revalList =revalDao.selectListFromREVAL(revalModel);
		if(!revalList.isEmpty()){
			setProcessMessage(obj.getStateCode()+": Record Already Exists");
		}
		else{
			revalDao.insertREVAL(revalModel);
			setProcessMessage(obj.getStateCode() + ": Record Added Succesfully");
		}
	}
	
	@SuppressWarnings("unchecked")
	public Boolean adviseNodeOpened(UITree tree)
	{
		String rowKey = (String)FacesUtils.getSessionAttribute("rowKey");
		if(rowKey == null)
			return false;
		else if(rowKey.substring(0).equalsIgnoreCase(((ListRowKey<Integer>)tree.getRowKey()).get(0).toString())){
			return true;
		}
		return false;
	}
}