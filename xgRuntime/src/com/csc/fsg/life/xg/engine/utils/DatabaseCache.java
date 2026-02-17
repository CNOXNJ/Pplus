/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.engine.utils;

import java.io.File;
import java.util.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.engine.GatewayInput;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.serverutils.*;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.servlet.mapper.OpenMapHelper;

/**
 * The Class DatabaseCache.
 */
public final class DatabaseCache {

	private static final Log log = LogFactory.getLog(DatabaseCache.class);
	
	/** Map for map Label (String) -> list of MapSourceRecord objects. */
	private static Map<String, List<MapSourceRecord>> mapSources = new HashMap<String, List<MapSourceRecord>>();

	/** Map for map label (String) -> XGMap map object. */
	private static Map<String, XGMap> mapCache = new HashMap<String, XGMap>();

	/** caches for testing change this one has the Long(s). */
	private static Map<String, Long> mapLastTSCache = new HashMap<String, Long>();
	/** this one has the File(s). */
	private static Map<String, File> mapFileCache = new HashMap<String, File>();
	// private static String location =
	// EnvironmentInitializer.getMapsLocation();

	/** The service rule models. */
	private static Map<String, RuleFunction> serviceRuleModels = new Hashtable<String, RuleFunction>();

	/** The all service rule models. */
	private static List<RuleFunction> allServiceRuleModels = new ArrayList<RuleFunction>();

	/** The selector models. */
	private static Map selectorModels = new Hashtable();

	/** To Cache the rule instances. */
	private static Map<String, IXGRule> ruleObjects = new Hashtable<String, IXGRule>();
	/** To Cache the function instances. */
	private static Map<String, IXGFunction> functionObjects = new Hashtable<String, IXGFunction>();

	//private static Map datasourceCache = new Hashtable();

	/**
	 * The Constructor.
	 */
	private DatabaseCache() {

		super();
	}

	/**
	 * Gets the map source record.
	 * 
	 * @param currentMap the current map
	 * @return the map source record
	 */
	private static MapSourceRecord getMapSourceRecord(XGMap currentMap) {

		MapSourceRecord mapSrcRecord = new MapSourceRecord();
		mapSrcRecord.setMapLabel(currentMap.getLabel());
		// mapSrcRecord.setMapId(currentMap.getId());
		mapSrcRecord.setVirtualRoot(currentMap.getVirtualRoot());
		mapSrcRecord.setErrorRuleName(currentMap.getErrorRule().getHandlerClassName());
		mapSrcRecord.setDescription(currentMap.getDescription());

		return mapSrcRecord;
	}

	/**
	 * Gets the map sources.
	 * 
	 * @param xgeInput the xge input
	 * @return the map sources
	 * @throws Exception the exception
	 */
	public static List<MapSourceRecord> getMapSources(GatewayInput xgeInput)
			throws Exception {

		// Check to see if the map sources are cached.
		String mapLabel = xgeInput.getMapLabel();
		List<MapSourceRecord> collection = mapSources.get(mapLabel);
		if (collection == null) {
			collection = new ArrayList<MapSourceRecord>();
			XGMap currentMap = openMap(mapLabel, xgeInput.getEnvKey());
			List<DataSource> src = currentMap.getSrcDataSources();
			Iterator<DataSource> it = src.iterator();
			int i = 0;
			DataSourceUtil dsUtil = DataSourceUtil.getInstance(xgeInput.getEnvKey());
			while (it.hasNext()) {
				DataSource mapDS = it.next();
				DataSource element = dsUtil.getDatasourceFromCache(mapDS);
				MapSourceRecord mapSrcRecord = getMapSourceRecord(currentMap);
				mapSrcRecord.setDsrcType(element.getType());
				mapSrcRecord.setDsrcLabel(element.getLabel());
				mapSrcRecord.setSrcSystem(element.getSystem());
				mapSrcRecord.setDataSource(element.getDataSource());
				mapSrcRecord.setSchemaRoot(element.getSchemaRoot());
				mapSrcRecord.setAliasPath(element.getAliasPath());

				mapSrcRecord.setDsrcId(element.getIdentifier());

				mapSrcRecord.setMsrcType("S");
				mapSrcRecord.setSequence("" + i);
				mapSrcRecord.setDataSourceObj(element);

				collection.add(mapSrcRecord);
				i++;
			}
			List<DataSource> trg = currentMap.getTrgDataSources();
			it = trg.iterator();
			i = 0;
			while (it.hasNext()) {
				DataSource mapDS = it.next();
				DataSource element = dsUtil.getDatasourceFromCache(mapDS);
				MapSourceRecord mapSrcRecord = getMapSourceRecord(currentMap);
				mapSrcRecord.setDsrcType(element.getType());
				mapSrcRecord.setDsrcLabel(element.getLabel());
				mapSrcRecord.setSrcSystem(element.getSystem());
				mapSrcRecord.setDataSource(element.getDataSource());
				mapSrcRecord.setSchemaRoot(element.getSchemaRoot());
				mapSrcRecord.setAliasPath(element.getAliasPath());

				mapSrcRecord.setDsrcId(element.getIdentifier());

				mapSrcRecord.setMsrcType("D");
				mapSrcRecord.setSequence("" + i);
				mapSrcRecord.setDataSourceObj(element);
				collection.add(mapSrcRecord);
				i++;
			}

			mapSources.put(mapLabel, collection);
		}

		return collection;
	}

	/**
	 * Gets the requested map from the cache or open it if necessary.
	 * 
	 * @param mapLabel the map label
	 * @param envKey the environment key
	 * @return the XG map
	 * @throws XGException the XG exception
	 */
	public static XGMap openMap(String mapLabel, String envKey)
			throws XGException {

		XGMap map = mapCache.get(mapLabel);

		// do the freshness test
		boolean mapStale = false;
		long currentTS = mapLastTSCache.get(mapLabel) != null ? mapLastTSCache.get(mapLabel).longValue()
				: 0;
		long fileTS = 0;
		if (map != null) {
			fileTS = mapFileCache.get(mapLabel).lastModified();
			mapStale = (currentTS < fileTS) ? true : false;
		}

		if (map == null || mapStale) {
			OpenMapHelper helper = new OpenMapHelper(envKey);

			try {
				// for updating mapLastTSCache
				EnvironmentInitializer env = EnvironmentInitializer.getInstance(envKey);
				File mapFile = new File(env.getMapsLocation(), mapLabel
						+ ".xml");

				List<Object> mapInfo = helper.openMap(mapLabel, true);
				map = (XGMap) mapInfo.get(0);

				// Cache the map
				mapCache.put(mapLabel, map);

				if (mapFileCache.get(mapLabel) == null) {
					mapFileCache.put(mapLabel, mapFile);
				}

				// yeah i know: probably less work to just write it rather than
				// test
				mapLastTSCache.put(mapLabel, Long.valueOf(mapFile.lastModified()));
			} catch (Exception e) {
				log.error("Failure to retrieve mappings for map: " + mapLabel, e);
				throw new XGException("Failure to retrieve mappings for map: "
						+ mapLabel);
			}
		}
		return map;
	}

	/**
	 * Checks if is service rule cached.
	 * 
	 * @param ruleLabel the rule label
	 * @return true, if service rule is cached
	 */
	public static boolean isServiceRuleCached(String ruleLabel) {

		return (serviceRuleModels.get(ruleLabel) != null);
	}

	/**
	 * Checks if is selectors cached.
	 * 
	 * @param dataSourceId the data source id
	 * @return true, if selector is cached
	 */
	public static boolean isSelectorsCached(Integer dataSourceId) {

		return (selectorModels.get(dataSourceId) != null);
	}

	/**
	 * Gets the service rule model.
	 * 
	 * @param serviceRule the service rule
	 * @return the service rule model
	 * @throws Exception the exception
	 */
	public static RuleFunction getServiceRuleModel(String serviceRule)
			throws Exception {

		if (!isServiceRuleCached(serviceRule)) {
			initializeServiceRuleModels();
		}
		RuleFunction model = serviceRuleModels.get(serviceRule);
		return model;
	}

	/**
	 * Gets the all service rule models.
	 * 
	 * @return the all service rule models
	 * @throws Exception the exception
	 */
	public static List<RuleFunction> getAllServiceRuleModels() throws Exception {

		if (allServiceRuleModels.isEmpty()) {
			initializeServiceRuleModels();
		}
		return allServiceRuleModels;
	}

	/**
	 * Initializes service rule models.
	 * 
	 * @throws Exception the exception
	 */
	private static void initializeServiceRuleModels() throws Exception {
		RulesUtil utilInstance = RulesUtil.getInstance(EnvironmentInitializer.getMapperEnv().getEnvKey());
		List<RuleFunction> ruleDataModel = utilInstance.getServiceRules();
		Iterator<RuleFunction> iter = ruleDataModel.iterator();
		allServiceRuleModels.clear();
		while (iter.hasNext()) {
			RuleFunction element = iter.next();
			serviceRuleModels.put(element.getHandlerClassName(), element);
			allServiceRuleModels.add(element);
		}
	}

	/**
	 * Returns the list of maps currently cached.
	 * 
	 * @return the map labels from cache
	 */
	public static Set<String> getMapLabelsFromCache() {

		Set<String> list = mapCache.keySet();
		return list;
	}

	/**
	 * Clears the specified list of maps from the cache.
	 * 
	 * @param mapLabels the map labels
	 */
	public static void clearMapsFromCache(List<String> mapLabels) {

		Iterator<String> it = mapLabels.iterator();
		while (it.hasNext()) {
			String mapLabel = it.next();
			removeMapFromCache(mapLabel);
		}
	}

	/**
	 * Removes a single map from the cache.
	 * 
	 * @param mapLabel the map label
	 */
	public static void removeMapFromCache(String mapLabel) {

		if (mapSources.containsKey(mapLabel)) {
			mapSources.remove(mapLabel);
		}

		if (mapCache.containsKey(mapLabel)) {
			mapCache.remove(mapLabel);
		}
	}

	public static Map<String, IXGFunction> getFunctionObjects() {
		return functionObjects;
	}

	public static Map<String, IXGRule> getRuleObjects() {
		return ruleObjects;
	}
}
