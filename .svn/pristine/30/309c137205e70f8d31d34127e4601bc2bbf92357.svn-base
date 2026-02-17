
package com.csc.fsg.life.pw.web.io;

import java.io.*;
import java.sql.*;
import java.util.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.common.util.IOTokenizer;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;
import com.csc.fsg.life.common.util.StringParserList;
import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.web.avm.AVKey;
import com.csc.fsg.life.pw.web.controller.IResponse;
import com.csc.fsg.life.pw.web.utils.*;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.web.config.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;

/* Modifications ENH764, T0103, T0091, T0094, T0115, CCCV-E501, ENH992 */
// CCCV-E501 - removed commented references to productSystem

public abstract class TableDescriptor extends WizObject implements Serializable {

	private static Log _log = PWServerLogManager.getLog(TableDescriptor.class
	        .getPackage().getName());

	protected String _tableName;
	protected Vector<ColumnDescriptor> _columnDescriptors;
	protected String _tableId;
	protected Hashtable<String, ColumnDescriptor> _columnDescriptorsTable;
	protected Vector<ColumnDescriptor> _keyColumnDescriptors;
	protected Class _rowClass;
	protected Hashtable<Integer, ColumnDescriptor> columnDetails;
	protected boolean nextIndicator = false;
	protected boolean previousIndicator = false;
	//protected static HashMap<String, HashMap<String, Hashtable<String, String>>> tableConstraintsData = null;
	//public static ArrayList<String> tableVisitedArry = new ArrayList<String>();
	private boolean keyFieldsInOrder;
		
	public void initialize() {
		super.initialize();
		_columnDescriptors = new Vector<ColumnDescriptor>();
		_columnDescriptorsTable = new Hashtable<String, ColumnDescriptor>();
		initializeDescriptors();
	}
	
	public void initializeDescriptors() {
		initializeColumnDescriptors();
		initializeKeyColumnDescriptors();
	}
		
	public String prepareInsertStmt(String schemaName) {
		return null;
	}

	public String prepareUpdateStmt(String schemaName) {
		return null;
	}

	public String prepareDeleteStmt(String schemaName) {
		return null;
	}
	
	public void initializeColumnDescriptors() {
	}

	public void addColumnDescriptor(ColumnDescriptor cd) {
		_columnDescriptors.addElement(cd);
		_columnDescriptorsTable.put(cd.getDbColumnName().trim(), cd);
	}

	public void setTableName(String s) {
		_tableName = s;
	}

	public void setTableId(String s) {
		_tableId = s;
	}

	public void setRowClass(Class c) {
		_rowClass = c;
	}

	public String getTableName() {
		return _tableName;
	}

	public Vector<ColumnDescriptor> getColumnDescriptors() {
		return _columnDescriptors;
	}

	public Hashtable<String, ColumnDescriptor> getColumnDescriptorsTable() {
		return _columnDescriptorsTable;
	}

	public Vector<ColumnDescriptor> getKeyColumnDescriptors() {
		return _keyColumnDescriptors;
	}

	public String getTableId() {
		return _tableId;
	}

	public String getDDLName() {
		return getTableName();
	}

	public Row getNewRowObject() {
		return (Row) newInstanceOf(getRowClass());
	}

	public int getNumberOfColumns() {
		return _columnDescriptors.size();
	}

	public Class getRowClass() {
		return _rowClass;
	}

	public void initializeKeyColumnDescriptors() {

		Vector<ColumnDescriptor> vector = new Vector<ColumnDescriptor>();
		Vector<ColumnDescriptor> v = _columnDescriptors;
		int size = v.size();
		int x=-1;
		boolean isInOrder = true;
		for (int i = 0; i < size; i++) {
			ColumnDescriptor cd = v.get(i);
			if (cd.isKey()) {
				if(x!=i-1)
					isInOrder = false;	
				x = i;
				vector.addElement(cd);
			}
		}
		setKeyFieldsInOrder(isInOrder);
		_keyColumnDescriptors = vector;
	}


	public Vector<Row> getTableRowsGivenCond(Environment env, String cond) throws Exception{

		Connection con = null;
		Statement stmt = null;
		ResultSet resultSet = null;
		Vector<Row> rows = null;
		
		String schema  = env.getSchema();
		try 
		{
			String sql = "SELECT * FROM "+schema+"."+_tableName+" "+cond;
			con = DBConnMgr.getInstance().getConnection(env.getId(),DBConnMgr.BUSINESS_RULES);
			stmt = con.createStatement();
			resultSet = stmt.executeQuery(sql);
			rows = hydrateFrom(resultSet,env.getId(),false,false);
		
		} finally {
			Utils.closeResultSet(resultSet);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(con);
		}

		return rows;
	}
	
	/*
	public Vector<Row> getTableRowsGivenCond(Connection con,Environment env, String cond) throws Exception{

		
		Statement stmt = null;
		ResultSet resultSet = null;
		Vector<Row> rows = null;
		
		String schema  = env.getSchema();
		try 
		{
			String sql = "SELECT * FROM "+schema+"."+_tableName+" "+cond;
			stmt = con.createStatement();
			resultSet = stmt.executeQuery(sql);
			rows = hydrateFrom(resultSet,env.getId(),false,false);
		} catch (Exception exception) {
			throw WrapperException.wrap(exception);
		} finally {
			Utils.closeResultSet(resultSet);
			Utils.closeStatement(stmt);
		}

		return rows;
	}
	*/
	
//	private Vector<Row> getPagedRows(Connection conn, Environment environment, TableFilter tableFilter)
//	{
//		
//		Vector<Row> rows = new Vector<Row>();
//		ResultSet resultSet = null;
//		PreparedStatement pstmt = null;
//		
//		String view = tableFilter.getView();
//		
//		boolean isEntireTableView = ( view!=null && view.equalsIgnoreCase(Constants.ENTIRE_TABLE)) ;
//		boolean isCommonTable = SpecialHandling.getInstance().isCommonTable(_tableName);
//		boolean isSubsetMode = !(isEntireTableView || isCommonTable);
//		boolean isNext = tableFilter.isNextPage();
//		boolean hasLocator = tableFilter.isLocatorView();
//		
//		try
//		{
//			String sqlString  = getPagingSQL(environment.getSchema(), isSubsetMode, isNext, hasLocator);
//			pstmt = conn.prepareStatement(sqlString);
//			
//			String pagingKey = tableFilter.getPagingKey();
//	
//			String key = "";
//	
//			if (!hasLocator){
//				if (pagingKey.indexOf("|") == -1)
//					key = getPagingKeyForWiprow(pagingKey, environment.getId(),  tableFilter);
//				else
//					key = getPagingKey(environment.getId(), pagingKey);
//			} else{
//				key = getPagingKey(environment.getId(), pagingKey);
//			}
//	
//			int param = 1;
//			String company = tableFilter.getCompanyCode();
//			pstmt.setString(param++, company);
//			
//			if (isSubsetMode){
//				if (hasTableSubset())
//					pstmt.setString(param++, tableFilter.getTableSubset());
//	
//				if (hasProductPrefix())
//					pstmt.setString(param++, tableFilter.getProductPrefix());
//			}
//	
//			pstmt.setString(param++, key);
//			resultSet = SqlPW.query(SqlPW.SQL_TBL_PAGE, pstmt);
//			rows = hydrateFrom(resultSet, environment.getId(),true, isNext);
//			
//		} catch (Exception exception) {
//			throw WrapperException.wrap(exception);
//		} finally {
//			Utils.closeResultSet(resultSet);
//			Utils.closeStatement(pstmt);
//	
//		}
//		return rows;
//	}
	
	public Vector<Row> getTableRows(Connection con,Environment env, TableFilter tableFilter) throws Exception{
		
		
		ResultSet resultSet = null;
		PreparedStatement pstmt = null;
		
		Vector<Row> rows = new Vector<Row>();
		String schema = env.getSchema();
		boolean isPagingMode = tableFilter.isPagingMode();
				
		try {

			if (isPagingMode)
				//return getPagedRows(con,env,tableFilter);
  			    return getPagedRowsNew(con,env,tableFilter);
			else
			{
				
				String sql = "SELECT * FROM "+schema+"."+_tableName;
				
				boolean whereStr = false;
				
				StringBuffer where = new StringBuffer(" WHERE ");
				
				if (tableFilter.getCompanyCode()!=null){
					where.append(" COMPANY_CODE = '"+tableFilter.getCompanyCode()+"' ");
					whereStr = true;
				}
				
				// refactor plan key: handle empty prefix
				if (hasProductPrefix() && tableFilter.getProductPrefix()!=null && tableFilter.getProductPrefix().length() > 0){
					if (whereStr)
						where.append(" AND ");
					where.append(" PRODUCT_PREFIX = '"+tableFilter.getProductPrefix()+"' ");
					whereStr = true;
				}
				
				if (hasTableSubset() && tableFilter.getTableSubset()!=null){
					if (whereStr)
						where.append(" AND ");
					where.append(" TABLE_SUBSET = '"+tableFilter.getTableSubset()+"' ");
					whereStr = true;
				}
				
				if (whereStr)
					sql = sql+where;
				
				StringBuffer orderby = new StringBuffer(" ORDER BY ");
				boolean isFirstOne = true;
				for (int i=0;i<_columnDescriptors.size();i++){
					ColumnDescriptor cd = _columnDescriptors.get(i);
					if (cd.isKey()){
						if (!isFirstOne) 
							orderby.append(", ");
						orderby.append(cd.getDbColumnName());
						isFirstOne = false;
					}
				}
				
				_log.info("TableDescriptor.getTableRows: getting first page for " + getTableName());
				if ( _log.isDebugEnabled() )
					_log.debug("TableDescriptor.getTableRows sql: " + sql+orderby);
				pstmt = con.prepareStatement(sql+orderby);
				resultSet = SqlPW.query(SqlPW.SQL_TBL_SUBSET, pstmt);
				
				boolean isFirstPage = tableFilter.isFirstPage();
				
				if (isFirstPage) 
					rows = hydrateFrom(resultSet, env.getId(),true,true);
				else 
					rows = hydrateFrom(resultSet, env.getId(),false,false);
				_log.info("TableDescriptor.getTableRows: " + rows.size() + " rows fetched.");
			}	

		} catch (Exception exception) {
			throw WrapperException.wrap(exception);
		} finally {
			Utils.closeResultSet(resultSet);
			Utils.closeStatement(pstmt);
		}
		
		return rows;
	}
	
	public Vector<Row> getTableRows(Environment env, TableFilter tableFilter) throws Exception{

		Connection con = null;
		Vector<Row> rows = null;		
		try {

			con = DBConnMgr.getInstance().getConnection(env.getId(),DBConnMgr.BUSINESS_RULES);
			rows = getTableRows(con,env,tableFilter);
		

		} catch (Exception exception) {
			throw WrapperException.wrap(exception);
		} finally {
			
			DBConnMgr.getInstance().releaseConnection(con);
		}
		
		return rows;
	}
	
	// TT wma SPR 6579 - add countTableRows
	public int countTableRows(Connection con,Environment env, TableFilter tableFilter) throws Exception{
		
		int ret = 0;
		ResultSet resultSet = null;
		PreparedStatement pstmt = null;
		
		String schema = env.getSchema();
				
		try {

			String sql = "SELECT COUNT(*) FROM "+schema+"."+_tableName;
			
			boolean whereStr = false;
			
			StringBuffer where = new StringBuffer(" WHERE ");
			
			if (tableFilter.getCompanyCode()!=null){
				where.append(" COMPANY_CODE = '"+tableFilter.getCompanyCode()+"' ");
				whereStr = true;
			}
			
			// refactor plan key: handle empty prefix
			if (hasProductPrefix() && tableFilter.getProductPrefix()!=null && tableFilter.getProductPrefix().length() > 0){
				if (whereStr)
					where.append(" AND ");
				where.append(" PRODUCT_PREFIX = '"+tableFilter.getProductPrefix()+"' ");
				whereStr = true;
			}
			
			if (hasTableSubset() && tableFilter.getTableSubset()!=null){
				if (whereStr)
					where.append(" AND ");
				where.append(" TABLE_SUBSET = '"+tableFilter.getTableSubset()+"' ");
				whereStr = true;
			}
			
			if (whereStr)
				sql = sql+where;
			
			_log.info("TableDescriptor.countTableRows: counting rows for " + getTableName());
			if ( _log.isDebugEnabled() )
				_log.debug("TableDescriptor.countTableRows sql: " + sql);
			pstmt = con.prepareStatement(sql);
			resultSet = SqlPW.query(SqlPW.SQL_TBL_SUBSET, pstmt);
			if ( resultSet.next() )
				ret = resultSet.getInt(1);
			_log.info("TableDescriptor.countTableRows: " + ret + " rows.");
		} catch (Exception exception) {
			throw WrapperException.wrap(exception);
		} finally {
			Utils.closeResultSet(resultSet);
			Utils.closeStatement(pstmt);
		}
		
		return ret;
	}

	public int countTableRows(Environment env, TableFilter tableFilter) throws Exception{

		Connection con = null;
		try {
			con = DBConnMgr.getInstance().getConnection(env.getId(),DBConnMgr.BUSINESS_RULES);
			return countTableRows(con,env,tableFilter);		
		} catch (Exception exception) {
			throw WrapperException.wrap(exception);
		} finally {		
			DBConnMgr.getInstance().releaseConnection(con);
		}
	}

//	private String pad(String s, int len) {
//		String padding = "                                                                                                    ";
//		return (s + padding).substring(0, len);
//	}
//
//	private String padNumber(String s, int len, int dlen,boolean nex) {
//		int decimalIndex = s.indexOf('.');
//		if (decimalIndex == -1) {
//			// should not have a space in a decimal field
//			s = s.trim();
//			String s2 = "00000000000000" + s + ".";
//			int ix = s2.length() - (len + 1);
//			if (nex)
//				return s2.substring(ix);
//			else
//				return " " + s2.substring(ix);
//		} else {
//			int leftLen = len - dlen;
//			String left = s.substring(0, decimalIndex);
//			String right = s.substring(decimalIndex + 1);
//			String zeroes = "00000000000000";
//			int padLen = leftLen - left.length();
//			if (padLen > 0)
//				left = zeroes.substring(0, padLen) + left;
//			padLen = dlen - right.length();
//			if (padLen > 0)
//				left = right + zeroes.substring(0, padLen);
//			if (nex)
//				return  left + "." + right;
//			else
//				return " " + left + "." + right;
//		}
//	}

//	private String getPagingKey(String envId, String pagingKey) {
//		int end;
//		int tokenNo = -1;
//		Vector<ColumnDescriptor> columndescriptors = getKeyColumnDescriptors();
//		String token, key = "";
//		ColumnDescriptor cd;
//
//		for (int start = 0; start < pagingKey.length();) {
//			end = pagingKey.indexOf("|", start);
//
//			if (end == -1)
//				end = pagingKey.length();
//
//			tokenNo++;
//			token = pagingKey.substring(start, end);
//			cd = columndescriptors.get(tokenNo);
//
//			int dataType = cd.getDataType();
//			if (dataType == Types.DECIMAL)
//				token = padNumber(token, cd.getColumnSize(), cd
//				        .getDecimalDigits(),EnvironmentManager.getInstance().getEnvironment(envId).isNexEnv());
//
//			token = HighValueHandler.convertAsteriskToHV(token, envId);
//
//			if (dataType == Types.CHAR || dataType == Types.VARCHAR)
//				token = pad(token, cd.getColumnSize());
//
//			key += token;
//			start = end + 1;
//		}
//		return key;
//	}
//
//	private String getPagingKeyForWiprow(String str, String envId,
//	        TableFilter tableFilter) {
//
//		String signlessKey = "";
//		int signIndex;
//		int start = 0;
//
//		while ((signIndex = str.indexOf('+')) != -1) {
//			signlessKey += str.substring(start, signIndex);
//			str = str.substring(++signIndex);
//		}
//
//		if (str.length() > 0)
//			signlessKey += str;
//
//		String key = "";
//
//		String tokenString = "", realString = "", decimalString = "";
//	
//		Vector<ColumnDescriptor> columndescriptors = getKeyColumnDescriptors();
//
//		for (int i = 0; i < columndescriptors.size(); i++) {
//			ColumnDescriptor cd = columndescriptors.get(i);
//
//			int columnSize = cd.getColumnSize();
//
//			if (signlessKey.length() <= 0)
//				break;
//
//			tokenString += signlessKey.substring(start, columnSize);
//			tokenString = tokenString.trim();
//
//			tokenString = HighValueHandler.convertAsteriskToHV(tokenString,envId);
//
//			int dataType = cd.getDataType();
//
//			if (dataType == Types.DECIMAL) {
//				int decimalDigits = cd.getDecimalDigits();
//				if (decimalDigits > 0) {
//					while (tokenString.length() > 0
//					        && tokenString.charAt(0) == '0')
//						tokenString = tokenString.substring(1);
//
//					int lengthTkn = tokenString.length();
//					if (lengthTkn == 0) {
//						realString = "0";
//						decimalString = "0";
//						for (int d = 1; d < decimalDigits; d++)
//							decimalString += "0";
//					} else {
//						realString = tokenString.substring(0, lengthTkn
//						        - decimalDigits);
//						decimalString = tokenString.substring(lengthTkn
//						        - decimalDigits);
//					}
//					tokenString = realString + "." + decimalString;
//				}
//
//				tokenString = padNumber(tokenString, columnSize, cd
//				        .getDecimalDigits(),EnvironmentManager.getInstance().getEnvironment(envId).isNexEnv());
//			}
//
//			if (dataType == Types.CHAR || dataType == Types.VARCHAR)
//				tokenString = pad(tokenString, columnSize);
//
//			key = key + tokenString;
//			tokenString = "";
//			signlessKey = signlessKey.substring(columnSize);
//		}
//		return key;
//	}

	private void pagingHydrate(Vector<Row> rows,ResultSet resultSet, String envId, boolean isNext)
	        throws Exception {

		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
	    int pagingSize = environment.getProps().getPagingSize();
		int rowCount = 0;
		
		if (isNext){
			
			nextIndicator = false;
			while (resultSet.next() && !nextIndicator){
				if (rowCount++ < pagingSize) 
					addRow(resultSet, envId, rows);
				else 
					nextIndicator = true;
			}
			
		}else{
			
			previousIndicator = false;
			Vector<Row> prevRows = new Vector<Row>();
			while (resultSet.next() && !previousIndicator) {
				if (rowCount++ < pagingSize) 
					addRow(resultSet, envId, prevRows);
				else 
					previousIndicator = true;
			}
			
			for (int j = (prevRows.size()) - 1; j >= 0; j--) 
				rows.addElement(prevRows.elementAt(j));
		}
		
	}


	public Vector<Row> hydrateFrom(ResultSet resultSet, String envId, boolean paging,boolean isNext)
	        throws Exception {

		Vector<Row> rows = new Vector<Row>();
		
		if (paging)
			pagingHydrate(rows, resultSet, envId,isNext);
		else{
			while (resultSet.next()) 
				addRow(resultSet, envId, rows);
		}
		return rows;
	}

	private void addRow(ResultSet resultSet, String envId, Vector<Row> rows) throws Exception {
	
		int size = _columnDescriptors.size();
		
		Row row = getNewRowObject();
		rows.addElement(row);
		row.setTableDescriptor(this);
		row.setEnvId(envId);
		if(EnvironmentManager.getInstance().getEnvironment(envId).isCompDesigner())
			for (int i = 0; i < size; i++) {
				ColumnDescriptor cd = _columnDescriptors.get(i);
				cd.hydrateCDFrom(resultSet, row, envId);
			}
		else
			for (int i = 0; i < size; i++) {
				ColumnDescriptor cd = _columnDescriptors.get(i);
				cd.hydrateFrom(resultSet, row, envId);
			}
	}

	// ENH764
	public Row hydrateFrom(ResultSet resultSet, String envId) throws Exception {
	
		int size = _columnDescriptors.size();
		
		Row row = getNewRowObject();
		row.setTableDescriptor(this);
		row.setEnvId(envId);
		
		for (int i = 0; i < size; i++) {
			ColumnDescriptor cd = _columnDescriptors.get(i);
			cd.hydrateFrom(resultSet, row, envId);
		}
		return row;
	}

	public ColumnDescriptor getColumn(int position) {

		ColumnDescriptor columnDescriptor = null;
		
		if (columnDetails == null){
			Integer columnPosition = null;
			columnDetails = new Hashtable<Integer, ColumnDescriptor>();

			Vector<ColumnDescriptor> v = _columnDescriptors;
			int size = v.size();

			for (int i = 0; i < size; i++) {
				columnDescriptor = v.get(i);
				columnPosition = new Integer(columnDescriptor.getDbColumnPosition());
				columnDetails.put(columnPosition, columnDescriptor);
			}
		}
			
		columnDescriptor = columnDetails.get(new Integer(
		        position));

		return columnDescriptor;
	}


	public String getMetaData(String schemaName, int authority,
	        String productCode) {

		StringBuffer sb = new StringBuffer();
		Vector<ColumnDescriptor> v = _columnDescriptors;
		int size = v.size();

		for (int i = 0; i < size; i++) {
			ColumnDescriptor cd = v.get(i);
			sb.append(cd.getColMetaData(schemaName, authority, productCode));
		}

		return sb.toString();

	}

	
	public boolean hasField(String fieldName) {

		Vector<ColumnDescriptor> cds = _columnDescriptors;

		for (int i = 0; i < cds.size(); i++) {
			ColumnDescriptor cd = cds.get(i);

			if (cd.getDbColumnName().trim().equals(fieldName.trim())) {
				return true;
			}
		}
		return false;
	}

	public boolean hasProductPrefix() {
		return hasField("PRODUCT_PREFIX");
	}

	public boolean hasTableSubset() {
		return hasField("TABLE_SUBSET");
	}


	public Object getValueOfColumn(String colName, Row row) {

		Vector<ColumnDescriptor> cds = _columnDescriptors;

		for (int i = 0; i < cds.size(); i++) {
			ColumnDescriptor cd = cds.get(i);

			if (cd.getDbColumnName().trim().equalsIgnoreCase(colName)) {
				return cd.getValue(row);
			}
		}

		return null;
	}

	public String getPagingSQL(String schemaName, boolean isSubsetMode,
	        boolean isNext, boolean locator) {
		return null;
	}

	public boolean getNextIndicator() {
		return nextIndicator;
	}

	public boolean getPrevIndicator() {
		return previousIndicator;
	}

	
	public void setValuesForInsertStmt(PreparedStatement stmt,
	        String envId, String row, String delim) throws SQLException,
	        Exception {

		StringParserList columns = new StringParserList(row, delim);

		columns.unstring();

		long startTime = System.currentTimeMillis();

		ColumnDescriptor cd = null;

		for (int i = 0; i < _columnDescriptors.size(); i++) {
			String value = (String) columns.get(i);
			cd = _columnDescriptors.get(i);
			int dataType = cd.getDataType();
			
			// TT wmA SPR 6429 - upper case the value for import
			if ( !SpecialHandling.getInstance().isMixedCase(getTableName(), cd.getDbColumnName()) ) {
				value = value.toUpperCase();
			}
			
			if (cd.isKey() && dataType == 1)
				value = HighValueHandler.convertAsteriskToHV(value, envId);
			
			switch (dataType) {
				case 1: // CHAR
					stmt.setString(i + 1, value);
					break;
				case 3: // DOUBLE
				case 5: // SHORT
					stmt.setObject(i + 1, new Double(value));
					break;
				case 91: // DATE
					stmt.setObject(i + 1, value);
					break;
				default:
					break;
			}
		}
		SqlPW.lap(SqlPW.SQL_IMPORT_PREP_BATCH, startTime);

	}

	public void toStream(StringBuffer sb) {
		sb.append(getNumberOfColumns());
		sb.append(Constants.STAB);
		sb.append(getDDLName());
		sb.append(Constants.STAB);
		sb.append(getTableId());
	}

	public void toStream(IResponse out) {
		StringBuffer sb = new StringBuffer();
		toStream(sb);
		out.print(sb.toString());
	}

	public ColumnDescriptor getColumnDescriptor(String columnName) {
		Object obj = _columnDescriptorsTable.get(columnName.trim());
		if (obj != null)
			return (ColumnDescriptor) obj;

		return null; // Should throw exception ..for now checking for null at
		// calling place

	}

	/** Assumption: Unique column for a tableid and variation in data name */
	HashMap<String, ColumnDescriptor> pointerColumns = null;

	public ColumnDescriptor getPointerColumnFor(String tableId, String variation) {

		if (pointerColumns == null) {
			pointerColumns = new HashMap<String, ColumnDescriptor>();
			for (int i = 0; i < _columnDescriptors.size(); i++) {
				ColumnDescriptor cd = _columnDescriptors
				        .get(i);
				if (!cd.isKey()) {
					ArrayList<String> list = cd.getMetaData()
					        .getAllTableIdNVariations();
					for (int j = 0; j < list.size(); j++)
						pointerColumns.put(list.get(j), cd);
				}
			}
		}

		if (variation == null)
			variation = "";

		return pointerColumns.get(tableId.trim()
		        + variation.trim());
	}

	/** Assumption: Unique column for a tableid and variation in data name */
	HashMap<String, List<ColumnDescriptor>> pointerColumnsList = null;

	public List<ColumnDescriptor> getPointerColumnListFor(String tableId, String variation) {

		if (pointerColumnsList == null) {
			pointerColumnsList = new HashMap<String, List<ColumnDescriptor>>();
			for (int i = 0; i < _columnDescriptors.size(); i++) {
				ColumnDescriptor cd = _columnDescriptors.get(i);
				if (!cd.isKey()) {
					ArrayList<String> list = cd.getMetaData().getAllTableIdNVariations();
					for (int j = 0; j < list.size(); j++){
						List<ColumnDescriptor> cdList = new ArrayList<ColumnDescriptor>();
						if(pointerColumnsList.containsKey(list.get(j)))
							cdList.addAll(pointerColumnsList.get(list.get(j)));
						cdList.add(cd);
						pointerColumnsList.put(list.get(j), cdList);
					}
				}
			}
		}

		if (variation == null)
			variation = "";

		return pointerColumnsList.get(tableId.trim()
		        + variation.trim());
	}

	public boolean hasDecimalColumns(String schema){
		for (int count = 0; count < _columnDescriptors.size(); count++){
			if ( _columnDescriptors.get(count).getDataType()==3)
				return true;
		}
		return false;
	}
	
	private Vector<Row> getPagedRowsNew(Connection conn, Environment environment, TableFilter tableFilter)
	{
		
		Vector<Row> rows = new Vector<Row>();
		ResultSet resultSet = null;
		NamedParameterPreparedStatement pstmt = null;
		
		String view = tableFilter.getView();
		
		boolean isEntireTableView = ( view!=null && view.equalsIgnoreCase(Constants.ENTIRE_TABLE)) ;
		boolean isCommonTable = SpecialHandling.getInstance().isCommonTable(_tableName);
		boolean isSubsetMode = !(isEntireTableView || isCommonTable);
		boolean isNext = tableFilter.isNextPage();
		boolean hasLocator = tableFilter.isLocatorView();
		
		try
		{
			_log.info("TableDescriptor.getPagedRowsNew: getting page for " + getTableName()
					+ ". subset=" + Boolean.toString(isSubsetMode)
					+ " next=" + Boolean.toString(isNext)
					+ " locator=" + Boolean.toString(hasLocator) );
			String sqlString  = getPagingSQL(environment.getSchema(), isSubsetMode, isNext, hasLocator);
			pstmt = new NamedParameterPreparedStatement(conn,sqlString);
			String pagingKey = tableFilter.getPagingKey();
			Map<String, Comparable> keysMap = getPagingKeyMap(environment.getId(), pagingKey);
			Iterator<String> iter = keysMap.keySet().iterator();
			while (iter.hasNext()){
				String param = iter.next();
				Object value = keysMap.get(param);
				pstmt.setObject(param, value);
			}
			resultSet = pstmt.executeQuery();
			rows = hydrateFrom(resultSet, environment.getId(),true, isNext);
			_log.info("TableDescriptor.getPagedRowsNew: " + rows.size() + " rows fetched.");
			
			// TT wmA SPR 4329 - if locator, check for previous rows
			if (hasLocator) {
				_log.info("TableDescriptor.getPagedRowsNew: doing locator previous query.");
				String dbProduct = conn.getMetaData().getDatabaseProductName();
				// If MFE connection, avoid MFE driver bug by reading out result set
				if ( dbProduct.startsWith("XDB") ) {
					try {
						while ( resultSet.next() ) {
							String tmp = resultSet.getString(1);
						}
					} catch ( Exception e ) {
					}
				}
				Utils.closeResultSet(resultSet);
				pstmt.close();
				sqlString = getPagingSQL(environment.getSchema(), isSubsetMode,
						false, false);
				pstmt = new NamedParameterPreparedStatement(conn, sqlString);
				iter = keysMap.keySet().iterator();
				while (iter.hasNext()) {
					String param = iter.next();
					Object value = keysMap.get(param);
					pstmt.setObject(param, value);
				}
				resultSet = pstmt.executeQuery();
				previousIndicator = false;
				if ( resultSet.next() )
					previousIndicator = true;
				// If MFE connection, avoid MFE driver bug by reading out result set
				if ( dbProduct.startsWith("XDB") ) {
					try {
						while ( resultSet.next() ) {
							String tmp = resultSet.getString(1);
						}
					} catch ( Exception e ) {
					}
				}
			}
		} catch (Exception exception) {
			throw WrapperException.wrap(exception);
		} finally {
			Utils.closeResultSet(resultSet);
			if (pstmt!=null)
				pstmt.close();
		}
		return rows;
	}
	
	private Map<String, Comparable> getPagingKeyMap(String envId, String pagingKey) {
		Map<String, Comparable> keyMap = new HashMap<String, Comparable>();
		Vector<ColumnDescriptor> columndescriptors = getKeyColumnDescriptors();
		
		if (pagingKey.indexOf("|") == -1)
		{
			String signlessKey = "";
			int signIndex=0, start = 0;

			while ((signIndex = pagingKey.indexOf('+')) != -1) {
				signlessKey += pagingKey.substring(start, signIndex);
				pagingKey = pagingKey.substring(++signIndex);
			}

			if (pagingKey.length() > 0)
				signlessKey += pagingKey;

			for (int i = 0; i < columndescriptors.size(); i++) 
			{
				ColumnDescriptor cd = columndescriptors.get(i);
				int dataType = cd.getDataType();
				String column = cd.getDbColumnName().toLowerCase();
				
				int columnSize = cd.getColumnSize();

				if (signlessKey.length() <= 0)
					break;

				String tokenString = "";
				tokenString += signlessKey.substring(start, columnSize);
				tokenString = tokenString.trim();

				tokenString = HighValueHandler.convertAsteriskToHV(tokenString,envId);

				if (dataType == Types.CHAR || dataType == Types.VARCHAR ||dataType == Types.DATE ){
					keyMap.put(column, tokenString);
				}  
				else if (dataType == Types.DECIMAL) 
				{
					int decimalDigits = cd.getDecimalDigits();
					
					if (decimalDigits > 0) {
						
						while (tokenString.length() > 0 && tokenString.charAt(0) == '0')
							tokenString = tokenString.substring(1);

						int lengthTkn = tokenString.length();
						String  realString = "", decimalString = "";
						
						if (lengthTkn == 0){
							
							realString = "0";
							decimalString = "0";
							for (int d = 1; d < decimalDigits; d++)
								decimalString += "0";
						} else 	{
							realString = tokenString.substring(0, lengthTkn - decimalDigits);
							decimalString = tokenString.substring(lengthTkn - decimalDigits);
						}
						tokenString = realString + "." + decimalString;
					}
					keyMap.put(column, new Double(tokenString));
				}
				signlessKey = signlessKey.substring(columnSize);
			}
		}
		else
		{
			String[] keys = pagingKey.split("\\|");
			for (int i=0;i<keys.length;i++){
				ColumnDescriptor cd = columndescriptors.get(i);
				String column = cd.getDbColumnName().toLowerCase();
				String key = HighValueHandler.convertAsteriskToHV(keys[i], envId);
				int dataType = cd.getDataType();
				switch (dataType) {
				case 1: // CHAR
				case 91://DATE	
					keyMap.put(column, key);
					break;
				case 3: // DOUBLE
				case 5: // SHORT
					keyMap.put(column, new Double(key));
					break;
				}
			}
		}
		return keyMap;
	}

	public boolean isKeyFieldsInOrder() {
		return keyFieldsInOrder;
	}

	public void setKeyFieldsInOrder(boolean keyFieldsInOrder) {
		this.keyFieldsInOrder = keyFieldsInOrder;
	}
	
	public String parseToMatchOrder(String key, String data){
		
		StringBuffer newConcatKeyData = new StringBuffer();
		Vector<ColumnDescriptor> v = _columnDescriptors;
		
		for (int i = 0; i < v.size(); i++) {
			
			ColumnDescriptor cd = v.get(i);
			int columnSize = cd.getColumnSize();
			String val = null;
			
			if (cd.isKey()) {
				if(key.startsWith("+"))
					columnSize++;
				val = key.substring(0,columnSize);
				key = key.substring(columnSize);
				
			}else{
				if(data.startsWith("+"))
					columnSize++;
				val = data.substring(0,columnSize);
				data = data.substring(columnSize);
			}
			
			newConcatKeyData.append(val);
		}
		return newConcatKeyData.toString();
	}


	public String generateKeyDataSpideRow(String line){
		IOTokenizer tokenizer = new IOTokenizer(line, Constants.STAB);
		StringBuffer key = new StringBuffer();
		StringBuffer data = new StringBuffer();
		Vector<ColumnDescriptor> v = _columnDescriptors;
		
		for (int i = 0; i < v.size(); i++) {
			ColumnDescriptor cd = v.get(i);
			if (cd.isKey()) {
				if(!key.toString().equals(""))
					key.append(Constants.SPIPE);
				key.append(tokenizer.nextToken());
			}else{
				if(!data.toString().equals(""))
					data.append(Constants.SPIPE);
				data.append(tokenizer.nextToken());
			}
		}
		return key.toString()+ Constants.STAB + data.toString();
	}

	// ENH992
	public static String ddlNameToId(String ddlName) {
		if ( ddlName == null || ddlName.length() < 5 )
			return null;
		return ddlName.substring(ddlName.length() - 4, ddlName.length() - 1);
	}

	public boolean isMasterCompanyTable(Environment env, String company, Connection con) {
		
		ResultSet resultSet = null;
		Statement stmt = null;

		try {

			String schema = env.getSchema();
// SHK
			String sql = "SELECT DISTINCT COMPANY_CODE FROM " + schema + "."+_tableName + " WHERE COMPANY_CODE = '" + company + "'";
// SHK
			stmt = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
			resultSet = SqlPW.query(SqlPW.SQL_TBL_CPY, stmt, sql);

			if(resultSet != null){
				if(resultSet.first()){
// SHK
					return false;
// SHK
				}
			}
		} catch (Exception exception) {
			throw WrapperException.wrap(exception);
		} finally {
			Utils.closeResultSet(resultSet);
			Utils.closeStatement(stmt);
		}
// SHK
		return true;
// SHK
	}
}
