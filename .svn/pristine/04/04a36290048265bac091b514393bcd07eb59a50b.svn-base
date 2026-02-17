package com.conseco.commStmt;

import java.util.Calendar;

public class CS10record {
	private String companyCode = "";
	private String agencyID = "";
	private String agentID = "";
	private String extractType = "";
	private String sectionType = "";
	private String advanceSequence = "";
	private String groupID = "";
	private String writingAgentID = "";
	private String policyNumber = "";
	private Calendar issueDate = Calendar.getInstance();
	private String transcationCode = "";
	private long commissionRate = 0;
	private long splitPercentage = 0;
	private long advanceRate = 0;
	private String planDescription = "";
	private String replacementFlag = "";
	private String lineType = "";
	private String transactionID = "";
	private long premiumAmount = 0;
	private long commissionAmount = 0;
	private long advanceAmount = 0;
	private long recoveryAmount = 0;
	private long recoupAmount = 0;
	private long outstandingAdvanceAmount = 0;
	private Calendar effectiveDate = Calendar.getInstance();
	private String duration = "";
	private String paymentMode = "";
	private String insuredName = "";
	private String groupName = "";
	private Calendar statementDate = Calendar.getInstance();
	private String payDescription = "";
	private String writingAgentName = "";
	private String systemID = "";

	public void parseRec(String CS10Record) {
		this.companyCode = CS10Record.substring(0, 3);
		this.agencyID = CS10Record.substring(3, 9);
		this.agentID = CS10Record.substring(9, 19);
		this.extractType = CS10Record.substring(19, 23);
		this.sectionType = CS10Record.substring(23, 24);
		this.advanceSequence = CS10Record.substring(24, 25);
		this.groupID = CS10Record.substring(25, 40);
		this.writingAgentID = CS10Record.substring(40, 50);
		this.policyNumber = CS10Record.substring(50, 65);
		this.issueDate = RecordParseHelper.parseDate(CS10Record.substring(65, 73));
		this.transcationCode = CS10Record.substring(73, 76);
		this.commissionRate = RecordParseHelper.stringParse(CS10Record.substring(76, 84));
		this.splitPercentage = RecordParseHelper.stringParse(CS10Record.substring(84, 91));
		this.advanceRate = RecordParseHelper.stringParse(CS10Record.substring(91, 98));
		this.planDescription = CS10Record.substring(98, 136);
		this.replacementFlag = CS10Record.substring(136, 138);
		this.lineType = CS10Record.substring(138, 178);
		this.transactionID = CS10Record.substring(178, 182);
		this.premiumAmount = RecordParseHelper.stringParse(CS10Record.substring(182, 197));
		this.commissionAmount = RecordParseHelper.stringParse(CS10Record.substring(197, 212));
		this.advanceAmount = RecordParseHelper.stringParse(CS10Record.substring(212, 227));
		this.recoveryAmount = RecordParseHelper.stringParse(CS10Record.substring(227, 242));
		this.recoupAmount = RecordParseHelper.stringParse(CS10Record.substring(242, 257));
		this.outstandingAdvanceAmount = RecordParseHelper.stringParse(CS10Record.substring(257, 272));
		this.effectiveDate = RecordParseHelper.parseDate(CS10Record.substring(272, 280));
		this.duration = CS10Record.substring(280, 282);
		this.paymentMode = CS10Record.substring(282, 286);
		this.insuredName = CS10Record.substring(286, 336);
		this.groupName = CS10Record.substring(336, 386);
		this.payDescription = CS10Record.substring(386, 436);
		this.writingAgentName = CS10Record.substring(436, 486);
		this.systemID = CS10Record.substring(486, 489);
		this.statementDate = RecordParseHelper.parseDate(CS10Record.substring(489, 497));
	}

	public long getAdvanceAmount() {
		return advanceAmount;
	}

	public long getAdvanceRate() {
		return advanceRate;
	}

	public String getAdvanceSequence() {
		return advanceSequence;
	}

	public String getAgencyID() {
		return agencyID;
	}

	public String getAgentID() {
		return agentID;
	}

	public long getCommissionAmount() {
		return commissionAmount;
	}

	public long getCommissionRate() {
		return commissionRate;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public String getDuration() {
		if (duration.substring(0, 1).equals("0")) {
			return " " + duration.substring(1);
		}
		return duration;
	}

	public Calendar getEffectiveDate() {
		return effectiveDate;
	}

	public String getExtractType() {
		return extractType;
	}

	public String getGroupID() {
		return groupID;
	}

	public String getGroupName() {
		return groupName;
	}

	public String getInsuredName() {
		return insuredName;
	}

	public String getInsuredName(int maxLength) {
		if (insuredName != null) {
			if (insuredName.length() > maxLength) {
				return insuredName.substring(0, maxLength);
			}
		}
		return insuredName;
	}

	public Calendar getIssueDate() {
		return issueDate;
	}

	public String getLineType() {
		return lineType;
	}

	public long getOutstandingAdvanceAmount() {
		return outstandingAdvanceAmount;
	}

	public String getPayDescription() {
		return payDescription;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public String getPlanDescription() {
		return PlanDescriptionDAO.getPlanDescriptionFromAVM(planDescription);
	}

	public String getPolicyNumber() {
		return policyNumber;
	}

	public long getPremiumAmount() {
		return premiumAmount;
	}

	public long getRecoupAmount() {
		return recoupAmount;
	}

	public long getRecoveryAmount() {
		return recoveryAmount;
	}

	public String getSectionType() {
		return sectionType;
	}

	public long getSplitPercentage() {
		return splitPercentage;
	}

	public Calendar getStatementDate() {
		return statementDate;
	}

	public String getSystemID() {
		return systemID;
	}

	public String getTransactionID() {
		return transactionID;
	}

	public String getTranscationCode() {
		return transcationCode + this.getReplacementFlag();
	}

	public String getWritingAgentID() {
		return writingAgentID;
	}

	public String getWritingAgentName() {
		return writingAgentName;
	}

	public String getReplacementFlag() {
		if (replacementFlag.trim().equals("")) {
			return "";
		}
		return "-" + replacementFlag.trim();
	}
}
