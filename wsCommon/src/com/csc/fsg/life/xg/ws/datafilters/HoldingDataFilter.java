package com.csc.fsg.life.xg.ws.datafilters;

/*
 * ENH880 :	Webservice Input Data Filter Support
 */

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class HoldingDataFilter extends DataFilterAdapter {

	public void filterData(Document requestDoc) {
		Element root = requestDoc.getDocumentElement();
		
		NodeList holdings = root.getElementsByTagNameNS("*", "Holding");
		if( root.getNamespaceURI() == null)
			holdings = root.getElementsByTagName("Holding");
		
		for (int i = 1; i < holdings.getLength(); i++) {
			Element holding = (Element) holdings.item(i);
			prune(holding);			
		}
		requestDoc.normalize();
	}
}
