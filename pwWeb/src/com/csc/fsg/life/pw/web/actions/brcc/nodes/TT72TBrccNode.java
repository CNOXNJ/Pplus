/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc.nodes;

/**
 * Class TT72TBrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TT72TBrccNode extends ZLevelNode {

	/**
	 * Constructor TT72TBrccNode
	 */

	public TT72TBrccNode() {

		super();

		super.rateCol = "premium per unit ";
		super.ageCol = "MAX_AGE";
		super.durCol = "MAX_DURATION";

	}

}
