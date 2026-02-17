package com.csc.fsg.life.pw.client.table;

import java.awt.Component;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.JTable;
import javax.swing.UIManager;
import javax.swing.border.Border;

/**
 * class VerticalTableHeaderRenderer - render vertical column header
 */
public class VerticalTableHeaderRenderer extends DefaultTableCellRenderer {
	protected Border noFocusBorder;

	public VerticalTableHeaderRenderer() {
		setOpaque(true);
		setBorder(noFocusBorder);
	}

	public void updateUI() {
		super.updateUI();
		noFocusBorder = UIManager.getBorder("TableHeader.cellBorder");
	}

	public Component getTableCellRendererComponent(JTable table, Object value,
	        boolean selected, boolean focused, int rowNum, int column) {
		if (table != null) {
			setBackground(table.getTableHeader().getBackground());
			setForeground(table.getTableHeader().getForeground());
			setFont(table.getTableHeader().getFont());
			setEnabled(table.getTableHeader().isEnabled());
		} else {
			setBackground(UIManager.getColor("TableHeader.background"));
			setForeground(UIManager.getColor("TableHeader.foreground"));
			setFont(UIManager.getFont("TableHeader.font"));
			setEnabled(true);
		}

		setBorder(noFocusBorder);

		if (value instanceof Row) {
			Row row = (Row) value;
			try {
				if (row.isDeleted())
					setBackground(CscTableColorRenderer.redDel);
				else if (row.isInserted())
					setBackground(CscTableColorRenderer.greenIns);
				else if (row.isUpdated()
				        && !row.toString().equals(row.getInitialValues())) {
					setBackground(CscTableColorRenderer.yellowUpd);
				}

				if (row.hasAVError()) {
					if (getBackground() == UIManager
					        .getColor("TableHeader.background"))
						setBackground(java.awt.Color.LIGHT_GRAY);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}

			StringBuffer sb = new StringBuffer();
			VerticalTable vtable = (VerticalTable) table;
			sb.append("Row ").append(vtable.getMainRow() + 1);

			String audit[];
			if ((audit = row.getAuditInfo()) != null) {
				if (row.isTargetOpInsert())
					sb.append(" (INSERT)");
				else if (row.isTargetOpUpdate())
					sb.append(" (UPDATE)");
				else if (row.isTargetOpDelete())
					sb.append(" (DELETE)");
			}
			setValue(sb.toString());
		} else {
			setValue(value);
		}

		return this;
	}
}
