package com.csc.fsg.life.pw.web.avm.avverify;


import java.sql.Connection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Vector;

import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.IOTokenizer;
import com.csc.fsg.life.pw.web.avm.AVKey;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.controller.IResponse;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.ColumnDescriptor;
import com.csc.fsg.life.pw.web.io.TableDescriptor;
import com.csc.fsg.life.pw.web.io.TableDescriptorManager;
import com.csc.fsg.life.pw.web.utils.HighValueHandler;

/* Modifications: CCCV-E190, T0103,V-E190, V-E105, T0091, HAVMENH, T0115, ENH961  */
// CCCV-E190: Rewrite to provide feedback and so that bus rule data isn't pulled in all at once
// T0103 - IOTokenizer moved to common
// ENH961 make HTML report formats consistent

public class AVVerify {

	public String envId = null;

	public String company = null;

	public String product_prefix = null;

	private int mismatches = 0;
	private static String AVSEPARATOR = ",&nbsp;&nbsp;";

	public AVVerify(String env, String comp, String product) {
		envId = env;
		company = comp;
		product_prefix = product;
	}

	
	/*
	 * First find all columns with AVs, then gather data for those columns.
	 * Advantage: doesn't pull data into memory for non-AV columns.
	 */
	public void verifyAVColumnFilter(IResponse out,Connection conn) throws Exception {

		long now = System.currentTimeMillis();
		startInfo(out);
		
		Set<String> tableDDLNames = BusinessRulesData.getTableNames(envId, company, product_prefix);

		AVKey avKey = new AVKey(envId, company, product_prefix, null, null, null);
		Iterator<String> itTable = tableDDLNames.iterator();

		TableDescriptor td = null;
		ColumnDescriptor cd = null;
		while ( itTable.hasNext() ) {
			String tableName = itTable.next();
			boolean isTableEmpty = true;	
			if (SpecialHandling.getInstance().isCommonTable(tableName))
				avKey.setProduct(null);
			else
				avKey.setProduct(product_prefix);
			
			printInfo(out, "<BR><SPAN class='normal'>" + tableName + ": ");
			mismatches = 0;
			avKey.setTable(tableName);
			td = EnvironmentManager.getInstance().getEnvironment(envId).getTableDescMgr()
				.getTableDescriptor(TableDescriptorManager.getTableId(tableName));
			
			Map<String, Hashtable<String, String>> avColumns = new HashMap<String, Hashtable<String, String>>();
			Vector<ColumnDescriptor> cds = td.getColumnDescriptors();
			Iterator<ColumnDescriptor> itColumn = cds.iterator();
			while ( itColumn.hasNext() ) {
				cd = itColumn.next();
				String column = cd.getDbColumnName();

				if ( cd.getMetaData().getSQLDataType().equals("DATE") )
					continue;
				
				avKey.setFieldName(column);
			
				Hashtable av = cd.getAllowableValues(avKey, new PlanTO(),conn);
			
				//printInfo(out, "<BR>" + column + " getAllowableValues took " + (System.currentTimeMillis()-tmp)/1000.0 + " s");
				if ( (av != null) && !av.isEmpty() )
					avColumns.put(column, av);
			}
			
			if ( !avColumns.isEmpty() ) {
			
				//long tmp = System.currentTimeMillis();
				Map<String, TreeSet<String>> tableData = BusinessRulesData.getTableAVData(envId,
				        company, product_prefix, tableName, avColumns, out);
				//printInfo(out, "<BR>getTableData took " + (System.currentTimeMillis()-tmp)/1000.0 + " s");
	
				if ( !tableData.isEmpty() ) {
		
					Iterator<String> itav = avColumns.keySet().iterator();
					while ( itav.hasNext() ) {
						String column = itav.next();
						Hashtable<String, String> av = avColumns.get(column);
						
						Set<String> columnData = tableData.get(column);
						if (columnData == null || columnData.isEmpty())
							continue;
						else
							isTableEmpty = false;
						
						String pp = product_prefix;
						if (pp == null || pp.equalsIgnoreCase("C") || pp.equalsIgnoreCase("*"))
							pp = " ";
						if (cd.getMetaData().getAttribute(pp)==2)
							continue;
			
						avKey.setFieldName(column);
						//tmp = System.currentTimeMillis();
						recordMismatches(avKey, av, columnData, out);
						//printInfo(out, "<BR>" + column + " recordMismatches took " + (System.currentTimeMillis()-tmp)/1000.0 + " s");
					}
				}
			}
			
			if ( mismatches == 0 ) {
				if(isTableEmpty)
					printInfo(out, "Table Empty<BR>");
				else
					printInfo(out, "OK<BR>");
			} else {
				mismatches = 0;
			}
			printInfo(out, "</SPAN>");
		}
		long elapsed = System.currentTimeMillis() - now;
		//printInfo(out, "<BR>Elapsed time: " + elapsed/1000.0 + " seconds<BR>");
		endInfo(out);
	}	

	private void recordMismatches(AVKey avKey, Hashtable<String, String> av, Set<String> busValues, IResponse out) throws Exception {
		Map<String, String> avValues = new TreeMap<String, String>();

		Iterator<String> avIter = av.keySet().iterator();
		while (avIter.hasNext()) {
			String coreValue = avIter.next();
			String disValue = av.get(coreValue);
			coreValue = HighValueHandler.convertHVToAsterisk(coreValue,envId);
			avValues.put(coreValue.trim(), disValue);
		}

		if (avValues.isEmpty()) 
			return;
	
		StringBuffer avString = new StringBuffer();
		Iterator itav = avValues.entrySet().iterator();
		while ( itav.hasNext() ) {
			Map.Entry entry = (Map.Entry) itav.next();
			avString.append((String)entry.getKey() + "-" + (String)entry.getValue());
			if ( itav.hasNext() )
				avString.append(AVSEPARATOR);
		}

		boolean isRange = false;
		if ( avValues.keySet().contains(AVManager.MIN_VALUES) )
			isRange = true;

		if (!isRange) {
			StringBuffer bvString = new StringBuffer();
			Iterator<String> itbv = busValues.iterator();
			while ( itbv.hasNext() ) {
				String bValue = itbv.next();
				
				if(EnvironmentManager.getInstance().getEnvironment(envId).isCompDesigner() && avKey.getFieldName().equalsIgnoreCase("COMPANY_CODE"))
					if(bValue.equalsIgnoreCase(Constants.MASTER_COMPANY_CODE))
						continue;
				if ( !avValues.keySet().contains(bValue.trim()) ) {
					if ( bvString.length() > 0 )
						bvString.append(AVSEPARATOR);
					bvString.append(bValue);
				}
			}

			if (bvString.toString().trim().length() > 0) {
				mismatchInfo(out,
						avKey.getFieldName() + " ( " + avKey.getTable() + " )",
						bvString + AVManager.PIPE + avString);
				mismatches++;
			}
		} else {
			String sMin = avValues.get(AVManager.MIN_VALUES);
			IOTokenizer minTokenizer = new IOTokenizer(sMin, AVManager.PIPE);
			String sMax = avValues.get(AVManager.MAX_VALUES);
			IOTokenizer maxTokenizer = new IOTokenizer(sMax, AVManager.PIPE);

			ArrayList<String> minValues = new ArrayList<String>();
			ArrayList<String> maxValues = new ArrayList<String>();

			while (minTokenizer.hasMoreTokens()) {
				String minToken = minTokenizer.nextToken();
				String maxToken = maxTokenizer.nextToken();
				if (minToken.trim().length() > 0) {
					minValues.add(minToken);
					maxValues.add(maxToken);
				}
			}

			if (minValues.isEmpty() || maxValues.isEmpty())
				return;

			StringBuffer notInRangeValues = new StringBuffer();
			Iterator<String> itbv = busValues.iterator();
			while ( itbv.hasNext() ) {
				String bValStr = itbv.next();

				double val = Double.parseDouble(bValStr);

				boolean inAnyRange = false;

				for (int k = 0; k < minValues.size(); k++) {
					double minValue = Double.parseDouble(minValues.get(k)
					        .toString());
					double maxValue = Double.parseDouble(maxValues.get(k)
					        .toString());

					if (val >= minValue && val <= maxValue)
						inAnyRange = true;
				}

				if (!inAnyRange)
					notInRangeValues.append(bValStr + AVSEPARATOR);
			}

			if (notInRangeValues.toString().trim().length() > 0) {
				mismatchInfo(out,
						avKey.getFieldName() + " ( " + avKey.getTable() + " )",
						notInRangeValues.toString() + AVManager.PIPE + avString);
				mismatches++;
			}
		}
	}

	private void startInfo(IResponse out)  {
		StringBuffer sb = new StringBuffer();
		sb.append("<HTML><HEAD><TITLE>Allowable Values Verification Report</TITLE>\n");
		sb.append("<style type='text/css'>\n" 
				+ ".table  {color:#000000; background:#FFFFFF;font-family:arial;font-size:9pt;}\n"
				+ ".normal  {color:#000000; font-family:arial;font-size:9pt;}\n"		
				+ ".row    {color:#000000; background:#FFFFFF;font-family:arial;font-size:9pt;}\n"		
				+ ".error  {color:#FF0000; background:#FFFFFF;font-family:arial;font-size:9pt;}\n"
				+ "</style>\n"
				+"</HEAD>");
		sb.append("<BODY>");
		sb.append("<H2><CENTER><U>ALLOWABLE VALUES VERIFICATION REPORT</U></CENTER></H2>");
		Environment env = EnvironmentManager.getInstance().getEnvironment(envId);
		sb.append("<H4>Environment: "
		            + env.getDescription()
		            + "&nbsp&nbsp&nbsp&nbsp&nbspCompany: "
		            + company
		            + "&nbsp&nbsp&nbsp&nbsp&nbspProduct Prefix: "
		            + product_prefix + "</H4>");
		out.println(sb.toString(),true);
	}

	private void mismatchInfo(IResponse out, String tableNcolName, String msg) {
		IOTokenizer tokenizer = new IOTokenizer(msg, AVManager.PIPE);
		StringBuffer sb = new StringBuffer();
		sb.append("<BR>" + tableNcolName);
		sb.append("<TABLE border='1' class='table'>");
		sb.append("<TR><TD class='row'>Values with no AV entry:</TD></TR>");
		sb.append("<TR><TD class='error'>" + tokenizer.nextToken() + "</TD></TR>");
		sb.append("<TR><TD class='row'>Allowable Values:</TD></TR>");
		sb.append("<TR><TD class='row'>" + tokenizer.nextToken() + "</TD></TR>");
		sb.append("</TABLE>");
		out.println(sb.toString(),true);
	}

	private void printInfo(IResponse out, String info) {
		out.println(info,true);
	}
	
	private void endInfo(IResponse out) {
		StringBuffer sb = new StringBuffer();
		sb.append("</BODY>");
		sb.append("</HTML>");
		out.println(sb.toString(),true);
	}



}
