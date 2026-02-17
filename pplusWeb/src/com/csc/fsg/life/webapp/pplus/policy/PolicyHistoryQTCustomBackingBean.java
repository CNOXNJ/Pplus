package com.csc.fsg.life.webapp.pplus.policy;

import java.text.ParseException;
import java.util.*;

import javax.faces.component.*;
import javax.faces.context.*;
import javax.faces.event.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.pplus.arch.bo.*;
import com.csc.fsg.life.pplus.arch.service.*;
import com.csc.fsg.life.pplus.context.*;
import com.csc.fsg.life.pplus.policy.bo.*;
import com.csc.fsg.life.webapp.sliders.*;
import com.csc.fsg.life.webapp.util.*;

public class PolicyHistoryQTCustomBackingBean
	extends PolicyHistoryQTBackingBean
{
	private QuickTabBackingBean quickTabBackingBean;

	public QuickTabBackingBean getQuickTabBackingBean()
	{
		return quickTabBackingBean;
	}

	public void setQuickTabBackingBean(QuickTabBackingBean qt)
	{
		quickTabBackingBean = qt;
	}

	@Override
	public void init()
		throws BusinessException
	{
		quickTabBackingBean.setActiveTab("PolicyHistorySlider");
		if (isInitialized())
			return;

		super.init();		
		initialize();
	}

	/**
	 * Initialization Block
	 * 
	 * @throws BusinessObjectException
	 */
	
	private void initialize()
	{
	polHistPremiumModel.clear();	
	PPlusUserContext context = (PPlusUserContext) getUserContext();
	PolicyCommission polComm = context.getCurrentPolicy();
	
	try	{
		PolHistPremiumModel request = (PolHistPremiumModel) getBean("polHistPremiumModel");			
		request.setCompanyCode(polComm.getCompanyCode());
		request.setPolicyNumber(polComm.getPolicyNumber());
		polHistPremiumModel = ((PolicyHistoryService) getService("policyHistoryService"))
				.getPolicyHistoryIndexRecords(request, context);
		
	} catch (BusinessException e) {
		FacesUtils.addErrorMessages(e);
		e.printStackTrace();
	}
}
	
	/**
	 * Show Reversals CheckBox click event
	 * 
	 * @param event
	 * @throws BusinessObjectException
	 */
	public void onShowReversalsChange(ValueChangeEvent event)
		throws BusinessObjectException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput)
		{
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		polHistPremiumModelDataClearSelectedPage();
		setPolHistPremiumModelSelectedRows("");		

		// renderResponse() should not be called here, as it is preventing
		// propagation of model values to visual components (for example row
		// selections persist, even though they become meaningless and cause
		// errors).
	}

	@Override
	public List<PolHistPremiumModel> getPolHistPremiumModelTableModel()
	{
		@SuppressWarnings("unchecked")
		List<PolHistPremiumModel> allRows = super.getPolHistPremiumModelTableModel();
		if (showReversals)
			return allRows;	

		List<PolHistPremiumModel> visibleRows = new ArrayList<PolHistPremiumModel>();
		for (PolHistPremiumModel row : allRows)
			if(!(row.getReversalCode().equalsIgnoreCase("R")|| row.getReversalCode().equalsIgnoreCase("S")))
			
				visibleRows.add(row);

		polHistPremiumModelTableModel = visibleRows;
		return visibleRows;
		
	} 
	
}

