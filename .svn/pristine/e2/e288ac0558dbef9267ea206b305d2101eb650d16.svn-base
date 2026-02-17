package com.csc.fsg.life.xg.ui.clientutils;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;

import javax.print.attribute.HashPrintRequestAttributeSet;
import javax.print.attribute.standard.OrientationRequested;
import javax.swing.JEditorPane;
import javax.swing.JOptionPane;
import javax.swing.text.View;

public class PrintMe implements Printable {
	int currentPage = -1;
	JEditorPane printPane;
	double pageEndY = 0;
	double pageStartY = 0;
	boolean scaleWidthToFit = true;
	PageFormat pFormat;
	PrinterJob pJob;
	private HashPrintRequestAttributeSet printAttribs;

	public PrintMe() {
		pFormat = new PageFormat();
		pJob = PrinterJob.getPrinterJob();

		printAttribs = new HashPrintRequestAttributeSet();
		printAttribs.add(OrientationRequested.LANDSCAPE);
	}

	public int print(Graphics graphics, PageFormat pageFormat, int pageIndex) {
		double scale = 1.0;
		Graphics2D graphics2D;
		View rootView;
		graphics2D = (Graphics2D) graphics;
		printPane.setSize((int) pageFormat.getImageableWidth(), Integer.MAX_VALUE);
		printPane.validate();

		rootView = printPane.getUI().getRootView(printPane);

		if ((scaleWidthToFit) && (printPane.getMinimumSize().getWidth() > pageFormat.getImageableWidth())) {
			scale = pageFormat.getImageableWidth() / printPane.getMinimumSize().getWidth();
			graphics2D.scale(scale, scale);
		}

		graphics2D.setClip((int) (pageFormat.getImageableX() / scale), (int) (pageFormat.getImageableY() / scale), (int) (pageFormat
				.getImageableWidth() / scale), (int) (pageFormat.getImageableHeight() / scale));

		if (pageIndex > currentPage) {
			currentPage = pageIndex;
			pageStartY += pageEndY;
			pageEndY = graphics2D.getClipBounds().getHeight();
		}

		graphics2D.translate(graphics2D.getClipBounds().getX(), graphics2D.getClipBounds().getY());
		Rectangle allocation = new Rectangle(0, (int) -pageStartY, (int) (printPane.getMinimumSize().getWidth()), (int) (printPane
				.getPreferredSize().getHeight()));

		if (printView(graphics2D, allocation, rootView)) {
			return Printable.PAGE_EXISTS;
		}

		else {
			pageStartY = 0;
			pageEndY = 0;
			currentPage = -1;
			return Printable.NO_SUCH_PAGE;
		}
	}

	public void print(JEditorPane pane) {
		this.printPane = pane;
		printPane.setContentType(pane.getContentType());
		printPane.setDocument(pane.getDocument());
		printDialog();
	}

	private void printDialog() {
		if (pJob.printDialog()) {
			pJob.setPrintable(this, pFormat);
			try {
				pJob.print(printAttribs);
			} catch (PrinterException printerException) {
				pageStartY = 0;
				pageEndY = 0;
				currentPage = -1;
				JOptionPane.showMessageDialog(null, "Error Printing Document");
			}
		}
	}

	private boolean printView(Graphics2D graphics2D, Shape allocation, View view) {
		boolean pageExists = false;
		Rectangle clipRectangle = graphics2D.getClipBounds();
		Shape childAllocation;
		View childView;

		if (view.getViewCount() > 0) {
			for (int i = 0; i < view.getViewCount(); i++) {
				childAllocation = view.getChildAllocation(i, allocation);
				if (childAllocation != null) {
					childView = view.getView(i);
					if (printView(graphics2D, childAllocation, childView)) {
						pageExists = true;
					}
				}
			}
		} else {
			if (allocation.getBounds().getMaxY() >= clipRectangle.getY()) {
				pageExists = true;
				if ((allocation.getBounds().getHeight() > clipRectangle.getHeight()) && (allocation.intersects(clipRectangle))) {
					view.paint(graphics2D, allocation);
				} else {
					if (allocation.getBounds().getY() >= clipRectangle.getY()) {
						if (allocation.getBounds().getMaxY() <= clipRectangle.getMaxY()) {
							view.paint(graphics2D, allocation);
						} else {
							if (allocation.getBounds().getY() < pageEndY) {
								pageEndY = allocation.getBounds().getY();
							}
						}
					}
				}
			}
		}
		return pageExists;
	}

	public void setScaleWidthToFit(boolean scaleWidth) {
		scaleWidthToFit = scaleWidth;
	}
}
