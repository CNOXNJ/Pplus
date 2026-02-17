package com.conseco.commStmt;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

public class StmtHeaderFooter {
	private StmtBarcode barcode = new StmtBarcode();

	public void writeHeaderFooter(PdfWriter writer, Document document, Agent agent, int pageCount) throws Exception {
		Rectangle page = document.getPageSize();

		PdfPTable head = StmtHeaderFooter.createHeader(agent);
		float headerHeight = head.getTotalHeight();
		head.setTotalWidth(page.getWidth() - document.leftMargin() - document.rightMargin());
		head.writeSelectedRows(0, -1, document.leftMargin(), page.getHeight() - document.topMargin() + headerHeight + 20, writer.getDirectContent());

		PdfPTable foot = StmtHeaderFooter.createFooter(writer, pageCount, agent);
		foot.setTotalWidth(page.getWidth() - document.leftMargin() - document.rightMargin());
		foot.writeSelectedRows(0, -1, document.leftMargin(), document.bottomMargin() + 65, writer.getDirectContent());

		this.barcode.writeBarcode(writer, document, agent, pageCount + 1, pageCount);
	}

	private static PdfPTable createHeader(Agent agent) {
		float[] columnDefinitionSize = {35F, 20F, 30F, 5F};
		PdfPTable table = new PdfPTable(columnDefinitionSize);
		Paragraph p = null;

		PdfPCell cellLeft = new PdfPCell();
		p = new Paragraph("", StmtFonts.SECTION_HEADER);
		p.setAlignment(StmtFonts.ALIGN_LEFT);
		cellLeft.addElement(p);

		PdfPCell cellCenter = new PdfPCell();
		p = new Paragraph("Commission Statement", StmtFonts.SECTION_HEADER_LARGE);
		p.setAlignment(StmtFonts.ALIGN_CENTER);
		cellCenter.addElement(p);

		p = new Paragraph("FOR PAY PERIOD ENDING " + agent.getStatementDate(true), StmtFonts.SECTION_HEADER_SMALL);
		p.setAlignment(StmtFonts.ALIGN_CENTER);
		cellCenter.addElement(p);

		PdfPCell cellRight = new PdfPCell();
		p = new Paragraph(agent.getCompanyName(), StmtFonts.SECTION_HEADER);
		p.setAlignment(StmtFonts.ALIGN_RIGHT);
		cellRight.addElement(p);

		p = new Paragraph(agent.getCompanyAddress(), StmtFonts.SECTION_HEADER);
		p.setAlignment(StmtFonts.ALIGN_RIGHT);
		cellRight.addElement(p);

		p = new Paragraph(agent.getCompanyCity() + ", " + agent.getCompanyState() + " " + agent.getCompanyZipCode(), StmtFonts.SECTION_HEADER);
		p.setAlignment(StmtFonts.ALIGN_RIGHT);
		cellRight.addElement(p);

		cellRight.setHorizontalAlignment(Element.ALIGN_RIGHT);
		PdfPCell cellEmpty = new PdfPCell();
		cellEmpty.setBorder(0);
		cellEmpty.addElement(new Paragraph(""));

		cellLeft.setBorderWidth(0);
		cellCenter.setBorderWidth(0);
		cellRight.setBorderWidth(0);
		cellEmpty.setBorderWidth(0);

		table.addCell(cellLeft);
		table.addCell(cellCenter);
		table.addCell(cellRight);
		table.addCell(cellEmpty);
		return table;
	}

	private static PdfPTable createFooter(PdfWriter writer, int pageNumber, Agent agent) {
		float[] columnDefinitionSize = {40F, 30F, 25F, 5F};
		PdfPTable table = new PdfPTable(columnDefinitionSize);
		Paragraph p = null;

		String company = "COMPANY:  " + agent.getCompany();
		String companyExtra = agent.getCompanyExtra();
		String agentAddress1 = agent.getAddress1();
		String agentAddress2 = agent.getAddress2();
		String agentAddress3 = agent.getAddress3();
		String agentAddress4 = agent.getAddress4();
		String agentAddress5 = agent.getCity() + ", " + agent.getState() + " " + agent.getZipCode();
		while (agentAddress2.trim().equals("")) {
			agentAddress2 = agentAddress3;
			agentAddress3 = agentAddress4;
			agentAddress4 = agentAddress5;
			agentAddress5 = "";
		}

		String agency = "Agency:  " + agent.getAgency();
		String producer = "Producer:  " + agent.getAgentID();

		// Line above footer text
		PdfPCell cellLine = new PdfPCell();
		cellLine.setColspan(4);
		cellLine.setBorderWidthRight(0);
		cellLine.setBorderWidthLeft(0);
		cellLine.setBorderWidthBottom(0);
		cellLine.setBorderWidthTop(1);

		PdfPCell cellLeft = new PdfPCell();
		if (!companyExtra.trim().equals("")) {
			p = new Paragraph(companyExtra, StmtFonts.SECTION_FOOTER_LARGE);
			p.setAlignment(StmtFonts.ALIGN_LEFT);
			cellLeft.addElement(p);
		}

		p = new Paragraph(company, StmtFonts.SECTION_FOOTER_LARGE);
		p.setAlignment(StmtFonts.ALIGN_LEFT);
		cellLeft.addElement(p);

		PdfPCell cellCenter = new PdfPCell();
		p = new Paragraph(agent.getAgentName(), StmtFonts.SECTION_FOOTER_LARGE);
		p.setAlignment(StmtFonts.ALIGN_LEFT);
		cellCenter.addElement(p);

		p = new Paragraph(agentAddress1, StmtFonts.SECTION_FOOTER_LARGE);
		p.setAlignment(StmtFonts.ALIGN_LEFT);
		cellCenter.addElement(p);

		p = new Paragraph(agentAddress2, StmtFonts.SECTION_FOOTER_LARGE);
		p.setAlignment(StmtFonts.ALIGN_LEFT);
		cellCenter.addElement(p);

		if (!agentAddress3.trim().equals("")) {
			p = new Paragraph(agentAddress3, StmtFonts.SECTION_FOOTER_LARGE);
			p.setAlignment(StmtFonts.ALIGN_LEFT);
			cellCenter.addElement(p);
			cellCenter.setHorizontalAlignment(Element.ALIGN_CENTER);
		}

		if (!agentAddress4.trim().equals("")) {
			p = new Paragraph(agentAddress4, StmtFonts.SECTION_FOOTER_LARGE);
			p.setAlignment(StmtFonts.ALIGN_LEFT);
			cellCenter.addElement(p);
			cellCenter.setHorizontalAlignment(Element.ALIGN_CENTER);
		}

		if (!agentAddress5.trim().equals("")) {
			p = new Paragraph(agentAddress5, StmtFonts.SECTION_FOOTER_LARGE);
			p.setAlignment(StmtFonts.ALIGN_LEFT);
			cellCenter.addElement(p);
			cellCenter.setHorizontalAlignment(Element.ALIGN_CENTER);
		}

		PdfPCell cellRight = new PdfPCell();
		p = new Paragraph(producer, StmtFonts.SECTION_FOOTER_LARGE_BOLD);
		p.setAlignment(StmtFonts.ALIGN_LEFT);
		p.setSpacingAfter(10F);
		cellRight.addElement(p);

		p = new Paragraph(agency, StmtFonts.SECTION_FOOTER_LARGE);
		p.setAlignment(StmtFonts.ALIGN_LEFT);
		cellRight.addElement(p);
		cellRight.setHorizontalAlignment(Element.ALIGN_RIGHT);

		PdfPCell cellPageNum = new PdfPCell();
		p = new Paragraph("Page " + pageNumber, StmtFonts.SECTION_FOOTER);
		p.setAlignment(StmtFonts.ALIGN_RIGHT);
		cellPageNum.addElement(p);
		
		cellLeft.setBorderWidth(0);
		cellCenter.setBorderWidth(0);
		cellRight.setBorderWidth(0);
		cellPageNum.setBorderWidth(0);

		table.addCell(cellLine);
		table.addCell(cellLeft);
		table.addCell(cellCenter);
		table.addCell(cellRight);
		table.addCell(cellPageNum);
		return table;
	}
}