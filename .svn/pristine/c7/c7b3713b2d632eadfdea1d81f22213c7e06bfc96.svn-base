package com.csc.fsg.life.webapp.pplus.summarybar;

// Life Web
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.pplus.common.SummaryBarViewHelper;
import com.csc.fsg.life.webapp.summarybar.SummaryBarBackingBean;


/**
 **/
public class PPlusSummaryBarBackingBean
	extends SummaryBarBackingBean
{

	/**
	   Override to add logic to determine when to render the summary bar.
	**/
	public boolean isSummaryDataFound()
    {
		PPlusUserContext userContext = (PPlusUserContext)getUserContext();
		if (userContext == null)
			return false;
		if(userContext.getMode() == PPlusUserContext.MODE_PRODUCER)
			return userContext.hasCurrentProducer();
		else if(userContext.getMode() == PPlusUserContext.MODE_POLICY 
				|| userContext.getMode() == PPlusUserContext.MODE_CASE
				|| userContext.getMode() == PPlusUserContext.MODE_PRECALC_HISTORY)
			return userContext.hasCurrentPolicy();
		else if(userContext.getMode() == PPlusUserContext.MODE_OFFICE)
			return userContext.hasCurrentAgency();
		else if(userContext.getMode() == PPlusUserContext.MODE_TEMPLATE)
			return userContext.hasCurrentAgentTemplate();
		else if(userContext.getMode() == PPlusUserContext.MODE_PRODUCER_ADD) 
			return userContext.hasCurrentProducer();
		else if(userContext.getMode() == PPlusUserContext.MODE_TEMPLATE_ADD) 
			return userContext.hasCurrentAgentTemplate();
		else if(userContext.getMode() == PPlusUserContext.MODE_GENERAL)
			return true;
		else if(userContext.getMode() == PPlusUserContext.MODE_MISC)
			return true;
		else if(userContext.getMode() == PPlusUserContext.MODE_CASE_ADD)
			return userContext.hasCurrentPolicy();
		else if(userContext.getMode() == PPlusUserContext.MODE_OFFICE_ADD)
			return userContext.hasCurrentAgency();
		else if(userContext.getMode() == PPlusUserContext.MODE_TAX)
			return userContext.hasCurrentProducer();
		else
			return false;
		
    }
	
	/**
	 * @return SummaryBarViewHelper
	 */
	public SummaryBarViewHelper getViewHelper()
	{
		SummaryBarViewHelper view = null;

		try
		{
			PPlusUserContext userContext = (PPlusUserContext)getUserContext();
			if (userContext != null)
			{
				view = ((PPlusSessionData)getSessionData()).getSummaryBarViewHelper();
			}
		}
		catch (IllegalStateException e)
		{
		}

		return view;
	}	
}
