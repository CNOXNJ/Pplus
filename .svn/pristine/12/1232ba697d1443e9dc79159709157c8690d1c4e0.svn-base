/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.tree;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.util.Actions;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.HttpComm;
import com.csc.fsg.life.pw.common.StructureNode;

/* Modifications: T0091, ENH961, ENH962 */
// ENH962 - rewrite to parse new structure of node stream
//    (by product prefix and plan type).  Also remove inverse hash.

/**
 * Class NodeCreator
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class NodeCreator {

	private HttpComm httpComm;

	private static Log _log = PWClientLogManager.getLog();

	private ProductWizardApplet parent;

	/**
	 * Constructor NodeCreator
	 * 
	 * @param httpComm
	 */

	public NodeCreator(ProductWizardApplet parent) {
		this.parent = parent;
		this.httpComm = parent.getHttpComm();
	}

	public HashMap<String, List<StructureNode>> getStructureNodes() {

		StringBuffer sb = new StringBuffer();
		HashMap<String, List<StructureNode>> allNodes = null;

		try {
			httpComm.addFormParameter(Actions.ACTION, Actions.StructureAction);
			int returnCode = httpComm.postForm(sb, false);

			if (returnCode == 200) {
				allNodes = createNodes(sb);
				// rpy
			} else{
				CscModalDialog.handleErrorResponse(returnCode, httpComm, "Action Error");
			}
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			allNodes = null;
			CscModalDialog.showError("Error getting table structure", "Communication Error");
		}
		
		return allNodes;
	}

	private HashMap<String, List<StructureNode>> createNodes(StringBuffer sb) throws Exception {

		HashMap<String, List<StructureNode>> allNodes = new HashMap<String, List<StructureNode>>();

		String[] groupTokens = sb.toString().split("\\|");
		for ( String groupToken : groupTokens ) {
			String[] nodesTokens = groupToken.split("\\n");
			String prefixAndPlanType = nodesTokens[0];
			List<StructureNode> nodes = new ArrayList<StructureNode>();
			for (int i=1; i < nodesTokens.length; i++) {
				StructureNode node = new StructureNode(nodesTokens[i]);
				nodes.add(node);
			}
			allNodes.put(prefixAndPlanType, nodes);
		}
		return allNodes;
	}
}
