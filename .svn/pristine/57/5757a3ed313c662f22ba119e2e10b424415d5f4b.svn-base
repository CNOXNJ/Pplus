package com.csc.fsg.life.xg.engine.core;

import java.util.*;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.dbtable.MapElement;
import com.csc.fsg.life.xg.dbtable.MapElementSourcePath;

/**
 * The Class MappingFactory.
 */
public class MappingFactory {

	/**
	 * The Constructor.
	 */
	private MappingFactory() {
		super();
	}

	/**
	 * Gets the mappings.
	 * 
	 * @param mapE the map E
	 * @return the mappings
	 */
	public static List<Mapping> getMappings(MapElement mapE) {
		String targetElement = fixTargetElement(mapE.getTargetPath());
		String primary = mapE.getPrimaryPath();
		if ((primary != null) && (primary.trim().length() == 0))
			primary = null;

		// Iterate over the source elemenst, buildnig one mapping for each one.
		List<Mapping> mappingList = new ArrayList<Mapping>();
		for (Iterator<MapElementSourcePath> sourceItt = mapE.getSrcElements().iterator(); sourceItt.hasNext();) {
			MapElementSourcePath mapES = sourceItt.next();

			Mapping mapping = new Mapping();

			// Set the source path.
			String sourceElement = fixSourceElement(mapES.getSourcePath());
			mapping.setSourceNode(sourceElement);

			// Set the target path.
			mapping.setTargetNode(targetElement);

			// Set the rule/functions.
			mapping.setTargetRule(mapE.getRule());
			mapping.setTargetFunction(mapE.getFunction());
			mapping.setSourceRule(mapES.getRule());
			mapping.setSourceFunction(mapES.getFunction());

			mapping.setMapElementType(mapES.getType());
			mapping.setPrimary(primary);
			mapping.setOccurSpecific(mapE.isOccursSpecific());

			mappingList.add(mapping);
		}

		return mappingList;
	}

	/**
	 * Fix source element.
	 * 
	 * @param sourceElement the source element
	 * @return the string
	 */
	private static String fixSourceElement(String sourceElement) {
		if (sourceElement != null) {
			if (sourceElement.startsWith(Constants.SOURCE_TREE_ROOT))
				sourceElement = sourceElement.substring(Constants.SOURCE_TREE_ROOT.length() + 1, sourceElement.length());
			return sourceElement;
		}
		return null;
	}

	/**
	 * Fix target element.
	 * 
	 * @param targetElement the target element
	 * @return the string
	 */
	private static String fixTargetElement(String targetElement) {
		if (targetElement != null) {
			if (targetElement.startsWith(Constants.TARGET_TREE_ROOT))
				targetElement = targetElement.substring(Constants.TARGET_TREE_ROOT.length() + 1, targetElement.length());
			return targetElement;
		}
		return null;
	}
}
