package com.conseco.commStmt;

import java.util.Calendar;

public class CS99TOTrecord {
	private String companyCode = "";
	private String agencyID = "";
	private String agentID = "";
	private String extractType = "";
	private String sectionType = "";
	private String ytdPrevTaxIncomeDesc = "";
	private long ytdPrevTaxIncomeAmount = 0;
	private String totalCurrentTaxEarnDesc = "";
	private long totalCurrentTaxEarnAmount = 0;
	private String totalCurrentAdvanceDesc = "";
	private long totalCurrentAdvanceAmount =0;
	private String ytdTaxIncomeDesc = "";
	private long ytdTaxIncomeAmount = 0;
	private String miscEarningsDesc = "";
	private long miscEarningsAmount = 0;
	private String systemID = "";
	private Calendar statementDate = Calendar.getInstance();

	public void parseRec(String CS99TOTRecord) {
		this.companyCode = CS99TOTRecord.substring(0, 3);
		this.agencyID = CS99TOTRecord.substring(3, 9);
		this.agentID = CS99TOTRecord.substring(9, 19);
		this.extractType = CS99TOTRecord.substring(19, 23);
		this.sectionType = CS99TOTRecord.substring(23, 24);
		this.ytdPrevTaxIncomeDesc = CS99TOTRecord.substring(24, 64);
		this.ytdPrevTaxIncomeAmount = RecordParseHelper.stringParse(CS99TOTRecord.substring(64, 79));
		this.totalCurrentTaxEarnDesc = CS99TOTRecord.substring(79, 119);
		this.totalCurrentTaxEarnAmount = RecordParseHelper.stringParse(CS99TOTRecord.substring(119, 134));
		this.totalCurrentAdvanceDesc = CS99TOTRecord.substring(134, 174);
		this.totalCurrentAdvanceAmount = RecordParseHelper.stringParse(CS99TOTRecord.substring(174, 189));
		this.ytdTaxIncomeDesc = CS99TOTRecord.substring(189, 229);
		this.ytdTaxIncomeAmount = RecordParseHelper.stringParse(CS99TOTRecord.substring(229, 244));
		this.miscEarningsDesc = CS99TOTRecord.substring(244, 284);
		this.miscEarningsAmount = RecordParseHelper.stringParse(CS99TOTRecord.substring(284, 299));
		this.systemID = CS99TOTRecord.substring(299, 302);
		this.statementDate = RecordParseHelper.parseDate(CS99TOTRecord.substring(302, 310));
	}

	public String getAgencyID() {
		return agencyID;
	}

	public String getAgentID() {
		return agentID;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public String getExtractType() {
		return extractType;
	}

	public long getMiscEarningsAmount() {
		return miscEarningsAmount;
	}

	public String getMiscEarningsDesc() {
		return miscEarningsDesc;
	}

	public String getSectionType() {
		return sectionType;
	}

	public Calendar getStatementDate() {
		return statementDate;
	}

	public String getSystemID() {
		return systemID;
	}

	public long getTotalCurrentAdvanceAmount() {
		return totalCurrentAdvanceAmount;
	}

	public String getTotalCurrentAdvanceDesc() {
		return totalCurrentAdvanceDesc;
	}

	public long getTotalCurrentTaxEarnAmount() {
		return totalCurrentTaxEarnAmount;
	}

	public String getTotalCurrentTaxEarnDesc() {
		return totalCurrentTaxEarnDesc;
	}

	public long getYtdPrevTaxIncomeAmount() {
		return ytdPrevTaxIncomeAmount;
	}

	public String getYtdPrevTaxIncomeDesc() {
		return ytdPrevTaxIncomeDesc;
	}

	public long getYtdTaxIncomeAmount() {
		return ytdTaxIncomeAmount;
	}

	public String getYtdTaxIncomeDesc() {
		return ytdTaxIncomeDesc;
	}
}
