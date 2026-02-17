package com.csc.fsg.life.xg.api;

import java.util.List;

import javax.swing.tree.TreeNode;

import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.xg.XGObject;
import com.csc.fsg.life.xg.exceptions.XGException;

/**
 * This interface represents the current context of the runtime and is used by
 * rules/function.
 */
// TODO: Change this from using TreeNode to DOM Node?
public interface IXGContext {

	/**
	 * Returns the current source node of the runtime. This is either and
	 * TreeNode representing the current node in the source tree or a string
	 * representing a constant. Note that this will be null when evaluating
	 * filter rules.
	 */
	public Object getSource();

	/**
	 * Returns the current source tree's root.
	 */
	public TreeNode getSourceTreeRoot();

	/**
	 * Returns the current mapping.
	 */
	public IXGMapping getMapping();

	/**
	 * Returns a list of the current primaries in the runtime.
	 * <p>
	 * Note that while this returns a list, there is usually a single current
	 * primary and thus this will most often be a list of one TreeNode.
	 * 
	 * @return list of current primaries (TreeNode's)
	 */
	public List<TreeNode> getPrimary();

	/**
	 * This method finds all nodes, matching the requestedNode using the current
	 * source context defined by this object. It returns a list of the node's
	 * value, not the nodes.
	 * 
	 * @param requestedNode The full path to the node(s) to find.
	 * @return A list of the node's values.
	 */
	public List<XGObject> findNodes(String requestedNode);

	/**
	 * This method finds all nodes, matching the requestedNode using the current
	 * source context defined by this object. It returns a list of the node's.
	 * 
	 * @param requestedNode The full path to the node(s) to find.
	 * @return A list of the node's.
	 */
	public List<TreeNode> findNodeObjects(String requestedNode)
			throws XGException;

	/**
	 * Selects nodes with the specified 'fullNodePath' under the specified
	 * context. If the path cannot possibly exist under the context then this
	 * method returns null. If it can exists but no matching nodes exist in the
	 * tree, then it returns an empty list, otherwise it returns the matching
	 * nodes in a list.
	 * 
	 * @param context The context to select nodes under.
	 * @param fullNodePath The full path to the nodes to select.
	 */
	public List<TreeNode> selectNodes(TreeNode context, String fullNodePath)
			throws XGException;

	/**
	 * Gets the current id.
	 * 
	 * @return the current id
	 */
	public String getCurrentID();

	/**
	 * Gets the user context.
	 * 
	 * @return the user context
	 */
	public UserContext getUserContext();
	
	/**
	 * Sets the SeriviceParam.
	 * 
	 * @param serviceParam the new SeriviceParam
	 */
	public void setSeriviceParam(ServiceParam serviceParam);
	
	/**
	 * Gets the SeriviceParam.
	 * 
	 * @return the SeriviceParam
	 */
	public ServiceParam getServiceParam();
}
