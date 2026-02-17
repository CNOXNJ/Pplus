package com.csc.fsg.life.webapp.pplus.policy;

import java.util.ArrayList;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.PolhierModel;
import com.csc.fsg.life.pplus.arch.service.PolicyHierarchyService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;

public class CompensationAccumulatorsCustomBackingBean  extends CompensationAccumulatorsBackingBean
{   	
	List<PolhierModel> dataList = new ArrayList<PolhierModel>();
	
	public void init() throws BusinessException
	{
		if (isInitialized())
		return;

		super.init();
		 
		 setIndexDetails();
	}
	
	/**
	 * fill the Producer Group Index details
	 */
	private void setIndexDetails()
	{
		PolicyCommission policyCommission = ((PPlusUserContext) getUserContext()).getCurrentPolicy();
		
		PolhierModel requestData = (PolhierModel)getBean("polhierModel");
		requestData.setCompanyCode(policyCommission.getCompanyCode());
		requestData.setPolicyNumber(DAOUtils.getJustifiedString(policyCommission.getPolicyNumber(),15));
		PolicyHierarchyService service = (PolicyHierarchyService)getService("policyHierarchyService");
		polhierModel = new ArrayList<PolhierModel>();
		
		try 
		{
			dataList = service.getAccounts(buildServiceParam() ,requestData);
		}
		catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
		}
		catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
		
		polhierModel.clear();
		
		if(dataList.size()>0)
		{
			for(int i=0;i<dataList.size();i++)
			{
				Double reg1 = dataList.get(i).getCat1Comm()+dataList.get(i).getCat2Comm()+dataList.get(i).getCat3Comm() - dataList.get(i).getDumpInComm();
				Double reg2 = dataList.get(i).getRenewCat1Comm()+dataList.get(i).getRenewCat2Comm()+dataList.get(i).getRenewCat3Comm() - dataList.get(i).getRenewDumpinComm();
				Double reg3 = dataList.get(i).getSfeeCat1Comm()+dataList.get(i).getSfeeCat2Comm()+dataList.get(i).getSfeeCat3Comm() - dataList.get(i).getSfeeDumpInComm();
				dataList.get(i).setAdvanceBalance(reg1);
				dataList.get(i).setSurrenderedComm(reg2);
				dataList.get(i).setSurrExpAllowance(reg3);
				polhierModel.add(dataList.get(i));
				
			}
		}
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void polhierModelSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		if(getPolhierModelSelectedObject()!=null )
			setPolhierDetailFields();
		
		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler().handleNavigation(
				FacesContext.getCurrentInstance(), null,
				"ACCUMULATORS");
		
		if(event.getNewValue().equals("")){
			setPolhierModelSelectedRows(String.valueOf(event.getOldValue()));
		}
		
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * fill Selected Producer Compensation Accumulators ,
	 * Grand Total for Producer Id
	 */
	private void setPolhierDetailFields() 
	{
		// Regular Commissions
		setRegCommDetail(getPolhierModelSelectedObject().getAdvanceBalance());
		setRenewRegCommDetail(getPolhierModelSelectedObject().getSurrenderedComm());
		setRegSfeeCommDetail(getPolhierModelSelectedObject().getSurrExpAllowance());
				
		// Dump-in Commissions
		setDumpInComm(getPolhierModelSelectedObject().getDumpInComm());
		setRenewDumpinComm(getPolhierModelSelectedObject().getRenewDumpinComm());
		setSfeeDumpInComm(getPolhierModelSelectedObject().getSfeeDumpInComm());
			
		// total Commissions
		Double tot1 = getPolhierModelSelectedObject().getCat1Comm()+getPolhierModelSelectedObject().getCat2Comm()+getPolhierModelSelectedObject().getCat3Comm() ;
		Double tot2 = getPolhierModelSelectedObject().getRenewCat1Comm()+getPolhierModelSelectedObject().getRenewCat2Comm()+getPolhierModelSelectedObject().getRenewCat3Comm();
		Double tot3 = getPolhierModelSelectedObject().getSfeeCat1Comm()+getPolhierModelSelectedObject().getSfeeCat2Comm()+getPolhierModelSelectedObject().getSfeeCat3Comm();
		
		setTotalFirstYr(tot1);     
		setTotRenewal(tot2);
		setTotalComm(tot3);

		// Category1, Category2, Category3 Commissions
		setCat1Comm(getPolhierModelSelectedObject().getCat1Comm());
		setCat2Comm(getPolhierModelSelectedObject().getCat2Comm());
		setCat3Comm(getPolhierModelSelectedObject().getCat3Comm());
				
		setRenewCat1Comm(getPolhierModelSelectedObject().getRenewCat1Comm());
		setRenewCat2Comm(getPolhierModelSelectedObject().getRenewCat2Comm());
		setRenewCat3Comm(getPolhierModelSelectedObject().getRenewCat3Comm());
		
		setSfeeCat1Comm(getPolhierModelSelectedObject().getSfeeCat1Comm());
		setSfeeCat2Comm(getPolhierModelSelectedObject().getSfeeCat2Comm());
		setSfeeCat3Comm(getPolhierModelSelectedObject().getSfeeCat3Comm());
			
		// total Commissions
		
		setTotalFirstYrCat(tot1);
		setTotalRenewalCat(tot2);
		setTotalCommCat(tot3);
		
		// COI, ABC, Expense allowance 
		setCoiCommissions(getPolhierModelSelectedObject().getCoiCommissions());
		setAssetBasedComm(getPolhierModelSelectedObject().getAssetBasedComm());
		setExpenseAllowances(getPolhierModelSelectedObject().getExpenseAllowances());
		
		// Grand Total for the specified Agent Id
		String agtId = getPolhierModelSelectedObject().getAgentId();
		
		Double gtRegComm = 0.0;
		Double gtRenewRegComm = 0.0;
		Double gtRegSfeeComm = 0.0;
		Double gtDumpInComm = 0.0;
		Double gtRenewDumpInComm = 0.0;
		Double gtSfeeDumpInComm = 0.0;
		Double gtTotal1Comm = 0.0;
		Double gtTotal2Comm = 0.0;
		Double gtTotal3Comm = 0.0;
		Double gtCat1Comm = 0.0;
		Double gtRenewCat1Comm = 0.0;
		Double gtSfeeCat1Comm = 0.0;
		Double gtCat2Comm = 0.0;
		Double gtRenewCat2Comm = 0.0;
		Double gtSfeeCat2Comm = 0.0;
		Double gtCat3Comm = 0.0;
		Double gtRenewCat3Comm = 0.0;
		Double gtSfeeCat3Comm = 0.0;
		Double gtCoiCommissions = 0.0;
		Double gtAssetbasedComm = 0.0;
		Double gtExpenseAllow = 0.0;
				
		for(int i=0;i<dataList.size();i++)
		{
			if(agtId.equalsIgnoreCase(dataList.get(i).getAgentId()))
			{
				gtDumpInComm +=  dataList.get(i).getDumpInComm();
				gtRenewDumpInComm +=  dataList.get(i).getRenewDumpinComm();
				gtSfeeDumpInComm +=  dataList.get(i).getSfeeDumpInComm(); 
				
				gtTotal1Comm +=  dataList.get(i).getCat1Comm() + dataList.get(i).getCat2Comm() + dataList.get(i).getCat3Comm();
				gtTotal2Comm +=  dataList.get(i).getRenewCat1Comm() +dataList.get(i).getRenewCat2Comm() +dataList.get(i).getRenewCat3Comm();
				gtTotal3Comm +=  dataList.get(i).getSfeeCat1Comm() +dataList.get(i).getSfeeCat2Comm() +dataList.get(i).getSfeeCat3Comm();
				
				gtRegComm += dataList.get(i).getCat1Comm() + dataList.get(i).getCat2Comm() + dataList.get(i).getCat3Comm() - dataList.get(i).getDumpInComm();
				gtRenewRegComm += dataList.get(i).getRenewCat1Comm() +dataList.get(i).getRenewCat2Comm() +dataList.get(i).getRenewCat3Comm() - dataList.get(i).getRenewDumpinComm(); 
				gtRegSfeeComm += dataList.get(i).getSfeeCat1Comm() +dataList.get(i).getSfeeCat2Comm() +dataList.get(i).getSfeeCat3Comm() - dataList.get(i).getSfeeDumpInComm();
				
				
				gtCat1Comm += dataList.get(i).getCat1Comm();
				gtRenewCat1Comm += dataList.get(i).getRenewCat1Comm();
				gtSfeeCat1Comm += dataList.get(i).getSfeeCat1Comm();
				
				gtCat2Comm += dataList.get(i).getCat2Comm();
				gtRenewCat2Comm += dataList.get(i).getRenewCat2Comm();
				gtSfeeCat2Comm += dataList.get(i).getSfeeCat2Comm();
				
				gtCat3Comm += dataList.get(i).getCat3Comm();
				gtRenewCat3Comm += dataList.get(i).getRenewCat3Comm();
				gtSfeeCat3Comm += dataList.get(i).getSfeeCat3Comm();
				
				gtCoiCommissions += dataList.get(i).getCoiCommissions(); 
				gtAssetbasedComm += dataList.get(i).getAssetBasedComm();
				gtExpenseAllow += dataList.get(i).getExpenseAllowances();
			}
		}
		
		// Dump-in Commissions
		setGtDumpInComm(gtDumpInComm);
		setGtRenewDumpInComm(gtRenewDumpInComm);
		setGtSfeeDumpInComm(gtSfeeDumpInComm);
		
		// total Commissions
		setGtTotal1Comm(gtTotal1Comm);
		setGtTotal2Comm(gtTotal2Comm);
		setGtTotal3Comm(gtTotal3Comm);
		
		// Regular Commissions
		setGtRegComm(gtRegComm);
		setGtRenewRegComm(gtRenewRegComm);
		setGtRegSfeeComm(gtRegSfeeComm);
		
		// Category1, Category2, Category3 Commissions
		setGtCat1Comm(gtCat1Comm);
		setGtCat2Comm(gtCat2Comm);
		setGtCat3Comm(gtCat3Comm);
		
		setGtRenewCat1Comm(gtRenewCat1Comm);
		setGtRenewCat2Comm(gtRenewCat2Comm);
		setGtRenewCat3Comm(gtRenewCat3Comm);
		
		setGtSfeeCat1Comm(gtSfeeCat1Comm);
		setGtSfeeCat2Comm(gtSfeeCat2Comm);
		setGtSfeeCat3Comm(gtSfeeCat3Comm);
		
		// total Commissions
		setGtTotalCatComm(gtTotal1Comm);
		setGtTotalRenewCatComm(gtTotal2Comm);
		setGtTotalSfeeCatComm(gtTotal3Comm);
		
		// COI, ABC, Expense allowance 
		setGtCoiCommissions(gtCoiCommissions);
		setGtAssetbasedComm(gtAssetbasedComm);
		setGtExpenseAllow(gtExpenseAllow);
		
	}
	
	/**
	 * redirect to PolicyProducer page
	 * @return
	 */
	public	String backToPage()
	{
		return "POLPRODUCER";
	}
}
