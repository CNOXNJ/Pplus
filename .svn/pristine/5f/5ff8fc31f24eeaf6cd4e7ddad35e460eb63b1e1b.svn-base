package com.csc.fsg.life.pw.client.table;

import javax.swing.plaf.metal.MetalIconFactory;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableColumnModel;
import javax.swing.event.TableModelEvent;
import javax.swing.event.TableModelListener;
import com.csc.fsg.life.pw.client.table.CscTableModel;
import com.csc.fsg.life.pw.client.util.ImageLoader;
import com.csc.fsg.life.exceptions.WrapperException;

/**
 * class VerticalRowHeaderTableModel - Table model for row headers in vertical
 * tables
 */
public class VerticalRowHeaderTableModel extends DefaultTableModel implements
        TableModelListener {
	private CscTable _mainTable;

	// this model is built off contents of _mainModel
	private CscTableModel _mainModel;

	private int _preferredWidth = 0;

	public VerticalRowHeaderTableModel(VerticalTable vTable) {
		super(0, 1);
		_mainTable = vTable.getMainTable();
		_mainModel = _mainTable.getCscModel();
		// get notified when main model changes
		_mainModel.addTableModelListener(this);
		buildModel();
	}

	public boolean isCellEditable(int rowIndex, int mColIndex) {
		return false;
	}

	public void tableChanged(TableModelEvent e) {
		// _mainModel changed so rebuild ourselves
		buildModel();
	}

	public void buildModel() {
		// rebuild our model based on _mainTable column model
		setRowCount(0);
		_preferredWidth = 0;
		DefaultTableColumnModel colModel = (DefaultTableColumnModel) _mainTable
		        .getColumnModel();

		// main table columns are our rows
		int numRows = colModel.getColumnCount();

		try {
			for (int i = 0; i < numRows; i++) {
				CscColumn col = (CscColumn) colModel.getColumn(i);
				String header;
				if (_mainTable.useDBColNames())
					header = col.getName();
				else
					header = col.getDisplayName();

				int numChars = header.length();

				boolean mixedCase = false;
				for (int cnum = 0; cnum < numChars; cnum++) {
					if (Character.isLowerCase(header.charAt(cnum))) {
						mixedCase = true;
						break;
					}
				}
				int pixelWidth;
				if (mixedCase)
					pixelWidth = (int) (numChars * 5.5);
				else
					pixelWidth = numChars * 7;
				pixelWidth += 10; // margins
				if (col.isKey())
					pixelWidth += 20; // icon width + margins
				if (pixelWidth > _preferredWidth)
					_preferredWidth = pixelWidth;

				// add icon if it's a key
				if (col.isKey()) {
					addRow(new Object[] { new TextAndIcon(header,
							MetalIconFactory.getTreeControlIcon(false)) });
				} else {
					addRow(new Object[] { header });
				}
			}
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}
	}

	/**
	 * Return approx. max header length in pixels. Used for dynamic row header
	 * width.
	 */
	public int getPreferredWidth() {
		return _preferredWidth;
	}

	public void cleanup() {
		setRowCount(0);
		_mainModel.removeTableModelListener(this);
	}
}
