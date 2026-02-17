package com.csc.fsg.life.xg.engine.selectors;

import java.util.*;

import javax.swing.tree.TreeNode;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.api.IXGSelector;
import com.csc.fsg.life.xg.engine.core.NodeSelector;
import com.csc.fsg.life.xg.exceptions.XGException;

/**
 * The Class BaseCoverageProducerSelector.
 */
public class BaseCoverageProducerSelector extends BaseSelector implements
		IXGSelector {

	private static final Log log = LogFactory.getLog(BaseCoverageProducerSelector.class);
	private final String classname = "BaseCoverageProducerSelector";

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

		// Get the producerGroupCode
		String producerGroupCode = getAttributeValue(sourceNode, "@ProducerGroupCode");
		if (producerGroupCode == null) {
			throw new XGException(classname
					+ ": No ProducerGroupCode attribute found on source node: ");
		}

		TreeNode baseCoverages = getCoverageOrCoverageOption(sourceNode);

		// Find all Relation element children of olife.
		List<TreeNode> relationList = NodeSelector.selectNodes(baseCoverages, "/ULHolding/Producers/Producers.UlProducerDetailTrx/Producer_Detail");
		if (relationList == null) {
			throw new XGException(classname + ": Relation not found");
		}
		if (log.isDebugEnabled()) {
			log.debug("relationList size: " + relationList.size());
		}

		// Iterate over Relation objects to find all the ones with the matching
		// id.
		List<TreeNode> selectedList = new ArrayList<TreeNode>();
		List<TreeNode> matchingRelations = findNodesWithAttrValue(relationList, "@Producer_Group_Code", producerGroupCode);
		if (matchingRelations != null) {
			selectedList.addAll(matchingRelations);
		}
		if (log.isDebugEnabled()) {
			log.debug("SelectedList size: " + selectedList.size());
		}

		return selectedList;
	}

	/**
	 * Gets the coverage or coverage option.
	 * 
	 * @param sourceNode the source node
	 * @return the coverage or coverage option
	 * @throws XGException the XG exception
	 */
	public TreeNode getCoverageOrCoverageOption(TreeNode sourceNode)
			throws XGException {

		return getSelectorParent(sourceNode, "Coverages");
	}
}
