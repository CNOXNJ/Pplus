/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.wizards;

/**
 * Class WizardManagerFactory
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class WizardManagerFactory {

	public static final String LOB = "T008X";

	public static final String DBW = "T018X";

	public static final String PAC = "T016X";

	public static final String IRU = "T025X";

	public static final String IRT = "T060X";

	public static final String FND = "T009X";

	public static final String ASU = "T026X";

	public static final String UAM = "TW66X"; // update allocation model

	public static final String UAF = "T010X"; // update available funds

	/**
	 * Method getWizardManager
	 * 
	 * @param tabid
	 * @return
	 */

	public static WizardManager getWizardManager(String tabid) {

		WizardManager wm = null;

		if (tabid.equals(LOB)) {
			wm = new LOBWizardManager();

		} else if (tabid.equals(IRU)) {
			wm = new IRUWizardManager();

		} else if (tabid.equals(PAC)) {
			wm = new PACWizardManager();

		} else if (tabid.equals(IRT)) {
			wm = new IRTWizardManager();

		} else if (tabid.equals(FND)) {
			wm = new FundWizardManager();

		} else if (tabid.equals(ASU)) {
			wm = new ASUWizardManager();

		} else if (tabid.equals(DBW)) {
			wm = new DBWizardManager();

		} else if (tabid.equals(UAM)) {
			wm = new UAMWizardManager();

		} else if (tabid.equals(UAF)) {
			wm = new UAFWizardManager();
		}

		return wm;
	}

}
