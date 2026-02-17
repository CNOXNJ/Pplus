/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.plansummary;

import com.lowagie.text.*;


/**
 * Class CSCRtfTable
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CSCRtfTable {

	private Table table = null;

	public Font headingFont = new Font(Font.HELVETICA, 14, Font.BOLD);

	public Font subHeading = new Font(Font.HELVETICA, 12, Font.BOLD);

	public Font subHeading1 = new Font(Font.HELVETICA, 10, Font.BOLD);

	public Font dataFont = new Font(Font.TIMES_ROMAN, 10, Font.NORMAL);

	/**
	 * Constructor CSCRtfTable
	 */

	public CSCRtfTable() {
	}

	/**
	 * Constructor CSCRtfTable
	 * 
	 * @param cols
	 * @throws SummaryException
	 */

	public CSCRtfTable(int cols) throws Exception {

	
			if (table == null) {

				table = new Table(cols);
				table.setTableFitsPage(true);
			}
	

	}

	/**
	 * Method getCSCTable
	 * 
	 * @return
	 */

	public Table getCSCTable() {
		return table;
	}

	/**
	 * Method addCSCCell
	 * 
	 * @param fillerString
	 * @throws SummaryException
	 */

	public void addCSCCell(String fillerString) throws Exception {

	
			Cell cell = new Cell(new Paragraph(
			        new Chunk(fillerString, dataFont)));

			cell.setBorderColor(new java.awt.Color(0, 0, 0));
			cell.setBorderWidth(0);

			table.addCell(cell);


	}

	/**
	 * Method addCSCCell
	 * 
	 * @param fillerString
	 * @param rowSpan
	 * @param colSpan
	 * @throws SummaryException
	 */

	public void addCSCCell(String fillerString, int rowSpan, int colSpan)
	        throws Exception {

	
			Cell cell = new Cell(new Paragraph(
			        new Chunk(fillerString, dataFont)));

			cell.setRowspan(rowSpan);
			cell.setColspan(colSpan);
			cell.setBorderColor(new java.awt.Color(0, 0, 0));
			cell.setBorderWidth(0);

			table.addCell(cell);
	

	}

	/**
	 * Method addCSCHeaderCell
	 * 
	 * @param fillerString
	 * @param font
	 * @param rowSpan
	 * @param colSpan
	 * @throws SummaryException
	 */

	public void addCSCHeaderCell(String fillerString, Font font, int rowSpan,
	        int colSpan) throws Exception {

	
			Cell cell = new Cell(new Paragraph(new Chunk(fillerString, font)));

			cell.setRowspan(rowSpan);
			cell.setColspan(colSpan);
			cell.setBorderColor(new java.awt.Color(0, 0, 0));
			cell.setBorderWidth(0);

			table.addCell(cell);
	
	}

	/**
	 * Method addInfoCell
	 * 
	 * @param hash
	 * @throws SummaryException
	 */

	public void addInfoCell(java.util.Hashtable hash) throws Exception{

	

			if (hash != null) {
				java.util.Enumeration enum1 = hash.keys();

				String[] a = new String[hash.size()];
				int count = 0;

				while (enum1.hasMoreElements()) {
					a[count] = (String) enum1.nextElement();
					count++;
				}
				java.util.Arrays.sort(a);

				Cell cell = null;
				Chunk value = null;
				Chunk desc = null;

				for (int i = 0; i < hash.size(); i++) {

					cell = new Cell("");
					cell.setBorderColor(new java.awt.Color(0, 0, 0));
					cell.setBorderWidth(0);
					table.addCell(cell);

					cell = new Cell();
					value = new Chunk(a[i] + " - ", new Font(
							Font.TIMES_ROMAN, 10, Font.BOLD));
					cell.add(value);

					desc = new Chunk((String) hash.get(a[i]) + "\n", new Font(
							Font.TIMES_ROMAN, 10, Font.NORMAL));
					cell.add(desc);

					cell.setBorderColor(new java.awt.Color(0, 0, 0));
					cell.setBorderWidth(0);
					table.addCell(cell);
				}

			}
	

	}

	/**
	 * Method addCSCCell
	 * 
	 * @param p
	 * @throws SummaryException
	 */

	public void addCSCCell(Paragraph p) throws Exception{

	
			Cell cell = new Cell(p);

			cell.setBorderColor(new java.awt.Color(0, 0, 0));
			cell.setBorderWidth(0);

			table.addCell(cell);
	
	}

}
