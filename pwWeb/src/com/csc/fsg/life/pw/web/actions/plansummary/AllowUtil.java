/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.plansummary;

import java.io.*;
import java.util.*;

import javax.xml.parsers.*;

import org.w3c.dom.*;



/* Modifications: T0091 */

public class AllowUtil {

	public static Hashtable<String, Hashtable<String, Hashtable<String, String>>> infoXProduct = new Hashtable<String, Hashtable<String, Hashtable<String, String>>>();

	private static void init() throws Exception {
		InputStream is = AllowUtil.class.getResourceAsStream("/"
		        + "AdvPlanSummaryDesc.xml");

		DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory
		        .newInstance();
		DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
		Document doc = docBuilder.parse(is);

		Element productElement = (Element) doc.getElementsByTagName(
		        "PRODUCT_TYPE").item(0);

		NodeList products = productElement.getChildNodes(); // Annuity, UL and
		// Trad Elements

		for (int p = 0; p < products.getLength(); p++) {
			Node productTypeElement = products.item(p);

			if (!(productTypeElement instanceof Element))
				continue;

			NodeList fields = productTypeElement.getChildNodes();

			Hashtable<String, Hashtable<String, String>> prodData = new Hashtable<String, Hashtable<String, String>>();

			for (int i = 0; i < fields.getLength(); i++) {
				Node field = fields.item(i);

				if (!(field instanceof Element))
					continue;

				NodeList dataList = field.getChildNodes();

				Hashtable<String, String> data = new Hashtable<String, String>();

				for (int j = 0; j < dataList.getLength(); j++) {
					Node dataNode = dataList.item(j);

					if (!(dataNode instanceof Element))
						continue;

					Element dataElement = (Element) dataNode;
					String code = dataElement.getAttribute("CODE");
					String value = dataElement.getAttribute("DESC");

					data.put(code, value);
				}

				prodData.put(((Element) field).getAttribute("NAME"), data);
			}

			infoXProduct.put(((Element) productTypeElement).getTagName(),
			        prodData);

		}

	}

	public static Hashtable getInfoInHashTable(String product_prefix)
	        throws Exception {

		try {

			if (infoXProduct.isEmpty())
				init();

			if (product_prefix.equalsIgnoreCase("A"))
				return infoXProduct.get("ANNUITY");
			else if (product_prefix.equalsIgnoreCase("U"))
				return infoXProduct.get("UNIVERSAL");
			else if (product_prefix.equalsIgnoreCase("T"))
				return infoXProduct.get("TRADITIONAL");

			throw new Exception("Unknown product prefix " + product_prefix);

		} catch (Exception e) {
			throw e;
		}
	}

	

}
