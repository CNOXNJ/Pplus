package com.csc.fsg.life.webapp.pplus.hierarchy;

import java.io.*;
import java.util.*;

import org.richfaces.model.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.webapp.util.*;

/**
 * An instance of this class represents one hierarchy change, i.e. migration of
 * one Producer node from source hierarchy to target hierarchy tree.
 */
public class HierarchyChange
	implements Serializable
{
	private static final long serialVersionUID = 946678734651231977L;

	private FacesErrorUtil errorUtil = null;

	private TreeNode sourceTreeNode = null;
	private TreeNode targetTreeNode = null;

	private Integer taskOrder = null;
	private String result = null;
	private String message = null;
	private boolean isSuccessfullyCompleted = false;

	/**
	 * Constructor.
	 */
	HierarchyChange(FacesErrorUtil errorUtil)
	{
		this.errorUtil = errorUtil;
	}

	/**
	 * @return A flag indicating whether this change is empty, i.e. it has never
	 *         been executed, or already been rolled back.
	 */
	private boolean isEmpty()
	{
		return sourceTreeNode == null || targetTreeNode == null;
	}

	/**
	 * Execute transfer of one tree node from the source hierarchy tree to the
	 * target hierarchy tree node. The source node is not physically removed
	 * from the source tree, but only flagged as already changed. This has a
	 * two-fold consequence: it is rendered using different graphic
	 * representation, as well as incapable of any future changes, whether by
	 * drag-and-drop, or copy-and-paste.<br>
	 * At the end of the change just enough information is stored to support a
	 * possible subsequent reversal.
	 * 
	 * @param source
	 *        This is the tree node, which is being transferred to the target
	 *        hierarchy tree. At business level, this node represents a
	 *        producer, whose superior is being changed.
	 * 
	 * @param newParent
	 *        This is the target hierarchy tree node, which will become a new
	 *        parent of <em>source</em>. At business level, this node represents
	 *        the new superior producer of the producer represented by
	 *        <em>source</em>.
	 * 
	 * @param sourceNodesNotToCopy
	 *        A collection of source tree nodes, which are not to be flagged as
	 *        participating in this change. Any descendants of <em>source</em>,
	 *        which are included in this collection, will have their own
	 *        instances of <em>HierarchyChange</em> created, and thus will
	 *        participate in those changes.
	 */
	void execute(TreeNode source, TreeNode newParent, Collection<TreeNode> sourceNodesNotToCopy)
		throws BusinessObjectException
	{
		if (!isEmpty())
		{
			BusinessMessage msg = new BusinessMessage(errorUtil.getMessage("change_already_executed"));
			throw new BusinessObjectException(msg);
		}

		HierarchyNodeData sourceData = (HierarchyNodeData) source.getData();
		sourceData.setChecked(false);
		sourceData.setMoved(true);

		sourceTreeNode = source;
		targetTreeNode = copyNodeToTargetLocation(source, newParent, sourceNodesNotToCopy);
	}

	/**
	 * Copy <em>source</em> node into its new position as the last child of
	 * <em>target</em>. Then recursively iterate through all child nodes of
	 * <em>source</em>, and copy them into their respective positions as well.
	 * 
	 * @param source
	 *        The tree node, which is being copied
	 * 
	 * @param target
	 *        The tree node <em>source</em> is being copied to.
	 */
	private TreeNode copyNodeToTargetLocation(TreeNode source, TreeNode target, Collection<TreeNode> childNodesNotToCopy)
	{
		HierarchyNodeData sourceData = (HierarchyNodeData) source.getData();
		HierarchyNodeData targetData = (HierarchyNodeData) target.getData();

		sourceData.setMovedOrDescendantOfMoved(true);

		HierarchyNodeKey copyKey = new HierarchyNodeKey(sourceData.getNodeKey());
		HierarchyNodeData copyData = new HierarchyNodeData(copyKey, sourceData);
		copyData.getModel().setSuperiorAgentId(targetData.getModel().getAgentId());
		copyData.getModel().setSuperiorAgtPro(targetData.getModel().getAgentProfile());

		TreeNode copyNode = new TreeNodeImpl();
		copyNode.setData(copyData);
		copyNode.setParent(target);

		target.addChild(copyData.getNodeKey(), copyNode);

		@SuppressWarnings("unchecked")
		Iterator<Map.Entry<HierarchyNodeKey, TreeNode>> children = source.getChildren();
		while (children.hasNext())
		{
			TreeNode child = children.next().getValue();
			if (childNodesNotToCopy != null && childNodesNotToCopy.contains(child))
				break;

			copyNodeToTargetLocation(child, copyNode, childNodesNotToCopy);
		}

		return copyNode;
	}

	/**
	 * Reverse changes caused by this change from both hierarchy trees.
	 */
	void rollback()
		throws BusinessObjectException
	{
		if (isEmpty())
		{
			BusinessMessage msg = new BusinessMessage(errorUtil.getMessage("change_empty"));
			throw new BusinessObjectException(msg);
		}

		// Step 1: Restore node attributes in the source hierarchy tree.
		HierarchyNodeData sourceNodeData = (HierarchyNodeData) sourceTreeNode.getData();
		sourceNodeData.setMoved(false);
		sourceNodeData.setMovedOrDescendantOfMoved(false);

		resetChildNodesAttributes(sourceTreeNode);

		// Step 2: Remove node from the target hierarchy tree
		HierarchyNodeData targetNodeData = (HierarchyNodeData) targetTreeNode.getData();
		targetNodeData.setMoved(false);
		targetNodeData.setMovedOrDescendantOfMoved(false);

		TreeNode copyParent = targetTreeNode.getParent();
		copyParent.removeChild(targetNodeData.getNodeKey());

		// Step 3: Mark this change as rolled back.
		sourceTreeNode = null;
		targetTreeNode = null;
	}

	/**
	 * Examine <em>node</em> and its descendants either until all children have
	 * been processed, or until first node marked as a participant in another
	 * change operation is found.<br>
	 * Reset display attributes of each qualifying node.
	 */
	private void resetChildNodesAttributes(TreeNode node)
	{
		@SuppressWarnings("unchecked")
		Iterator<Map.Entry<HierarchyNodeKey, TreeNode>> childIterator = node.getChildren();
		while (childIterator.hasNext())
		{
			TreeNode child = childIterator.next().getValue();
			HierarchyNodeData childData = (HierarchyNodeData) child.getData();

			if (!childData.isMoved())
			{
				childData.setMovedOrDescendantOfMoved(false);
				resetChildNodesAttributes(child);
			}
		}
	}

	/**
	 * @return Data associated with the source tree node, whose migration to a
	 *         new location in the target hierarchy tree is represented by this
	 *         object.
	 */
	public HierarchyNodeData getSourceData()
	{
		HierarchyNodeData sourceData = (HierarchyNodeData) sourceTreeNode.getData();
		return sourceData;
	}

	/**
	 * @return Data associated with the parent of the source tree node, whose
	 *         migration to a new location in the target hierarchy tree is
	 *         represented by this object. The parent node represents the
	 *         superior producer.
	 */
	public HierarchyNodeData getSourceParentData()
	{
		TreeNode parentNode = sourceTreeNode.getParent();
		if (parentNode == null)
		{
			return null;
		}
		else
		{
			HierarchyNodeData sourceData = (HierarchyNodeData) parentNode.getData();
			return sourceData;
		}
	}

	/**
	 * @return Data associated with the target tree node, whose change is
	 *         represented by this object.
	 */
	public HierarchyNodeData getTargetData()
	{
		HierarchyNodeData targetData = (HierarchyNodeData) targetTreeNode.getData();
		return targetData;
	}

	/**
	 * @return Data associated with the parent of the target tree node, whose
	 *         change is represented by this object. The parent node represents
	 *         the superior producer.
	 */
	public HierarchyNodeData getTargetParentData()
	{
		TreeNode parentNode = targetTreeNode.getParent();
		if (parentNode == null)
		{
			return null;
		}
		else
		{
			HierarchyNodeData sourceData = (HierarchyNodeData) parentNode.getData();
			return sourceData;
		}
	}

	/**
	 * @return Current value of the property <em>taskOrder</em>.
	 */
	Integer getTaskOrder()
	{
		return taskOrder;
	}

	/**
	 * @param taskOrder
	 *        New value of the property <em>taskOrder</em>.
	 */
	void setTaskOrder(Integer taskOrder)
	{
		this.taskOrder = taskOrder;
	}

	/**
	 * @return Current value of the property <em>result</em>.
	 */
	public String getResult()
	{
		return result;
	}

	/**
	 * @param result
	 *        New value of the property <em>result</em>.
	 */
	public void setResult(String result)
	{
		this.result = result;
	}

	/**
	 * @return Current value of the property <em>message</em>.
	 */
	public String getMessage()
	{
		return message;
	}

	/**
	 * @param message
	 *        New value of the property <em>message</em>.
	 */
	public void setMessage(String message)
	{
		this.message = message;
	}

	/**
	 * @return Current value of the property <em>isSuccessfullyCompleted</em>.
	 */
	boolean isSuccessfullyCompleted()
	{
		return isSuccessfullyCompleted;
	}

	/**
	 * @param isSuccessfullyCompleted
	 *        New value of the property <em>isSuccessfullyCompleted</em>.
	 */
	void setSuccessfullyCompleted(boolean isSuccessfullyCompleted)
	{
		this.isSuccessfullyCompleted = isSuccessfullyCompleted;
	}
}
