/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi;

import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;

import javax.swing.JComboBox;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.tree.CscTreeNode;
import com.csc.fsg.life.pw.client.util.CscModalDialog;

/**
 * Class ActionProject
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */
/* Modifications: ENH961 */

public class ActionProject implements ItemListener {

	boolean _removeBlankItem = true;

	String _previousItem = "";

	ProductWizardApplet _applet;

	private static Log _log = PWClientLogManager.getLog();

	EnvironmentFrame _ef;

	/**
	 * Constructor ActionProject
	 * 
	 * @param text
	 * @param ef
	 * @param applet
	 */

	public ActionProject(String text, EnvironmentFrame ef,
	        ProductWizardApplet applet) {

		// super(text);
		_ef = ef;
		_applet = applet;

	}

	/**
	 * Method itemStateChanged
	 * 
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) {

		if ((e != null) && (e.getStateChange() == ItemEvent.SELECTED)) {
			JComboBox cb = (JComboBox) e.getSource();

			String newItem = ((String) cb.getSelectedItem()).trim()
			        .toUpperCase();

			if (newItem.length() > 16) {
				CscModalDialog.showInfo("Project Name cannot exceed 16 characters", "Error");
				cb.setSelectedItem("");
				return;
			}

			// WMA TT SPR# 530 - Clearing project name should disable tree
			// editing.
			if (newItem.length() == 0) {
				removeBlankItem(cb);
				_ef.setProject(null);
				_ef.setViewMode(_applet.getViewMode());
			} else {
				_ef.setProject(newItem);
			}

			if (newItem.equalsIgnoreCase(_previousItem)) {
				return;
			}

			if (_removeBlankItem) {
				_removeBlankItem = false;
				removeBlankItem(cb);
			}

			_log.debug("previousItem: '" + _previousItem + "'");
			_log.debug("newItem: '" + newItem + "'");

			_previousItem = newItem;

			boolean addIt = true;
			int items = cb.getItemCount();

			for (int i = 0; i < items; i++) {
				String s = (String) cb.getItemAt(i);

				if (s.equalsIgnoreCase(newItem)) {
					addIt = false;
					break;
				}
			}

			if (addIt) {
				cb.addItem(newItem.toUpperCase());
			}

			// rebuild the Edit-Tree menu
			try {
				CscTree tree = _ef.getTree();
				CscTreeNode node = tree.getSelectedNode();

				if (node != null && !_ef._isEntireTableFilter) {
					tree.buildMenuEditTree(node);
				}
			} catch (Exception ex) {
				_log.error(ex.getMessage(), ex);
			}
		}
	}

	private boolean removeBlankItem(JComboBox cb) {

		int items = cb.getItemCount();

		for (int i = 0; i < items; i++) {
			String s = ((String) cb.getItemAt(i)).trim();

			if (s.length() == 0) {
				cb.removeItemAt(i);
				return false;
			}
		}

		return true;
	}
}
