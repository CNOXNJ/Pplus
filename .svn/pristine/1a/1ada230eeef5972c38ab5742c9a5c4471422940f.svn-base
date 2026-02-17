/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;
import javax.swing.border.*;

/**
 * Class CscBooleanRenderer
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class CscBooleanRenderer extends JCheckBox implements
        TableCellRenderer {

	private static Border _noFocusBorder = new EmptyBorder(1, 1, 1, 1);

	private ImageIcon _errorIcon;

	private String _tooltip;

	private String _savedTip;

	/**
	 * Constructor CscBooleanRenderer
	 */

	public CscBooleanRenderer() {

		super();
		setOpaque(true);
		setBorder(_noFocusBorder);
	}

	/**
	 * Constructor CscBooleanRenderer
	 * 
	 * @param tooltip
	 */

	public CscBooleanRenderer(String tooltip) {

		this();
		_tooltip = tooltip;
		_savedTip = tooltip;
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
	 * Method getToolTipText
	 * 
	 * @return
	 */

	public String getToolTipText() {
		return _tooltip;
	}

	/*
	 * protected void setValue( Object obj ) { if( ( obj != null ) && ( obj
	 * instanceof CscBoolean ) ) { CscBoolean bool = (CscBoolean) obj;
	 * setSelected( bool.getValue() ); setHorizontalAlignment(
	 * SwingConstants.CENTER ); String error = ( (IError)
	 * obj).getErrorMessage(); if( error != null ) { _tooltip = error; setIcon(
	 * _errorIcon ); } else { _tooltip = _savedTip; setIcon( null ); } } else
	 * super.setValue( obj ); }
	 */

	/**
	 * Method getTableCellRendererComponent
	 * 
	 * @param table
	 * @param obj
	 * @param isSelected
	 * @param hasFocus
	 * @param row
	 * @param col
	 * @return
	 */

	public Component getTableCellRendererComponent(JTable table, Object obj,
	        boolean isSelected, boolean hasFocus, int row, int col) {

		if ((obj != null) && (obj instanceof CscBoolean)) {
			CscBoolean bool = (CscBoolean) obj;

			setSelected(bool.getValue());
			if (table instanceof VerticalTable)
				setHorizontalAlignment(SwingConstants.LEFT);
			else
				setHorizontalAlignment(SwingConstants.CENTER);

			setBackground(isSelected ? table.getSelectionBackground() : table
			        .getBackground());
			setForeground(isSelected ? table.getSelectionForeground() : table
			        .getForeground());

			setFont(table.getFont());

			if (hasFocus) {
				setBorder(UIManager.getBorder("Table.focusCellHighlightBorder"));

				if (table.isCellEditable(row, col)) {
					setForeground(UIManager
					        .getColor("Table.focusCellForeground"));
					setBackground(UIManager
					        .getColor("Table.focusCellBackground"));
				}
			} else {
				setBorder(_noFocusBorder);
			}

			String error = ((IError) obj).getErrorMessage();

			if (error != null) {
				_tooltip = error;
				setIcon(_errorIcon);
			} else {
				_tooltip = _savedTip;
				setIcon(null);
			}

			// setValue( obj );

			// ---- begin optimization to avoid painting background ----
			// Color back = getBackground();
			// boolean colorMatch = (back != null) && (
			// back.equals(table.getBackground()) ) && table.isOpaque();
			// setOpaque(!colorMatch);
			// ---- end optimization to aviod painting background ----

			/*
			 * if (isSelected) {
			 * super.setForeground(table.getSelectionForeground());
			 * super.setBackground(table.getSelectionBackground()); } else {
			 * super.setForeground((unselectedForeground != null) ?
			 * unselectedForeground : table.getForeground());
			 * super.setBackground((unselectedBackground != null) ?
			 * unselectedBackground : table.getBackground()); }
			 * setFont(table.getFont()); if (hasFocus) { setBorder(
			 * UIManager.getBorder("Table.focusCellHighlightBorder") ); if
			 * (table.isCellEditable(row, column)) { super.setForeground(
			 * UIManager.getColor("Table.focusCellForeground") );
			 * super.setBackground(
			 * UIManager.getColor("Table.focusCellBackground") ); } } else {
			 * setBorder(noFocusBorder); } setValue(value); // ---- begin
			 * optimization to avoid painting background ---- Color back =
			 * getBackground(); boolean colorMatch = (back != null) && (
			 * back.equals(table.getBackground()) ) && table.isOpaque();
			 * setOpaque(!colorMatch); // ---- end optimization to aviod
			 * painting background ---- return this;
			 */

			// if( hasFocus )
			// {
			// setBackground( UIManager.getColor( "Table.focusCellBackground" )
			// );
			// setForeground( UIManager.getColor( "Table.focusCellForeground" )
			// );
			// }
			// else
			// {
			// setBackground( isSelected && !hasFocus ?
			// table.getSelectionBackground() : table.getBackground() );
			// setForeground( isSelected && !hasFocus ?
			// table.getSelectionForeground() : table.getForeground() );
			// }
			// setFont( table.getFont() );
			// setBorder( hasFocus ? UIManager.getBorder(
			// "Table.focusCellHighlightBorder" ) : _noFocusBorder );
		}

		return this;
	}

}
