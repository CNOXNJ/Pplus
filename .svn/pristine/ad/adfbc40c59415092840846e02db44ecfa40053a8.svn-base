package com.csc.fsg.life.webapp.pplus.hierarchy;

import java.util.*;

import org.richfaces.model.*;

/**
 * This class provides a wrapper around the Collection <em>elements</em>. The
 * wrapper facilitates basic operations used by the Hierarchy Management page to
 * manipulate hierarchy tree nodes.<br>
 * Each hierarchy tree node is associated with a unique key. This key must be
 * unique in order to support rendering of the rich tree control. However, it
 * makes the native methods <em>equals</em> and <em>hash</em> useless when
 * comparing key instances, which are equivalent from the business point of view
 * (matching company code, agent id, etc.) Methods in this class provide an
 * alternative approach.
 */
class HierarchyNodeCollection
{
	private Collection<TreeNode> elements = new ArrayList<TreeNode>();

	/**
	 * Add <em>node</em> to <em>elements</em>.<br>
	 * If an element with key matching at business level already exists in
	 * <em>elements</em>, then <em>node</em> will replace it.<br>
	 * If <em>node</em> is null, it will be ignored.
	 */
	void add(TreeNode node)
	{
		if (node != null)
		{
			HierarchyNodeData data = (HierarchyNodeData) node.getData();
			remove(data.getNodeKey());
			elements.add(node);
		}
	}

	/**
	 * Return an element, whose key matches the given <em>key</em> at business
	 * level.
	 */
	TreeNode get(HierarchyNodeKey key)
	{
		for (TreeNode element : elements)
		{
			HierarchyNodeData data = (HierarchyNodeData) element.getData();
			if (data.getNodeKey().equalsAtBusinessLevel(key))
				return element;
		}

		return null;
	}

	/**
	 * Return a flag indicating whether an element with key matching the
	 * supplied <em>nodeKey</em> at business level, exists in this collection.
	 */
	boolean contains(HierarchyNodeKey nodeKey)
	{
		for (TreeNode element : elements)
		{
			HierarchyNodeData data = (HierarchyNodeData) element.getData();
			if (data.getNodeKey().equalsAtBusinessLevel(nodeKey))
				return true;
		}

		return false;
	}

	/**
	 * Remove all elements, whose keys match the given <em>key</em> at business
	 * level.
	 */
	private void remove(HierarchyNodeKey key)
	{
		Collection<TreeNode> matchingElements = new ArrayList<TreeNode>();

		for (TreeNode element : elements)
		{
			HierarchyNodeData data = (HierarchyNodeData) element.getData();
			if (data.getNodeKey().equalsAtBusinessLevel(key))
				matchingElements.add(element);
		}

		elements.removeAll(matchingElements);
	}
}
