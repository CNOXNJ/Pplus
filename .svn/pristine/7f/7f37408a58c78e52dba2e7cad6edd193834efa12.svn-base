/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.util;

import java.awt.*;
import javax.swing.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;

import java.awt.print.*;

/**
 * Class PrintUtilities
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PrintUtilities implements Printable {

	private Component componentToBePrinted;

	private String description = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Method printComponent
	 * 
	 * @param c
	 */

	public static void printComponent(Component c) {
		new PrintUtilities(c).print();
	}

	/**
	 * Method printComponent
	 * 
	 * @param c
	 * @param desc
	 */

	public static void printComponent(Component c, String desc) {
		new PrintUtilities(c, desc).print();
	}

	/**
	 * Constructor PrintUtilities
	 * 
	 * @param componentToBePrinted
	 */

	public PrintUtilities(Component componentToBePrinted) {
		this.componentToBePrinted = componentToBePrinted;
	}

	/**
	 * Constructor PrintUtilities
	 * 
	 * @param componentToBePrinted
	 * @param desc
	 */

	public PrintUtilities(Component componentToBePrinted, String desc) {

		this.componentToBePrinted = componentToBePrinted;
		description = desc;
	}

	/**
	 * Method print
	 */

	public void print() {

		PrinterJob printJob = PrinterJob.getPrinterJob();

		printJob.setPrintable(this);
		if (printJob.printDialog()) {
			try {
				printJob.print();
			} catch (PrinterException pe) {
				_log.error("Error printing: " + pe.getMessage(), pe);
			}
		}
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

		// leave room for page number and description
		double pageHeight = pageFormat.getImageableHeight() - (fontHeight * 2);
		double componentHeight = componentToBePrinted.getHeight();
		double pageWidth = pageFormat.getImageableWidth();
		double componentWidth = componentToBePrinted.getWidth();

		// scale is used to shrink the component to the page size.
		double scale = 1;

		if (componentWidth >= pageWidth) {
			scale = pageWidth / componentWidth;
		}

		double componentWidthOnPage = componentWidth * scale;

		int totalNumPages = (int) Math.ceil((componentHeight) / pageHeight);

		if (pageIndex >= totalNumPages) {
			return NO_SUCH_PAGE;
		}

		g2.translate(pageFormat.getImageableX(), pageFormat.getImageableY());

		if (description != null) {
			g2.scale(scale, scale);
			g2.drawString(description, 0, 0);
			g2.scale(1 / scale, 1 / scale);
		}

		g2.drawString("Page: " + (pageIndex + 1), (int) pageWidth / 2 - 35,
		        (int) (pageHeight + (2 * fontHeight) - fontDesent)); // bottom
		// center

		g2.translate(0f, -pageIndex * pageHeight + (fontHeight));
		// If this piece of the table is smaller than the size available,
		// clip to the appropriate bounds.
		if (pageIndex + 1 == totalNumPages) {
			int lastRowPrinted = (int) pageHeight * pageIndex;
			int numRowsLeft = componentToBePrinted.getHeight() - lastRowPrinted;

			g2.setClip(0, (int) (pageHeight * pageIndex), (int) Math
			        .ceil(componentWidthOnPage), (int) Math.ceil(numRowsLeft));
		}
		// else clip to the entire area available.
		else {
			g2.setClip(0, (int) (pageHeight * pageIndex), (int) Math
			        .ceil(componentWidthOnPage), (int) Math.ceil(pageHeight));
		}

		g2.scale(scale, scale);
		componentToBePrinted.paint(g2);
		g2.scale(1 / scale, 1 / scale);
		g2.translate(0f, pageIndex * pageHeight + fontHeight);

		return Printable.PAGE_EXISTS;
	}

	/**
	 * The speed and quality of printing suffers dramatically if any of the
	 * containers have double buffering turned on. So this turns if off
	 * globally.
	 * 
	 * @see enableDoubleBuffering
	 * @param c
	 */

	public static void disableDoubleBuffering(Component c) {

		RepaintManager currentManager = RepaintManager.currentManager(c);

		currentManager.setDoubleBufferingEnabled(false);
	}

	/**
	 * Re-enables double buffering globally.
	 * 
	 * @param c
	 */

	public static void enableDoubleBuffering(Component c) {

		RepaintManager currentManager = RepaintManager.currentManager(c);

		currentManager.setDoubleBufferingEnabled(true);
	}
}
