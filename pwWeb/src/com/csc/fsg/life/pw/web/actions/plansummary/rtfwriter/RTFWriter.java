/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.plansummary.rtfwriter;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.HashMap;

import org.apache.commons.logging.Log;


import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.web.actions.plansummary.SummaryException;
import com.csc.fsg.life.pw.web.controller.BaseAction;
import com.csc.fsg.life.pw.web.controller.IResponse;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;

/**
 * Class RTFWriter
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class RTFWriter {

	private boolean gpInfo;

	private boolean loanInfo;

	private boolean chargesNFees;

	private boolean deathBenefits;

	private boolean lapseNFO;

	private boolean modePremiums;

	private boolean guarCashValues;

	private boolean costOfInsurance;

	private boolean guideLineProv;

	private boolean paymentLoads;

	private boolean targetInfo;

	private boolean isFromWIP;

	protected String fileName = "";

	private File file = null;

	private static Log _log = PWServerLogManager.getLog(RTFWriter.class
	        .getPackage().getName());

	/**
	 * Method setGPInfo
	 * 
	 * @param b
	 */

	public void setGPInfo(boolean b) {
		gpInfo = b;
	}

	/**
	 * Method getGPInfo
	 * 
	 * @return
	 */

	public boolean getGPInfo() {
		return gpInfo;
	}

	/**
	 * Method setLoanInfo
	 * 
	 * @param b
	 */

	public void setLoanInfo(boolean b) {
		loanInfo = b;
	}

	/**
	 * Method getLoanInfo
	 * 
	 * @return
	 */

	public boolean getLoanInfo() {
		return loanInfo;
	}

	/**
	 * Method setChargesNFees
	 * 
	 * @param b
	 */

	public void setChargesNFees(boolean b) {
		chargesNFees = b;
	}

	/**
	 * Method getChargesNFees
	 * 
	 * @return
	 */

	public boolean getChargesNFees() {
		return chargesNFees;
	}

	/**
	 * Method setCostOfInsurance
	 * 
	 * @param b
	 */

	public void setCostOfInsurance(boolean b) {
		costOfInsurance = b;
	}

	/**
	 * Method getCostOfInsurance
	 * 
	 * @return
	 */

	public boolean getCostOfInsurance() {
		return costOfInsurance;
	}

	/**
	 * Method setGuideLineProv
	 * 
	 * @param b
	 */

	public void setGuideLineProv(boolean b) {
		guideLineProv = b;
	}

	/**
	 * Method getGuideLineProv
	 * 
	 * @return
	 */

	public boolean getGuideLineProv() {
		return guideLineProv;
	}

	/**
	 * Method setPaymentLoads
	 * 
	 * @param b
	 */

	public void setPaymentLoads(boolean b) {
		paymentLoads = b;
	}

	/**
	 * Method getPaymentLoads
	 * 
	 * @return
	 */

	public boolean getPaymentLoads() {
		return paymentLoads;
	}

	/**
	 * Method setTargetInfo
	 * 
	 * @param b
	 */

	public void setTargetInfo(boolean b) {
		targetInfo = b;
	}

	/**
	 * Method getTargetInfo
	 * 
	 * @return
	 */

	public boolean getTargetInfo() {
		return targetInfo;
	}

	/**
	 * Method setDeathBenefits
	 * 
	 * @param b
	 */

	public void setDeathBenefits(boolean b) {
		deathBenefits = b;
	}

	/**
	 * Method getDeathBenefits
	 * 
	 * @return
	 */

	public boolean getDeathBenefits() {
		return deathBenefits;
	}

	/**
	 * Method setLapseNFO
	 * 
	 * @param b
	 */

	public void setLapseNFO(boolean b) {
		lapseNFO = b;
	}

	/**
	 * Method getLapseNFO
	 * 
	 * @return
	 */

	public boolean getLapseNFO() {
		return lapseNFO;
	}

	/**
	 * Method setModePremiums
	 * 
	 * @param b
	 */

	public void setModePremiums(boolean b) {
		modePremiums = b;
	}

	/**
	 * Method getModePremiums
	 * 
	 * @return
	 */

	public boolean getModePremiums() {
		return modePremiums;
	}

	/**
	 * Method setGuarCashValues
	 * 
	 * @param b
	 */

	public void setGuarCashValues(boolean b) {
		guarCashValues = b;
	}

	/**
	 * Method getGuarCashValues
	 * 
	 * @return
	 */

	public boolean getGuarCashValues() {
		return guarCashValues;
	}

	/**
	 * Method setIsFromWIP
	 * 
	 * @param b
	 */

	public void setIsFromWIP(boolean b) {
		isFromWIP = b;
	}

	// added by rakesh

	/**
	 * Method getFileNmae
	 * 
	 * @return
	 */

	public String getFileNmae() {
		return fileName;
	}

	/**
	 * Constructor RTFWriter
	 */

	public RTFWriter() {
	}

	/**
	 * Method setParameters
	 * 
	 * @param req
	 * @throws SummaryException
	 */

	public void setParameters(HashMap req) throws Exception {
	}

	/**
	 * Method getStream
	 * 
	 * @return
	 * @throws SummaryException
	 */

//	public String getStream() throws Exception {
//
//		String str = "";
//
//		StringBuffer sb = new StringBuffer();
//		BufferedReader bis = null;
//		try {
//			file = new File(fileName);
//			bis = new BufferedReader(new FileReader(file));
//
//			while ((str = bis.readLine()) != null) {
//				sb.append(str);
//			}
//	
//
//	
//		}finally{
//			if (bis!=null)
//				bis.close();
//			if (file!=null)
//				file.delete();
//		}
//		return sb.toString();
//
//	}

	/**
	 * Method writeToResponse - Write the file to the rsponse one line at a time
	 * 
	 * @param response
	 * @return
	 * @throws SummaryException
	 */

	public void writeToResponse(IResponse response) throws Exception {

		String str = "";
		BufferedReader bis = null;
		try {
			file = new File(fileName);
			bis = new BufferedReader(new FileReader(file));

			// Don't buffer entire file in memory like getStream() does.
			// Instead, write one line at a time to response. (Avoid OutOfMemory
			// exception.)
			while ((str = bis.readLine()) != null) {
				response.print(str);
			}

			response.println("");

		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}finally{
			if (bis!=null)
				bis.close();
		}
	}

	/**
	 * Method setAdditionalOptions
	 * 
	 * @param req
	 * @throws SummaryException
	 */

	public void setAdditionalOptions(HashMap req)  {

		if ((BaseAction.getRequestParam(req, "geninfo") != null)
		        && (BaseAction.getRequestParam(req, "geninfo").equals("true"))) {
			setGPInfo(true);
		}
		if ((BaseAction.getRequestParam(req, "loaninfo") != null)
		        && (BaseAction.getRequestParam(req, "loaninfo").equals("true"))) {
			setLoanInfo(true);
		}
		if ((BaseAction.getRequestParam(req, "charges") != null)
		        && (BaseAction.getRequestParam(req, "charges").equals("true"))) {
			setChargesNFees(true);
		}
		if ((BaseAction.getRequestParam(req, "guarcashvalue") != null)
		        && (BaseAction.getRequestParam(req, "guarcashvalue")
		                .equals("true"))) {
			setGuarCashValues(true);
		}
		if ((BaseAction.getRequestParam(req, "modeprem") != null)
		        && (BaseAction.getRequestParam(req, "modeprem").equals("true"))) {
			setModePremiums(true);
		}
		if ((BaseAction.getRequestParam(req, "lapseNFO") != null)
		        && (BaseAction.getRequestParam(req, "lapseNFO").equals("true"))) {
			setLapseNFO(true);
		}
		if ((BaseAction.getRequestParam(req, "deathben") != null)
		        && (BaseAction.getRequestParam(req, "deathben").equals("true"))) {
			setDeathBenefits(true);
		}
		if ((BaseAction.getRequestParam(req, "payload") != null)
		        && (BaseAction.getRequestParam(req, "payload").equals("true"))) {
			setPaymentLoads(true);
		}
		if ((BaseAction.getRequestParam(req, "targetinfo") != null)
		        && (BaseAction.getRequestParam(req, "targetinfo")
		                .equals("true"))) {
			setTargetInfo(true);
		}
		if ((BaseAction.getRequestParam(req, "guideline") != null)
		        && (BaseAction.getRequestParam(req, "guideline").equals("true"))) {
			setGuideLineProv(true);
		}
		if ((BaseAction.getRequestParam(req, "costofins") != null)
		        && (BaseAction.getRequestParam(req, "costofins").equals("true"))) {
			setCostOfInsurance(true);
		}

	}

	/**
	 * Method deleteFile
	 */

	public void deleteFile() {

		if (file != null) {
			boolean isDeleted = file.delete();
			if (isDeleted)
				_log.debug("Deleted file " + fileName);
			else
				_log.debug("****Delete file " + fileName+" failed**");
		}

	}

	/**
	 * Method generateFile
	 * 
	 * @throws SummaryException
	 */

	public void generateFile() throws Exception{
	}

	/**
	 * Method releaseConnection
	 * 
	 * @throws SummaryException
	 */

	public void releaseConnection() throws Exception {
	}

	/**
	 * Method isPlanFromWIP
	 * 
	 * @return
	 */

	public boolean isPlanFromWIP() {

		return isFromWIP;

	}

	// And all general methods used in three writers

}
