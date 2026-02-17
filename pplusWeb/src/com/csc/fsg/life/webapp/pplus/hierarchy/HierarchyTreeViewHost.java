package com.csc.fsg.life.webapp.pplus.hierarchy;

import java.io.*;
import java.util.*;

import org.richfaces.model.*;

import com.csc.fsg.life.context.*;

/**
 * This interface represents a contract, which must be fulfilled by the object
 * used to store data shared by instances of <em>HierarchyTreeView</em> in
 * Hierarchy Management page.
 */
interface HierarchyTreeViewHost
	extends Serializable
{
	/**
	 * @return Current instance of user context.
	 */
	UserContext getUserContext();

	/**
	 * @return Current value of the property <em>companyCode</em>.
	 */
	String getCompanyCode();

	/**
	 * @return Current value of the property <em>effectiveDate</em>.
	 */
	Date getEffectiveDate();

	/**
	 * Perform hierarchy downline search for the node corresponding to the given
	 * <em>producerId</em>, and <em>producerProfile</em>.<br>
	 * Then use the returned data rows to build a list of hierarchy tree nodes,
	 * and attach each of the new nodes to the list of children of
	 * <em>sourceNode</em>.
	 * 
	 * @param sourceNode
	 *        The node in the tree model, which corresponds to the UI element,
	 *        which triggered the search request.
	 * 
	 * @param producerId
	 *        Id of the producer, for whom the search is performed.
	 * 
	 * @param producerProfile
	 *        Profile of the producer, for whom the search is performed.
	 */
	void downlineSearch(TreeNode sourceNode, String superiorProducerId, String superiorProducerProfile);

	/**
	 * @return A collection of all nodes in the source hierarchy tree, which had
	 *         their checkboxes checked the last time the <em>Copy</em> button
	 *         was pressed.
	 */
	Collection<TreeNode> getSourceTreeCheckedNodes();

	/**
	 * @return The history information associated with move of <em>node</em>
	 *         from source to target hierarchy tree.
	 */
	HierarchyChange getChangeHistory(TreeNode node);

	/**
	 * Clear any highlights left over from a <em>Locate</em> operation in both
	 * hierarchy trees.
	 */
	void clearAllLocationHighlights();

	/**
	 * Save the given <em>change</em> to be used later to support functions
	 * associated with <em>Undo</em>, <em>Show All Moves</em>, and
	 * <em>Process</em> buttons.
	 * 
	 * @param change
	 *        The change to be saved.
	 */
	void saveChange(HierarchyChange change);
}
