/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.plansummary.rtfwriter;

import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.HashMap;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.apache.commons.logging.Log;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;


import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.web.actions.plansummary.PayoutSummaryContent;
import com.csc.fsg.life.pw.web.actions.plansummary.CSCRtfTable;
import com.csc.fsg.life.pw.web.actions.plansummary.SummaryException;
import com.csc.fsg.life.pw.web.controller.BaseAction;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.lowagie.text.Document;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.rtf.RtfWriter2;
import com.lowagie.text.Table;

/* Modifications: T0103, T0091 */

/**
 * Class PayoutWriter: Responsible for generation of Payout Plan Summary
 */

public class PayoutWriter extends RTFWriter {

	/**
	 * Constructor PayoutWriter
	 */

	public PayoutWriter() {
	}

	private Document doc = null;

	private Paragraph p = null;

//	private String prefix = null;

	private PayoutSummaryContent payoutSummaryContent = null;

	private static Log _log = PWServerLogManager.getLog(PayoutWriter.class
	        .getPackage().getName());

	private CSCRtfTable table = new CSCRtfTable();

	/**
	 * Method setParameters
	 * 
	 * @param req
	 * @throws SummaryException
	 */

	public void setParameters(HashMap req) throws Exception {

	

			setAdditionalOptions(req);

			// setting variables in content class
			payoutSummaryContent = new PayoutSummaryContent();
			// refactor plan key.
			String planCriteriaStream = (String) req.get(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY);
			PlanCriteriaTO planCriteria = new PlanCriteriaTO(new MapStream(planCriteriaStream));
			planCriteria.setPlanType("W");
			payoutSummaryContent.setData(planCriteria);
			payoutSummaryContent.set_declIntRateEffDate(BaseAction.getRequestParam(req,"declIntRateEffDate"));
		//	prefix = planCriteria.getProductPrefix();
			String envId = planCriteria.getEnvironment();
			payoutSummaryContent.setEnvironment(EnvironmentManager.getInstance().getEnvironment(envId));
			/*
			payoutSummaryContent.set_companyCode(BaseAction.getRequestParam(
			        req, "company"));
			payoutSummaryContent.set_productCode(BaseAction.getRequestParam(
			        req, "product"));
			payoutSummaryContent.set_planCode(BaseAction.getRequestParam(req,
			        "plan_code"));
			payoutSummaryContent
			        .set_lob(BaseAction.getRequestParam(req, "lob"));
			payoutSummaryContent.set_issueState(BaseAction.getRequestParam(req,
			        "issue_state"));
			payoutSummaryContent.set_effDate(BaseAction.getRequestParam(req,
			        "eff_date"));
			payoutSummaryContent.set_declIntRateEffDate(BaseAction
			        .getRequestParam(req, "declIntRateEffDate"));
			prefix = (BaseAction.getRequestParam(req, "product")).substring(0,
			        1);
			*/

			if (payoutSummaryContent.isPlanFromWip()) {
				setIsFromWIP(true);
			}
	
	} // end of setParameters

	/**
	 * Method generateFile: Create the file driven by XML description
	 * 
	 * @throws SummaryException
	 */

	public void generateFile() throws SummaryException , Exception {

	
			// create the RTF doc
			doc = new Document(PageSize.LETTER);
			fileName = Constants.PAYOUT_FILENAME + System.currentTimeMillis()
			        + Constants.ADVPLAN_FILEEXTN;

			RtfWriter2.getInstance(doc, new FileOutputStream(fileName));

			doc.open();

			long t = System.currentTimeMillis();

			// Add the main title
			p = new Paragraph("PAYOUT ANNUITY PLAN SUMMARY", table.headingFont);
			p.setAlignment(com.lowagie.text.Element.ALIGN_CENTER);
			doc.add(p);

			// Open and parse the XML description
			InputStream is = PayoutWriter.class
			        .getResourceAsStream("/PayoutPlanSummary.xml");

			DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory
			        .newInstance();
			DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
			org.w3c.dom.Document xmldoc = docBuilder.parse(is);

			// Get the Page elements
			NodeList pages = xmldoc.getElementsByTagName("Page");

			for (int pa = 0; pa < pages.getLength(); pa++) {
				Node pageElement = pages.item(pa);

				if (!(pageElement instanceof Element))
					continue;

				// Add the Page title
				p = new Paragraph("\n"
				        + ((Element) pageElement).getAttribute("title"),
				        table.headingFont);
				doc.add(p);

				// Get the Sections within the Page
				NodeList sections = pageElement.getChildNodes();

				for (int sec = 0; sec < sections.getLength(); sec++) {
					Node section = sections.item(sec);

					if (!(section instanceof Element))
						continue;

					// Build a map of all the text translations in this Section
					NodeList xlates = section.getChildNodes();

					HashMap<String, String> xlateMap = new HashMap<String, String>();

					for (int f = 0; f < xlates.getLength(); f++) {
						Node xlate = xlates.item(f);
						if (!(xlate instanceof Element))
							continue;

						Element xlateElement = (Element) xlate;
						xlateMap.put(xlateElement.getAttribute("key"),
						        xlateElement.getAttribute("value"));
					}

					Element sectionElement = (Element) section;
					// Call the Section handler
					Table sectionTable = payoutSummaryContent.displaySection(
					        sectionElement.getAttribute("name"), sectionElement
					                .getAttribute("title"), xlateMap);
					if (sectionTable != null)
						doc.add(sectionTable);
				}

			}

			_log.debug("time taken to complete writing"
			        + (System.currentTimeMillis() - t));
			doc.close();

			/*
			 * if(payoutSummaryContent.connection != null)
			 * payoutSummaryContent.dbConnMgr.releaseConnection(payoutSummaryContent.connection);
			 */

	
	}

	

} // end of class

