package com.csc.fsg.life.xg.engine.selectors;

import java.util.*;

import javax.swing.tree.TreeNode;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.api.IXGSelector;
import com.csc.fsg.life.xg.engine.core.NodeSelector;
import com.csc.fsg.life.xg.exceptions.XGException;

/**
 * The Class CoverageRelationSelector.
 */
public class CoverageRelationSelector extends BaseSelector implements
		IXGSelector {

	private static final Log log = LogFactory.getLog(CoverageRelationSelector.class);

	/**
	 * This selector gets the Acord Relation objects from the Coverage object .
	 * It does this via the Coverage\@id -> Relation\@OriginatingObjectID
	 * 
	 * @param sourceNode The current source node to base the selection on.
	 * @return the list
	 * @throws XGException the XG exception
	 */
	public List<TreeNode> select(TreeNode sourceNode) throws XGException {
		log.debug("Executing CoverageRelationSelector...");

		// Get the id
		String id = getAttributeValue(sourceNode, "@id");
		if (id == null) {
			if (log.isDebugEnabled()) {
				log.debug("@id is Null");
			}
			throw new XGException(
					"CoverageRelationSelector: No id attribute found on source node: ");
		}

		// Get the olife object.
		TreeNode olife = getOLife(sourceNode);

		// Find all Relation element children of olife.
		List<TreeNode> relationList = NodeSelector.selectNodes(olife, "/TXLife/TXLifeRequest/OLifE/Relation");
		if (relationList == null) {
			throw new XGException(
					"CoverageRelationSelector: Relation not found");
		}
		if (log.isDebugEnabled()) {
			log.debug("relationList size: " + relationList.size());
		}

		// Iterate over Relation objects to find all the ones with the matching
		// id.
		List<TreeNode> selectedList = new ArrayList<TreeNode>();
		List<TreeNode> matchingRelations = findNodesWithAttrValue(relationList, "@OriginatingObjectID", id);
		if (matchingRelations != null) {
			selectedList.addAll(matchingRelations);
		}
		if (log.isDebugEnabled()) {
			log.debug("SelectedList size: " + selectedList.size());
		}
		return selectedList;
	}
}
