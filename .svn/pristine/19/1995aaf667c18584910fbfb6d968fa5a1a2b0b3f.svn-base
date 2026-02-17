package com.csc.fsg.life.webapp.pplus.rules;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.pplus.arch.bo.PrhiModel;
import com.csc.fsg.life.pplus.arch.bo.PrhiModelImpl;
import com.csc.fsg.life.pplus.arch.bo.PrhiTableModel;
import com.csc.fsg.life.pplus.arch.bo.Prhis1Model;
import com.csc.fsg.life.pplus.arch.bo.Prhis1ModelImpl;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;

public class ProductHierarchyIndexCustomBackingBean extends
	ProductHierarchyIndexBackingBean {
	
	Prhis1Model prhis1TempModel ;
	private FacesErrorUtil errorUtil = null;
	
	private String PRODUCT_HIER_INDEX_PAGEID = "ProductHierarchyIndex" ;
	private String PRODUCT_HIER_MAINTENANCE_PAGEID = "ProductHierarchyMaintenance" ;
	private String PRODUCT_HIER_GROUP_MAINTENANCE_PAGEID = "ProductHierarchyGroupMaintenance" ;
	
	/**
	 * Default constructor.
	 */
	public ProductHierarchyIndexCustomBackingBean()
	{
		super();
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.rules.ProductHierarchyCustom");
	}
	
	public void init() throws BusinessException 
	{
		boolean isInitialized = isInitialized();
		if (!isInitialized) 
		{
			/**
			 * To avoid rendering of unwanted Summary Bar, clear context
			 */
			((PPlusUserContext)getUserContext()).clearContext();		
			super.init();
	
			setPage(PRODUCT_HIER_INDEX_PAGEID);
			initializeHierarchyIndexPage() ;
		}
	}
	
	/**
	 * 	Sets ProductHierarchyIndexModel with latest records from the 
	 * 	PRHI Table
	 */
	private void initializeHierarchyIndexPage()
	{
		PrhiModel tempPrhiModel = (PrhiModel)getBean("prhiModel");
		
		// setting ProductHierarchyIndex table model
		setPrhiModelSelectedRows("");
		prhiTableModel = (PrhiTableModel)getBean("prhiTableModel");
		try{
			tempPrhiModel.setCompanyCode(getUserContext().getCompanyCode());
			prhiTableModel.setPrhiModel(getProductHierarchyIndexService().selectListFromPRHI(getUserContext(), tempPrhiModel));
		}catch (DataAccessException e) {
			String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	/**
	 * 	Sets ProductHierarchyMaintenance Page with data of selected record in case of UPDATE 
	 * 	Resets the page component value in case of ADD
	 */
	private void initializeHierarchyMaintenancePage()
	{
		PrhiModel tempPrhiModel = getPrhiModelSelectedObject();
		
		setPrhis1ModelSelectedRows("");
		prhis1Model.clear();
		// CASE when UPDATE
		if (getPrhiOperation() != null && getPrhiOperation().equalsIgnoreCase("UPDATE")&& tempPrhiModel != null) {
			// prhiModel which is mapped to the detail
			// fields is now initialized with the value
			// of index record selected on ProductHierarchyIndex Page
			prhiModel = new PrhiModelImpl(tempPrhiModel);

			setDetailGroupInd(prhiModel.getDetailGroupInd());
			
			if (prhiModel.getDetailGroupInd().equalsIgnoreCase("G"))
			{
				setGroupCode(prhiModel.getProductOrGroup());
				setProductCode("");
			}
			else 
			{
				setProductCode(prhiModel.getProductOrGroup());
				setGroupCode("");
			}
			
			prhis1TempModel = (Prhis1Model) getBean("prhis1Model");
			// setting the PRHIS1 Index on ProductHierarchyMaintenance Page
			try{
				prhis1TempModel.setCompanyCode(prhiModel.getCompanyCode());
				prhis1TempModel.setProductOrGroup(prhiModel.getProductOrGroup());
				prhis1TempModel.setPlanCode(prhiModel.getPlanCode() );
				
				prhis1Model = getProductHierarchyIndexService().selectListFromPRHIS1(getUserContext(), prhis1TempModel);
			}catch (DataAccessException e) {
				String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			}catch(Exception e){
				e.printStackTrace();
			}
		} 
		else 
		{ // CASE when ADD
			prhiModel = (PrhiModel)getBean("prhiModel");
			try {
				prhiModel.init(getUserContext());
			} catch (BusinessObjectException e) {
				FacesUtils.addErrorMessages(e);
			}
			prhiModel.setDetailGroupInd("D");
			prhiModel.setCompanyCode(getUserContext().getCompanyCode());
			setProductCode("");
			setGroupCode("");
		}
	
	}
	
	/**
	 * 	Sets ProductHierarchyGroupMaintenance Page with data of selected record in case of UPDATE 
	 * 	Resets the page component value in case of ADD
	 */
	private void initializeHierarchyGroupMaintenancePage()
	{
		if(getPrhis1ModelSelectedObject() != null)
			prhis1TempModel = new Prhis1ModelImpl(getPrhis1ModelSelectedObject());
		// CASE when UPDATE
		if (getPrhis1Operation().equalsIgnoreCase("UPDATE") && prhis1TempModel != null) {
			
			if(prhis1TempModel.getPlanCode()!= null)
				setPrhis1PlanCode(prhis1TempModel.getPlanCode());
			
			setPrhis1ProductOrGroup(prhis1TempModel.getProductOrGroup());
			setPrhis1ProdGroup(prhis1TempModel.getProdGroup());
			setPrhis1GroupPriority(Long.valueOf(String.valueOf(prhis1TempModel.getGroupPriority())));
			
		} else {// CASE when ADD

			setPrhis1ProductOrGroup(prhiModel.getProductOrGroup());
			setPrhis1ProdGroup(null);
			setPrhis1GroupPriority(null);
			setPrhis1PlanCode(prhiModel.getPlanCode());			 	
		}
	}
	
	/**
	 * If Add button is hit from 'ProductHierarchyIndex' page move to 'ProductHierarchyMaintenance' page
	 * If Add button is hit from 'ProductHierarchyMaintenance' page move to 'ProductHierarchyGroupMaintenance' page
	 */
	public String processAdd() {
		setFieldChangeInd(false);
		if(getPage().equalsIgnoreCase(PRODUCT_HIER_INDEX_PAGEID)){
			setPrhiOperation("ADD");
			setPage(PRODUCT_HIER_MAINTENANCE_PAGEID);
			initializeHierarchyMaintenancePage();
		}else{
			setPrhis1Operation("ADD");
			setPage(PRODUCT_HIER_GROUP_MAINTENANCE_PAGEID);
			initializeHierarchyGroupMaintenancePage();
		}
		return page;
	}
	
	/**
	 * If Maintain button is hit from 'ProductHierarchyIndex' Page move to 'ProductHierarchyMaintenance' Page
	 * If Maintain button is hit from 'ProductHierarchyMaintenance' Page move to 'ProductHierarchyGroupMaintenance' Page
	 */
	public String processMaintain() {
		setFieldChangeInd(false);
		if(getPage().equalsIgnoreCase(PRODUCT_HIER_INDEX_PAGEID))
		{
			if(getPrhiModelSelectedObject()!= null)
			{
				setPrhiOperation("UPDATE");
				setPage(PRODUCT_HIER_MAINTENANCE_PAGEID);
				initializeHierarchyMaintenancePage();
			}
		}else{
			if (getPrhis1ModelSelectedObject() != null) 
			{
				setPrhis1Operation("UPDATE");
				setPage(PRODUCT_HIER_GROUP_MAINTENANCE_PAGEID);
				initializeHierarchyGroupMaintenancePage();
			} 
		}
		return page;
	}

	/**
	 *	This function is invoked when Standard SUBMIT Button is clicked from UI 
	 *	be it on any of the three UI Screens which are bound to this BackingBean	 
	 */
	public String processSubmit() {
		//  
		
		preSubmitHook();
		
		if(validateOnSubmit().equalsIgnoreCase("fail"))
			return page ;
		
		if(getPage().equalsIgnoreCase(PRODUCT_HIER_MAINTENANCE_PAGEID)){
				try{
					if(getPrhiOperation().equalsIgnoreCase("ADD"))
						getProductHierarchyIndexService().insertPRHI(getUserContext(), prhiModel);
					else if(getPrhiOperation().equalsIgnoreCase("UPDATE"))
						getProductHierarchyIndexService().updatePRHI(getUserContext(), prhiModel);
				}catch (DataAccessException e) {
					String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
					FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
					return page ;
				}catch(Exception e){
					e.printStackTrace();
					return page ;
				}
				
			setPage(PRODUCT_HIER_INDEX_PAGEID);
			initializeHierarchyIndexPage();
		}
		else if(getPage().equalsIgnoreCase(PRODUCT_HIER_GROUP_MAINTENANCE_PAGEID))
		{
			try {
				if(getPrhis1Operation().equalsIgnoreCase("ADD"))
					getProductHierarchyIndexService().insertPRHIS1(getUserContext(), prhis1TempModel);
				else if(getPrhis1Operation().equalsIgnoreCase("UPDATE"))
					getProductHierarchyIndexService().updatePRHIS1(getUserContext(), prhis1TempModel);
			} catch (DataAccessException e) {
				String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				return page ;
			}catch(Exception e){
				e.printStackTrace();
				return page ;
			}
			setPage(PRODUCT_HIER_MAINTENANCE_PAGEID);
			initializeHierarchyMaintenancePage();
		}
		
		// transaction processed successfully
    	FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		setFieldChangeInd(false);
		return page;
	}

	
	private void preSubmitHook()
	{
		prhis1TempModel = (Prhis1Model)getBean("prhis1Model");
		
		if(getPage().equalsIgnoreCase(PRODUCT_HIER_MAINTENANCE_PAGEID))
		{
			prhiModel.setLastChgOperator(getUserContext().getUserId());
			prhiModel.setLastChangeDte(new java.sql.Date(System.currentTimeMillis()));
			prhiModel.setDetailGroupInd(getDetailGroupInd());
			
			if(prhiModel.getDetailGroupInd().equalsIgnoreCase("D"))
				prhiModel.setProductOrGroup(getProductCode());
			else if(prhiModel.getDetailGroupInd().equalsIgnoreCase("G"))
				prhiModel.setProductOrGroup(getGroupCode());
			
			if (prhiModel.getProdOrGrpDsc() == null)
				prhiModel.setProdOrGrpDsc("");			
			
			if (prhiModel.getPlanCode() == null)
				prhiModel.setPlanCode("");
		}
		
		if(getPage().equalsIgnoreCase(PRODUCT_HIER_GROUP_MAINTENANCE_PAGEID))
		{
			prhis1TempModel.setCompanyCode(getUserContext().getCompanyCode());
			prhis1TempModel.setProdGroup(getPrhis1ProdGroup());
			prhis1TempModel.setProductOrGroup(getPrhis1ProductOrGroup());
			if(getPrhis1PlanCode() == null)
				prhis1TempModel.setPlanCode("");
			else
				prhis1TempModel.setPlanCode(getPrhis1PlanCode());
			prhis1TempModel.setGroupPriority(Integer.valueOf(String.valueOf(getPrhis1GroupPriority())));
			prhis1TempModel.setLastChgOperator(getUserContext().getUserId());
			prhis1TempModel.setLastChangeDte(new java.sql.Date(System.currentTimeMillis()));
		}
	}
	
	private String validateOnSubmit()
	{
		String result = "pass" ;
		
		if(getPage().equalsIgnoreCase(PRODUCT_HIER_MAINTENANCE_PAGEID))
		{
			if (getPrhiOperation().equalsIgnoreCase("ADD")){
				if( getDetailGroupInd().equalsIgnoreCase("D")) 
				{
					if (getProductCode().trim().equalsIgnoreCase(""))
					{
						FacesUtils.addErrorMessage("productCode", errorUtil.getMessage("select_valid_value"));
						result = "fail" ;
					}
					if (prhiModel.getPlanCode().trim().equalsIgnoreCase(""))
					{
						FacesUtils.addErrorMessage("prhiModelPlanCode", errorUtil.getMessage("select_valid_value"));
						result = "fail" ;
					}
					
				} 
				else if ( getDetailGroupInd().equalsIgnoreCase("G")) 
				{
					if (getGroupCode().trim().equalsIgnoreCase(""))
					{
						FacesUtils.addErrorMessage("groupCode()", errorUtil.getMessage("select_valid_value"));
						result = "fail" ;
					}
					if (prhiModel.getProdOrGrpDsc().trim().equalsIgnoreCase(""))
					{
					     FacesUtils.addErrorMessage("prhiModelProdOrGrpDsc", errorUtil.getMessage("enter_valid_value"));
						 result = "fail" ;
					}					
				}			
			}
		}
		
		return result;
	}
	
	public String processBackButton() {
		setLastChange();
		if(getPage().equalsIgnoreCase(PRODUCT_HIER_GROUP_MAINTENANCE_PAGEID)){
			setPage(PRODUCT_HIER_MAINTENANCE_PAGEID);
		}else{
			setPage(PRODUCT_HIER_INDEX_PAGEID);
		}
		return page;
	}
	
	/**
	 *	This function is invoked when Standard DELETE Button is clicked from UI
	 *	be it on any of the three UI Screens which are bound to this BackingBean	 
	 */
	public String processDelete(){
		prhis1TempModel = (Prhis1Model)getBean("prhis1Model");
		
		prhis1TempModel.setCompanyCode(getPrhiModelSelectedObject().getCompanyCode());
		prhis1TempModel.setProductOrGroup(getPrhiModelSelectedObject().getProductOrGroup());
		prhis1TempModel.setPlanCode(getPrhiModelSelectedObject().getPlanCode().toUpperCase());            

		if(getPage().equalsIgnoreCase(PRODUCT_HIER_INDEX_PAGEID)
				|| getPage().equalsIgnoreCase(PRODUCT_HIER_MAINTENANCE_PAGEID))
		{
			try
			{
				getProductHierarchyIndexService().deletePRHIS1(getUserContext(), prhis1TempModel);
			}
			catch (DataAccessException e) 
			{
				String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				return page ;
			}
			catch(Exception e)
			{
				e.printStackTrace();
				return page ;
			}
			
			PrhiModel prhiModel = (PrhiModel) getBean("prhiModel");
			prhiModel.setCompanyCode(getUserContext().getCompanyCode());
			prhiModel.setProductOrGroup(getPrhiModelSelectedObject().getProductOrGroup());
			prhiModel.setPlanCode(getPrhiModelSelectedObject().getPlanCode().toUpperCase());            
			try
			{
				getProductHierarchyIndexService().deletePRHI(getUserContext(), prhiModel);
			}
			catch (DataAccessException e) 
			{
				String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				return page ;
			}
			catch(Exception e)
			{
				e.printStackTrace();
				return page ;
			}
			setPage(PRODUCT_HIER_INDEX_PAGEID);
			initializeHierarchyIndexPage();
		}
		else if(getPage().equalsIgnoreCase(PRODUCT_HIER_GROUP_MAINTENANCE_PAGEID))
		{
			prhis1TempModel.setProdGroup(getPrhis1ModelSelectedObject().getProdGroup());
			try
			{
				getProductHierarchyIndexService().deletePRHIS1(getUserContext(), prhis1TempModel);
			}
			catch (DataAccessException e) 
			{
				String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				return page ;
			}
			catch(Exception e)
			{
				e.printStackTrace();
				return page ;
			}
			setPage(PRODUCT_HIER_MAINTENANCE_PAGEID);
			initializeHierarchyMaintenancePage();
		}
		// transaction processed successfully
		setFieldChangeInd(false);
    	FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		return page;
	}

	private void setLastChange()
	{
		prhiModel.setLastChangeDte(null);
		prhiModel.setLastChgOperator(null);
	}
	
	@Override
	public boolean isSubmitRendered() 
	{
		return true;
	}
	
	/**
	 * Reset the page to its initial state
	 */
	public String processCancel()
	{
		//Remain on page if canceled
		setFieldChangeInd(false);
		return page;
	}
}
