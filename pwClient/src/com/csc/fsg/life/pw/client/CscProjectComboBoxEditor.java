/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.*;

import com.csc.fsg.life.pw.client.util.WizardCustomDocument;

/**
 * The CSC editor for editable combo boxes NOTE: this is used with real
 * JComboBox(s)
 */

public class CscProjectComboBoxEditor extends BasicComboBoxEditor {

	private WizardCustomDocument _doc;

	/**
	 * Constructor CscComboBoxEditor1
	 */

	public CscProjectComboBoxEditor() {

		super();
		editor = new JTextField("", 9);
		editor.setBorder(LineBorder.createGrayLineBorder());
		// WMA TT SPR# 58, 618
		_doc = new WizardCustomDocument(WizardCustomDocument.PROJECTNAME, 16,
		        true);
		editor.setDocument(_doc);
	}

	/**
	 * Method setItem
	 * 
	 * @param anObject
	 */

	public void setItem(Object anObject) {

		if (anObject != null) {
			editor.setText(anObject.toString().toUpperCase());
		} else {
			editor.setText("");
		}
	}
}
