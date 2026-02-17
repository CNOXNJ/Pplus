package com.conseco.commStmt;

import java.util.Calendar;

public class CS99LOBrecord {
	private String companyCode = "";
	private String agencyID = "";
	private String agentID = "";
	private String extractType = "";
	private String sectionType = "";
	private String businessCode = "";
	private String lobDescription = "";
	private long personalFirstYearCurrent = 0;
	private long personalFirstYearYTD = 0;
	private long personalRenewalCurrent = 0;
	private long personalRenewalYTD = 0;
	private long overwriteFirstYearCurrent = 0;
	private long overwriteFirstYearYTD = 0;
	private long overwriteRenewalCurrent = 0;
	private long overwriteRenewalYTD = 0;
	private String systemID = "";
	private Calendar statementDate = Calendar.getInstance();

	public CS99LOBrecord() {
	}

	public CS99LOBrecord(CS99TOTrecord cs99TOTrec) {
		this.companyCode = cs99TOTrec.getCompanyCode();
		this.agencyID = cs99TOTrec.getAgencyID();
		this.agentID = cs99TOTrec.getAgentID();
		this.extractType = cs99TOTrec.getExtractType();
		this.sectionType = cs99TOTrec.getSectionType();
		this.businessCode = "99";
		this.lobDescription = "MISCELLANEOUS EARNINGS";
		this.personalFirstYearCurrent = cs99TOTrec.getMiscEarningsAmount();
		this.personalFirstYearYTD = 0;
		this.personalRenewalCurrent = 0;
		this.personalRenewalYTD = 0;
		this.overwriteFirstYearCurrent = 0;
		this.overwriteFirstYearYTD = 0;
		this.overwriteRenewalCurrent = 0;
		this.overwriteRenewalYTD = 0;
		this.systemID = cs99TOTrec.getSystemID();
		this.statementDate = cs99TOTrec.getStatementDate();
	}

	public void parseRec(String CS99LOBRecord) {
		this.companyCode = CS99LOBRecord.substring(0, 3);
		this.agencyID = CS99LOBRecord.substring(3, 9);
		this.agentID = CS99LOBRecord.substring(9, 19);
		this.extractType = CS99LOBRecord.substring(19, 23);
		this.sectionType = CS99LOBRecord.substring(23, 24);
		this.businessCode = CS99LOBRecord.substring(24, 26);
		this.lobDescription = CS99LOBRecord.substring(26, 66);
		this.personalFirstYearCurrent = RecordParseHelper.stringParse(CS99LOBRecord.substring(66, 81));
		this.personalFirstYearYTD = RecordParseHelper.stringParse(CS99LOBRecord.substring(81, 96));
		this.personalRenewalCurrent = RecordParseHelper.stringParse(CS99LOBRecord.substring(96, 111));
		this.personalRenewalYTD = RecordParseHelper.stringParse(CS99LOBRecord.substring(111, 126));
		this.overwriteFirstYearCurrent = RecordParseHelper.stringParse(CS99LOBRecord.substring(126, 141));
		this.overwriteFirstYearYTD = RecordParseHelper.stringParse(CS99LOBRecord.substring(141, 156));
		this.overwriteRenewalCurrent = RecordParseHelper.stringParse(CS99LOBRecord.substring(156, 171));
		this.overwriteRenewalYTD = RecordParseHelper.stringParse(CS99LOBRecord.substring(171, 186));
		this.systemID = CS99LOBRecord.substring(186, 189);
		this.statementDate = RecordParseHelper.parseDate(CS99LOBRecord.substring(189, 197));
	}

	public String getAgencyID() {
		return agencyID;
	}

	public String getAgentID() {
		return agentID;
	}

	public String getBusinessCode() {
		return businessCode;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public String getExtractType() {
		return extractType;
	}

	public String getLobDescription() {
		return lobDescription;
	}

	public long getOverwriteFirstYearCurrent() {
		return overwriteFirstYearCurrent;
	}

	public long getOverwriteFirstYearYTD() {
		return overwriteFirstYearYTD;
	}

	public long getOverwriteRenewalCurrent() {
		return overwriteRenewalCurrent;
	}

	public long getOverwriteRenewalYTD() {
		return overwriteRenewalYTD;
	}

	public long getPersonalFirstYearCurrent() {
		return personalFirstYearCurrent;
	}

	public long getPersonalFirstYearYTD() {
		return personalFirstYearYTD;
	}

	public long getPersonalRenewalCurrent() {
		return personalRenewalCurrent;
	}

	public long getPersonalRenewalYTD() {
		return personalRenewalYTD;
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
