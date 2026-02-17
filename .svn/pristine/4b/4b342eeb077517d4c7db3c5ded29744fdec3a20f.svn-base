package com.csc.fsg.life.webapp.pplus.common;

import java.io.Serializable;

import javax.faces.context.FacesContext;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.webapp.common.BaseBackingBean;
import com.csc.fsg.life.webapp.pplus.session.PPlusNavigationHistory;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;


/**
 */
public abstract class PPlusBaseBackingBean extends BaseBackingBean 
	implements Serializable, BackingBeanParameterMapper
{
    // utility for retrieving error messages
    protected FacesErrorUtil baseErrorUtil = null;
    
    // utility for retrieving error messages
    protected FacesErrorUtil sqlErrorUtil = null;
    
    /**
     **/
    public PPlusBaseBackingBean()
    {
        baseErrorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.common.PPlusBase");
        sqlErrorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.common.SQLErrorMessages");
    }
    
	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * 
	 * @exception BusinessException
	 */
	public void init()
		throws BusinessException
	{
		trackPageHistory();
	}
	
	/**
	 * Add the current page to the session history.<p>
	 * Note that pages hosted in any of the quick view tabs are ignored, 
	 * as they would disrupt linearity of the page sequence.<br>  
	 * Current implementation of the session history facility supports 
	 * only single-threaded history sequences. 
	 */
	protected void trackPageHistory()
	{
		if (isQuickView())
			return;
		
		String currentPageUrl = FacesContext.getCurrentInstance().getViewRoot().getViewId();
		PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
		PPlusNavigationHistory history = sessionData.getNavigationHistory();
		history.trackPageDisplay(currentPageUrl, isNavigationToPendingEventsSupported(), isNavigationToErrorEventsSupported());
	}
    
	/**
	 * Default implementation of the method used to determine 
	 * whether the page supported by the current instance 
	 * of this class is rendered in a quick view tab.
	 * <p>
	 * This method is intended to be overriden in all 
	 * quick view backing beans.
	 * 
	 * @return A flag indicating whether the current page 
	 *         is rendered in a quick view tab.
	 */
	protected boolean isQuickView()
	{
		return false;
	}
	
	/**
	 * Default implementation of the method used to determine 
	 * whether the page supported by the current instance 
	 * of this class supports direct return navigation to 
	 * the Pending Events page.
	 * <p>
	 * This method is intended to be overriden in backing 
	 * beans corresponding to pages, support such navigation.
	 * 
	 * @return A flag indicating whether the current page
	 *         supports direct return navigation to  
	 *         the Pending Events page. 
	 */
	protected boolean isNavigationToPendingEventsSupported()
	{
		return false;
	}

	/**
	 * Default implementation of the method used to determine 
	 * whether the page supported by the current instance 
	 * of this class supports direct return navigation to 
	 * the Error Events page.
	 * <p>
	 * This method is intended to be overriden in backing 
	 * beans corresponding to pages, support such navigation.
	 * 
	 * @return A flag indicating whether the current page
	 *         supports direct return navigation to  
	 *         the Error Events page. 
	 */
	protected boolean isNavigationToErrorEventsSupported()
	{
		return false;
	}

	/**
     * The flag <em>isAllInputDiscarded</em> can be used by a page 
     * to indicate that all user input is in the process of being 
     * discarded.
     * <p>
     * An example of situation, where this flag would be used, 
     * is to bypass application-level edits triggered inside of 
     * a value change listener.  Fields associated with such 
     * listeners are generated with the attribute 
     * <code>immediate=true</code>, and thus the corresponding 
     * events are triggered even if the user is navigating away 
     * from the page, for example by using <em>Return</em> or 
     * <em>Cancel</em> buttons, which themselves are equipped 
     * with <code>immediate=true</code>.  In this scenario JSF 
     * converters and validators would not be invoked, but 
     * the value change event would still be triggered.  
     * <p>
     * By default, this flag always has a value of <em>false</em>.
     * It is intended to be set to <em>true</em> by using script
     * to change value of the corresponding HTML hidden input 
     * element, as part of response to click on <em>Return</em> or 
     * <em>Cancel</em>.
     * <p>
     * The returned value is obtained directly from the parameter map,
     * rather than through standard JSF model update.  This is due
     * to the fact, that when a page is navigated away from, using 
     * a command button with an immediate action, the JSF Apply Values
     * phase is bypassed. 
     *   
	 * @return Current value of the property <em>allInputDiscarded</em>.
	 */
	public boolean isAllInputDiscarded()
	{
		String isAllInputDiscarded = FacesUtils.getRequestParameter("isAllInputDiscarded");
		return Boolean.valueOf(isAllInputDiscarded).booleanValue();
	}

	public void pageClear()
    {
        if (getSessionData() != null){
            PPlusSessionData sessionData = (PPlusSessionData)getSessionData(); 
            // Reset the navigation tabs
            resetNavigationState();
         
        }
    }
}
