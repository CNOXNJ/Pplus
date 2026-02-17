package com.csc.fsg.life.pw.common.stream;

/**
 * Bean for TW66X fund allocation
 */
public class FundAllocation {
	private String fundNumber;

	private String allocType;

	private String allocPct;

	public String getFundNumber() {
		return fundNumber;
	}

	public void setFundNumber(String newFundNumber) {
		fundNumber = newFundNumber;
	}

	public String getAllocType() {
		return allocType;
	}

	public void setAllocType(String newAllocType) {
		allocType = newAllocType;
	}

	public String getAllocPct() {
		return allocPct;
	}

	public void setAllocPct(String newAllocPct) {
		allocPct = newAllocPct;
	}
}
