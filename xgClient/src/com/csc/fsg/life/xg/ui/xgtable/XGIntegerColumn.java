package com.csc.fsg.life.xg.ui.xgtable;

import java.text.NumberFormat;

import javax.swing.table.TableCellEditor;

import com.csc.fsg.life.xg.dbtable.TLColumn;

public final class XGIntegerColumn extends XGColumn {

	private static final long serialVersionUID = 4141869795819959405L;
	private NumberFormat format;

	public XGIntegerColumn(int modelIndex, TLColumn colProps)
		throws Exception {
		super(modelIndex, colProps);
		init();
	}

	public XGIntegerColumn(int modelIndex) throws Exception {
		super(modelIndex);
		init();
	}
	private void init() {
		format = NumberFormat.getNumberInstance();
		format.setParseIntegerOnly(true);
		format.setGroupingUsed(false);
		format.setMaximumIntegerDigits(length);
		format.setMinimumIntegerDigits(length);

		XGIntegerRenderer r = new XGIntegerRenderer(getTooltip());
		setCellRenderer(r);
		setCellEditor(createEditor());
	}

	private TableCellEditor createEditor() {
		return new XGIntegerEditor(length);
	}
}
