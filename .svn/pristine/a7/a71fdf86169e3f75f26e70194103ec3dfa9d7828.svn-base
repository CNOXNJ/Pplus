package com.csc.fsg.life.xg.ws.mq;

import com.csc.fsg.life.xg.db.EnvironmentFactory;

/**
 * The Class XGJmsConfig.
 */
public class XGJmsConfig {

	private static XGJmsConfigBean jmsBean = null;

	/**
	 * Gets the config bean.
	 * 
	 * @return the config bean
	 */
	public static XGJmsConfigBean getConfigBean() {

		if (jmsBean == null) {
			jmsBean = (XGJmsConfigBean) EnvironmentFactory.getAppContext()
					.getBean("xgJmsConfig");
		}
		return jmsBean;
	}
}
