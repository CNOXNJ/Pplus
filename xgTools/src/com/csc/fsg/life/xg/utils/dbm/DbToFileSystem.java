package com.csc.fsg.life.xg.utils.dbm;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.csc.fsg.life.xg.db.ApplicationConfig;
import com.csc.fsg.life.xg.db.EnvironmentFactory;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;

public class DbToFileSystem {

	public static void main(String[] args) {
		final Log log = LogFactory.getLog(DbToFileSystem.class);
		if (args.length < 1) {
			log.fatal("Usage: java DbToFileSystem '$ENV_KEY_FROM_CONFIG'");
			System.exit(0);
		}

		ClassPathXmlApplicationContext appContext = new ClassPathXmlApplicationContext(
				new String[] { "config/xmlg-config.xml" });
		EnvironmentFactory.setAppContext(appContext);
		EnvironmentFactory.setApplicationConfig((ApplicationConfig) appContext
				.getBean("xmlgConfig"));
		EnvironmentInitializer.init(null);

		try {
			final String envKey = args[0];
			RuleUtil ruleUtil = new RuleUtil(envKey);
			log.info("Extracting Rules");
			ruleUtil.saveAllRules();

			log.info("Extracting Maps");
			ruleUtil.saveAllMaps();
			log.info("Extracting Functions");

			FuncUtil funcUtil = new FuncUtil(envKey);
			funcUtil.saveAllTransformations();
			funcUtil.saveAllTranslations();
			log.info("Extracting Data Sources");

			DatasourceUtil dsUtil = new DatasourceUtil(envKey);
			dsUtil.getDataSourcesInfo();
			log.info("Extracting completed");

		} catch (Exception e) {
			log.error("", e);
		}
	}
}
