/*
 * Modifications: Technical Enhancement #T0092
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ws;

import java.io.*;
import java.util.*;

import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.*;
import javax.xml.transform.stream.*;

import org.apache.commons.logging.*;
import org.w3c.dom.*;

import com.csc.fsg.life.biz.service.ServiceHistoryItem;
import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.common.config.*;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.tools.xml.*;
import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.engine.*;
import com.csc.fsg.life.xg.exceptions.*;
import com.csc.fsg.life.xg.function.transformations.*;
import com.csc.fsg.life.xg.numeric.utils.*;
import com.csc.fsg.life.xg.serverutils.FileUtil;

/**
 * @author mgandham
 */
public abstract class BaseXMLGEvent {

	protected static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	/** These variables don't change while the server is running. * */
	protected ControllerBean controllerBean;
	public ControllerBean getControllerBean() {

		return controllerBean;
	}
	protected boolean acordService = true;


	/**
	 * Utility method used to profile the service.
	 */
	protected void profileLog(TimeData data, String msg) {

		// If this is first log then ...
		if (data.startTime == -1) {
			data.startTime = System.currentTimeMillis();
			data.lastStartTime = data.startTime;
			data.endTime = data.startTime;
		} else {
			data.endTime = System.currentTimeMillis();
		}

		String timeMsg = "[" + controllerBean.getServiceName() + "." + Thread.currentThread().getName() + ": "
				+ ((data.endTime - data.lastStartTime) / 1000.0) + ", " + ((data.endTime - data.startTime) / 1000.0) + "] ";

		// reset last start time for next run.
		data.lastStartTime = data.endTime;

		log.info(timeMsg + msg);
	}

	/**
	 * @return
	 */
	public abstract Map<String, String> getHeaders();
    public abstract Object getServiceInputField(String fieldName);
    public abstract ApplicationEnvironmentBean getApplicationEnvironmentBean();

	/**
	 * Maps an Accord status response with the specified map.
	 */
	protected Document mapStatus(String statusMap, NamespaceInfo namespaceInfo, TimeData data) {

		// Get an override if applicable.
		String statMap = getMap(statusMap);

		// Build the input document.
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document doc = builder.newDocument();
			Element root = doc.createElement("response");
			doc.appendChild(root);

			return (Document) map(doc, namespaceInfo, statMap, data);
		} catch (Exception e) {
			// Should never happen.
			log.error("", e);
			return null;
		}
	}

	public String getMap(String map) {
		return map;
	}

	public static void dumpXercesVersion() {

		String version = "";
		try {
			Class<?> c = Class.forName("org.apache.xerces.impl.Version");
			Class<?>[] nullClass = null;
			java.lang.reflect.Method m = c.getMethod("getVersion", nullClass);
			Object[] nullObj = null;
			version = "Xerces version: " + (String) m.invoke(null, nullObj);
		} catch (Throwable e) {
			version = "Can't find xerces version.";
		}

		log.debug("Xerces Version: " + version);
	}
	/**
	 * Helper method to dump a DOM to the screen for debugging.
	 */
	public void dumpDOM(Document doc) {

		if (doc == null) {
			log.info("Null document in dumpDOM().");
			return;
		}
		XmlWriter writer = new XmlWriter(doc);
		StringBuffer sb = new StringBuffer();
		writer.printDOM(doc, sb);
		log.info(sb.toString());
	}

	/**
	 * Used for debugging to write a doc to a file.
	 */
	public static void fileDoc(Document doc, String outputFile) {

		try {
			XmlWriter xmlwriter = new XmlWriter(doc);
			StringBuffer sb = new StringBuffer();
			xmlwriter.printDOM(doc, sb);
			String contents = sb.toString();
			fileDoc(contents, outputFile);
		} catch (Exception e) {
			log.error("Failed to write document to: " + outputFile, e);
		}
	}

	/**
	 * Used for debugging to write a String to a file.
	 */
	public static void fileDoc(String contents, String outputFile) {

		BufferedWriter writer = null;
		try {
			writer = new BufferedWriter(new FileWriter(outputFile));
			writer.write(contents, 0, contents.length());
		} catch (Exception e) {
			log.error("Failed to write document to: " + outputFile, e);
		} finally {
			try {
				FileUtil.safeClose(writer);
			} catch (IOException e) {
				log.error("Failed to close the writer.", e);
			}
		}
	}
	/**
	 * Add the TransRefGUID, TransExeDate, and TransExeTime required fields to
	 * the response document.
	 * @param userContext
	 */
	protected void updateAcordDoc(Document document, String guidValue, String typeValue, String subTypeValue, UserContext userContext) {

		// Walk down to the TXLifeResponse element.

		// Get the root element - should be TXLife.
		Element root = document.getDocumentElement();
		Element resp = (Element) findChild(root, AcordElements.TXLIFE_RESPONSE);
		if (resp == null) {

			log.warn("Error: no \\TXLife\\TXLifeResponse element found, " + "can't add GUID, Date, Time.");
			return;
		}

		if (subTypeValue != null && subTypeValue.trim().length() > 0) {
			Element transSubType = (Element) findChild(resp, AcordElements.TRANS_SUB_TYPE);
			if (transSubType == null) {

				transSubType = document.createElementNS(root.getNamespaceURI(), AcordElements.TRANS_SUB_TYPE);
				transSubType.setAttribute(AcordElements.TC, subTypeValue);

				insertBeforeDateResult(resp, transSubType);
			}
		}

		Element transType = (Element) findChild(resp, AcordElements.TRANS_TYPE);
		if (transType == null) {

			transType = document.createElementNS(root.getNamespaceURI(), AcordElements.TRANS_TYPE);

			transType.setAttribute(AcordElements.TC, typeValue);

			// insert transType before TransSubType
			Element transSubType = (Element) findChild(resp, AcordElements.TRANS_SUB_TYPE);
			if (transSubType == null) {
				insertBeforeDateResult(resp, transType);
			} else {
				resp.insertBefore(transType, transSubType);
			}
		}

		Element guid = document.createElementNS(root.getNamespaceURI(), AcordElements.TRANS_REF_GUID);
		guid.appendChild(document.createTextNode(guidValue));
		resp.insertBefore(guid, transType);

		// The next child may be transSubType or may be another child.
		// If it is transSubType, get the next one.
		/*
		 * Element nextSibling = (Element)transType.getNextSibling(); if
		 * ((nextSibling != null) &&
		 * (nextSibling.getNodeName().equals("TransSubType"))) nextSibling =
		 * (Element)nextSibling.getNextSibling();
		 *
		 * Element tDate = document.createElement("TransExeDate");
		 * tDate.appendChild(document.createTextNode(CurrentDate.process(null,null).toString()));
		 * resp.insertBefore(tDate, nextSibling);
		 *
		 * Element tTime = document.createElement("TransExeTime");
		 * tTime.appendChild(document.createTextNode(CurrentTime.process(null,
		 * null).toString())); resp.insertBefore(tTime, nextSibling);
		 */

		Element transResult = (Element) findChild(resp, AcordElements.TRANS_RESULT);
		if (transResult != null) {

			// transResult = document.createElementNS(root.getNamespaceURI(), "TransResult");
			// resp.appendChild(transResult);
			Element resultInfo = (Element) findChild(transResult, AcordElements.RESULT_INFO);
			if (resultInfo != null) {

				List<ServiceHistoryItem> serviceHistory = userContext
						.getServiceHistory();
				if (serviceHistory != null && !serviceHistory.isEmpty()) {
					String messageKeys = "";
					for (ServiceHistoryItem historyItem : serviceHistory) {
						if (Constants.EMPTY_STRING.equals(messageKeys)){
							messageKeys = historyItem.getMessageKey();
						} else {
							messageKeys += ", " + historyItem.getMessageKey();
						}
					}
					resultInfo.setAttribute(AcordElements.PROBLEM_REF, messageKeys);
					transResult.appendChild(resultInfo);
				}

			}
		}
	}

	private void insertBeforeDateResult(Element parent, Element newElement) {

		// insert the element before TransExeDate
		Element transDate = (Element) findChild(parent, AcordElements.TRANS_EXE_DATE);
		if (transDate == null) {

			Element result = (Element) findChild(parent, AcordElements.TRANS_RESULT);
			if (result == null) {
				log.warn("Error: no \\TXLife\\TXLifeResponse\\TransResult element found, " + "can't add GUID, Date, Time.");
				return;
			}
			parent.insertBefore(newElement, result);
		} else {
			parent.insertBefore(newElement, transDate);
		}
	}

	/**
	 * Find the child of this node with the name 'name'.
	 *
	 * @param node
	 *            Searches the children of this element.
	 * @param name
	 *            Looks for children with this name.
	 */
	protected Node findChild(Element node, String name) {

		NodeList children = node.getChildNodes();
		for (int i = 0; i < children.getLength(); i++) {
			Node nextChild = children.item(i);

			if (name.equals(nextChild.getNodeName()) || name.equals(nextChild.getLocalName()))
				return nextChild;
		}
		return null;
	}

	protected Document buildAcordErrorDoc(XGException xge, String guidValue, String typeValue) {

		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document document = builder.newDocument();

			// Build a root element
			Element rootElement = document.createElement(AcordElements.TXLIFE);
			document.appendChild(rootElement);

			Element txLifeResponse = document.createElement(AcordElements.TXLIFE_RESPONSE);
			rootElement.appendChild(txLifeResponse);

			Element guid = document.createElement(AcordElements.TRANS_REF_GUID);
			guid.appendChild(document.createTextNode(guidValue));
			txLifeResponse.appendChild(guid);

			Element transType = document.createElement(AcordElements.TRANS_TYPE);
			transType.setAttribute("tc", typeValue);
			txLifeResponse.appendChild(transType);

			Element tDate = document.createElement(AcordElements.TRANS_EXE_DATE);
			tDate.appendChild(document.createTextNode(CurrentDate.process(null, null).toString()));
			txLifeResponse.appendChild(tDate);

			Element tTime = document.createElement(AcordElements.TRANS_EXE_TIME);
			tTime.appendChild(document.createTextNode(CurrentTime.process(null, null).toString()));
			txLifeResponse.appendChild(tTime);

			Element transResult = document.createElement(AcordElements.TRANS_RESULT);
			txLifeResponse.appendChild(transResult);

			Element resultCode = document.createElement(AcordElements.RESULT_CODE);
			transResult.appendChild(resultCode);
			resultCode.setAttribute(AcordElements.TC, "5");

			Element resultInfo = document.createElement(AcordElements.RESULT_INFO);
			transResult.appendChild(resultInfo);

			Element infoCode = document.createElement(AcordElements.RESULT_INFO_CODE);
			resultInfo.appendChild(infoCode);
			infoCode.appendChild(document.createTextNode("100"));

			Element infoMsg = document.createElement(AcordElements.RESULT_INFO_DESC);
			resultInfo.appendChild(infoMsg);
			String errorMsg = xge.getFullMessage();
			infoMsg.appendChild(document.createTextNode(errorMsg));

			return document;
		} catch (Exception e) {
			// rut-roh - If we get an exception building the error response
			// there is not much we can do.
			log.error("", e);
			return null;
		}
	}
	/**
	 * Maps a document using the Gateway.
	 *
	 * @param doc
	 *            Input document or CopybookData to map.
	 * @param map
	 *            Map name to use.
	 * @param data
	 *            Timing data structure.
	 * @return The return type will depend upon the map target type. If the
	 *         target is a document then a org.w3c.dom.Document will be
	 *         returned. If the target is copybook then a List of CopybookOutput
	 *         objects will be returned.
	 */
	protected Object map(Object input, NamespaceInfo nsInfo, String map, List<CopybookData> oldCopybooks, TimeData data) throws XGException {

		XGEngineInput requestInput = new XGEngineInput();
		requestInput.setMap(map);
		requestInput.setInput(input);
		requestInput.setNamespaceInfo(nsInfo);
		requestInput.setOldCopybooks(oldCopybooks);
		requestInput.setUserContext(controllerBean.getUserContext());
		requestInput.setServiceParam(controllerBean.getServiceParam());
        requestInput.setConverter(controllerBean.getConverter());

		boolean ascii = controllerBean.getHostCode().equalsIgnoreCase("ASCII") ? true : false;
		requestInput.setInputAscii(ascii);
		FormatHandler.setAscii(ascii);

		// Set for debugging.
		int level = getDebugLevel();
		requestInput.setDebugLevel(level);

		// Call the Gateway to get the request object.
		profileLog(data, "Mapping ...");

		IXGEngine engine = new GatewayCentral(false, // pass true for debug
				// info.
				getClass().getClassLoader());
		XGEngineOutput xgeOutput = engine.map(requestInput);
		Object result = xgeOutput.getResult();
		return result;
	}
	/**
	 * Gets the debug level that was passed as a SOAP Header.
	 */
	public int getDebugLevel() {

		Map<String, String> headers = getHeaders();
		String debugLevel = headers.get("debuglevel");
		log.info("Debug Level: " + debugLevel);
		int level = 0; // Default, no debugging.
		if (debugLevel != null) {
			try {
				level = Integer.parseInt(debugLevel);
			} catch (NumberFormatException nfe) {
			}
		}
		return level;
	}
	/**
	 * Maps an Accord status response with the specified map.
	 */
	protected Document mapStatus(String statusMap, NamespaceInfo namespaceInfo, TimeData data, String errorMessage) {

		Document document = mapStatus(statusMap, namespaceInfo, data);
		if (document != null) {
			Element root = document.getDocumentElement();
			Element resp = (Element) findChild(root, AcordElements.TXLIFE_RESPONSE);
			if (resp != null) {

				Element transResult = (Element) findChild(resp, AcordElements.TRANS_RESULT);
				if (transResult == null) {

					transResult = document.createElementNS(root.getNamespaceURI(), AcordElements.TRANS_RESULT);
					insertBeforeDateResult(resp, transResult);
				}
				Element resultInfo = (Element) findChild(transResult, AcordElements.RESULT_INFO);
				if (resultInfo == null) {
					resultInfo = document.createElement(AcordElements.RESULT_INFO);
					transResult.appendChild(resultInfo);
				}
				Element infoCode = (Element) findChild(resultInfo, AcordElements.RESULT_INFO_CODE);
				if (infoCode == null) {
					infoCode = document.createElement(AcordElements.RESULT_INFO_CODE);
					resultInfo.appendChild(infoCode);
					infoCode.appendChild(document.createTextNode("100"));
				}
				Element infoMsg = (Element) findChild(resultInfo, AcordElements.RESULT_INFO_DESC);
				if (infoMsg == null) {
					infoMsg = document.createElement(AcordElements.RESULT_INFO_DESC);
					resultInfo.appendChild(infoMsg);
				}
				infoMsg.appendChild(document.createTextNode(errorMessage));
			}
		}
		return document;
	}
	protected Object map(Object input, String map, TimeData data) throws XGException {

		NamespaceInfo nsInfo = new NamespaceInfo();
		return map(input, nsInfo, map, data);
	}

	protected Object map(Object input, NamespaceInfo nsInfo, String map, TimeData data) throws XGException {

		return map(input, nsInfo, map, null, data);
	}
	protected NamespaceInfo getNamespaceInfo(Element docElem) {

		NamespaceInfo nsInfo = new NamespaceInfo();
		nsInfo.setNamespacePrefix(docElem.getPrefix());
		nsInfo.setNamespaceURI(docElem.getNamespaceURI());
		nsInfo.setNamespaceXSI(docElem.getAttribute("xmlns:xsi"));
		nsInfo.setSchemaLocation(docElem.getAttribute("xsi:schemaLocation"));
		nsInfo.setNoNSSchemaLocation(docElem.getAttribute("xsi:noNamespaceSchemaLocation"));
		return nsInfo;
	}
    public static final void printDocument(org.w3c.dom.Document document, OutputStream out) {
        try {
            // Use a Transformer for output
            TransformerFactory tFactory = TransformerFactory.newInstance();
            Transformer transformer = tFactory.newTransformer();

            DOMSource source = new DOMSource(document);

            StreamResult result = new StreamResult(out);
            transformer.setOutputProperty("indent", "yes");
            transformer.transform(source, result);

        } catch (Exception e) {
            log.error("", e);
        }
    }
}
