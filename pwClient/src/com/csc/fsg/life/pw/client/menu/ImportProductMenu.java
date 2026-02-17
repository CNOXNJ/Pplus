/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.menu;

import java.util.*;

import javax.swing.Action;

import com.csc.fsg.life.pw.client.AppletConstants;
import com.csc.fsg.life.pw.client.ProductWizardApplet;

/* Modifications: T0091, WMABASEIXI-4737 */

/**
 * Class ImportProductMenu
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ImportProductMenu {

	/**
	 * Constructor ImportProductMenu
	 * 
	 * @param applet
	 * @param actions
	 */

	public ImportProductMenu(ProductWizardApplet applet, ArrayList<Action> actions) {

		applet._menuFileImport.add(applet
		        .getAction(AppletConstants.BPC_IMPORT_DECLARED_RATES));
		applet._menuFileImport.add(applet
		        .getAction(AppletConstants.BPC_IMPORT_ANNUAL_STMT_RATES));
		applet._menuFileImport.add(applet
		        .getAction(AppletConstants.BPC_IMPORT_RESERVE_RATES));
	}
}
