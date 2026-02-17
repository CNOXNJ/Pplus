package com.csc.fsg.life.pw.client.util;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;

/* Modifications: ENH959 */
// ENH959 - added class 

/**
 * Print a String or String array.
 */
public class PrintText implements Printable {
	public static final int DEFAULT_FONT_SIZE = 12;
	public static final String DEFAULT_FONT_NAME = "Serif";

	private PrinterJob job;
	private String typeName;
	private int typeSize;
	private Font typeFont;
	private Font typeFontBold;
	private String[] body;

	/**
	 * Create a PrintText object with the default type
	 * font and size.
	 */
	public PrintText() {
		this(DEFAULT_FONT_NAME, DEFAULT_FONT_SIZE);
	}

	/**
	 * Create a PrintText object ready to print text
	 * with a given font and type size.
	 */
	public PrintText(String name, int size) 
	{
		typeName = name;
		typeSize = size;
		typeFont = new Font(typeName, Font.PLAIN, typeSize);
		typeFontBold = new Font(typeName, Font.BOLD, typeSize);
		job = PrinterJob.getPrinterJob();
	}

	public void doPrint(String str) {
		String[] body = str.split("\\n");
		doPrint(body);
	}

	public void doPrint(String[] body) {
		try {
			if (job.printDialog()) {
				job.setPrintable(this);
				this.body = body;
				job.print();
			}
		} catch (Exception pe) {
			CscModalDialog.showError(pe.getMessage(), "Printer Error");
		}
	}

	/**
	 * Perform printing according to the Java printing 
	 * model.  NEVER CALL THIS DIRECTLY!  It will be 
	 * called by the PrinterJob as necessary.  This
	 * method always returns Printable.NO_SUCH_PAGE for
	 * any page number greater than 0.
	 */
	public int print(Graphics graphics,	PageFormat pageFormat, int pageIndex)
	throws PrinterException
	{
		FontMetrics fm;
		graphics.setFont(typeFont);
		graphics.setColor(Color.black);
		fm = graphics.getFontMetrics();
		
		int pageHeight = (int) pageFormat.getImageableHeight() - (fm.getHeight() * 2);
		int linesPerPage = pageHeight / fm.getHeight();
		int firstIndex = pageIndex * linesPerPage;
		if ( firstIndex >= body.length )
			return NO_SUCH_PAGE;
		int lastIndex = firstIndex + linesPerPage;
		if ( lastIndex > body.length )
			lastIndex = body.length;
		
		int x = (int) pageFormat.getImageableX();
		int y = (int) pageFormat.getImageableY() + fm.getMaxAscent();

		graphics.setFont(typeFont);
		for (int i = firstIndex; i < lastIndex; i++) {
			graphics.drawString(body[i], x, y);
			y += fm.getHeight();
		}
		
		String pageDisplay = "Page " + (pageIndex + 1);
		y = (int) pageFormat.getImageableY() + (int) pageFormat.getImageableHeight()
			- fm.getMaxDescent();
		x = (int) pageFormat.getImageableX() + ((int) pageFormat.getImageableWidth() / 2)
			- (fm.stringWidth(pageDisplay) / 2);
		graphics.drawString(pageDisplay, x, y);

		return PAGE_EXISTS;
	}
}

