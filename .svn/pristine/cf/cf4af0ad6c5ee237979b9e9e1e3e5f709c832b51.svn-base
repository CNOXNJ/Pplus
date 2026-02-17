/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
package com.csc.fsg.life.xg.servlet.remapper;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.tools.xml.XmlWriter;
import com.csc.fsg.life.xg.biz.dao.model.MapListModel;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.DataSource;
import com.csc.fsg.life.xg.dbtable.Expression;
import com.csc.fsg.life.xg.dbtable.MapElement;
import com.csc.fsg.life.xg.dbtable.MapElementSourcePath;
import com.csc.fsg.life.xg.dbtable.Parameter;
import com.csc.fsg.life.xg.dbtable.Primitive;
import com.csc.fsg.life.xg.dbtable.RemapDataSource;
import com.csc.fsg.life.xg.dbtable.RemapUsedPath;
import com.csc.fsg.life.xg.dbtable.RuleFunction;
import com.csc.fsg.life.xg.dbtable.XGMap;
import com.csc.fsg.life.xg.serverutils.FileUtil;
import com.csc.fsg.life.xg.serverutils.FunctionsUtil;
import com.csc.fsg.life.xg.serverutils.MapsUtil;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.servlet.mapper.OpenMapHelper;
import com.csc.fsg.life.xg.treemodels.ITreeModelUserObject;
import com.csc.fsg.life.xg.treemodels.copybook.CopyBook;
import com.csc.fsg.life.xg.treemodels.schema.Schema;

/**
 * This class holds the core remapping methods.
 */
public class RemapHelper {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	// Map to remap.
	private XGMap map;
	// Data source being remapped.
	private String dsType;
	private String ds;
	public static final String MAPPINGS_FILE = "mappings.xml";
	public static final String META_FILE = "meta.dat";
	public static final String USED_PATHS_FILE = "used-paths.xml";
	private final String envKey;


	/**
	 * @param envKey
	 */
	public static final String getRemappingFolder(String envKey, RemapDataSource remapDataSource) {

		String filename = remapDataSource.getIdentifier();
		EnvironmentInitializer env = EnvironmentInitializer.getInstance(envKey);
		String remapDir = env.getRemapDir();
		String remappingFile = remapDir + File.separator + filename;
		return remappingFile;
	}
	
	/**
	 * Finds all paths, in any map used by the specified data source. Returns a
	 * Map of String (the path) -> RemapUsedPath object
	 */
	public static final Map<String, RemapUsedPath> findUsedPaths(String system, String ds, String dsType, String envKey) throws Exception {

		log.info("Finding used paths for: " + system + " - " + ds);

		List<MapListModel> maps = getMapListModels(envKey, system, ds);
		// For each map, find the used paths.
		Map<String, RemapUsedPath> usedPaths = new HashMap<String, RemapUsedPath>();
		int count = 0;
		for (Iterator<MapListModel> itt = maps.iterator(); itt.hasNext(); count++) {
			Object nextObj = itt.next();
			MapListModel nextMap = (MapListModel) nextObj;
			String mapLabel = nextMap.getXglabel();
			String sourceType = nextMap.getType();

			log.info("Processing map[" + count + " of " + maps.size() + "]: " + mapLabel);

			// Open the map to get all the map info from the DB.
			OpenMapHelper helper = new OpenMapHelper(envKey);
			XGMap map = null;
			try {
				List<Object> mapInfo = helper.openMap(mapLabel, true);
				map = (XGMap) mapInfo.get(0);
			} catch (Throwable t) {
				log.error(t.getMessage(), t);
			}
			if (map == null)
				continue;
			RemapHelper remap = new RemapHelper(envKey, map, ds, dsType);

			// If this it is used as a source, get the sources
			if (sourceType.equalsIgnoreCase("S"))
				remap.getSourcePaths(usedPaths);
			else
				remap.getTargetPaths(usedPaths);
		}

		return usedPaths;
	}

	private static final List<MapListModel> getMapListModels(String envKey, String system, String dsName) throws ParserConfigurationException,
			SAXException, IOException {
		MapsUtil utilInstance = MapsUtil.getInstance(envKey);
		List<String> mapLabels = utilInstance.getMapLabels();
		Iterator<String> labelIter = mapLabels.iterator();

		String location = EnvironmentInitializer.getInstance(envKey).getMapsLocation();
		List<MapListModel> list = new ArrayList<MapListModel>();
		while (labelIter.hasNext()) {
			String mapName = (String) labelIter.next();
			XGMap map = XGMap.parse(location, mapName);
			if (map == null) {
				log.error("Error: Unable to build Map from XML [" + mapName+"]");
				continue;
			}
			log.info("Map: " + map.getLabel());
			List<DataSource> sources = map.getSrcDataSources();
			for (Iterator<DataSource> iter = sources.iterator(); iter.hasNext();) {
				DataSource element = iter.next();
				String sys = element.getSystem();
				if (sys == null || sys.trim().length() == 0) {
					sys = "";
				}
				if (sys.equalsIgnoreCase(system) && element.getDataSource().equalsIgnoreCase(dsName)) {
					MapListModel mlm = new MapListModel();
					mlm.setXglabel(mapName);
					mlm.setType("S");
					list.add(mlm);
				}
			}
			List<DataSource> targets = map.getTrgDataSources();
			for (Iterator<DataSource> iter = targets.iterator(); iter.hasNext();) {
				DataSource tgt = iter.next();
				String sys = tgt.getSystem();
				if (sys == null || sys.trim().length() == 0) {
					sys = "";
				}
				if (sys.equalsIgnoreCase(system) && tgt.getDataSource().equalsIgnoreCase(dsName)) {
					MapListModel mlm = new MapListModel();
					mlm.setXglabel(mapName);
					mlm.setType("T");
					list.add(mlm);
				}
			}
		}
		return list;
	}

	/**
	 * Constructor - A remap helper object works on a map.
	 */
	public RemapHelper(String envKey, XGMap map, String ds, String dsType) {
		this.envKey = envKey;
		this.map = map;
		this.ds = ds.toUpperCase();
		this.dsType = dsType.toUpperCase();
	}
	public RemapHelper(String envKey) {
		this.envKey = envKey;
	}

	/**
	 * Collects all the used source paths for this map in the usedPaths map.
	 */
	public final void getSourcePaths(Map<String, RemapUsedPath> usedPaths) {
		log.info("Map source paths:");

		// If there is a virtual root, check that path.
		String vroot = map.getVirtualRoot();
		if ((vroot != null) && (vroot.trim().length() > 0)) {
			// log.info("Vroot: " + vroot);
			addPathUse(usedPaths, vroot, RemapUsedPath.VROOT_OBJECT, map);
		}

		// If there is an error rule, check that.
		RuleFunction errorRule = map.getErrorRule();
		handleExpression(errorRule, usedPaths, RemapUsedPath.ERULE_OBJECT, map);

		Map<String, MapElement> mappings = map.getMapElems();
		Set<Entry<String, MapElement>> mappingSet = mappings.entrySet();
		for (Iterator<Entry<String, MapElement>> itt = mappingSet.iterator(); itt.hasNext();) {
			Entry<String, MapElement> nextEntry = itt.next();
			// String target = (String) nextEntry.getKey();
			MapElement nextMapping = nextEntry.getValue();

			// Source paths can be on the mapping, the primary, in a rule,
			// or in a funciton.

			// log.info("Target: " + target);

			// Check for sources
			List<MapElementSourcePath> sources = nextMapping.getSrcElements();
			if (sources != null) {
				for (Iterator<MapElementSourcePath> sitt = sources.iterator(); sitt.hasNext();) {
					MapElementSourcePath nextSource = sitt.next();

					// If it is a path, then print out the source path.
					if (MapElementSourcePath.PATH.equals(nextSource.getType())) {
						// log.info("Source: " +
						// nextSource.getSourcePath());
						addPathUse(usedPaths, nextSource.getSourcePath(), RemapUsedPath.SOURCE_OBJECT, nextSource);
					}

					// If there is a source rule or function, check for source
					// path.
					RuleFunction f = nextSource.getFunction();
					handleExpression(f, usedPaths, RemapUsedPath.SFUNC_OBJECT, nextSource);
					RuleFunction r = nextSource.getRule();
					handleExpression(r, usedPaths, RemapUsedPath.SRULE_OBJECT, nextSource);
				}
			}

			// If there is a primary print it out.
			String primary = nextMapping.getPrimaryPath();
			if ((primary != null) && (primary.trim().length() > 0)) {
				// log.info("Primary: " + primary);
				addPathUse(usedPaths, primary, RemapUsedPath.PRIMARY_OBJECT, nextMapping);
			}

			// If there is a target rule or function, check for source path.
			RuleFunction f = nextMapping.getFunction();
			handleExpression(f, usedPaths, RemapUsedPath.TFUNC_OBJECT, nextMapping);
			RuleFunction r = nextMapping.getRule();
			handleExpression(r, usedPaths, RemapUsedPath.TRULE_OBJECT, nextMapping);
		}
	}

	/**
	 * This method will examine the expression and add it to the used paths map
	 * for any source/target paths it uses as parameters.
	 */
	private final void handleExpression(RuleFunction rf, Map<String, RemapUsedPath> usedPaths, String type, Object parentObject) {
		// Bail if no rule/function.
		if (rf == null)
			return;

		// Skip default rule/function
		if (rf.isDefault())
			return;

		try {
			Expression e = Expression.parse(rf.getExpression());
			// log.info(e.toXML());
			handleExpression(e, usedPaths, type, parentObject);
		} catch (Exception e) {
			log.error(" ---> " + rf.getExpression(), e);
			// TODO: Add a warning that this rule/funciton could not be
			// processed.
		}
	}

	private final void handleExpression(Expression e, Map<String, RemapUsedPath> usedPaths, String type, Object parentObject) {
		for (Iterator<Parameter> itt = e.getParams().iterator(); itt.hasNext();) {
			Parameter p = itt.next();

			if (p.isExpression()) {
				// Check the expression itself to see if it is a
				// building-block function.
				Expression cmplxFuncExp = (Expression) p.getValue();
				if (cmplxFuncExp.getFuncType() == Constants.TRANSFORMATION) {
					String cfName = cmplxFuncExp.getName();
					try {
						FunctionsUtil fUtil = FunctionsUtil.getInstance(envKey);
						Primitive transformation = fUtil.getTransformation(cfName, true);
						if (transformation != null && transformation.isComplex()) {
							RuleFunction innerRuleFunction = transformation.createRuleFunction();
							handleExpression(innerRuleFunction, usedPaths, type, parentObject);
						}
					} catch (Exception ex) {
						log.error(ex.getMessage(), ex);
					}
				}

				handleExpression((Expression) p.getValue(), usedPaths, type, parentObject);
			} else if (p.isPath()) {
				String path = (String) p.getValue();
				addPathUse(usedPaths, path, type, parentObject);
			} else if (p.isConstant()) {
				String path = (String) p.getValue();
				if (path.indexOf(Constants.TREE_PATH_DELIMTER) != -1) {
					if (path.startsWith("\""))
						path = path.substring(1);
					if (path.endsWith("\""))
						path = path.substring(0, path.length() - 1);
					addPathUse(usedPaths, path, type, parentObject);
				}
			}
		}
	}

	/**
	 * Collects all the used target paths for this map in the usedPaths map.
	 */
	public final void getTargetPaths(Map<String, RemapUsedPath> usedPaths) {
		log.info("Map target paths:");

		Map<String, MapElement> mappings = map.getMapElems();
		Set<Entry<String, MapElement>> mappingSet = mappings.entrySet();
		for (Iterator<Entry<String, MapElement>> itt = mappingSet.iterator(); itt.hasNext();) {
			Entry<String, MapElement> nextEntry = itt.next();
			String target = nextEntry.getKey();

			// TODO: Some of these are group mappings - do we need to
			// differentiate?

			addPathUse(usedPaths, target, RemapUsedPath.TARGET_OBJECT, nextEntry.getValue());
		}
	}

	/**
	 * Add a path use to the map of used paths.
	 * 
	 * @param usedPaths
	 *            The map of paths found to be used so far.
	 * @param path
	 *            The path to add.
	 * @param type
	 *            The type of usage - constants for this defined in
	 *            RemapUsedPath class.
	 * @param o
	 *            The object associated with the path usage. For example if used
	 *            in a mapping then it will be the mapping object, if used in a
	 *            rule then it will be the rule object, etc.
	 */
	private final void addPathUse(Map<String, RemapUsedPath> usedPaths, String path, String type, Object o) {
		// If this path is for this data source then add it, otherwise skip it.
		// Only a single data source for a schema, so don't compare for a
		// schema.
		if (!dsType.equals(Constants.SCHEMA)) {
			String pathUC = path.toUpperCase();
			if (!pathUC.startsWith(ds))
				return;
		}

		// Find the path if already used, otherwise add it.
		RemapUsedPath p = usedPaths.get(path);
		if (p == null) {
			p = new RemapUsedPath(path);
			usedPaths.put(path, p);
		}

		// Add this usage to the path.
		p.addPathUse(map.getLabel(), type, o);
	}

	/**
	 * Creates an remap used path list from an XML string.
	 */
	private static final List<RemapUsedPath> parse(File usedPathsFile) throws SAXException, IOException,
			ParserConfigurationException {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();

		Document doc = builder.parse(usedPathsFile);
		return parse(doc);
	}

	private static final List<RemapUsedPath> parse(Document doc) {
		// The document root is the <remap> element.
		Element root = doc.getDocumentElement();

		// The children are the remapping elmeents.
		List<RemapUsedPath> remappings = new ArrayList<RemapUsedPath>();

		NodeList children = root.getChildNodes();
		for (int i = 0; i < children.getLength(); i++) {
			Node nextChild = children.item(i);
			if (!(nextChild instanceof Element))
				continue;

			Element e = (Element) nextChild;

			// Create a new RemapUsedPath object.
			RemapUsedPath r = new RemapUsedPath(e.getAttribute("path"));
			addMapUsages(r, e);

			// Add this RemapUsedPath object to the list.
			remappings.add(r);
		}

		return remappings;
	}
	/**
	 * Parsing helper method to parse the map usages for a RemapUsedPath object.
	 */
	private static void addMapUsages(RemapUsedPath r, Element e) {
		// For each map child element ...
		NodeList children = e.getChildNodes();
		for (int i = 0; i < children.getLength(); i++) {
			Node nextChild = children.item(i);
			if (!(nextChild instanceof Element))
				continue;

			Element mapE = (Element) nextChild;
			String mapName = mapE.getAttribute("name");

			// For each usage.
			addUsages(r, mapName, mapE);
		}
	}
	/**
	 * Parsing helper method to parse the usages for a RemapUsedPath object.
	 */
	private static void addUsages(RemapUsedPath r, String map, Element mapE) {
		NodeList children = mapE.getChildNodes();
		for (int i = 0; i < children.getLength(); i++) {
			Node nextChild = children.item(i);
			if (!(nextChild instanceof Element))
				continue;

			Element e = (Element) nextChild;

			String type = e.getAttribute("tc");
			r.addPathUse(map, type, null);
		}
	}
	/**
	 * Gets the remapping used-in-map data. Builds it if necessary.
	 * 
	 * @param envKey
	 */
	public final List<RemapUsedPath> getRemappingUsedInMap(RemapDataSource remapDataSource, ITreeModelUserObject source, ITreeModelUserObject target,
			String user) throws Exception {

		// Add existing remappings for this remapping.
		String remappingDir = getRemappingFolder(envKey, remapDataSource);

		// Load the remapping used-in-map data from the file if it exists
		File usedPathsFile = new File(remappingDir, RemapHelper.USED_PATHS_FILE);
		log.info("Used Paths Remapping file: " + usedPathsFile.getAbsolutePath());
		if (usedPathsFile.exists()){
			return parse(usedPathsFile);
		}
		else {
			// Else, the file didn't exist so, build the data.
			log.info("Building used in map data ...");

			String system = null;
			String ds = null;
			String dsType = null;
			if (source instanceof Schema) {
				Schema s = (Schema) source;
				ds = s.getName();
				system = s.getSystem();
				dsType = Constants.SCHEMA;
			} else if (source instanceof CopyBook) {
				CopyBook cb = (CopyBook) source;
				system = cb.getSystem();
				ds = cb.getName();
				dsType = Constants.COPYBOOK;
			} else {
				throw new Exception("Invalid datasource type");
			}
			Map<String, RemapUsedPath> usedPaths = RemapHelper.findUsedPaths(system, ds, dsType, envKey);

			// Build the XML for the used paths.
			Document xml = RemapUsedPath.toXml(new ArrayList<RemapUsedPath>(usedPaths.values()));

			// Write out the file.
			try {
				save(remappingDir, RemapHelper.USED_PATHS_FILE, xml);
			} catch (IOException ioe) {
				// TOOD: Deal with this or just ignore?
				log.error("", ioe);
			}

			return parse(xml);
		}
	}
	/**
	 * Saves XML to a file.
	 */
	private final void save(String directory, String filename, Document xml) throws IOException {
		File destinationDir = new File(directory);
		File destinationFile = new File(directory, filename);
		if (!destinationDir.exists())
			destinationDir.mkdirs();
		XmlWriter writer = new XmlWriter(xml);
		FileUtil.writeFile(destinationFile, writer.outputString(), false);
	}

}
