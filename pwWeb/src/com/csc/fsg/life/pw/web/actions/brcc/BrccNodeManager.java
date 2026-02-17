/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc;


import com.csc.fsg.life.pw.common.util.BrccConstants;
import com.csc.fsg.life.pw.web.actions.brcc.nodes.IBrccNode;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.TableDescriptor;

/**
 * Class BrccNodeManager
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class BrccNodeManager {

	private static BrccNodeManager _instance;

	private BrccNodeManager() {
	}

	/**
	 * Method getInstance
	 * 
	 * @return
	 */

	public static BrccNodeManager getInstance() {

		if (_instance == null) {
			_instance = new BrccNodeManager();
		}

		return (_instance);
	}

	/**
	 * Method getBrccNode
	 * 
	 * @param tableId
	 * @return
	 * @throws Exception
	 */

	public IBrccNode getBrccNode(String envId,String tableId) throws Exception {

		IBrccNode iBrccNode = null;

	
			Class tableClass = null;

			if ((tableId.indexOf("/") == -1) && (tableId.indexOf("&") == -1)) {
	
				TableDescriptor td = EnvironmentManager.getInstance()
							.getEnvironment(envId).getTableDescMgr().getTableDescriptor(tableId);

				tableClass = Class.forName(BrccConstants.PACKAGE
				        + td.getDDLName() + "BrccNode");

			} else if (tableId.indexOf("&") == -1) {
				tableId = tableId.replace('/', '_');
				tableClass = Class.forName(BrccConstants.PACKAGE + "BrccNode"
				        + tableId);

			} else {
				tableId = tableId.replace('&', '_');
				tableClass = Class.forName(BrccConstants.PACKAGE + "BrccNode"
				        + tableId);

			}

			iBrccNode = (IBrccNode) tableClass.newInstance();

		
		return iBrccNode;

	}

}
