package com.conseco.commStmt;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

public class Agent {
	private Company company = new Company();
	private String agency = "";
	private String agentID = "";
	private String agentName = "";
	private String address1 = "";
	private String address2 = "";
	private String address3 = "";
	private String address4 = "";
	private String city = "";
	private String state = "";
	private String zipCode = "";
	private String country = "";
	private Calendar statementDate = Calendar.getInstance();
	private String statementIndicator = "";
	private String agentLastName = "";
	private String taxID = "";
	private String holdCodeDescription = "";

	private List<CS50record> cs50Records = new ArrayList<CS50record>();
	private List<CS99LOBrecord> cs99LOBRecords = new ArrayList<CS99LOBrecord>();
	private List<CS99SArecord> cs99SARecords = new ArrayList<CS99SArecord>();
	private List<CS99TOTrecord> cs99TOTRecords = new ArrayList<CS99TOTrecord>();

	
	public Agent(CS01record CS01Record, FileHandler fileHandler) throws Throwable {
		this.company.setCompany(CS01Record.getCompanyCode());
		this.agency = CS01Record.getAgencyID();
		this.agentID = CS01Record.getAgentID();
		this.agentName = CS01Record.getAgentName();
		this.agentLastName = CS01Record.getAgentLastName();
		this.address1 = CS01Record.getAddress1();
		this.address2 = CS01Record.getAddress2();
		this.address3 = CS01Record.getAddress3();
		this.address4 = CS01Record.getAddress4();
		this.city = CS01Record.getCity();
		this.state = CS01Record.getState();
		this.zipCode = CS01Record.getZipCode();
		this.country = CS01Record.getCountry();
		this.statementDate = CS01Record.getStatementDate();
		this.statementIndicator = CS01Record.getStatementIndicator();
		this.taxID = CS01Record.getTaxID();
		this.holdCodeDescription = CS01Record.getHoldCodeDescription();

		// if this company does not print, suppress the printing
		if (!this.company.isPrintCompany()) {
			this.statementIndicator = "S";
		}

		boolean endOfSubFile = false;
		while (!endOfSubFile) {
			CS50record cs50Rec = fileHandler.readCS50File(this.company.getCompany(), this.agency, this.agentID);
			if (cs50Rec == null) {
				endOfSubFile = true;
			} else {
				cs50Records.add(cs50Rec);
			}
		}
		endOfSubFile = false;
		while (!endOfSubFile) {
			CS99LOBrecord cs99LOBRec = fileHandler.readCS99LOBFile(this.company.getCompany(), this.agency, this.agentID);
			if (cs99LOBRec == null) {
				endOfSubFile = true;
			} else {
				cs99LOBRecords.add(cs99LOBRec);
			}
		}
		endOfSubFile = false;
		while (!endOfSubFile) {
			CS99SArecord cs99SARec = fileHandler.readCS99SAFile(this.company.getCompany(), this.agency, this.agentID);
			if (cs99SARec == null) {
				endOfSubFile = true;
			} else {
				cs99SARecords.add(cs99SARec);
			}
		}
		endOfSubFile = false;
		while (!endOfSubFile) {
			CS99TOTrecord cs99TOTRec = fileHandler.readCS99TOTFile(this.company.getCompany(), this.agency, this.agentID);
			if (cs99TOTRec == null) {
				endOfSubFile = true;
			} else {
				cs99TOTRecords.add(cs99TOTRec);
				CS99LOBrecord cs99LOBRec = new CS99LOBrecord(cs99TOTRec);
				cs99LOBRecords.add(cs99LOBRec);
			}
		}
	}

	public String getAddress1() {
		return address1.trim();
	}

	public String getAddress2() {
		return address2.trim();
	}

	public String getAgency() {
		return agency.trim();
	}

	public String getAgentID() {
		return agentID.trim();
	}

	public String getAgentName() {
		return agentName.trim();
	}

	public String getCity() {
		return city.trim();
	}

	public String getCompany() {
		return company.getCompany().trim();
	}

	public String getState() {
		return state.trim();
	}

	public String getZipCode() {
		StringBuffer sb = new StringBuffer();
		if (zipCode.trim().length() > 5) {
			sb.append(zipCode.substring(0, 5));
			sb.append("-");
			sb.append(zipCode.substring(5).trim());
		} else {
			sb.append(zipCode.trim());
		}
		return sb.toString();
	}

	public String getAddress3() {
		return address3.trim();
	}

	public String getAddress4() {
		return address4.trim();
	}

	public String getCountry() {
		return country.trim();
	}

	public String getStatementIndicator() {
		return statementIndicator;
	}

	public String getTaxID() {
		return taxID.trim();
	}

	public String getHoldCodeDescription() {
		return holdCodeDescription;
	}

	public String getStatementDate(boolean withSlashes) {
		StringBuffer sb = new StringBuffer();
		if (!withSlashes) {
			sb.append(this.statementDate.get(Calendar.YEAR));
		}

		int month = this.statementDate.get(Calendar.MONTH) + 1;
		if (month < 10) {
			sb.append("0");
		}
		sb.append(month);
		if (withSlashes) {
			sb.append("/");
		}

		int day = this.statementDate.get(Calendar.DAY_OF_MONTH);
		if (day < 10) {
			sb.append("0");
		}
		sb.append(day);
		if (withSlashes) {
			sb.append("/");
		}

		if (withSlashes) {
			sb.append(this.statementDate.get(Calendar.YEAR));
		}
		return sb.toString();
	}

	public String getCompanyName() {
		return company.getCompanyName().trim();
	}

	public String getCompanyAddress() {
		return company.getAddress().trim();
	}

	public String getCompanyCity() {
		return company.getCity().trim();
	}

	public String getCompanyState() {
		return company.getState().trim();
	}

	public String getCompanyZipCode() {
		return company.getZipCode().trim();
	}

	public String getCompanyExtra() {
		return company.getCompanyExtra();
	}

	public String getFileNetCompanyType() {
		return company.getFileNetCompanyType();
	}

	public Iterator<CS50record> getCS50list() {
		return cs50Records.iterator();
	}

	public Iterator<CS99LOBrecord> getCS99LOBlist() {
		return cs99LOBRecords.iterator();
	}

	public Iterator<CS99SArecord> getCS99SAlist() {
		return cs99SARecords.iterator();
	}

	public Iterator<CS99TOTrecord> getCS99TOTlist() {
		return cs99TOTRecords.iterator();
	}

	public String getFileName() {
		StringBuffer fileName = new StringBuffer();
		fileName.append(this.getStatementDate(false));
		fileName.append("_");
		fileName.append(this.getAgentID());
		fileName.append(".pdf");

		return fileName.toString();
	}

	public String getFileNetAgentName() {
		// replace all colons and commas with spaces
		int ix = this.agentLastName.indexOf(':');
		while (ix > 0) {
			this.agentLastName = this.agentLastName.replace(':', ' ');
			ix = this.agentLastName.indexOf(':');
		}
		ix = this.agentLastName.indexOf(',');
		while (ix > 0) {
			this.agentLastName = this.agentLastName.replace(',', ' ');
			ix = this.agentLastName.indexOf(',');
		}

		// return at most the first 25 characters
		if (this.agentLastName.trim().length() > 25) {
			return this.agentLastName.substring(0, 25);
		}
		return this.agentLastName.trim();
	}
}
