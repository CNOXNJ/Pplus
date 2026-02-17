package com.csc.fsg.life.xg.engine.core;

import java.util.*;

import javax.swing.tree.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.*;
import com.csc.fsg.life.xg.XGObject;
import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.exceptions.*;
import com.csc.fsg.life.xg.treenodes.*;

/**
 * Gateway runtime context object. Note that this class is re-entrant and
 * immutable. It's state should only be change via the constructor at creation
 * time or via the reuse() method. This class is not thread-safe and thus a new
 * instance should be used for each thread.
 */
public class XGContext implements IXGContext {
	
	private static final Log log = LogFactory.getLog(XGContext.class);

	/**
	 * Source for this context. Will be null for contextes used with filter
	 * rules.
	 */
	private Object source;

	/** Current mapping. */
	private Mapping mapping;

	/** Primary. */
	private List<TreeNode> primary;

	/** Source tree root. */
	private TreeNode sourceTreeRoot;

	/** Cache of selectors used already. */
	private Map<String, List<TreeNode>> selectorCache;

	/** Selector handler used to find/execute selectors. */
	private SelectorHandler selectorHandler;

	/** The ID. */
	private int ID = 0;

    private UserContext userContext;
    private ServiceParam serviceParam;
    
	/**
	 * The Constructor.
	 *
	 * @param selectorHandler the selector handler
	 */
	public XGContext(SelectorHandler selectorHandler) {

		this.selectorHandler = selectorHandler;
	}

	/**
	 * Package protected method used to reuse these object so we don't need to
	 * continually create them.
	 *
	 * @param source the source
	 * @param mapping the mapping
	 * @param primary the primary
	 * @param root the root
	 * @param selectorCache the selector cache
	 */
	public void reuse(Object source, Mapping mapping, List<TreeNode> primary,
	        TreeNode root, Map<String, List<TreeNode>> selectorCache) {

		this.source = source;
		this.mapping = mapping;
		this.primary = primary;
		this.sourceTreeRoot = root;
		if (selectorCache == null) {
			this.selectorCache = new HashMap<String, List<TreeNode>>();
		} else {
			this.selectorCache = selectorCache;
		}
	}

	/**
	 * Returns the current source node of the runtime. This is either and
	 * TreeNode representing the current node in the source tree or a string
	 * representing a constant.
	 *
	 * @return the source
	 */
	public Object getSource() {

		return source;
	}

	/**
	 * Returns the current source tree's root.
	 *
	 * @return the source tree root
	 */
	public TreeNode getSourceTreeRoot() {

		return sourceTreeRoot;
	}

	/**
	 * Returns the current mapping.
	 *
	 * @return the mapping
	 */
	public IXGMapping getMapping() {

		return mapping;
	}

	/**
	 * Returns a list of the current primaries in the runtime.
	 * <p>
	 * Note that while this returns a list, there is usually a single current
	 * primary and thus this will most often be a list of one TreeNode.
	 *
	 * @return list of current primaries (TreeNode's)
	 */
	public List<TreeNode> getPrimary() {

		return primary;
	}

	/**
	 * This method finds all nodes, matching the requestedNode using the current
	 * source context defined by this object. It returns a list of the node's
	 * value, not the nodes.
	 *
	 * @param requestedNode The full path to the node(s) to find.
	 * @param requestedPath the requested path
	 * @return A list of the node's values.
	 */
	public List<XGObject> findNodes(String requestedPath) {

		List<TreeNode> nodes = findNodeObjects(requestedPath);

		// Now turn all nodes into their values.
		List<XGObject> values = new ArrayList<XGObject>();
		for (Iterator<TreeNode> itt = nodes.iterator(); itt.hasNext();) {
			ITreeNode nextNode = (ITreeNode) itt.next();
			try {
				values.add(nextNode.getNodeValue());
			} catch (XGException e) {
				// If getting the value fails we have a big problem!
				log.error("XGContext.findNodes() - getNodeValue() failure: ", e);
				throw new Error("XGContext.findNodes() - getNodeValue() failure: ", e);
			}
		}

		return values;
	}

	/**
	 * Selects nodes with the specified 'fullNodePath' under the specified
	 * context. If the path cannot possibly exist under the context then this
	 * method returns null. If it can exists but no matching nodes exist in the
	 * tree, then it returns an empty list, otherwise it returns the matching
	 * nodes in a list.
	 *
	 * @param context The context to select nodes under.
	 * @param fullNodePath The full path to the nodes to select.
	 * @return the list
	 * @throws XGException the XG exception
	 */
	public List<TreeNode> selectNodes(TreeNode context, String fullNodePath)
	        throws XGException {

		return NodeSelector.selectNodes(context, fullNodePath);
	}

	/**
	 * This method finds all nodes, matching the requestedNode using the current
	 * source context defined by this object. It returns a list of the node's.
	 *
	 * @param requstedPath The full path to the node(s) to find.
	 * @return A list of the node's.
	 */
	public List<TreeNode> findNodeObjects(String requstedPath) {

		// System.out.println("_findNodes(): " + requstedPath);

		// If the source node of this context object is a path
		if ((source != null) && mapping.isPath()) {
			// Set a variable called primaryParentSourceNode by

			// If the source node of this context object is under
			// the primary then the primaryParentSourceNode is the primary.
			TreeNode sourceNode = (TreeNode) source;
			String sourcePath = NodeSelector.getCompletePath(sourceNode);
			TreeNode singlePrimary = null;
			TreeNode requestedNodeParent = null;

			for (Iterator<TreeNode> itt = primary.iterator(); itt.hasNext();) {
				TreeNode nextPrimary = itt.next();

				// System.out.println(" Primary: " +
				// NodeSelector.getCompletePath(nextPrimary));

				// If the source node is under this primary then
				// set this as the single primary - i.e. the on we want to
				// walk up from if all else fails.
				if (NodeSelector.isSubPath(nextPrimary, sourceNode)) {
					singlePrimary = nextPrimary;
				}

				// If the requested node is under this primary then
				// set the requestedNodeParent variable and break.
				if (NodeSelector.isSubPath(nextPrimary, requstedPath)) {
					requestedNodeParent = nextPrimary;
					break;
				}
			}

			// If we haven't found the requested node parent yet
			// then look for it amung the selectors.

			// Else, the node of this context object is
			// not under the primary and thus probably was found via
			// a selector. Find the selected node that was
			// used to get it and set that to the primaryParentSourceNode.
			if (requestedNodeParent == null) {
				// System.out.println(" source not under primary.");

				// If the source node was found via a selector then it's parent
				// will be in the selector cache. Check the cache for the
				// parent.
				List<TreeNode> selectedNodes = SelectorHandler.findSelectorResultsInCache(selectorCache, sourcePath);
				if (selectedNodes != null) {
					singlePrimary = selectedNodes.get(0);
				}

				// If the requested node is under a selected node then
				// set the requestedNodeParent variable and break.
				selectedNodes = SelectorHandler.findSelectorResultsInCache(selectorCache, requstedPath);
				if (selectedNodes != null && (!selectedNodes.isEmpty())) {
					requestedNodeParent = selectedNodes.get(0);
				}
			}

			// System.out.println(" source: " +
			// NodeSelector.getCompletePath((TreeNode)m_source));
			// System.out.println(" primary: " +
			// NodeSelector.getCompletePath(requestedNodeParent));

			// If the requested source node was found under either a primary or
			// a selected node then ...
			if (requestedNodeParent != null) {
				// If the source node and the requeteed node are under the
				// same parent then walk from the source node to the parent
				// looking for the requested node.
				if (NodeSelector.isSubPath(requestedNodeParent, sourcePath)) {
					// Walk up from source to primary until a node is found.
					TreeNode currentNode = sourceNode;
					while (true) {
						List<TreeNode> nodes = null;
						try {
							nodes = NodeSelector.selectNodes(currentNode, requstedPath);
						} catch (XGException e) {
							log.error("Exception while finding nodes: ", e);
						}
						if (nodes != null) {
							return nodes;
						}

						// Not found so step up towards primary, if at the
						// primary
						// then break the loop
						if (currentNode == requestedNodeParent) {
							break;
						}

						currentNode = currentNode.getParent();

						// Null check, just in case.
						if (currentNode == null) {
							break;
						}
					}
				}

				// Else, the requsted node is just under one of the primaries or
				// selected nodes. so select under that node.
				else {
					List<TreeNode> nodes = null;
					try {
						nodes = NodeSelector.selectNodes(requestedNodeParent, requstedPath);
					} catch (XGException e) {
						log.error("Exception while finding nodes. Should have found nodes!", e);
					}
					if (nodes != null) {
						return nodes;
					}
				}
			}

			// Else, fall through to the steps below.
		}

		// Here the source node is a constant or the requested node did
		// not exist under any of the primaries and any of the selected nodes.
		try {
			// ??? Use single primary here?
			List<TreeNode> foundNodes = NodeSelector.findNodes(primary, requstedPath, selectorHandler, selectorCache);
			if (foundNodes != null) {
				return foundNodes;
			}
		} catch (XGException e) {
			log.error("Exception while finding nodes: ", e);
		}

		return new ArrayList<TreeNode>();
	}

	/**
	 * Gets the current ID.
	 *
	 * @return the current ID
	 */
	public String getCurrentID() {

		ID++;
		return String.valueOf(ID);
	}

    public UserContext getUserContext() {
        return this.userContext;
    }

    public void setUserContext(UserContext userContext) {
        this.userContext = userContext;
    }
	public void setSeriviceParam(ServiceParam serviceParam) {
		this.serviceParam = serviceParam; 
	}
	public ServiceParam getServiceParam(){
		return serviceParam;
	}
}
