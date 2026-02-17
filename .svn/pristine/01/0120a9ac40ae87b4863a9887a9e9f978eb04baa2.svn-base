package com.csc.fsg.life.xg.managers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.IModelManager;
import com.csc.fsg.life.xg.controller.SchemaController;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.schema.parser.SchemaParser;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.treemodels.schema.Schema;
import com.csc.fsg.life.xg.treemodels.schema.SchemaTreeModel;
import com.csc.fsg.life.xg.treenodes.schema.RootTypeNode;
import com.csc.fsg.life.xg.treenodes.schema.ValueMutableTreeNode;

public final class SchemaModelManager implements IModelManager {

	private static final Log log = LogFactory.getLog(SchemaModelManager.class);
	private static Map<String, SchemaModelManager> scmManagers = new HashMap<String, SchemaModelManager>();
	private String envKey;
	private Map<String, SchemaTreeModel> schemaModelCache = new HashMap<String, SchemaTreeModel>();

	private SchemaModelManager(String envKey) {
		this.envKey = envKey;
	}

	public static synchronized SchemaModelManager getInstance(String envKey) {

		SchemaModelManager scmManager = scmManagers.get(envKey);
		if (scmManager == null) {
			// This condition should never be executed if properly configured.
			scmManager = new SchemaModelManager(envKey);
			scmManagers.put(envKey, scmManager);
		}
		return scmManager;
	}

	/**
	 * Gets the list of possible root elements for the specified schema.
	 */
	public List<String> getRootList(String schemaFileName, String system)
			throws XGException {

		if ((schemaFileName == null) || (schemaFileName.trim().length() == 0))
			throw new XGException("Invalid XSD file!");

		// Get the cached roots.
		List<String> rootList = ModelRepository.getSchemaRootList(
				schemaFileName, envKey, system);
		if (rootList != null)
			return rootList;

		// It wasn't cached, so build it.
		Schema schema = new Schema();
		schema.setName(schemaFileName);
		schema.setRoot(null);
		schema.setSystem(system);
		serialize(EnvironmentInitializer.getInstance(envKey), schema);

		// Now get it from the disk cache.
		rootList = ModelRepository.getSchemaRootList(schemaFileName, envKey,
				system);
		if (rootList != null)
			return rootList;

		// Not found, so some error, throw an exception
		throw new XGException("Failure to get roots from schema: "
				+ schemaFileName);
	}

	/**
	 * Gets the tree model for the specified schema/root element specified. This
	 * method does not use the memory cache.
	 */
	public Object getModel(Object source) throws Exception {

		return getModel(source, false);
	}

	/**
	 * Gets the tree model for the specified schema/root element. This method
	 * will use the memory cache if the 'useCache' flag is specified as true.
	 */
	public RootTypeNode getModel(Object source, boolean useCache)
			throws XGException {

		long startTime = System.currentTimeMillis();

		Schema schema = (Schema) source;
		EnvironmentInitializer env = EnvironmentInitializer.getInstance(envKey);

		log.info("Attempting to get serialized model (first): " + schema);

		// Try to load the serialized file.
		RootTypeNode root = (RootTypeNode) ModelRepository
				.getSerializedTreeModel(source, useCache, envKey);

		if (root != null) {
			long endTime = System.currentTimeMillis();
			log.info("De-Serialize time: " + (endTime - startTime) / 1000.0);
			return root;
		}

		// It didn't get loaded so serialize it.
		serialize(env, schema);

		// Load it again.
		log.info("Attempting to get serialized model (second).");
		root = (RootTypeNode) ModelRepository.getSerializedTreeModel(source,
				useCache, envKey);

		if (root != null) {
			long endTime = System.currentTimeMillis();
			log.info("De-Serialize time (needed to cache first): "
					+ (endTime - startTime) / 1000.0);
			return root;
		}

		// It didn't load so throw an exception
		throw new XGException("Unknown schema parsing failure.");
	}

	/**
	 * Serializes the schema to the disk cache.
	 */
	private void serialize(EnvironmentInitializer env, Schema schema)
			throws XGException {

		log.info("Serializing model.");
		try {
			SchemaParser spInstance = new SchemaParser();
			spInstance.serialize(env, schema);
		} catch (Exception e) {
			log.error("Failed to build/serialize schema tree", e);
			throw new XGException("Failed to build/serialize schema tree: "
					+ e.getMessage());
		}
	}

	/**
	 * Get all the available schema names in the XMLGateway.
	 */
	public List<String> getNames(String system) throws Exception {

		return (new SchemaController()).getAvailableSchemaNames(envKey);
	}

	public static void main(String args[]) throws Exception {

//		Schema s = new Schema();
//		// TODO - Revisit this to configure according to Spring
//		if (args == null || args.length == 0) {
//			// DEFAULTS
//			s.setName("TXLife2.8.92.xsd");
//			s.setRoot("TXLife");
//			s.setSystem("WMA");
//		}
//		String configLoc = "D:/Murali/Work/Workspaces/wmA/xgWeb/WebContent/WEB-INF/config/";
//		String lifeConfigLoc = "D:/Murali/Work/Workspaces/wmA/lifeCommon/bin/config/";
//		FileSystemXmlApplicationContext appContext = new FileSystemXmlApplicationContext(
//				new String[] { configLoc + "xmlg-config.xml",
//						lifeConfigLoc + "authenticationContext.xml",
//						lifeConfigLoc + "authorizationContext.xml" });
//
//		EnvironmentFactory.setAppContext(appContext);
//		EnvironmentFactory.setApplicationConfig((ApplicationConfig) appContext
//				.getBean("xmlgConfig"));
//		EnvironmentInitializer.init(null);
//
//		SchemaModelManager m = getInstance("WMA");
//
//		try {
//			XGTreeModel model = (XGTreeModel) m.getSchemaTreeModel(s, true);
//			Timer t = new Timer();
//			Map<String, Object> allPaths = model.getAllPaths();
//			t.display();
//			Dumper.dumpHashMap(allPaths);
//			log.info("Model built successfully:" + model);
//		} catch (Exception e) {
//			log.error("", e);
//		}
	}

	/**
	 * @param targetSchema
	 * @param b
	 * @return
	 * @throws Exception
	 */
	public SchemaTreeModel getSchemaTreeModel(Schema targetSchema, boolean b)
			throws Exception {

		SchemaTreeModel schemaModel = null;
		String key = targetSchema.getIdentifier();
		if (schemaModelCache.containsKey(key))
			schemaModel = schemaModelCache.get(key);
		else {
			RootTypeNode rtn = getModel(targetSchema, true);

			ValueMutableTreeNode rootValueNode = rtn.getValueNode(null);
			schemaModel = new SchemaTreeModel(rootValueNode);
			schemaModel.setUserObject(targetSchema);
			schemaModelCache.put(key, schemaModel);
		}
		return schemaModel;
	}
}
