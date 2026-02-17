package com.conseco.commStmt;

import com.lowagie.text.Element;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPCell;

public class StmtHelper {
	public static void setDefaultParams(PdfPCell cell) {
		cell.setPadding(0F);
		cell.setPaddingRight(5F);
		cell.setBorder(0);
	}

	public static PdfPCell newCell(String text) {
		return StmtHelper.newCell(text, false, Element.ALIGN_LEFT, false);
	}

	public static PdfPCell newCell(String text, boolean headerRow) {
	    return StmtHelper.newCell(text, headerRow, Element.ALIGN_LEFT, false);
	}

	public static PdfPCell newCell(String text, boolean headerRow, int alignment) {
	    return StmtHelper.newCell(text, headerRow, alignment, false);
	}

	public static PdfPCell newCell(String text, boolean headerRow, int alignment, boolean bottomBorder) {
		PdfPCell cell = new PdfPCell();
		StmtHelper.setDefaultParams(cell);

		if (bottomBorder) {
		    cell.setBorderWidthBottom(.1F);
		    cell.setPaddingBottom(2F);
		}
		
		Paragraph paragraph;
		if (headerRow) {
			paragraph = new Paragraph(text, StmtFonts.SECTION_DEFAULT_HEADER);
			cell.setVerticalAlignment(Element.ALIGN_BOTTOM);
		} else {
			paragraph = new Paragraph(text, StmtFonts.SECTION_DEFAULT);
		}

		paragraph.setAlignment(alignment);
		cell.addElement(paragraph);
		return cell;
	}

	public static PdfPCell noWrapCell(String data) {
		PdfPCell cell = new PdfPCell();
		cell.setNoWrap(true);
		StmtHelper.setDefaultParams(cell);
		cell.addElement(new Paragraph(data, StmtFonts.SECTION_DEFAULT));
		return cell;
	}

	public static PdfPCell spacer() {
	    PdfPCell spacer = new PdfPCell();
	    StmtHelper.setDefaultParams(spacer);
	    spacer.addElement(new Paragraph(" ", StmtFonts.SECTION_DEFAULT));
	    return spacer;
	}
}
