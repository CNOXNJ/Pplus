/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc.nodes;

/**
 * Class T034EBrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class T034EBrccNode extends ZLevelNode {

	/**
	 * Constructor T034EBrccNode
	 */

	public T034EBrccNode() {

		super();
		super.ageCol = "MAX_ISSUE_AGE";
		super.durCol = "MAX_DURATION";
		super.rateCol = "charge per unit of coverage";
		super.dur_hv = 9999;
		super.durInMonths = true;

	}

}
