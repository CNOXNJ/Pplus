/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.action;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.ClientConfig;
import com.csc.fsg.life.pw.client.util.CscModalDialog;

import java.awt.event.*;
import javax.swing.*;

/**
 * Class ActionAbout
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */
/* Modifications: ENH961 */

public class ActionAbout extends AbstractAction {

	String _user;

	ImageIcon _logo;

	ProductWizardApplet _parent;

	/**
	 * Constructor ActionAbout
	 * 
	 * @param text
	 * @param logo
	 * @param parent
	 * @param user
	 */

	public ActionAbout(String text, ImageIcon logo, ProductWizardApplet parent,
	        String user) {

		super(text);
		_logo = logo;
		_parent = parent;
		_user = user;
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {

		Runtime rt = Runtime.getRuntime();
		StringBuffer sb = new StringBuffer(256);

		
		String productName = ClientConfig.getInstance().getProductName();
		String productVersion = ClientConfig.getInstance().getProductVersion();

		sb.append(productName);
		sb.append(" ").append(productVersion).append("\n");
		sb.append("Copyright \251 2009 CSC\n");
		sb.append(com.csc.fsg.life.pw.common.util.ProductWizardVersion
		        .getVersionString()
		        + "\n");
		sb.append("Free Memory: ");
		sb.append(rt.freeMemory());
		sb.append("\nTotal Memory: ");
		sb.append(rt.totalMemory());
		sb.append("\nUser ID: ");
		sb.append(_user);

		sb.append("\n\nUses JCalendar\n");
		sb.append("\251 Kai Toedter 1999 - 2004\n");
		sb.append("Licensed under the GNU Lesser General Public License");

		CscModalDialog.showInfo(sb.toString(),  "About Compensation Designer");
	}
}
