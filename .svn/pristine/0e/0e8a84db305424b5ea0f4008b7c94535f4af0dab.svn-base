/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.plaf.basic.*;

import com.csc.fsg.life.pw.client.util.WizardCustomDocument;

/**
 * The editor for combo boxes NOTE: this is used with real JComboBox(s)
 */

// WMA TT SPR# 618 - Refactored to remove warning message and use custom
// document.
public class WizComboBoxEditor extends BasicComboBoxEditor {
	private WizardCustomDocument _doc;

	/**
	 * Constructor WizComboBoxEditor
	 */

	public WizComboBoxEditor(boolean caps, int maxLen) {

		super();
		editor = new JTextField("", 9);
		editor.setBorder(LineBorder.createGrayLineBorder());
		_doc = new WizardCustomDocument(WizardCustomDocument.ALPHANUMERIC_DATA,
		        16, caps);
		editor.setDocument(_doc);
	}

	/**
	 * Method setItem
	 * 
	 * @param anObject
	 */

	public void setItem(Object anObject) {
		String selection = (String) anObject;
		if (selection != null) {
			editor.setText(selection);
		} else {
			editor.setText("");
		}
	}
}
