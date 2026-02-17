package com.csc.fsg.life.pw.web.actions.importexport;

import java.io.*;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Vector;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.common.util.StringParserList;
import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.IOTokenizer;
import com.csc.fsg.life.pw.web.actions.rcm.beans.*;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.TransactionAssistent;

/* Modifications: ENH961, CCCV-E571, ENH959, WMABASEIXI-3662 */
// ENH961 - rewritten.  Now starts a task and does bulk of import work

public final class ImportAction extends BaseAction {

	private static Log _log = PWServerLogManager.getLog(ImportAction.class.getPackage().getName());

    private PWTask task = null;

    private long packetSize = 32000;

	private long errorLimit = 100;

	public void process(IRequest reqObj, IResponse res) throws Exception {
		task = new PWTask(res);

		File fileObject = null;
		HashMap req = reqObj.getRequest();

		try {

			String schema = (String) reqObj.getAttribute(
			        ImportConstants.ATTR_IMPORT_SCHEMA, IRequest.SCOPE_SESSION);
			String importtarget = (String) reqObj.getAttribute(
			        ImportConstants.ATTR_IMPORT_TARGET, IRequest.SCOPE_SESSION);
			String company = (String) reqObj.getAttribute(
			        ImportConstants.ATTR_IMPORT_COMPANY_CODE, IRequest.SCOPE_SESSION);
			String productprefix = (String) reqObj.getAttribute(
			        ImportConstants.ATTR_IMPORT_PRODUCT_PREFIX, IRequest.SCOPE_SESSION);
			String fileName = (String) reqObj.getAttribute(
			        ImportConstants.ATTR_IMPORT_FILE, IRequest.SCOPE_SESSION);
			String tablename = (String) reqObj.getAttribute(
			        ImportConstants.ATTR_IMPORT_TABLENAME, IRequest.SCOPE_SESSION);
			String subsetname = (String) reqObj.getAttribute(
			        ImportConstants.ATTR_IMPORT_SUBSETNAME, IRequest.SCOPE_SESSION);
			String delim = (String) reqObj.getAttribute(
			        ImportConstants.ATTR_IMPORT_DELIM, IRequest.SCOPE_SESSION);
			String dirImp = (String) reqObj.getAttribute(
			        ImportConstants.ATTR_IMPORT_DIRECT, IRequest.SCOPE_SESSION);
			String action = (String) reqObj.getAttribute(
			        ImportConstants.ATTR_IMPORT_ACTION, IRequest.SCOPE_SESSION);
			String projectName = (String) reqObj.getAttribute(
			        ImportConstants.ATTR_IMPORT_PROJECT, IRequest.SCOPE_SESSION);

			boolean wizImport = false;

			fileObject = new File(fileName);
			_log.info("User " + reqObj.getUser().getUserId() + " is beginning import of file <" + fileName + ">");

			if (subsetname != null && subsetname.equalsIgnoreCase("undefined"))
				subsetname = "";
			if (productprefix != null
					&& (productprefix.equalsIgnoreCase("undefined") || productprefix.equalsIgnoreCase("null")) )
				productprefix = "";

			task.setStatus(1, "Checking file name");
			if (fileObject != null
					&& !fileObject.getName().toUpperCase().startsWith(
							tablename.toUpperCase())) {
				task.failed("File name " + fileObject.getName() + " should start with " + tablename);
			} else {
				// CCCV-E085 - set wizard import target only in wizard cases
				ImportHelper helper = new ImportHelper();
				if (importtarget != null) {
					if (importtarget.equals("SUBSETS")) {
						helper.setImportTarget(ImportHelper.BUSINESS_RULE_VIEW);
					} else if (importtarget.equals("TABLE25")) {
						helper.setImportTarget(ImportHelper.TABLE25);
						wizImport = true;
						helper.setWizardImportTarget(ImportHelper.ENTIRE_TABLE);
					} else if (importtarget.equals("TABLE26")) {
						helper.setImportTarget(ImportHelper.TABLE26);
						wizImport = true;
						helper.setWizardImportTarget(ImportHelper.ENTIRE_TABLE);
					} else if (importtarget.equals("TABLE60")) {
						helper.setImportTarget(ImportHelper.TABLE60);
						wizImport = true;
						helper.setWizardImportTarget(ImportHelper.ENTIRE_TABLE);
					} else if (importtarget.equals("ENTIRE_TABLE")) {
						helper.setImportTarget(ImportHelper.ENTIRE_TABLE);
					}
				}

				helper.setImportSource(schema);
				helper.setProductPrefix(productprefix);
				helper.setImportCompany(company);
				helper.setTableName(tablename);
				helper.setSubsetName(subsetname);
				helper.setDelimiter(delim);
				helper.setUserId(reqObj.getUser().getUserId());

				task.setStatus(2, "Validating data");
				StringBuffer wizardBuffer = new StringBuffer();
				boolean isValidImport = helper.verifyData(wizardBuffer,fileObject,task);
				
				company = helper.getImportCompany();
				
				if (!isValidImport) {
					if (helper.getErrorVector() == null) {
						task.failed(helper.getErrorMessage());
					} else {
						task.failed(errorVectorToString(helper.getErrorVector()));
					}
				} else if (dirImp!=null && dirImp.equalsIgnoreCase("yes")) {
					// wma SPR 6143 - no direct import to T000X or T000XA
					if ( tablename.equals(Constants.TABLE_ZERO_NAME) || 
							tablename.equals(Constants.SUBSET_TABLE_NAME) ) {
						String result = "Import failed.\nDirect import is not allowed to " + Constants.TABLE_ZERO_NAME +
							" and " + Constants.SUBSET_TABLE_NAME + " tables.";
						task.failed(result);
					} else {
						_log.info("Import is valid, beginning direct apply");
						task.setStatus(25, "Beginning to Apply " + helper.getTotalValidatedRows() + " row(s)");
						String result = helper.directApply(fileObject, task, helper.getTotalValidatedRows());
						// ENH959 - return statistics
						if (result.trim().length() == 0){
							task.succeeded("Direct Import is successful.\n\nInserted "
									+ helper.getTotalValidatedRows() + " row(s) into the "+tablename+" table");
							//WMABASEIXI-2225
							TCBean.getInstance().clearCache(schema,company,tablename);
						}
						else
							task.failed(result);
					}
				} else {

					StringBuffer descBuffer = new StringBuffer();
					prepareTableDescLine(descBuffer, tablename, importtarget,schema);
					prepareWIPDescLine(descBuffer, schema, company, subsetname,
							projectName, reqObj.getUser().getUserId()
									.toUpperCase());

					_log.info("Import is valid, saving to WIP");
					task.setStatus(25, "Inserting " + helper.getTotalValidatedRows() + " row(s) into the WIP");
					String result = saveWIPRows(descBuffer, action, fileObject,
							importtarget, tablename,schema,wizardBuffer,wizImport,
							projectName, task, delim, helper.getTotalValidatedRows());

					// ENH959 - return statistics
					if (result.trim().length() == 0)
						task.succeeded("Import is successful.\n\nInserted " + helper.getTotalValidatedRows() + " row(s) into the WIP");
					else
						task.failed("Import failed.\n" + result);
				}
			}
		// ENH961 - catch InfoException
		} catch (InfoException e) {
			_log.error(e.getMessage());
			task.failed(e.getMessage());
		} catch (Exception e) {
			_log.error("ImportAction", e);
			task.failed(e);
		} finally {
			if (fileObject!=null) {
				boolean deleted = fileObject.delete();
				if ( !deleted )
					_log.error("Import file " + fileObject.getAbsolutePath() + " not deleted.");
			}
			reqObj.removeAttribute(ImportConstants.ATTR_IMPORT_SCHEMA,
			        IRequest.SCOPE_SESSION);
			reqObj.removeAttribute(ImportConstants.ATTR_IMPORT_TARGET,
			        IRequest.SCOPE_SESSION);
			reqObj.removeAttribute(ImportConstants.ATTR_IMPORT_COMPANY_CODE,
			        IRequest.SCOPE_SESSION);
			reqObj.removeAttribute(ImportConstants.ATTR_IMPORT_PRODUCT_PREFIX,
			        IRequest.SCOPE_SESSION);
			reqObj.removeAttribute(ImportConstants.ATTR_IMPORT_FILE,
			        IRequest.SCOPE_SESSION);
			reqObj.removeAttribute(ImportConstants.ATTR_IMPORT_TABLENAME,
			        IRequest.SCOPE_SESSION);
			reqObj.removeAttribute(ImportConstants.ATTR_IMPORT_SUBSETNAME,
			        IRequest.SCOPE_SESSION);
			reqObj.removeAttribute(ImportConstants.ATTR_IMPORT_DELIM,
			        IRequest.SCOPE_SESSION);
			reqObj.removeAttribute(ImportConstants.ATTR_IMPORT_DIRECT,
			        IRequest.SCOPE_SESSION);
			reqObj.removeAttribute(ImportConstants.ATTR_IMPORT_ACTION,
			        IRequest.SCOPE_SESSION);
			reqObj.removeAttribute(ImportConstants.ATTR_IMPORT_PROJECT,
			        IRequest.SCOPE_SESSION);
			/*
			reqObj.removeAttribute("TABLEID", IRequest.SCOPE_SESSION);
			reqObj.removeAttribute("ERRORS", IRequest.SCOPE_SESSION);
			reqObj.removeAttribute(ImportConstants.ATTR_IMPORT_ERROR_MSG,
			        IRequest.SCOPE_SESSION);
			System.gc();
			*/
		}
	}

	private String errorVectorToString(Vector<Vector<String>> errors) {
		String result = "";
		
		for (int i=0; i < errors.size(); i++) {
			if ( i > 50 ) {
				result += "More...\n";
				break;
			}
			Vector<String> error = errors.get(i);
			String rowNum = error.get(0);
			String column = error.get(1);
			String value = error.get(2);
			String aValues = error.get(3);
			result += "Row " + rowNum + ": " + column + "=" + value
				+ " Allowable: " + aValues + "\n";
		}
		
		return result;
	}
	
	private int getRowAttribute(String action, String view) {

		int actionAttrib = -1;
		// if (action.equals("UPDATE"))
		// actionAttrib = Constants.TABLE_ATTR_INSERT |
		// Constants.TABLE_ATTR_ORIGINFO;
		// else
		actionAttrib = Constants.TABLE_ATTR_INSERT;

		if (!view.equals("ENTIRE_TABLE"))
			actionAttrib |= Constants.TABLE_ATTR_BUS_RULE_VIEW;

		return actionAttrib;
	}

	private String getProductPrefix(String tableName, String headerLine,
			String line) throws Exception {

		if (SpecialHandling.getInstance().isCommonTable(tableName)) {
			return "C";
		}

		if (SpecialHandling.getInstance().isPlanRelatedCombinedTable(tableName)) {
			String prefix = null;
			int productPrefixPosition = -1;
			IOTokenizer tokenizer = new IOTokenizer(headerLine, "\t");
			while (tokenizer.hasMoreTokens()) {
				productPrefixPosition++;
				String columnName = tokenizer.nextToken();
				if (columnName.equalsIgnoreCase("PRODUCT_PREFIX"))
					break;
			}

			if (productPrefixPosition == -1)
				throw new Exception("Product Prefix not found");

			tokenizer = new IOTokenizer(line, "\t");
			for (int i = 0; i < tokenizer.countTokens(); i++) {
				String value = tokenizer.nextToken();
				if (i == productPrefixPosition) {
					prefix = value;
					break;
				}
			}
			return prefix;
		} else {
			String pp = SpecialHandling.getInstance().getProductPrefix(
					tableName);
			if (pp != null) {
				return pp;
			} else {
				return "N";
			}
		}
	}

	private String saveWIPRows(StringBuffer descBuffer, String action,
			File fileObject, String view, String tableName,String envId,
			StringBuffer wizBuffer,boolean wizImport,String project,
			PWTask task, String delim, int totalRows) throws Exception {

		Connection conn = null;
		StringBuffer result = new StringBuffer();
		boolean overLimit = false;
		BufferedReader br = null;
		TransactionAssistent ta = null;
		try {
			
			long fileLength = 0;
			long bytesRead = 0;
			if (wizImport) {
			    br = new BufferedReader(new StringReader(wizBuffer.toString()));
			    fileLength = wizBuffer.length();
			} else {
			    br = new BufferedReader(new FileReader(fileObject));
			    fileLength = fileObject.length();
			}
			
			wizBuffer = null;
			StringParser st = null;
			fileObject = null;
			String headerLine = br.readLine();
			bytesRead += headerLine.length() + 1;
			// CCCV-E571 - only replace comma if that is delim
			if ( ",".equals(delim) )
				headerLine = headerLine.replaceAll(",", "\t");
			if (headerLine != null)
				st = new StringParser(headerLine, Constants.STAB);

			int tokenCount = st != null ? st.getTokenCount() : 0;
			long rowCount = 0;
			int attributes = getRowAttribute(action, view);

			String line = null;
			String pp = null;

			StringBuffer wipRows = new StringBuffer();
			conn = DBConnMgr.getInstance()
					.getConnection(envId,DBConnMgr.APPL);
			// T0093 - all or nothing now
			//conn.setAutoCommit(false);
			ta = new TransactionAssistent(envId, project, conn);
			
			Environment env = EnvironmentManager.getInstance().getEnvironment(envId);
			packetSize = env.getProps().getPacketSize();
			TableDescriptor td = env.getTableDescMgr().getTableDescriptor(TableDescriptorManager.getTableId(tableName));
			Vector<ColumnDescriptor> cds = td.getColumnDescriptors();
			while ((line = br.readLine()) != null) {
				bytesRead += line.length() + 1;
				
				// CCCV-E571 - handle blank rows
				if ( line.trim().length() == 0 )
					continue;

				// CCCV-E571 - only replace comma if that is delim
				if ( ",".equals(delim) )
					line = line.replaceAll(",", "\t");
				line = formatData(line,tableName,cds,envId);
				
				if (pp == null)
					pp = getProductPrefix(tableName, headerLine, line);

				wipRows.append(attributes);
				wipRows.append(Constants.HTAB);
				wipRows.append(action);
				wipRows.append(Constants.HTAB);
				wipRows.append(rowCount);
				wipRows.append(Constants.HTAB);
				wipRows.append(pp);
				wipRows.append(Constants.HTAB);
				wipRows.append(line);
				wipRows.append(Constants.HTAB);

				for (int i = 0; i < tokenCount; i++) {
					if (action.equals("INSERT"))
						wipRows.append("1");
					else
						wipRows.append("0");
				}

				wipRows.append(Constants.HTAB);
				if (!action.equals("INSERT")) {
					if(td.isKeyFieldsInOrder()){
						int keyCount = td.getKeyColumnDescriptors().size();
						IOTokenizer tokenizer = new IOTokenizer(line, Constants.STAB);
					
						for (int i = 0; i < keyCount; i++) {
							if (i != 0)
								wipRows.append(Constants.SPIPE);
							wipRows.append(tokenizer.nextToken());
						}
						wipRows.append(Constants.STAB);
						int i = 0;
						while (tokenizer.hasMoreTokens()) {
							if (i != 0)
								wipRows.append(Constants.SPIPE);
							wipRows.append(tokenizer.nextToken());
							i++;
						}
						if(i==1){		// Check if there's single column data
							wipRows.append("^");
						}
					}else{
						wipRows.append(td.generateKeyDataSpideRow(line));
					}

				}

				wipRows.append(Constants.EOL);
				rowCount++;

				if (rowCount != 0 && rowCount % packetSize == 0) {
					result.append(parseResults(saveToWIP(conn, descBuffer
							.toString()
							+ wipRows.toString())));
					wipRows.setLength(0);
					// WMABASEIXI-3662 - throw exception upon wip save error
					if ( result.toString().trim().length() > 0 )
						throw new Exception("");
					int percentDone = 25 + (int)((float)bytesRead / (float)fileLength * 70.0);
					task.setStatus(percentDone, "Inserted " + rowCount + " of " + totalRows + " row(s) into the WIP");
				}

				if (result.length() > errorLimit) {
					overLimit = true;
					break;
				}
			}

			if (overLimit) {
				//conn.rollback();
				if (ta!=null)
					ta.rollbackTransaction();
			} else {
				if (wipRows.length() > 0) {
					result.append(parseResults(saveToWIP(conn, descBuffer
							.toString()
							+ wipRows.toString())));
					// WMABASEIXI-3662 - throw exception upon wip save error
					if ( result.toString().trim().length() > 0 )
						throw new Exception("");
					task.setStatus(95, "Inserted " + rowCount + " row(s) into the WIP");
					wipRows.setLength(0);
				}
				//conn.commit();
				if (ta!=null)
					ta.commitTransaction();
			}

		} catch (Exception e) {
			//conn.rollback();
			if (ta!=null)
				ta.rollbackTransaction();
			result.append(e.getMessage());
			//throw WrapperException.wrap(e);
		} finally {
			DBConnMgr.getInstance().releaseConnection(conn);
			if ( br != null )
				br.close();
		}

		if (overLimit)
			return "Import rows save aborted as number of errors exceeded the error limit \n "
					+ result.toString();

		return result.toString();

	}

	private String saveToWIP(Connection conn, String wipStream)
			throws Exception {
		BufferedReader br = null;
		String result = null;
		try {
			br = new BufferedReader(new StringReader(wipStream));
			result = new WIPRows(br).saveToWIP(conn);
		} finally {
			if ( br != null )
				br.close();
		}
		return result;
	}

	private void prepareTableDescLine(StringBuffer tdescLine, String tableName,
			String view,String envId) {
		int attributes = 0;
		if (SpecialHandling.getInstance().isPlanRelatedSubsetTable(tableName)) {
			attributes |= Constants.TABLE_ATTR_DO_POINTER_MAINTENANCE;
			if (!view.equals("ENTIRE_TABLE"))
				attributes |= Constants.TABLE_ATTR_SHARED;
		}
		
		// TT wmA SPR 6143 - do PPM on T000X import
		if ( tableName.equals(Constants.TABLE_ZERO_NAME) )
			attributes |= Constants.TABLE_ATTR_DO_POINTER_MAINTENANCE;

		String tableId = TableDescriptorManager.getTableId(tableName);
		int colCount = EnvironmentManager.getInstance().getEnvironment(envId).getTableDescMgr().getTableDescriptor(
				tableId).getNumberOfColumns();
		tdescLine.append(attributes);
		tdescLine.append(Constants.HTAB);
		tdescLine.append(colCount);
		tdescLine.append(Constants.HTAB);
		tdescLine.append(tableName);
		tdescLine.append(Constants.HTAB);
		tdescLine.append(tableId);
		tdescLine.append(Constants.EOL);
	}

	private void prepareWIPDescLine(StringBuffer wipdescLine, String schema,
			String company, String subset, String project, String user) {
		wipdescLine.append(schema);
		wipdescLine.append(Constants.HTAB);
		wipdescLine.append(company);
		wipdescLine.append(Constants.HTAB);
		wipdescLine.append(subset);
		wipdescLine.append(Constants.HTAB);
		wipdescLine.append(project);
		wipdescLine.append(Constants.HTAB);
		wipdescLine.append(user);
		wipdescLine.append(Constants.EOL);
	}

	// ENH961 - handle "more..." in error lines
	protected String parseResults(String results) throws Exception {
		StringBuffer message = new StringBuffer();
		BufferedReader br = new BufferedReader(new StringReader(results));

		String line = br.readLine();

		int end = line.indexOf(Constants.HTAB);
		int errorCount = Integer.parseInt(line.substring(0, end));
		int start = ++end;
		String errorMessage = line.substring(start);

		if (errorCount == 0) {
			return message.toString();
		} else if (errorCount == -1) {
			message.append(" Table Save Unsuccessful\n" + errorMessage);
			return message.toString();
		} else if (errorCount == -2) {
			message.append("Shared Subset Error");
			return message.toString();
		}else if (errorCount == -3) {
			message.append(errorMessage).append("\n");
			while ((line = br.readLine()) != null) 
				message.append(line).append("\n");
			return message.toString();
		}

		while ((line = br.readLine()) != null) {

			if (line.trim().length() == 0)
				continue;

			end = line.indexOf(Constants.HTAB);
			String errorInd = line.substring(0, end);

			start = ++end;
			end = line.indexOf(Constants.HTAB, start);
			int rowIndex = -1;
			try {
				rowIndex = Integer.parseInt(line.substring(start, end));
			} catch (NumberFormatException ex) {
				// ignore
			}

			start = ++end;

			if ( rowIndex != -1 ) {
				if (!errorInd.equalsIgnoreCase(Constants.SUCCESSFUL_SAVE))
					message.append(
							"Row " + (rowIndex + 1) + ": " + line.substring(start))
							.append("\n");
			} else {
				message.append(line.substring(start)).append("\n");
			}

		}
		br.close();
		return message.toString();

	}
	
	private String formatData(String data, String ddlName,
			Vector<ColumnDescriptor> cds, String schema) throws Exception{
		
		StringBuffer sb = new StringBuffer();
		IOTokenizer tokenizer = new IOTokenizer(data,"\t");
		int size = cds.size();
		for (int count = 0; count < size; count++){
			ColumnDescriptor cd = cds.get(count);
			String value = tokenizer.nextToken();
			
			// TT wmA SPR 6429 - upper case the value
			if ( !SpecialHandling.getInstance().isMixedCase(ddlName, cd.getDbColumnName()) ) {
				value = value.toUpperCase();
			}
			
			//Integer fields have been defined in backend as Decimal with zero scale
			//V-E294 fix
			if (cd.getDataType()==3 && cd.getDecimalDigits()!=0){
			
				int decimalIndex = value.indexOf(".");
				StringBuffer afterDecimalVal = new StringBuffer();
				String beforeDecimalStr = null;
				
				if (decimalIndex!=-1){
					afterDecimalVal.append(value.substring(decimalIndex + 1));
					beforeDecimalStr = value.substring(0, decimalIndex);
				}else{
					beforeDecimalStr = value;
				}
				
				while (afterDecimalVal.toString().trim().length()<cd.getDecimalDigits())
					afterDecimalVal.append("0");
				
				boolean hasNegSign = beforeDecimalStr.indexOf("-")!=-1;
				boolean hasPosSign = beforeDecimalStr.indexOf("+")!=-1;
				
				if (hasNegSign || hasPosSign)
					beforeDecimalStr = beforeDecimalStr.substring(1);
				
				StringBuffer beforeDecimalVal = new StringBuffer();
				for (int i= 0; i< ( (cd.getColumnSize()-cd.getDecimalDigits())-beforeDecimalStr.length() ); i++)
					beforeDecimalVal.append("0");
				
				beforeDecimalVal.append(beforeDecimalStr);
				
				value = beforeDecimalVal.toString()+"."+afterDecimalVal.toString();
				if (hasNegSign)
					value = "-"+value;
			}else if (cd.getDataType()==91){
				value = new SimpleDateFormat("yyyy-MM-dd").format(ImportHelper.parseDate(value));
			}
			sb.append(value);
			if (count!=(size-1))
				sb.append("\t");
		}
		
		return sb.toString();	
	}
}
