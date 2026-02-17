package com.conseco.commStmt;

import java.util.Calendar;

public class CS50record {
	private String companyCode = "";
	private String agencyID = "";
	private String agentID = "";
	private String extractType = "";
	private String sectionType = "";
	private long checkAmount = 0;
	private String payeeName = "";
	private Calendar checkDate = Calendar.getInstance();
	private String systemID = "";
	private Calendar statementDate = Calendar.getInstance();

	public void parseRec(String CS50Record) {
		this.companyCode = CS50Record.substring(0, 3);
		this.agencyID = CS50Record.substring(3, 9);
		this.agentID = CS50Record.substring(9, 19);
		this.extractType = CS50Record.substring(19, 23);
		this.sectionType = CS50Record.substring(23, 24);
		this.checkAmount = RecordParseHelper.stringParse(CS50Record.substring(24, 39));
		this.payeeName = CS50Record.substring(39, 89);
		this.checkDate = RecordParseHelper.parseDate(CS50Record.substring(89, 97));
		this.systemID = CS50Record.substring(97, 100);
		this.statementDate = RecordParseHelper.parseDate(CS50Record.substring(100, 108));
	}

	public String getAgencyID() {
		return agencyID;
	}

	public String getAgentID() {
		return agentID;
	}

	public long getCheckAmount() {
		return checkAmount;
	}

	public Calendar getCheckDate() {
		return checkDate;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public String getExtractType() {
		return extractType;
	}

	public String getPayeeName() {
		return payeeName;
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
}
