package com.csc.fsg.life.xg.utils;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerFactory;

public class XMLUtils {

	private static XMLUtils xmlUtils = null;
	
	private TransformerFactory transformerFactory;
	private Transformer transformer;
	private DocumentBuilderFactory documentBuilderFactory;
	private DocumentBuilder documentBuilder;


	private XMLUtils() throws TransformerConfigurationException, ParserConfigurationException{
		transformerFactory = TransformerFactory.newInstance();
		transformer = transformerFactory.newTransformer();
		documentBuilderFactory = DocumentBuilderFactory.newInstance();
		documentBuilder = documentBuilderFactory.newDocumentBuilder();
	}
	
	public static XMLUtils getInstance() throws TransformerConfigurationException, ParserConfigurationException{
		if( xmlUtils == null ) xmlUtils = new XMLUtils();
		return xmlUtils;
	}

	public TransformerFactory getTransformerFactory() {
		return transformerFactory;
	}

	public Transformer getTransformer() {
		return transformer;
	}

	public DocumentBuilderFactory getDocumentBuilderFactory() {
		return documentBuilderFactory;
	}

	public DocumentBuilder getDocumentBuilder() {
		return documentBuilder;
	}
}
