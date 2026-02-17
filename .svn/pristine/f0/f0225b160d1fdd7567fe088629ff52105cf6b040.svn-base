package com.csc.fsg.life.pw.web.actions.importexport;

import java.io.*;

import java.util.*;



import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;

import com.csc.fsg.life.pw.web.actions.wizards.*;
import com.csc.fsg.life.pw.common.util.IOTokenizer;

/* Modifications: T0103, V-E190, V-E105, T0091 */
// T0103 - IOTokenizer moved to common

public class UpdExportAction extends BaseAction {
	
	/*private static Log _log = PWServerLogManager.getLog(UpdExportAction.class
	        .getPackage().getName());*/

	public void process(IRequest reqObj, IResponse res) throws Exception {
		
		HashMap req = reqObj.getRequest();
		
		try {
			
			String format = getRequestParam(req, "format");
			String params = getRequestParam(req, "params");
			
			if (params != null) {
				params = params.trim();
				params = params.replace('^', '\t');
				params = params.replace('$', '\n');
			}
			
			int firstParam = params.indexOf("\n");
			String className = params.substring(0, firstParam);

			int secondParam = params.indexOf("\n", firstParam + 1);
			String envId = params.substring(firstParam + 1,secondParam);

			Vector<String> allData = new Vector<String>();
			params = params.substring(secondParam + 1);

			if (className.trim().equalsIgnoreCase("IRUWizardManager")) {
				IRUWizardManager wizard = new IRUWizardManager();
				wizard.setEnvironment(EnvironmentManager.getInstance().getEnvironment(envId));
				wizard.getData("Finish", params);
				allData = wizard.getIntUpdateAllData();
			} else {
				IRTWizardManager wizard = new IRTWizardManager();
				wizard.setEnvironment(EnvironmentManager.getInstance().getEnvironment(envId));
				wizard.getData("Finish", params);
				allData = wizard.getResIntAllData();
			}

			
			if (allData.size() >1 ) {
				Vector<String> intUpdateAllData = getRequiredRows(allData, className);
				export(envId, format, intUpdateAllData,   res,envId);
			}else{
				ExportAction.printHTMLMessage("Export Rates","No data found to export",res);
			}	
			

		} catch (Exception e) {
			StringWriter sw = new StringWriter();
			e.printStackTrace(new PrintWriter(sw));
			ExportAction.printHTMLMessage("Export Rates Error",sw.toString(),res);
			sw.close();
		}

	}
	
	
	
	private Vector<String> getRequiredRows(Vector<String> allData, String className) {

		int[] requiredOrder = null;

		int[] intRequiredOrder = { 0, 4, 1, 2, 7, 6, 5, 12, 13, 14, 23, 29, 40,
		        36, 35, 25, 30, 31, 32, 41, 34, 37, 33, 38 };

		int[] resRequiredOrder = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12,
		        13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25 };

		if (className.trim().equalsIgnoreCase("IRUWizardManager")) {
			requiredOrder = new int[intRequiredOrder.length];
			for (int i = 0; i < intRequiredOrder.length; i++) {
				requiredOrder[i] = intRequiredOrder[i];
			}

		} else if (className.trim().equalsIgnoreCase("IRTWizardManager")) {
			requiredOrder = new int[resRequiredOrder.length];
			for (int i = 0; i < resRequiredOrder.length; i++) {
				requiredOrder[i] = resRequiredOrder[i];
			}
		}

		Vector<String> valueToReturn = new Vector<String>();

		for (int i = 0; i < allData.size(); i++) {

			Vector<String> rowData = new Vector<String>();
			String Row = allData.elementAt(i);
			// Row = Row.replace(ExportUtils.HIGHVALUE_CHAR,
			// ExportUtils.CHAR2REPLACE);

			IOTokenizer rowToken = new IOTokenizer(Row, "\t");
			int cols = rowToken.countTokens();

			for (int l = 0; l < cols; l++) {
				rowData.addElement(rowToken.nextToken());
			}

			Vector<String> rowtoAdd = new Vector<String>();

			rowtoAdd.addElement(rowData.elementAt(0));

			for (int k = 1; k < requiredOrder.length; k++) {

				if (className.trim().equalsIgnoreCase("IRUWizardManager")
				        && (k == 2)) {
					if (i == 0) {
						rowtoAdd.addElement("PRODUCT_CODE");
						k++;
					} else {
						rowtoAdd.addElement(rowData
						        .elementAt(requiredOrder[k])
						        + rowData
						                .elementAt(requiredOrder[++k]));
					}
				} else {
					rowtoAdd.addElement(rowData.elementAt(requiredOrder[k]));
				}
			}
			valueToReturn.addElement(vectorToString(rowtoAdd));
		}

		return valueToReturn;

	}

	public String vectorToString(Vector<String> v) {

		StringBuffer toSend = new StringBuffer();
		for (int vecIndex = 0; vecIndex < v.size(); vecIndex++) {
			toSend.append(v.elementAt(vecIndex).toString() + "\t");
		}
		return toSend.toString();
	}

	private void export(String envSchema, String format,Vector<String> intUpdateAllData,IResponse out,String envId) throws Exception 
   {
		ExportAction.setResponseAttributes(out, format, "UpdateInterestRates");
		if (format.equalsIgnoreCase("html")){
			outputHTML(intUpdateAllData, out);
		}else if (format.equalsIgnoreCase("tsv")){
			outputSV("\t", intUpdateAllData, out);
		}else if (format.equalsIgnoreCase("csv")){
			outputSV(",", intUpdateAllData, out);
		}else if (format.equalsIgnoreCase("excel")){
			//outputSV("\t", intUpdateAllData, out);
			ExportToExcel.outputExcel(intUpdateAllData, out, "UpdateInterestRates", envId);
		}
	}

	private void outputHTML(Vector<String> intUpdateAllData, IResponse out)
	        {

		StringBuffer sb = new StringBuffer(ExportUtils.STRINGBUFFER_ROWSIZE);
		String firstRow = intUpdateAllData.elementAt(0);
		IOTokenizer columnNamesToken = new IOTokenizer(firstRow, "\t");
		int cols = columnNamesToken.countTokens();
		String[] columnNames = new String[cols];

		sb.append("<HTML><HEAD><TITLE>Exported Data</TITLE></HEAD><BODY>\r\n");
		sb.append("<H2>Exported Data</H2>\r\n");
		sb.append("<TABLE BORDER=\"3\">\r\n");
		sb.append("<TR>");

		for (int i = 0; i < cols; i++) {
			columnNames[i] = columnNamesToken.nextToken();
			sb.append("<TH>");
			sb.append(columnNames[i]);
			sb.append("</TH>");
		}

		sb.append("</TR>\r\n");
		out.println(sb.toString());

		for (int j = 1; j < intUpdateAllData.size(); j++) {

			sb.setLength(0);
			String datarow = intUpdateAllData.elementAt(j);
			IOTokenizer datarowToken = new IOTokenizer(datarow, "\t");

			if (datarowToken.countTokens() < (cols - 1)) {
				out.println("Not a Valid Row ");
				continue;
			}
			sb.append("<TR>");

			for (int i = 0; i < cols; i++) {
				sb.append("<TD>");
				sb.append(datarowToken.nextToken());
				sb.append("</TD>");
			}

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
			if (i < (cols - 2)) 
				sb.append(delim);
		}
		
		out.println(sb.toString());

		for (int j = 1; j < intUpdateAllData.size(); j++) {

			sb.setLength(0);
			String datarow = intUpdateAllData.elementAt(j);
			IOTokenizer datarowToken = new IOTokenizer(datarow, "\t");

			if (datarowToken.countTokens() < (cols - 1)) 
				continue;
			
			for (int i = 0; i < cols; i++) {
				sb.append(datarowToken.nextToken());
				if (i < (cols - 2)) {
					sb.append(delim);
				}
			}

			out.println(sb.toString());
		}
	}

	

}
