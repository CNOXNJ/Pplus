/**
 * 
 */
package com.csc.fsg.life.om;

import java.util.*;

import javax.xml.parsers.*;

import org.w3c.dom.*;

import com.csc.fsg.life.om.dao.model.*;

/**
 * @author mchintal
 */
public final class OMUtils {

	public static final String STATUS_READY = "R";
	public static final String STATUS_IN_PROGRESS = "I";
	public static final String STATUS_ERRORED = "E";
	public static final String STATUS_DONE = "D";

	/**
	 * Handles the exception. Call this method in all servlets to have one point
	 * of exception handling.
	 * 
	 * @param th
	 */
	public static void handleException(Throwable th) {

		th.printStackTrace();
	}

	/**
	 * Stops the Scheduler.
	 */
	public static void stopTimer(Timer timer) {

		if (timer != null) {
			timer.cancel();
		}
	}

	/**
	 * Creates a DOM document filled with Polling Criteria params.
	 * 
	 * @throws ParserConfigurationException
	 */
	public static Document createRequestDocument(IXmIndex iXmIndx)
			throws ParserConfigurationException {

		// Fill the document with values from polling criteria from
		// Systemconfig.xml
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder db = dbf.newDocumentBuilder();
		Document doc = db.newDocument();

		// create root elemnt
		Element root = doc.createElement("XMIndex");
		doc.appendChild(root);

		Element companyCodeEle = doc.createElement("companyCode");
		companyCodeEle.appendChild(doc.createTextNode(iXmIndx.getCompanyCode()));
		root.appendChild(companyCodeEle);

		Element masterIdEle = doc.createElement("masterId");
		masterIdEle.appendChild(doc.createTextNode(iXmIndx.getMasterId()));
		root.appendChild(masterIdEle);

		Element productCodeEle = doc.createElement("productCode");
		productCodeEle.appendChild(doc.createTextNode(iXmIndx.getProductCode()));
		root.appendChild(productCodeEle);

		Element statCompanyEle = doc.createElement("statCompany");
		statCompanyEle.appendChild(doc.createTextNode(iXmIndx.getStatCompany()));
		root.appendChild(statCompanyEle);

		Element planCodeEle = doc.createElement("planCode");
		planCodeEle.appendChild(doc.createTextNode(iXmIndx.getPlanCode()));
		root.appendChild(planCodeEle);

		Element trxCodeEle = doc.createElement("trxCode");
		trxCodeEle.appendChild(doc.createTextNode(iXmIndx.getTransactionCode()));
		root.appendChild(trxCodeEle);

		return doc;
	}

}
