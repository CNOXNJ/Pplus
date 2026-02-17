package com.conseco.commStmt;

import com.lowagie.text.Document;
import com.lowagie.text.PageSize;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.BaseFont;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfWriter;

public class StmtAddress {
	private StmtHeaderFooter headerFooter = new StmtHeaderFooter();

	public int createAddressPage(PdfWriter writer, Document document, Agent agent, int pageCount) throws Exception {
		// If page count is not even, add blank page
		if (pageCount % 2 == 0) {
			pageCount++;
			document.newPage();
			document.setPageSize(PageSize.LETTER.rotate());
			headerFooter.writeHeaderFooter(writer, document, agent, pageCount);
			StmtBlankPage.writeBlankPage(writer, document);
		}

		pageCount++;
		document.newPage();
		StmtAddress.createAddressHeader(writer, document, agent);
		StmtAddress.createAddressLabel(writer, document, agent, pageCount);
		return pageCount;
	}

	private static void createAddressHeader(PdfWriter writer, Document document, Agent agent) throws Exception {
		float x = document.getPageSize().getWidth() - document.rightMargin() - 15;
		float y = document.getPageSize().getHeight() - document.topMargin() - 30;
		float spacer = 15F;

		PdfContentByte cb = writer.getDirectContent();
		BaseFont bf = BaseFont.createFont(BaseFont.HELVETICA, BaseFont.CP1252, BaseFont.NOT_EMBEDDED);

		cb.beginText();
		cb.setFontAndSize(bf, 10);
		cb.setTextMatrix(0, -1, 1, 0, x, y);
		cb.showText(agent.getCompanyName());
		cb.setTextMatrix(0, -1, 1, 0, x - spacer, y);
		cb.showText(agent.getCompanyAddress());
		cb.setTextMatrix(0F, -1, 1, 0, x - (spacer * 2), y);
		cb.showText(agent.getCompanyCity() + ", " + agent.getCompanyState() + " " + agent.getCompanyZipCode());
		cb.endText();
	}

	public static void createAddressLabel(PdfWriter writer, Document document, Agent agent, int totalPages) throws Exception {
		Rectangle page = document.getPageSize();
		float height = document.getPageSize().getHeight();

		String agentAddress1 = agent.getAddress1();
		String agentAddress2 = agent.getAddress2();
		String agentAddress3 = agent.getCity() + ", " + agent.getState() + " " + agent.getZipCode();

		PdfContentByte cb = writer.getDirectContent();
		BaseFont bf = BaseFont.createFont(BaseFont.HELVETICA, BaseFont.CP1252, BaseFont.NOT_EMBEDDED);

		cb.beginText();
		cb.setFontAndSize(bf, 10);

		float x = 0F;
		float y = 0F;
		float spacer = 15F;
		float addressSpacer = 0F;

		// Trifold
		if (totalPages <= 10) {
			x = page.getWidth() - 145;
			y = height - 145;

			cb.setTextMatrix(0, -1, 1, 0, x, y);
			cb.showText(agent.getAgentName());
			cb.setTextMatrix(0, -1, 1, 0, x - spacer, y);
			cb.showText(agentAddress1);

			// Only write the second address line if it is not empty
			if (agentAddress2 == null || agentAddress2.trim().equals("")) {
				addressSpacer = spacer * 2;
			} else {
				cb.setTextMatrix(0, -1, 1, 0, x - (spacer * 2), y);
				cb.showText(agentAddress2);
				addressSpacer = spacer * 3;
			}

			cb.setTextMatrix(0, -1, 1, 0, x - addressSpacer, y);
		} else {
			// Manual
			x = (page.getWidth() / 2) - 80;
			y = 90F;

			cb.setTextMatrix(x, y);
			cb.showText(agent.getAgentName());
			cb.setTextMatrix(x, y - spacer);
			cb.showText(agentAddress1);

			// Only write the second address line if it is not empty
			if (agentAddress2 == null || agentAddress2.trim().equals("")) {
				addressSpacer = spacer * 2;
			} else {
				cb.setTextMatrix(x, y - spacer * 2);
				cb.showText(agentAddress2);
				addressSpacer = spacer * 3;
			}

			cb.setTextMatrix(x, y - addressSpacer);
		}

		cb.showText(agentAddress3);
		cb.endText();
	}
}
