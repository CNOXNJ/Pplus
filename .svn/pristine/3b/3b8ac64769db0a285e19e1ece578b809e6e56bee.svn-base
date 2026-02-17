/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.io;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.IOTokenizer;
import com.csc.fsg.life.pw.web.actions.table.MergedDataAssistent;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.SqlPW;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.common.util.WIPProperties;

/* Modifications: T0103, T0091, T0094 , CCCV-E768, WMABASEIXI-3752 */
// T0103 - IOTokenizer moved to common

/**
 * This class deals with special handling of Rows ,When the user sends the rows
 * of T051X1 table to save.Because the system generated fields involve summing
 * over a set of rows, a change to just one row to T051X1 is not permitted. This
 * Class generates WIP rows for any unchanged rows in the subset (with the same
 * values as the original rows) when the save of the changed row(s) is done.It
 * regenerates the value of following columns- LN_1_PLUS_I, SUMM_LN_1_PLUS_I,
 * PRESENT_VALUE_I, V_SUPER_T for all the rows.Even when one row is changed in
 * the table , the class recalculates the values in all the rows for that
 * subset.
 */

public class T51FieldsGenerator {

	public double prevValueofSumm = 0.00000000000;

	private Vector<ColumnDescriptor> columnDescriptor;

	private static final String company_code = "COMPANY_CODE";
	private static final String table_subset = "TABLE_SUBSET";
	private static final String interest_rate_seq = "INTEREST_RATE_SEQ";
	private static final String int_rate = "INT_RATE";
	private static final String ln_1_plus_1 = "LN_1_PLUS_I";
	private static final String summ_ln_1_plus_i = "SUMM_LN_1_PLUS_I";
	private static final String present_value_i = "PRESENT_VALUE_I";
	private static final String v_super_t = "V_SUPER_T";

	private ArrayList<Row> insertRowsList = new ArrayList<Row>();

	private ArrayList<Row> deletedRowsList = new ArrayList<Row>();

	private static Log _log = PWServerLogManager
			.getLog(T51FieldsGenerator.class.getPackage().getName());

	/**
	 * This method gets called from WIPRows and takes care of genarating and
	 * adding new WIPRows for T051X1 table
	 * 
	 * Method generateNewWIPRows
	 * 
	 * @param rows
	 * @param conn
	 * @see com.csc.fsg.life.pw.web.io.ViewWithChanges
	 * @see com.csc.fsg.life.pw.web.io.MergeAssistent
	 * @see com.csc.fsg.life.pw.web.io.Row
	 * @see com.csc.fsg.life.pw.web.io.CommonWIPRow
	 */
	public void generateNewWIPRows(WIPRows rows, Connection conn,String tableName)
			throws  Exception {

//		if (tableName.equals("TW51X")){
//			interest_rate_seq = "DURATION"; 
//		    int_rate = "INTEREST_RATE";
//		}
		
		CommonWIPRow commWipRow = null;
		Row rowObject = null;
		String subsetName;
		HashMap<String, ArrayList<Row>> mapOfAllSubsets = new HashMap<String, ArrayList<Row>>();
		Vector<String> subsetCollection = new Vector<String>();
		Vector<WIPRow> wiprowCollection = new Vector<WIPRow>();
		ArrayList<Row> modRows = new ArrayList<Row>();
		ArrayList<Row> readyToProcessRows = new ArrayList<Row>();

		
		WIPRow wipRow = rows.get(0);
		String schema = wipRow.getEnvironment();
		String tableID = wipRow.getTableId();
		String compCode = wipRow.getCompanyCode();
		String projectName = wipRow.getProjectName();
		String productPrefix = wipRow.getProductPrefix();
		if (productPrefix.equals("") || productPrefix.equals(null))
			productPrefix = "C";

		for (int rowIndex = 0; rowIndex < rows.size(); rowIndex++) {
			WIPRow tempWipRow = rows.get(rowIndex);
			subsetName = tempWipRow.getSubsetName();
			int attr_mask = tempWipRow.getWipActionAttrMask();

			// When the row from CommonWIP is again modified , two WIP rows
			// are sent from UI , modified row with Insert Attibute Mask and
			// Old row with delete attribute mask, We keep only the modified
			// row because we invoke a mathod later to delete all the WIP
			// rows for that subset
			if (tempWipRow.getOperation()
					.equals(Constants.UPDATE_OPERATION)
					&& !(isDelete(attr_mask))) {
				wiprowCollection.add(tempWipRow);
			} else if (!(tempWipRow.getOperation()
					.equals(Constants.UPDATE_OPERATION))) {
				wiprowCollection.add(tempWipRow);
			}

			// subsetCollection contains list of all unique subsets in case
			// user sends rows for more than one subset
			if (!subsetCollection.contains(subsetName)) {
				subsetCollection.add(subsetName);
			}
		}

		for (int i = 0; i < subsetCollection.size(); i++) {
			String uniqueSubset = subsetCollection.get(i);
			MergedDataAssistent mda = new MergedDataAssistent();
			Iterator<Object> iterator1 = mda.getMergedViewForSubset(
					wipRow.getEnvironment(), wipRow.getCompanyCode(),
					wipRow.getTableId(), productPrefix, uniqueSubset)
					.iterator();// (wtf, 0);

			while (iterator1.hasNext()) {
				Object object = null;
				object = iterator1.next();
				if (object instanceof Row) {
					rowObject = (Row) object;
					rowObject.setOldConcatKey(rowObject.buildKey());
					modRows.add(rowObject);
				} else if (object instanceof CommonWIPRow) {
					commWipRow = (CommonWIPRow) object;
					if (commWipRow.getOperation().equals(
							Constants.INSERT_OPERATION)
							|| commWipRow.getOperation().equals(
									Constants.UPDATE_OPERATION)) {
						rowObject = (new RowManager(schema))
								.getBlankRow(tableID);
						rowObject.setOldConcatKey(commWipRow
								.getOldConcatKey());
						rowObject.setColumns(commWipRow.getKeyAndDataConcatenated(true));
						modRows.add(rowObject);
					}
				}

			}

			// if a row from CommonWIPtable is again modified it looses the
			// Insert Rows and Delete Rows because va.getMergedRows does not
			// have rows with Insert and Delete Opration, we will have to
			// prefetch the rows and insert it as WIProws so that they can
			// be used in calculations and delete Operations

			selectFromCommonWIP(conn, modRows, compCode, schema,
					uniqueSubset, projectName, tableID, wipRow.getDdlName());

			/* Add the rows with Insert Operation coming from UI here */
			addRowswithInsertOperationForCalculation(modRows, rows, schema,
					tableID);
			/*
			 * Sort the rows if user changes sequence or inserts new rows in
			 * between old rows
			 */
			readyToProcessRows = reArrangeRowsbyIntRateSeq(modRows);

			ArrayList<Row> changedRows = getListOfGeneratedRows(
					readyToProcessRows, schema, wiprowCollection);
			mapOfAllSubsets.put(uniqueSubset, changedRows);
			// reset the value so that it can be used in next subset
			prevValueofSumm = 0.00000000000;

		}

		// We have the rows we need in wiprowCollection , so we do not need
		// rows send by user , so we need to clear the rows else it
		// causes duplicate rows exception when finally saving to database.
		rows.clear();

		for (int size = 0; size < mapOfAllSubsets.size(); size++) {
			String subset = subsetCollection.get(size);
			addGeneratedCommonWIProws(mapOfAllSubsets
					.get(subset), subset, wipRow, rows, conn);
		}
		addRowsWithDeleteOperation(deletedRowsList, rows, wipRow);
		changeOperationForInsertedRows(insertRowsList, rows);
	

	
	}

	/**
	 * This method adds the Rows(with INSERT_OPERATION) in the collection which
	 * will be used to recalculate values for all the columns in rows.
	 * 
	 * Method addRowswithInsertOperationForCalculation
	 * 
	 * @param modRows
	 * @param rows
	 * @param schema
	 * @param tableID
	 * @see com.csc.fsg.life.pw.web.io.Row
	 */
	private ArrayList<Row> addRowswithInsertOperationForCalculation(
			ArrayList<Row> modRows, WIPRows rows, String schema, String tableID)
			throws Exception {
		Row rowObject = null;
		WIPRow tempWipRow;
		try {
			for (int rowIndex = 0; rowIndex < rows.size(); rowIndex++) {
				tempWipRow = rows.get(rowIndex);
				if (tempWipRow.getOperation()
						.equals(Constants.INSERT_OPERATION)) {
					rowObject = (new RowManager(schema)).getBlankRow(tableID);
					rowObject.setOldConcatKey(tempWipRow.getOldConcatKey());
					rowObject.setColumns(tempWipRow.getKeyAndDataConcatenated(true));
					modRows.add(rowObject);
				}
			}
		} catch (Exception e) {
			throw new WIPRowsException(e.getMessage());
		}
		return modRows;
	}

	/**
	 * This method takes the input as modRows and reaaranges by Interest Rate
	 * Sequence
	 * 
	 * Method getListOfGeneratedRows
	 * 
	 * @param modRows
	 * 
	 */
	private ArrayList<Row> reArrangeRowsbyIntRateSeq(ArrayList<Row> modRows)
			throws Exception {

		Row row = null;
		ArrayList<Row> sortedModRows = new ArrayList<Row>();
		TreeMap<Integer, Row> map = new TreeMap<Integer, Row>();

		try {
			for (int k = 0; k < modRows.size(); k++) {
				row = modRows.get(k);
				String data1 = row.getColumnsAsString("\t");
				String data2 = getDataWithoutDecoration(data1);
				IOTokenizer tt = new IOTokenizer(data2, "\t");
				tt.nextToken(); // returns company
				tt.nextToken();// returns subset
				Integer ne = new Integer(tt.nextToken()); // returns Interest
				// Rate Sequence
				map.put(ne, row);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

		Iterator<Row> itr = map.values().iterator();
		while (itr.hasNext()) {
			sortedModRows.add(itr.next());
		}
		return sortedModRows;
	}

	/**
	 * This method adds all the generated rows in WIPRows and then normal save
	 * procedure takes control.This method also calls
	 * {@link #deleteCommonWIP(Connection, String, String, String, String)}
	 * method to delete all the CommonWIP rows before inserting the data, else
	 * it will give duplicate row exception
	 * 
	 * Method addGeneratedCommonWIProws
	 * 
	 * @param changedRows
	 * @param subset
	 * @param wipRow
	 * @param rows
	 * @param conn
	 * @see #deleteCommonWIP(Connection, String, String, String, String)
	 * 
	 */

	private void addGeneratedCommonWIProws(ArrayList changedRows,
			String subset, WIPRow wipRow, WIPRows rows, Connection conn)
			throws  Exception {
		CommonWIPRow newWipRow = null;
		Row row = null;
		try {
			String productPrefix = wipRow.getProductPrefix();
			if (productPrefix.equals("") || productPrefix.equals(null))
				productPrefix = "C";
			for (int j = 0; j < changedRows.size(); j++) {
				row = (Row) changedRows.get(j);
				newWipRow = (CommonWIPRow) WIPRowFactory
						.createWIPRowOfType(Constants.COMMON_WIP);
				newWipRow.setCompanyCode(row.getCompanyCode());
				newWipRow.setSubsetName(row.getTableSubset());
				newWipRow.setProductPrefix(productPrefix);// !=null ? "C" :
				// "V");
				newWipRow.setEnvironment(wipRow.getEnvironment());
				newWipRow.setDdlName(wipRow.getDdlName());
				newWipRow.setTableId(wipRow.getTableId());
				newWipRow.setProjectName(wipRow.getProjectName());
				newWipRow.setRowIndex(String.valueOf(j));
				newWipRow.setChangeUserId(wipRow.getChangeUserId());
				String keytobeSet = row.buildKey();
				newWipRow.setOperation(Constants.UPDATE_OPERATION);
				newWipRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT
						| Constants.TABLE_ATTR_ORIGINFO);
				newWipRow.setNewConcatKey(keytobeSet);
				newWipRow.setNewData(row.buildData());
				newWipRow.setOldConcatKey(row.getOldConcatKey());
				// WMABASEIXI-3752 - set old data
				newWipRow.setOldData(row.buildData());
				rows.add(newWipRow);
				newWipRow = null;
			}
			int count = deleteCommonWIP(conn, wipRow.getCompanyCode(), wipRow
					.getEnvironment(), subset, wipRow.getProjectName(), wipRow.getDdlName());
			_log.debug("Number of deleted rows" + count);
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}

	}

	/**
	 * This method is used to add the rows with Delete Operation in WIPRows. It
	 * reads the collection of deleted rows and adds row in WIPRows
	 * 
	 * Method addRowsWithDeleteOperation
	 * 
	 * @param deletedRows
	 * @param rows
	 * @param wipRow
	 * 
	 * @see #deleteCommonWIP(Connection, String, String, String, String)
	 * 
	 */

	private void addRowsWithDeleteOperation(ArrayList<Row> deletedRows,
			WIPRows rows, WIPRow wipRow) throws  Exception {
		CommonWIPRow newWipRow = null;
		Row row = null;
	
		for (int j = 0; j < deletedRows.size(); j++) {
			Object obj = deletedRows.get(j);
			if (obj instanceof Row) {
				row = deletedRows.get(j);
				newWipRow = (CommonWIPRow) WIPRowFactory
						.createWIPRowOfType(Constants.COMMON_WIP);
				newWipRow.setCompanyCode(row.getCompanyCode());
				newWipRow.setSubsetName(row.getTableSubset());
				newWipRow.setOperation(Constants.DELETE_OPERATION);
				newWipRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
				String keytobeSet = row.buildKey();
				newWipRow.setNewConcatKey(keytobeSet);
				newWipRow.setNewData(row.buildData());
				newWipRow.setOldConcatKey(row.getOldConcatKey());
				newWipRow.setProductPrefix(wipRow.getProductPrefix());
				newWipRow.setEnvironment(wipRow.getEnvironment());
				newWipRow.setDdlName(wipRow.getDdlName());
				newWipRow.setTableId(wipRow.getTableId());
				newWipRow.setRowIndex(String.valueOf(j));
				newWipRow.setProjectName(wipRow.getProjectName());
				newWipRow.setChangeUserId(wipRow.getChangeUserId());
				rows.add(newWipRow);
				newWipRow = null;
			}
		}
	
	
	}

	/**
	 * This method checks if the user has inserted some new row then it changes
	 * the operation from UPDATE to INSERT
	 * 
	 * Method changeOperationForInsertedRows
	 * 
	 * @param insertedRows
	 * @param rows
	 * 
	 * 
	 */

	private void changeOperationForInsertedRows(ArrayList<Row> insertedRows,
			WIPRows rows) throws  Exception {
		Row row = null;
		WIPRow wiprow = null;
	
		for (int j = 0; j < insertedRows.size(); j++) {
			row = insertedRows.get(j);
			String keytobeSet = row.buildKey();
			for (int i = 0; i < rows.size(); i++) {
				wiprow = (rows.get(i));
				if (wiprow.getOldConcatKey().equals(keytobeSet)) {
					wiprow.setOperation(Constants.INSERT_OPERATION);
					wiprow
							.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);

				}
			}
			wiprow = null;
			row = null;
		}
		
	}

	// /**
	// * This method checks if the user has inserted some new row then it
	// changes
	// * the operation from UPDATE to DELETE
	// *
	// * Method changeOperationForInsertedRows
	// *
	// * @param insertedRows
	// * @param rows
	// *
	// *
	// */
	//
	// private void changeOperationForDeletedRows(ArrayList deletedRows,
	// WIPRows rows) throws WIPRowsException, Exception {
	// Row row = null;
	// WIPRow wiprow = null;
	// try {
	// for (int j = 0; j < deletedRows.size(); j++) {
	// row = (Row) deletedRows.get(j);
	// String keytobeSet = row.buildKey();
	// for (int i = 0; i < rows.size(); i++) {
	// wiprow = (WIPRow) (rows.get(i));
	// if (wiprow.getOldConcatKey().equals(keytobeSet)) {
	// wiprow.setOperation(Constants.DELETE_OPERATION);
	// wiprow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
	//
	// }
	// }
	// wiprow = null;
	// row = null;
	// }
	// } catch (Exception e) {
	// throw new WIPRowsException(e.getMessage());
	// }
	// }
	/**
	 * This method deletes all the CommonWIP rows before inserting the data,
	 * else it will give duplicate row exception when we finally save WIPRows
	 * 
	 * Method deleteCommonWIP
	 * 
	 * @param conn
	 * @param compCode
	 * @param envId
	 * @param subset
	 * @param projectName
	 * 
	 */
	private int deleteCommonWIP(Connection conn, String compCode,
			String envId, String subset, String projectName, String ddlName)
			throws SQLException {
		int deleteCount = 0;
		Statement stmt = null;
		WIPProperties wipProps = WIPProperties.getInstance();
		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		try {
			stmt = conn.createStatement();
			String tableid = environment.getApplSchema() + "."
					+ wipProps.getTableName(Constants.COMMON_WIP);
			String sql = "DELETE FROM " + tableid + " WHERE ENVIRONMENT ='"
					+ envId + "' AND COMPANY_CODE ='" + compCode
					+ "' AND DDLNAME = '"+ ddlName+"' AND SUBSET_NAME = '"
					+ subset + "' AND PROJECT_NAME = '" + projectName + "'";
			_log.debug("DELETE SQL" + sql);
			long startTime = SqlPW.logStart("DeleteCommonWIP");
			deleteCount = SqlPW.update(SqlPW.SQL_WIP_DELETE, stmt, sql);
			SqlPW.logFinish("DeleteCommonWIP", startTime);

		} finally {
			Utils.closeStatement(stmt);
		}
		return deleteCount;
	}

	/**
	 * This method selects all the CommonWIP rows for the given project and
	 * CompanyCode and adds to the ArrayList which we use for the calculation of
	 * rows and also calls addtoInsertedRowList method which adds it to Inserted
	 * rows collection
	 * 
	 * @param conn
	 * @param rows
	 * @param compCode
	 * @param envId
	 * @param subset
	 * @param projectName
	 * @param tableID
	 * @see #addtoInsertedRowList(Row)
	 * 
	 */
	private void selectFromCommonWIP(Connection conn, ArrayList<Row> modRows,
			String compCode, String envId, String subset, String projectName,
			String tableID, String ddlName) throws SQLException, Exception {
		Statement stmt = null;
		ResultSet rs = null;
		Row rowObject = null;

		WIPProperties wipProps = WIPProperties.getInstance();
		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		try {
			stmt = conn.createStatement();
			String tableid = environment.getApplSchema() + "."
					+ wipProps.getTableName(Constants.COMMON_WIP);
			String sql = "Select * FROM " + tableid + " WHERE ENVIRONMENT ='"
					+ envId + "' AND COMPANY_CODE ='" + compCode
					+ "' AND DDLNAME = '"+ ddlName+"' AND SUBSET_NAME = '"
					+ subset + "' AND PROJECT_NAME = '" + projectName
					+ "' AND (OPERATION = '" + Constants.DELETE_OPERATION
					+ "' OR OPERATION = '" + Constants.INSERT_OPERATION + "')";
			long startTime = SqlPW.logStart("SelectCommonWIP");
			rs = SqlPW.query(SqlPW.SQL_WIP_FILTER, stmt, sql);
			SqlPW.logFinish("SelectCommonWIP", startTime);

			while (rs.next()) {
				CommonWIPRow cWipRow = WIPRowFactory.createCommonWIPRow(rs,
						wipProps);
				rowObject = (new RowManager(envId)).getBlankRow(tableID);
				rowObject.setOldConcatKey(cWipRow.getOldConcatKey());
				rowObject.setColumns(cWipRow.getKeyAndDataConcatenated(true));
				if (cWipRow.getOperation().equals(Constants.INSERT_OPERATION)) {
					addtoInsertedRowList(rowObject);
					modRows.add(rowObject);
				} else
					addtoDeletedRowList(rowObject);

			}
	
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			
		}

	}

	/**
	 * This method takes the input as collection of rows which are to be used
	 * for calculating and returns the rows after setting the new generated
	 * values. It compares the input rows with the rows from wiprowCollection
	 * and generates the rows.
	 * 
	 * Method getListOfGeneratedRows
	 * 
	 * @param modRows
	 * @param schema
	 * @param wiprowCollection
	 * 
	 */
	private ArrayList<Row> getListOfGeneratedRows(ArrayList<Row> modRows, String schema,
			Vector<WIPRow> wiprowCollection) throws Exception {

		Row row = null;
		ArrayList<Row> generatedRows = new ArrayList<Row>();
		WIPRow wiprow = null;
		// calling the setTableDescriptor method to set the ColumnDecsciptor for
		// rows of T051X1
		row = modRows.get(0);
		setTableDescriptor(row);
		// Call the method generateRow to generate the rows irrespective if the
		// row is of
		// type common or WIP
	
			for (int k = 0; k < modRows.size(); k++) {
				row = modRows.get(k);
				String key = row.buildKey();
				nullCheck: for (int i = 0; i < wiprowCollection.size(); i++) {
					wiprow = (wiprowCollection.get(i));
					if (wiprow.getOldConcatKey().equals(key)) {
						if (wiprow.getOperation().equals(
								Constants.UPDATE_OPERATION)) {
							String data1 = UtilMethods
									.getDataWithDelims(wiprow);
							generateRow(row, schema, data1);
							generatedRows.add(row);
							break nullCheck;
						} else if (wiprow.getOperation().equals(
								Constants.INSERT_OPERATION)) {
							String data1 = UtilMethods
									.getDataWithDelims(wiprow);
							generateRow(row, schema, data1);
							generatedRows.add(row);
							addtoInsertedRowList(row);
							break nullCheck;
						}
						// In Row.java SetTargetOperation is set to "" in case
						// of Delete Operation
						else if (wiprow.getOperation().equals("")
								|| wiprow.getOperation().equals(
										Constants.DELETE_OPERATION)) {
							// do not generate the rows if opeartion is Delete
							addtoDeletedRowList(row);
							break nullCheck;
						}
						// Match found continue to next row

					}
					// Match not found generate from previous data
					else {
						if (i == wiprowCollection.size() - 1) {
							// if it comes here that means it is one of those
							// rows which has not been modified
							// by user so we use existing data for calulations
							String data2 = getDataWithoutDecoration(row
									.getColumnsAsString("\t"));
							generateRow(row, schema, data2);
							generatedRows.add(row);
						}
					}
				}

			}

	
		return generatedRows;

	}

	/**
	 * This method takes the input as String which is obtained in case of
	 * CommonWIP rows and strips off the prefixed + sign from it .In case it is
	 * instance of Row it does not have any effect
	 * 
	 * Method getDataWithoutDecoration
	 * 
	 * @param inputData
	 * @return
	 */

	private String getDataWithoutDecoration(String inputData) {

		StringBuffer toSend = new StringBuffer();
		IOTokenizer tt = new IOTokenizer(inputData, "+");
		while (tt.hasMoreTokens()) {
			toSend.append(tt.nextToken().trim() + "\t");
		}
		return toSend.toString();

	}

	/**
	 * This method calculated the changed value for all the columns in case of
	 * T051X1 table by applying the formulas.It sets all the values in row and
	 * then call row.buildData()method which is used to set the value in
	 * setNewData method of the CommonWIPRow .
	 * 
	 * Method generateRow
	 * 
	 * @param row
	 * @param schema
	 * @param data
	 * @return
	 * @see #generateNewWIPRows(WIPRows, Connection)
	 * @see #padZeros(String, int)
	 * @see #toString(double, int)
	 * 
	 */
	private void generateRow(Row row, String schema, String data) {
	
		IOTokenizer tt = new IOTokenizer(data, "\t");
		String compName = tt.nextToken(); // returns company
		String subSet = tt.nextToken();// returns subset
		int nextA = Integer.parseInt(tt.nextToken());
		String INT_RATE = tt.nextToken();
		double nextB = Utils.ensureDecimal(INT_RATE, 3);
		double nextC = (round((ln((((1D) + (((nextB) / (100D))))))), (11D)));
		double prevD = getPrevValueofSumm();
		double nextD = (round((((prevD) + (nextC))), (11D)));
		double nextE = (round((Math.exp((((-1.0D) * (nextC))))), (8D)));
		double nextF = (round((Math.exp((((-1.0D) * (nextD))))), (8D)));
		setPrevValueofSumm(nextD);
		_log.debug(nextA + "\t" + nextB + "\t" + nextC + "\t" + nextD
				+ "\t" + nextE + "\t" + nextF);
		setValuesinRow(company_code, row, schema, compName);
		setValuesinRow(table_subset, row, schema, subSet);
		setValuesinRow(interest_rate_seq, row, schema, String
				.valueOf(nextA));
		setValuesinRow(int_rate, row, schema, Utils.padZeros((Utils
				.doubleToString(nextB, 15)), 3));
		setValuesinRow(ln_1_plus_1, row, schema, Utils.padZeros((Utils
				.doubleToString(nextC, 15)), 11));
		setValuesinRow(summ_ln_1_plus_i, row, schema, Utils.padZeros((Utils
				.doubleToString(nextD, 15)), 11));
		setValuesinRow(present_value_i, row, schema, Utils.padZeros((Utils
				.doubleToString(nextE, 15)), 8));
		setValuesinRow(v_super_t, row, schema, Utils.padZeros((Utils
				.doubleToString(nextF, 15)), 8));
	
	}

	/**
	 * This method sets the valus of the column in the row.It gets called from
	 * generateRow Method
	 * 
	 * Method setValuesinRow
	 * 
	 * @param columnName
	 * @param row
	 * @param schemaName
	 * @param value
	 * 
	 */

	private void setValuesinRow(String columnName, Row row, String schemaName,
			String value) {
		try {

			Vector<ColumnDescriptor> columndescriptors = getTableDescriptor();
			for (int count = 0; count < columndescriptors.size(); count++) {
				ColumnDescriptor cd = columndescriptors
						.get(count);
				if (cd.getDbColumnName().equals(columnName))
					cd.setValue(row, value);
			}
		} catch (Exception e) {
			e.printStackTrace();

		}
	}

	/**
	 * This method gets called one time from the getListOfGeneratedRowsData
	 * method and then getTableDescriptor() method is used to get the value of
	 * Table Descriptor each time from setValuesinRow() method
	 * 
	 * Method setTableDescriptor
	 * 
	 * @param row
	 * @see #setValuesinRow(String, Row, String, String)
	 * @see #getListOfGeneratedRowsData(ArrayList, String, Vector)
	 * 
	 */
	private void setTableDescriptor(Row row) {

		Vector<ColumnDescriptor> columnDescriptor = row.getTableDescriptor()
				.getColumnDescriptors();
		this.columnDescriptor = columnDescriptor;
	}

	/**
	 * This method gets called to get the value of Table Descriptor each time
	 * from setValuesinRow() method
	 * 
	 * Method setTableDescriptor
	 * 
	 * @see #setValuesinRow(String, Row, String, String)
	 * 
	 */
	private Vector<ColumnDescriptor> getTableDescriptor() {
		return columnDescriptor;
	}

	/**
	 * This method returns the natural logarithm (base <i>e</i>) of a
	 * <code>double</code> value. Special cases:
	 * <ul>
	 * <li>If the argument is NaN or less than zero, then the result is NaN.
	 * 
	 * Method ln
	 * 
	 * @param x
	 * @return
	 * 
	 */
	private static final double ln(double x) {
		if (x == 0) {
			return Double.NaN;
		} else {
			return Math.log(x);
		}
	}

	/**
	 * Returns the closest double of the first argument.
	 * 
	 * Method round
	 * 
	 * @param n
	 * @param nd
	 * @return
	 * 
	 */
	private static final double round(double n, double nd) {
		if (isFinite(n) && isFinite(nd)) {
			double sign_n = (n < 0) ? -1 : 1;
			double abs_n = Math.abs(n);
			double factor = Math.pow(10, nd);
			return sign_n * Math.round(abs_n * factor) / factor;
		} else {
			return Double.NaN;
		}
	}

	/**
	 * Returns true if argument passed is not infinite or is a number
	 * 
	 * Method isFinite
	 * 
	 * @param x
	 * @return
	 * 
	 */
	private static final boolean isFinite(double x) {
		return !(Double.isInfinite(x) || Double.isNaN(x));
	}

	/**
	 * Returns value of prevValueofSumm set from genarateRows method
	 * 
	 * Method getPrevValueofSumm
	 * 
	 * @return
	 * 
	 */
	private double getPrevValueofSumm() {
		return prevValueofSumm;
	}

	/**
	 * Sets the value of prevValueofSumm see genarateRows method
	 * 
	 * Method setPrevValueofSumm
	 * 
	 * @param prevValueofSumm
	 * @return
	 * 
	 */
	private void setPrevValueofSumm(double prevValueofSumm) {
		this.prevValueofSumm = prevValueofSumm;
	}

	/**
	 * This method adds the Row object to the ArrayList of inserted rows .it
	 * gets called from selectFromCommonWIP and getListOfGeneratedRows
	 * 
	 * Method addtoInsertedRowList
	 * 
	 * @param row
	 * @see #selectFromCommonWIP(Connection, ArrayList, String, String, String,
	 *      String, String)
	 * @see #getListOfGeneratedRows(ArrayList, String, Vector)
	 * 
	 */

	private void addtoInsertedRowList(Row row) {
		insertRowsList.add(row);
	}

	/**
	 * This method adds the Row object to the ArrayList of deleted rows.it gets
	 * called from selectFromCommonWIP and getListOfGeneratedRows.
	 * deletedRowsList variable is used in removeDeletedRows method
	 * 
	 * @param row
	 * @see #selectFromCommonWIP(Connection, ArrayList, String, String, String,
	 *      String, String)
	 * @see #getListOfGeneratedRows(ArrayList, String, Vector)
	 * @see #removeDeletedRows(ArrayList, WIPRows, WIPRow)
	 * 
	 */
	private void addtoDeletedRowList(Row row) {
		deletedRowsList.add(row);
	}

	/**
	 * Returns if the attr_mask passed is Delete
	 * 
	 * Method isDelete
	 * 
	 * @param attr_mask
	 * @return
	 * 
	 */
	private boolean isDelete(int attr_mask) {
		return ((attr_mask & Constants.TABLE_ATTR_DELETE) != 0);
	}

}
