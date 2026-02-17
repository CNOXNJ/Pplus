package com.conseco.commStmt;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

public class StmtBlankPage {
	public static void writeBlankPage(PdfWriter writer, Document document) throws Exception {
		Rectangle page = document.getPageSize();
		float leftMargin = document.leftMargin();
		float rightMargin = document.rightMargin();

		PdfPTable messageTable = StmtBlankPage.create();
		messageTable.setTotalWidth(page.getWidth() - leftMargin - rightMargin - 50);
		messageTable.writeSelectedRows(0, -1, leftMargin, 310F, writer.getDirectContent());
	}

	private static PdfPTable create() {
		PdfPTable messageTable = new PdfPTable(1);
		Paragraph p = new Paragraph("Page Intentionally Left Blank", StmtFonts.SECTION_SUMMARY_BLANK_PAGE);
		PdfPCell cell = new PdfPCell();
		cell.setBorder(0);
		p.setAlignment(Element.ALIGN_CENTER);
		cell.addElement(p);
		messageTable.addCell(cell);
		return messageTable;
	}
}
