package com.conseco.commStmt;

import java.util.Iterator;

import com.lowagie.text.Element;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;

public class StmtSummary {
	private long miscelaneousAmountTotal = 0;
	private long miscelaneousInterestTotal = 0;
	private int miscelaneousListSize = 0;
	private int miscelaneousListSizeTemp = 0;

	public PdfPTable createLOB(Agent agent) {
		float[] relativeWidthPPS = {9F, 5F, 8F, 8F, 8F, 8F, 5F, 5F, 8F, 8F, 8F, 8F, 12F};
		float[] relativeWidthDSS = {12F, 9F, 5F, 8F, 8F, 8F, 8F, 12F};
		PdfPCell spacer = StmtHelper.spacer();

		PdfPTable table = new PdfPTable(relativeWidthPPS);
		if (agent.getCompany().equals("CAF")) {
			table = new PdfPTable(relativeWidthDSS);
		}

		PdfPCell cellHeader = new PdfPCell();
		StmtHelper.setDefaultParams(cellHeader);
		cellHeader.setColspan(relativeWidthPPS.length);
		if (agent.getCompany().equals("CAF")) {
			cellHeader.setColspan(relativeWidthDSS.length);
		}
		cellHeader.setHorizontalAlignment(Element.ALIGN_CENTER);
		cellHeader.setPaddingBottom(10F);
		Paragraph p1 = new Paragraph("LINE OF BUSINESS SUMMARY", StmtFonts.SECTION_SUMMARY_HEADER);
		p1.setAlignment(Element.ALIGN_CENTER);
		cellHeader.addElement(p1);

		PdfPCell cellPHead = new PdfPCell();
		StmtHelper.setDefaultParams(cellPHead);
		cellPHead.setColspan(4);
		cellPHead.setHorizontalAlignment(Element.ALIGN_CENTER);
		Paragraph p2 = new Paragraph("PERSONAL COMMISSIONS", StmtFonts.SECTION_SUMMARY_HEADER);
		if (agent.getCompany().equals("CAF")) {
			p2 = new Paragraph("", StmtFonts.SECTION_SUMMARY_HEADER); // EARNED COMMISSIONS
		}
		p2.setAlignment(Element.ALIGN_CENTER);
		cellPHead.addElement(p2);

		PdfPCell cellOHead = new PdfPCell();
		StmtHelper.setDefaultParams(cellOHead);
		cellOHead.setColspan(4);
		cellOHead.setHorizontalAlignment(Element.ALIGN_CENTER);
		Paragraph p3 = new Paragraph("OVERWRITE COMMISSIONS", StmtFonts.SECTION_SUMMARY_HEADER);
		p3.setAlignment(Element.ALIGN_CENTER);
		cellOHead.addElement(p3);

		PdfPCell cellFirstHead = new PdfPCell();
		StmtHelper.setDefaultParams(cellFirstHead);
		cellFirstHead.setColspan(2);
		cellFirstHead.setHorizontalAlignment(Element.ALIGN_CENTER);
		Paragraph p4 = new Paragraph("1ST YEAR", StmtFonts.SECTION_SUMMARY_HEADER);
		p4.setAlignment(Element.ALIGN_CENTER);
		cellFirstHead.addElement(p4);

		PdfPCell cellRenewalHead = new PdfPCell();
		StmtHelper.setDefaultParams(cellRenewalHead);
		cellRenewalHead.setColspan(2);
		cellRenewalHead.setHorizontalAlignment(Element.ALIGN_CENTER);
		Paragraph p5 = new Paragraph("RENEWAL", StmtFonts.SECTION_SUMMARY_HEADER);
		p5.setAlignment(Element.ALIGN_CENTER);
		cellRenewalHead.addElement(p5);

		PdfPCell cellCurrent = StmtHelper.newCell("CURRENT", false, Element.ALIGN_RIGHT);

		PdfPCell cellYTD = StmtHelper.newCell("YTD", false, Element.ALIGN_RIGHT);

		// row 1 - primary header
		table.addCell(cellHeader);

		// row 2 - Personal/Overwrite header
		if (agent.getCompany().equals("CAF")) {
			table.addCell(spacer);
		}
		table.addCell(spacer);
		table.addCell(spacer);
		table.addCell(cellPHead);
		if (!agent.getCompany().equals("CAF")) {
			table.addCell(spacer);
			table.addCell(spacer);
			table.addCell(cellOHead);
		}
		table.addCell(spacer);

		// row 3 - 1YR/Renewal header
		if (agent.getCompany().equals("CAF")) {
			table.addCell(spacer);
		}
		table.addCell(spacer);
		table.addCell(spacer);
		table.addCell(cellFirstHead);
		table.addCell(cellRenewalHead);
		if (!agent.getCompany().equals("CAF")) {
			table.addCell(spacer);
			table.addCell(spacer);
			table.addCell(cellFirstHead);
			table.addCell(cellRenewalHead);
		}
		table.addCell(spacer);

		// row 4 - Current/YTD header
		if (agent.getCompany().equals("CAF")) {
			table.addCell(spacer);
		}
		table.addCell(spacer);
		table.addCell(spacer);
		table.addCell(cellCurrent);
		table.addCell(cellYTD);
		table.addCell(cellCurrent);
		table.addCell(cellYTD);
		if (!agent.getCompany().equals("CAF")) {
			table.addCell(spacer);
			table.addCell(spacer);
			table.addCell(cellCurrent);
			table.addCell(cellYTD);
			table.addCell(cellCurrent);
			table.addCell(cellYTD);
		}
		table.addCell(spacer);

		// Data rows
		Iterator<CS99LOBrecord> lobList = agent.getCS99LOBlist();
		if (lobList != null) {
			long personalFirstYearCurrentTotal = 0;
			long personalFirstYearYTDTotal = 0;
			long personalRenewalCurrentTotal = 0;
			long personalRenewalYTDTotal = 0;
			long overwriteFirstYearCurrentTotal = 0;
			long overwriteFirstYearYTDTotal = 0;
			long overwriteRenewalCurrentTotal = 0;
			long overwriteRenewalYTDTotal = 0;
			boolean lastLine = false;

			while (lobList.hasNext()) {
				CS99LOBrecord data = (CS99LOBrecord) lobList.next();
				if (!lobList.hasNext()) {
					lastLine = true;
				}

				personalFirstYearCurrentTotal += data.getPersonalFirstYearCurrent();
				personalFirstYearYTDTotal += data.getPersonalFirstYearYTD();
				personalRenewalCurrentTotal += data.getPersonalRenewalCurrent();
				personalRenewalYTDTotal += data.getPersonalRenewalYTD();
				if (agent.getCompany().equals("CAF")) {
					personalFirstYearCurrentTotal += data.getOverwriteFirstYearCurrent();
					personalFirstYearYTDTotal += data.getOverwriteFirstYearYTD();
					personalRenewalCurrentTotal += data.getOverwriteRenewalCurrent();
					personalRenewalYTDTotal += data.getOverwriteRenewalYTD();
				} else {
					overwriteFirstYearCurrentTotal += data.getOverwriteFirstYearCurrent();
					overwriteFirstYearYTDTotal += data.getOverwriteFirstYearYTD();
					overwriteRenewalCurrentTotal += data.getOverwriteRenewalCurrent();
					overwriteRenewalYTDTotal += data.getOverwriteRenewalYTD();
				}

				if (agent.getCompany().equals("CAF")) {
					table.addCell(spacer);
				}

				PdfPCell cellLobDescription = StmtHelper.newCell(data.getLobDescription(), false, Element.ALIGN_LEFT);
				cellLobDescription.setNoWrap(true);
				table.addCell(cellLobDescription);

				table.addCell(spacer);
				table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(data.getPersonalFirstYearCurrent()), false, Element.ALIGN_RIGHT, lastLine));
				table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(data.getPersonalFirstYearYTD()), false, Element.ALIGN_RIGHT, lastLine));
				table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(data.getPersonalRenewalCurrent()), false, Element.ALIGN_RIGHT, lastLine));
				table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(data.getPersonalRenewalYTD()), false, Element.ALIGN_RIGHT, lastLine));
				if (!agent.getCompany().equals("CAF")) {
					table.addCell(spacer);
					table.addCell(spacer);
					table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(data.getOverwriteFirstYearCurrent()), false, Element.ALIGN_RIGHT, lastLine));
					table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(data.getOverwriteFirstYearYTD()), false, Element.ALIGN_RIGHT, lastLine));
					table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(data.getOverwriteRenewalCurrent()), false, Element.ALIGN_RIGHT, lastLine));
					table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(data.getOverwriteRenewalYTD()), false, Element.ALIGN_RIGHT, lastLine));
				}
				table.addCell(spacer);
			}

			// do total line
			if (agent.getCompany().equals("CAF")) {
				table.addCell(spacer);
			}
			table.addCell(spacer);
			table.addCell(StmtHelper.newCell("TOTAL:"));
			table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(personalFirstYearCurrentTotal), false, Element.ALIGN_RIGHT));
			table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(personalFirstYearYTDTotal), false, Element.ALIGN_RIGHT));
			table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(personalRenewalCurrentTotal), false, Element.ALIGN_RIGHT));
			table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(personalRenewalYTDTotal), false, Element.ALIGN_RIGHT));
			if (!agent.getCompany().equals("CAF")) {
				table.addCell(spacer);
				table.addCell(spacer);
				table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(overwriteFirstYearCurrentTotal), false, Element.ALIGN_RIGHT));
				table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(overwriteFirstYearYTDTotal), false, Element.ALIGN_RIGHT));
				table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(overwriteRenewalCurrentTotal), false, Element.ALIGN_RIGHT));
				table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(overwriteRenewalYTDTotal), false, Element.ALIGN_RIGHT));
			}
			table.addCell(spacer);

			// do blank area between sections
			PdfPCell cellVerticalSpace = new PdfPCell();
			StmtHelper.setDefaultParams(cellVerticalSpace);
			cellVerticalSpace.setHorizontalAlignment(Element.ALIGN_CENTER);
			cellVerticalSpace.setPaddingBottom(10F);
			cellVerticalSpace.setColspan(relativeWidthPPS.length);
			if (!agent.getCompany().equals("CAF")) {
				cellVerticalSpace.setColspan(relativeWidthDSS.length);
			}
			Paragraph pv = new Paragraph(" ");
			pv.setAlignment(Element.ALIGN_CENTER);
			cellVerticalSpace.addElement(pv);
			table.addCell(cellVerticalSpace);
		}

		return table;
	}

	public PdfPTable createEarnings(Agent agent) {
		float[] relativeWidths = {35F, 30F, 10F, 35F};
		PdfPTable table = new PdfPTable(relativeWidths);
		PdfPCell spacer = StmtHelper.spacer();

		Iterator<CS99TOTrecord> iter = agent.getCS99TOTlist();
		CS99TOTrecord data = (CS99TOTrecord) iter.next();

		PdfPCell cellHeader = new PdfPCell();
		StmtHelper.setDefaultParams(cellHeader);
		cellHeader.setColspan(2);
		cellHeader.setHorizontalAlignment(Element.ALIGN_CENTER);
		Paragraph p1 = new Paragraph("TAXABLE YTD EARNINGS SUMMARY", StmtFonts.SECTION_SUMMARY_HEADER);
		p1.setAlignment(Element.ALIGN_CENTER);
		cellHeader.addElement(p1);

		table.addCell(spacer);
		table.addCell(cellHeader);
		table.addCell(spacer);

		table.addCell(spacer);
		table.addCell(StmtHelper.newCell("YTD PREV TAXABLE INCOME"));
		table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(data.getYtdPrevTaxIncomeAmount()), false, Element.ALIGN_RIGHT));
		table.addCell(spacer);

		table.addCell(spacer);
		table.addCell(StmtHelper.newCell("TOTAL TAXABLE CURRENT EARNINGS"));
		table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(data.getTotalCurrentTaxEarnAmount()), false, Element.ALIGN_RIGHT));
		table.addCell(spacer);

		table.addCell(spacer);
		table.addCell(StmtHelper.newCell("TOTAL CURRENT ADV ACTIVITY", false, Element.ALIGN_LEFT, true));
		table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(data.getTotalCurrentAdvanceAmount()), false, Element.ALIGN_RIGHT, true));
		table.addCell(spacer);

		table.addCell(spacer);
		table.addCell(StmtHelper.newCell("TOTAL TAXABLE INCOME:"));
		table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(data.getYtdTaxIncomeAmount()), false, Element.ALIGN_RIGHT));
		table.addCell(spacer);

		PdfPCell cellVerticalSpace = new PdfPCell();
		StmtHelper.setDefaultParams(cellVerticalSpace);
		cellVerticalSpace.setColspan(relativeWidths.length);
		cellVerticalSpace.setHorizontalAlignment(Element.ALIGN_CENTER);
		cellVerticalSpace.setPaddingBottom(10F);
		Paragraph pv = new Paragraph(" ");
		pv.setAlignment(Element.ALIGN_CENTER);
		cellVerticalSpace.addElement(pv);
		table.addCell(cellVerticalSpace);

		return table;
	}

	public PdfPTable createAccountBalance(Agent agent) {
		float[] relativeWidths = {30F, 14F, 14F, 14F, 16F, 12F};
		PdfPTable table = new PdfPTable(relativeWidths);
		PdfPCell spacer = StmtHelper.spacer();

		table.addCell(spacer);
		table.addCell(StmtHelper.newCell("PRIMARY", true, Element.ALIGN_RIGHT, true));
		table.addCell(StmtHelper.newCell("SEC 1", true, Element.ALIGN_RIGHT, true));
		table.addCell(StmtHelper.newCell("SEC 2", true, Element.ALIGN_RIGHT, true));
		table.addCell(StmtHelper.newCell("ADV", true, Element.ALIGN_RIGHT, true));
		table.addCell(StmtHelper.newCell("DEFERRED", true, Element.ALIGN_RIGHT, true));

		Iterator<CS99SArecord> iter = agent.getCS99SAlist();
		while (iter.hasNext()) {
			CS99SArecord data = (CS99SArecord) iter.next();

			table.addCell(StmtHelper.newCell(data.getAccountDescription()));
			table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(data.getAccountPrimaryBalance()), false, Element.ALIGN_RIGHT));
			table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(data.getAccountSecondaryBalance1()), false, Element.ALIGN_RIGHT));
			table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(data.getAccountSecondaryBalance2()), false, Element.ALIGN_RIGHT));
			table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(data.getAccountAdvanceBalance()), false, Element.ALIGN_RIGHT));
			table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(data.getAccountDeferredBalance()), false, Element.ALIGN_RIGHT));
		}

		return table;
	}

	public PdfPTable createMiscTable(Agent agent) {
		float[] relativeWidths = {50F, 25F, 25F};
		PdfPTable table = new PdfPTable(relativeWidths);

		this.createMiscellaneousHeader(agent, table);

		return table;
	}

	public void createMiscellaneousHeader(Agent agent, PdfPTable table) {
		table.addCell(StmtHelper.newCell("\nMISCELLANEOUS", true, Element.ALIGN_LEFT, true));
		table.addCell(StmtHelper.newCell("AMOUNT", true, Element.ALIGN_RIGHT, true));
		table.addCell(StmtHelper.newCell("YTD INTEREST", true, Element.ALIGN_RIGHT, true));
	}

	// return true if the overflow page is full
	public boolean createMiscellaneous(Agent agent, CS10record cs10rec, PdfPTable table) {
		this.miscelaneousListSize++;
		this.miscelaneousListSizeTemp++;
		this.miscelaneousAmountTotal += cs10rec.getCommissionAmount();
		this.miscelaneousInterestTotal += cs10rec.getPremiumAmount();

		table.addCell(StmtHelper.newCell(cs10rec.getPayDescription(), false, Element.ALIGN_LEFT, false));
		table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(cs10rec.getCommissionAmount()), false, Element.ALIGN_RIGHT, false));
		table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(cs10rec.getPremiumAmount()), false, Element.ALIGN_RIGHT, false));

		if (this.isOverflowMiscelaneousList()) {
			if (this.miscelaneousListSizeTemp > 43) {
				this.miscelaneousListSizeTemp = 0;
				return true;
			}
		}

		return false;
	}

	public PdfPTable createLegend(String company) {
		float[] relativeWidths = {10F, 40F, 10F, 40F, 10F, 40F, 40F};
		PdfPTable table = new PdfPTable(relativeWidths);

		PdfPCell cell = new PdfPCell();
		cell.setColspan(relativeWidths.length);
		cell.setBorder(0);
		cell.addElement(new Paragraph("Legend", StmtFonts.SECTION_SUMMARY_LEGEND_HEADER));
		table.addCell(cell);

		if (company.equalsIgnoreCase("CAF")) {
			table.addCell(StmtHelper.newCell("DTH"));
			table.addCell(StmtHelper.newCell("Death Claim"));
			table.addCell(StmtHelper.newCell("ISS"));
			table.addCell(StmtHelper.newCell("Issue Advance"));
			table.addCell(StmtHelper.newCell(""));
			table.addCell(StmtHelper.newCell(""));
			table.addCell(StmtHelper.newCell("*-V Replacement w/ 100% Reduction"));

			table.addCell(StmtHelper.newCell("NSF"));
			table.addCell(StmtHelper.newCell("Premium Reversal due to NSF"));
			table.addCell(StmtHelper.newCell("NTK"));
			table.addCell(StmtHelper.newCell("Cancelled at Issue"));
			table.addCell(StmtHelper.newCell(""));
			table.addCell(StmtHelper.newCell(""));
			table.addCell(StmtHelper.newCell("*-R Replacement w/ 50% Reduction"));

			table.addCell(StmtHelper.newCell("PAY"));
			table.addCell(StmtHelper.newCell("Premium Payment"));
			table.addCell(StmtHelper.newCell("RCP"));
			table.addCell(StmtHelper.newCell("Advance Recoup"));
			table.addCell(StmtHelper.newCell(""));
			table.addCell(StmtHelper.newCell(""));
			table.addCell(StmtHelper.newCell("*-U Upgrade Reduction"));

			table.addCell(StmtHelper.newCell("RCV"));
			table.addCell(StmtHelper.newCell("Advance Recovery"));
			table.addCell(StmtHelper.newCell("REC"));
			table.addCell(StmtHelper.newCell("Recode"));
			table.addCell(StmtHelper.newCell(""));
			table.addCell(StmtHelper.newCell(""));
			table.addCell(StmtHelper.newCell(""));

			table.addCell(StmtHelper.newCell("REV"));
			table.addCell(StmtHelper.newCell("Premium Reversal"));
			table.addCell(StmtHelper.newCell(""));
			table.addCell(StmtHelper.newCell(""));
			table.addCell(StmtHelper.newCell(""));
			table.addCell(StmtHelper.newCell(""));
			table.addCell(StmtHelper.newCell(""));
		} else {
			table.addCell(StmtHelper.newCell("ABC"));
			table.addCell(StmtHelper.newCell("Asset Based Comm (Trails)"));
			table.addCell(StmtHelper.newCell("PAY"));
			table.addCell(StmtHelper.newCell("Premium Payment"));
			table.addCell(StmtHelper.newCell("PAJ"));
			table.addCell(StmtHelper.newCell("Payee Transfer"));
			table.addCell(StmtHelper.newCell("*-V Replacement w/ 100% Reduction"));

			table.addCell(StmtHelper.newCell("CJX"));
			table.addCell(StmtHelper.newCell("Pre-Calculated Commission Adjustment"));
			table.addCell(StmtHelper.newCell("RCP"));
			table.addCell(StmtHelper.newCell("Advance Recoup"));
			table.addCell(StmtHelper.newCell("SCB"));
			table.addCell(StmtHelper.newCell("Surrender Chargeback"));
			table.addCell(StmtHelper.newCell("*-R Replacement w/ 50% Reduction"));

			table.addCell(StmtHelper.newCell("DTH"));
			table.addCell(StmtHelper.newCell("Death Claim"));
			table.addCell(StmtHelper.newCell("RCV"));
			table.addCell(StmtHelper.newCell("Advance Recovery"));
			table.addCell(StmtHelper.newCell("NTK"));
			table.addCell(StmtHelper.newCell("Cancelled at Issue"));
			table.addCell(StmtHelper.newCell(""));

			table.addCell(StmtHelper.newCell("ISS"));
			table.addCell(StmtHelper.newCell("Issue Advance"));
			table.addCell(StmtHelper.newCell("REC"));
			table.addCell(StmtHelper.newCell("Recode"));
			table.addCell(StmtHelper.newCell(""));
			table.addCell(StmtHelper.newCell(""));
			table.addCell(StmtHelper.newCell(""));

			table.addCell(StmtHelper.newCell("NSF"));
			table.addCell(StmtHelper.newCell("Premium Reversal due to NSF"));
			table.addCell(StmtHelper.newCell("REV"));
			table.addCell(StmtHelper.newCell("Premium Reversal"));
			table.addCell(StmtHelper.newCell(""));
			table.addCell(StmtHelper.newCell(""));
			table.addCell(StmtHelper.newCell(""));
		}

		return table;
	}

	public PdfPTable createSaveHoldCode(String saveHoldCode) {
		String saveHoldString = "";
		PdfPTable saveHoldTable = new PdfPTable(1);

		if (!saveHoldCode.trim().equals("")) {
			saveHoldString = "**Hold - " + saveHoldCode;
		}

		Paragraph p = new Paragraph(saveHoldString, StmtFonts.SECTION_SUMMARY_HOLD_MESSAGE);
		PdfPCell cell = new PdfPCell();
		cell.setBorder(0);
		p.setAlignment(Element.ALIGN_CENTER);
		cell.addElement(p);
		saveHoldTable.addCell(cell);

		return saveHoldTable;
	}

	public boolean isOverflowMiscelaneousList() {
		return (this.miscelaneousListSize > 15);
	}

	public PdfPTable createMiscNextPage() {
	    float[] relativeWidths = {50F, 25F, 25F};
	    PdfPTable table = new PdfPTable(relativeWidths);

	    this.createMiscellaneousHeader(null, table);

	    PdfPCell cell = new PdfPCell();
		cell.setColspan(3);
		cell.setBorder(0);
		cell.addElement(new Paragraph("See Next Page", StmtFonts.SECTION_DEFAULT));
		table.addCell(cell);

		return table;
	}
}