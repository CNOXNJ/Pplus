/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.awt.*;
import javax.swing.*;

/* Modifications: ENH961 */

/**
 * Class CscIntegerRenderer
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class CscIntegerRenderer extends CscTableColorRenderer {

	private ImageIcon _errorIcon;

	/**
	 * Constructor CscIntegerRenderer
	 */

	public CscIntegerRenderer() {
		super();
	}

	/**
	 * Constructor CscIntegerRenderer
	 * 
	 * @param tooltip
	 */

	public CscIntegerRenderer(String tooltip) {

		this();
		defaultToolTip = tooltip;
	}

	/**
	 * Method setErrorIcon
	 * 
	 * @param errorIcon
	 */

	public void setErrorIcon(ImageIcon errorIcon) {
		_errorIcon = errorIcon;
	}

	/**
	 * Method setValue
	 * 
	 * @param obj
	 */

	protected void setValue(Object obj) {

		if ((obj != null) && (obj instanceof CscInteger)) {
			setText(((CscInteger) obj).toString());
			// setHorizontalAlignment(SwingConstants.RIGHT);

			String error = ((IError) obj).getErrorMessage();

			if (error != null) {
				setIcon(_errorIcon);
			} else {
				setIcon(null);
			}
		} else {
			super.setValue(obj);
		}
	}

	public Component getTableCellRendererComponent(JTable table, Object obj,
	        boolean isSelected, boolean hasFocus, int row, int col) {
		Component c = super.getTableCellRendererComponent(table, obj,
		        isSelected, hasFocus, row, col);

		if (table instanceof VerticalTable)
			setHorizontalAlignment(SwingConstants.LEFT);
		else
			setHorizontalAlignment(SwingConstants.RIGHT);

		return c;
	}
}
