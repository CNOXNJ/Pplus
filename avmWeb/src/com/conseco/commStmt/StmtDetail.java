package com.conseco.commStmt;

import com.lowagie.text.Element;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;

public class StmtDetail {
	public void writeHeader(PdfPTable table, float[] relativeWidths, String sectionType) throws Exception {
	    // display section title
	    PdfPCell cell = new PdfPCell();
		cell.setColspan(relativeWidths.length);
		cell.setBorder(0);
		if (sectionType.equals("1")) {
			cell.addElement(new Paragraph("CURRENT WEEK'S NEW ADVANCES", StmtFonts.SECTION_DEFAULT_HEADER));
		} else if (sectionType.equals("2")) {
			cell.addElement(new Paragraph("CURRENT WEEK'S ADVANCE ACTIVITY", StmtFonts.SECTION_DEFAULT_HEADER));
		} else if (sectionType.equals("3")) {
			cell.addElement(new Paragraph("PERSONAL COMMISSIONS", StmtFonts.SECTION_DEFAULT_HEADER));
		} else if (sectionType.equals("4")) {
			cell.addElement(new Paragraph("OVERWRITE COMMISSIONS", StmtFonts.SECTION_DEFAULT_HEADER));
		}
		table.addCell(cell);

		this.writeHeader1(table);
		if (sectionType.equals("1")) {
			writeHeaderAdvanceNew(table);
		} else if (sectionType.equals("2")) {
			writeHeaderAdvanceOld(table);
		} else if (sectionType.equals("3")) {
			writeHeaderPersonalOverwrite(table);
		} else if (sectionType.equals("4")) {
			writeHeaderPersonalOverwrite(table);
		}
	}

	public void writeDetail(PdfPTable table, float[] relativeWidths, CS10record cs10rec) throws Exception {
		if (cs10rec.getGroupID().trim().equals("00000")) {
			table.addCell(StmtHelper.newCell(""));
		} else {
			table.addCell(StmtHelper.newCell(cs10rec.getGroupID()));
		}

		table.addCell(StmtHelper.noWrapCell(cs10rec.getPolicyNumber()));

		if (cs10rec.getSectionType().equals("1")) {
			table.addCell(StmtHelper.noWrapCell(cs10rec.getInsuredName(13)));
		} else if (cs10rec.getSectionType().equals("2")) {
			table.addCell(StmtHelper.noWrapCell(cs10rec.getInsuredName(18)));
		} else if (cs10rec.getSectionType().equals("3")) {
			table.addCell(StmtHelper.noWrapCell(cs10rec.getInsuredName(20)));
		} else if (cs10rec.getSectionType().equals("4")) {
			table.addCell(StmtHelper.noWrapCell(cs10rec.getInsuredName(20)));
		} else {
			table.addCell(StmtHelper.noWrapCell(cs10rec.getInsuredName()));
		}

		table.addCell(StmtHelper.newCell(cs10rec.getWritingAgentID()));

		if (cs10rec.getIssueDate() == null) {
			table.addCell(StmtHelper.newCell(""));
		} else {
			table.addCell(StmtHelper.newCell(RecordParseHelper.formatDate(cs10rec.getIssueDate())));
		}

		if (cs10rec.getEffectiveDate() == null) {
			table.addCell(StmtHelper.newCell(""));
		} else {
			table.addCell(StmtHelper.newCell(RecordParseHelper.formatDate(cs10rec.getEffectiveDate())));
		}

		table.addCell(StmtHelper.newCell(cs10rec.getPaymentMode()));
		table.addCell(StmtHelper.newCell(cs10rec.getTranscationCode()));

		if (cs10rec.getSectionType().equals("1")) {
			writeDetailAdvanceNew(table, cs10rec);
		} else if (cs10rec.getSectionType().equals("2")) {
			writeDetailAdvanceOld(table, cs10rec);
		} else if (cs10rec.getSectionType().equals("3")) {
			writeDetailPersonalOverwrite(table, cs10rec);
		} else if (cs10rec.getSectionType().equals("4")) {
			writeDetailPersonalOverwrite(table, cs10rec);
		}

		table.addCell(StmtHelper.noWrapCell(cs10rec.getPlanDescription()));
	}

	private void writeDetailAdvanceNew(PdfPTable table, CS10record cs10rec) {
		table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(cs10rec.getPremiumAmount()), false, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell(RecordParseHelper.padDecimal(cs10rec.getCommissionRate(), 3), false, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell(RecordParseHelper.padDecimal(cs10rec.getSplitPercentage(), 2), false, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell(RecordParseHelper.padDecimal(cs10rec.getAdvanceRate(), 2), false, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(cs10rec.getAdvanceAmount()), false, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(cs10rec.getRecoveryAmount()), false, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(cs10rec.getRecoupAmount()), false, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(cs10rec.getOutstandingAdvanceAmount()), false, Element.ALIGN_RIGHT));
	}

	private void writeDetailAdvanceOld(PdfPTable table, CS10record cs10rec) {
		table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(cs10rec.getPremiumAmount()), false, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell(RecordParseHelper.padDecimal(cs10rec.getSplitPercentage(), 2), false, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(cs10rec.getRecoveryAmount()), false, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(cs10rec.getRecoupAmount()), false, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(cs10rec.getOutstandingAdvanceAmount()), false, Element.ALIGN_RIGHT));
	}

	private void writeDetailPersonalOverwrite(PdfPTable table, CS10record cs10rec) {
		table.addCell(StmtHelper.newCell(cs10rec.getDuration()));
		table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(cs10rec.getPremiumAmount()), false, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell(RecordParseHelper.padDecimal(cs10rec.getCommissionRate(), 3), false, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell(RecordParseHelper.padDecimal(cs10rec.getSplitPercentage(), 2), false, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(cs10rec.getCommissionAmount()), false, Element.ALIGN_RIGHT));
	}


	private void writeHeader1(PdfPTable table) {
		table.addCell(StmtHelper.newCell("Group/List\nBill", true));
		table.addCell(StmtHelper.newCell("Policy #", true));
		table.addCell(StmtHelper.newCell("Name", true));
		table.addCell(StmtHelper.newCell("Wr Agt", true));
		table.addCell(StmtHelper.newCell("Issue Date", true));
		table.addCell(StmtHelper.newCell("Eff Date", true));
		table.addCell(StmtHelper.newCell("Mode", true));
		table.addCell(StmtHelper.newCell("Trans\nCode", true));
	}

	private void writeHeaderAdvanceNew(PdfPTable table) {
		table.addCell(StmtHelper.newCell("Premium", true, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell("Comm\nRate %", true, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell("Split %", true, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell("Adv\nRate %", true, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell("Advance\nAmount", true, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell("Recovery", true, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell("Recoup", true, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell("O/S Adv\nBalance", true, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell("Policy Description", true));
	}

	private void writeHeaderAdvanceOld(PdfPTable table) {
		table.addCell(StmtHelper.newCell("Premium", true, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell("Split %", true, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell("Recovery", true, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell("Recoup", true, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell("O/S Adv\nBalance", true, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell("Policy Description", true));
	}

	private void writeHeaderPersonalOverwrite(PdfPTable table) {
		table.addCell(StmtHelper.newCell("Dur", true));
		table.addCell(StmtHelper.newCell("Premium", true, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell("Comm\nRate %", true, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell("Split %", true, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell("Comm Amount", true, Element.ALIGN_RIGHT));
		table.addCell(StmtHelper.newCell("Policy Description", true));
	}

	public float[] relativeWidths(String sectionType) {
		if (sectionType.equals("1")) {
			float[] x = {9F, 9F, 12F, 10F, 8F, 8F, 5F, 5F, 10F, 7F, 7F, 7F, 10F, 10F, 10F, 10F, 13F};
			return x;
		} else if (sectionType.equals("2")) {
			float[] x = {9F, 9F, 12F, 10F, 6F, 6F, 4F, 4F, 8F, 5F, 8F, 8F, 8F, 13F};
			return x;
		}

		float[] x = {9F, 9F, 12F, 10F, 7F, 6F, 4F, 4F, 3F, 7F, 5F, 5F, 7F, 13F};
		return x;
	}

	public void writeBlankCells(PdfPTable table, int columns) {
		PdfPCell spacer = StmtHelper.spacer();
		for (int i=0; i < columns; i++) {
		    table.addCell(spacer);
		}
	}

	public void writeTotal(PdfPTable table, String totalType, String sectionType, long premiumTotal, long commissionsTotal, long advanceTotal, long recoveryTotal, long recoupTotal, String agentGroupID, String agentGroupName) {
		PdfPCell spacer = StmtHelper.spacer();

        PdfPCell titleCell = new PdfPCell();
        StmtHelper.setDefaultParams(titleCell);
        if (sectionType.equals("1") || sectionType.equals("2")) {
        	titleCell.setColspan(8);
        } else {
        	titleCell.setColspan(9);
        }
        StringBuffer sb = new StringBuffer();
		if (totalType.equals("A")) {
			sb.append("Total For Agent ");
			sb.append(agentGroupID.trim());
			sb.append(" ");
			sb.append(agentGroupName.trim());
			sb.append(":");
		} else if (totalType.equals("G")) {
			sb.append("Total For Group ");
			sb.append(agentGroupID.trim());
			sb.append(" ");
			sb.append(agentGroupName.trim());
			sb.append(":");
		} else if (totalType.equals("S")) {
			if (sectionType.equals("1")) {
				sb.append("Total Advance Activity:");
			} else if (sectionType.equals("2")) {
				sb.append("Total Advance Activity:");
			} else if (sectionType.equals("3")) {
				sb.append("Total Personal Commissions:");
			} else if (sectionType.equals("4")) {
				sb.append("Total Overwrite Commissions:");
			}
		}
        Paragraph p = new Paragraph(sb.toString(), StmtFonts.SECTION_DEFAULT);
        p.setAlignment(Element.ALIGN_RIGHT);
        titleCell.addElement(p);
        table.addCell(titleCell);

        table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(premiumTotal), false, Element.ALIGN_RIGHT));
        if (sectionType.equals("3") || sectionType.equals("4")) {
	        table.addCell(spacer);
	        table.addCell(spacer);
	        table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(commissionsTotal), false, Element.ALIGN_RIGHT));
        }
        if (sectionType.equals("1")) {
        	table.addCell(spacer);
        	table.addCell(spacer);
        	table.addCell(spacer);
            table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(advanceTotal), false, Element.ALIGN_RIGHT));
        }
        if (sectionType.equals("2")) {
        	table.addCell(spacer);
        }
        if (sectionType.equals("1") || sectionType.equals("2")) {
	        table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(recoveryTotal), false, Element.ALIGN_RIGHT));
	        table.addCell(StmtHelper.newCell(RecordParseHelper.formatCurrency(recoupTotal), false, Element.ALIGN_RIGHT));
	        table.addCell(spacer);
        }
        table.addCell(spacer);
    }
}