package com.csc.fsg.life.webapp.pplus.search;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.TaxIdSearchService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.ProducerList;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class ProducerListCustomBackingBean extends ProducerListBackingBean {

	private QuickTabBackingBean quickTabBackingBean;

	private FacesErrorUtil errorUtil = null;

	/**
	 * Default constructor.
	 */
	public ProducerListCustomBackingBean() {
		errorUtil = new FacesErrorUtil(
				"com.csc.fsg.life.webapp.pplus.search.ProducerListCustom");
	}

	public QuickTabBackingBean getQuickTabBackingBean() {
		return quickTabBackingBean;
	}

	public void setQuickTabBackingBean(QuickTabBackingBean qt) {
		quickTabBackingBean = qt;
	}

	public void init() throws BusinessException {
		if (isInitialized())
			return;

		super.init();
		performTaxIdSearch();
	}

	private void performTaxIdSearch() throws BusinessObjectException {

		InquiryRequest inquiryReq = (InquiryRequest) getBean("inquiryRequest");
		inquiryReq.init(getUserContext());

		try {
			ServiceParam param = buildServiceParam();

			inquiryReq.setMasterAgentId(DAOUtils.getJustifiedString(((PPlusUserContext) getUserContext())
					.getCurrentProducer().getMstrAgentId(),10));
			inquiryReq.setCompanyCode(getUserContext().getCompanyCode());

			producerList = (ProducerList) ((TaxIdSearchService) getService("taxIdSearchService"))
					.getAgentByTaxId(param, inquiryReq);
		} catch (BusinessException e) {
			FacesUtils
					.addErrorMessage(errorUtil.getMessage("tax_id_not_found"));
			return;
		} catch (Exception e) {
			FacesUtils
					.addErrorMessage(baseErrorUtil.getMessage("transaction_error"));
			return;
		} finally {
			if (producerList == null) {
				producerList = (ProducerList) getBean("producerList");
				producerList.init(getUserContext());
			}
		}
	}

	private String performProducerSearch(String id, String company)
			throws BusinessException {

		DetailedSearchCustomBackingBean searchBean = (DetailedSearchCustomBackingBean) FacesUtils
				.getManagedBean("DetailedSearchBackingBean");

		return searchBean.performProducerSearch(id, company);
	}

	public String maintainRecord() throws BusinessException {
		String pageValue = null;
		try {
			if (getProducerListAgtListSelectedObject() != null) {
				if (getPageName().equalsIgnoreCase("MAKESELECTION")) {
					FacesUtils.addErrorMessage("pageName", errorUtil
							.getMessage("page_unselected"));
					return "failure";
				}
				pageValue = performProducerSearch(getProducerListAgtListSelectedObject().getAgentId(),
						getProducerListAgtListSelectedObject().getCompanyCode());
				if (pageValue.equalsIgnoreCase("SUMMARY"))
					pageValue = getPageName();
				else
					pageValue = "failure";
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessage(e.getLocalizedMessage());
		}
		return pageValue;
	}
}