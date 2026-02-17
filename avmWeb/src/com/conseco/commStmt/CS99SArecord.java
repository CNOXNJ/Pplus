package com.conseco.commStmt;

import java.util.Calendar;

public class CS99SArecord {
	private String companyCode = "";
	private String agencyID = "";
	private String agentID = "";
	private String extractType = "";
	private String sectionType = "";
	private String sequenceNumber = "";
	private String accountDescription = "";
	private long accountPrimaryBalance = 0;
	private long accountSecondaryBalance1 = 0;
	private long accountSecondaryBalance2 = 0;
	private long accountAdvanceBalance = 0;
	private long accountDeferredBalance = 0;
	private String systemID = "";
	private Calendar statementDate = Calendar.getInstance();

	public void parseRec(String CS99SARecord) {
		this.companyCode = CS99SARecord.substring(0, 3);
		this.agencyID = CS99SARecord.substring(3, 9);
		this.agentID = CS99SARecord.substring(9, 19);
		this.extractType = CS99SARecord.substring(19, 23);
		this.sectionType = CS99SARecord.substring(23, 24);
		this.sequenceNumber = CS99SARecord.substring(24, 25);
		this.accountDescription = CS99SARecord.substring(25, 65);
		this.accountPrimaryBalance = RecordParseHelper.stringParse(CS99SARecord.substring(65, 80));
		this.accountSecondaryBalance1 = RecordParseHelper.stringParse(CS99SARecord.substring(80, 95));
		this.accountSecondaryBalance2 = RecordParseHelper.stringParse(CS99SARecord.substring(95, 110));
		this.accountAdvanceBalance = RecordParseHelper.stringParse(CS99SARecord.substring(110, 125));
		this.accountDeferredBalance = RecordParseHelper.stringParse(CS99SARecord.substring(125, 140));
		this.systemID = CS99SARecord.substring(140, 143);
		this.statementDate = RecordParseHelper.parseDate(CS99SARecord.substring(143, 151));
	}

	public long getAccountAdvanceBalance() {
		return accountAdvanceBalance;
	}

	public long getAccountDeferredBalance() {
		return accountDeferredBalance;
	}

	public String getAccountDescription() {
		return accountDescription;
	}

	public long getAccountPrimaryBalance() {
		return accountPrimaryBalance;
	}

	public long getAccountSecondaryBalance1() {
		return accountSecondaryBalance1;
	}

	public long getAccountSecondaryBalance2() {
		return accountSecondaryBalance2;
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

	public String getSectionType() {
		return sectionType;
	}

	public String getSequenceNumber() {
		return sequenceNumber;
	}

	public Calendar getStatementDate() {
		return statementDate;
	}

	public String getSystemID() {
		return systemID;
	}
}
