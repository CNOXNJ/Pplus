/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
package com.csc.fsg.life.xg.servlet.mapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.xml.sax.SAXException;

import com.csc.fsg.life.xg.common.UserData;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.DataSource;
import com.csc.fsg.life.xg.dbtable.MapElement;
import com.csc.fsg.life.xg.dbtable.MapElementSourcePath;
import com.csc.fsg.life.xg.dbtable.RuleFunction;
import com.csc.fsg.life.xg.dbtable.XGMap;
import com.csc.fsg.life.xg.managers.CopyBookModelManager;
import com.csc.fsg.life.xg.managers.SchemaModelManager;
import com.csc.fsg.life.xg.serverutils.FileUtil;
import com.csc.fsg.life.xg.serverutils.MapsUtil;
import com.csc.fsg.life.xg.serverutils.RulesUtil;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.treemodels.copybook.CopyBook;
import com.csc.fsg.life.xg.treemodels.schema.Schema;

/**
 * The Class OpenMapHelper.
 */
public class OpenMapHelper {

	private static final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
	private String envKey;

	/**
	 * Instantiates a new open map helper.
	 * 
	 * @param envKey the env key
	 */
	public OpenMapHelper(String envKey) {

		this.envKey = envKey;
	}

	/**
	 * The main method.
	 * 
	 * @param argv the arguments
	 * @throws Exception the exception
	 */
	public static void main(String argv[]) throws Exception {

		ClassLoader loader = OpenMapHelper.class.getClassLoader();
		EnvironmentInitializer.init(loader);

		String evKey = "DB2";
		OpenMapHelper helper = new OpenMapHelper(evKey);
		UserData userData = new UserData(argv[1], evKey, UserData.INQUIRY);
		helper.openMap(argv[0], userData, false);
		// helper.displayDataSources();
		System.exit(1);
	}

	public void displayDataSources() {
		String location = EnvironmentInitializer.getInstance(envKey).getMapsLocation();
		File mapsDir = new File(location);
		File[] maps = mapsDir.listFiles();
		for (int i = 0; i < maps.length; i++) {
			File file = maps[i];
			if (file.isDirectory()) {
				continue;
			}
			try {
				String mapName = file.getName().substring(0, file.getName().indexOf("."));
				XGMap map = XGMap.parse(location, mapName);
				log.info("Map: " + map.getLabel());
				List<DataSource> sources = map.getSrcDataSources();
				// System.out.println("\tSource(s): ");
				for (Iterator<DataSource> iter = sources.iterator(); iter.hasNext();) {
					DataSource element = iter.next();
					String sys = element.getSystem();
					if (sys != null && sys.trim().length() != 0) {
						sys = "-" + sys;
					} else {
						sys = "";
					}
					log.info(element.getDataSource() + sys);
				}
				// log.info("Target(s): ");
				List<DataSource> targets = map.getTrgDataSources();
				for (Iterator<DataSource> iter = targets.iterator(); iter.hasNext();) {
					DataSource tgt = iter.next();
					String sys = tgt.getSystem();
					if (sys != null && sys.trim().length() != 0) {
						sys = "-" + sys;
					} else {
						sys = "";
					}
					log.info(tgt.getDataSource() + sys);
				}
			} catch (Exception e) {
				log.error("Exception in displaying Data Sources", e);
			}
		}
	}

	/**
	 * Open map.
	 * 
	 * @param mapName the map name
	 * @param excludeTreeModels the map only
	 * @return the list map information
	 * @throws Exception the exception
	 */
	public List<Object> openMap(String mapName, boolean excludeTreeModels)
			throws Exception {
		return openMap(mapName, null, excludeTreeModels);
	}

	/**
	 * Open map.
	 * 
	 * @param mapName the map name
	 * @param userData the user name
	 * @param excludeTreeModels the map only
	 * @return the list map information
	 * @throws Exception the exception
	 */
	public List<Object> openMap(String mapName, UserData userData, boolean excludeTreeModels)
		throws Exception {

		List<Object> list = new ArrayList<Object>();
		long startTime = 0;

		// Set it here b/c in real application connections are pooled.
		startTime = System.currentTimeMillis();

		XGMap map = getMapInfo(mapName);
		list.add(map);

		if (!excludeTreeModels) {
			List<Object> sourcesList = addModels(map, true);
			List<Object> targetList = addModels(map, false);
			list.add(sourcesList);
			list.add(targetList);
		}

		// Locking checks
		if (userData == null) {
			map.setLockStatus(XGMap.RO_LOCK);
			map.setLockUser("NoUser");
		} else {
			
			if(userData.hasUpdateAuth()){
				MapLocker mapLocker = MapLocker.getInstance();
				String lockName = mapLocker.getLock(envKey + map.getLabel());

				if (lockName != null) {
					map.setLockUser(lockName);
					if (lockName.startsWith("Global lock by ")) {
						map.setLockStatus(XGMap.RO_GLOBAL_LOCK);
						map.setLockUser(lockName.substring(15));
					} else if (lockName.equalsIgnoreCase(userData.getUsername())) {
						map.setLockStatus(XGMap.RW_LOCK);
					} else {
						map.setLockStatus(XGMap.RO_LOCK);
					}
				} else {
					mapLocker.setLock(envKey + map.getLabel(), userData.getUsername());
					map.setLockStatus(XGMap.RW_LOCK);
				}
			} else {
				map.setLockStatus(XGMap.RO_LOCK);
			}
		}

		long endTime = System.currentTimeMillis();
		log.info("OpenMap: " + (endTime - startTime) / 1000.0);

		return list;
	}

	private List<Object> addModels(XGMap map, boolean source) throws Exception {
		List<DataSource> list = null;

		if (source) {
			list = map.getSrcDataSources();
		} else {
			list = map.getTrgDataSources();
		}

		List<Object> treeList = new ArrayList<Object>();
		for (int i = 0; i < list.size(); i++) {
			DataSource src = list.get(i);
			Object model = getTreeModel(map, src);

			if (src.getType().equals(DataSource.XML_DOC)) {
				Schema s = new Schema();
				s.setName(src.getDataSource());
				s.setRoot(src.getSchemaRoot());
				s.setSystem(src.getSystem());
				treeList.add(s);
			}
			treeList.add(model);
		}
		return treeList;
	}

	/**
	 * Attempts to get the specified map from an XML file, returns null on
	 * failture.
	 * 
	 * @param mapName the map name
	 * @return the map info
	 * @throws ParserConfigurationException the parser configuration exception
	 * @throws IOException Signals that an I/O exception has occurred.
	 * @throws SAXException the SAX exception
	 * @throws MissingMapException the missing map exception
	 * @throws MissingExpressionException the missing expression exception
	 */
	private XGMap getMapInfo(String mapName) throws SAXException, IOException,
			ParserConfigurationException, MissingMapException,
			MissingExpressionException {

		log.info("Opening map " + mapName + " from XML.");

		MapsUtil mapsUtil = MapsUtil.getInstance(envKey);
		XGMap map = mapsUtil.getMap(mapName);
		
		// Find all rules/functions in the map
		ExpressionCollector collector = new ExpressionCollector();
		collector.visit(map);

		// Fetch all rules/functions from the DB.
		if (collector.expressions.size() > 0) {
			RulesUtil utilInstance = RulesUtil.getInstance(envKey);
			List<RuleFunction> exprModels = utilInstance.getRuleFunctions(new ArrayList<String>(
					collector.expressions));

			// Apply expression from DB to all rules/functions
			ExpressionApply apply = new ExpressionApply(exprModels,envKey);
			apply.visit(map);
		}
		return map;
	}

	/**
	 * Visits all functions/rules in the map.
	 */
	static public abstract class MapExpressionVisitor {

		/**
		 * Visit expression.
		 * 
		 * @param e the e
		 * @throws MissingExpressionException the missing expression exception
		 */
		abstract public void visitExpression(RuleFunction e)
				throws MissingExpressionException;

		/**
		 * Visit.
		 * 
		 * @param map the map
		 * @throws MissingExpressionException the missing expression exception
		 */
		public void visit(XGMap map) throws MissingExpressionException {
			visitExpression(map.getErrorRule());

			for (Iterator<MapElement> itt = map.getMapElems().values().iterator(); itt.hasNext();) {
				MapElement nextE = itt.next();
				visitExpression(nextE.getRule());
				visitExpression(nextE.getFunction());

				for (Iterator<MapElementSourcePath> sourceItt = nextE.getSrcElements().iterator(); sourceItt.hasNext();) {
					MapElementSourcePath nextES = sourceItt.next();
					visitExpression(nextES.getRule());
					visitExpression(nextES.getFunction());
				}
			}
		}
	}

	/**
	 * Builds a set of all rule/function names used by this map.
	 */
	static public class ExpressionCollector extends MapExpressionVisitor {

		/** The expressions. */
		public Set<String> expressions = new HashSet<String>();

		/*
		 * (non-Javadoc)
		 * 
		 * @see com.csc.fsg.life.xg.servlet.mapper.OpenMapHelper.MapExpressionVisitor#visitExpression(com.csc.fsg.life.xg.dbtable.RuleFunction)
		 */
		public void visitExpression(RuleFunction e) {
			if (e != null && (!e.isDefault())) {
				expressions.add(e.getName());
			}
		}
	}

	/**
	 * Apply expression data from the DB to the XGMap data structure.
	 */
	static public class ExpressionApply extends MapExpressionVisitor {

		/** The expressions. */
		public Map<String, RuleFunction> expressions = new HashMap<String, RuleFunction>();
		private final String eKey;

		/**
		 * Instantiates a new expression apply.
		 * 
		 * @param exprModels the expr models
		 * @param envKey 
		 */
		public ExpressionApply(List<RuleFunction> exprModels, String envKey) {
			eKey = envKey;
			for (Iterator<RuleFunction> itt = exprModels.iterator(); itt.hasNext();) {
				RuleFunction model = itt.next();
				expressions.put(model.getHandlerClassName(), model);
			}
		}

		/*
		 * (non-Javadoc)
		 * 
		 * @see com.csc.fsg.life.xg.servlet.mapper.OpenMapHelper.MapExpressionVisitor#visitExpression(com.csc.fsg.life.xg.dbtable.RuleFunction)
		 */
		public void visitExpression(RuleFunction e)
				throws MissingExpressionException {
			if (e != null && (!e.isDefault())) {
				RuleFunction model = expressions.get(e.getName());
				if (model == null) {
					throw new MissingExpressionException(e.getName()
							+ " is missing");
				}
				e.setExpression(model.getExpression());
				e.setHandlerClassName(model.getHandlerClassName());
				ExpressionHelper eHelper = new ExpressionHelper(eKey,e);
				eHelper.initializeUsedPaths();
			}
		}
	}

	private Object getTreeModel(XGMap map, DataSource ds) throws Exception {

		Object tree = null;
		if (ds.getType().equals(DataSource.XML_DOC)) {
			Schema s = new Schema();
			s.setName(ds.getDataSource());
			s.setRoot(ds.getSchemaRoot());
			s.setSystem(ds.getSystem());
			tree = SchemaModelManager.getInstance(envKey).getModel(s);
		} else if (ds.getType().equals(DataSource.COPYBOOK)) {
			CopyBook c = new CopyBook();
			c.setName(ds.getDataSource());
			c.setSystem(ds.getSystem());
			tree = CopyBookModelManager.getInstance(envKey).getModel(c);
		}
		return tree;
	}

	/**
	 * Send map xml only.
	 * 
	 * @param mapName the map name
	 * @param uname the uname
	 * @param b the b
	 * @return the array list
	 */
	public List<String> sendMapXMLOnly(String mapName, String uname, boolean b) {

		String location = EnvironmentInitializer.getInstance(envKey).getMapsLocation();
		List<String> list = new ArrayList<String>();

		try {
			File mapFile = new File(location, mapName + ".xml");
			if (!mapFile.exists()) {
				list.add("Map " + mapName + " not found at " + location);
			}
			String fileAsStr = FileUtil.readFileAsString(mapFile.getAbsolutePath());
			list.add(fileAsStr);
		} catch (Exception e) {
			list.add("Unable to get the Map XML: " + e.getMessage());
		}
		return list;
	}
}
