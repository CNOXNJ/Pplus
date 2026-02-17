/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.engine.core;

import java.io.Serializable;
import java.util.*;

import javax.swing.tree.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.utils.Converter;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.treemodels.schema.Schema;
import com.csc.fsg.life.xg.treemodels.schema.SchemaTreeModel;
import com.csc.fsg.life.xg.managers.SchemaModelManager;
import com.csc.fsg.life.xg.dbtable.XGMap;
import com.csc.fsg.life.xg.dbtable.MapElement;
import com.csc.fsg.life.xg.engine.utils.DatabaseCache;

/**
 * This is a utility class used to build the mapping tree.
 */
public class MapTreeBuilder {

	private static final Log log = LogFactory.getLog(MapTreeBuilder.class);
	private MapTreeNode root;
	private SchemaTreeModel schemaModel = null;
	private XGMap map = null;
	private String envKey = null;

	/**
	 * The Constructor.
	 * 
	 * @param environmentKey the environment key
	 */
	public MapTreeBuilder(String environmentKey) {
		this.envKey = environmentKey;
	}

	/**
	 * Gets the map.
	 * 
	 * @return the map
	 */
	public XGMap getMap() {
		return map;
	}

	/**
	 * Builds all of the Mapping objects for the specified map.
	 * 
	 * @param mapLabel the map label
	 * @param targetSchema The schema of the target tree, or null if the target
	 *            isn't an XML document.
	 * @return the list
	 * @throws XGException the XG exception
	 */
	public List<Mapping> buildMappings(String mapLabel, Schema targetSchema)
			throws XGException {
		// Get the mappings for this map.
		List<Mapping> allMappings = new ArrayList<Mapping>();
		try {
			map = DatabaseCache.openMap(mapLabel, envKey);

			// Iterate over XGMap mappings and build the mappings list.
			for (MapElement nextE : map.getMapElems().values()) {

				List<Mapping> mappingList = MappingFactory.getMappings(nextE);
				allMappings.addAll(mappingList);
			}

			// Now sort the mappings by target.
			// This is important for copybooks b/c they are not ordered
			// as XML targets are, but it should help the performance
			// of the map tree building so it is done for all.
			Collections.sort(allMappings, new MappingComparator());
		} catch (Exception e) {
			log.error("Failure to retrieve mappings for map: " + mapLabel, e);
			throw new XGException("Failure to retrieve mappings for map: "
					+ mapLabel);
		}

		// Get the target schema model.
		try {
			if (targetSchema != null) {
				long startTime = System.currentTimeMillis();

				SchemaModelManager schemaManager = SchemaModelManager.getInstance(envKey);
				schemaModel = schemaManager.getSchemaTreeModel(targetSchema, true);

				log.info("Schema Model build time: "
						+ ((System.currentTimeMillis() - startTime) / 1000.0));
			}
		} catch (Exception e) {
			log.error("Failure to create schema model", e);
			throw new XGException("Failure to create schema model");
		}

		return allMappings;
	}

	/**
	 * Build the mapping tree given a list of mappings.
	 * 
	 * @param mappings the mappings
	 * @return the map tree node
	 */
	public MapTreeNode build(List<Mapping> mappings) {
		root = new MapTreeNode("--Root--");
		for (Mapping mapping : mappings) {

			// log.info("Building mapping #" + count + " " +
			// mapping.getTargetNode());
			buildMapping(mapping);
		}

		// Order the mapping tree according to the schema.
		if (schemaModel != null) {
			// Should be a single child of root for XML targets.
			List<MapTreeNode> children = root.getChildren();
			if (children.size() == 1) {
				MapTreeNode xmlRoot = children.get(0);
				orderMTN(xmlRoot, (TreeNode) schemaModel.getRoot(), "");
			} else {
				log.error(" *** XML Target, multiple roots, no ordering possible.");
			}
		}

		return root;
	}

	/**
	 * Order the children of this MTN based on the cooresponding schema node.
	 * 
	 * @param mtn the mtn
	 * @param schemaNode the schema node
	 * @param indent the indent
	 */
	private void orderMTN(MapTreeNode mtn, TreeNode schemaNode, String indent) {
		// log.info(indent + "orderMTN(): " + mtn.getName() + " schemaNode: " +
		// schemaNode.toString());

		// List of children and the ordered version that will be built
		List<MapTreeNode> children = mtn.getChildren();
		List<MapTreeNode> orderedChildren = new ArrayList<MapTreeNode>();

		// List of mapping son this MTN and the ordered version that will be
		// built.
		List<Mapping> mappings = mtn.getMappings();
		List<Mapping> orderedMappings = new ArrayList<Mapping>();

		// List master list that has the full ordering.
		List<Object> masterList = new ArrayList<Object>();

		int c = schemaNode.getChildCount();
		for (int i = 0; i < c; i++) {
			TreeNode nextChild = schemaNode.getChildAt(i);
			String name = nextChild.toString();
			// log.info("\n" + indent + " Child: " + name);

			// Iterate over all mappings and add the ones
			// that match this schema node's name.
			for (Iterator<Mapping> itt = mappings.iterator(); itt.hasNext();) {
				Mapping nextMapping = itt.next();
				String tgt = nextMapping.getTargetNode();

				String[] pathElements = Converter.string2Array(tgt, Constants.TREE_PATH_DELIMTER);
				String tgtName = pathElements[pathElements.length - 1];
				// log.info(indent + " mapping tgt: " + tgtName);

				if (tgtName.endsWith(")") && !tgtName.endsWith("(0)")) {
					// tgtName = tgtName.substring(0,tgtName.length()-3) +
					// "(0)";
					tgtName = tgtName.substring(0, tgtName.lastIndexOf("("))
							+ "(0)";
				}

				if (tgtName.equals(name)) {
					orderedMappings.add(nextMapping);
					masterList.add(nextMapping);
					itt.remove();
				}

			}

			// Iterate over all MTN children and add the ones
			// that match this schema node's name.
			for (Iterator<MapTreeNode> itt = children.iterator(); itt.hasNext();) {
				MapTreeNode nextMTN = itt.next();
				// log.info(indent + " mtn: " + nextMTN.getName());
				String tgtName = nextMTN.getName();

				if (tgtName.endsWith(")") && !tgtName.endsWith("(0)")) {
					// tgtName = tgtName.substring(0,tgtName.length()-3) +
					// "(0)";
					tgtName = tgtName.substring(0, tgtName.lastIndexOf("("))
							+ "(0)";
				}

				if (tgtName.equals(name)) {
					orderedChildren.add(nextMTN);
					masterList.add(nextMTN);
					itt.remove();

					// Recursively order this MTN's children.
					orderMTN(nextMTN, nextChild, indent + "   ");
				}
			}

			// If no more children then break.
			if (children.size() == 0 && mappings.size() == 0)
				break;
		}

		// Add any left at the end, there shouldn't be any b/c
		// it should match the schema.
		if (children.size() > 0) {
			log.info(indent + "orderMTN(): " + mtn.getName());
			for (Object obj : children) {

				MapTreeNode nextMTN = (MapTreeNode) obj;
				log.info(indent + "*** MTN not found in schema def: "
						+ nextMTN.getName());
				orderedChildren.add(nextMTN);
				masterList.add(nextMTN);
			}
		}

		// Add any left at the end, there shouldn't be any b/c
		// it should match the schema.
		if (mappings.size() > 0) {
			log.info(indent + "orderMTN(): " + mtn.getName());
			for (Mapping nextMapping : mappings) {

				log.info(indent + "*** Mapping not found in schema def: "
						+ nextMapping.getTargetNode());
				orderedMappings.add(nextMapping);
				masterList.add(nextMapping);
			}
		}

		// Set the new lists on the MTN.
		mtn.setChildren(orderedChildren);
		mtn.setMappings(orderedMappings);
		mtn.setMasterList(masterList);
	}

	/**
	 * Builds the mapping.
	 * 
	 * @param mapping the mapping
	 */
	private void buildMapping(Mapping mapping) {
		// Get the target node of the mapping.
		String target = mapping.getTargetNode();

		// Recurse the MapTreeNode from the root
		// down to the node this mappings should exist on
		// building nodes along the way as necessary.
		String[] pathElements = Converter.string2Array(target, Constants.TREE_PATH_DELIMTER);
		int maxPath = pathElements.length;
		if (!mapping.isGroup())
			maxPath--;
		MapTreeNode parentNode = root;
		MapTreeNode currentNode = null;
		for (int i = 0; i < maxPath; i++) {
			// Get the next node in the path and find it in the parent.
			String currentNodeName = pathElements[i];
			currentNode = parentNode.findChild(currentNodeName);

			// if it isn't there, then create one.
			if (currentNode == null) {
				currentNode = new MapTreeNode(currentNodeName, parentNode);
			}

			// If this isn't the last node in the path,
			// then reset the parent node.
			if ((i + 1) < maxPath)
				parentNode = currentNode;
		}

		// Add this mapping to the node.
		if (mapping.isGroup()) {
			currentNode.setGroupMapping(mapping);
		} else {
			currentNode.addMapping(mapping);
		}
	}

	/**
	 * The Class MappingComparator.
	 */
	public static class MappingComparator implements Comparator<Mapping>, Serializable {

		private static final long serialVersionUID = -6116545630169727907L;

		/**
		 * Compare.
		 * 
		 * @param o2 the o2
		 * @param o1 the o1
		 * @return the int
		 */
		public int compare(Mapping o1, Mapping o2) {
			// Assume two objects are Mapping objects.
			Mapping m1 = o1;
			Mapping m2 = o2;

			// Sort by target path.
			String t1 = m1.getTargetNode();
			String t2 = m2.getTargetNode();

			return t1.compareTo(t2);
		}
	}
}
