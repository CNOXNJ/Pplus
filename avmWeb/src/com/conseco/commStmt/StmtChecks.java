package com.conseco.commStmt;

import com.lowagie.text.Element;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;

public class StmtChecks {
	public PdfPTable writeHeader(PdfPTable table, int columns) throws Exception {
		this.writeBlankLine(table, columns);
		this.writeBlankLine(table, columns);

		// section header line
		PdfPCell cell = new PdfPCell();
		cell.setColspan(columns);
		cell.setBorder(0);
		cell.addElement(new Paragraph("CHECK INFORMATION", StmtFonts.SECTION_DEFAULT_HEADER));
		table.addCell(cell);

		// detail header line
        table.addCell(StmtHelper.spacer());

		PdfPCell cellPayee = StmtHelper.newCell("Payee", true, Element.ALIGN_CENTER);
		cellPayee.setColspan(3);
		table.addCell(cellPayee);

		PdfPCell cellAmount = StmtHelper.newCell("Amount", true);
		table.addCell(cellAmount);

		PdfPCell spacer = StmtHelper.spacer();
		spacer.setColspan(columns - 5);
		table.addCell(spacer);

		return table;
	}

	public void writeDetail(PdfPTable table, CS50record cs50rec, int columns) throws Exception {
        table.addCell(StmtHelper.spacer());

		PdfPCell cellPayee = StmtHelper.noWrapCell(cs50rec.getPayeeName());
		cellPayee.setColspan(3);
		table.addCell(cellPayee);

		PdfPCell cellAmount = StmtHelper.newCell(RecordParseHelper.formatCurrency(cs50rec.getCheckAmount()), false, Element.ALIGN_RIGHT);
 		table.addCell(cellAmount);

		PdfPCell spacer = StmtHelper.spacer();
		spacer.setColspan(columns - 5);
	    table.addCell(spacer);
	}

	public void writeBlankLine(PdfPTable table, int columns) {
		PdfPCell spacer = StmtHelper.spacer();
		spacer.setColspan(columns);
	    table.addCell(spacer);
	}

	public void writeTotal(PdfPTable table, long checksTotal, int columns) {
        table.addCell(StmtHelper.spacer());

        PdfPCell titleCell = new PdfPCell();
		titleCell.setColspan(3);
        StmtHelper.setDefaultParams(titleCell);
        Paragraph p = new Paragraph("TOTAL", StmtFonts.SECTION_DEFAULT);
        p.setAlignment(Element.ALIGN_RIGHT);
        titleCell.addElement(p);
        table.addCell(titleCell);

		PdfPCell cellAmount = StmtHelper.newCell(RecordParseHelper.formatCurrency(checksTotal), false, Element.ALIGN_RIGHT);
 		table.addCell(cellAmount);

		PdfPCell spacer = StmtHelper.spacer();
		spacer.setColspan(columns - 5);
        table.addCell(spacer);
    }
}