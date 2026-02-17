package com.csc.fsg.life.xg.ui.translation;

import java.awt.Dimension;
import java.sql.Types;
import java.util.*;

import javax.swing.*;

import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.clientutils.JTextFieldFilter;
import com.csc.fsg.life.xg.ui.xgtable.*;

/**
 * @author mchintal
 */
public class DefinitionPanel extends JPanel {

	private static final long serialVersionUID = -1292526240059420871L;
	protected XGApplet applet;
	/**
	 * display name is the key and TLColModel is the value
	 */
	protected Map<String, TLColumn> columnInfo;
	protected List<XGColumn> columns;
	protected int compHeight, nameWidth, typeWidth, sizeWidth;
	protected TranslationFrame frame = null;

	public DefinitionPanel() throws Exception {
		initComponents();
	}

	public DefinitionPanel(TranslationFrame frame) throws Exception {
		this.frame = frame;
		this.applet = frame.getApplet();
		initComponents();
	}

	private void initComponents() throws Exception {
		columns = new ArrayList<XGColumn>();
		columnInfo = new HashMap<String, TLColumn>();
		getNamingPanel();
		setVisible(true);
		updateUI();
	}

	private void getNamingPanel() throws Exception {

		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		//String column = null;
		JPanel panel = null;
		columnInfo.clear();
		columns.clear();
		List<TLColumn> colModels = frame.getModel().getColumnMetaData().getColumns();
		int colSize = colModels.size();
		Dimension dim = new Dimension(30, 0);
		JTextField nameTF = null, sizeTF = null;
		JComboBox typeCmb = null;

		for (int i = 0; i < 10; i++) {
			panel = GUIBuilder.getPnl();
			panel.setLayout(new BoxLayout(panel, BoxLayout.X_AXIS));

			if (i < colSize) {

				TLColumn tlcolumn = colModels.get(i);
				if (tlcolumn.getColType().intValue() == Types.CHAR)
					typeCmb = getCmb("String");
				else
					typeCmb = getCmb("Numeric");
				typeCmb.setEnabled(false);
				nameTF = GUIBuilder.getTF(tlcolumn.getDisplayName(), 20, JTextFieldFilter.ALPHA_NUMERIC + "_- ");
				nameTF.setEditable(false);
				columnInfo.put(tlcolumn.getDisplayName(), tlcolumn);
				sizeTF = GUIBuilder.getTF(tlcolumn.getColSize().toString(), 3, JTextFieldFilter.NUMERIC);
				sizeTF.setEditable(false);
				XGColumn xgColumn = null;
				if (tlcolumn.getColType().intValue() == Types.CHAR) {
					xgColumn = new XGStringColumn(i, tlcolumn);
				} else {
					xgColumn = new XGIntegerColumn(i, tlcolumn);
				}
				columns.add(xgColumn);
			} else {
				typeCmb = getCmb(null);
				nameTF = GUIBuilder.getTF(null, 20, JTextFieldFilter.ALPHA_NUMERIC + "_");
				sizeTF = GUIBuilder.getTF(null, 3, JTextFieldFilter.NUMERIC);

			}
			panel.add(nameTF);
			panel.add(Box.createRigidArea(dim));
			panel.add(typeCmb);
			panel.add(Box.createRigidArea(dim));
			panel.add(sizeTF);
			if (frame.isExternalLinked()) {
				nameTF.setEnabled(false);
				typeCmb.setEnabled(false);
				sizeTF.setEnabled(false);
			}
			add(panel);
		}
		setVisible(true);
	}

	private JComboBox getCmb(String text) {
		JComboBox cmb = new JComboBox();
		cmb.addItem("String");
		cmb.addItem("Numeric");
		if (text != null)
			cmb.setSelectedItem(text);
		if (compHeight == 0)
			compHeight = (int) cmb.getPreferredSize().getHeight();
		Dimension dim = new Dimension((int) cmb.getPreferredSize().getWidth(), compHeight);
		cmb.setSize(dim);
		cmb.setMinimumSize(dim);
		cmb.setMaximumSize(dim);
		cmb.setPreferredSize(dim);

		return cmb;
	}

	public void fillModel(TranslationModel model) throws Exception {

		if (frame.isNewFn()) {
			loadColumns(model);
		}
	}

	/**
	 * list of XGColumns
	 */
	public XGColumn[] getColumns() {
		XGColumn[] columnNames = new XGColumn[columns.size()];
		for (int i = 0; i < columns.size(); i++) {
			columnNames[i] = columns.get(i);
		}
		return columnNames;
	}

	/**
	 * display name is the key and TLColModel is the value
	 */
	public Map<String, TLColumn> getColumnInfo() {
		return columnInfo;
	}

	private void loadColumns(TranslationModel model) throws Exception {
		JTextField tempTf = null;
		JComboBox tempCmb = null;
		String displayName = null;
		TLColumn colModel = null;
		columns.clear();
		columnInfo.clear();
		List<TLColumn> tlCols = model.getColumnMetaData().getColumns();
		tlCols.clear();
		String val = null;

		for (int i = 0; i < getComponentCount(); i++) {
			JPanel comp = (JPanel) getComponent(i);
			tempTf = (JTextField) comp.getComponent(0);
			displayName = tempTf.getText();

			if (displayName != null && displayName.length() > 0) {
				colModel = new TLColumn();
				colModel.setColumnName(TLColumn.getColumnName(i + 1));
				colModel.setDisplayName(displayName);

				tlCols.add(colModel);
				// there is a rigid component before combobox, so index is 2 not
				// 1
				tempCmb = (JComboBox) comp.getComponent(2);

				String dataType = tempCmb.getSelectedItem().toString();
				int colType = Types.CHAR;
				if (dataType.equalsIgnoreCase("String"))
					colType = Types.CHAR;
				else
					colType = Types.INTEGER;

				// there is a rigid component before combobox, so index is 4 not
				// 3
				tempTf = (JTextField) comp.getComponent(4);
				val = tempTf.getText();

				Integer colSize = getColumnSize(val);
				colModel.setColType(Integer.valueOf(colType));
				colModel.setColSize(colSize);

				columnInfo.put(displayName, colModel);

				XGColumn xgColumn = null;
				if (colType == Types.CHAR) {
					xgColumn = new XGStringColumn(i, colModel);
				} else {
					xgColumn = new XGIntegerColumn(i, colModel);
				}
				columns.add(xgColumn);
			} else {
				break;
			}
		}
		// if the no of columns are less than 2 then force the user to enter
		// atleast 2
		if (tlCols.size() < 2) {
			columns.clear();
			columnInfo.clear();
			tlCols.clear();
			throw new Exception("At least 2 fields must be entered.");
		}
	}

	private Integer getColumnSize(String val) {
		Integer size = null;
		if (val != null && val.trim().length() > 0) {
			size = new Integer(val);
			if (size.intValue() > 50)
				size = Integer.valueOf(50);
		} else {
			size = Integer.valueOf(50);
		}
		return size;
	}

	public void hideExistingColumns() {
		JTextField displayTf = null, sizeTF = null;

		JComboBox tempCmb = null;
		String displayName = null;

		for (int i = 0; i < getComponentCount(); i++) {
			JPanel comp = (JPanel) getComponent(i);
			displayTf = (JTextField) comp.getComponent(0);
			displayName = displayTf.getText();

			if (displayName != null && displayName.trim().length() > 0) {
				displayTf.setEditable(false);
				tempCmb = (JComboBox) comp.getComponent(2);
				tempCmb.setEditable(false);
				sizeTF = (JTextField) comp.getComponent(4);
				sizeTF.setEditable(false);
			} else {
				break;
			}
		}
	}
}
