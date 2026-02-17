package com.csc.fsg.life.xg.db;

import org.springframework.context.ApplicationContext;

/**
 * @author mgandham
 */
public class EnvironmentFactory {

	private static ApplicationContext appContext = null;
	private static ApplicationConfig applicationConfig = null;

	/**
	 * @param dsource
	 * @return
	 */
	public static EnvironmentBean getEnvironment(String dsource) {

		// env.setName(dsource);
		return applicationConfig.getEnvironmentBean(dsource);
	}

	/**
	 * @return ApplicationConfig
	 */
	public static ApplicationConfig getApplicationConfig() {

		return applicationConfig;
	}
	/**
	 * @param applicationConfig
	 *            The applicationConfig to set.
	 */
	public static void setApplicationConfig(ApplicationConfig applicationConfig) {

		EnvironmentFactory.applicationConfig = applicationConfig;
	}

	/**
	 * @return
	 */
	public static ApplicationContext getAppContext() {

		return appContext;
	}
	/**
	 * @param appContext The appContext to set.
	 */
	public static void setAppContext(ApplicationContext appContext) {

		EnvironmentFactory.appContext = appContext;
	}
}
