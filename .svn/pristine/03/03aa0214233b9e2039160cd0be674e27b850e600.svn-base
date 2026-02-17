/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.commons.logging.Log;


import com.csc.fsg.life.pw.common.util.BrccConstants;
import com.csc.fsg.life.pw.web.actions.plansummary.CSCRtfTable;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.lowagie.text.*;
import com.lowagie.text.rtf.RtfWriter2;

/* Modifications: T0103, T0091, WMABASEIXI-4566 */

/**
 * Class BrccRtf
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class BrccRtf {

	private Document doc = null;

	private BrccRequestManager iBrccReq = null;

	private ArrayList<Table> reportTableAl = null;

	private HashMap<String, ArrayList<String>> reportNode = null;

	private static Log _log = PWServerLogManager.getLog(BrccRtf.class
	        .getPackage().getName());

	// private ArrayList tableAl=null;

	/**
	 * Constructor BrccRtf
	 * 
	 * @param iBrccReq
	 * @throws Exception
	 */

	public BrccRtf(BrccRequestManager iBrccReq) throws Exception {



			doc = new Document();
			doc.setPageSize(PageSize.LETTER);

			this.iBrccReq = iBrccReq;

			RtfWriter2.getInstance(doc, new java.io.FileOutputStream(
			        BrccConstants.fileName));

			doc.open();

			Paragraph p = new Paragraph("BUSINESS RULE CONTINUITY CHECK",
			        new Font(Font.HELVETICA, 20, Font.BOLD));

			p.setAlignment(Element.ALIGN_CENTER);
			doc.add(p);

	

	}

	/**
	 * Method getReportTable
	 * 
	 * @param successFlag
	 * @throws Exception
	 */

	public void getReportTable(boolean successFlag) throws Exception {

		CSCRtfTable table = null;

	
			table = new CSCRtfTable(2);

			// refactor plan key
			// WMABASEIXI-4566 - use getPlanKeyForDisplay
			String planInfo = iBrccReq.getPlanCriteria().getEnvironment() + ", " 
								+ iBrccReq.getPlanCriteria().getPlanKeyForDisplay(", ");
			planInfo = planInfo.trim();
			if(planInfo.endsWith(", ")){
				planInfo = planInfo.substring(0, planInfo.length()-2);
			}
			/*
			String issueState = iBrccReq.getIssueState();
			String lob = iBrccReq.getLob();

			String planInfo = iBrccReq.getEnvironment() + ","
							  + iBrccReq.getCompanyCode() + ","
							  + iBrccReq.getProduct() + ","
							  + iBrccReq.getPlanCode() + "," + issueState + ","
			        + lob + "," + iBrccReq.getEffectiveDate();
			*/
			planInfo += "\n";

			table.addCSCCell(planInfo, 1, 2);

			table.addCSCCell("", 1, 2);
			// SPR 2405

			/*
			 * if(successFlag==false) table.addCSCHeaderCell("Continuity Check
			 * Complete. Missing Information Noted.",table.subHeading,1,2); else
			 * table.addCSCHeaderCell("Continuity Check Successful for the
			 * following filters :",table.subHeading,1,2);
			 */

			table.addCSCHeaderCell("Category Filters", table.subHeading, 1, 2);

			String filterName = formatData(iBrccReq
			        .getFilterParameter(BrccConstants.SPL_CLASS));

			if ((filterName != null) && !filterName.trim().equals("")) {
				table.addCSCCell("Special Class");
				table.addCSCCell(filterName);
			} else {
				table.addCSCCell("Special Class");
				table.addCSCCell("Selection not made");
			}

			filterName = formatData(iBrccReq
			        .getFilterParameter(BrccConstants.PRM_CLASS));

			if ((filterName != null) && !filterName.trim().equals("")) {
				table.addCSCCell("Premium Class");
				table.addCSCCell(filterName);
			} else {
				table.addCSCCell("Premium Class");
				table.addCSCCell("Selection not made");
			}

			filterName = formatData(iBrccReq
			        .getFilterParameter(BrccConstants.TRX_CODE));

			if ((filterName != null) && !filterName.trim().equals("")) {
				table.addCSCCell("Transaction Code");
				table.addCSCCell(filterName);
			} else {
				table.addCSCCell("Transaction Code");
				table.addCSCCell("Selection not made");
			}

			filterName = formatData(iBrccReq
			        .getFilterParameter(BrccConstants.POL_TYPE));

			if ((filterName != null) && !filterName.trim().equals("")) {
				table.addCSCCell("Policy Type");
				table.addCSCCell(filterName);
			} else {
				table.addCSCCell("Policy Type");
				table.addCSCCell("Selection not made");
			}

			filterName = formatData(iBrccReq
			        .getFilterParameter(BrccConstants.SEX));

			if ((filterName != null) && !filterName.trim().equals("")) {
				table.addCSCCell("Sex");
				table.addCSCCell(filterName);
			} else {
				table.addCSCCell("Sex");
				table.addCSCCell("Selection not made");
			}

			filterName = formatData(iBrccReq
			        .getFilterParameter(BrccConstants.CALC_TYPE));

			if ((filterName != null) && !filterName.trim().equals("")) {
				table.addCSCCell("Calculation Type");
				table.addCSCCell(filterName);
			} else {
				table.addCSCCell("Calculation Type");
				table.addCSCCell("Selection not made");
			}

			table.addCSCCell("Policy Effective Date");
			if (iBrccReq.getFilterParameter(BrccConstants.POL_EFFECTIVE_DATE)[0]
			        .indexOf('/') != -1) {
				table
				        .addCSCCell(iBrccReq
				                .getFilterParameter(BrccConstants.POL_EFFECTIVE_DATE)[0]);
			} else if (iBrccReq
			        .getFilterParameter(BrccConstants.POL_EFFECTIVE_DATE)[0]
			        .indexOf('-') != -1) {
				table
				        .addCSCCell(iBrccReq
				                .getFilterParameter(BrccConstants.POL_EFFECTIVE_DATE)[0]);
			} else {
				table
				        .addCSCCell(formatDate(iBrccReq
				                .getFilterParameter(BrccConstants.POL_EFFECTIVE_DATE)[0]));
			}

			if (!iBrccReq.getFilterParameter(BrccConstants.FACE_AMOUNT)[0]
			        .trim().equals("")) {
				table.addCSCCell("Face Amount");
				if (iBrccReq.getFaceAmtHVCheck()) {
					table.addCSCCell("HighValues");
				} else {
					table.addCSCCell(iBrccReq.getPolFaceAmt());
				}
			} else {
				table.addCSCCell("Face Amount");
				table.addCSCCell("Selection not made");
			}

			String[] str = iBrccReq.getFilterParameter(BrccConstants.AGE);

			table.addCSCCell("Start Age");
			table.addCSCCell(str[0]);
			table.addCSCCell("End Age");
			table.addCSCCell(str[1]);

			str = iBrccReq.getFilterParameter(BrccConstants.DURATION);

			table.addCSCCell("Start Duration");
			table.addCSCCell(str[0]);

			table.addCSCCell("Start Duration Months");
			table.addCSCCell(str[2]);

			table.addCSCCell("End Duration");
			table.addCSCCell(str[1]);

			table.addCSCCell("End Duration Months");
			table.addCSCCell(str[3]);

			table.addCSCCell("", 1, 2);

			doc.add(table.getCSCTable());
		

	}

	/**
	 * Method getDoc
	 * 
	 * @return
	 */

	public Document getDoc() {
		return doc;
	}

	private String formatData(String[] str) {

		String temp = "";

		if (str != null) {
			for (String element : str) {
				temp += element + ",";
			}
			if (temp.length() > 0) {
				temp = temp.substring(0, (temp.length() - 1));
			}
		} else {
			temp = "";
		}

		return temp;

	}

	/**
	 * Method formatDate
	 * 
	 * @param date
	 * @return
	 */

	public String formatDate(String date) {

		String yy = date.substring(0, 4);
		String mm = date.substring(5, 7);
		String dd = date.substring(9);

		return mm + "/" + dd + "/" + yy;
	}

	/**
	 * Method addReportTable
	 * 
	 * @param table
	 * @throws Exception
	 */

	public void addReportTable(CSCRtfTable table) throws Exception {

	
			if (reportTableAl == null) {
				reportTableAl = new ArrayList<Table>();
			}

			reportTableAl.add(table.getCSCTable());

	

	}

	/**
	 * Method generateDocument
	 * 
	 * @throws Exception
	 */

	public void generateDocument() throws Exception {

	
			if (reportTableAl != null) {
				for (int i = 0; i < reportTableAl.size(); i++) {
					doc.add(reportTableAl.get(i));
				}

			}
			doc.close();
	

		_log.debug("finished writing     ");

	}

	/**
	 * Method getReportNodes
	 * 
	 * @return
	 */

	public HashMap<String, ArrayList<String>> getReportNodes() {

		if (reportNode == null) {
			reportNode = new HashMap<String, ArrayList<String>>();
		}

		return reportNode;
	}

	/**
	 * Method addReportNodeID
	 * 
	 * @param cbName
	 * @param paths
	 */

	public void addReportNodeID(String cbName, ArrayList<String> paths) {

		if (reportNode != null) {
			if (!reportNode.containsKey(cbName)) {
				reportNode.put(cbName, paths);
			} else {
				reportNode.remove(cbName);
				reportNode.put(cbName, paths);

			}
		}

	}

}
