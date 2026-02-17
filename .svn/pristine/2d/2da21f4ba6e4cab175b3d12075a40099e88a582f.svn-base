package com.csc.fsg.life.xg.ui.translation;

import java.awt.BorderLayout;

import javax.swing.*;

import com.csc.fsg.life.common.DAOModelState;
import com.csc.fsg.life.xg.dbtable.TranslationModel;
import com.csc.fsg.life.xg.ui.actions.*;
import com.csc.fsg.life.xg.ui.clientutils.RoundedButton;
import com.csc.fsg.life.xg.ui.xgtable.*;

/**
 * @author mchintal
 */
public class DataPanel extends JPanel {

	private static final long serialVersionUID = -8890263550343603345L;
	private JScrollPane scrollPane = null;

	private DefinitionPanel defnPanel = null;
	private JPanel buttonsPanel = null;
	private RoundedButton saveBtn;
	private RoundedButton deleteBtn;
	private RoundedButton resetBtn;
	private TranslDataTable table;
	private XGColumn[] columns = null;
	//private Map<String, TLColumn> columnInfo = null;
	private TranslationFrame frame;

	public DataPanel(TranslationFrame frame) throws Exception {
		this.frame = frame;
		//this.applet = frame.getApplet();
		this.defnPanel = frame.getDefnPanel();
		this.columns = defnPanel.getColumns();
		//this.columnInfo = defnPanel.getColumnInfo();
		initComponents();
	}

	private void initComponents() throws Exception {

		setLayout(new BorderLayout());
		add(getScrollPane(), BorderLayout.CENTER);
		add(getButtonsPanel(), BorderLayout.SOUTH);
		setVisible(true);
	}

	private JScrollPane getScrollPane() throws Exception {
		// if (scrollPane == null) {
		scrollPane = new JScrollPane(createTable());
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		// }
		return scrollPane;
	}

	private JTable createTable() throws Exception {
		table = new TranslDataTable();
		table.setModel(getTableModel());
		table.setColumnModel(columns);
		if (frame.isExternalLinked() && !frame.isModifiable())
			table.setEnabled(false);
		return table;
	}

	public JTable getTable() throws Exception {
		return table;
	}

	private TransDataModel getTableModel() throws Exception {
		return new TransDataModel(columns, frame.getTableData());
	}

	private JPanel getButtonsPanel() throws Exception {
		buttonsPanel = GUIBuilder.getPnl();
		saveBtn = new RoundedButton(new TranslSaveAction(frame, "Save", null));
		saveBtn.setEnabled(frame.getApplet().hasUpdateAuthority());
		buttonsPanel.add(saveBtn);
		
		resetBtn = new RoundedButton(new TranslTableResetAction(frame, "Reset", null));
		resetBtn.setEnabled(frame.getApplet().hasUpdateAuthority());
		buttonsPanel.add(resetBtn);
		
		deleteBtn = new RoundedButton(new TranslRowDeleteAction(frame, "Delete Row", null));
		deleteBtn.setEnabled(frame.getApplet().hasUpdateAuthority());
		buttonsPanel.add(deleteBtn);

		return buttonsPanel;
	}

	public void fillModel(TranslationModel model) throws Exception {
		TransDataModel tableModel = (TransDataModel) table.getModel();
		model.clearRows();
		for (int i = 0; i < tableModel.getRowCount() - 1; i++) {
			TransDataRow dataRow = tableModel.getDataRow(i);
			model.addRow(dataRow.getState(), dataRow.getId(), dataRow.getColumnValues());
		}
	}

	public void dirtyTheExternalData() {
		TransDataModel tableModel = (TransDataModel) table.getModel();

		// This operation makes rows from an external system being copied
		// into this system look like entered data. Last row is the empty
		// row waiting for new data; don't include it in this operation
		for (int i = 0; i < tableModel.getRowCount() - 1; i++) {
			TransDataRow dataRow = tableModel.getDataRow(i);
			dataRow.setDirty(true);
			dataRow.setState(DAOModelState.CREATED_IN_MEMORY);
		}
	}
}
