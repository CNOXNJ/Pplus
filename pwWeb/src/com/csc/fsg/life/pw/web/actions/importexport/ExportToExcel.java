package com.csc.fsg.life.pw.web.actions.importexport;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.Vector;

import org.apache.commons.logging.Log;
import org.apache.poi.hssf.usermodel.*;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.IOTokenizer;
import com.csc.fsg.life.pw.common.util.WIPProperties;
import com.csc.fsg.life.pw.web.controller.IResponse;
import com.csc.fsg.life.pw.web.io.WIPRow;
import com.csc.fsg.life.pw.web.io.WIPRowFactory;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.HighValueHandler;

/* Modifications: WMABASEIXI-3751, WMABASEIXI-4570 */

public class ExportToExcel {
	private static Log _log = PWServerLogManager.getLog(ExportToExcel.class
			.getPackage().getName());
	
	public static void outputExcel(ResultSet rs, ResultSetMetaData rsmd,
			IResponse out, String tableName, String schema) throws Exception {

		HSSFWorkbook wb = new HSSFWorkbook();
		HSSFSheet sheet = wb.createSheet(tableName.toUpperCase());
		HSSFRow header = sheet.createRow(0);
		HSSFRow row = null;

		int cols = rsmd.getColumnCount() + 1;
		for (int i = 1; i < cols; i++)
			header.createCell(i - 1).setCellValue(new HSSFRichTextString(rsmd.getColumnName(i)));

		int rowId = 1;
		while (rs.next()) {
			row = sheet.createRow(rowId);
			for (int i = 1; i < cols; i++) {
				String val = HighValueHandler.convertHVToAsterisk(rs.getString(i), schema);
				row.createCell(i - 1).setCellValue(new HSSFRichTextString(val));
			}
			rowId++;
			if (rowId>65535) //TO-DO create another sheet and export the data
				break;
		}
		out.writeExcelWB(wb);
		_log.info("Export finished.  Total rows = " + (rowId-1));
	}
	
	public static void outputExcel(Vector<String> data, 
			IResponse out, String tableName, String schema) throws Exception {

		HSSFWorkbook wb = new HSSFWorkbook();
		HSSFSheet sheet = wb.createSheet(tableName.toUpperCase());
		HSSFRow header = sheet.createRow(0);
		HSSFRow row = null;

		String colHeader = data.elementAt(0);
		IOTokenizer tokenizer = new IOTokenizer(colHeader, Constants.TAB);
		
		int cols = tokenizer.countTokens();
		for (int i = 0; i < cols; i++)
			header.createCell(i).setCellValue(new HSSFRichTextString(tokenizer.nextToken()));

		for (int rowId = 1; rowId < data.size(); rowId++) {
			if (rowId>65535) //TO-DO create another sheet and export the data
				break;
			String datarow = data.elementAt(rowId);
			tokenizer = new IOTokenizer(datarow, Constants.TAB);
			if (tokenizer.countTokens() < (cols - 1))
				continue;
			
			row = sheet.createRow(rowId);
			for (int i = 0; i < cols; i++) {
				String val = HighValueHandler.convertHVToAsterisk(tokenizer.nextToken(), schema);
				row.createCell(i).setCellValue(new HSSFRichTextString(val));
			}
		}
		out.writeExcelWB(wb);
	}
	
	// WMABASEIXI-3751 - rewrite to prevent reading all rows into memory
	// WMABASEIXI-4570 - handle > 65535 rows
	public static void outputExcel(String[] colHeaders, ResultSet rsPlan, ResultSet rsIndex,
			ResultSet rsCommon,	IResponse out, String tableName, String schema) throws Exception {

		HSSFWorkbook wb = new HSSFWorkbook();
		HSSFSheet sheet = wb.createSheet(tableName.toUpperCase());
		HSSFRow header = sheet.createRow(0);
		HSSFRow row = null;

		int cols = colHeaders.length;
		for (int i = 0; i < cols; i++)
			header.createCell(i).setCellValue(new HSSFRichTextString(colHeaders[i]));

		int rowCount = 0;
		WIPRow wipRow = null;
		while ( rsPlan.next() ) {
			rowCount++;
			wipRow = WIPRowFactory.createPlanRow(rsPlan);
			row = sheet.createRow(rowCount);
			output1WIPRow(wipRow, row, schema);			
			if ( (rowCount % 50000) == 0 )
				_log.info("Exported " + rowCount + " rows");
			if (rowCount >= 65535) //TO-DO create another sheet and export the data
				break;
		}
		
		WIPProperties wipProp = WIPProperties.getInstance();
		if (rowCount < 65535) {
			while ( rsIndex.next() ) {
				rowCount++;
				wipRow = WIPRowFactory.createIndexRow(rsIndex, wipProp);
				row = sheet.createRow(rowCount);
				output1WIPRow(wipRow, row, schema);			
				if ( (rowCount % 50000) == 0 )
					_log.info("Exported " + rowCount + " rows");
				if (rowCount >= 65535) //TO-DO create another sheet and export the data
					break;
			}
		}
		
		if (rowCount < 65535) {
			while ( rsCommon.next() ) {
				rowCount++;
				wipRow = WIPRowFactory.createCommonWIPRow(rsCommon, wipProp);
				row = sheet.createRow(rowCount);
				output1WIPRow(wipRow, row, schema);			
				if ( (rowCount % 50000) == 0 )
					_log.info("Exported " + rowCount + " rows");
				if (rowCount >= 65535) //TO-DO create another sheet and export the data
					break;
			}
		}
		
		_log.info("Exported " + rowCount + " rows");

		out.writeExcelWB(wb);
	}
	
	private static void output1WIPRow(WIPRow wipRow, HSSFRow row, String schema) {
		String val = HighValueHandler.convertHVToAsterisk(wipRow.getPackageId(), schema);
		row.createCell(0).setCellValue(new HSSFRichTextString(val));
		val = HighValueHandler.convertHVToAsterisk(wipRow.getProjectName(), schema);
		row.createCell(1).setCellValue(new HSSFRichTextString(val));
		val = HighValueHandler.convertHVToAsterisk(wipRow.getEnvironment(), schema);
		row.createCell(2).setCellValue(new HSSFRichTextString(val));
		val = HighValueHandler.convertHVToAsterisk(wipRow.getCompanyCode(), schema);
		row.createCell(3).setCellValue(new HSSFRichTextString(val));
		val = HighValueHandler.convertHVToAsterisk(wipRow.getProductPrefix(), schema);
		row.createCell(4).setCellValue(new HSSFRichTextString(val));
		val = HighValueHandler.convertHVToAsterisk(wipRow.getChangeUserId(), schema);
		row.createCell(5).setCellValue(new HSSFRichTextString(val));
		val = HighValueHandler.convertHVToAsterisk(wipRow.getOperation(), schema);
		row.createCell(6).setCellValue(new HSSFRichTextString(val));
		val = HighValueHandler.convertHVToAsterisk(wipRow.getSubsetName(), schema);
		row.createCell(7).setCellValue(new HSSFRichTextString(val));
		val = HighValueHandler.convertHVToAsterisk(wipRow.getDdlName(), schema);
		row.createCell(8).setCellValue(new HSSFRichTextString(val));
		val = HighValueHandler.convertHVToAsterisk(wipRow.getKeyAndDataConcatenated(true), schema);
		row.createCell(9).setCellValue(new HSSFRichTextString(val));
		val = HighValueHandler.convertHVToAsterisk(wipRow.getTimestamp(), schema);
		row.createCell(10).setCellValue(new HSSFRichTextString(val));
	}
	
	
	public static void outputExcel(Vector<Vector<String>> data,Vector<Vector<String>> colHeaders,  
			IResponse out, String tableName, String schema) throws Exception {

		HSSFWorkbook wb = new HSSFWorkbook();
		HSSFSheet sheet = wb.createSheet(tableName.toUpperCase());
		HSSFRow header = sheet.createRow(0);
		HSSFRow row = null;

		int cols = colHeaders.size();
		for (int i = 0; i < cols; i++)
			header.createCell(i).setCellValue(new HSSFRichTextString(colHeaders.elementAt(i).elementAt(0)));

		for (int rowId = 0; rowId < data.size(); rowId++) {
			if (rowId>65535) //TO-DO create another sheet and export the data
				break;
			row = sheet.createRow(rowId+1);
			for (int i = 0; i < cols; i++) {
				String val = HighValueHandler.convertHVToAsterisk(data.elementAt(rowId).elementAt(i), schema);
				row.createCell(i).setCellValue(new HSSFRichTextString(val));
			}
		}
		out.writeExcelWB(wb);
	}	
		
}
