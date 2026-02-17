/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T110X*/
package com.csc.fsg.life.pw.web.io.descriptor.wma;
import com.csc.fsg.life.pw.web.io.Row;

public class T110XRow extends Row {
public  	String	companyCode;
public 	String	 getCompanyCode() {	return companyCode;}
public void setCompanyCode(	String	newCompanyCode) {companyCode = newCompanyCode;}
public  	String	effectiveDate;
public 	String	 getEffectiveDate() {	return effectiveDate;}
public void setEffectiveDate(	String	newEffectiveDate) {effectiveDate = newEffectiveDate;}
public  	String	duration;
public 	String	 getDuration() {	return duration;}
public void setDuration(	String	newDuration) {duration = newDuration;}
public  	String	treasuryRate;
public 	String	 getTreasuryRate() {	return treasuryRate;}
public void setTreasuryRate(	String	newTreasuryRate) {treasuryRate = newTreasuryRate;}
}
/*------------End  T110XTableRowDescp.java-----------*/
