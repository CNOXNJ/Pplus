/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import javax.swing.*;

/* Modifications: ENH961 */

/**
 * Class CscStringRenderer
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class CscStringRenderer extends CscTableColorRenderer {
	private ImageIcon _errorIcon;

	// private static Border _noFocusBorder = new EmptyBorder( 1, 2, 1, 2 );

	/**
	 * Constructor CscStringRenderer
	 */

	public CscStringRenderer() {
		super();
	}

	/**
	 * Constructor CscStringRenderer
	 * 
	 * @param tooltip
	 */

	public CscStringRenderer(String tooltip) {

		this();
		defaultToolTip = tooltip;
	}

	/**
	 * Method setValue
	 * 
	 * @param obj
	 */

	protected void setValue(Object obj) {

		if ((obj != null) && (obj instanceof CscString)) {
			setText(((CscString) obj).toString());
			setHorizontalAlignment(SwingConstants.LEFT);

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

	/**
	 * Method setErrorIcon
	 * 
	 * @param errorIcon
	 */

	public void setErrorIcon(ImageIcon errorIcon) {
		_errorIcon = errorIcon;
	}

	/*
	 * public Component getTableCellRendererComponent( JTable table, Object obj,
	 * boolean isSelected, boolean hasFocus, int row, int col ) { Component c =
	 * super.getTableCellRendererComponent( table, obj, isSelected, hasFocus,
	 * row, col ); if( ( obj != null ) && obj instanceof CscString ) { setText( (
	 * (CscString) obj).toString() ); setHorizontalAlignment(
	 * SwingConstants.LEFT ); setBackground( isSelected && !hasFocus ?
	 * table.getSelectionBackground() : table.getBackground() ); setForeground(
	 * isSelected && !hasFocus ? table.getSelectionForeground() :
	 * table.getForeground() ); setFont( table.getFont() ); setBorder( hasFocus ?
	 * UIManager.getBorder( "Table.focusCellHighlightBorder" ) : _noFocusBorder ); }
	 * else { setText( ( obj == null ) ? "" : obj.toString() ); } return c; }
	 */

}
