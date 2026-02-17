/*
 * Modifications: Technical Enhancement #T0092
  * Modifications: Technical Enhancement #T0106
  */
package com.csc.fsg.life.xg.ws;

import java.io.*;
import java.util.*;

import javax.xml.parsers.*;

import org.apache.commons.logging.*;
import org.w3c.dom.*;

import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.common.util.*;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.copybook.output.*;
import com.csc.fsg.life.xg.exceptions.*;
import com.csc.fsg.life.xg.serverutils.FileUtil;

/**
 * Performs the request map via XML Gateway.
 */
public class MapWebService implements ILifeWebService {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);

	/**
	 * Service initialization.
	 */
	public void init(Object ctx) {

	}

	/**
	 * @param requestDoc Request document in ACCORD format pulled from the SOAP
	 *            message.
	 * @param con DataBase connection to back-end system.
	 * @param databaseschema DB Schema for that connection.
	 * @param data Profile data object.
	 */
	public Document getResponseDoc(BaseXMLGEvent service, Document requestDoc,
			ServiceParam param, TimeData data) throws XGException {
		ControllerBean controllerBean = service.getControllerBean();
		// Create the input for the Gateway for the request.
		service.profileLog(data, "Starting " + controllerBean.getServiceName()
				+ " service ...");

		// Get the map name from the headers.
		Map<String, String> headers = service.getHeaders();
		String map = headers.get("map");
		service.profileLog(data, "Operating on map: " + map);

		// Debug level must be at least 1 for this service to work so
		// force the debug level to 1 if not set.
		if (service.getDebugLevel() < 1)
			headers.put("debuglevel", "1");

		// Map from input to output docuemnt.
		Object result = service.map(requestDoc, map, data);
		if (result instanceof Document)
			return (Document) result;
		List copybookResult = (List) result;
		storeMapperOutput(service, copybookResult, "ebcdic.txt");

		return buildResponseXML(copybookResult);
	}

	public static final Document buildResponseXML(List copybookResult) {
		// Build a document of the copybook results.
		try {
			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			DocumentBuilder builder = factory.newDocumentBuilder();
			Document doc = builder.newDocument();
			Element root = doc.createElement("result");
			doc.appendChild(root);

			for (Iterator itt = copybookResult.iterator(); itt.hasNext();) {
				CopybookData cpData = (CopybookData) itt.next();
				StringBuffer asciiBuf = cpData.getAsciiTree();

				// Normalize data for XML transmission.
				String ascii = TagHelper.normalize(asciiBuf.toString());

				// Create this copybook element.
				Element nextCopybook = doc.createElement("copybook");
				nextCopybook.setAttribute("name", cpData.getName());
				// nextCopybook.setAttribute("mapid", "" + cpData.getMapId());

				// Create the text node for the data.
				Text dataNode = doc.createTextNode(ascii);
				nextCopybook.appendChild(dataNode);

				// Append this node to the root.
				root.appendChild(nextCopybook);
			}

			return doc;
		} catch (Exception e) {
			log.error("Map system failure in copybook dumping.", e);
			return null;
		}
	}

	private final void storeMapperOutput(BaseXMLGEvent service, List dataList,
			String of) {
		if ((service.getDebugLevel() != 3) && (service.getDebugLevel() != 4))
			return;
		if (dataList == null || dataList.isEmpty()) {
			log.info("Unable to write " + of);
			return;
		}
		Iterator iter = dataList.iterator();

		String outFileName = System.getProperty("user.dir");
		if (of == null || of.trim().length() == 0)
			outFileName = outFileName + File.separator + "cpyMapperOut.txt";
		else
			outFileName = outFileName + File.separator + of;

		FileOutputStream writer = null;
		try {
			log.info("Saving output to: " + outFileName);
			writer = new FileOutputStream(outFileName, false);
			
			while (iter.hasNext()) {
				Object element = iter.next();
				if (!(element instanceof CopybookData))
					return;
				CopybookData data = (CopybookData) element;
				byte[] concatenatedBuffer = data.getByteArray();
				if (service.getDebugLevel() == 3) {
					writer.write(concatenatedBuffer, 0,	concatenatedBuffer.length);
				} else {
					writer.write(data.getAsciiTree().toString().getBytes());
				}
				writer.write("\r\n".getBytes());
			}
			writer.flush();
		} catch (FileNotFoundException e1) {
			log.error("", e1);
		} catch (IOException e2) {
			log.error("", e2);
		} finally {
			try {
				FileUtil.safeClose(writer);
			} catch (Exception e) {
				log.error("", e);
			}
		}
	}
}
