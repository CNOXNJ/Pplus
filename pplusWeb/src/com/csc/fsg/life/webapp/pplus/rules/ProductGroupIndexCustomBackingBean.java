package com.csc.fsg.life.webapp.pplus.rules;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.faces.model.SelectItem;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.pplus.arch.bo.CgrpModel;
import com.csc.fsg.life.pplus.arch.bo.PrcgxModel;
import com.csc.fsg.life.pplus.arch.bo.PrcgxPrhiModel;
import com.csc.fsg.life.pplus.arch.bo.PrhiModel;
import com.csc.fsg.life.pplus.arch.service.CompensationElementTableIndexService;
import com.csc.fsg.life.pplus.arch.service.ProductHierarchyIndexService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;

public class ProductGroupIndexCustomBackingBean extends
		ProductGroupIndexBackingBean {
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public ProductGroupIndexCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.rules.ProductGroupIndexCustom");
	}
	
	public void init() throws BusinessException {
		
		if(isInitialized())
			return;
		
		/**
		 * To avoid rendering of unwanted Summary Bar, clear context
		 */
		((PPlusUserContext)getUserContext()).clearContext();		
		super.init();
		
		populatePrcgxPrhiTable();	
		if (operation != null && operation.equalsIgnoreCase("UPDATE")) {
			setProductOrGroup(getPrcgxPrhiModelSelectedObject().getProductOrGroup());
		}
	}
	
	/**
	 *	Populates the Index with list of CrossReferences that exist in the system
	 *	Computes that from PRHI and PRCGX Table.
	 */
	private void populatePrcgxPrhiTable()
	{
		PrcgxPrhiModel prcgxPrhi = (PrcgxPrhiModel)getBean("prcgxPrhiModel");
		List<PrcgxPrhiModel> prcgxPrhiList = new ArrayList<PrcgxPrhiModel>();
		
		prcgxPrhi.setCompanyCode(getUserContext().getCompanyCode());
		try{
			prcgxPrhiList 	= getProductGroupIndexService().selectListFromPrcgxPrhi(getUserContext(), prcgxPrhi);
		}
		catch (DataAccessException e) {
			String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
		prcgxPrhiModel 	= prcgxPrhiList;	
	}
	
	/**
	 *	Called On_Click of 'Add' button on the Index Page
	 *	@return the navigation Id of the page to render.
	 */
	public String viewAddBtnClick() {
		operation = "ADD";
		setPrcgxPrhiModelSelectedRows("");
		initializeDetailSection();
		return "CROSSREF_DETAIL";
	}
	
	/**
	 *	Called On_Click of 'Maintain' button on the Index Page
	 *	@return the navigation Id of the page to render.
	 */
	public String viewMaintBtnClick() {
		if(getPrcgxPrhiModelSelectedObject()== null)
		{
			FacesUtils.addErrorMessage(errorUtil.getMessage("unsel_row"));
			return "CROSSREF_INDEX";
		}
		else
		{
			operation = "UPDATE";
			initializeDetailSection();
			return "CROSSREF_DETAIL";
		}
	}
	
	/**
	 *	Called On_Click of 'Delete' button on the Index Page
	 *	@return the navigation Id of the page to render.
	 */
	public String processDelete()
	{
		PrcgxPrhiModel prcgxPrhiModel = getPrcgxPrhiModelSelectedObject();
		
		if(prcgxPrhiModel == null)
		{
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_row_sel_for_del"));
			return FacesUtils.getCurrentViewId();
		}
		
		PrcgxModel prcgxModel = (PrcgxModel)getBean("prcgxModel");
		
		prcgxModel.setCompanyCode(prcgxPrhiModel.getCompanyCode());
		prcgxModel.setProductOrGroup(prcgxPrhiModel.getProductOrGroup());
		
		try
		{
			getProductGroupIndexService().deletePRCGX(getUserContext(), prcgxModel);
		}
		catch (DataAccessException e) {
			String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
		FacesUtils.resetManagedBean("ProductGroupBackingBean");
		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_successful"));
		return "CROSSREF_INDEX";
	}
	
	/**
	 *	Initializes all page items on the detail page with relevant data
	 */
	private void initializeDetailSection()
	{
		CgrpModel 			cgrpModel 			= (CgrpModel)getBean("cgrpModel");
		PrcgxModel			prcgxModel			= (PrcgxModel)getBean("prcgxModel");
		List<CgrpModel>		cgrpModelList		= new ArrayList<CgrpModel>();
		List<PrcgxModel>	prcgxModelList		= new ArrayList<PrcgxModel>();
		
		setLastChangeDate("00/00/0000");
		setLastChangeOperator("");
		
		compElemntOrGrpOptions = new ArrayList<String>();
		compElemntOrGrp = new ArrayList<String>();
		
		cgrpModel.setCompanyCode(getUserContext().getCompanyCode());
		try{
			cgrpModelList = ((CompensationElementTableIndexService)getService("compensationElementTableIndexService")).selectListFromCGRP(getUserContext(), cgrpModel);
		}
		catch (DataAccessException e) {
			String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
		
		// Setting the HEAD list.
		for (Iterator<CgrpModel> iterator2 = cgrpModelList.iterator(); iterator2.hasNext();) {
			CgrpModel object = iterator2.next();
			compElemntOrGrpOptions.add(object.getCompElement());
		}
		
		if (operation.equalsIgnoreCase("UPDATE")) {
			
			prcgxModel.setCompanyCode(getUserContext().getCompanyCode());
			prcgxModel.setProductOrGroup(getPrcgxPrhiModelSelectedObject().getProductOrGroup());
			
			try{
				prcgxModelList = getProductGroupIndexService().selectDistinctCompElementFromPRCGX(getUserContext(), prcgxModel);
			}
			catch (DataAccessException e) {
				String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			}
			
			// Setting the TAIL list AND Removing Elements from the HEAD list.
			for (Iterator<PrcgxModel> iterator2 = prcgxModelList.iterator(); iterator2.hasNext();) {
				PrcgxModel obj = iterator2.next();
				compElemntOrGrp.add(obj.getCompElemntOrGrp());
				compElemntOrGrpOptions.remove(obj.getCompElemntOrGrp());
			}
			setProductOrGroup(getPrcgxPrhiModelSelectedObject().getProductOrGroup());
			setLastChangeDate(DateHelper.toFormattedString(prcgxModelList.get(0).getLastChangeDte()));
			setLastChangeOperator(prcgxModelList.get(0).getLastChgOperator());
		}
	}
	
	/**
	 *	Called On_Click of 'Back To Index' button on the Detail Page
	 *	@return the navigation Id of the page to render.
	 */
	public String viewBackBtnClick() 
	{
		setOperation("");
		setFieldChangeInd(false);
		return "CROSSREF_INDEX";
	}

	/**
	 *	Constructs a list of Value-Description items of ProductOrGroup value from PRHI Table
	 *	for ProductOrGroup records that have DetailGroupInd value equal to 'G' 
	 *	@return the list of Product/Group Value-Description pair
	 */
	public List<SelectItem> getProductOrGroupOptions()
	{
		List<SelectItem> productOrGroup = new ArrayList<SelectItem>();
		
		PrhiModel prhiModel = (PrhiModel)getBean("prhiModel");
		
		prhiModel.setCompanyCode(getUserContext().getCompanyCode());
		prhiModel.setDetailGroupInd("G");
		
		productOrGroup.add(new SelectItem("" , ""));
		
		if(operation.equalsIgnoreCase("UPDATE"))
			productOrGroup.add(new SelectItem(getPrcgxPrhiModelSelectedObject().getProductOrGroup() , getPrcgxPrhiModelSelectedObject().getProductOrGroup() + "-" + getPrcgxPrhiModelSelectedObject().getProdOrGrpDsc()));
		else 
			if(operation.equalsIgnoreCase("ADD"))
		   {
			List<PrhiModel> prhiList = new ArrayList<PrhiModel>();
			try{
				prhiList = ((ProductHierarchyIndexService)getService("productHierarchyIndexService")).selectListFromPRHI(getUserContext(), prhiModel);
			    }
			catch (DataAccessException e) {
				String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			    }			
			for (Iterator<PrhiModel> iterator = prhiList.iterator(); iterator.hasNext();) {
				PrhiModel object = iterator.next();
				productOrGroup.add(new SelectItem(object.getProductOrGroup() , object.getProductOrGroup() + "-" + object.getProdOrGrpDsc()));
			 }
		   }		
		return productOrGroup ;
	}	
	
	/**
	 *	Called On_Click of Cancel button from the Detail Page
	 *	@return the navigation ID of the page to render. 
	 */
	public String processCancel()
	{
		return "CROSSREF_DETAIL";
	}
	
	/**
	 *	Called On_Click of submit button from the Detail Page
	 *	@return the navigation ID of the page to render. 
	 */
	public String processSubmit()
	{
		PrcgxModel prcgxModel = (PrcgxModel)getBean("prcgxModel");
		
		if(productOrGroup == null || productOrGroup.trim().length() == 0 )
		{
			FacesUtils.addErrorMessage("productOrGroup", errorUtil.getMessage("invalid_product_type"));
			return "CROSSREF_DETAIL" ;
		}
		
		try
		{
			prcgxModel.setCompanyCode(getUserContext().getCompanyCode());
			prcgxModel.setProductOrGroup(getProductOrGroup());
			
			if(operation.equalsIgnoreCase("UPDATE"))
			{
				// DELETE all records from PRCGX pertaining to the selected ProductOrGroup code.
				getProductGroupIndexService().deletePRCGX(getUserContext(),prcgxModel);
			}
			
			prcgxModel.setLastChangeDte(new Date(System.currentTimeMillis()));
			prcgxModel.setLastChgOperator(getUserContext().getUserId());
			
			if(compElemntOrGrp.isEmpty())
			{
				setOperation("");
				populatePrcgxPrhiTable();
				return "CROSSREF_INDEX";
			}
			
			for (Iterator<String> iterator = compElemntOrGrp.iterator(); iterator.hasNext();) {
				String object = iterator.next();
				prcgxModel.setCompElemntOrGrp(object);
				
				getProductGroupIndexService().insertPRCGX(getUserContext(), prcgxModel);				
			}
			
		}
		catch (DataAccessException e) {
			String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			return "CROSSREF_DETAIL" ;
		}
		catch(Exception e)
		{
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
	        saveMessages();
	 		return "failure";
		}
		FacesUtils.resetManagedBean("ProductGroupBackingBean");
		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_successful"));
		setOperation("");
		populatePrcgxPrhiTable();
		return "CROSSREF_INDEX";
	}
}
