package com.conseco.commStmt;

import java.util.Calendar;

public class CS01record {
	private String companyCode = "";
	private String agencyID = "";
	private String agentID = "";
	private String extractType = "";
	private String statementIndicator = "";
	private String agentName = "";
	private String agentLastName = "";
	private String address1 = "";
	private String address2 = "";
	private String address3 = "";
	private String address4 = "";
	private String address5 = "";
	private String city = "";
	private String state = "";
	private String zipCode = "";
	private String country = "";
	private String corpIndividInd = "";
	private String taxID = "";
	private String holdCode = "";
	private String holdCodeDescription = "";
	private String systemID = "";
	private Calendar statementDate = Calendar.getInstance();

	public void parseRec(String CS01Record) {
		this.companyCode = CS01Record.substring(0, 3);
		this.agencyID = CS01Record.substring(3, 9);
		this.agentID = CS01Record.substring(9, 19);
		this.extractType = CS01Record.substring(19, 23);
		this.statementIndicator = CS01Record.substring(23, 24);
		this.agentName = CS01Record.substring(24, 104);
		this.agentLastName = CS01Record.substring(104, 139);
		this.address1 = CS01Record.substring(139, 174);
		this.address2 = CS01Record.substring(174, 209);
		this.address3 = CS01Record.substring(209, 244);
		this.address4 = CS01Record.substring(244, 279);
		this.address5 = CS01Record.substring(279, 314);
		this.city = CS01Record.substring(314, 344);
		this.state = CS01Record.substring(344, 347);
		this.zipCode = CS01Record.substring(347, 362);
		this.country = CS01Record.substring(362, 364);
		this.corpIndividInd = CS01Record.substring(364, 365);
		this.taxID = CS01Record.substring(365, 380);
		this.holdCode = CS01Record.substring(380, 381);
		this.holdCodeDescription = CS01Record.substring(381, 415);
		this.systemID = CS01Record.substring(415, 418);
		this.statementDate = RecordParseHelper.parseDate(CS01Record.substring(418, 426));

		if (this.agentLastName.trim().equals("")) {
			this.agentLastName = new String(this.agentName);
		}
	}

	public String getAddress1() {
		return address1;
	}

	public String getAddress2() {
		return address2;
	}

	public String getAddress3() {
		return address3;
	}

	public String getAddress4() {
		return address4;
	}

	public String getAddress5() {
		return address5;
	}

	public String getAgencyID() {
		return agencyID;
	}

	public String getAgentID() {
		return agentID;
	}

	public String getAgentLastName() {
		return agentLastName;
	}

	public String getAgentName() {
		return agentName;
	}

	public String getCity() {
		return city;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public String getCorpIndividInd() {
		return corpIndividInd;
	}

	public String getCountry() {
		return country;
	}

	public String getExtractType() {
		return extractType;
	}

	public String getHoldCode() {
		return holdCode;
	}

	public String getHoldCodeDescription() {
		return holdCodeDescription;
	}

	public String getState() {
		return state;
	}

	public Calendar getStatementDate() {
		return statementDate;
	}

	public String getStatementIndicator() {
		return statementIndicator;
	}

	public String getSystemID() {
		return systemID;
	}

	public String getTaxID() {
		return taxID;
	}

	public String getZipCode() {
		return zipCode;
	}

}
