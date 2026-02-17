package com.csc.fsg.life.xg.servlet.mapper;

import java.util.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.XGMap;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;

public class MapConverter {

	/**
	 * Converters one or all maps from the DB to XML.
	 */
	public static void main(String argv[]) throws Exception {
		final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
		ClassLoader loader = OpenMapHelper.class.getClassLoader();
		EnvironmentInitializer.init(loader);

		// If no arguements convert all
		List<String> maps = new ArrayList<String>();
		if (argv.length > 0) {
			// TODO: support more than one map parameter as input?
			maps.add(argv[0]);
		} else {
			// Add all maps listed in DB.
			MapHelper helper = new MapHelper("DB2");
			Map<String, String> mapNames = helper.getMapNames();
			maps.addAll(mapNames.keySet());
		}

		// Get the location to save XML maps to.
		EnvironmentInitializer eInit = EnvironmentInitializer.getInstance("DB2");
		String location = eInit.getMapsLocation();

		for (Iterator<String> itt = maps.iterator(); itt.hasNext();) {
			String mapName = itt.next();

			// Open the map from the DB.
			log.info("Opening map: " + mapName);
			OpenMapHelper helper = new OpenMapHelper(eInit.getEnvKey());
			List<Object> mapInfo = helper.openMap(mapName, true);
			XGMap map = (XGMap) mapInfo.get(0);

			// Save the map to the file system.
			log.info("Saving map: " + mapName);
			map.saveAsXML(location);
		}
		System.exit(0);
	}
}
