/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.action;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import org.apache.commons.logging.Log;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.util.CscModalDialog;

/**
 * Class ActionClientLogging
 */
/* Modifications: ENH961 */

public class ActionClientLogging extends AbstractAction {

	private static Log log = PWClientLogManager.getLog();

	Component _parent;

	/**
	 * Constructor ActionClientLogging
	 * 
	 * @param text
	 * @param logo
	 * @param parent
	 * @param user
	 */

	public ActionClientLogging(String text, Component parent) {

		super(text);
		_parent = parent;
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {
		log.trace("ActionClientLogging: actionPerformed");

		Object[] possibleValues = { "OFF", "ERROR", "WARN", "INFO", "DEBUG",
		        "TRACE" };
		Object selectedValue = CscModalDialog.selectOne("Please select the client logging level",
				"Client Logging Level", possibleValues, PWClientLogManager.getLevel());
		if (selectedValue != null)
			PWClientLogManager.setLevel(selectedValue.toString());
	}
}
