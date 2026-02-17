package com.csc.fsg.life.webapp.pplus.sliders;

// J2EE
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpSession;

import org.springframework.context.ApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.sliders.SliderData;
import com.csc.fsg.life.webapp.sliders.Sliders;

/**
   This class is used to render the Quick Tabs.
**/
public class PPlusQuickTabBackingBean
	extends QuickTabBackingBean
{

	/**
	 * @return List
	 * @param session
	 * 
	 * Return a list of the applicable sliders in the current context.
	 */
	public List<SliderData> getSliders(HttpSession session)
	{
		List<SliderData> sliders = new ArrayList<SliderData>();
		PolicyCommission policyComm = null;
		Producer producer = null;
		AgentTemplate agentTemplate = null;
		Agency agency = null;
		int mode = 0;

		// Get policy summary from the session
		PPlusUserContext userContext = (PPlusUserContext)getUserContext();
		if (userContext != null)
		{
			policyComm = userContext.getCurrentPolicy();
			producer = userContext.getCurrentProducer();
			agency = userContext.getCurrentAgency();
			agentTemplate = userContext.getCurrentAgentTemplate(); 
			mode = userContext.getMode();
		}

		// Iterate over sliders configured and determine those applicable
		// based on current state.
		ServletContext servletContext = session.getServletContext();
		ApplicationContext appContext = WebApplicationContextUtils.getWebApplicationContext(servletContext);
		Sliders s = (Sliders) appContext.getBean("Sliders");

		for (Iterator<SliderData> itt = s.getSliders().iterator(); itt.hasNext();)
		{
			SliderData nextSlider = itt.next();
			if (isSliderRendered(nextSlider))
			{
				String sliderContext = nextSlider.getContext();
				
				if(mode == PPlusUserContext.MODE_POLICY)
				{
					if(isPolicyContextSlider(sliderContext) && policyComm != null)
					{
						sliders.add(nextSlider);
					}
						
				}
				else if(mode == PPlusUserContext.MODE_PRODUCER)
				{
					if(isProducerContextSlider(sliderContext) && producer != null)
					{
						sliders.add(nextSlider);
					}
				}
				else if(mode == PPlusUserContext.MODE_OFFICE)
				{
					if(isOfficeContextSlider(sliderContext) && agency != null)
					{
						sliders.add(nextSlider);
					}
				}
				else if(mode == PPlusUserContext.MODE_TAX && producer != null)
				{
					if(isTaxContextSlider(sliderContext))
					{
						sliders.add(nextSlider);
					}
				}
				else if(mode == PPlusUserContext.MODE_TEMPLATE)
				{
					if(isTemplateContextSlider(sliderContext) && agentTemplate != null)
					{
						sliders.add(nextSlider);
					}
				}
				else if(mode == PPlusUserContext.MODE_CASE)
				{
					if(isCaseContextSlider(sliderContext) && policyComm != null)
					{
						sliders.add(nextSlider);
					}
				}
				else if(mode == PPlusUserContext.MODE_PRECALC_HISTORY)
				{
					if(isPreCalcHistoryContextSlider(sliderContext) && policyComm != null)
					{
						sliders.add(nextSlider);
					}
				}
				
			}
		}

		return sliders;
	}
	
	/**
	 * @param context
	 * @return boolean
	 */
	private boolean isProducerContextSlider(String context) 
	{ 
		return (context.indexOf("P") != -1); 
	}

	/**
	 * @param context
	 * @return boolean
	 */
	private boolean isPolicyContextSlider(String context) 
	{ 
		return (context.indexOf("A") != -1); 
	}	

	/**
	 * @param context
	 * @return boolean
	 */
	private boolean isOfficeContextSlider(String context) 
	{ 
		return (context.indexOf("O") != -1); 
	}
	
	/**
	 * @param context
	 * @return boolean
	 */
	private boolean isTaxContextSlider(String context) 
	{ 
		return (context.indexOf("T") != -1); 
	}
	
	/**
	 * @param context
	 * @return boolean
	 */
	private boolean isTemplateContextSlider(String context) 
	{ 
		return (context.indexOf("TMP") != -1); 
	}
	
	/**
	 * @param context
	 * @return boolean
	 */
	private boolean isCaseContextSlider(String context) 
	{ 
		return (context.indexOf("C") != -1); 
	}
	
	/**
	 * @param context
	 * @return boolean
	 */
	private boolean isPreCalcHistoryContextSlider(String context) 
	{ 
		return (context.indexOf("CAJXH") != -1); 
	}
	
 	/**
	   Override ths to add logic for determining if a slider is shown based
	   on the current session.
	**/
/*	protected boolean isSliderRendered(SliderData slider)
	{
		//System.out.println("PPlus QT: " + slider);

		// Get the context this slider is valid in.
		String validContext = slider.getContext();

		// If no user context, then no tabs shown.
		PPlusUserContext userContext = (PPlusUserContext)getUserContext();
		//System.out.println("User Context: " + userContext);
		if (userContext == null)
			return false;
		
		// Null check ... if no context specified then always shown.
		if (validContext == null)
			return true;
		
		// If a producer is required then validate there is one in the sesion.
		if (validContext.indexOf("P") != -1)
		{
			if (userContext.hasCurrentProducer())
				return true;
			else
				return false;
		}

		return true;
	}*/
	
}

