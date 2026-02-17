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
import com.csc.fsg.life.pw.web.actions.plansummary.AnnuitySummaryContent;
import com.csc.fsg.life.pw.web.actions.plansummary.CSCRtfTable;
import com.csc.fsg.life.pw.web.actions.plansummary.SummaryException;
import com.csc.fsg.life.pw.web.controller.BaseAction;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.lowagie.text.*;
import com.lowagie.text.rtf.RtfWriter2;

/* Modifications: T0103 */

/**
 * Class AnnuityWriter
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class AnnuityWriter extends RTFWriter {

	/**
	 * Constructor AnnuityWriter
	 */

	public AnnuityWriter() {
	}

	private Document doc = null;

	private Paragraph p = null;

	private String prefix = null;

	private Hashtable ht;

	private AnnuitySummaryContent annuitySummaryContent = null;

	private static Log _log = PWServerLogManager.getLog(AnnuityWriter.class
	        .getPackage().getName());

	private CSCRtfTable table = new CSCRtfTable();

	/**
	 * Method setParameters
	 * 
	 * @param req
	 * @throws SummaryException
	 */

	public void setParameters(HashMap req) throws Exception  {

	

			setAdditionalOptions(req);

			// setting variables in content class
			annuitySummaryContent = new AnnuitySummaryContent();
			// refactor plan key.
			String planCriteriaStream = (String) req.get(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY);
			PlanCriteriaTO planCriteria = new PlanCriteriaTO(new MapStream(planCriteriaStream));
			planCriteria.setPlanType("B");
			annuitySummaryContent.setData(planCriteria);
			annuitySummaryContent.set_declIntRateEffDate(BaseAction.getRequestParam(req,"declIntRateEffDate"));
			prefix = planCriteria.getProductPrefix();
			String envId = planCriteria.getEnvironment();
			annuitySummaryContent.setEnvironment(EnvironmentManager.getInstance().getEnvironment(envId));
			/*
			annuitySummaryContent.set_companyCode(BaseAction.getRequestParam(
			        req, "company"));
			annuitySummaryContent.set_productCode(BaseAction.getRequestParam(
			        req, "product"));
			annuitySummaryContent.set_planCode(BaseAction.getRequestParam(req,
			        "plan_code"));
			annuitySummaryContent.set_lob(BaseAction
			        .getRequestParam(req, "lob"));
			annuitySummaryContent.set_issueState(BaseAction.getRequestParam(
			        req, "issue_state"));
			annuitySummaryContent.set_effDate(BaseAction.getRequestParam(req,
			        "eff_date"));
			annuitySummaryContent.set_declIntRateEffDate(BaseAction
			        .getRequestParam(req, "declIntRateEffDate"));
			prefix = (BaseAction.getRequestParam(req, "product")).substring(0,
			        1);
			*/

			if (annuitySummaryContent.isPlanFromWip()) {
				setIsFromWIP(true);
			}
	
	} // end of setParameters

	/**
	 * Method generateFile
	 * 
	 * @throws SummaryException
	 */

	public void generateFile() throws SummaryException , Exception {

		// use all the display methods of AnnuitySummaryContent to create the
		// file

	
			boolean GPInfo = getGPInfo();
			boolean LoanInfo = getLoanInfo();
			boolean ChargesNFees = getChargesNFees();

			doc = new Document(PageSize.LETTER);
			fileName = Constants.ANNUITY_FILENAME + System.currentTimeMillis()
			        + Constants.ADVPLAN_FILEEXTN;

			RtfWriter2.getInstance(doc, new FileOutputStream(fileName));

			doc.open();

			long t = System.currentTimeMillis();

			p = new Paragraph("ACCUMULATION ANNUITY PLAN SUMMARY\n", table.headingFont);
			p.setAlignment(Element.ALIGN_CENTER);
			doc.add(p);
			p = new Paragraph("GENERAL CONTRACT INFORMATION:",
			        table.headingFont);
			doc.add(p);

			writeGeneralContractInfo();

			p = new Paragraph();
			p.setAlignment(Element.ALIGN_CENTER);
			doc.add(new Paragraph("\nCONTRACT LIMITS:", table.headingFont));
			writeContractLimits();
			writeChargesNFeesInfo();
			doc.add(new Paragraph("\nFUND INFORMATION:", table.headingFont));
			writeFundInfo();
			writeDollarCostInfo();
			writeLoanInfo();

			doc.add(new Paragraph("\nPOLICY LIMITS:", table.headingFont));
			doc.add(annuitySummaryContent.displayRidersAndBenefits());

			doc.add(new Paragraph("\nFEATURES:", table.headingFont));
			writeFeaturesInfo();

			if (GPInfo || LoanInfo || ChargesNFees) {
				doc.add(new Paragraph("\nADDITIONAL PLAN OPTIONS",
				        table.headingFont));
				ht = AllowUtil.getInfoInHashTable(prefix);
				if (GPInfo) {
					writeGPInfo();
				}

				if (LoanInfo) {
					writeAOLoanInfo();
				}

				if (ChargesNFees) {
					writeAOChargesNFees();
				}

			}

			_log.debug("time taken to complete writing"
			        + (System.currentTimeMillis() - t));

			annuitySummaryContent = null;
			System.gc();

			doc.close();

			/*
			 * if(annuitySummaryContent.connection != null)
			 * annuitySummaryContent.dbConnMgr.releaseConnection(annuitySummaryContent.connection);
			 */

	
	}

	private void writeGeneralContractInfo() throws SummaryException ,Exception{

	

			doc.add(annuitySummaryContent.displayProductName());
			doc.add(annuitySummaryContent.displayMarketSegment());
			doc.add(annuitySummaryContent.displayStateAvail());

		

	}

	private void writeContractLimits() throws SummaryException,Exception {



			doc.add(annuitySummaryContent.displayAgeDeter());
			doc.add(annuitySummaryContent.displayPaymentLimits());
			doc.add(annuitySummaryContent.displayTransferLimits());
			doc.add(annuitySummaryContent.displayMinTransfer());
			doc.add(annuitySummaryContent.displaySurrenderLimits());

	
	}

	private void writeChargesNFeesInfo() throws SummaryException ,Exception{

		

			doc.add(annuitySummaryContent.displaySurrenderCharges());
			doc.add(annuitySummaryContent.displayAdministrativeCharge());
			doc.add(annuitySummaryContent.displayTransactionFee());
			doc.add(annuitySummaryContent.displayPaymentLoads());

	

	}

	private void writeFundInfo() throws SummaryException ,Exception{

		

			doc.add(annuitySummaryContent.displayAllocationModels());
			doc.add(annuitySummaryContent.displayAllowableFunds());
			// display declared and guaranteed rates instead of fixed accounts
			// doc.add(annuitySummaryContent.displayFixedAccounts());
			doc.add(annuitySummaryContent.displayDeclaredRates());
			doc.add(annuitySummaryContent.displayGuaranteedRates());

	
	}

	private void writeDollarCostInfo() throws SummaryException,Exception {

	

			doc.add(annuitySummaryContent.displayDollarCostAvg());

		
	}

	private void writeLoanInfo() throws SummaryException,Exception {

		

			doc.add(new Paragraph("\nLOAN INFORMATION:", table.headingFont));
			doc.add(annuitySummaryContent.displayLoanIncCalc());
			doc.add(annuitySummaryContent.displayLoanLimits());
			doc.add(annuitySummaryContent.displayLoanLimitsIRSQualified());
			doc.add(annuitySummaryContent.displayLoanIntRates());
			doc.add(annuitySummaryContent.displayCollLoanIntRates());

		

	}

	private void writeGPInfo() throws SummaryException,Exception{

		
			doc.add(new Paragraph("GENERAL CONTRACT INFORMATION:",
			        table.headingFont));
			doc.add(annuitySummaryContent.displayGeneralContInfo(ht));
	
	

	}

	private void writeAOLoanInfo() throws SummaryException ,Exception{


			doc.add(new Paragraph("\nLOAN INFORMATION:", table.headingFont));
			doc.add(annuitySummaryContent.displayLoanInfo(ht));
	

	}

	private void writeAOChargesNFees() throws SummaryException,Exception {

	
			doc.add(new Paragraph("\nCHARGES AND FEES:", table.headingFont));
			doc.add(annuitySummaryContent.displayChargesNFees(ht));
	
	}

	private void writeFeaturesInfo() throws SummaryException,Exception {

		

			doc.add(annuitySummaryContent.displayMVA());
			doc.add(annuitySummaryContent.displayEquityIndex());
//			doc.add(annuitySummaryContent.displayPayoutPlans());

	

	}

	/**
	 * Method releaseConnection
	 * 
	 * @throws SummaryException
	 */

	public void releaseConnection() throws SummaryException {

	}

} // end of class

