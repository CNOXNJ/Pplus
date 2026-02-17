package com.csc.fsg.life.xg.exportimport;

import java.io.*;

import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.*;
import org.xml.sax.*;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.serverutils.FileUtil;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;

/**
 * The Class ExportImport.
 */
public class ExportImport {

	/** The env key. */
	protected String envKey;
	/** The env. */
	protected EnvironmentInitializer env;
	/** The doc build. */
	protected DocumentBuilder docBuild = null;
	private Transformer transformer;

	/**
	 * The Constructor.
	 * 
	 * @param envKey the env key
	 * 
	 * @throws XGException the XG exception
	 */
	public ExportImport(String envKey) throws XGException {

		this.envKey = envKey;
		// Initialize the items that can be used for multiple exports or
		// imports.
		try {
			env = EnvironmentInitializer.getInstance(envKey);
			// Establish an xml document builder.
			docBuild = DocumentBuilderFactory.newInstance().newDocumentBuilder();
			transformer = TransformerFactory.newInstance().newTransformer();
		} catch (ParserConfigurationException e) {
			throw new XGException("Unable to build document handler: " + e.toString());
		} catch (TransformerConfigurationException e) {
			throw new XGException("Unable to build transformer: " + e.toString());
		}
	}

	/**
	 * Parses the input.
	 * 
	 * @param f the f
	 * 
	 * @return the element
	 * 
	 * @throws XGException the XG exception
	 */
	public static final Element parseInput(File f) throws XGException {

		FileReader fileReader = null;
		try {
			// Read the passed file.
			fileReader = new FileReader(f);
			int size = (int) f.length();
			char[] data = new char[size];
			int charsRead = 0;
			while (charsRead < size) {
				charsRead += fileReader.read(data, charsRead, size);
			}
			// Parse the file's content into an xml document.
			InputSource source = new InputSource(new ByteArrayInputStream(new String(data).getBytes()));
			DocumentBuilder newDocBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
			return newDocBuilder.parse(source).getDocumentElement();
		} catch (FileNotFoundException e) {
			throw new XGException("Unable to find " + f.getName() + ": " + e.toString());
		} catch (IOException e) {
			throw new XGException("Unable to read " + f.getName() + ": " + e.toString());
		} catch (SAXException e) {
			throw new XGException("Unable to parse " + f.getName() + ": " + e.toString());
		} catch (ParserConfigurationException e) {
			throw new XGException("Unable to parse " + f.getName() + ": " + e.toString());
		} finally {
			try {
				FileUtil.safeClose(fileReader);
			} catch (IOException e) {
				throw new XGException("Unable to close " + f.getName() + ": " + e.toString());
			}
		}
	}

	/**
	 * Builds xml expression from import xml.
	 * 
	 * @param root root document
	 * 
	 * @return expresion string
	 * 
	 * @throws TransformerException the transformer exception
	 */
	public String buildExpression(Element root) throws TransformerException {

		NodeList nl = root.getChildNodes();
		int len = nl.getLength();
		Element expr = null;
		for (int i = 0; i < len; i++) {
			Node node = nl.item(i);
			if (node instanceof Element) {
				Element elem = (Element) node;
				if (elem.getTagName().equals("expression")) {
					expr = elem;
					break;
				}
			}
		}
		if (expr == null) {
			return "";
		}

		transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
		transformer.setOutputProperty(OutputKeys.INDENT, "no");
		DOMSource source = new DOMSource(expr);

		StringWriter writer = new StringWriter();
		StreamResult result = new StreamResult(writer);
		transformer.transform(source, result);
		String exprStr = writer.toString();

		while (true) {
			// int index = exprStr.indexOf("\r\n");
			int index = exprStr.indexOf(Constants.NEXTLINE);
			if (index == -1) {
				break;
			}
			exprStr = exprStr.substring(0, index) + exprStr.substring(index + Constants.NEXTLINE.length());
		}
		while (true) {
			// int index = exprStr.indexOf("\t");
			int index = exprStr.indexOf(Constants.TAB);
			if (index == -1) {
				break;
			}
			exprStr = exprStr.substring(0, index) + exprStr.substring(index + Constants.TAB.length());
		}

		return exprStr;
	}

	/**
	 * Returns an empty string if passed in string is null otherwise string gets
	 * trimmed.
	 * 
	 * @param str string to be converted
	 * 
	 * @return a string
	 */
	public static String safeString(String str) {

		if (str == null)
			return "";
		return str.trim();
	}

	/**
	 * Returns an empty string if passed in Integer is null otherwise Integer in
	 * string format.
	 * 
	 * @param integer the integer
	 * 
	 * @return the string
	 */
	public static String safeString(Integer integer) {

		if (integer == null)
			return "";
		return integer.toString();
	}

	/**
	 * Returns an empty string if passed in date is null otherwise date in
	 * string format.
	 * 
	 * @param date the date
	 * 
	 * @return the string
	 */
	public static String safeString(java.sql.Date date) {

		if (date == null)
			return "";
		return String.valueOf(date.getTime());
	}

	/**
	 * Gets the env.
	 * 
	 * @return the env
	 */
	public EnvironmentInitializer getEnv() {

		return env;
	}

	/**
	 * Returns DOM Document builder.
	 * 
	 * @return the docBuild
	 */
	public DocumentBuilder getDocBuild() {

		return docBuild;
	}
}
