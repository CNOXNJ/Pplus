/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.treemodels;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

import javax.swing.tree.MutableTreeNode;
import javax.swing.tree.TreePath;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.copybook.translator.tree.composite.FlyweightNode;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.treenodes.copybook.CopyBookTreeNode;
import com.csc.fsg.life.xg.treenodes.schema.ValueMutableTreeNode;

/**
 * This class provides default behavior to the subclasses.
 */
public class XGTreeModel extends SearchableDefaultTreeModel {

	private static final long serialVersionUID = 1236636259538569553L;
	protected Map<String, Object> allPathsWithNoOccurs = null;
	protected Map<String, Object> allPathsWithOccurs = null;
	private List<TreePath> mappedPaths = new ArrayList<TreePath>();
	private List<String> pathCollection = new ArrayList<String>();
	private List<TreePath> mappedSourcePaths = new ArrayList<TreePath>();

	private boolean pathsWithNoOccursInitialized = false;
	private boolean pathsWithOccursInitialized = false;
	/**
	 * Instantiates a new xG tree model.
	 * 
	 * @param arg0 the arg0
	 */
	public XGTreeModel(XGTreeNode arg0) {
		super(arg0);
	}

	private void storeAllPathsWithNoOccurs() {
		if (allPathsWithNoOccurs == null) {
			allPathsWithNoOccurs = new Hashtable<String, Object>();
			XGTreeNode root = (XGTreeNode) getRoot();
			getPaths(new TreePath(root), false);
			pathsWithNoOccursInitialized = true;
			// Dumper.dumpHashtable(allPaths);
		}
	}

	private void storeAllPathsWithOccurs() {
		if (allPathsWithOccurs == null) {
			allPathsWithOccurs = new Hashtable<String, Object>();
			XGTreeNode root = (XGTreeNode) getRoot();
			getPaths(new TreePath(root), true);
			pathsWithOccursInitialized = true;
			// Dumper.dumpHashtable(allPathsWithOccurs);
		}
	}

	/**
	 * Gets the all paths.
	 * 
	 * @param maintainOcc the maintain occ
	 * @return the all paths
	 */
	public Map<String, Object> getAllPathsWithOccurs() {
		if (allPathsWithOccurs == null)
			storeAllPathsWithOccurs();
		return allPathsWithOccurs;
	}

	public Map<String, Object> getAllPathsWithNoOccurs() {
		if (allPathsWithNoOccurs == null)
			storeAllPathsWithNoOccurs();
		return allPathsWithNoOccurs;
	}
	public Object getTreePathWithNoOccurs(String name) {
		name = updatePathIfRequired(name);

		if (allPathsWithNoOccurs == null) {
			storeAllPathsWithNoOccurs();
			// Dumper.dumpHashtable(allPaths);
		}
		return allPathsWithNoOccurs.get(name);
	}

	public Object getTreePathWithOccurs(String name) {
		name = updatePathIfRequired(name);

		if (allPathsWithOccurs == null) {
			storeAllPathsWithOccurs();
			// Dumper.dumpHashtable(allPathsWithOccurs);
		}
		return allPathsWithOccurs.get(name);
	}
	/**
	 * Gets all paths for this tree path and all children of the tree path
	 * recursively.
	 * 
	 * @param parent the parent
	 * @param maintainOcc the maintain occ
	 */
	protected void getPaths(TreePath parent, boolean maintainOcc) {
		// Add node to list
		updateAllPaths(parent, maintainOcc);

		// Create paths for all children
		XGTreeNode node = (XGTreeNode) parent.getLastPathComponent();
		if (node.getChildCount() >= 0) {
			for (Enumeration<MutableTreeNode> e = node.children(); e.hasMoreElements();) {
				XGTreeNode n = (XGTreeNode) e.nextElement();
				TreePath path = parent.pathByAddingChild(n);
				getPaths(path, maintainOcc);
			}
		}
	}

	/**
	 * Update the member collections: o allPaths - A map of all paths with key
	 * string path, and value the paths' cooresponding tree path. o
	 * pathCollection - A set of all string paths in the tree.
	 */
	private void updateAllPaths(TreePath treePath, boolean maintainOcc) {
		
		// FOR COPYBOOK NODES, ADD ONLY IF NOT IN THE LIST..REQUIRED BECAUSE THE NODES CAN BE 
		// ADDED TO THE MODEL ON-THE-FLY. CHECK FOR NEW NODES AND THE 'APPROPRIATE' COLLECTION
		// BEFORE ADDING THE PATH TO THE COLLECTION
		
		Object lastPathComponent = treePath.getLastPathComponent();
		boolean isCopybookNode = lastPathComponent instanceof CopyBookTreeNode;
		boolean pathCacheInitialized = maintainOcc ? pathsWithOccursInitialized : pathsWithNoOccursInitialized;
		
		if( isCopybookNode && pathCacheInitialized ){
			CopyBookTreeNode lastPathNode = (CopyBookTreeNode) lastPathComponent;
			if( lastPathNode.isNewNode() ){
				// NEW NODE, ADD TO THE CACHE AND RESET THE FLAG
				lastPathNode.resetNewNodeFlag();
			}
			else return; // EXISTING NODE, NO NEED TO ADD TO THE CACHE
		}
		Object[] treeNodes = treePath.getPath();

		// Build the string version of this path.
		StringBuilder stringPath = new StringBuilder(50);
		for (int i = 0; i < treeNodes.length; i++) {
			String nodeName = null;
			if (treeNodes[i] instanceof ValueMutableTreeNode) {
				nodeName = ((XGTreeNode) treeNodes[i]).toString();
			} else {
				nodeName = ((XGTreeNode) treeNodes[i]).getElementName();
			}
			if (nodeName != null) {
				stringPath.append(nodeName);
				if (!(i == treeNodes.length - 1))
					stringPath.append(Constants.TREE_PATH_DELIMTER);
			} else {
				// System.out.println("Name is null for
				// "+((XGTreeNode)treeNodes[i]));
			}
		}

		// Delete occurance numbers if requested.
		String sp = stringPath.toString();
		if (!maintainOcc)
			sp = deleteOccuranceNumber(sp);

		Map<String, Object> tempMap = maintainOcc ? allPathsWithOccurs : allPathsWithNoOccurs;
		// Update all paths with this path.
		if (tempMap.containsKey(sp)) {
			List<Object> temp = null;
			Object value = tempMap.get(sp);
			if (value instanceof List) {
				temp = (List<Object>) value;
			} else {
				temp = new ArrayList<Object>();
				temp.add(tempMap.get(sp));
			}

			temp.add(treePath);
			tempMap.put(sp, temp);
		} else {
			tempMap.put(sp, treePath);
			// System.out.println(sp);
		}

		// Update pathCollection with this path.
		pathCollection.add(sp);
	}

	/**
	 * Adds the mapped path.
	 * 
	 * @param tp the tp
	 */
	public void addMappedPath(TreePath tp) {
		mappedPaths.add(tp);
	}

	/**
	 * Gets the mapped paths.
	 * 
	 * @return the mapped paths
	 */
	public List<TreePath> getMappedPaths() {
		return mappedPaths;
	}

	/**
	 * Adds the mapped source path.
	 * 
	 * @param tp the tp
	 */
	public void addMappedSourcePath(TreePath tp) {
		mappedSourcePaths.add(tp);
	}

	/**
	 * Gets the mapped source paths.
	 * 
	 * @return the mapped source paths
	 */
	public List<TreePath> getMappedSourcePaths() {
		return mappedSourcePaths;
	}

	/**
	 * Delete occurance number.
	 * 
	 * @param path the path
	 * @return the string
	 */
	public static String deleteOccuranceNumber(String path) {
		int lBrace = path.indexOf("(");
		int rBrace = path.indexOf(")");

		if (lBrace != -1 && rBrace != -1) {
			if (lBrace < rBrace) {
				String occrNbr = path.substring(lBrace + 1, rBrace);
				try {
					Integer.parseInt(occrNbr.trim());
				} catch (Exception e) {
					return path;
				}
				StringBuffer sb = new StringBuffer(path);
				sb = sb.delete(lBrace, rBrace + 1);
				path = sb.toString();
				return deleteOccuranceNumber(path);
			}
		}
		return path;
	}

	/**
	 * Sets the mapped paths.
	 * 
	 * @param mappedPaths the new mapped paths
	 */
	public void setMappedPaths(List<TreePath> mappedPaths) {
		this.mappedPaths = mappedPaths;
	}

	/**
	 * Sets the mapped source paths.
	 * 
	 * @param mappedSourcePaths the new mapped source paths
	 */
	public void setMappedSourcePaths(List<TreePath> mappedSourcePaths) {
		this.mappedSourcePaths = mappedSourcePaths;
	}

	/**
	 * Method updatePathIfRequired.
	 * 
	 * @param name
	 * @return String
	 */
	private String updatePathIfRequired(String name) {

		XGTreeNode rootNode = (XGTreeNode) getRoot();

		// If not a copybook tree then just return.
		if (!(rootNode.getChildAt(0) != null && rootNode.getChildAt(0) instanceof CopyBookTreeNode))
			return name;

		// If not the mapper, then just return.
		if (!(name.startsWith("Source/") || name.startsWith("Destination/")))
			return name;

		StringBuffer sb = new StringBuffer();
		// add Source or Destination

		int srcOrDestIndex = name.indexOf("/") + 1;
		sb.append(name.substring(0, srcOrDestIndex));
		name = name.substring(srcOrDestIndex);

		int cpyIndex = name.indexOf("/");
		String cpyName = null;
		if (cpyIndex != -1) {
			cpyName = name.substring(0, cpyIndex);

			sb.append(getUpdatedLabel(cpyName, 2)).append("/");
			name = name.substring(cpyIndex + 1);

			StringTokenizer st = new StringTokenizer(name, "/");
			while (st.hasMoreTokens()) {
				sb.append(getUpdatedLabel(st.nextToken(), 3));
				sb.append("/");
			}
		} else {
			sb.append(getUpdatedLabel(name, 2)).append("/");
		}

		String retValue = sb.toString();
		return retValue.substring(0, retValue.length() - 1);
	}

	private static String getUpdatedLabel(String rootLabel, int digitCount) {
		if (rootLabel.indexOf("(") == -1)
			return rootLabel;
		String index = rootLabel.substring(rootLabel.indexOf("(") + 1, rootLabel.indexOf(")"));
		if (index.length() != digitCount)
			index = FlyweightNode.padLeadingZeros(digitCount, index);
		rootLabel = rootLabel.substring(0, rootLabel.indexOf("(")) + "("
				+ index + ")";
		return rootLabel;
	}

	// Dynamic view updating code ( show or hide nodes
	/**
	 * Activate filter.
	 * 
	 * @param newValue the new value
	 */
	public void activateFilter(boolean newValue) {
		filterIsActive = newValue;
		XGTreeNode rootNode = (XGTreeNode) getRoot();
		setNodeVisible(rootNode, filterIsActive);
	}

	/**
	 * Checks if is activated filter.
	 * 
	 * @return true, if is activated filter
	 */
	public boolean isActivatedFilter() {
		return filterIsActive;
	}

	public void updateStoredPaths(TreePath parentPath, boolean maintainOccurs) {
		getPaths(parentPath, maintainOccurs);
	}
	private HashMap<String, XGTreeNode> pathsWithNoOccurs = null;
	private void initPathsWithNoOccurs(){
		pathsWithNoOccurs = new HashMap<String, XGTreeNode>();
		XGTreeNode rootNode = (XGTreeNode) getRoot();
		Enumeration nodeEnumeration = rootNode.breadthFirstEnumeration();
		while (nodeEnumeration.hasMoreElements()) {
			XGTreeNode childNode = (XGTreeNode) nodeEnumeration.nextElement();
			
			Object[] treeNodes = childNode.getPath();

			// Build the string version of this path.
			StringBuilder stringPath = new StringBuilder(50);
			for (int i = 0; i < treeNodes.length; i++) {
				String nodeName = null;
				if (treeNodes[i] instanceof ValueMutableTreeNode) {
					nodeName = ((XGTreeNode) treeNodes[i]).toString();
				} else {
					nodeName = ((XGTreeNode) treeNodes[i]).getElementName();
				}
				if (nodeName != null) {
					stringPath.append(nodeName);
					if (!(i == treeNodes.length - 1))
						stringPath.append(Constants.TREE_PATH_DELIMTER);
				}
			}

			// Delete occurance numbers if requested.
			String sp = stringPath.toString();
			sp = deleteOccuranceNumber(sp);
			pathsWithNoOccurs.put(sp, childNode);
		}
	}
	public XGTreeNode getNode(String pathWithNoOccurs){
		if( pathsWithNoOccurs == null )
			initPathsWithNoOccurs();
		return pathsWithNoOccurs.get(pathWithNoOccurs);
	}
	
}
