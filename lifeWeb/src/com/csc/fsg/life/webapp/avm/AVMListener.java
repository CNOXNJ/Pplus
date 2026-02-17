package com.csc.fsg.life.webapp.avm;

import java.util.Timer;
import javax.servlet.*;
import org.springframework.context.*;
import org.springframework.web.context.support.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.webapp.util.FacesUtils;

import com.csc.fsg.life.avm.api.AVMManager;
import com.csc.fsg.life.avm.RulesManagerAvmImpl;
import com.csc.fsg.life.avm.environments.AVMConfigBean;


/**
   Listener class to bootstrap AVM.  If the configuration specifies caching, 
   this listener will start up the cache handler.
**/
public final class AVMListener
	implements ServletContextListener
{
    /** Standard Apache Commons Logger. **/
    protected static Log log = LogFactory.getLog("com.csc.fsg");

	/**
	   Initializes the AVM cache handler at server startup.
	**/
    public void contextInitialized(ServletContextEvent event)
	{
		try
		{
			// Get the application context object from the configuration file.
			ServletContext servletContext = event.getServletContext();
			ApplicationContext context = 
				WebApplicationContextUtils.getWebApplicationContext(servletContext); 

			// Get AVM Config information
			AVMConfigBean avmConfigBean = (AVMConfigBean)context.getBean("AVMConfigBean");
			log.info(avmConfigBean);

			// Initialize the rules manager singleton.
			RulesManagerAvmImpl rulesManager = RulesManagerAvmImpl.getInstance();
			//rulesManager.setAvmConfigBean(avmConfigBean);

			String statusStr = avmConfigBean.getStatus();
			if (statusStr != null && statusStr.equals("ON")) 
			{
				// access time to delay (in milliseconds) for Cache proccess
				int delay = 0;
				String delayStr = avmConfigBean.getDelay();
				if (delayStr != null)
					delay = new Integer(delayStr).intValue();
                
				// access interval (in milliseconds) to trigger Cache process
				int period = 0;
				String periodStr = avmConfigBean.getPeriod();
				if (periodStr != null)
					period = new Integer(periodStr).intValue();
                
				// if not period then don't schedule Cache processing
				if (period != 0) 
				{
					log.info("AVM Caching on");
					Timer timer = new Timer();				 
					timer.schedule(AVMManager.getInstance(avmConfigBean).getAVMCacheHandler(), delay, period);
				}
			}
			else
			{
				log.info("AVM Caching off");
				AVMManager.getInstance(avmConfigBean);
			}
		}
		catch(Throwable t)
		{
			log.error("Unable to start AVM cache thread.", t);
		}
    }

    public void contextDestroyed(ServletContextEvent event)
	{
		// Nothing to do
    }
}
