package com.csc.fsg.life.webapp.common;

import java.io.*;
import java.text.*;
import java.util.*;

import javax.faces.application.*;
import javax.faces.context.*;
import javax.faces.el.*;
import javax.servlet.*;

import org.apache.commons.logging.*;
import org.springframework.context.*;
import org.springframework.web.context.support.*;

import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.common.config.*;
import com.csc.fsg.life.common.util.FixedSizeArrayList;
import com.csc.fsg.life.context.*;
import com.csc.fsg.life.security.*;
import com.csc.fsg.life.webapp.util.*;
import com.csc.fsg.life.webapp.wizard.*;

/* Modifications: ENH860, ENHT0085, ENH858, CCCV-E496 */

/**
 * Base class for all JSF backing beans.
 */
public abstract class BaseBackingBean 
	implements Serializable
{
    /** Standard Apache Commons Logger. */
    protected static Log log = LogFactory.getLog("com.csc.fsg");

    /** Constant used for key to bind value of the parameter map. */
	public static final String PARAMETER_MAP_BINDING_KEY = "com_csc_fsg_life_webapp_common_BaseBackingBean_ParameterMapBindingKey";
	private static final String PARAMETER_MAP_BINDING_EL_EXPRESSION = "#{" 
																	+ PARAMETER_MAP_BINDING_KEY 
																	+ "}";
    /** Session related data. */
    private BaseSessionData sessionData;
    
    /** Indicates if a field has changed. */
	protected boolean fieldChangeInd = false;
    
    /** Indicates if the event was successful. */
    private boolean successful = false; 
    
    /** Indicates if the backing bean was already initialized. */
    private boolean initialized = false;

    /** Used for storing the current offset of the scrollbar */
    private String scrollOffset = "";
    
    /** Indicates If the event is performed realtime. */
    protected String realtimeInd = "";
    /** Indicates If the event should override warnings. */
    protected String errorOverrideInd = "N";
    /** Indicates If the event should pend (save in temp table without checking for errors). */
    protected String pendInd = "N";

    /** Wizard component if this bean is for a wizard. */
    protected Wizard wizard = null;

    /** Selected page id used for wizard navigation. */
    private String selectedPageId = null;
    
    /** Selected page occurrence nbr used for wizard navigation. */
    private int selectedPageOccurrenceNbr = 0;

    /** Indicator that determines if the wizard tree should be open. */
    protected boolean wizardOpen = true;
	
    /** List of messages saved in order to be able to redisplay them. */
	protected List messages = new ArrayList();

	/** Indicator for whether or not messages exist */
	protected boolean hasMessages = false;

	/** Indicator for whether or not user has submit authority */
	protected boolean submitAuthority = true;
	
	/** Message utility */
	protected FacesErrorUtil msgUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.common.Message");

	/**
	 * Default implementation of the lifecycle method used to 
	 * initialize any backing bean prior to page load.
	 * 
	 * @exception BusinessException
	 */
	public void init()
		throws BusinessException
	{
	}

	/**
	 * Use this method to initialize business objects.
	 * 
	 * @param obj The business object to initialize
	 * @param objClass The class object of that business object.
	 * @throws BusinessException If there is a problem with initialization.
	 */
	protected Object initObject(Object obj, Class objClass)
		throws BusinessException
	{
		UserContext context = getUserContext();
		if (obj instanceof UserContextAware)
			((UserContextAware)obj).init(context);
		return obj;
	}
           
	/**
	 * Returns the FieldChangeInd property.
	 * 
	 * @return the FieldChangeInd property.
	 * @see #setFieldChangeInd
	 */
    public boolean getFieldChangeInd()
    {
        return fieldChangeInd;
    }

	/**
	 * Sets the FieldChangeInd property.
	 * 
	 * @param fieldChangeInd the new value for the FieldChangeInd property.
	 * @see #getFieldChangeInd
	 */
    public void setFieldChangeInd(boolean fieldChangeInd)
    {
        this.fieldChangeInd = fieldChangeInd;
    }

	/**
	 * Returns the user context for this backing bean.
	 * 
	 * @return the user context for this backing bean.
	 */
	public UserContext getUserContext()
	{        
        return getSessionData().getUserContext();     
	}

	/**
	 * Sets the Successful property.
	 * 
	 * @param successful the new value for the Successful property.
	 * @see #isSuccessful
	 * @throws BusinessException If there is a problem with setting the success indicator.
	 */
    public void setSuccessful(boolean successful) throws BusinessException
    {
        this.successful = successful;
        
        // if the event was successful, call successful event call-back
        if (successful)
            onSuccessfulEvent();
    }
    
	/**
	 * Returns the Successful property.
	 * 
	 * @return the Successful property.
	 * @see #setSuccessful
	 */
    public boolean isSuccessful()
    {
        return successful;
    }

	/**
	 * Sets the Initialized property.
	 * 
	 * @param initialized the new value for the Initialized property.
	 * @see #isInitialized
	 */
    public void setInitialized(boolean initialized)
    {
        this.initialized = initialized;
    }
    
    /**
     * Returns the Initialized property.
     * 
     * @return the Initialized property.
     * @see #setInitialized
	 */
    public boolean isInitialized()
    {
		// call preInit call-back
        //preInit();
        
    	// set messages indicator
    	hasMessages = FacesUtils.hasErrorMessages();
        
        return initialized;
    }
    
    /**
     * Called every time the isInitialized method is invoked.  Can
     * be used to perform processing that should occur every time
     * the backing bean is invoked.
     */
    protected void preInit()
    {
        // if FacesContext has messages, clear the stored messages and save the new ones
        if (isSuccessful()) {
            clearMessages();
        } else {
            Iterator itt = FacesContext.getCurrentInstance().getMessages();
            if (itt != null && itt.hasNext()) {
                clearMessages();
                saveMessages();
            } else if (messages.size() > 0) {
                restoreMessages();
            }
        }
    }
    
    /**
     * Callback that can be overridden to perform special
     * processing after a successful event.
     * 
     * @throws BusinessException If there is a problem with with setting the success status.
     */
    protected void onSuccessfulEvent() throws BusinessException
    {
    }
       
    /**
     * Get the Spring managed bean with the given name.
     * 
     * @param name  Name of the bean
     * @return      Instance of bean keyed by given name
     */
    protected Object getBean(String name)
    {
        ServletContext servletContext = FacesUtils.getServletContext();
        ApplicationContext context = 
            WebApplicationContextUtils.getWebApplicationContext(servletContext);
        return context.getBean(name);
    }
    
    /**
     * Gets the service implementation with the given name.
     * 
     * @param name	Name of the service bean
     * @return		Instance of the service implementation
     */
    protected Service getService(String name)
    {
    	return (Service)getBean(name);
    }
    
    /**
     * Create a request-scope value binding, and set its value 
     * to the given parameter map.
     * 
     * @param parameters 
     *        The map of parameters to bind.
     */
    protected void bindParametersMap(Map<String, ?> parameters)
    {
    	FacesContext facesContext = FacesContext.getCurrentInstance();
    	ValueBinding vb = FacesUtils.getValueBinding(PARAMETER_MAP_BINDING_EL_EXPRESSION);
    	vb.setValue(facesContext, parameters);
    }
    
    /**
     * Determine whether a value binding exists with a reference 
     * to parameter map.
     * 
     * @return A flag indicating whether the value binding 
     *         with the parameter map exists. 
     */
    @SuppressWarnings("unchecked")
    protected boolean isParameterMapPresent()
    {
    	FacesContext facesContext = FacesContext.getCurrentInstance();
    	ValueBinding vb = FacesUtils.getValueBinding(PARAMETER_MAP_BINDING_EL_EXPRESSION);
    	Map<String, ?> parameters = (Map<String, ?>) vb.getValue(facesContext);

		return parameters != null;
    }
    
    /**
     * Retrieve the parameter map.
     * 
     * @return The parameter map.
     * @exception InvalidParameterException
     */
    @SuppressWarnings("unchecked")
	protected Map<String, ?> getParametersMap() 
		throws InvalidParameterException
    {
    	FacesContext facesContext = FacesContext.getCurrentInstance();
    	ValueBinding vb = FacesUtils.getValueBinding(PARAMETER_MAP_BINDING_EL_EXPRESSION);
    	Map<String, ?> parameters = (Map<String, ?>) vb.getValue(facesContext);
    	
		validateParameters(parameters);
		return parameters;   
    }
 
    /**
     * Every subclass may implement its own validation of the parameter map;
     * This should include checking for parameters presence (even if their values 
     * should be null), and expected parameter types.
     * 
     * @param parameters 
     *        The map of parameters to validate.
     *        
     * @exception InvalidParameterException
     */
    protected void validateParameters(Map<String, ?> parameters) 
    	throws InvalidParameterException
    {
    	// Default implementation of parameter validation
    }
    
	/**
	 * Formats a Double value as a string suitable for processing by a value change listener.
	 * 
	 * @param doubleValue The value to format.
	 * @return the formatted double value as a string.
	 */
	protected String transformEventValueToString(Double doubleValue)
	{
		if (doubleValue == null)
			return null;
		
		DecimalFormat formatter = new DecimalFormat("########0.0########");
		String value = formatter.format(doubleValue);
		
		// There is no distinction in numeric fields between value of zero and empty field
		if (value.equals("0.0"))
			value = null;
		
		return value;
	}
    
	/**
	 * Formats a Long value as a string suitable for processing by a value change listener.
	 * 
	 * @param longValue the value to format.
	 * @return the formatted long value as a string.
	 */
	protected String transformEventValueToString(Long longValue)
	{
		if (longValue == null)
			return null;
		
		DecimalFormat formatter = new DecimalFormat("########0");
		String value = formatter.format(longValue);
		
		// There is no distinction in numeric fields between value of zero and empty field
		//if (value.equals("0"))
		//	value = null;
		
		return value;
	}

	/**
	 * Formats a Date value as a string suitable for processing by a value change listener.
	 * 
	 * @param dateValue The value to format.
	 * @return the formatted date value as a string.
	 */
	protected String transformEventValueToString(Date dateValue)
	{
		if (dateValue == null)
			return null;
		
		DateFormat formatter = new SimpleDateFormat("yyyyMMdd");
		String value = formatter.format(dateValue);
		return value;
	}

	/**
	 * Returns the RealtimeInd property.
	 * 
	 * @return the RealtimeInd property.
	 * @see #setRealtimeInd
	 */
	public String getRealtimeInd()
    {
        return realtimeInd;
    }

	/**
	 * Sets the RealtimeInd property.
	 * 
	 * @param realtimeInd the new value for the RealtimeInd property.
	 * @see #getRealtimeInd
	 */
    public void setRealtimeInd(String realtimeInd)
    {
        this.realtimeInd = realtimeInd;
    }

	/**
	 * Returns the ErrorOverrideInd property.
	 * 
	 * @return the ErrorOverrideInd property.
	 * @see #setErrorOverrideInd
	 */
    public String getErrorOverrideInd()
    {
        return errorOverrideInd;
    }

	/**
	 * Sets the ErrorOverrideInd property.
	 * 
	 * @param errorOverrideInd the new value for the ErrorOverrideInd property.
	 * @see #getErrorOverrideInd
	 */
    public void setErrorOverrideInd(String errorOverrideInd)
    {
        this.errorOverrideInd = errorOverrideInd;
    }
    
	/**
	 * Returns the PendInd property.
	 * 
	 * @return the PendInd property.
	 * @see #setPendInd
	 */
    public String getPendInd()
    {
        return pendInd;
    }

	/**
	 * Sets the PendInd property.
	 * 
	 * @param pendInd the new value for the PendInd property.
	 * @see #getPendInd
	 */
    public void setPendInd(String pendInd)
    {
        this.pendInd = pendInd;
    }
    
    /**
     * Builds the parameter object required for invoking business
     * services.
     * 
     * @return the ServiceParam object.
     */
    protected ServiceParam buildServiceParam()
    {
        ServiceParam param = new ServiceParam();
        return initServiceParam(param);
    }
    
    /**
     * Builds the parameter object required for invoking business
     * services.
     * 
     * @return the ServiceParam object.
     */
    protected ServiceParam buildServiceParam(Service service)
    {
        ServiceParam param = service.getServiceParam();
        return initServiceParam(param);
    }

	/**
	 * @param param
	 * @return
	 */
	private ServiceParam initServiceParam(ServiceParam param) {
		param.setUserContext(getSessionData().getUserContext());
        param.setErrorOverrideInd(errorOverrideInd);
        if (realtimeInd.trim().length() > 0)
            param.setRealtimeInd(realtimeInd);
        
        if (pendInd.equals("Y"))
            param.setRealtimeInd("P");
        
        return param;
	}

    /**
     * Returns the session data object for the current user.
     * 
     * @return Returns the sessionData.
     * @see #setSessionData
     */
    public BaseSessionData getSessionData() {
        // if session data was not injected, get it
    	if (sessionData == null)
        	return FacesUtils.getSessionData();
    	return sessionData;
    }

	/**
	 * Sets the SessionData object on this backing bean.
	 * 
	 * @param sessionData the new value for the SessionData property.
	 * @see #getSessionData
	 */
    public void setSessionData(BaseSessionData sessionData) {
        this.sessionData = sessionData;
    }

	/**
	 * Returns the selectedPageId property.
	 * 
	 * @return the selectedPageId property.
	 * @see #setSelectedPageId
	 */
    public String getSelectedPageId()
    {
        return selectedPageId;
    }

	/**
	 * Sets the selectedPageId property.
	 * 
	 * @param selectedPage the new value for the selectedPageId property.
	 * @see #getSelectedPageId
	 */
    public void setSelectedPageId(String selectedPageId)
    {
        this.selectedPageId = selectedPageId;
    }

	/**
	 * Returns the selectedPageOccurrenceNbr property.
	 * 
	 * @return the selectedPageOccurrenceNbr property.
	 * @see #setSelectedPageOccurrenceNbr
	 */
    public int getSelectedPageOccurrenceNbr()
    {
        return selectedPageOccurrenceNbr;
    }

	/**
	 * Sets the selectedPageOccurrenceNbr property.
	 * 
	 * @param selectedPageOccurrence the new value for the selectedPageOccurrenceNbr property.
	 * @see #getSelectedPageOccurrenceNbr
	 */
    public void setSelectedPageOccurrenceNbr(int selectedPageOccurrenceNbr)
    {
        this.selectedPageOccurrenceNbr = selectedPageOccurrenceNbr;
    }

    /**
     * Navigate to the next page in wizard.
     * 
     * @return the page ID to navigate to.
     */
    public String next()
    {
        setSelectedPageId(Wizard.NEXT);
        setSelectedPageOccurrenceNbr(0);
        return navigate();
    }

    /**
     * Navigate to the previous page in wizard.
     * 
     * @return the page ID to navigate to.
     */
    public String previous()
    {
        setSelectedPageId(Wizard.PREVIOUS);
        setSelectedPageOccurrenceNbr(0);
        return navigate();
    }

    /**
     * Update the current wizard state and return navigation
     * string to tell the wizard where to redirect.
     * 
     * @return the page ID to navigate to.
     */
    public String navigate()
    {
    	if (!isPageDataValid(wizard.getSelected()))
    		return null;
    	
        updateWizardState();
        
        return wizard.getSelected().getId();
    }

    /**
     * Any application-level page validation should be included in 
     * on override of this method in a suitable subclass.  If value
     * of false is returned, the navigation to another page will
     * not take place.
     * 
     * @param page
     *        Currently-selected page in the wizard.
     */
    protected boolean isPageDataValid(WizardPage page)
    {
    	return true;
    }
    
    /**
     * Update the state of the pages in the wizard.  This should be
     * overridden by subclasses to activate/deactivate wizard pages.
     */
    protected void updateWizardState()
    {
        // do nothing
    }
    
    /**
     * Render the navigation tree used by the wizard.
     */
    public String getRenderedWizard()
    {       
        return wizard.render();
    }

	/**
	 * Returns the WizardOpen property.
	 * 
	 * @return the WizardOpen property.
	 * @see #setWizardOpen
	 */
    public boolean isWizardOpen()
    {
        return wizardOpen;
    }

	/**
	 * Sets the WizardOpen property.
	 * 
	 * @param wizardOpen the new value for the WizardOpen property.
	 * @see #isWizardOpen
	 */
    public void setWizardOpen(boolean wizardOpen)
    {
        this.wizardOpen = wizardOpen;
    }
	
	/**
	 * Strip the table id part from the list ids corresponding to 
	 * <tr> elements selected inside a <t:dataTable>.  For example,
	 * given the input "Table1_0,Table1_1,Table1_5", return
	 * "0,1,5". 
	 * 
	 * @param rowFullIds The selected rows string.
	 * @return a comma separated string of rows indices selected.
	 */
	protected String parseSelectedTableRowIds(String rowFullIds)
	{
		if (rowFullIds == null)
			return null;
		
		StringBuffer buf = new StringBuffer();
		String[] idArray = rowFullIds.split(",");
		
		for (int i = 0; i < idArray.length; i++)
		{
			String rowId = idArray[i].trim();
			int idx = rowId.lastIndexOf('_');
			if (idx >= 0 && idx < rowId.length())
				rowId = rowId.substring(idx + 1);
				
			buf.append(rowId);
			buf.append(',');
		}
		
		if (buf.length() > 0)
			buf.deleteCharAt(buf.length() - 1);
		
		return buf.toString();
	}

	/**
	 * This method will accept an id attribute of a <tr> element rendered inside
	 * a <t:dataTable>, and return an integer indicating position of the corresponding
	 * table row within the table.  The algorithm used to perform this task takes
	 * advantage of the logic in CustomHtmlTableRenderer, used to render table elements,
	 * and which generates id for each <tr> element in the format tableid_n.
	 * 
	 * @param tableRowId
	 * @return int
	 */
	protected int getTableRowIndex(String tableRowId)
	{
		if (tableRowId == null)
			return -1;
		
		String rowId = tableRowId.trim();
		int idx = rowId.lastIndexOf('_');
		if (idx >= 0 && idx < rowId.length())
			rowId = rowId.substring(idx + 1);
		
		return Integer.parseInt(rowId);
	}
    
	/**
	 * Save the list of messages currently queued up in FacesContext 
	 *  for display, in session data.  If appendToList is true, the
	 *  new messages are appended to the existing list.  Otherwise,
	 *  old messages are cleared first.
	 *  
	 * @param append
	 */
    protected void saveMessages(boolean append)
    {
    	if (!append)
    		clearMessages();
    	
   		FacesContext context = FacesContext.getCurrentInstance();
    	for (Iterator i = context.getMessages(); i.hasNext();)
    		messages.add(i.next());
    }
    
	/**
	 * Save the list of messages currently queued up in FacesContext 
	 *  for display, in session data.
	 */
    protected void saveMessages()
    {
    	saveMessages(false);
    }
    
    /**
     * Queue up all previously-saved messages for display.
     */
    protected void restoreMessages()
    {
    	// If messages already queued up in FacesContext, obtain a reference 
    	//  to one of them, and see if it's one of the messages in session data.  
    	//  If so, do not proceed, because it would result in duplicate set 
    	//  of messages displayed on the page.
   		FacesContext context = FacesContext.getCurrentInstance();
    	Iterator fi = context.getMessages();
   		if (fi.hasNext())
   		{
   			FacesMessage fm = (FacesMessage) fi.next();
   			if (isMessageOnTheList(fm))
   				return;
   		}

   		// If no duplicates, then arrange for display of all messages.
   		for (Iterator mi = messages.iterator(); mi.hasNext();)
   		{
   			FacesMessage fm = (FacesMessage) mi.next();
   			context.addMessage(null, fm);
   		}
    }
    
    /**
     * Clear the list of saved messages
     */
	protected void clearMessages()
	{
		messages.clear();
	}
	
	/**
	 * Returns true if this messages is already in the message list.
	 * 
	 * @param message The message to check.
	 * @return true if this messages is already in the message list.
	 */
	protected boolean isMessageOnTheList(FacesMessage message)
	{
		return messages.contains(message);
	}
    
    /**
     * Default cancel button action method.
     * 
     * @return the CANCEL ID used to navigate the user back to some original page.
     */
    public String cancel()
    {
        return "CANCEL";
    }

    public boolean isSubmitAuthority()
	{	
		//security authorization check, if user group is not having submit authority 
        return submitAuthority;
	}	

    /**
     * Returns the current view id without the preceding directory
     * structure.  
     * <p>
     * For example, <code>pages/dir1/MyPage.xhtml</code> will
     * return <code>MyPage.xhtml</code>.
     * 
     * @return The current view id without the preceding directory structure.
     */
    protected String getCurrentViewShortId()
    {
        String viewId = FacesContext.getCurrentInstance().getViewRoot().getViewId();
        int lastDelim = viewId.lastIndexOf('/');
        lastDelim++;

        if (lastDelim < 1 || lastDelim > viewId.length())
            return "";
        else
            return viewId.substring(lastDelim);
    }
    
	/**
	 * Returns the business event type for this backing bean.
	 * 
	 * @return the businessEventType for this backing bean.
	 */
	public String getBusinessEventType() {
		return null;
	}

	/**
	 * Returns the functional identifier for this backing bean.
	 * 
	 * @return the functionalIdentifier for this backing bean.
	 */
	public String getFunctionalIdentifier() {
		return null;
	}
    
	/**
	 * Perform a check to see if the given product is supported.
	 */
	public boolean performProductCheck(String productCode) {
	    CommonApplicationConfigBean configBean = CommonApplicationConfigBean.getInstance();
        
        // check to see if the product is supported
        return configBean.isProductSupported(productCode);
	}
	
	/**
	 * Perform a security check with the given functional id and event type.
	 */
    public boolean performSecurityCheck(String functionalId, String businessEventType) {
        UserContext userContext = getUserContext();
        BaseSecurityManager securityManager = userContext.getSecurityManager();

        if (businessEventType != null && businessEventType.trim().length() > 0)
            if (businessEventType.indexOf('.') != -1)
                businessEventType = businessEventType.substring(0, businessEventType.indexOf('.'));
        
        return securityManager.hasAddInquiryUpdateAuthority(userContext, functionalId, businessEventType);
    }
    
	/**
	 * Override in derived class if necessary to programmatically 
	 * determine when the cancel button is rendered.
	 * @return always true, override to change this behavior.
	 */
	public boolean isCancelRendered() {	return true; }
	
    /**
     * Returns the id of the TimeZone that this application is running in.
     */
    public String getTimeZone() {
        return TimeZone.getDefault().getID();
    }

    /**
     * Returns the ScrollOffset property.
     * 
     * @return the ScrollOffset property.
     * @see #setScrollOffset
     */
    public String getScrollOffset()
    {
        return scrollOffset;
    }

    /**
     * Sets the ScrollOffset property.
     * 
     * @param scrollOffset the new value for the ScrollOffset property.
     * @see #getScrollOffset
     */
    public void setScrollOffset(String scrollOffset)
    {
        this.scrollOffset = scrollOffset;
    }

    /**
	 * Override in derived class if necessary to programmatically determine when 
	 * the submit button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isSubmitRendered() {			
			return !isSuccessful(); 		
	}
	
	/**
	 * Get the first return object contained in the ServiceManagerResult.
	 * 
	 * @param result ServiceManagerResult
	 * @return	first object in returnObjects list
	 * @throws BusinessServiceException
	 */
	public Object getReturnObject(ServiceManagerResult result) 
		throws BusinessServiceException {        
        return result.getFirstReturnObject();
	}
	
	/**
	 * Display any messages contained in the ServiceManagerResult
	 * 
	 * @param result ServiceManagerResult
	 */
	public void displayMessages(ServiceManagerResult result) {
		List messages = result.getReturnMessages();
		if (messages != null) {
			Iterator itt = messages.iterator();
			while (itt.hasNext()) {
				BusinessMessage msg = (BusinessMessage)itt.next();
				FacesUtils.addInfoMessage(msg.getCode() + " - " + msg.getMessage());
			}
		}
	}
	
    /**
     * Reset the state of the navigation items.
     */
    public void resetNavigationState()
    {
        FacesUtils.resetManagedBean("NavigationBackingBean");
    }	

    /**
     * Validates security.
     */
    protected boolean checkSubmitAuthority()
	{	
        return true;
	}
    
    /**
     * Return a flag indicating whether the shortcut bar 
     * is to be rendered.
     */
    public boolean isShortcutBarRendered()
    {
    	return false;
    }
    
    /**
     * Return a list of shortcuts to be rendered inside 
     * the shortcut bar.
     */
    public List<ShortcutBarItem> getShortcutBarItems()
    {
    	return null;
    }
    
    /**
     * Helper method to display a message if the given list has a maximum
     * capacity and is full.
     * @param list the list to check for maximum capacity
     */
    public void displayMessageIfListIsFull(List list)
    {
    	if (list == null)
    		return;
    	
    	if (list instanceof FixedSizeArrayList) {
    		FixedSizeArrayList fixedList = (FixedSizeArrayList)list;
    		if (fixedList.isFull())
    			FacesUtils.addInfoMessage(msgUtil.getMessage("more.data.exists", fixedList.size()));
    	}
    }
}