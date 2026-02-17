package com.conseco.commStmt;

import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.lowagie.text.Document;
import com.lowagie.text.PageSize;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfContentByte;
import com.lowagie.text.pdf.PdfDestination;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

public class AgentStmt {
	private int MAX_LINE_COUNT = 45;
	private int pageCount = 0; // Number of pages in the PDF file
	private String sectionType; // Previous section type
	private StmtDetail detail = new StmtDetail();
	private StmtSummary summary = new StmtSummary();
	private StmtBarcode barcode = new StmtBarcode();
	private StmtHeaderFooter headerFooter = new StmtHeaderFooter();
	private StmtAddress stmtAddress = new StmtAddress();
	private PdfPTable miscelaneousTable = null;
	private List<PdfPTable> miscelaneousPages = new ArrayList<PdfPTable>();

	public int createAgentStmt(String filename, FileHandler fileHandler, Agent agent) throws Throwable {
		Document document = new Document();
		this.miscelaneousTable = this.summary.createMiscTable(agent);

		PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(filename));
		document.setMargins(50, 30, 30, 30);
		document.setPageSize(PageSize.LETTER.rotate());
		document.open();

		// create detail 4 sections and check section
		this.createStmtDetail(writer, document, fileHandler, agent);

		// if the detail section is empty, force blank pages
		if (this.pageCount == 0) {
			this.pageCount++;
			headerFooter.writeHeaderFooter(writer, document, agent, this.pageCount);
			StmtBlankPage.writeBlankPage(writer, document);
			document.newPage();
			document.setPageSize(PageSize.LETTER.rotate());
		}

		// create summary
		PdfPTable legendTable = this.summary.createLegend(agent.getCompany());
		PdfPTable earningsTable = this.summary.createEarnings(agent);
		PdfPTable lineOfBusTable = this.summary.createLOB(agent);
		PdfPTable accountBalanceTable = this.summary.createAccountBalance(agent);
		PdfPTable holdCodeTable = this.summary.createSaveHoldCode(agent.getHoldCodeDescription());
		PdfPTable miscNextPageTable = this.summary.createMiscNextPage();
		if (this.summary.isOverflowMiscelaneousList()) {
			// create summary with misc section pointing to next page
			this.createSummaryPage(writer, document, agent, lineOfBusTable, earningsTable, accountBalanceTable, miscNextPageTable, legendTable, holdCodeTable);

            // put out any additional pages except the last page
			Iterator<PdfPTable> iter = this.miscelaneousPages.iterator();
            while (iter.hasNext()) {
            	PdfPTable miscTable = (PdfPTable) iter.next();
                document.newPage();
                this.createPdfTablePage(writer, document, agent, miscTable, true);
            }

            // put out the last page
            document.newPage();
            this.createPdfTablePage(writer, document, agent, this.miscelaneousTable, true);
		} else {
			this.createSummaryPage(writer, document, agent, lineOfBusTable, earningsTable, accountBalanceTable, this.miscelaneousTable, legendTable, holdCodeTable);
		}

		// create address page
		this.pageCount = stmtAddress.createAddressPage(writer, document, agent, this.pageCount);
		barcode.writeBarcode(writer, document, agent, this.pageCount, this.pageCount);
		document.close();

		return this.pageCount;
	}

	public void createStmtDetail(PdfWriter writer, Document document, FileHandler fileHandler, Agent agent) throws Throwable {
		// force old section to be blank so it changes and causes page break
		this.sectionType = "";

		int lineCount = 0;

		String agentID = "";
		String agentName = "";

		String groupID = "";
		String groupName = "";

		long premiumAgentTotal = 0;
		long commissionsAgentTotal = 0;
		long advanceAgentTotal = 0;
		long recoveryAgentTotal = 0;
		long recoupAgentTotal = 0;

		long premiumGroupTotal = 0;
		long commissionsGroupTotal = 0;
		long advanceGroupTotal = 0;
		long recoveryGroupTotal = 0;
		long recoupGroupTotal = 0;

		long premiumTotal = 0;
		long commissionsTotal = 0;
		long advanceTotal = 0;
		long recoveryTotal = 0;
		long recoupTotal = 0;
		boolean writeHeader = true;
		boolean newTable = false;

		// read the first cs10 record for this agent
		CS10record cs10Rec = fileHandler.readCS10File(agent, false);

		// hold all section 5 records
		cs10Rec = this.fillMiscTable(cs10Rec, agent, fileHandler);

		// if we have a record process it
		if (cs10Rec != null) {
			float[] relativeWidths = this.detail.relativeWidths(cs10Rec.getSectionType());
			PdfPTable table = new PdfPTable(relativeWidths);
			this.detail.writeHeader(table, relativeWidths, cs10Rec.getSectionType());

			// loop through all of the CS10 records for this agent
			while (cs10Rec != null) {
				writeHeader = false;

				// if the section changes, write out subtotals and do a page break with new headers
				if (!this.sectionType.equals(cs10Rec.getSectionType())) {
					if (!this.sectionType.equals("")) {
						// if the page fills before or during the subtotals, do a page break with same headers
						lineCount = this.checkPageBreak(lineCount, writer, document, table, agent, relativeWidths);
						this.detail.writeTotal(table, "A", this.sectionType, premiumAgentTotal, commissionsAgentTotal, advanceAgentTotal, recoveryAgentTotal, recoupAgentTotal, agentID, agentName);
						lineCount++;
						lineCount = this.checkPageBreak(lineCount, writer, document, table, agent, relativeWidths);
						this.detail.writeTotal(table, "G", this.sectionType, premiumGroupTotal, commissionsGroupTotal, advanceGroupTotal, recoveryGroupTotal, recoupGroupTotal, groupID, groupName);
						lineCount++;
						lineCount = this.checkPageBreak(lineCount, writer, document, table, agent, relativeWidths);
						this.detail.writeTotal(table, "S", this.sectionType, premiumTotal, commissionsTotal, advanceTotal, recoveryTotal, recoupTotal, null, null);
						lineCount++;

						premiumAgentTotal -= premiumAgentTotal;
						commissionsAgentTotal -= commissionsAgentTotal;
						advanceAgentTotal -= advanceAgentTotal;
						recoveryAgentTotal -= recoveryAgentTotal;
						recoupAgentTotal -= recoupAgentTotal;

						premiumGroupTotal -= premiumGroupTotal;
						commissionsGroupTotal -= commissionsGroupTotal;
						advanceGroupTotal -= advanceGroupTotal;
						recoveryGroupTotal -= recoveryGroupTotal;
						recoupGroupTotal -= recoupGroupTotal;

						premiumTotal -= premiumTotal;
						commissionsTotal -= commissionsTotal;
						advanceTotal -= advanceTotal;
						recoveryTotal -= recoveryTotal;
						recoupTotal -= recoupTotal;

						agentID = cs10Rec.getWritingAgentID();
						agentName = cs10Rec.getWritingAgentName();
						groupID = cs10Rec.getGroupID();
						groupName = cs10Rec.getGroupName();

						this.pageBreak(writer, document, table, agent);
						writeHeader = true;

						// we need a new table except when the sections are personal and overwrite
						if (!(this.sectionType.equals("3") && cs10Rec.getSectionType().equals("4"))) {
							newTable = true;
						}
					}
					this.sectionType = cs10Rec.getSectionType();
					lineCount = 0;
				}

				// write out subtotals
				if (!groupID.equals(cs10Rec.getGroupID())) {
					if (!groupID.equals("")) {
						// if the page fills before the subtotals, do a page break with same headers
						lineCount = this.checkPageBreak(lineCount, writer, document, table, agent, relativeWidths);
						this.detail.writeTotal(table, "A", this.sectionType, premiumAgentTotal, commissionsAgentTotal, advanceAgentTotal, recoveryAgentTotal, recoupAgentTotal, agentID, agentName);
						lineCount++;
						lineCount = this.checkPageBreak(lineCount, writer, document, table, agent, relativeWidths);
						this.detail.writeTotal(table, "G", this.sectionType, premiumGroupTotal, commissionsGroupTotal, advanceGroupTotal, recoveryGroupTotal, recoupGroupTotal, groupID, groupName);
						lineCount++;
						lineCount = this.checkPageBreak(lineCount, writer, document, table, agent, relativeWidths);
						this.detail.writeBlankCells(table, relativeWidths.length);
						lineCount++;

						premiumAgentTotal -= premiumAgentTotal;
						commissionsAgentTotal -= commissionsAgentTotal;
						advanceAgentTotal -= advanceAgentTotal;
						recoveryAgentTotal -= recoveryAgentTotal;
						recoupAgentTotal -= recoupAgentTotal;

						premiumGroupTotal -= premiumGroupTotal;
						commissionsGroupTotal -= commissionsGroupTotal;
						advanceGroupTotal -= advanceGroupTotal;
						recoveryGroupTotal -= recoveryGroupTotal;
						recoupGroupTotal -= recoupGroupTotal;
					}
					agentID = cs10Rec.getWritingAgentID();
					agentName = cs10Rec.getWritingAgentName();
					groupID = cs10Rec.getGroupID();
					groupName = cs10Rec.getGroupName();
				} else
				if (!agentID.equals(cs10Rec.getWritingAgentID())) {
					if (!agentID.equals("")) {
						// if the page fills before the subtotals, do a page break with same headers
						lineCount = this.checkPageBreak(lineCount, writer, document, table, agent, relativeWidths);
						this.detail.writeTotal(table, "A", this.sectionType, premiumAgentTotal, commissionsAgentTotal, advanceAgentTotal, recoveryAgentTotal, recoupAgentTotal, agentID, agentName);
						lineCount++;
						lineCount = this.checkPageBreak(lineCount, writer, document, table, agent, relativeWidths);
						this.detail.writeBlankCells(table, relativeWidths.length);
						lineCount++;

						premiumAgentTotal -= premiumAgentTotal;
						commissionsAgentTotal -= commissionsAgentTotal;
						advanceAgentTotal -= advanceAgentTotal;
						recoveryAgentTotal -= recoveryAgentTotal;
						recoupAgentTotal -= recoupAgentTotal;
					}
					agentID = cs10Rec.getWritingAgentID();
					agentName = cs10Rec.getWritingAgentName();
				}

				// if the page fills after subtotals, do a page break with same headers
				relativeWidths = this.detail.relativeWidths(cs10Rec.getSectionType());
				if (newTable) {
					table = new PdfPTable(relativeWidths);
					newTable = false;
				}
				if (writeHeader) {
					this.detail.writeHeader(table, relativeWidths, cs10Rec.getSectionType());
				}
				lineCount = this.checkPageBreak(lineCount, writer, document, table, agent, relativeWidths);

				// write out detail line with page headers as necessary
				this.detail.writeDetail(table, relativeWidths, cs10Rec);
				lineCount++;

				// add to subtotals
				premiumAgentTotal += cs10Rec.getPremiumAmount();
				commissionsAgentTotal += cs10Rec.getCommissionAmount();
				advanceAgentTotal += cs10Rec.getAdvanceAmount();
				recoveryAgentTotal += cs10Rec.getRecoveryAmount();
				recoupAgentTotal += cs10Rec.getRecoupAmount();

				premiumGroupTotal += cs10Rec.getPremiumAmount();
				commissionsGroupTotal += cs10Rec.getCommissionAmount();
				advanceGroupTotal += cs10Rec.getAdvanceAmount();
				recoveryGroupTotal += cs10Rec.getRecoveryAmount();
				recoupGroupTotal += cs10Rec.getRecoupAmount();

				premiumTotal += cs10Rec.getPremiumAmount();
				commissionsTotal += cs10Rec.getCommissionAmount();
				advanceTotal += cs10Rec.getAdvanceAmount();
				recoveryTotal += cs10Rec.getRecoveryAmount();
				recoupTotal += cs10Rec.getRecoupAmount();

				// read the next CS10 record
				cs10Rec = fileHandler.readCS10File(agent, false);

				// hold all section 5 records
				cs10Rec = this.fillMiscTable(cs10Rec, agent, fileHandler);
			}

			// write out section totals
			lineCount = this.checkPageBreak(lineCount, writer, document, table, agent, relativeWidths);
			this.detail.writeTotal(table, "A", this.sectionType, premiumAgentTotal, commissionsAgentTotal, advanceAgentTotal, recoveryAgentTotal, recoupAgentTotal, agentID, agentName);
			lineCount++;
			lineCount = this.checkPageBreak(lineCount, writer, document, table, agent, relativeWidths);
			this.detail.writeTotal(table, "G", this.sectionType, premiumGroupTotal, commissionsGroupTotal, advanceGroupTotal, recoveryGroupTotal, recoupGroupTotal, groupID, groupName);
			lineCount++;
			lineCount = this.checkPageBreak(lineCount, writer, document, table, agent, relativeWidths);
			this.detail.writeTotal(table, "S", this.sectionType, premiumTotal, commissionsTotal, advanceTotal, recoveryTotal, recoupTotal, null, null);
			lineCount++;

			// write out checks section
			this.createChecks(writer, document, fileHandler, agent, lineCount, table, relativeWidths);

			// write out the last page of the detail sections
			this.pageBreak(writer, document, table, agent);
		} else {
			float[] relativeWidths = this.detail.relativeWidths("5");
			PdfPTable table = new PdfPTable(relativeWidths);

			// write out checks section
			boolean hasChecks = this.createChecks(writer, document, fileHandler, agent, lineCount, table, relativeWidths);

			if (hasChecks) {
				// write out the last page of the detail sections
				this.pageBreak(writer, document, table, agent);
			}
		}
	}

	private void writePage(PdfWriter writer, Document document, PdfPTable table, Agent agent) throws Exception {
		this.pageCount++;
		headerFooter.writeHeaderFooter(writer, document, agent, this.pageCount);

		Rectangle page = document.getPageSize();
		table.setTotalWidth(page.getWidth() - document.leftMargin() - document.rightMargin());
		table.writeSelectedRows(0, -1, document.leftMargin(), page.getHeight() - 55, writer.getDirectContent());
		table.flushContent();
	}

	private void pageBreak(PdfWriter writer, Document document, PdfPTable table, Agent agent) throws Exception {
		this.writePage(writer, document, table, agent);
		document.newPage();
		document.setPageSize(PageSize.LETTER.rotate());
	}

	private int checkPageBreak(int lineCount, PdfWriter writer, Document document, PdfPTable table, Agent agent, float[] relativeWidths) throws Exception {
		if (lineCount > MAX_LINE_COUNT) {
			this.pageBreak(writer, document, table, agent);
			this.detail.writeHeader(table, relativeWidths, this.sectionType);
			return 0;
		}

		return lineCount;
	}

	private CS10record fillMiscTable(CS10record cs10Rec, Agent agent, FileHandler fileHandler) throws Throwable {
		while ((cs10Rec != null) && (cs10Rec.getSectionType().equals("5"))) {
			if (this.summary.createMiscellaneous(agent, cs10Rec, this.miscelaneousTable)) {
				this.miscelaneousPages.add(this.miscelaneousTable);
				this.miscelaneousTable = this.summary.createMiscTable(agent);
			}
			cs10Rec = fileHandler.readCS10File(agent, true);
		}

		return cs10Rec;
	}

    private void createSummaryPage(PdfWriter writer, Document document, Agent agent, PdfPTable summaryLOBTable, PdfPTable summaryEarningsTable, PdfPTable summaryAccountBalanceTable, PdfPTable summaryMiscellaneousTable, PdfPTable summaryLegendTable, PdfPTable saveHoldCodeTable) throws Exception {
		Rectangle page = document.getPageSize();
		float height = document.getPageSize().getHeight();
		float pos = height - 70;
		float sectionSpacer = 20F;
		float leftMargin = document.leftMargin();
		float rightMargin = document.rightMargin();

		this.pageCount++;
		headerFooter.writeHeaderFooter(writer, document, agent, this.pageCount);

		// Add named destination called summary - to access, just add #summary to end of PDF filename
		PdfContentByte cb = writer.getDirectContentUnder();
		cb.localDestination("summary", new PdfDestination(PdfDestination.FITB));

		summaryLOBTable.setTotalWidth(page.getWidth() - leftMargin - rightMargin);
		float lobTX = summaryLOBTable.writeSelectedRows(0, -1, leftMargin, pos, writer.getDirectContent());

		summaryEarningsTable.setTotalWidth(page.getWidth() - leftMargin - rightMargin - 100F);
		float earningsTX = summaryEarningsTable.writeSelectedRows(0, -1, leftMargin, lobTX - sectionSpacer, writer.getDirectContent());

		summaryAccountBalanceTable.setTotalWidth(page.getWidth() - leftMargin - rightMargin - 350F);
		float balanceTX = summaryAccountBalanceTable.writeSelectedRows(0, -1, leftMargin, earningsTX - sectionSpacer, writer.getDirectContent());

		saveHoldCodeTable.setTotalWidth(page.getWidth() - leftMargin - rightMargin - 350F);
		saveHoldCodeTable.writeSelectedRows(0, -1, leftMargin, balanceTX - sectionSpacer, writer.getDirectContent());

		if (summaryMiscellaneousTable != null) {
			summaryMiscellaneousTable.setTotalWidth(250F);
			summaryMiscellaneousTable.writeSelectedRows(0, -1, page.getWidth() - leftMargin - summaryMiscellaneousTable.getTotalWidth(), earningsTX - sectionSpacer, writer.getDirectContent());
		}

		summaryLegendTable.setTotalWidth(650F);
		summaryLegendTable.writeSelectedRows(0, -1, leftMargin, 170F, writer.getDirectContent());
    }

    private void createPdfTablePage(PdfWriter writer, Document document, Agent agent, PdfPTable table, boolean addNewPage) throws Throwable {
        int start = table.getHeaderRows() + 1;

        for (int j=0; j <= table.getRows().size(); j++) {
        	if (((j > 0) && (j % MAX_LINE_COUNT == 0)) || (j == table.getRows().size())) {
        		pageCount++;
        		Rectangle page = document.getPageSize();
        		float height = document.getPageSize().getHeight();
        		float pos = height - 55;

        		headerFooter.writeHeaderFooter(writer, document, agent, this.pageCount);
        		table.setTotalWidth(page.getWidth() - document.leftMargin() - document.rightMargin());
        		table.writeSelectedRows(0, start, document.leftMargin(), pos, writer.getDirectContent());
        		table.writeSelectedRows(start, j, document.leftMargin(), pos - 32, writer.getDirectContent());

       			document.newPage();
        		document.setPageSize(PageSize.LETTER.rotate());
        		start = j;
        	}
        }
    }

    private boolean createChecks(PdfWriter writer, Document document, FileHandler fileHandler, Agent agent, int lineCount, PdfPTable table, float[] relativeWidths) throws Throwable {
    	Iterator<CS50record> cs50recs = agent.getCS50list();
    	if (cs50recs.hasNext()) {
    		// 2 blank lines and 2 header lines will be written out, so add 3 + the 1 that will be used
    		lineCount = this.checkPageBreak(lineCount + 3, writer, document, table, agent, relativeWidths);

	    	long checksTotal = 0;
    		StmtChecks checks = new StmtChecks();
	    	checks.writeHeader(table, relativeWidths.length);
	    	lineCount++;

	    	while(cs50recs.hasNext()) {
	    		CS50record cs50rec = (CS50record) cs50recs.next();
	    		lineCount = this.checkPageBreak(lineCount, writer, document, table, agent, relativeWidths);
	    		checks.writeDetail(table, cs50rec, relativeWidths.length);
		    	lineCount++;
	    		checksTotal += cs50rec.getCheckAmount();
	    	}

	    	// 1 blank line and 1 total line will be written out, so add 1 + the 1 that will be used
    		lineCount = this.checkPageBreak(lineCount + 1, writer, document, table, agent, relativeWidths);

			checks.writeBlankLine(table, relativeWidths.length);
	    	checks.writeTotal(table, checksTotal, relativeWidths.length);
	    	lineCount++;
	    	return true;
    	}
    	return false;
	}
}
