package com.csc.fsg.life.xg.ui.xgtable;

import java.util.Vector;

import javax.swing.*;
import javax.swing.table.*;

public class XGTable extends JTable {

	private static final long serialVersionUID = -8344408733919245712L;

	/**
	 * Constructor for XGTable
	 */
	public XGTable() {
		super();
	}

	/**
	 * Constructor for XGTable
	 */
	public XGTable(TableModel arg0) {
		super(arg0);
	}

	/**
	 * Constructor for XGTable
	 */
	public XGTable(TableModel arg0, TableColumnModel arg1) {
		super(arg0, arg1);
	}

	/**
	 * Constructor for XGTable
	 */
	public XGTable(
		TableModel arg0,
		TableColumnModel arg1,
		ListSelectionModel arg2) {
		super(arg0, arg1, arg2);
	}

	/**
	 * Constructor for XGTable
	 */
	public XGTable(int arg0, int arg1) {
		super(arg0, arg1);
	}

	/**
	 * Constructor for XGTable
	 */
	public XGTable(Vector arg0, Vector arg1) {
		super(arg0, arg1);
	}

	/**
	 * Constructor for XGTable
	 */
	public XGTable(Object[][] arg0, Object[] arg1) {
		super(arg0, arg1);
	}

	public static void main(String[] args) {
	}
}
