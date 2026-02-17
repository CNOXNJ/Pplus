/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
package com.csc.fsg.life.xg.servlet.remapper;

import java.io.File;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.Map.Entry;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.common.UserData;
import com.csc.fsg.life.xg.dbtable.DataSource;
import com.csc.fsg.life.xg.dbtable.Function;
import com.csc.fsg.life.xg.dbtable.MapElement;
import com.csc.fsg.life.xg.dbtable.MapElementSourcePath;
import com.csc.fsg.life.xg.dbtable.MapNode;
import com.csc.fsg.life.xg.dbtable.Primitive;
import com.csc.fsg.life.xg.dbtable.RemapDataSource;
import com.csc.fsg.life.xg.dbtable.RemapUsedPath;
import com.csc.fsg.life.xg.dbtable.Rule;
import com.csc.fsg.life.xg.dbtable.RuleFunction;
import com.csc.fsg.life.xg.dbtable.XGMap;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.exportimport.Export;
import com.csc.fsg.life.xg.exportimport.ExportMapSources;
import com.csc.fsg.life.xg.remapper.RemapReportData;
import com.csc.fsg.life.xg.serverutils.FileUtil;
import com.csc.fsg.life.xg.serverutils.FunctionsUtil;
import com.csc.fsg.life.xg.serverutils.RulesUtil;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.servlet.mapper.MapLocker;
import com.csc.fsg.life.xg.servlet.mapper.OpenMapHelper;
import com.csc.fsg.life.xg.treemodels.ITreeModelUserObject;
import com.csc.fsg.life.xg.treemodels.copybook.CopyBook;
import com.csc.fsg.life.xg.treemodels.schema.Schema;

public class RemapApplyHelper {
	
	private static final Log log = LogFactory.getLog(RemapApplyHelper.class);
	private final String envKey;
	private String remappingDir;
	private Map<String,String> remappedPaths;
	private List<String> deletedMappings;
	private HashMap<String, String> mapUsages;
	private UserData userData;
	private HashMap<String, String> remappedPathsWithNoOccurs;
	private String origClassesDir;
	List<String> messages;
	private ArrayList<String> mapsList;
	private ArrayList<String> trfList;
	private ArrayList<String> rfList;
	private HashMap<String, String> old2newFixedPaths;
	private HashSet<String> deletedFixedPaths;
	
	private EnvironmentInitializer envInstance;
	private RemapReportData reportData;

	// DIRECTORIES
	private File bkpMapsDir = null;
	private File bkpClassesDir = null;
	private File bkpTrfExprsDir = null;
	private File bkpRuleExprsDir = null;
	private final RemapDataSource remapDataSource;
	
	public RemapApplyHelper(UserData userData, RemapDataSource remapDataSource) throws Exception {
		this.envKey = userData.getEnvironment();
		this.userData = userData;
		this.remapDataSource = remapDataSource;
		this.remappedPaths = new HashMap<String, String>();
		this.deletedMappings= new ArrayList<String>();
		this.envInstance = EnvironmentInitializer.getInstance(envKey);

		// response
		 messages = new ArrayList<String>();
		 rfList = new ArrayList<String>();
		 trfList = new ArrayList<String>();
		 mapsList = new ArrayList<String>();
		 reportData = RemapReportData.getEmptyInstance();
		 init();
		 
		 reportData.setUserId(userData.getUsername());
		 reportData.setRemapType(remapDataSource.getType());
		 reportData.setSrcIdentifier(remapDataSource.getSourceIdentifier());
		 reportData.setTgtIdentifier(remapDataSource.getTargetIdentifier());
	}

	private void createNecessaryDirs(){
		bkpMapsDir = new File(remappingDir + File.separator + "Map");
		if (!bkpMapsDir.exists())
			bkpMapsDir.mkdirs();
		bkpTrfExprsDir = new File(remappingDir+File.separator+"Expressions"+File.separator+"Transformations");
		if( !bkpTrfExprsDir.exists())
			bkpTrfExprsDir.mkdirs();
		bkpRuleExprsDir = new File(remappingDir+File.separator+"Expressions"+File.separator+"Rules");
		if( !bkpRuleExprsDir.exists())
			bkpRuleExprsDir.mkdirs();
		bkpClassesDir = new File(remappingDir+File.separator+"Cache"+File.separator+"Classes");
		if( !bkpClassesDir.exists())
			bkpClassesDir.mkdirs();
	}
	public List<Object> processRemap(ITreeModelUserObject source,	ITreeModelUserObject target) {

		List<Object> response = new ArrayList<Object>();
		try {
			HashMap<String, RuleFunction> ruleFuncs = new HashMap<String, RuleFunction>();
			// PROCESS EACH EFFECTED MAP
			MapLocker mapLocker = MapLocker.getInstance();
			for (String mapName : mapUsages.keySet()) {
				try {
					boolean lockProblem = checkMapLock(mapName);
					if (lockProblem)
						continue;
					mapsList.add(mapName);

					// BACK UP MAP
					String origMapsLocation = envInstance.getMapsLocation();
					FileUtil.copy(new File(origMapsLocation, mapName + ".xml"), new File(bkpMapsDir, mapName + ".xml"));

					OpenMapHelper helper = new OpenMapHelper(envKey);
					List<Object> mapInfo = helper.openMap(mapName, userData, true);

					XGMap map = (XGMap) mapInfo.get(0);
					map.setLastChangeTime(new Timestamp(System.currentTimeMillis()));
					map.setLastChangeUser(userData.getUsername());

					applyPathChanges(map, mapUsages.get(mapName), ruleFuncs);
					updateDatasources(map, source, target);

					map.saveAsXML(origMapsLocation);
				} catch (Throwable th) {
					messages.add(mapName + " was not processed successfully: " + th.getMessage());
				}
				finally {
					mapLocker.releaseLock(envKey + mapName);
				}
			}
			// HANDLE RULES, FUNCTIONS, TRANSFORMATIONS
			Map<String, RuleFunction> allInnerfuncs = updateExpressions(ruleFuncs);
			if (!allInnerfuncs.isEmpty())
				handleInnerfunctions(allInnerfuncs);
			backupDataSource(source, target);
			RemapListHelper listHelper = new RemapListHelper(envKey);
			listHelper.updateRemapDataSource(remapDataSource.getIdentifier(),this.userData.getUsername(),RemapDataSource.STATUS_EXECUTED );
			response.add(messages);
			response.add(mapsList);
			response.add(rfList);
			response.add(trfList);
			
			RemapReportHelper reportHelper = new RemapReportHelper(reportData);
			StringBuffer report = reportHelper.getApplyReport();
			response.add(report);
			
			
		} catch (Exception ioe) {
			log.error("", ioe);
			response.add(messages);
			messages.add(ioe.getMessage());
		}

		return response;
	}

	private void backupDataSource(ITreeModelUserObject source, ITreeModelUserObject target) {
		String trgSystem = target.getSystem();
		if (!trgSystem.equals(Constants.REMAPPER_SYSTEM))
			return;
		
		boolean isCopybook = source instanceof CopyBook;
		String dsDir = remappingDir + File.separator + "DataSources" + File.separator;
		String srcSystem = source.getSystem();
		String dsName = source.getName();
		if (isCopybook)
			handleCopybookSource(srcSystem, dsName, dsDir);
		else
			handleSchemas(srcSystem, dsName, dsDir);
	}

	private void handleSchemas(String srcSystem, String dsName, String dsDir) {

		String srcSysDir = File.separator + "Source" + File.separator + srcSystem;
		String dsFileName = dsName + Constants.SCHEMA_EXTN;
		
		String origDSLocation = envInstance.getSchemasDir() + srcSystem;
		String newDSLocation = envInstance.getSchemasDir() + Constants.REMAPPER_SYSTEM;

		String backupDir = dsDir + "Schemas" + srcSysDir;

		// ORIGINAL TO BACKUP
		backupDependentSchemas(dsFileName, origDSLocation, backupDir, true);
		// NEW TO ORIGINAL
		backupDependentSchemas(dsFileName, newDSLocation, origDSLocation, false);

		// BACKUP ORIGINAL
		backupFile(dsFileName, origDSLocation, backupDir);
		// MOVE NEW TO CURRENT
		copyFile(dsFileName, newDSLocation, origDSLocation);
	}

	private void handleCopybookSource(String srcSystem, String dsName, String dsDir) {

			// ORIGINAL
		String origMetaLocation = envInstance.getCopybookMetaDir() + srcSystem;
			// NEW
		String newMetaLocation = envInstance.getCopybookMetaDir() + Constants.REMAPPER_SYSTEM;

		String metaDir = File.separator + "Meta-data" + File.separator + srcSystem;
		String backupMetaDir = dsDir + "Copybooks" + metaDir;
		backupFile(dsName + Constants.COPYBOOK_META_EXTN, origMetaLocation, backupMetaDir);
		copyFile(dsName + Constants.COPYBOOK_META_EXTN, newMetaLocation, origMetaLocation);
		
		String srcSysDir = File.separator + "Source" + File.separator + srcSystem;
		String backupDir = dsDir + "Copybooks" + srcSysDir;

		String dsFileName = dsName + Constants.COPYBOOK_EXTN;
		String origDSLocation = envInstance.getSourceCopybooksDir() + srcSystem;
		String newDSLocation = envInstance.getSourceCopybooksDir() + Constants.REMAPPER_SYSTEM;

		// ORIGINAL TO BACKUP
		backupDependentCopybooks(dsFileName, origDSLocation, backupDir, origMetaLocation, backupMetaDir, true);
		// NEW TO ORIGINAL
		backupDependentCopybooks(dsFileName, newDSLocation, origDSLocation, newMetaLocation, origMetaLocation, false);

		// BACKUP ORIGINAL
		backupFile(dsFileName, origDSLocation, backupDir);
		// MOVE NEW TO CURRENT
		copyFile(dsFileName, newDSLocation, origDSLocation);
	}

	private void backupDependentSchemas(String schemaFileName, String fromDir, String toDir, boolean move) {
		Element element;
		try {
			element = Export.parseInput(new File(fromDir, schemaFileName));
			NodeList dataSources = element.getElementsByTagName(ExportMapSources.ELM_XSD_INCLUDE);
			int length = dataSources.getLength();
			for (int i = 0; i < length; i++) {
				Element e = (Element) dataSources.item(i);
				String depSchemaName = e.getAttribute(ExportMapSources.ATTR_SCHEMA_LOCATION);
				if (move)
					backupFile(depSchemaName, fromDir, toDir);
				else
					copyFile(depSchemaName, fromDir, toDir);
				backupDependentSchemas(depSchemaName, fromDir, toDir, move);
			}
		} catch (XGException e1) {
			log.error(e1.getMessage(), e1);
		}
	}
	private void backupDependentCopybooks(String cpyName, String fromDir, String toDir, String fromMetaDir,
			String toMetaDir, boolean move) {
		try {
			File cpyFile = new File(fromDir, cpyName);
			List<File> srcPaths = new ArrayList<File>();
			List<String> includedCopybooks = new ArrayList<String>();
			CopybookFileHelper helper = new CopybookFileHelper(cpyFile, srcPaths, includedCopybooks);
			helper.collectCopybooksFromCOPYStmts();
			for (String cpy : includedCopybooks) {
				if (move) {
					backupFile(cpy + Constants.COPYBOOK_EXTN, fromDir, toDir);
					backupFile(cpy + Constants.COPYBOOK_META_EXTN, fromMetaDir, toMetaDir);
				} else {
					copyFile(cpy + Constants.COPYBOOK_EXTN, fromDir, toDir);
					copyFile(cpy + Constants.COPYBOOK_META_EXTN, fromMetaDir, toMetaDir);
				}
			}
			
		} catch (Throwable e) {
			log.error(e.getMessage(), e);
		}
	}
	private void backupFile(String dsName, String fromLocation, String toLocation) {
		// MOVE FILE(s) TO BACKUP
		try {
			FileUtil.moveTo(new File(fromLocation, dsName), toLocation);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
		}
	}

	private void copyFile(String dsName, String fromLocation, String toLocation) {
		// MOVE FILE(s) TO BACKUP
		try {
			FileUtil.copyTo(new File(fromLocation, dsName), toLocation);
		} catch (Exception ex) {
			log.error(ex.getMessage(), ex);
		}
	}

	private boolean checkMapLock(String mapName) {
		MapLocker mapLocker = MapLocker.getInstance();
		String lockName = mapLocker.getLock(envKey + mapName);
		if (lockName != null) {
			String notApplied = ". Remapping was not applied on this map.";
			if (lockName.equalsIgnoreCase(userData.getUsername())) {
				messages.add("You have a lock on " + mapName + notApplied);
			} else {
				messages.add(lockName + " has a lock on " + mapName + notApplied);
			}
			return true;
		}
		return false;
	}

	private void init()	throws Exception {
		remappingDir = RemapHelper.getRemappingFolder(envKey, remapDataSource);
		log.info("Remapping file: " + remappingDir);

		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder documentBuilder = dbf.newDocumentBuilder();
		File remappingsFile = new File(remappingDir, RemapHelper.MAPPINGS_FILE);

		if (remappingsFile.exists()) {
			Document remappings = documentBuilder.parse(remappingsFile);

			NodeList remappingNodes = remappings.getElementsByTagName("remapping");
			for (int i = 0; i < remappingNodes.getLength(); i++) {
				Element remapNode = (Element) remappingNodes.item(i);
				if (remapNode.getAttribute("remove").equals("true")) {
					deletedMappings.add(remapNode.getAttribute("source"));
				} else {
					String oldPath = remapNode.getAttribute("source");
					String newPath = remapNode.getAttribute("target");

					remappedPaths.put(oldPath, newPath);
				}
			}
		}
		initRemappedPathsWithNoOccurs();
		mapUsages = new HashMap<String, String>();
		Document usedPaths = documentBuilder.parse(new File(remappingDir,RemapHelper.USED_PATHS_FILE));
		NodeList mapNodes = usedPaths.getElementsByTagName("map");
		for (int i = 0; i < mapNodes.getLength(); i++) {
			Element mapNode = (Element) mapNodes.item(i);
			String mapName = mapNode.getAttribute("name");
			if( !mapUsages.containsKey(mapName)){
				NodeList usageNodes = mapNode.getElementsByTagName("usage");
				if( usageNodes.getLength() > 0){
					Element usageNode = (Element) usageNodes.item(0);
					String usageType = usageNode.getAttribute("tc");
					mapUsages.put(mapName,usageType);
				}
			}				
		}
		
		// CREATE A NEW HASH OF REMAPPINGS WITH NO OCCURANCES
		old2newFixedPaths = new HashMap<String, String>();
		for (String old : remappedPaths.keySet()) {
			String key = MapElement.fixupPath(old, true);
			String value = MapElement.fixupPath(remappedPaths.get(old), true);
			old2newFixedPaths.put(key, value);
		}

		// CREATE A NEW SET OF DELETED MAPPINGS WITH NO OCCURANCES
		deletedFixedPaths = new HashSet<String>();
		for (String old : deletedMappings) {
			String value = MapElement.fixupPath(old, true);
			deletedFixedPaths.add(value);
		}
		
		// classes folder
		origClassesDir = envInstance.getSrcFunctionsDir();
		// CREATE NECESSARY FOLDERS
		createNecessaryDirs();
	}

	private Map<String, RuleFunction> updateExpressions(HashMap<String, RuleFunction> ruleFuncs) {
		List<String> uniqueList = new ArrayList<String>();

		// BACK UP EXPRESSIONS
		String origExprsLocation = envInstance.getRuleExpressionsDir();
		Map<String, RuleFunction> allInnerFunctions = new HashMap<String, RuleFunction>();

		try {
			for (RuleFunction rf : ruleFuncs.values()) {
				String rfName = rf.getName();
				if (uniqueList.contains(rfName))
					continue;
				uniqueList.add(rfName);
				boolean updated = handleRuleFunction(rf);
			    if( updated){
			    	rfList.add(rfName);
			    	saveExpression(rf, origExprsLocation, bkpRuleExprsDir, true);
			    }

				// COLLECT INNER FUNCTIONS
				Map<String, RuleFunction> innerFunctions = rf.getInnerFunctions();
				allInnerFunctions.putAll(innerFunctions);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return allInnerFunctions;
	}

	private boolean handleRuleFunction(RuleFunction rf){
		List<String> usedPaths = reverseSortPaths(rf.getUsedPaths());
		
		boolean exprUpdated = false;
		String expression = rf.getExpression();
		HashMap<String, String> toRestorePaths = new HashMap<String, String>();
		for (int index = 0; index < usedPaths.size(); index++) {
			String path = usedPaths.get(index);
			String oldPath = MapElement.fixupPath(path, true);
			if( remappedPathsWithNoOccurs.containsKey(oldPath) ){
				String newPath = remappedPathsWithNoOccurs.get(oldPath);
				expression = expression.replace(path, newPath);
				exprUpdated = true;
				reportData.addRuleFunctionChange(rf.getName(),oldPath, newPath);
			}
			else{
				// BACKUP UNMODIFIED PATHS
				String key = "NO_CHANGE_"+index;
				expression = expression.replace(path, key);
				toRestorePaths.put(key, path);
			}
		}
		if(exprUpdated){
			// RESTORE ORIGINAL PATHS
			for (Entry<String, String> entry : toRestorePaths.entrySet()) {
				expression = expression.replace(entry.getKey(), entry.getValue());
			}
			rf.setExpression(expression);
		}
		return exprUpdated;
	}
	
	
	private List<String> reverseSortPaths(Set<String> usedPaths) {
		
		Set<String> sortedUsedPaths = new TreeSet<String>(usedPaths);
		Map<String, String> pathsWithNoOccurs = new HashMap<String,String>();
		for (String old : sortedUsedPaths) {
			String value = MapElement.fixupPath(old, true);
			pathsWithNoOccurs.put(value, old);
		}
		Set<String> sortedList = new TreeSet<String>(pathsWithNoOccurs.keySet());
		List<String> pathsList = new ArrayList<String>();
		pathsList.addAll(sortedList);
		Collections.reverse(pathsList);
		List<String> origPathsInReverse = new ArrayList<String>();
		for (String path : pathsList) {
			String origPath = pathsWithNoOccurs.get(path);
			origPathsInReverse.add(origPath);
		}
		return origPathsInReverse;
	}
	
	private void handleInnerfunctions(Map<String, RuleFunction> innerFunctions) {
		
		List<String> uniqueList = new ArrayList<String>();
		// BACK UP EXPRESSIONS
		String origExprsLocation = envInstance.getTransformationsDir();

		try {
			for (RuleFunction rf : innerFunctions.values()) {
				String rfName = rf.getHandlerClassName();
				if (uniqueList.contains(rfName))
					continue;
				uniqueList.add(rfName);

				boolean exprUpdated = handleRuleFunction(rf);
				if (exprUpdated) {
					trfList.add(rfName);
					saveExpression(rf, origExprsLocation, bkpTrfExprsDir, false);
				}

				// PROCESS INNER TRANSFORMATIONS
				Map<String, RuleFunction> moreInnerFunctions = rf.getInnerFunctions();
				if (!moreInnerFunctions.isEmpty())
					handleInnerfunctions(moreInnerFunctions);
			}
		} catch (Exception ex) {
			log.error(ex.getMessage(), ex);
		}
		
		
	}

	private void saveExpression(RuleFunction ruleFunc, String origDir, File bkpDir, boolean rule) throws Exception {

		String rfName = ruleFunc.getHandlerClassName();
		String extn = rule ? ".xml" : Constants.TRANSF_EXTN;
		
		// BACKUP EXPRESSION
		FileUtil.copy(new File(origDir,rfName+extn), new File(bkpDir,rfName+extn));
		
		// SAVE
		if( rule ) RulesUtil.getInstance(envKey).saveRuleExpression(ruleFunc);
		else FunctionsUtil.getInstance(envKey).saveTransformationExpression(Primitive.createPrimitive(ruleFunc));

		// MOVE CLASS FILE TO BACKUP
		try {
			FileUtil.moveTo(new File(origClassesDir,rfName+".class"), bkpClassesDir );				
		} catch (Exception ex) {
			log.error(ex.getMessage(), ex);
		}		
	}

	private Map<String, String> initRemappedPathsWithNoOccurs() {
		remappedPathsWithNoOccurs = new HashMap<String, String>();
		for (String old : remappedPaths.keySet()) {
			String key = MapElement.fixupPath(old, true);
			String value = MapElement.fixupPath(remappedPaths.get(old), true);
			remappedPathsWithNoOccurs.put(key, value);
		}
		return remappedPathsWithNoOccurs;
	}

	private void updateDatasources(XGMap map, ITreeModelUserObject source,
			ITreeModelUserObject target) {

		List<DataSource> srcDataSources = map.getSrcDataSources();
		List<DataSource> trgDataSources = map.getTrgDataSources();
		List<DataSource> allSources = new ArrayList<DataSource>();
		allSources.addAll(trgDataSources);
		allSources.addAll(srcDataSources);
		
		for (DataSource dataSource : allSources) {
			if( dataSource.getIdentifier().equals(source.getIdentifier())){
				dataSource.setDataSource(target.getName());
				
				if( target.getSystem().equals(Constants.REMAPPER_SYSTEM) ){
					dataSource.setSystem(source.getSystem());
					// DELETE CACHED OBJECT
					String key = source.getName() + "-" + source.getSystem();
					File cbCacheDir = new File(envInstance.getCopybookDir() + source.getSystem());
					if( cbCacheDir.exists() ){
						File cbCacheFile = new File(cbCacheDir, key);
						if( cbCacheFile.exists() )cbCacheFile.delete();
					}
				}
				else dataSource.setSystem(target.getSystem());
				dataSource.setIdentifier(dataSource.getIdentifier());
				dataSource.setLabel(dataSource.getIdentifier());
				//DEFAULTS
				dataSource.setType(DataSource.COPYBOOK);
				dataSource.setSchemaRoot("");
				dataSource.setAliasPath("");
				// OVERRIDE
				if( target instanceof Schema ){
					Schema s = (Schema)target;
					dataSource.setType(DataSource.XML_DOC);
					dataSource.setSchemaRoot(s.getRoot());
					dataSource.setAliasPath("");
				}
			}
		}
	}

	private void applyPathChanges(XGMap map, String dsType, HashMap<String, RuleFunction> ruleFuncs) {
		
		if( dsType.equals(RemapUsedPath.TARGET_OBJECT) ){
			Map<String, MapElement> mapElems = map.getMapElems();
			List<String> tgtElemsToDelete = new ArrayList<String>();
			for (String tgtPath : mapElems.keySet()) {
				boolean delete = updateTargetElement(map,mapElems, tgtPath);
				if (delete)
					tgtElemsToDelete.add(tgtPath);
			}
			for (String tP : tgtElemsToDelete) {
				mapElems.remove(tP);
			}
		}
		else{
			// UPDATE SOURCES, RULES, FUNCTIONS, PRIMARIES, VROOTS
			
			updateVirtualRoot(map);
			
			Map<String, MapElement> mapElems = map.getMapElems();
			List<String> tgtElemsToDelete = new ArrayList<String>();
			for (Entry<String, MapElement> entry : mapElems.entrySet()) {
				
				//}
				//for (String tgtPath : mapElems.keySet()) {
				//MapElement tgtElement = mapElems.get(tgtPath);
				MapElement tgtElement = entry.getValue();
				
				List<MapElementSourcePath> srcElements = tgtElement.getSrcElements();
				List<MapElementSourcePath> srcElemsToDelete = new ArrayList<MapElementSourcePath>();
				for (MapElementSourcePath srcElement : srcElements) {
					
					boolean delete = updateSourceElement(map, tgtElement, srcElement);
					if (!delete) {
						// COLLECT RULES & FUNCTIONS ON SOURCE
						storeRulesFunctions(ruleFuncs, srcElement);
					}
					else
						srcElemsToDelete.add(srcElement);
				}
				tgtElement.getSrcElements().removeAll(srcElemsToDelete);
				if (tgtElement.getSrcElements().isEmpty()) {
					tgtElemsToDelete.add(entry.getKey());
				} else {
					updatePrimary(map, tgtElement);
					// COLLECT RULES & FUNCTIONS ON TARGET
					storeRulesFunctions(ruleFuncs, tgtElement);
				}
			}
			for (String tP : tgtElemsToDelete) {
				mapElems.remove(tP);
			}
		}
	}

	private boolean updateSourceElement(XGMap map, MapElement tgtElement,
			MapElementSourcePath srcElement) {
		// REPLACE SOURCE PATHS WITH THE NEW ONES
		String srcPath = srcElement.getSourcePath();
		if (remappedPaths.containsKey(srcPath)) {
			String newPath = remappedPaths.get(srcPath);
			srcElement.setSourcePath(newPath);
			reportData.addMapChange(map.getLabel(), srcPath, newPath);
		} else if (deletedMappings.contains(srcPath)){
			reportData.addMapChange(map.getLabel(), srcPath, "DELETED SOURCE MAPPING");
			return true;
		}
		return false;
	}

	private boolean updateTargetElement(XGMap map, Map<String, MapElement> mapElems,
			String tgtPath) {
		// REPLACE TARGET PATHS WITH THE NEW ONES
		MapElement tgtElement = mapElems.get(tgtPath);
		if (remappedPaths.containsKey(tgtPath)) {
			String newPath = remappedPaths.get(tgtPath);
			tgtElement.setTargetPath(newPath);
			
			reportData.addMapChange(map.getLabel(),tgtPath, newPath);
			
		} else if (deletedMappings.contains(tgtPath)){
			reportData.addMapChange(map.getLabel(), tgtPath, "DELETED MAPPING");
			return true;
		}
		return false;
	}

	private void storeRulesFunctions(HashMap<String, RuleFunction> ruleFuncs,
			MapNode mapNode) {
		Function tgtFunction = mapNode.getFunction();
		if( tgtFunction != null ){
			ruleFuncs.put(tgtFunction.getName(), tgtFunction);
		}
		Rule tgtRule = mapNode.getRule();
		if( !tgtRule.isDefault())
			ruleFuncs.put(tgtRule.getName(), tgtRule);
	}

	private void updateVirtualRoot(XGMap map) {
		// UPDATE VIRTUAL ROOT
		String virtualRoot = map.getVirtualRoot();
		if( remappedPaths.containsKey(virtualRoot) ){
			String newVRoot = remappedPaths.get(virtualRoot);
			map.setVirtualRoot(newVRoot);
			reportData.addMapChange(map.getLabel(), virtualRoot, newVRoot);
		}
		else if (deletedMappings.contains(virtualRoot)) {
			map.setVirtualRoot("");
			reportData.addMapChange(map.getLabel(), virtualRoot, "DELETED VIRTUAL ROOT");
		}
	}

	private void updatePrimary(XGMap map, MapElement tgtElement) {
		// PRIMARY
		String cPrimary =  tgtElement.getPrimaryPath();
		cPrimary = MapElement.fixupPath(cPrimary, true);
		if( old2newFixedPaths.containsKey(cPrimary) ){
			String nPrimary = old2newFixedPaths.get(cPrimary);
			tgtElement.setPrimaryPath(nPrimary);
			reportData.addMapChange(map.getLabel(), cPrimary, nPrimary);
		}
		else if (deletedFixedPaths.contains(cPrimary)) {
			tgtElement.setPrimaryPath("");
			reportData.addMapChange(map.getLabel(), cPrimary, "DELETED PRIMARY");
		}
	}
}
