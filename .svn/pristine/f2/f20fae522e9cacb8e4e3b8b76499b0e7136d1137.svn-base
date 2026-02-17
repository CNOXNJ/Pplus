package com.csc.fsg.life.webapp.pplus.search;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.pplus.arch.bo.SearchRequest;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.pplus.common.BackingBeanParameterMapper;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;


/**
 */
public class SimpleSearchCustomBackingBean
	extends SimpleSearchBackingBean
	implements BackingBeanParameterMapper
{
	private FacesErrorUtil errorUtil = null;
	
	private QuickTabBackingBean quickTabBackingBean;


	/**
	 */
	public SimpleSearchCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.search.DetailedSearchCustom");
	}

	public QuickTabBackingBean getQuickTabBackingBean()
	{
		return quickTabBackingBean; 
	}
	
	public void setQuickTabBackingBean(QuickTabBackingBean qt) 
	{ 
		quickTabBackingBean = qt;
	}
    
	
	public void init() throws BusinessException
	{
		if (!isInitialized()) {
			super.init();
		}
	}
	
	public String search() throws BusinessException
	{
		String searchType = simpleSearchRequest.getSearchType();
		DetailedSearchCustomBackingBean searchBean = (DetailedSearchCustomBackingBean) FacesUtils.getManagedBean("DetailedSearchBackingBean");

		try
		{
			searchBean.init();
		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		try {
			if (simpleSearchRequest.getName() != null && simpleSearchRequest.getName().trim().length() > 0){
				((PPlusUserContext)getUserContext()).clearContext();
				if (searchType.equals("P")) {
					return searchByProducer(searchBean);
				}
				else if (searchType.equals("A")) {
					return searchByPolicy(searchBean);
				}
				else if (searchType.equals("O")) {
					return searchByOffice(searchBean);
				}
				else if (searchType.equals("T")) {
					return searchByTaxID(searchBean);
				}
			}
		}catch(BusinessException bse)
		{
			errorUtil.addBundleMessage("search_error");
			return "NAME_SEARCH";
		}catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			return "NAME_SEARCH";
		}
		// Should never get here, but add error anyway.
		errorUtil.addBundleMessage("no_search_input");
		return "NAME_SEARCH";
	}

	private String searchByOffice(DetailedSearchCustomBackingBean searchBean) throws DataAccessException{

		SearchRequest searchRequest = searchBean.getSearchRequest();
		searchRequest.setCompanyCode(getUserContext().getCompanyCode());
		searchRequest.setProducerId("");
		searchRequest.setAccountId("");
		searchRequest.setOfficeId(simpleSearchRequest.getName().trim());
		searchRequest.setSocialSecurityNumber("");

		return searchBean.search();
	}

	private String searchByProducer(DetailedSearchCustomBackingBean searchBean)throws DataAccessException
	{
		String name = getSimpleSearchRequest().getName();
		SearchRequest searchRequest = searchBean.getSearchRequest();
		searchRequest.setCompanyCode(getUserContext().getCompanyCode());
		searchRequest.setProducerId(name.trim());
		searchRequest.setAccountId("");
		searchRequest.setOfficeId("");
		searchRequest.setSocialSecurityNumber("");

		return searchBean.search();
	}


	/**
	   Perform policy search and add policy to context.
	 * @param searchBean 
	 * @throws BusinessObjectException 
	 **/
	private String searchByPolicy(DetailedSearchCustomBackingBean searchBean) throws BusinessObjectException 
	{	

		SearchRequest searchRequest = searchBean.getSearchRequest();
		searchRequest.setCompanyCode(getUserContext().getCompanyCode());
		searchRequest.setProducerId("");
		searchRequest.setAccountId(simpleSearchRequest.getName().trim());
		searchRequest.setOfficeId("");
		searchRequest.setSocialSecurityNumber("");

		return searchBean.search();
	}
 
	private String searchByTaxID(DetailedSearchCustomBackingBean searchBean)throws DataAccessException
	{
		String name = getSimpleSearchRequest().getName();
		SearchRequest searchRequest = searchBean.getSearchRequest();
		searchRequest.setCompanyCode(getUserContext().getCompanyCode());
		searchRequest.setProducerId("");
		searchRequest.setAccountId("");
		searchRequest.setOfficeId("");
		searchRequest.setSocialSecurityNumber(name.trim());

		return searchBean.search();
	}
}
