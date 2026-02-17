/*
 * Created on Jan 13, 2005 To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package com.csc.fsg.life.pw.client.table;

import java.awt.event.*;
import javax.swing.*;

import com.csc.fsg.life.pw.client.util.CscModalDialog;

/* Modifications: CCCV-E552 */
// CCCV-E552 - remove constructor with JTestText argument

/**
 * @author mgandham To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
/* Modifications: ENH961 */

public class CscBaseCellEditor extends DefaultCellEditor {
	public CscBaseCellEditor(JCheckBox arg0) {
		super(arg0);
	}

	public CscBaseCellEditor(JComboBox arg0) {
		super(arg0);
	}

	public CscBaseCellEditor(JTextField tField) {
		super(tField);
		setEscapeAction(tField);
	}

	protected void errorDialog(String error) {
		CscModalDialog.showError(error, "Invalid Data Error");
	}

	/**
	 * Creates and binds Action object for handling Esc key press.
	 * 
	 * @param JTextField
	 *            text
	 */
	protected void setEscapeAction(JTextField text) {
		ActionMap aMap = text.getActionMap();
		aMap.put("Escaped", new EscapeAction());
		InputMap iMap = text.getInputMap(JComponent.WHEN_FOCUSED);
		iMap.put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "Escaped");
	}

	/**
	 * This class encapsulates logic used to perform action when Esc key is
	 * pressed.
	 */
	private class EscapeAction extends AbstractAction {
		/**
		 * Constructor.
		 */
		public EscapeAction() {
			super("Escaped");
		}

		/**
		 * Respond to the event e.
		 * 
		 * @param e.
		 */
		public void actionPerformed(ActionEvent e) {
			cancelCellEditing();
		}
	}

}
