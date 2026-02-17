package com.csc.fsg.life.security.authorization;

import java.io.FileNotFoundException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;

import com.csc.fsg.life.exceptions.WrapperException;

/**
 * Factory class to load spring config file for Policy Decision Point (PDP).  
 */
public class SpringPdpConfigFactory
{
	
	private static Log logger = LogFactory.getLog(SpringPdpConfigFactory.class);
    /**
     * This method initialize the spring applicationContext using configFile
     * tries to load the file as classpath resource and file system resource if
     * classpath resource failed.
     *   
     * @param springConfigFile
     *            the pdp configuration file as classpath resource or file
     *            system resource
     */
    public static BasePDPConfiguration get(String springConfigFile) {
		try {
			// try classpath resource
			XmlBeanFactory xmlBeanFactory = new XmlBeanFactory(
					new ClassPathResource(springConfigFile));			
			BasePDPConfiguration stpPdpConfiguration = (BasePDPConfiguration) xmlBeanFactory
					.getBean("pdpConfiguration");
			xmlBeanFactory.getBean("addTimeInRangeFunction");

			return stpPdpConfiguration;

		} catch (BeansException bce) {
			if (bce.getCause() instanceof FileNotFoundException) {
				try {
					logger.info(bce);
					logger.info("Config file not a classpath resource trying file system");

					Resource resource = new FileSystemResource(springConfigFile);

					XmlBeanFactory xmlBeanFactory = new XmlBeanFactory(resource);

					BasePDPConfiguration pdpConfiguration = (BasePDPConfiguration) xmlBeanFactory
							.getBean("pdpConfiguration");
					xmlBeanFactory.getBean("addTimeInRangeFunction");

					return pdpConfiguration;

				} catch (Exception e) {
					if(logger.isFatalEnabled())
						logger.fatal(e);
					throw WrapperException.wrap(e, "Unable to load config file",
							springConfigFile);
				}
			} else {
				if(logger.isFatalEnabled())
					logger.fatal(bce.getMessage());
				throw WrapperException.wrap(bce, bce.getMessage(),
						springConfigFile);
			}
		}
	}

    /**
     * Method to get Policy Decision Point (PDP) configuration information from spring applicationContext.
	 * @param applicationContext
	 */
    public static BasePDPConfiguration get(ApplicationContext applicationContext)
    {
        try {
            BasePDPConfiguration pdpConfiguration = (BasePDPConfiguration) applicationContext
                    .getBean("pdpConfiguration");
            applicationContext.getBean("addTimeInRangeFunction");
            
            return pdpConfiguration;

        } catch (Exception e) {
            throw WrapperException.wrap(e);
        }
    }
}
