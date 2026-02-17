/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.util.*;
import java.io.*;
import java.awt.datatransfer.*;

/* Modifications: T0091 */

/**
 * Class TableData
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TableData implements Transferable {

	public static final String MIME_PREFIX = "application/vnd.com.csc.fsg.life.pw.client.table;";

	/**
	 * Method createMimeType
	 * 
	 * @param tableName
	 * @param productPrefix
	 * @return
	 */

	public static final String createMimeType(String tableName,
	        String productPrefix) {

		StringBuffer sb = new StringBuffer(160);

		sb.append(MIME_PREFIX);
		sb.append(" class=java.util.ArrayList;");
		sb.append(" table=");
		sb.append(tableName);

		if (productPrefix != null) {
			sb.append("; product=");
			sb.append(productPrefix);
		}

		return sb.toString();
	}

	/**
	 * Method createHumanPresentableName
	 * 
	 * @param tableName
	 * @return
	 */

	public static final String createHumanPresentableName(String tableName) {

		StringBuffer sb = new StringBuffer(32);

		sb.append("table ");
		sb.append(tableName);
		sb.append(" data");

		return sb.toString();
	}

	private DataFlavor _flavor;

	private ArrayList<Row> _rows;

	/**
	 * Constructor TableData
	 * 
	 * @param name
	 * @param productPrefix
	 * @param rows
	 */

	public TableData(String name, String productPrefix, ArrayList<Row> rows) {

		_rows = rows;
		_flavor = new DataFlavor(createMimeType(name, productPrefix),
		        createHumanPresentableName(name));
	}

	/**
	 * Method getTransferDataFlavors
	 * 
	 * @return
	 */

	public DataFlavor[] getTransferDataFlavors() {

		DataFlavor flavors[] = new DataFlavor[1];

		flavors[0] = _flavor;

		return flavors;
	}

	/**
	 * Method isDataFlavorSupported
	 * 
	 * @param flavor
	 * @return
	 */

	public boolean isDataFlavorSupported(DataFlavor flavor) {
		return isFlavorOk(flavor);
	}

	/**
	 * Method getTransferData
	 * 
	 * @param flavor
	 * @return
	 * @throws IOException
	 * @throws UnsupportedFlavorException
	 */

	public Object getTransferData(DataFlavor flavor)
	        throws UnsupportedFlavorException, IOException {

		if (isFlavorOk(flavor)) {
			return _rows;
		} else {
			throw new UnsupportedFlavorException(flavor);
		}
	}

	private boolean isFlavorOk(DataFlavor flavor) {

		if (_flavor.equals(flavor)) {
			String t1 = _flavor.getParameter("table");
			String t2 = flavor.getParameter("table");

			if (!t1.equals(t2)) {
				return false;
			}

			String p1 = _flavor.getParameter("product");
			String p2 = flavor.getParameter("product");

			if ((p1 == null) && (p2 == null)) {
				return true;
			} else if ((p1 != null) && (p2 != null)) {
				if (p1.equals(p2)) {
					return true;
				}
			}
		}

		return false;
	}
}
