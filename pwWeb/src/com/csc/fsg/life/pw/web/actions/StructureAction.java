package com.csc.fsg.life.pw.web.actions;

import java.util.*;

import com.csc.fsg.life.pw.common.*;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.io.*;

/* Modifications: T0091, ENH962 */
// ENH962 - rewrite to send new StructureTableCache (by product prefix and plan type)

public class StructureAction extends BaseAction {

	public void process(IRequest reqObj, IResponse out) throws Exception {
		out.setContentType("text/tab-separated-values");
		StringBuffer sb = new StringBuffer(600);
		StructureTableCache instance = StructureTableCache.getInstance();
		HashMap<String, Vector<StructureNode>> allNodes = instance.getAllNodes();

		Iterator<String> iter = allNodes.keySet().iterator();
		while (iter.hasNext()) // for each product prefix / plan type pair
		{
			String prefixAndPlanType = iter.next();
			sb.append(prefixAndPlanType).append("\n");

			Vector<StructureNode> nodes = allNodes.get(prefixAndPlanType);
			for ( StructureNode node : nodes ) {
				sb.append(node.toStream()).append("\n");
			}

			if ( iter.hasNext() )
				sb.append("|"); // to separate groups
		}
		out.print(sb.toString());

	}

}
