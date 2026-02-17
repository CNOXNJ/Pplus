/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc.nodes;

/**
 * Class T043EBrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class T043EBrccNode extends ZLevelNode {

	/**
	 * Constructor T043EBrccNode
	 */

	public T043EBrccNode() {

		super();
		super.ageCol = "MAX_ISSUE_AGE";
		super.durCol = "MAX_DURATION";
		super.rateCol = "percent surrender load target";
		super.dur_hv = 9999;
		super.durInMonths = true;
	}

}
