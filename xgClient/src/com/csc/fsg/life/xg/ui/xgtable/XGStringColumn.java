package com.csc.fsg.life.xg.ui.xgtable;

import javax.swing.table.TableCellEditor;

import com.csc.fsg.life.xg.dbtable.TLColumn;

public final class XGStringColumn extends XGColumn {

	private static final long serialVersionUID = 7341764851800328320L;
	private int modelIndex;

	public XGStringColumn() {
		super();
		init();
	}

	public XGStringColumn(int modelIndex) throws Exception {
		super(modelIndex);
		init();
	}

	public XGStringColumn(int modelIndex, TLColumn colProps) throws Exception {
		super(modelIndex, colProps);
		init();
	}

	private void init() {
		XGStringRenderer renderer = new XGStringRenderer(getTooltip());
		setCellRenderer(renderer);
		setCellEditor(createEditor());
	}
	private TableCellEditor createEditor() {
		return new XGStringEditor(length);
	}
}
