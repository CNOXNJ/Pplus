package com.csc.fsg.life.xg.engine.core;

import java.util.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.dbtable.Rule;

/**
 * This class represents a single node in the mapping tree. The MapTreeNode is
 * also known as the MTN.
 */
public class MapTreeNode {

	private static final Log log = LogFactory.getLog(MapTreeNode.class);
	/** The target node name for this MapTreeNode. */
	private String name;

	/** The mappings on this node. */
	private List<Mapping> mappings = new ArrayList<Mapping>();

	/** The children of this node. */
	private List<MapTreeNode> children = new ArrayList<MapTreeNode>();

	/**
	 * The master list that is the combined list of mappings and children
	 * ordered according to the schema.
	 */
	private List<Object> masterList = new ArrayList<Object>();

	/** The group mapping for this MTN; contains filter rule if available. */
	private Mapping groupMapping;

	/** The parent MTN */
	private MapTreeNode parent;

	/**
	 * The Constructor.
	 * 
	 * @param name the name
	 */
	public MapTreeNode(String name) {
		this.name = name;
	}

	/**
	 * The Constructor.
	 * 
	 * @param p the p
	 * @param name the name
	 */
	public MapTreeNode(String name, MapTreeNode p) {
		this.name = name;
		parent = p;
		parent.addChild(this);
	}

	/**
	 * Gets the name.
	 * 
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Gets the mappings.
	 * 
	 * @return the mappings
	 */
	public List<Mapping> getMappings() {
		return mappings;
	}

	/**
	 * Gets the children.
	 * 
	 * @return the children
	 */
	public List<MapTreeNode> getChildren() {
		return children;
	}

	/**
	 * Gets the parent.
	 * 
	 * @return the parent
	 */
	public MapTreeNode getParent() {
		return parent;
	}

	/**
	 * Gets the master list.
	 * 
	 * @return the master list
	 */
	public List<Object> getMasterList() {
		return masterList;
	}

	/**
	 * Gets the full path to the root of this MTN.
	 * 
	 * @return the path
	 */
	public String getPath() {
		// Don't include this node's name if this
		// is the root b/c there is always a master-root.
		if (parent == null)
			return "";
		return parent.getPath() + "/" + name;
	}

	/**
	 * Adds a child MTN node.
	 * 
	 * @param child the child
	 */
	public void addChild(MapTreeNode child) {
		children.add(child);
		masterList.add(child);
	}

	/**
	 * Adds a mapping to this MTN node.
	 * 
	 * @param mapping the mapping
	 */
	public void addMapping(Mapping mapping) {
		mappings.add(mapping);
		masterList.add(mapping);
	}

	/**
	 * Sets the list of children. Only allowed in package and specifically
	 * called by MapTreeBuilder.
	 * 
	 * @param children the children
	 */
	void setChildren(List<MapTreeNode> children) {
		this.children = children;
	}

	/**
	 * Sets the master list.
	 * 
	 * @param m the m
	 */
	void setMasterList(List<Object> m) {
		masterList = m;
	}

	/**
	 * Sets the list of mappings. Only alloed in package and specifically called
	 * by MapTreeBuilder.
	 * 
	 * @param mappings the mappings
	 */
	void setMappings(List<Mapping> mappings) {
		this.mappings = mappings;
	}

	/**
	 * Finds the child with the specified name. If not found then null is
	 * returned.
	 * 
	 * @param childName the child name
	 * @return the map tree node
	 */
	public MapTreeNode findChild(String childName) {
		for (MapTreeNode nextChild : children) {

			if (nextChild.getName().equals(childName)) {
				return nextChild;
			}
		}
		return null;
	}

	/**
	 * Sets the group mapping.
	 * 
	 * @param mapping the mapping
	 */
	public void setGroupMapping(Mapping mapping) {
		groupMapping = mapping;
	}

	/**
	 * Gets the group mapping.
	 * 
	 * @return the group mapping
	 */
	public Mapping getGroupMapping() {
		return groupMapping;
	}

	/**
	 * Returns the primary for this MTN. If there is not a primary specified
	 * then this attempts to infer it from the mappings on this MTN.
	 * 
	 * @return the primary
	 */
	public String getPrimary() {
		if ((groupMapping != null) && (groupMapping.getPrimary() != null))
			return groupMapping.getPrimary();

		// If not try to infer it from the mappings.
		String primary = null;
		for (Mapping nextMapping : mappings) {

			// If the source of this mapping is a constant then skip it.
			if (nextMapping.isPath() == false)
				continue;

			// Get the next mapping's source element. if the
			// primary hasn't been set yet then set the primary and
			// continue;
			String currentSource = nextMapping.getSourceNode();
			if (primary == null) {
				primary = currentSource;
				if (primary.startsWith("/") == false)
					primary = "/" + currentSource;
				continue;
			}

			// Find the common root between the current primary
			// and this mapping's source element.
			String newPrimary = getStringRoot(primary, currentSource, "/");
			if (newPrimary.length() == 0) {
				primary = null;
				break;
			}
			primary = newPrimary;
		}

		if (primary == null)
			return null;

		// A non-null prmiary must be sanity checked verses
		// the nearest parent's primary.
		String nearestParentPrimary = null;
		MapTreeNode parent = getParent();
		while (parent != null) {
			// Check for a non-null primary.
			nearestParentPrimary = parent.getPrimary();
			if (nearestParentPrimary != null)
				break;

			// Go up to next parent.
			parent = parent.getParent();
		}

		if (nearestParentPrimary != null) {
			// If we are a sub-path of the nearest parent then all is good.
			// If not, then return the 'nearestParentPrimary'
			if (!NodeSelector.isSubPath(nearestParentPrimary, primary)) {
				return nearestParentPrimary;
			}
		}

		return primary;
	}

	/**
	 * Get the root of two token-separated strings.
	 * 
	 * @param sep the sep
	 * @param s2 the s2
	 * @param s1 the s1
	 * @return the string root
	 */
	private String getStringRoot(String s1, String s2, String sep) {
		StringTokenizer tok1 = new StringTokenizer(s1, sep);
		StringTokenizer tok2 = new StringTokenizer(s2, sep);
		StringBuffer root = new StringBuffer(s1.length());
		while (tok1.hasMoreTokens() && tok2.hasMoreTokens()) {
			String nextTok1 = tok1.nextToken();
			String nextTok2 = tok2.nextToken();
			if (nextTok1.equals(nextTok2)) {
				root.append("/");
				root.append(nextTok1);
			} else {
				break;
			}
		}
		return root.toString();
	}

	/**
	 * For Debugging.
	 * 
	 * @return the string
	 */
	public String dump() {
		return dump("");
	}

	/**
	 * Dump.
	 * 
	 * @param indent the indent
	 * @return the string
	 */
	public String dump(String indent) {
		StringBuffer buf = new StringBuffer(64);
		buf.append(dumpShort(indent));
		buf.append("\n");

		String childIndent = indent + "   ";
		String primary = getPrimary();

		int mapCount = 1;

		for (Mapping nextMapping : mappings) {
			
			//for (Iterator<Mapping> itt = mappings.iterator(); itt.hasNext(); mapCount++) {
			buf.append(childIndent);
			// TODO check the incrementor, increase after adding the count
			buf.append("Mapping #" + mapCount++ + ": ");

			// Build the soruce element for this mapping - remove the
			// primary for brevity.
			String thisMappingSource = nextMapping.getSourceNode();
			if (nextMapping.isPath()) {
				String shortSource = thisMappingSource;
				if (thisMappingSource.startsWith("/") == false)
					shortSource = "/" + thisMappingSource;
				if ((primary != null) && shortSource.startsWith(primary)) {
					// Special case where primary is the source element
					if (shortSource.equals(primary)) {
						int idx = shortSource.lastIndexOf("/");
						thisMappingSource = shortSource.substring(idx + 1);
					} else {
						thisMappingSource = shortSource.substring(primary.length());
					}
				}
			} else {
				thisMappingSource = "(Constant: " + thisMappingSource + ")";
			}
			buf.append(thisMappingSource);

			buf.append(" -> ");

			// Build the target for this mapping.
			String thisMappingTarget = nextMapping.getTargetNode();
			int idx = thisMappingTarget.lastIndexOf("/");
			if (idx > 0)
				thisMappingTarget = thisMappingTarget.substring(idx + 1);
			buf.append(thisMappingTarget);

			buf.append("    ");
			if ((nextMapping.getSourceRule() != null))
				buf.append(" Source Rule: "
						+ nextMapping.getSourceRule().getName());
			if ((nextMapping.getSourceFunction() != null))
				buf.append(" Source Function: "
						+ nextMapping.getSourceFunction().getName());
			if ((nextMapping.getTargetRule() != null))
				buf.append(" Target Rule: " + nextMapping.getTargetRule());
			if ((nextMapping.getTargetFunction() != null))
				buf.append(" Target Function: "
						+ nextMapping.getTargetFunction());

			buf.append("\n");
		}

		for (MapTreeNode nextChild : children) {
			buf.append(nextChild.dump(childIndent));
		}

		return buf.toString();
	}

	/**
	 * Dump short.
	 * 
	 * @param indent the indent
	 * @return the string
	 */
	public String dumpShort(String indent) {
		StringBuffer buf = new StringBuffer(64);
		buf.append(indent);
		buf.append(name);
		buf.append(": ");
		buf.append(mappings.size() + " mappings, " + children.size()
				+ " children.");
		buf.append("\n");

		String primary = getPrimary();
		buf.append(indent + "   ");
		buf.append("Primary: " + primary + " ");
		if (groupMapping != null) {
			Rule filterRule = groupMapping.getTargetRule();
			if (filterRule != null) {
				buf.append("Filter: " + filterRule.getName());
			}
		}
		return buf.toString();
	}

	/**
	 * Test code to test getStringRoot() function.
	 * 
	 * @param s2 the s2
	 * @param s1 the s1
	 */
	public void testRoot(String s1, String s2) {
		log.info(s1 + ", " + s2);
		log.info("  root = " + getStringRoot(s1, s2, "/"));
	}

	public static void main(String argv[]) {
		MapTreeNode test = new MapTreeNode("test");

		test.testRoot("/joe", "/bob");
		test.testRoot("/joe/bob", "/joe/bob");
		test.testRoot("/joe/bob", "/joe/joe");
		test.testRoot("/joe/bob", "/joe/bob/steve");
		test.testRoot("/joe/bob/steve", "/joe/bob");
		test.testRoot("/joe/bob/steve", "/joe/bob/sue");
	}
}
