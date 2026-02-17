package com.csc.fsg.life.xg.engine.selectors;

import java.util.*;

import javax.swing.tree.TreeNode;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.api.IXGSelector;
import com.csc.fsg.life.xg.engine.core.NodeSelector;
import com.csc.fsg.life.xg.exceptions.XGException;

/**
 * The Class ArrSubAcctSelector.
 */
public class ArrSubAcctSelector extends BaseSelector implements IXGSelector {

	private static final Log log = LogFactory.getLog(ArrSubAcctSelector.class);

	/**
	 * Perform the selection. The selector should always return a list, it may
	 * be empty if nothing is selected.
	 * 
	 * @param sourceNode The current source node to base the selection on.
	 * @return the list
	 * @throws XGException the XG exception
	 */
	public List<TreeNode> select(TreeNode sourceNode) throws XGException {

		log.debug("Executing subaccountSelector...");

		// Get the sub account id
		String subAcctId = getAttributeValue(sourceNode, "@SubAcctID");
		if (subAcctId == null) {
			if (log.isDebugEnabled()) {
				log.debug("SubAcctId is Null");
			}
			throw new XGException(
					"ArrSubAccountSelector: No SubAcctId attribute found on source node: ");
		}

		// Get the subAccount object.
		TreeNode subAccount = getSelectorParent(sourceNode, "Holding");

		// Find all subaccount element children of investment.
		List<TreeNode> subAcctList = NodeSelector.selectNodes(subAccount, "TXLife/TXLifeRequest/OLifE/Holding/Investment/SubAccount");
		if (subAcctList == null) {
			throw new XGException(
					"ArrSubAccountSelector: SubAccount not possible under Investment.");
		}

		if (log.isDebugEnabled()) {
			log.debug("subAcctList size: " + subAcctList.size());
		}

		// Iterate over subaccount objects until the one with the id is found.
		List<TreeNode> selectedList = new ArrayList<TreeNode>();
		TreeNode matchingSubAcct = findNodeWithAttrValue(subAcctList, "@Id", subAcctId);
		if (matchingSubAcct != null) {
			selectedList.add(matchingSubAcct);
		}
		if (log.isDebugEnabled()) {
			log.debug("SelectedList size: " + selectedList.size());
		}
		return selectedList;
	}
}
