package com.csc.fsg.life.pw.web.actions.importexport;

import java.io.*;

import java.util.*;

import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.actions.wizards.ASUWizardManager;
import com.csc.fsg.life.pw.common.util.IOTokenizer;

/* Modifications: T0103 , V-E190, V-E105, T0091*/
// T0103 - IOTokenizer moved to common

public final class ASUExportAction extends BaseAction {
	
	
	public void process(IRequest reqObj, IResponse res) throws Exception {
		
		HashMap req = reqObj.getRequest();
		
		try {

			String format = getRequestParam(req, "format");
			String params = getRequestParam(req, "params");
			
			String envId = null;
			String actData = null;

			if (params != null) {
				StringTokenizer st = new StringTokenizer(params, "|");
				envId = st.nextToken().trim();
				actData = st.nextToken().trim();
			} else {
				throw new Exception("No params");
			}

			Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
			ASUWizardManager asu = new ASUWizardManager();

			asu.setEnvironment(environment);
			asu.getData("SUBSET", actData);
			Vector<String> dataVector = asu.getDataVector();

			if (dataVector.size() >1 ) {
				export(format, dataVector, res,envId);
			}else{
				ExportAction.printHTMLMessage("Export Error","No data found to export",res);
			}	
			
		} catch (Exception e) {
			StringWriter sw = new StringWriter();
			e.printStackTrace(new PrintWriter(sw));
			ExportAction.printHTMLMessage("Export Error",sw.toString(),res);
			sw.close();
		}

	}

	private void export( String format, Vector<String> intUpdateAllData, IResponse out,String envId) throws Exception {
			ExportAction.setResponseAttributes(out, format, "AnnStatementsUpdate");
			if (format.equalsIgnoreCase("html")){
				outputHTML(intUpdateAllData, out);
			}else if (format.equalsIgnoreCase("tsv")){
				outputSV("\t", intUpdateAllData, out);
			}else if (format.equalsIgnoreCase("csv")){
				outputSV(",", intUpdateAllData, out);
			}else if (format.equalsIgnoreCase("excel")){
				//outputSV("\t", intUpdateAllData, out);
				ExportToExcel.outputExcel(intUpdateAllData, out, "AnnStatementsUpdate", envId);
			}
	}

	private void outputHTML(Vector<String> intUpdateAllData, IResponse out)
	        {

		StringBuffer sb = new StringBuffer(ExportUtils.STRINGBUFFER_ROWSIZE);
		
		String firstRow = intUpdateAllData.elementAt(0);
		IOTokenizer columnNamesToken = new IOTokenizer(firstRow, "\t");
		int cols = columnNamesToken.countTokens();

		sb.append("<HTML><HEAD><TITLE>Exported Data</TITLE></HEAD><BODY>\r\n");
		sb.append("<H2>Exported Data</H2>\r\n");
		sb.append("<TABLE BORDER=\"3\">\r\n");
		sb.append("<TR>");

		for (int i = 0; i < cols; i++) 
			sb.append("<TH>").append(columnNamesToken.nextToken()).append("</TH>");
	
		sb.append("</TR>\r\n");
		out.println(sb.toString());

		for (int j = 1; j < intUpdateAllData.size(); j++) {

			sb.setLength(0);
			String datarow = intUpdateAllData.elementAt(j);
			
			IOTokenizer datarowToken = new IOTokenizer(datarow, "\t");
			sb.append("<TR>");
			
			for (int i = 0; i < cols; i++) 
				sb.append("<TD>").append(datarowToken.nextToken()).append("</TD>");
	
			sb.append("</TR>\r\n");
			
			out.println(sb.toString());
		}

		sb.setLength(0);
		sb.append("</TABLE>\r\n");
		sb.append("</BODY></HTML>\r\n");

		out.println(sb.toString());
	}

	private void outputSV(String delim, Vector<String> intUpdateAllData, IResponse out)
	         {

		StringBuffer sb = new StringBuffer(ExportUtils.STRINGBUFFER_ROWSIZE);
		String firstRow = intUpdateAllData.elementAt(0);
		IOTokenizer columnNamesToken = new IOTokenizer(firstRow, "\t");
		int cols = columnNamesToken.countTokens();
		String[] columnNames = new String[cols];

		for (int i = 0; i < cols; i++) {
			columnNames[i] = columnNamesToken.nextToken();
			sb.append(columnNames[i]);
			if (i < cols - 1) 
				sb.append(delim);
		}
		out.println(sb.toString());

		for (int j = 1; j < intUpdateAllData.size(); j++) {
			sb.setLength(0);
			String datarow = intUpdateAllData.elementAt(j);
			IOTokenizer datarowToken = new IOTokenizer(datarow, "\t");
			for (int i = 0; i < cols; i++) {
				sb.append(datarowToken.nextToken());
				if (i < cols - 1) 
					sb.append(delim);
			}
			out.println(sb.toString());
		}
	}
	

}
