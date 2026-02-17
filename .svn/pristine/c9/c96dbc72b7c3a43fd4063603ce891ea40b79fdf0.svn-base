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
import com.csc.fsg.life.pw.web.actions.plansummary.ULSummaryContent;
import com.csc.fsg.life.pw.web.controller.BaseAction;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.lowagie.text.*;
import com.lowagie.text.rtf.RtfWriter2;

/* Modifications: T0103 */

/**
 * Class ULWriter
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ULWriter extends RTFWriter {

	private Document doc = null;

	private Paragraph p = null;

	private CSCRtfTable table = new CSCRtfTable();

	private String prefix = null;

	private Hashtable ht;

	private ULSummaryContent ulSummaryContent = null;

	private static Log _log = PWServerLogManager.getLog(ULWriter.class
	        .getPackage().getName());

	/**
	 * Method setParameters
	 * 
	 * @param req
	 * @throws SummaryException
	 */

	public void setParameters(HashMap req) throws Exception {

	

			setAdditionalOptions(req);
			ulSummaryContent = new ULSummaryContent();
			// refactor plan key.
			String planCriteriaStream = (String) req.get(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY);
			PlanCriteriaTO planCriteria = new PlanCriteriaTO(new MapStream(planCriteriaStream));
			//planCriteria.setPlanType("?");
			ulSummaryContent.setData(planCriteria);
			ulSummaryContent.set_declIntRateEffDate(BaseAction.getRequestParam(req,"declIntRateEffDate"));
			prefix = planCriteria.getProductPrefix();
			String envId = planCriteria.getEnvironment();
			ulSummaryContent.setEnvironment(EnvironmentManager.getInstance().getEnvironment(envId));
			/*
			ulSummaryContent.set_companyCode(BaseAction.getRequestParam(req,
			        "company"));
			ulSummaryContent.set_productCode(BaseAction.getRequestParam(req,
			        "product"));
			ulSummaryContent.set_planCode(BaseAction.getRequestParam(req,
			        "plan_code"));
			ulSummaryContent.set_lob(BaseAction.getRequestParam(req, "lob"));
			ulSummaryContent.set_issueState(BaseAction.getRequestParam(req,
			        "issue_state"));
			ulSummaryContent.set_effDate(BaseAction.getRequestParam(req,
			        "eff_date"));
			ulSummaryContent.set_declIntRateEffDate(BaseAction.getRequestParam(
			        req, "declIntRateEffDate"));
			prefix = (BaseAction.getRequestParam(req, "product")).substring(0,
			        1);
			*/

			if (ulSummaryContent.isPlanFromWip()) {
				setIsFromWIP(true);
			}


	} // end of setParameters

	/**
	 * Method generateFile
	 * 
	 * @throws SummaryException
	 */

	public void generateFile() throws SummaryException, Exception  {

	

			doc = new Document(PageSize.LETTER);
			fileName = Constants.UL_FILENAME + System.currentTimeMillis()
			        + Constants.ADVPLAN_FILEEXTN;
			RtfWriter2.getInstance(doc, new FileOutputStream(fileName));

			doc.open();
			long t = System.currentTimeMillis();

			p = new Paragraph("UNIVERSAL LIFE PLAN SUMMARY \n",
			        table.headingFont);
			p.setAlignment(Element.ALIGN_CENTER);
			doc.add(p);
			p = new Paragraph("GENERAL CONTRACT INFORMATION:\n ",
			        table.headingFont);
			doc.add(p);

			doc.add(ulSummaryContent.displayProductName());
			doc.add(ulSummaryContent.displayMarketType());

			doc.add(ulSummaryContent.displayStateAvail());
			doc.add(ulSummaryContent.displayAgeDeter());
			doc.add(new Paragraph("POLICY LIMITS:", table.headingFont));
			doc.add(ulSummaryContent.displayRidersAndBenefits());

			// doc.add(new Paragraph("ISSUE AGE LIMITS:",table.headingFont));

			doc.add(ulSummaryContent.displayMinIssueAge());
			doc.add(ulSummaryContent.displayMaxIssueAge());

			doc.add(ulSummaryContent.displayMinPolicyFaceAmt());
			doc.add(ulSummaryContent.displayFaceAmtIncDecLimits());

			doc.add(ulSummaryContent.displayTransferLimits());
			doc.add(ulSummaryContent.displayMinTransfer());

			// doc.add(new Paragraph("SURRENDER LIMITS:", table.headingFont));
			doc.add(ulSummaryContent.displaySurrLimits());
			doc.add(ulSummaryContent.displayResidualValue());
			doc.add(ulSummaryContent.displaySurrPenaltyLimits());

			doc.add(new Paragraph("COST OF INSURANCE:", table.headingFont));
			doc.add(ulSummaryContent.displayPremClasses());
			doc.add(ulSummaryContent.displayStdCoiRates());
			doc.add(ulSummaryContent.displaySplCoiRates());
			// doc.add(new Paragraph("COI RISK LOADS:",table.headingFont));
			doc.add(ulSummaryContent.displayCOIRiskLoads());

			doc.add(ulSummaryContent.displayGuidePrem());

			doc.add(ulSummaryContent.displayPaymentLoads());

			doc.add(new Paragraph("FUND INFORMATION:", table.headingFont));
			doc.add(ulSummaryContent.displayAllowableFunds());
			doc.add(ulSummaryContent.displayFixedAccounts());

			doc.add(new Paragraph("DOLLAR COST AVERAGING:", table.headingFont));
			doc.add(ulSummaryContent.displayDollarCostAvg());

			doc.add(new Paragraph("LOAN INFORMATION :", table.headingFont));
			doc.add(ulSummaryContent.displayLoanIncCalc());
			doc.add(ulSummaryContent.displayLoanLimits());
			doc.add(ulSummaryContent.displayLoanIntRates());
			doc.add(ulSummaryContent.displayCollLoanIntRates());

			doc.add(new Paragraph("TARGETS:", table.headingFont));
			doc.add(ulSummaryContent.displayTargets());

			// doc.add(new Paragraph("CHARGES AND FEES:",table.headingFont));
			doc.add(new Paragraph("SURRENDER CHARGES:", table.headingFont));
			doc.add(ulSummaryContent.displayChargesNFees());

			if (getGPInfo() || getCostOfInsurance() || getGuideLineProv()
			        || getPaymentLoads() || getLoanInfo() || getTargetInfo()
			        || getChargesNFees()) {
				doc.add(new Paragraph("ADDITIONAL PLAN OPTIONS\n",
				        table.headingFont));
				ht = AllowUtil.getInfoInHashTable(prefix);

				if (getGPInfo()) {
					doc.add(ulSummaryContent.displayGeneralContInfo(ht));
				}

				if (getCostOfInsurance()) {
					doc.add(ulSummaryContent.displayCostOfIns(ht));
				}

				if (getGuideLineProv()) {
					doc.add(ulSummaryContent.displayGuidelineProv(ht));
				}

				if (getPaymentLoads()) {
					doc.add(ulSummaryContent.displayPaymentLoads(ht));
				}

				if (getLoanInfo()) {
					doc.add(ulSummaryContent.displayLoanInfo(ht));
				}

				if (getTargetInfo()) {
					doc.add(ulSummaryContent.displayTargetInfo(ht));
				}

				if (getChargesNFees()) {
					doc.add(ulSummaryContent.displayChargesNFees(ht));
				}
			}

			_log.debug("time taken to complete writing"
			        + (System.currentTimeMillis() - t));
			doc.close();

	
	}

	

}
