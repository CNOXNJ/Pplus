/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc.nodes;

import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.io.*;

/**
 * Class BrccNode012_T74
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class BrccNode012_T74 extends MidLevelNode {

	/**
	 * Constructor BrccNode012_T74
	 */

	public BrccNode012_T74() {
	}

	/**
	 * Method triggerBrccNodeProcess
	 * 
	 * @throws Exception
	 */

	public void triggerBrccNodeProcess() throws Exception {

		String className = this.currTblID;

		int pos = className.indexOf("/");

		String splClass = className.substring(0, pos);
		String stdClass = className.substring(pos + 1);

		String[] splClassValues = iBrccUnit
		        .getFilterParameter(BrccConstants.SPL_CLASS);
		
		TableDescriptor td = null;
		Class tableClass = null;
		IBrccNode iBrcc = null;

		if (splClassValues.length > 0) {

			td = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(splClass);
			tableClass = Class.forName(BrccConstants.PACKAGE + td.getDDLName()
			        + "BrccNode");
			iBrcc = (IBrccNode) tableClass.newInstance();
			iBrcc.setCurrentNodeTblID(splClass);

		} else {

			td = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(stdClass);
			tableClass = Class.forName(BrccConstants.PACKAGE + td.getDDLName()
			        + "BrccNode");
			iBrcc = (IBrccNode) tableClass.newInstance();
			iBrcc.setCurrentNodeTblID(stdClass);

		}

		iBrcc.setNextNodeTblID(this.nextTblID);
		iBrcc.setUnitHandle(this.iBrccUnit);
		iBrcc.triggerBrccNodeProcess();

	}

}
