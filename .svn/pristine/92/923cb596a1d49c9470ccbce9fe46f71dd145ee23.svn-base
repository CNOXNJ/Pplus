/*
 * Technical Enhancement #T0107 (Re-Mapper)
 * Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ui.remapper;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;

import com.csc.fsg.life.xg.dbtable.RemapDataSource;
import com.csc.fsg.life.xg.tablemodels.ManagerRow;
import com.csc.fsg.life.xg.ui.actions.ActionReMapsManager;
import com.csc.fsg.life.xg.ui.manage.ManagerModel;
import com.csc.fsg.life.xg.ui.xgtable.XGTable;

public class ReMapsDisplayHelper {

	static final int SOURCE_COLUMN = 0;
	static final int TARGET_COLUMN = 1;
	static final int REMAP_TYPE = 2;
	static final int LAST_USER = 3;
	static final int LAST_MODIFIED = 4;
	private final ReMapsManagerFrame frame;

	public ReMapsDisplayHelper(ReMapsManagerFrame frame) {
		this.frame = frame;
	}

	public ReMapsTable getReMapsTable() {
		final ReMapsTable reMapsTable = new ReMapsTable();
		reMapsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		// mapsTable.setRowHeight(20);
		reMapsTable.setColumnSelectionAllowed(false);
		reMapsTable.setAutoResizeMode(JTable.AUTO_RESIZE_LAST_COLUMN);
		reMapsTable.getTableHeader().setReorderingAllowed(false);

		// Selection mode
		updateSelectionModel(reMapsTable);
		reMapsTable.addMouseListener(new MouseAdapter() {

			public void mouseClicked(MouseEvent e) {
				super.mouseClicked(e);
				if (e.getClickCount() == 2) {
					ActionReMapsManager actionReMapsManager = new ActionReMapsManager(ActionReMapsManager.OPEN, ReMapsDisplayHelper.this.frame);
					actionReMapsManager.open();
				}
			}
		});
		RemapHelper helper = new RemapHelper(frame.getDndFrame(),null);
		List<RemapDataSource> existingRemaps = helper.getExistingRemaps();
		loadData(reMapsTable,existingRemaps);
		return reMapsTable;
	}

	private void updateSelectionModel(final XGTable xgTable) {
		ListSelectionModel lsm = xgTable.getSelectionModel();
		lsm.addListSelectionListener(new ListSelectionListener() {

			public void valueChanged(ListSelectionEvent e) {

				// Ignore extra messages.
				if (e.getValueIsAdjusting())
					return;

				ListSelectionModel lsm = (ListSelectionModel) e.getSource();
				if (lsm.isSelectionEmpty()) {
					frame.openButton.setEnabled(false);
				} else {
					frame.openButton.setEnabled(true);
				}
			}
		});
	}

	/**
	 * Loads maps data.
	 * @param existingRemaps 
	 */
	private ManagerModel loadData(ReMapsTable mapsTable, List<RemapDataSource> existingRemaps) {
		String[] colNames = new String[6];
		colNames[0] = "Source(old)";
		colNames[1] = "Target(new)";
		colNames[2] = "Type";
		colNames[3] = "Last User";
		colNames[4] = "Start Time";
		colNames[5] = "KEY";

		Vector<ManagerRow> rows = new Vector<ManagerRow>();
		Iterator<RemapDataSource> iterator = existingRemaps.iterator();

		ManagerRow row = null;
		while (iterator.hasNext()) {
			row = new ManagerRow(colNames);
			int index = 0;

			RemapDataSource remap = (RemapDataSource) iterator.next();
			row.setValue(remap.getSourceIdentifier(), index++);
			row.setValue(remap.getTargetIdentifier(), index++);
			row.setValue(remap.getType(), index++);
			row.setValue(remap.getLastUser(), index++);

			long time = Long.parseLong(remap.getCreationTime());
			SimpleDateFormat dateFormat = new SimpleDateFormat("MM-dd-yy HH:mm a");
			String formattedTime = dateFormat.format(time);
			row.setValue(formattedTime, index++);
			row.setValue(remap.getIdentifier(), index++);
			rows.add(row);
		}
		ManagerModel mapsModel = new ManagerModel(rows, colNames);
		mapsTable.setModel(mapsModel);
		mapsTable.setDimensions();

		return mapsModel;
	}
    public class MyTableHeaderRenderer extends JLabel implements TableCellRenderer {

		private static final long serialVersionUID = -6693399460168985781L;

		public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int rowIndex, int vColIndex) {
			// Configure the component with the specified value
			setFont(new Font("verdana", Font.BOLD, 12));
			setForeground(Color.BLACK);
			setBackground(Color.WHITE);
			setBorder(BorderFactory.createEtchedBorder());
			setText(value.toString());
			setHorizontalAlignment(JLabel.CENTER);
			setIcon(null);
			setToolTipText((String) value);
			return this;
		}
	}

	public class ReMapsTable extends XGTable {

		private static final long serialVersionUID = 4200693132589407676L;

		public void setDimensions() {
            Dimension tableDim = new Dimension(getPreferredSize().width, getPreferredScrollableViewportSize().height);
			setPreferredScrollableViewportSize(tableDim);

			// Customize Header
			MyTableHeaderRenderer headerRenderer = new MyTableHeaderRenderer();
			for (int i = 0; i < getModel().getColumnCount()-1; i++) {
				TableColumn column = getColumnModel().getColumn(i);
				column.setHeaderRenderer(headerRenderer);
			}
			initColumnSizes();
			updateUI();
		}

		private void initColumnSizes() {

			TableColumn column = null;

			column = getColumnModel().getColumn(SOURCE_COLUMN);
			column.setPreferredWidth(350);
			column.setMaxWidth(350);

			column = getColumnModel().getColumn(TARGET_COLUMN);
			column.setPreferredWidth(350);

			column = getColumnModel().getColumn(REMAP_TYPE);
			column.setPreferredWidth(50);

			column = getColumnModel().getColumn(LAST_USER);
			column.setPreferredWidth(100);

			column = getColumnModel().getColumn(LAST_MODIFIED);
			column.setPreferredWidth(100);
		} 
	}
}
