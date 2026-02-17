/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc.nodes;

import com.csc.fsg.life.pw.common.util.BrccConstants;
import com.csc.fsg.life.pw.web.io.TableDescriptor;

/**
 * Class BrccNode019_020
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class BrccNode019_020 extends MidLevelNode {

	/**
	 * Constructor BrccNode019_020
	 */

	public BrccNode019_020() {
	}

	/**
	 * Method triggerBrccNodeProcess
	 * 
	 * @throws Exception
	 */

	public void triggerBrccNodeProcess() throws Exception {

		String className = this.currTblID;
		int pos = className.indexOf("/");

		String pytClass = className.substring(0, pos);
		String tgtClass = className.substring(pos + 1);

		
		TableDescriptor td = null;
		Class tableClass = null;
		IBrccNode iBrcc = null;

		boolean targetPlan = iBrccUnit.getTargetPlan();

		if (targetPlan) {
			td = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(tgtClass);
			tableClass = Class.forName(BrccConstants.PACKAGE + td.getDDLName()
			        + "BrccNode");
			iBrcc = (IBrccNode) tableClass.newInstance();
			iBrcc.setCurrentNodeTblID(tgtClass);
		} else {
			td = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(pytClass);
			tableClass = Class.forName(BrccConstants.PACKAGE + td.getDDLName()
			        + "BrccNode");
			iBrcc = (IBrccNode) tableClass.newInstance();
			iBrcc.setCurrentNodeTblID(pytClass);
		}

		iBrcc.setUnitHandle(this.iBrccUnit);
		iBrcc.triggerBrccNodeProcess();
	}

}
