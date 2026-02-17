/*
 * Modifications: Technical Enhancement #T0092
 */
package com.csc.fsg.life.webservices.test;

import java.io.*;
import java.util.*;

import javax.xml.namespace.*;
import javax.xml.parsers.*;
import javax.xml.rpc.Service;
import javax.xml.rpc.ServiceFactory;
import javax.xml.transform.*;
import javax.xml.transform.dom.*;
import javax.xml.transform.stream.*;

import org.apache.axis.client.Call;
import org.apache.axis.message.*;
import org.apache.axis.utils.*;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.*;
import org.xml.sax.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.serverutils.FileUtil;
import com.csc.fsg.life.xg.ws.*;

public class WebserviceTester {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	private String inputFileDir;
	//private boolean DEBUG = true;

	public WebserviceTester(String inputFile) {

		inputFileDir = inputFile;
	}

	public static void main(String[] args) {

		try {

			// Check the minimum arguements are there.
			if (args.length < 3) {
				log.info("Usage: user pwd file|directory "
								+ "[-debug level] [-map mapname] [-ep endpoint] [-output output_dir] "
								+ "[-mroind mroindoverride] [-mroreg mroregionoverride] [-system system] "
								+ "[-filecodes filecodesovride] [-timeout timeoutSec]");
				System.exit(1);
			}

			// First three arguements are fixed, the rest are optional.
			Variables variables = new Variables();
			variables.user = args[0];
			variables.password = args[1];
			String testFiles = args[2];
			String inputFileDir = null;
			String outputFileDir = null;
			int numberOfTests = 1;

			for (int i = 3; i < (args.length - 1); i++) {
				String nextArg = args[i];

				// Check that there is a value.
				String nextArgValue = args[i + 1];
				if (nextArgValue.startsWith("-")) {
					log.warn("Warning: Arguement '" + nextArg
							+ " with no value ... skipping.");
					continue;
				}
				i++;

				if (nextArg.equalsIgnoreCase("-debug")) {
					try {
						variables.debugLevel = Integer.parseInt(nextArgValue);
					} catch (NumberFormatException nfe) {
						variables.debugLevel = 0;
						log.warn("Warning: Invalid debug level: "
								+ nextArgValue);
					}
				} else if (nextArg.equalsIgnoreCase("-ep")) {
					variables.ep = nextArgValue;
				} else if (nextArg.equalsIgnoreCase("-output")) {
					//outputDir = nextArgValue;
					outputFileDir = nextArgValue;
				} else if (nextArg.equalsIgnoreCase("-map")) {
					variables.map = nextArgValue;
				} else if (nextArg.equalsIgnoreCase("-repeat")) {
					numberOfTests = Integer.parseInt(nextArgValue);
				} else if (nextArg.equalsIgnoreCase("-mroind")) {
					variables.mroindicator = nextArgValue;
				} else if (nextArg.equalsIgnoreCase("-mroreg")) {
					variables.mrocontrolregion = nextArgValue;
				} else if (nextArg.equalsIgnoreCase("-filecodes")) {
					variables.filecodes = nextArgValue;
				} else if (nextArg.equalsIgnoreCase("-system")) {
					variables.system = nextArgValue;
				} else if (nextArg.equalsIgnoreCase("-timeout")) {
					variables.timeout = Integer.parseInt(nextArgValue);
				}
			}

			log.info(variables.toString());

			File f = new File(testFiles);
			//System.out.println("My input file name: " + f.getName()); //DEBUG
			String[] files = null;
			if (f.isDirectory()) {
				inputFileDir = testFiles;
				files = f.list(new XMLFilenameFilter());
			} else {
				testFiles = testFiles.replace('/', '\\');
				int idx = testFiles.lastIndexOf("\\");
				if (idx > 0) {
					inputFileDir = testFiles.substring(0, idx);
					testFiles = testFiles.substring(idx + 1);
				}
				files = new String[1];
				files[0] = testFiles;
			}

			if (files != null) {
				WebserviceTester tester = new WebserviceTester(inputFileDir);
				//added new
				for (int i = 0; i < files.length; i++) {
					String filename = files[i];
					log.info("\nProcessing file " + i + ": " + filename);
					log.info("==================================================");

					long startTime = 0;
					long endTime = 0;
					double totalTime = 0;
					Element resultDocument = null;
					for (int runNum = 0; runNum < numberOfTests; runNum++) {
						startTime = System.currentTimeMillis();

						TimeData timeData = new TimeData();
						resultDocument = tester.processDoc(filename, variables,
								timeData);

						endTime = System.currentTimeMillis();
						double thisTime = ((endTime - startTime) / 1000.0);
						log.info("Service Time: " + thisTime);
						totalTime += thisTime;
					}

					log.info("Total:      " + totalTime);
					log.info("Average:    "
							+ roundDouble((totalTime / numberOfTests), 4));

					if (outputFileDir != null) {
						String outfile = outputFileDir + File.separator
								+ filename;
						tester.writeOutputFile(outfile, resultDocument);
					} else {
						DOM2Writer
								.serializeAsXML(resultDocument,
										new OutputStreamWriter(System.out),
										false, true);
					}
				}
			}
		} catch (Exception ex) {
			log.error("", ex);
		}
	}
	static public double roundDouble(double dval, int precision) {

		// Remove precision
		double pVal = Math.pow(10, precision);
		dval = dval * pVal;
		//System.out.println(" no prec: " + dval);

		// cast to a long
		long val = (long) dval;
		//System.out.println(" long: " + val);

		// Go back to a double
		double roundedVal = val;
		//System.out.println(" double: " + roundedVal);

		// add precision back in
		roundedVal = roundedVal / pVal;
		//System.out.println(" final: " + roundedVal);
		return roundedVal;
	}

	public Element processDoc(String filename, Variables variables,
			TimeData data) throws Exception {

		ServiceFactory factory = ServiceFactory.newInstance();
		QName epQname = new QName(variables.ep);
		QName vantageQname = new QName(variables.vantageNamespace,
				variables.vantageActor);
		QName opQname = new QName(variables.vantageNamespace, "service");
		Service service = factory.createService(epQname);

		Call call = (Call) service.createCall();

		// Set up handlers to get SOAP headers off of the response.
		//		HandlerRegistry reg = service.getHandlerRegistry();
		//		List handlers = reg.getHandlerChain(vantageQname);
		//		Map handlerConfig = new HashMap();
		//		handlerConfig.put("timedata", data);
		//		handlers.add(new HandlerInfo(ClientHandler.class, handlerConfig,
		// null));

		// Set the endpoint on the call.
		call.setTargetEndpointAddress(variables.ep);

		// NOTE: AXIS specific
		org.apache.axis.client.Call axisCall = call;
		axisCall.setTimeout(new Integer(variables.timeout * 1000)); //  Up the
		// timeout.

		// Set the operation to use.
		call.setOperationName(opQname);
		axisCall.setPortName(vantageQname);

		// Set the calling style to "document" for literal encoding.
		call.setProperty(Call.OPERATION_STYLE_PROPERTY, "document");
		call.setProperty(Call.USERNAME_PROPERTY, variables.user);
		call.setProperty(Call.PASSWORD_PROPERTY, variables.password);

		// Add applicable headers.
		if (variables.debugLevel > 0)
			addHeader(call, "debuglevel", "" + variables.debugLevel, variables);
		if (variables.map != null)
			addHeader(call, "map", variables.map, variables);
		if (variables.mroindicator != null)
			addHeader(call, "mroindicator", variables.mroindicator, variables);
		if (variables.mrocontrolregion != null)
			addHeader(call, "mrocontrolregion", variables.mrocontrolregion,
					variables);
		if (variables.filecodes != null)
			addHeader(call, "filecodes", variables.filecodes, variables);
		if (variables.system != null)
			addHeader(call, "system", variables.system, variables);

		Document doc = getInputDocument(filename);
		Element requestDoc = doc.getDocumentElement();

		// Build the parameter array's
		// NOTE: must use SOAPBodyElement with AXIS 1.1, is this an AXIS bug?
		// NOTE: mus set the namespace URI on th first input element - AXIS bug?
		SOAPBodyElement[] input = new SOAPBodyElement[1];
		input[0] = new org.apache.axis.message.SOAPBodyElement(requestDoc);
		input[0].setNamespaceURI(variables.vantageNamespace);

		// Invoke the service.
		long startTime = System.currentTimeMillis();
		List results = (List) call.invoke(input);
		long endTime = System.currentTimeMillis();
		data.clientWebServiceTime = (endTime - startTime);

		// Check that results have been received
		if (results.size() == 0)
			throw new Exception("No results returned from service");
		// The first result is the result document.
		Iterator itt = results.iterator();
		Object nextChild = itt.next();
		if (nextChild instanceof org.apache.axis.message.MessageElement)
			nextChild = ((org.apache.axis.message.MessageElement) nextChild)
					.getAsDOM();
		//Element resultDoc = (Element)nextChild;
		Element resultDocument = (Element) nextChild;
		log.info("RESULT:");
		//printDocument(resultDocument.getOwnerDocument(), System.out);
		//log.info("Service Time: " +((endTime - startTime) /
		// 1000.0));

		return resultDocument;
	}

	private void addHeader(Call call, String name, String value,
			Variables variables) {

		SOAPHeaderElement header = new SOAPHeaderElement(
				variables.vantageNamespace, name, value);
		header.setActor(variables.vantageActor);
		((org.apache.axis.client.Call) call).addHeader(header);
	}

	public Document getInputDocument(String inputFile) throws IOException,
			SAXException, ParserConfigurationException {

		String fname = inputFile;
		if (inputFileDir != null)
			fname = inputFileDir + File.separator + inputFile;
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document doc = builder.parse(new File(fname));

		//		if (DEBUG)
		//			printDocument(doc, new BufferedOutputStream(System.out));
		return doc;
	}

	public static final void printDocument(Document document, OutputStream out) {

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
	public void writeOutputFile(String outputFile, Element resultDoc)
			throws IOException {

		String contents = getXmlStream(resultDoc.getOwnerDocument());
		BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile));
		writer.write(contents, 0, contents.length());
		FileUtil.safeClose(writer);
	}

	public static String getXmlStream(Document doc) {

		try {
			Source source = new DOMSource(doc);

			// Result result = new StreamResult(new
			// OutputStreamWriter(System.out));
			StringWriter sw = new StringWriter();
			Result result = new StreamResult(sw);

			// Write the DOM document to the file
			TransformerFactory xformerFac = TransformerFactory.newInstance();
			//xformerFac.setAttribute("indent-number", new Integer(4));
			Transformer xformer = xformerFac.newTransformer();
			xformer.setOutputProperty(OutputKeys.INDENT, "yes");
			xformer.setOutputProperty(
					"{http://xml.apache.org/xslt}indent-amount", "4");
			xformer.transform(source, result);
			//            System.out.println(sw.toString());
			return sw.toString();
		} catch (TransformerConfigurationException e) {
		} catch (TransformerException e) {
		}
		return null;
	}
	public static class TimeData {
		public long clientWebServiceTime = 0;
		public long webServiceTime = 0;
		public long serviceTime = 0;
	}

	public static final class Variables {

		public final String vantageNamespace = "http://vantage";
		public final String vantageActor = "LifeWebService";
		public String ep = "http://cscappehc005:9082/lifews/services/Tx103";
		public int debugLevel = 0;
		public String mroindicator = null;
		public String mrocontrolregion = null;
		public String filecodes = null;
		public String system = null;
		public String map = null;
		// Default Timeout 15 mins
		public int timeout = 15 * 60;
		public String user = "db2xusr";
		public String password = "ANCHOR";

		public String toString() {

			StringBuffer sb = new StringBuffer();
			sb.append("End Point: " + ep);
			sb.append("\nDebug Level: " + debugLevel);
			if (map != null)
				sb.append("\nMap: " + map);
			if (mroindicator != null)
				sb.append("\nMro Indicator: " + mroindicator);
			if (mrocontrolregion != null)
				sb.append("\nMro Control Region: " + mrocontrolregion);
			if (filecodes != null)
				sb.append("\nFile Codes: " + filecodes);
			if (system != null)
				sb.append("\nSystem: " + system);

			sb.append("\ntimeout: " + timeout + "s");
			sb.append("\nuser: " + user);
			sb.append("\npassword: " + password);

			return sb.toString();
		}
	}
}