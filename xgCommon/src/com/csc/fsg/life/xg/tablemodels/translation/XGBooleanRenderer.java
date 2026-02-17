package com.csc.fsg.life.xg.tablemodels.translation;

import java.awt.Component;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.TableCellRenderer;

public final class XGBooleanRenderer extends JCheckBox implements
		TableCellRenderer {

	private static final long serialVersionUID = -1920792338380895768L;
	private static Border _noFocusBorder = new EmptyBorder(1, 1, 1, 1);

	private String tooltip;
	private String savedTip;

	public XGBooleanRenderer() {
		super();
		setOpaque(true);
		setBorder(_noFocusBorder);
	}

	public XGBooleanRenderer(String tooltip) {
		this();
		this.tooltip = tooltip;
		savedTip = tooltip;
	}

	public String getToolTipText() {
		return tooltip;
	}

	public Component getTableCellRendererComponent(JTable table, Object obj,
			boolean isSelected, boolean hasFocus, int row, int col) {

		if ((obj != null)) {

			setHorizontalAlignment(SwingConstants.CENTER);

			setBackground(isSelected ? table.getSelectionBackground()
					: table.getBackground());
			setForeground(isSelected ? table.getSelectionForeground()
					: table.getForeground());

			setFont(table.getFont());

			if (hasFocus) {
				setBorder(UIManager.getBorder("Table.focusCellHighlightBorder"));

				if (table.isCellEditable(row, col)) {
					setForeground(UIManager.getColor("Table.focusCellForeground"));
					setBackground(UIManager.getColor("Table.focusCellBackground"));
				}
			} else {
				setBorder(_noFocusBorder);
			}
		}
		return this;
	}
}