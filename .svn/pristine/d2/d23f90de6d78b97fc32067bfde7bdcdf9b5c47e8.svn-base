/**
 * 	Thic class is initializes various environment variables used by the
 * 	application.
 *
 * 	@author	: Muralidhar R Gandham
 * 	@date		: 02/28/2003
 */

package com.csc.fsg.life.xg.servlet;

import java.io.File;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.db.ApplicationConfig;
import com.csc.fsg.life.xg.db.EnvironmentBean;
import com.csc.fsg.life.xg.db.EnvironmentFactory;
import com.csc.fsg.life.xg.serverutils.ZipUtils;

public class EnvironmentInitializer {

	private static final Log log = LogFactory.getLog(EnvironmentInitializer.class);
	private static String serverDocRoot = null;
	private static Map<String, EnvironmentInitializer> envs = new HashMap<String, EnvironmentInitializer>();
	private static EnvironmentInitializer mapperEnvForRuntime = null;
	// Variables added for Weblogic Implementation;
	private static String serverName = null;

	private URLClassLoader xgClassLoader = null;
	// Directory to hold compiled rules and functions.
	private String srcFunctionsDir = null;
	private String expressionsDir = null;
	private String ruleExpressionsDir = null;
	private String transformationsDir = null;
	private String translationsDir = null;

	private static String webServicesXML = null;

	// Directory to hold remapping files.
	private String remapDir = null;
	// Directory to use for disk caching.
	private String cacheDir = null;
	// Directory to use for file uploads
	private String uploadDir = null;
	// Directory to use for saving maps
	private String mapsLocation = null;
	// Directory to hold schema files.
	private String schemasDir = null;
	// Directory to hold source Copybook files.
	private String sourceCopybooks = null;

    private String dataSourcesDir = null;
    private String copybookDefDir = null;
    private String schemaDefDir = null;
	// Directory to hold OM output files.
	private String omDir = null;

	private String classpath = null;
	// Root directory for xml gateway
	private String xmlgDir = null;
	private String xsdDir;
	private String copybookDir;
	private String copybookMetaDir;
	private String envKey;

	private EnvironmentInitializer(String envKey) {
		this.envKey = envKey;
	}

	public static EnvironmentInitializer getInstance(String envKey) {

		EnvironmentInitializer envInitializer = envs.get(envKey);
		if (envInitializer == null) {
			// This condition should never be executed if properly configured.
			envInitializer = new EnvironmentInitializer(envKey);
		}
		return envInitializer;
	}

	public static void init(ClassLoader loader) {

		ApplicationConfig appConfig = EnvironmentFactory.getApplicationConfig();
		Map<String, EnvironmentBean> dataSources = appConfig.getDataSources();

		for (String nextKey : dataSources.keySet()) {

			EnvironmentInitializer envInitializer = new EnvironmentInitializer(
					nextKey);
			EnvironmentBean env = EnvironmentFactory.getEnvironment(nextKey);
			envInitializer.xmlgDir = env.getXmlgWorkDir();
			if (envInitializer.xmlgDir == null
					|| (envInitializer.xmlgDir.trim().length() == 0)) {
				continue;
			}
			envInitializer.initVariables();
			boolean mapperDB = env.isMapperDB();
			if (mapperDB) {
				mapperEnvForRuntime = envInitializer;
			}
			if (serverName != null && serverName.equals("WEBLOGIC")) {

				webServicesXML = new File(serverDocRoot).getParent()
						+ File.separator + "WEB-INF" + File.separator
						+ "config" + File.separator + "xmlg-services.xml";
			} else {
				webServicesXML = serverDocRoot + File.separator + "WEB-INF"
						+ File.separator + "config" + File.separator
						+ "xmlg-services.xml";
			}
			envInitializer.initClasspath(loader);
			envs.put(nextKey, envInitializer);
		}
	}

	/**
	 * Initializes the system config parameters NOT defined in SystemConfig.xml
	 * file
	 *
	 * @param loader
	 */
	private void initVariables() {

		try {

			xmlgDir = xmlgDir + File.separator;
			checkForDir(xmlgDir, "XMLGWorkDir");

			mapsLocation = xmlgDir + "Map" + File.separator;
			createDirs(mapsLocation);

			expressionsDir = xmlgDir + "Expressions" + File.separator;
			createDirs(expressionsDir);
			ruleExpressionsDir = expressionsDir + "Rules" + File.separator;
			createDirs(ruleExpressionsDir);
			transformationsDir = expressionsDir + "Transformations" + File.separator;
			createDirs(transformationsDir);
			translationsDir = expressionsDir + "Translations" + File.separator;
			createDirs(translationsDir);

			cacheDir = xmlgDir + "Cache" + File.separator;
			createDirs(cacheDir);

			srcFunctionsDir = cacheDir + "Classes" + File.separator;
			createDirs(srcFunctionsDir);

			copybookDir = cacheDir + "Copybooks" + File.separator;
			createDirs(copybookDir);

			xsdDir = cacheDir + "Schemas" + File.separator;
			createDirs(xsdDir);

            dataSourcesDir = xmlgDir + "Datasources" + File.separator;
			createDirs(dataSourcesDir);

			schemasDir = dataSourcesDir + "Schemas" + File.separator + "Source" + File.separator;
			createDirs(schemasDir);

            schemaDefDir = dataSourcesDir + "Schemas" + File.separator + "Definition" + File.separator;
            createDirs(schemaDefDir);

            sourceCopybooks = dataSourcesDir + "Copybooks" + File.separator + "Source" + File.separator;
			createDirs(sourceCopybooks);

            copybookDefDir = dataSourcesDir + "Copybooks" + File.separator + "Definition" + File.separator;
            createDirs(copybookDefDir);

			copybookMetaDir = dataSourcesDir + "Copybooks" + File.separator + "Meta-data" + File.separator;
			createDirs(copybookMetaDir);

			uploadDir = xmlgDir + "Upload" + File.separator;
			createDirs(uploadDir);

			remapDir = xmlgDir + "Remap" + File.separator;
			createDirs(remapDir);

			omDir = xmlgDir + "OM" + File.separator;
			createDirs(omDir);
		} catch (Exception e) {
			log.error("", e);
		}
	}

	/**
	 * Creates path directories if not exist.
	 *
	 * @param dirName
	 * @throws Exception
	 */
	protected void createDirs(String dirName) throws Exception {

		File file = new File(dirName);
		if (!(file.exists())) {
			file.mkdirs();
		}
	}

	/**
	 * Creates path directories if not exist or throws an error property points
	 * to a file.
	 *
	 * @param dirName
	 * @param propertyName
	 * @throws Exception
	 */
	protected void checkForDir(String dirName, String propertyName)
			throws Exception {

		File file = new File(dirName);
		if (!(file.exists())) {
			file.mkdirs();
		} else if (!(file.isDirectory())) {
			throw new Exception(propertyName
					+ "/directory value refers to a file not a directory");
		}
	}

	/**
	 * @param loader
	 *            parent class loader to be used for delegation.
	 * @param env
	 *            environment (maps, rules, functions etc.) for this class
	 *            loader.
	 */
	private void initClasspath(ClassLoader loader) {

		try {

			classpath = File.pathSeparator;
			String libDir = null;
			String warExtractloc = null;
			String warLoc = null;

			if (serverName != null && serverName.equals("WEBLOGIC")) {

				warLoc = serverDocRoot.substring(0, serverDocRoot.indexOf("!"));
				log.info(warLoc);

				warExtractloc = new File(serverDocRoot).getParent();
				ZipUtils.extract(warLoc, warExtractloc);

				libDir = warExtractloc + File.separator + "WEB-INF"
						+ File.separator + "lib" + File.separator;
			} else {
				libDir = serverDocRoot + "WEB-INF" + File.separator + "lib"
						+ File.separator;

			}

			URL[] cpEntries = new URL[5];
			cpEntries[0] = new URL("file:" + srcFunctionsDir);
			cpEntries[1] = new URL("file:" + libDir + "lifeCommon.jar");
			cpEntries[2] = new URL("file:" + libDir + "xgCommon.jar");
			cpEntries[3] = new URL("file:" + libDir + "xgDb.jar");
			cpEntries[4] = new URL("file:" + serverDocRoot + "WEB-INF"
					+ File.separator + "classes" + File.separator);

			classpath = classpath + srcFunctionsDir + File.pathSeparator;
			classpath = classpath + libDir + "lifeCommon.jar"
					+ File.pathSeparator;
			classpath = classpath + libDir + "xgCommon.jar"
					+ File.pathSeparator;
			classpath = classpath + libDir + "xgDb.jar" + File.pathSeparator;
			classpath = classpath + serverDocRoot + "WEB-INF" + File.separator
					+ "classes" + File.pathSeparator;

			URLClassLoader weblogicClassLoad = new URLClassLoader(cpEntries,
					this.getClass().getClassLoader());

			log.debug("Classpath :" + classpath);

			boolean isDesigner = (loader == null);
			if (isDesigner) {
				// Specific to Weblogic
				if (serverName != null && serverName.equals("WEBLOGIC")) {

					xgClassLoader = weblogicClassLoad;
				}
				// For Designer
				else {

					xgClassLoader = new URLClassLoader(cpEntries);
				}

			} else {
				if (serverName != null && serverName.equals("WEBLOGIC")) {

					xgClassLoader = weblogicClassLoad;
				} else {
					// For Runtime
					xgClassLoader = new URLClassLoader(cpEntries, loader);
				}
			}
		} catch (Exception e) {
			log.error("Error while initializing the classpath", e);
		}
	}

	public static int getOccursDisplayLimit() {

		ApplicationConfig envMgr = EnvironmentFactory.getApplicationConfig();

		int limit = envMgr.getCopybookOccursLimit();
		// log.debug("Display limit for Copybook Occurs: " + limit);
		return limit;
	}

	public String getSrcFunctionsDir() {
		return srcFunctionsDir;
	}

	public static String getWebServicesXML() {
		return webServicesXML;
	}

	public String getRemapDir() {
		return remapDir;
	}

	public String getMapsLocation() {
		return mapsLocation;
	}

	public String getUploadDir() {
		return uploadDir;
	}

	/**
	 * @return
	 */
	public String getSchemasDir() {
		return schemasDir;
	}

	public String getSourceCopybooksDir() {
		return sourceCopybooks;
	}

	/**
	 * @return the serverDocRoot
	 */
	public static String getServerDocRoot() {
		return serverDocRoot;
	}

	public static void setServerDocRoot(String serverDocRoot2) {
		if (serverDocRoot2.endsWith(File.separator)) {
			serverDocRoot = serverDocRoot2;
		} else {
			serverDocRoot = serverDocRoot2 + File.separator;
		}
		log.info("Server Doc Root: " + serverDocRoot);
	}

	/**
	 * This method should only be used for Runtime.
	 *
	 * @return the mapperDBForRuntime
	 */
	public static EnvironmentInitializer getMapperEnv() {
		return mapperEnvForRuntime;
	}

	/**
	 * @return the xgClassLoader
	 */
	public URLClassLoader getXgClassLoader() {
		return xgClassLoader;
	}

	/**
	 * @return the defaultClasspath
	 */
	public String getClasspath() {
		return classpath;
	}

	/**
	 * @return
	 */
	public String getXsdDir() {
		return xsdDir;
	}

	/**
	 * @return
	 */
	public String getCopybookDir() {
		return copybookDir;
	}

	public String getCopybookMetaDir() {
		return copybookMetaDir;
	}

	/**
	 * @return the envKey
	 */
	public String getEnvKey() {

		return envKey;
	}

	/**
	 * @return Returns the xmlgDir.
	 */
	public String getXmlgDir() {

		return xmlgDir;
	}

	public String getOmDir() {
		return omDir;
	}

	// Added for Weblogic Implementation
	public static String getServerName() {
		return serverName;
	}

	public static void setServerName(String serverInfo2) {
		serverName = serverInfo2;
	}

    public String getDataSourcesDir() {
        return dataSourcesDir;
    }

    public String getCopybookDefDir() {
        return copybookDefDir;
    }

    public String getSchemaDefDir() {
        return schemaDefDir;
    }

	public String getRuleExpressionsDir() {
		return ruleExpressionsDir;
	}

	public String getTransformationsDir() {
		return transformationsDir;
	}

	public String getTranslationsDir() {
		return translationsDir;
	}
}
