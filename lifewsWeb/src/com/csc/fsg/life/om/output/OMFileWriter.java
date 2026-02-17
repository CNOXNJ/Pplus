package com.csc.fsg.life.om.output;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;

import com.csc.fsg.life.om.dao.model.IXmIndex;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.serverutils.FileUtil;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.treemodels.schema.DOMTreeModel;

/**
 * The Class OMFileWriter.
 */
public class OMFileWriter implements IOutputHandler {
	
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);

	/**
	 * Writes the returned XML Doc to a file named "EVENTNAME+TIMESTAMP".XML
	 * 
	 * @param mapOutput the map output
	 * @param xmIndexKey the xm index key
	 * 
	 * @return true, if process is successful
	 * 
	 * @throws OutputException the output exception
	 * @throws IOException
	 */
	public boolean process(Object mapOutput, IXmIndex xmIndexKey)
			throws OutputException {

		BufferedOutputStream bOut = null;
		try {
			log.info("File is getting created for " + xmIndexKey.getTimeStamp());
			Calendar cal = new GregorianCalendar();
			SimpleDateFormat format = new SimpleDateFormat("yyyyMMdd_hhmmss_Sa");

			String outFile = EnvironmentInitializer.getMapperEnv().getOmDir() + xmIndexKey.getTransactionCode() + format.format(cal.getTime()) + ".xml";
			bOut = new BufferedOutputStream(new FileOutputStream(outFile));

			Document resultDoc = (Document) mapOutput;
			DOMTreeModel.printDocument(resultDoc, bOut);
			// DOMTreeModel.printDocument(resultDoc, System.out);
			// flush and close the buffer
			bOut.flush();
		} catch (Throwable th) {
			throw new OutputException(th);
		} finally {
			
			try {
				FileUtil.safeClose(bOut);
			} catch (IOException e) {
				throw new OutputException(e);
			}
		}
		return true;
	}
}
