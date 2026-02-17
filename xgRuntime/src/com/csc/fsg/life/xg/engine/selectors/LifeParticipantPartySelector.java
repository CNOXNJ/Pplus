package com.csc.fsg.life.xg.engine.selectors;

import java.util.*;

import javax.swing.tree.TreeNode;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.api.IXGSelector;
import com.csc.fsg.life.xg.engine.core.NodeSelector;
import com.csc.fsg.life.xg.exceptions.XGException;

/**
 * The Class LifeParticipantPartySelector.
 */
public class LifeParticipantPartySelector extends BaseSelector implements
		IXGSelector {

	private static final Log log = LogFactory.getLog(LifeParticipantPartySelector.class);

	/**
	 * This selector gets the Acord Party object from the LifeParticipant
	 * object. It does this via the LifeParticipant\@PartyID -> Party\@id
	 * 
	 * @param sourceNode The current source node to base the selection on.
	 * @return the list
	 * @throws XGException the XG exception
	 */
	public List<TreeNode> select(TreeNode sourceNode) throws XGException {

		if (log.isDebugEnabled()) {
			log.debug("Executing LifeParticipantPartySelector...");
		}

		// Get the related object id
		String relatedObjectId = getAttributeValue(sourceNode, "@PartyID");
		if (relatedObjectId == null) {
			if (log.isDebugEnabled()) {
				log.debug("RelatedObjectId is Null");
			}
			throw new XGException(
					"LifeParticipantParySelector: No PartyID attribute found on source node: ");
		}

		// Get the olife object.
		TreeNode olife = getOLife(sourceNode);

		// Find all party element children of olife.
		List<TreeNode> partyList = NodeSelector.selectNodes(olife, "/TXLife/TXLifeRequest/OLifE/Party");
		if (partyList == null) {
			throw new XGException(
					"LifeParticipantParySelector: party not possible under olife - what's up?");
		}
		if (log.isDebugEnabled()) {
			log.debug("partyList size: " + partyList.size());
		}

		// Iterate over party objects until the one with the id is found.
		List<TreeNode> selectedList = new ArrayList<TreeNode>();
		TreeNode matchingParty = findNodeWithAttrValue(partyList, "@id", relatedObjectId);
		if (matchingParty != null) {
			selectedList.add(matchingParty);
		}
		if (log.isDebugEnabled()) {
			log.debug("SelectedList size: " + selectedList.size());
		}
		return selectedList;
	}
}
