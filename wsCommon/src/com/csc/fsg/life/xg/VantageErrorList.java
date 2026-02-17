/*
 * Modifications: Technical Enhancement #T0092
 */
package com.csc.fsg.life.xg;

import java.util.*;

public class VantageErrorList {

	private List<VantageErrorObject> vantageErrors = new ArrayList<VantageErrorObject>();
	private String acordTrx = "";

	/**
	 * Default Constructor - no errors added.
	 */
	public VantageErrorList() {
	}

	/**
	 * Helper Constructor to add a single error.
	 */
	public VantageErrorList(String code, String detail, String trx) {
		addError(code, detail, trx);
	}

	public List<VantageErrorObject> getVantageErrors() {
		return vantageErrors;
	}

	public String getAcordTrx() {
		return acordTrx;
	}

	public void setVantageErrors(List<VantageErrorObject> list) {
		vantageErrors = list;
	}

	public void setAcordTrx(String val) {
		acordTrx = val;
	}

	public void addError(String code, String detail, String trx) {
		vantageErrors.add(new VantageErrorObject(code, detail, trx));
	}
}
