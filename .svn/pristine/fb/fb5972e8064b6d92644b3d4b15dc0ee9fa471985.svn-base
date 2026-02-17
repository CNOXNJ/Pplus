/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.menu;

import java.util.*;
import javax.swing.Action;
import com.csc.fsg.life.pw.client.*;

/* Modifications: T0091 */

/**
 * Class FileMenu
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class FileMenu {

	/**
	 * Constructor FileMenu
	 * 
	 * @param applet
	 * @param actions
	 */

	public FileMenu(ProductWizardApplet applet, ArrayList<Action> actions) {

		applet._menuFileImport
		        .add(applet.getAction(AppletConstants.BPC_IMPORT));
		if (!ClientConfig.getInstance().isCompDesigner())
			new ImportProductMenu(applet, actions);
		
		applet._menuFile.add(applet._menuFileImport);
		applet._menuFile.add(applet.getAction(AppletConstants.BPC_EXPORT));
		applet._menuFile.add(applet.getAction(AppletConstants.BPC_SAVE));
		applet._menuFile.add(applet.getAction(AppletConstants.BPC_EXIT));
	}
}
