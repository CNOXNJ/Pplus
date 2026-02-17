package com.csc.fsg.life.webapp.sliders;

// J2EE
import java.util.*;
import javax.servlet.http.HttpSession;
import javax.servlet.ServletContext;

// Spring
import org.springframework.web.context.support.WebApplicationContextUtils;
import org.springframework.context.ApplicationContext;

// LifeWeb
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.common.BaseBackingBean;


/**
   This class is used to render the Quick Tabs.
**/
public class QuickTabBackingBean
	extends BaseBackingBean
{
	private String activeTab;
	private int width;
	
	/**
	 * Will there be any quick tabs?
	 * @return boolean
	 */
	public boolean isQuickTabDataFound()
	{
        HttpSession session = FacesUtils.getSession();
		return getSliders(session).size() > 0;
	}

	/**
	 * Return a list of the applicable sliders in the current context.
	 * @return List
	 * @param session
	 */
	public List<SliderData> getSliders(HttpSession session)
	{
		List<SliderData> sliders = new ArrayList<SliderData>();

		// Iterate over sliders configured and determine those applicable
		// based on current state.
		ServletContext servletContext = session.getServletContext();
		ApplicationContext appContext = WebApplicationContextUtils.getWebApplicationContext(servletContext);
		Sliders s = (Sliders)appContext.getBean("Sliders");		
		for(SliderData sd : s.getSliders()) {
			SliderData nextSlider = sd;
			if (isSliderRendered(nextSlider))
				sliders.add(nextSlider);
		}
		
		return sliders;
	}

 	/**
	   Override the to add logic for determining if a slider is shown based
	   on the current session.
	**/
	protected boolean isSliderRendered(SliderData slider)
	{
		return true;
	}

	/**
	   Sets the ActiveTab property.
	   @param activeTab the new value for the ActiveTab property.
	   @see #getActiveTab
	**/
	public void setActiveTab(String activeTab)
	{
		this.activeTab = activeTab;
	}
	
	/**
	   Returns the ActiveTab property.
	   @return the ActiveTab property.
	   @see #setActiveTab
	**/
	public String getActiveTab()
	{
		return activeTab;
	}

	/**
	   Sets the Width property.
	   @param w the new value for the Width property.
	   @see #getWidth
	**/
	public void setWidth(int w)
	{
		width = w;
	}

	/**
	   Returns the Width property.
	   @return the Width property.
	   @see #setWidth
	**/
	public int getWidth()
	{
		return width;
	}
}
