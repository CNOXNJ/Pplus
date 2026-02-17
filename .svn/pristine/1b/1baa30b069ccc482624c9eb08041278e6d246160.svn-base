/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.plansummary.rtfwriter;

import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Hashtable;

import org.apache.commons.logging.Log;


import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.web.actions.plansummary.AllowUtil;
import com.csc.fsg.life.pw.web.actions.plansummary.CSCRtfTable;
import com.csc.fsg.life.pw.web.actions.plansummary.SummaryException;
import com.csc.fsg.life.pw.web.controller.BaseAction;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.lowagie.text.*;
import com.lowagie.text.rtf.RtfWriter2;

/* Modifications: T0103 */

/**
 * Class TradWriter
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TradWriter extends RTFWriter {

	com.csc.fsg.life.pw.web.actions.plansummary.TradSummaryContent tradSummContent = null;

	private Hashtable ht;

	private Document doc = null;

	private static Log _log = PWServerLogManager.getLog(TradWriter.class
	        .getPackage().getName());

	/**
	 * Method setParameters
	 * 
	 * @param req
	 * @throws SummaryException
	 */

	public void setParameters(HashMap req) throws Exception {

	

			setAdditionalOptions(req);

			tradSummContent = new com.csc.fsg.life.pw.web.actions.plansummary.TradSummaryContent();

			// refactor plan key.
			String planCriteriaStream = (String) req.get(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY);
			PlanCriteriaTO planCriteria = new PlanCriteriaTO(new MapStream(planCriteriaStream));
			//planCriteria.setPlanType("?");
			tradSummContent.setData(planCriteria);
			tradSummContent.set_declIntRateEffDate(BaseAction.getRequestParam(req,"declIntRateEffDate"));
			String envId = planCriteria.getEnvironment();
			tradSummContent.setEnvironment(EnvironmentManager.getInstance().getEnvironment(envId));
			/*

			tradSummContent.set_companyCode(BaseAction.getRequestParam(req,
			        "company"));

			tradSummContent.set_productCode(BaseAction.getRequestParam(req,
			        "product"));
			tradSummContent.set_planCode(BaseAction.getRequestParam(req,
			        "plan_code"));
			tradSummContent.set_lob(BaseAction.getRequestParam(req, "lob"));
			tradSummContent.set_issueState(BaseAction.getRequestParam(req,
			        "issue_state"));
			tradSummContent.set_effDate(BaseAction.getRequestParam(req,
			        "eff_date"));
			tradSummContent.set_declIntRateEffDate(BaseAction.getRequestParam(
			        req, "declIntRateEffDate"));
			*/

			if (tradSummContent.isPlanFromWip()) {
				setIsFromWIP(true);
			} else {
				ht = AllowUtil.getInfoInHashTable(planCriteria.getProductPrefix());
			}

	

	}

	/**
	 * Method displayTableBreak
	 * 
	 * @param tableName
	 * @return
	 * @throws SummaryException
	 */

	public Table displayTableBreak(String tableName) throws SummaryException, Exception  {

		CSCRtfTable table = null;

	
			table = new CSCRtfTable(1);

			table.addCSCHeaderCell("\n" + tableName, table.headingFont, 1, 1);

	

		return table.getCSCTable();

	}

	/**
	 * Method generateFile
	 * 
	 * @throws SummaryException
	 */

	public void generateFile() throws SummaryException , Exception {

		// use all the display methods of TradSummaryContent to create the file


			doc = new Document();
			doc.setPageSize(PageSize.LETTER);

			fileName = Constants.TRAD_FILENAME + System.currentTimeMillis()
			        + Constants.ADVPLAN_FILEEXTN;

			RtfWriter2.getInstance(doc, new FileOutputStream(fileName));

			doc.open();
			long stTime = System.currentTimeMillis();

			Paragraph p = new Paragraph("TRADITIONAL LIFE PLAN SUMMARY", new Font(
			        Font.HELVETICA, 14, Font.BOLD));

			p.setAlignment(Element.ALIGN_CENTER);
			doc.add(p);
			doc.add(displayTableBreak("GENERAL POLICY INFORMATION:"));
			doc.add(tradSummContent.displayProductName());
			doc.add(tradSummContent.displayDescp());
			doc.add(tradSummContent.displayStateAvail());
			doc.add(tradSummContent.displayAgeDeter());
			doc.add(tradSummContent.displayFormNumbers());

			doc.add(displayTableBreak("POLICY LIMITS:"));
			doc.add(tradSummContent.displayRidersAndBenefits());
			doc.add(tradSummContent.displayIssueAgeLimits());
			doc.add(tradSummContent.displayPolFaceAmtLimits());
			doc.add(tradSummContent.displayFaceAmtIncDecLimits());

			doc.add(displayTableBreak("MODE PREMIUMS:"));
			doc.add(tradSummContent.displayPremiumClass());
			doc.add(tradSummContent.displayStdPremiums());
			doc.add(tradSummContent.displaySplClassPremiums());
			doc.add(tradSummContent.displayModalFactors());
			doc.add(tradSummContent.displayPolicyFees());

			doc.add(tradSummContent.displayGurCashValues());
			doc.add(tradSummContent.displayDeathBenefits());

			doc.add(displayTableBreak("LAPSE/NFO:"));
			doc.add(tradSummContent.displayAPL());
			doc.add(tradSummContent.displayETI());
			doc.add(tradSummContent.displayRPUAndNetSglPreMorRates());

			doc.add(displayTableBreak(""));
			doc.add(tradSummContent.displayLoanInfo());
			doc.add(tradSummContent.displayLoanLimits());
			doc.add(tradSummContent.displayLoanIntRates());

			doc.add(displayTableBreak(""));
			doc.add(tradSummContent.displayDividends());

			if (getGPInfo() || getLoanInfo() || getDeathBenefits()
			        || getLapseNFO() || getModePremiums()
			        || getGuarCashValues() || getChargesNFees()) {
				doc.add(displayTableBreak("ADDITIONAL PLAN OPTIONS"));
			}
			if (getGPInfo()) {
				doc.add(displayTableBreak(""));
				doc.add(tradSummContent.displayGeneralContInfo(ht));
			}
			if (getLoanInfo()) {
				doc.add(displayTableBreak(""));
				doc.add(tradSummContent.displayLoanInfo(ht));
			}
			if (getDeathBenefits()) {
				doc.add(displayTableBreak(""));
				doc.add(tradSummContent.displayDeathBenifits(ht));
			}
			if (getLapseNFO()) {
				doc.add(displayTableBreak(""));
				doc.add(tradSummContent.displayAPLAppRules(ht));
				doc.add(tradSummContent.displayETIAppRules(ht));
				doc.add(tradSummContent.displayRPUAppRules(ht));
				doc.add(tradSummContent.displayVanishingPremRules(ht));
				doc.add(tradSummContent.displayNFOMethod(ht));

			}
			if (getModePremiums()) {
				doc.add(displayTableBreak(""));
				doc.add(tradSummContent.displayModePremiums(ht));
			}
			if (getGuarCashValues()) {
				doc.add(displayTableBreak(""));
				doc.add(tradSummContent.displayGuaranteedCashValues(ht));
			}
			if (getChargesNFees()) {
				doc.add(displayTableBreak(""));
				doc.add(tradSummContent.displayChargesAndFees(ht));
			}

			doc.close();

			_log.debug("finished writing     "
			        + (System.currentTimeMillis() - stTime));

	

	}


}
