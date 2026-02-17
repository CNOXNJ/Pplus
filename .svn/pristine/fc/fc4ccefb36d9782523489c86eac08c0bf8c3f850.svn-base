package com.csc.fsg.life.webapp.pplus.iconbar;

// J2EE
import javax.servlet.http.HttpSession;

import org.apache.myfaces.component.html.ext.HtmlCommandButton;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.webapp.iconbar.IconBarBackingBean;
import com.csc.fsg.life.webapp.iconbar.IconBarState;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;


/**
 * This class is used to render the icon bar.
 */
public class PPlusIconBarBackingBean
	extends IconBarBackingBean implements LifeInitBean
{
	private transient HtmlCommandButton dataCollectComponent = null;
	private transient HtmlCommandButton revolvingErrorComponent = null;
	
	Producer producer;
	PolicyCommission policy;
	/**
     *  Lifecycle method used to initialize any beans prior to
     *  page load.
     */
    public void init() throws BusinessException
    {     
			PolicyCommission policy=((PPlusUserContext)getUserContext()).getCurrentPolicy();
		    Producer producer = ((PPlusUserContext)getUserContext()).getCurrentProducer();
		    
			if(policy != null || producer != null)
				{	
        			setIconState();
				}
    }

    /**
     * Update the state of the icons based on the given context.
     */
    private void setIconState() throws BusinessObjectException
    {
    	policy = ((PPlusUserContext)getUserContext()).getCurrentPolicy();
    	producer = ((PPlusUserContext)getUserContext()).getCurrentProducer();
    	
    	if (dataCollectComponent != null)
    	{
    		
    		
    		if(policy != null) 
    		{	
    			
    			String trx = policy.getTrxPendingInd();

    	
    		if(trx.equalsIgnoreCase("Y"))
    	 	
	    	  {
	    		dataCollectComponent.setImage(buildBlinkImage(dataCollectComponent));
	            //dataCollectComponent.setTitle(errorUtil.getMessage("data_collect_pending"));
	    	  }
    	    }
    		if(producer != null) 
    		{	
    			String trx = producer.getTrxPendingInd();
    	
    		if(trx != null && trx.equalsIgnoreCase("OL"))
    	 	
	    	  {
	    		dataCollectComponent.setImage(buildBlinkImage(dataCollectComponent));
	            //dataCollectComponent.setTitle(errorUtil.getMessage("data_collect_pending"));
	    	  }
    	    }
    	}
    }	
    
    public String gotoHome(){
    	PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
    	sessionData.initGeneral();
    	return "NAME_SEARCH";
    }
	
    public String getRenderedOutput()
    {
		// Don't render if not logged in.
		PPlusUserContext context = (PPlusUserContext)getUserContext();
		if (context == null)
			return "";

		if ( ! context.isLoggedIn() )
			return "";

		return "<span class=\"textLabel\">Producer/Policy:</span> <input type=\"text\" size=\"10\"/>";
//		+	super.getRenderedOutput();
	}
	
	/**
	   Return the application specific IconBarState object.
	**/
	protected IconBarState getIconBarState(HttpSession session)
	{
		return new PPlusIconBarState();
	}
	/**
     * Invalidate the current session and forward to login.
     */
    public String logout()
    {
        FacesUtils.getSession().invalidate();
        
        return "INVALID_SESSION";
    }
    
    /**
     * Forward to data collect with data collect flag set to true.
     */
    public String gotoDataCollect()
    {
       // FacesUtils.setRequestAttribute("dataCollectFlag", "true");
		FacesUtils.resetManagedBean("PendingEventsBackingBean");
    	FacesUtils.setRequestAttribute("selectedNavItem", "PendingEvents");
    	
        return "PendingEvents";
    }
    
    /**
     * Forward to data collect with data collect flag set to false.
     * Also, set the "selectedNavItem" request attribute so that
     * the navigation tabs can select the appropriate tab.
     */
    public String gotoRevolvingError()
    {
        //FacesUtils.setRequestAttribute("dataCollectFlag", "false");
		FacesUtils.resetManagedBean("ErrorEventsBackingBean");
        FacesUtils.setRequestAttribute("selectedNavItem", "errorEvents");
        
        return "ErrorEvents";
    }
    
    public HtmlCommandButton getDataCollectComponent()
    {
    	return dataCollectComponent;
    }
    
    public void setDataCollectComponent(HtmlCommandButton command)
    {
    	dataCollectComponent = command;
    }

    public HtmlCommandButton getRevolvingErrorComponent()
    {
    	return revolvingErrorComponent;
    }
    
    public void setRevolvingErrorComponent(HtmlCommandButton command)
    {
    	revolvingErrorComponent = command;
    }
}
