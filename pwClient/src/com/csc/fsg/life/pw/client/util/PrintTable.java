/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.util;

import javax.swing.*;
import java.awt.print.*;
import java.awt.*;

/**
 * Class PrintTable
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PrintTable extends PrintUtilities {

	JTable tableView;

	/**
	 * Method printComponent
	 * 
	 * @param table
	 */

	public static void printComponent(JTable table) {
		new PrintTable(table).print();
	}

	/**
	 * Constructor PrintTable
	 * 
	 * @param tableToBePrinted
	 */

	public PrintTable(JTable tableToBePrinted) {

		super(tableToBePrinted);
		tableView = tableToBePrinted;
	}

	/**
	 * Method print
	 * 
	 * @param g
	 * @param pageFormat
	 * @param pageIndex
	 * @return
	 */

	public int print(Graphics g, PageFormat pageFormat, int pageIndex) {

		Graphics2D g2 = (Graphics2D) g;

		g2.setColor(Color.black);

		int fontHeight = g2.getFontMetrics().getHeight();
		int fontDesent = g2.getFontMetrics().getDescent();

		// leave room for page number
		double pageHeight = pageFormat.getImageableHeight() - fontHeight;
		double pageWidth = pageFormat.getImageableWidth();
		double tableWidth = tableView.getColumnModel().getTotalColumnWidth();
		double scale = 1;

		if (tableWidth >= pageWidth) {
			scale = pageWidth / tableWidth;
		}

		double headerHeightOnPage = tableView.getTableHeader().getHeight()
		        * scale;
		double tableWidthOnPage = tableWidth * scale;

		double oneRowHeight = (tableView.getRowHeight() + tableView
		        .getRowMargin())
		        * scale;
		int numRowsOnAPage = (int) ((pageHeight - headerHeightOnPage) / oneRowHeight);
		double pageHeightForTable = oneRowHeight * numRowsOnAPage;
		int totalNumPages = (int) Math.ceil(((double) tableView.getRowCount())
		        / numRowsOnAPage);

		if (pageIndex >= totalNumPages) {
			return NO_SUCH_PAGE;
		}

		g2.translate(pageFormat.getImageableX(), pageFormat.getImageableY());
		g2.drawString("Page: " + (pageIndex + 1), (int) pageWidth / 2 - 35,
		        (int) (pageHeight + fontHeight - fontDesent)); // bottom center

		g2.translate(0f, headerHeightOnPage);
		g2.translate(0f, -pageIndex * pageHeightForTable);

		// If this piece of the table is smaller than the size available,
		// clip to the appropriate bounds.
		if (pageIndex + 1 == totalNumPages) {
			int lastRowPrinted = numRowsOnAPage * pageIndex;
			int numRowsLeft = tableView.getRowCount() - lastRowPrinted;

			g2.setClip(0, (int) (pageHeightForTable * pageIndex), (int) Math
			        .ceil(tableWidthOnPage), (int) Math.ceil(oneRowHeight
			        * numRowsLeft));
		}
		// else clip to the entire area available.
		else {
			g2.setClip(0, (int) (pageHeightForTable * pageIndex), (int) Math
			        .ceil(tableWidthOnPage), (int) Math
			        .ceil(pageHeightForTable));
		}

		g2.scale(scale, scale);
		tableView.paint(g2);
		g2.scale(1 / scale, 1 / scale);
		g2.translate(0f, pageIndex * pageHeightForTable);
		g2.translate(0f, -headerHeightOnPage);
		g2.setClip(0, 0, (int) Math.ceil(tableWidthOnPage), (int) Math
		        .ceil(headerHeightOnPage));
		g2.scale(scale, scale);
		tableView.getTableHeader().paint(g2); // paint header at top

		return Printable.PAGE_EXISTS;
	}
}
