package com.csc.fsg.life.webapp.pplus.producer;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.SortedSet;
import java.util.TreeSet;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.faces.model.SelectItem;

import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.avm.RulesManagerAvmImpl;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Earnings;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.EarningsIndex;
import com.csc.fsg.life.pplus.producer.bo.EarningsIndexEarns;
import com.csc.fsg.life.pplus.producer.bo.MiscellaneousEarnings;
import com.csc.fsg.life.pplus.producer.bo.MiscellaneousEarningsAccumEarnOcc;
import com.csc.fsg.life.pplus.producer.bo.MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators;
import com.csc.fsg.life.rules.IRulesManager;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

public class ProducerEarningsCustomBackingBean extends ProducerEarningsBackingBean {
	
	private FacesErrorUtil errorUtil = null;
	
	Producer producer;
	MiscellaneousEarnings miscellaneousEarnings ;
	EarningsIndex earningsIndex ;
// SHK
	private List<SelectItem> priorYearEndDateOptions = null;
// SHK
	/**
	 * Default constructor.
	 */
	public ProducerEarningsCustomBackingBean()
	{
		super();
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerEarningsCustom");
	}
	
	public void init() throws BusinessException
	{
		if(!isInitialized())
			setSelectedPanel("producerEarningsIndex");
		if (isInitialized())
		{
			if(operation.equalsIgnoreCase("init"))
				setSelectedPanel(selectedPanel);
				
			return;
		}
		
		super.init();
		
		producer = ((PPlusUserContext)getUserContext()).getCurrentProducer();
		
		InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
		inquiryRequest.init(getUserContext()); 
		
		if(getCompanyCode() == null)
			setCompanyCode(producer.getCompanyCode());
		
		if(getAgentId() == null)
			setAgentId(producer.getProducerId().trim());
			
		inquiryRequest.setCompanyCode(getCompanyCode());
		inquiryRequest.setAgentId(DAOUtils.getJustifiedString(getAgentId(), 10));
		miscellaneousEarnings = (MiscellaneousEarnings)getProducerEarningsService().inquire(buildServiceParam(), inquiryRequest);
		initializeMiscEarnings();
		operation = "init" ; 

	}
	
	/**
	 * Loads the default values in case no data found
	 * @throws BusinessObjectException
	 */
	private void initializeMiscEarnings() throws BusinessObjectException{
		miscellaneousEarningsAccumEarnOcc = (MiscellaneousEarningsAccumEarnOcc)getBean("miscellaneousEarningsAccumEarnOcc");
		miscellaneousEarningsAccumEarnOcc.init(getUserContext());
		setSegmentId("CY");
		populateMiscEarningsDetail();
	}

	public String showEarnings()
	{
		try
		{
			ServiceParam param = buildServiceParam();
			
			if(miscellaneousEarnings == null)
			{
				InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
				inquiryRequest.init(getUserContext());
				inquiryRequest.setCompanyCode(getCompanyCode());
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(getAgentId(), 10));
				
				miscellaneousEarnings = (MiscellaneousEarnings)getProducerEarningsService().inquire(param, inquiryRequest);
			}
			
			Map<Long, String> busCode = new HashMap<Long, String>();
			busCode.put(new Long(01),"Annuity");
			busCode.put(new Long(02),"Universal Life");
			busCode.put(new Long(03),"Interest Sensitive Whole Life");
			busCode.put(new Long(04),"Traditional Life");
// SHK
			busCode.put(new Long(05),"Health");
			double localTaxableIncome = 0d;
			Calendar cal = Calendar.getInstance();
// SHK
			earnings.clear();
			for(int i=0 ; i< miscellaneousEarnings.getMiscellaneousEarningsAccumEarnOcc().size() ; i++)
			{
				MiscellaneousEarningsAccumEarnOcc miscEarnObj =  miscellaneousEarnings.getMiscellaneousEarningsAccumEarnOcc().get(i);
				
				if(getEarningPeriod().contains(miscEarnObj.getSegmentId()))
				{
					
					if(getEarningPeriod().equalsIgnoreCase("PY1") && ! miscEarnObj.getPeriodEndDate().equals(getEarningsEndDate()))	
					continue ;
					
					if(getEarningPeriod().equalsIgnoreCase("PY2") && ! miscEarnObj.getPeriodEndDate().equals(getEarningsEndDate()))
						continue ;
					
					if(getEarningPeriod().equalsIgnoreCase("PY3") && ! miscEarnObj.getPeriodEndDate().equals(getEarningsEndDate()))
					continue ;
					
					if(getEarningPeriod().equalsIgnoreCase("PY4") && ! miscEarnObj.getPeriodEndDate().equals(getEarningsEndDate()))	
					continue ;
					
					if(getEarningPeriod().equalsIgnoreCase("PY5") && ! miscEarnObj.getPeriodEndDate().equals(getEarningsEndDate()))
					continue ;
// SHK
					if (getEarningPeriod().equalsIgnoreCase("PY")) {
						cal.setTime(miscEarnObj.getPeriodEndDate());
						StringBuffer date = new StringBuffer();
						date.append(cal.get(Calendar.MONTH) + 1);
						date.append("/");
						date.append(cal.get(Calendar.DAY_OF_MONTH));
						date.append("/");
						date.append(cal.get(Calendar.YEAR));
						if (!date.toString().equals(getPriorYearEndDate())) {
							continue;
						}
					}
// SHK
// SHK 01/26/2012 126671
					localTaxableIncome -= miscEarnObj.getTaxablePayeePaidEarnings();
// SHK 01/26/2012 126671
					for(int j = 0 ; j< miscEarnObj.getMiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators().size() ; j++)
					{
						
						MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators miscEarnAccumObj = miscEarnObj.getMiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators().get(j);
						
						if(getBusinessCode() != null && ! getBusinessCode().contains(miscEarnAccumObj.getBusinessCode().toString()))
// SHK 11/20/2014
							if (!getBusinessCode().trim().equals(""))
// SHK 11/20/2014
							continue;
							
						Earnings earnObj = (Earnings)getBean("earnings");
						earnObj.setEarningCat(busCode.get(miscEarnAccumObj.getBusinessCode()));
						earnObj.setOverWriting(null);
						earnObj.setWriting(null);
						earnings.add(earnObj);
						
						Earnings earnObj1 = (Earnings)getBean("earnings");
						earnObj1.setEarningCat("FIRST YEAR");						
						earnObj1.setOverWriting(miscEarnAccumObj.getOverwriteFirstYear());					
						earnObj1.setWriting(miscEarnAccumObj.getLevel1FirstYear());											
						earnings.add(earnObj1);
						
						Earnings earnObj2 = (Earnings)getBean("earnings");
						earnObj2.setEarningCat("RENEWALS");
						earnObj2.setOverWriting(miscEarnAccumObj.getOverwriteRenewals());
						earnObj2.setWriting(miscEarnAccumObj.getLevel1Renewals());					
						earnings.add(earnObj2);
						
						Earnings earnObj3 = (Earnings)getBean("earnings");
						earnObj3.setEarningCat("SERVICE FEES");
						earnObj3.setOverWriting(miscEarnAccumObj.getOverwriteServiceFees());
						earnObj3.setWriting(miscEarnAccumObj.getLevel1ServiceFees());											
						earnings.add(earnObj3);
						
						Earnings earnObj4 = (Earnings)getBean("earnings");
						earnObj4.setEarningCat("ABC COMMISSIONS");
						earnObj4.setOverWriting(miscEarnAccumObj.getOverwriteAssetBasedComm());
						earnObj4.setWriting(miscEarnAccumObj.getLevel1AssetBasedComm());
						earnings.add(earnObj4);
						
						Earnings earnObj5 = (Earnings)getBean("earnings");
						earnObj5.setEarningCat("COST OF INSURANCE");
						earnObj5.setOverWriting(miscEarnAccumObj.getOverwriteCostOfInsurance());
						earnObj5.setWriting(miscEarnAccumObj.getLevel1CostOfInsurance());
						earnings.add(earnObj5);						
						
						Earnings earnObj6 = (Earnings)getBean("earnings");
						earnObj6.setEarningCat("EXPENSE ALLOWANCE");
						earnObj6.setOverWriting(miscEarnAccumObj.getOverwriteExpenseAllowances());
						earnObj6.setWriting(miscEarnAccumObj.getLevel1ExpenseAllowances());
						earnings.add(earnObj6);						
						
						Earnings earnObj7 = (Earnings)getBean("earnings");
						earnObj7.setEarningCat("TOTAL ADVANCES");
						earnObj7.setOverWriting(null);
						earnObj7.setWriting(miscEarnAccumObj.getTotalAdvances());
						earnings.add(earnObj7);						
						
						Earnings earnObj8 = (Earnings)getBean("earnings");
						earnObj8.setEarningCat("ADVANCE OFFSET BY EARNINGS");
						earnObj8.setOverWriting(null);
						earnObj8.setWriting(miscEarnAccumObj.getAdvancesOffsetByEarnings());
						earnings.add(earnObj8);						
						
						Earnings earnObj9 = (Earnings)getBean("earnings");
						earnObj9.setEarningCat("ADVANCE OFFSET BY RECOUPMENT");
						earnObj9.setOverWriting(null);
						earnObj9.setWriting(miscEarnAccumObj.getAdvancesOffsetByRecoupment());
						earnings.add(earnObj9);
						
						Earnings earnObj10 = (Earnings)getBean("earnings");
						earnObj10.setEarningCat("ADVANCE BALANCE");
						earnObj10.setOverWriting(null);
						earnObj10.setWriting(miscEarnAccumObj.getAdvanceBalance());
						earnings.add(earnObj10);
						
						Earnings earnObj11 = (Earnings)getBean("earnings");
						earnObj11.setEarningCat("RETAINED COMMISSION");
						earnObj11.setOverWriting(null);
						earnObj11.setWriting(miscEarnAccumObj.getRetainedCommBalance());
						earnings.add(earnObj11);
// SHK
						localTaxableIncome += miscEarnAccumObj.getLevel1FirstYear().doubleValue();
						localTaxableIncome += miscEarnAccumObj.getOverwriteFirstYear().doubleValue();
						localTaxableIncome += miscEarnAccumObj.getLevel1Renewals().doubleValue();
						localTaxableIncome += miscEarnAccumObj.getOverwriteRenewals().doubleValue();
						localTaxableIncome += miscEarnAccumObj.getLevel1ServiceFees().doubleValue();
						localTaxableIncome += miscEarnAccumObj.getOverwriteServiceFees().doubleValue();
						localTaxableIncome += miscEarnAccumObj.getLevel1AssetBasedComm().doubleValue();
						localTaxableIncome += miscEarnAccumObj.getOverwriteAssetBasedComm().doubleValue();
						localTaxableIncome += miscEarnAccumObj.getLevel1CostOfInsurance().doubleValue();
						localTaxableIncome += miscEarnAccumObj.getOverwriteCostOfInsurance().doubleValue();
						localTaxableIncome += miscEarnAccumObj.getLevel1ExpenseAllowances().doubleValue();
						localTaxableIncome += miscEarnAccumObj.getOverwriteExpenseAllowances().doubleValue();
						localTaxableIncome += miscEarnAccumObj.getRetainedCommBalance().doubleValue();

						localTaxableIncome += miscEarnAccumObj.getTotalAdvances().doubleValue();
						localTaxableIncome -= miscEarnAccumObj.getAdvancesOffsetByEarnings().doubleValue();
						localTaxableIncome -= miscEarnAccumObj.getAdvancesOffsetByRecoupment().doubleValue();
// SHK
					}
				}
			}
// SHK
			setTaxableIncome(localTaxableIncome);
// SHK
		}
		catch(BusinessObjectException businessObjectException)
		{
			FacesUtils.addErrorMessage(businessObjectException.getMessage());
			saveMessages();
		}
		catch(ServiceManagerException serviceManagerException)
		{
			FacesUtils.addErrorMessage(serviceManagerException.getMessage());
			saveMessages();
		}
		catch(BusinessException businessException)
		{
			FacesUtils.addErrorMessage(businessException.getMessage());
			saveMessages();
		}
		operation = "showEarnings" ;
		return "EARNINGS" ;
	}
	
	/**
	 * Fetches EarningIndex Records by E0040 and populates them in EarningsIndexEarnsTableModel.
	 */
	public String showEarningsIndexEarns()
	{
		ServiceParam param = buildServiceParam();
		writingFirstYearTotal = new Double(0);
		writingRenewalsTotal = new Double(0);
		overWritingFirstYearTotal = new Double(0);
		overWritingRenewalsTotal = new Double(0);
// SHK
		Calendar cal = Calendar.getInstance();
// SHK
		try {
			if(earningsIndex == null){
				InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
				inquiryRequest.init(getUserContext());
				inquiryRequest.setMasterAgentId(producer.getMstrAgentId());
				inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
				earningsIndex = (EarningsIndex)getProducerEarningsService().inquireEarningsIndexEarns(param, inquiryRequest);
			}
			
			if(getEarningIndexBusinessCodeInd() != null)
				if(getEarningIndexPeriodInd() != null)
				{
					earningsIndexEarns.clear();

					for (Iterator<EarningsIndexEarns> iterator = earningsIndex.getEarningsIndexEarns().iterator(); iterator.hasNext();) {
						EarningsIndexEarns earnObj = iterator.next();
						
						if(getEarningIndexBusinessCodeInd().equalsIgnoreCase("B"))
							if(getEarningIndexBusinessCode() == null || getEarningIndexBusinessCode().trim().length() == 0 ||
// SHK
								! earnObj.getBusinessCode().equals(getEarningIndexBusinessCode()))
// SHK
								continue ;
// SHK
						String businessCode = earnObj.getBusinessCode();
						if (businessCode != null) {
							earnObj.setBusinessCodeDesc(businessCode);

							Map<String, String> keys = AllowableValuesHelper.createKeys(getUserContext(), false);
							Map<String, String> coreAndDisplayDomain = RulesManagerAvmImpl.getInstance().getCoreAndDisplayValues("BusinessCode", keys);
							Iterator<Map.Entry<String, String>> i = coreAndDisplayDomain.entrySet().iterator();
							while (i.hasNext()) {
								Map.Entry<String, String> me = i.next();
								if (me.getKey().toString().equalsIgnoreCase(businessCode)) {
									earnObj.setBusinessCodeDesc(me.getValue().toString());
								}
							}
						}
// SHK
						if(getEarningIndexPeriodInd().contains(earnObj.getSegmentId()))
						{
							if(getEarningIndexPeriodInd().equalsIgnoreCase("PY1") && ! earnObj.getPeriodEndDate().equals(getEarningsIndexEndDate()))	
							continue ;
							
							if(getEarningIndexPeriodInd().equalsIgnoreCase("PY2") && ! earnObj.getPeriodEndDate().equals(getEarningsIndexEndDate()))	
							continue ;
							
							if(getEarningIndexPeriodInd().equalsIgnoreCase("PY3") && ! earnObj.getPeriodEndDate().equals(getEarningsIndexEndDate()))
								continue ;
							
							if(getEarningIndexPeriodInd().equalsIgnoreCase("PY4") && ! earnObj.getPeriodEndDate().equals(getEarningsIndexEndDate()))
							continue ;
							
							if(getEarningIndexPeriodInd().equalsIgnoreCase("PY5") && ! earnObj.getPeriodEndDate().equals(getEarningsIndexEndDate()))
							continue ;
// SHK
							if (getEarningIndexPeriodInd().equalsIgnoreCase("PY")) {
								cal.setTime(earnObj.getPeriodEndDate());
								StringBuffer date = new StringBuffer();
								date.append(cal.get(Calendar.MONTH) + 1);
								date.append("/");
								date.append(cal.get(Calendar.DAY_OF_MONTH));
								date.append("/");
								date.append(cal.get(Calendar.YEAR));
								if (!date.toString().equals(getEarningIndexPriorYearEndDate())) {
									continue;
								}
							}
// SHK
							writingFirstYearTotal 	+= earnObj.getLevel1FirstYear();
							writingRenewalsTotal 	+= earnObj.getLevel1Renewals();
							overWritingFirstYearTotal 	+= earnObj.getOverwriteFirstYear();
							overWritingRenewalsTotal 	+= earnObj.getOverwriteRenewals();
							
							earningsIndexEarns.add(earnObj);
						}
					}
				}
				else
					FacesUtils.addErrorMessage("earningIndexPeriodInd" , errorUtil.getMessage("enter_valid_segmentIdIndicator"));
			else
				FacesUtils.addErrorMessage("earningIndexBusinessCodeInd" , errorUtil.getMessage("enter_valid_businessCodeIndicator"));
			
			totalEarnings = writingFirstYearTotal + writingRenewalsTotal + overWritingFirstYearTotal + overWritingRenewalsTotal ;

		} catch (BusinessException e) {
			FacesUtils.addErrorMessage(e.getMessage());
		}
		return "EARNINGS" ;
	}
		
	public String processCancel()
	{
		FacesUtils.resetManagedBean("ProducerEarningsBackingBean");
		return "EARNINGS" ;
	}

	/**
	 * Populates the detail fields
	 * @throws BusinessObjectException 
	 */
	private void populateMiscEarningsDetail() throws BusinessObjectException 
	{
		miscellaneousEarningsAccumEarnOcc = (MiscellaneousEarningsAccumEarnOcc)getBean("miscellaneousEarningsAccumEarnOcc");
		miscellaneousEarningsAccumEarnOcc.init(getUserContext());
		
// SHK
		Calendar cal = Calendar.getInstance();
// SHK
		// if segmentId requested from UI is PY1/PY2/PY3/PY4/PY5
		// then get the period end date from the ProducerEarnings Screen with respect to the 
		// index value of PY.
		if(getSegmentId().contains("PY"))
		{
// SHK
/*
			String index = getSegmentId().substring(2,3);
			try {
				Class delegateClass = Class.forName("com.csc.fsg.life.webapp.pplus.producer.ProducerEarningsCustomBackingBean");
				Method method = delegateClass.getMethod("getPriorYear"+index+"EndDate", new Class[] {});
				tempDate = (Date)method.invoke(this, new Object[] {});
			} catch (ClassNotFoundException e) {
				e.printStackTrace();
			}
			catch (NoSuchMethodException e) {
				e.printStackTrace();
			}
			catch (IllegalAccessException e) {
				e.printStackTrace();
			}
			catch (InvocationTargetException e) {
				e.printStackTrace();
			}
*/
// SHK
		}
// SHK
		if (miscellaneousEarnings != null) {
			getMiscellaneousPriorYearEndDateOptions();
// SHK 01/20/2012 125453
			this.priorYearEndDateOptions.clear();
// SHK 01/20/2012 125453
			for (Iterator<MiscellaneousEarningsAccumEarnOcc> iterator = miscellaneousEarnings.getMiscellaneousEarningsAccumEarnOcc().iterator(); iterator.hasNext();) {
				MiscellaneousEarningsAccumEarnOcc miscEarn = iterator.next();
				if (miscEarn.getSegmentId().equalsIgnoreCase("PY")) {
					cal.setTime(miscEarn.getPeriodEndDate());

					StringBuffer label = new StringBuffer();
					label.append(cal.get(Calendar.MONTH) + 1);
					label.append("/");
					label.append(cal.get(Calendar.DAY_OF_MONTH));
					label.append("/");
					label.append(cal.get(Calendar.YEAR));

					SelectItem item = new SelectItem();
					item.setLabel(label.toString());
					item.setValue(label.toString());

					this.priorYearEndDateOptions.add(item);
				}
			}
		}
// SHK
		if(miscellaneousEarnings != null)
			for (Iterator<MiscellaneousEarningsAccumEarnOcc> iterator = miscellaneousEarnings.getMiscellaneousEarningsAccumEarnOcc().iterator(); iterator.hasNext();) {
				MiscellaneousEarningsAccumEarnOcc miscellaneousEarningsAccumEarnOccLocal = iterator.next();				
				if(getSegmentId().contains(miscellaneousEarningsAccumEarnOccLocal.getSegmentId())){
// SHK
					if (getSegmentId().equalsIgnoreCase("PY")) {
						cal.setTime(miscellaneousEarningsAccumEarnOccLocal.getPeriodEndDate());
						StringBuffer date = new StringBuffer();
						date.append(cal.get(Calendar.MONTH) + 1);
						date.append("/");
						date.append(cal.get(Calendar.DAY_OF_MONTH));
						date.append("/");
						date.append(cal.get(Calendar.YEAR));
						if (!date.toString().equals(getMiscellaneousPriorYearEndDate())) {
							continue;
						}
					}
// SHK
					miscellaneousEarningsAccumEarnOcc = miscellaneousEarningsAccumEarnOccLocal;
					break;
				}
			}
		
		nonCommissionEarnings = miscellaneousEarningsAccumEarnOcc.getNonCommissionEarnings();
		
		salaryEarnings = miscellaneousEarningsAccumEarnOcc.getSalaryEarnings();
		
		expenseReimbursements= miscellaneousEarningsAccumEarnOcc.getExpenseReimbursements();
		
		advanceInterestCharges= miscellaneousEarningsAccumEarnOcc.getAdvanceInterestCharges();
		
		secondary1InterestCharges= miscellaneousEarningsAccumEarnOcc.getSecondary1InterestCharges();
		
		secondary2InterestCharges= miscellaneousEarningsAccumEarnOcc.getSecondary2InterestCharges();
		
		interestEarnings= miscellaneousEarningsAccumEarnOcc.getInterestEarnings();
		
		unrecognizedInterest= miscellaneousEarningsAccumEarnOcc.getUnrecognizedInterest();
		
		miscNonTaxableEarnings= miscellaneousEarningsAccumEarnOcc.getMiscNonTaxableEarnings();
		
		taxablePayeePaidEarnings= miscellaneousEarningsAccumEarnOcc.getTaxablePayeePaidEarnings();
		
		nontaxablePayeePaidEarnings= miscellaneousEarningsAccumEarnOcc.getNontaxablePayeePaidEarnings();
		
		totalMiscDeductions= miscellaneousEarningsAccumEarnOcc.getTotalMiscDeductions();
	}
	
	/**
	 * Show Earning button click event in the Misc. Earning Section.
	 * @param event
	 * @return
	 * @throws BusinessObjectException 
	 */
	public String showEarning() throws BusinessObjectException{
		populateMiscEarningsDetail();
		operation = "showEarnings" ;
		return "EARNINGS";
	}
	
	public void earningsIndexEarningPeriodChanged(ValueChangeEvent event)
	throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();
		
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (event.getNewValue() != null
				&& !event.getNewValue().toString().trim().equalsIgnoreCase("")) {
			
			earningsIndexEarns.clear();
			writingFirstYearTotal 	=null;
			writingRenewalsTotal 	=null;
			overWritingFirstYearTotal 	=null;
			overWritingRenewalsTotal 	=null;
			totalEarnings=null;
			
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			earningsIndex = (EarningsIndex)getBean("earningsIndex");
			
			SortedSet<java.util.Date> periodEndDateTempList = new TreeSet<java.util.Date>();		
			try {
				inquiryRequest.init(getUserContext());
				inquiryRequest.setMasterAgentId(producer.getMstrAgentId());
				inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
				
				earningsIndex = (EarningsIndex)getProducerEarningsService().inquireEarningsIndexEarns(buildServiceParam(), inquiryRequest);
			} catch (BusinessException e1) {
				e1.printStackTrace();
			}
			
			// constructing a set of PeriodEndDates for Segment Id = PY
			for (Iterator iterator = earningsIndex.getEarningsIndexEarns().iterator(); iterator.hasNext();) {
				EarningsIndexEarns earnObj = (EarningsIndexEarns) iterator.next();
				if(earnObj.getSegmentId().equalsIgnoreCase("PY"))
				{
					if(periodEndDateTempList.contains(earnObj.getPeriodEndDate()))
						continue ;
					periodEndDateTempList.add(earnObj.getPeriodEndDate());
				}
			}
			
			// Sequentially fetching the last element, that is highest in value.
			// Fetching a new list with sequentially removing the last element.
			try {
				Date indexFirstYear=null,indexSecondYear=null,indexThirdYear=null,indexFourthYear=null,indexFifthYear=null;
// SHK
/*
				if(periodEndDateTempList.size()!=0){
				indexFirstYear=(periodEndDateTempList.last());
				periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}
				
				if(periodEndDateTempList.size()!=0){
				indexSecondYear=(periodEndDateTempList.last());
				periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}
				
				if(periodEndDateTempList.size()!=0){
				indexThirdYear=(periodEndDateTempList.last());
				periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}
				
				if(periodEndDateTempList.size()!=0){
				indexFourthYear=(periodEndDateTempList.last());
				periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}
				
				if(periodEndDateTempList.size()!=0){
				indexFifthYear=(periodEndDateTempList.last());
				}
*/
				if (periodEndDateTempList.size() > 0) {
					this.priorYearEndDateOptions.clear();
					Calendar cal = Calendar.getInstance();
					Iterator<java.util.Date> iter = periodEndDateTempList.iterator();
					while (iter.hasNext()) {
						Date date = iter.next();
						cal.setTime(date);

						StringBuffer label = new StringBuffer();
						label.append(cal.get(Calendar.MONTH) + 1);
						label.append("/");
						label.append(cal.get(Calendar.DAY_OF_MONTH));
						label.append("/");
						label.append(cal.get(Calendar.YEAR));

						SelectItem item = new SelectItem();
						item.setLabel(label.toString());
						item.setValue(label.toString());

						this.priorYearEndDateOptions.add(item);
					}
				}
// SHK
				if(getEarningIndexPeriodInd().equalsIgnoreCase("PY1"))
					setEarningsIndexEndDate(indexFirstYear);
				else if(getEarningIndexPeriodInd().equalsIgnoreCase("PY2"))
					setEarningsIndexEndDate(indexSecondYear);
				else if(getEarningIndexPeriodInd().equalsIgnoreCase("PY3"))
					setEarningsIndexEndDate(indexThirdYear);
				else if(getEarningIndexPeriodInd().equalsIgnoreCase("PY4"))
					setEarningsIndexEndDate(indexFourthYear);
				else if(getEarningIndexPeriodInd().equalsIgnoreCase("PY4"))
					setEarningsIndexEndDate(indexFifthYear);
				else if(getEarningIndexPeriodInd().equalsIgnoreCase("CP"))
					setEarningsIndexEndDate(null);
				else if(getEarningIndexPeriodInd().equalsIgnoreCase("CY"))
					setEarningsIndexEndDate(null);
				else if(getEarningIndexPeriodInd().equalsIgnoreCase("PP"))
					setEarningsIndexEndDate(null);
				else if(getEarningIndexPeriodInd().equalsIgnoreCase("VE"))
					setEarningsIndexEndDate(null);
				else if(getEarningIndexPeriodInd().equalsIgnoreCase("XX"))
					setEarningsIndexEndDate(null);
// SHK
				else if(getEarningIndexPeriodInd().equalsIgnoreCase("PY")) {
					if (periodEndDateTempList.size() > 0) {
						setEarningsIndexEndDate(periodEndDateTempList.last());
					}
				}
// SHK
			} catch (NoSuchElementException e) {
				// The SortedSet has now exhausted.
			}
		}
		event.getNewValue();
		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null,
						"EARNINGS");
		FacesContext.getCurrentInstance().renderResponse();
		setSelectedPanel("producerEarningsIndex");
			
	}
	
	public void earningPeriodChanged(ValueChangeEvent event)
	throws ServiceManagerException, BusinessException {
		UIComponent component = event.getComponent();
		
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (event.getNewValue() != null
				&& !event.getNewValue().toString().trim().equalsIgnoreCase("")) {
			earnings.clear();
			Date CP=null,CY=null,PP=null;
// SHK
			setTaxableIncome(0d);
// SHK
			List<MiscellaneousEarningsAccumEarnOcc> accumulators = miscellaneousEarnings.getMiscellaneousEarningsAccumEarnOcc();
			SortedSet<java.util.Date> periodEndDateTempList = new TreeSet<java.util.Date>();
			for (Iterator<MiscellaneousEarningsAccumEarnOcc> iterator = accumulators.iterator(); iterator.hasNext();) {
				MiscellaneousEarningsAccumEarnOcc miscellaneousEarningsAccumEarnOcc = iterator
						.next();
				
				if(miscellaneousEarningsAccumEarnOcc.getSegmentId().equalsIgnoreCase("CP"))
				{
					CP=miscellaneousEarningsAccumEarnOcc.getPeriodEndDate();
					continue ;
				}
				if(miscellaneousEarningsAccumEarnOcc.getSegmentId().equalsIgnoreCase("CY"))
				{
					CY=miscellaneousEarningsAccumEarnOcc.getPeriodEndDate();
					continue ;
				}
				if(miscellaneousEarningsAccumEarnOcc.getSegmentId().equalsIgnoreCase("PP"))
				{
					PP=miscellaneousEarningsAccumEarnOcc.getPeriodEndDate();
					continue ;
				}
				if(miscellaneousEarningsAccumEarnOcc.getSegmentId().equalsIgnoreCase("PY"))
				{
					if(periodEndDateTempList.contains(miscellaneousEarningsAccumEarnOcc.getPeriodEndDate()))
						continue ;
					periodEndDateTempList.add(miscellaneousEarningsAccumEarnOcc.getPeriodEndDate());
				}
			}
			
			// Sequentially fetching the last element, that is highest in value.
			// Fetching a new list with sequentially removing the last element.
			try {
				Date firstEndDate=null,secondEndDate=null,thirdEndDate=null,fourthEndDate=null,fifthEndDate=null;
// SHK
/*
				if(periodEndDateTempList.size()!=0){
				firstEndDate=periodEndDateTempList.last();
				periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}
				
				if(periodEndDateTempList.size()!=0){
				secondEndDate=periodEndDateTempList.last();
				periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}
				
				if(periodEndDateTempList.size()!=0){
				thirdEndDate=periodEndDateTempList.last();
				periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}
				
				if(periodEndDateTempList.size()!=0){
				fourthEndDate=periodEndDateTempList.last();
				periodEndDateTempList = periodEndDateTempList.headSet(periodEndDateTempList.last());
				}
				
				if(periodEndDateTempList.size()!=0){
					fifthEndDate=periodEndDateTempList.last();
				}
*/
				if (periodEndDateTempList.size() > 0) {
					this.priorYearEndDateOptions.clear();
					Calendar cal = Calendar.getInstance();
					Iterator<java.util.Date> iter = periodEndDateTempList.iterator();
					while (iter.hasNext()) {
						Date date = iter.next();
						cal.setTime(date);

						StringBuffer label = new StringBuffer();
						label.append(cal.get(Calendar.MONTH) + 1);
						label.append("/");
						label.append(cal.get(Calendar.DAY_OF_MONTH));
						label.append("/");
						label.append(cal.get(Calendar.YEAR));

						SelectItem item = new SelectItem();
						item.setLabel(label.toString());
						item.setValue(label.toString());

						this.priorYearEndDateOptions.add(item);
					}
				}
// SHK
				List<SelectItem> list = getPriorYearEndDateOptions();
				if(getEarningPeriod().equals("PY1"))
					setEarningsEndDate(firstEndDate);
				else if(getEarningPeriod().equals("PY2"))
					setEarningsEndDate(secondEndDate);
				else if(getEarningPeriod().equals("PY3"))
					setEarningsEndDate(thirdEndDate);
				else if(getEarningPeriod().equals("PY4"))
					setEarningsEndDate(fourthEndDate);
				else if(getEarningPeriod().equals("PY5"))
					setEarningsEndDate(fifthEndDate);
				else if(getEarningPeriod().equals("PP"))
					setEarningsEndDate(PP);
				else if(getEarningPeriod().equals("CY"))
					setEarningsEndDate(CY);
				else if(getEarningPeriod().equals("CP"))
					setEarningsEndDate(CP);
				else if(getEarningPeriod().equals("XX"))
					setEarningsEndDate(null);
// SHK
				else if(getEarningPeriod().equals("PY")) {
					if (periodEndDateTempList.size() > 0) {
						setEarningsEndDate(periodEndDateTempList.last());
					}
				}
// SHK
			} catch (NoSuchElementException e) {
				// The SortedSet has now exhausted.
			}
		}
		event.getNewValue();
		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler()
				.handleNavigation(FacesContext.getCurrentInstance(), null,
						"EARNINGS");
		FacesContext.getCurrentInstance().renderResponse();
		setSelectedPanel("producerEarnings");
			
	}
// SHK
	public List<SelectItem> getPriorYearEndDateOptions() {
		if (this.priorYearEndDateOptions == null) {
			this.priorYearEndDateOptions = SelectHelper.setUpSelectItem(getUserContext(), "PriorYearEndDate");
		}
		return this.priorYearEndDateOptions;
	}
	public List<SelectItem> getEarningIndexPriorYearEndDateOptions() {
		if (this.priorYearEndDateOptions == null) {
			this.priorYearEndDateOptions = SelectHelper.setUpSelectItem(getUserContext(), "PriorYearEndDate");
		}
		return this.priorYearEndDateOptions;
	}
	public List<SelectItem> getMiscellaneousPriorYearEndDateOptions() {
		if (this.priorYearEndDateOptions == null) {
			this.priorYearEndDateOptions = SelectHelper.setUpSelectItem(getUserContext(), "PriorYearEndDate");
		}
		return this.priorYearEndDateOptions;
	}
// SHK
}
