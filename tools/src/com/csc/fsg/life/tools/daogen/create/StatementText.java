package com.csc.fsg.life.tools.daogen.create;

import java.text.*;

import com.csc.fsg.life.tools.daogen.entity.*;
import com.csc.fsg.life.tools.daogen.exception.*;

public class StatementText
{
    public static final String INSERT_STMT_BUILD = "String sql = \"INSERT INTO \" + connSchema + insertValues;";
    String INSERT_STMT = ".{0} ({1}) VALUES ({2}) ";

    public static final String SELECT_STMT_BUILD = "String sql = selectColumns + connSchema + selectTable + selectWhere;";
    String SELECT_STMT = "SELECT {0} FROM ";
    String SELECT_STMT_TABLE = ".{0} ";

    public static final String UPDATE_STMT_BUILD = "String sql = \"UPDATE \" + connSchema + updateSets;";
    String UPDATE_STMT = ".{0} SET\" + {1} ";

    public static final String DELETE_STMT_BUILD = "String sql = \"DELETE FROM \" + connSchema + deleteTable + deleteWhere;";
    String DELETE_STMT = ".{0} ";

    String SET_STMT = "{0} = ? ";
    String SET_TIMESTAMP_STMT = "{0} = ? ";
    String COMMA = ",";
    String SEMI_COL = ";";

    String INSERT_METHOD = "";

    String RS_GET_INT = "model.{0}(DAOUtils.getInteger(rs.getInt(\"{1}\")));" ;
    String RS_GET_DOUBLE = "model.{0}(DAOUtils.getDouble(rs.getDouble(\"{1}\")));" ;
    String RS_GET_STRING = "model.{0}(DAOUtils.getString(rs.getString(\"{1}\")));" ;
    String RS_GET_STRING_NO_TRIM = "model.{0}(rs.getString(\"{1}\"));" ;
    String RS_GET_TIMESTAMP = "model.{0}(rs.getTimestamp(\"{1}\"));" ;
    String RS_GET_DATE = "model.{0}(rs.getDate(\"{1}\"));" ;
    String RS_GET_TIME = "model.{0}(rs.getTime(\"{1}\"));" ;
    String RS_GET_BYTES = "model.{0}(rs.getBytes(\"{1}\"));" ;
	//String RS_GET_LONG = "model.{0}(rs.getLong(\"{1}\"));" ;
	String RS_GET_LONG = "model.{0}(DAOUtils.getLong(rs.getLong(\"{1}\")));" ;	

    String OBJECT_DECLARE = "{0} model = new {0}();";

    public static final String RS_NEXT = "while(rs.next()) { ";
    public static final String RS_CLOSE = "rs.close(); ";

    public static final String CONN_SCHEMA_STMT = "String connSchema = aString;";
	//Get the schema name from the ConnectionManager-----Skumar37
	public static final String CONN_SCHEMA_STMT2 = "String connSchema = ConnMgrFactory.getConnMgr().getSchema();";  //skumar37
    public static final String CONN_MGR_STMT = "ConnMgr cm = (ConnMgr)ConnMgrFactory.getConnMgr();";
    public static final String CONN_GET_CONN_STMT = "Connection aConnection = cm.getConnection();";
    public static final String CONN_RELEASE_CONN_STMT = "catch (SQLException e) {" +
                                                        EntityConstants.NEW_LINE +
                                                        EntityConstants.CODE_START_TAB +
                                                        "    throw e;" +
                                                        EntityConstants.NEW_LINE +
                                                        EntityConstants.CODE_START_TAB + "}" +
                                                        EntityConstants.NEW_LINE +
                                                        EntityConstants.CODE_START_TAB + "finally {" +
                                                        EntityConstants.NEW_LINE +
                                                        EntityConstants.CODE_START_TAB +
                                                        "    cm.releaseConnection(aConnection);" +
                                                        EntityConstants.NEW_LINE +
                                                        EntityConstants.CODE_START_TAB + "}";

    public static final String PSTMT_CREATE = "PreparedStatement prepStmt = aConnection.prepareStatement(sql);";
    public static final String PSTMT_EXEC_UPDATE = "result = prepStmt.executeUpdate();";
    public static final String PSTMT_EXEC = "result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);";
    public static final String PSTMT_EXEC_QUERY = "rs = prepStmt.executeQuery();";
    public static final String PSTMT_CLOSE = "prepStmt.close();";

    // Stored procedure support
    String CS_GET_INT = "model.{0}(new Integer(callStmt.getInt({1})));";
    String CS_GET_SMALLINT = "model.{0}(new Integer(callStmt.getShort({1})));" ;
    String CS_GET_DOUBLE = "model.{0}(new Double(callStmt.getBigDecimal({1}).doubleValue()));" ;
    String CS_GET_STRING = "model.{0}(callStmt.getString({1}));" ;
    String CS_GET_STRING_NO_TRIM = "model.{0}(callStmt.getString({1}));" ;
    String CS_GET_TIMESTAMP = "model.{0}(callStmt.getTimestamp({1}));" ;
    String CS_GET_DATE = "model.{0}(callStmt.getDate({1}));" ;
    String CS_GET_TIME = "model.{0}(callStmt.getTime({1}));" ;
    String CS_GET_BYTES = "model.{0}(callStmt.getBytes({1}));" ;

    public static final String CSTMT_CREATE = "CallableStatement callStmt = aConnection.prepareCall(sql);";
    public static final String CSTMT_EXEC = "callStmt.execute();";
    public static final String CSTMT_CLOSE = "callStmt.close();";

    String CSTMT_SET_INT_CB = "callStmt.setInt({0}, a{1}.{2}.intValue());";
    String CSTMT_SET_DOUBLE_CB = "callStmt.setDouble({0}, a{1}.{2}.doubleValue());";
    String CSTMT_SET_STRING_CB = "callStmt.setString({0}, a{1}.{2}); ";
    String CSTMT_SET_STRING_JUSTIFY_CB = "callStmt.setString({0}, DAOUtils.getJustifiedString(a{1}.{2}, {3})); ";
    String CSTMT_SET_DATE_CB = "callStmt.setDate({0}, a{1}.{2});";

    String PSTMT_SET_INT_CB = "if (a{0}.{1} == null) " + EntityConstants.NEW_LINE +
                              EntityConstants.TRY_TAB + "    prepStmt.setInt({2}, DAOUtils.getDefaultInteger());" + EntityConstants.NEW_LINE +
                              EntityConstants.TRY_TAB + "else " + EntityConstants.NEW_LINE +
                              EntityConstants.TRY_TAB + "    prepStmt.setInt({3}, a{4}.{5}.intValue()); " + EntityConstants.NEW_LINE;
                              
	String PSTMT_SET_LONG_CB = "if (a{0}.{1} == null) " + EntityConstants.NEW_LINE +
							  EntityConstants.TRY_TAB + "    prepStmt.setLong({2}, DAOUtils.getDefaultLong());" + EntityConstants.NEW_LINE +
							  EntityConstants.TRY_TAB + "else " + EntityConstants.NEW_LINE +
							  EntityConstants.TRY_TAB + "    prepStmt.setLong({3}, a{4}.{5}.longValue()); " + EntityConstants.NEW_LINE;
                              

    String PSTMT_SET_DOUBLE_CB = "if (a{0}.{1} == null) " + EntityConstants.NEW_LINE +
                                 EntityConstants.TRY_TAB + "    prepStmt.setDouble({2}, DAOUtils.getDefaultDouble());" + EntityConstants.NEW_LINE +
                                 EntityConstants.TRY_TAB + "else " + EntityConstants.NEW_LINE +
                                 EntityConstants.TRY_TAB + "    prepStmt.setDouble({3}, a{4}.{5}.doubleValue()); " + EntityConstants.NEW_LINE;

    String PSTMT_SET_STRING_JUSTIFY_CB = "if (a{0}.{1} == null) " + EntityConstants.NEW_LINE +
                                 EntityConstants.TRY_TAB + "    prepStmt.setNull({2}, Types.VARCHAR);" + EntityConstants.NEW_LINE +
                                 EntityConstants.TRY_TAB + "else " + EntityConstants.NEW_LINE +
                                 EntityConstants.TRY_TAB + "    prepStmt.setString({3}, DAOUtils.getJustifiedString(a{4}.{5}, {6})); " + EntityConstants.NEW_LINE;

    String PSTMT_SET_STRING_JUSTIFY_UPPER_CB = "if (a{0}.{1} == null) " + EntityConstants.NEW_LINE +
                                 EntityConstants.TRY_TAB + "    prepStmt.setNull({2}, Types.VARCHAR);" + EntityConstants.NEW_LINE +
                                 EntityConstants.TRY_TAB + "else " + EntityConstants.NEW_LINE +
                                 EntityConstants.TRY_TAB + "    prepStmt.setString({3}, DAOUtils.getJustifiedString(a{4}.{5}.toUpperCase(), {6})); " + EntityConstants.NEW_LINE;

    String PSTMT_SET_STRING_CB = "if (a{0}.{1} == null) " + EntityConstants.NEW_LINE +
                                 EntityConstants.TRY_TAB + "    prepStmt.setNull({2}, Types.VARCHAR);" + EntityConstants.NEW_LINE +
                                 EntityConstants.TRY_TAB + "else " + EntityConstants.NEW_LINE +
                                 EntityConstants.TRY_TAB + "    prepStmt.setString({3}, a{4}.{5}); " + EntityConstants.NEW_LINE;

    String PSTMT_SET_STRING_UPPER_CB = "if (a{0}.{1} == null) " + EntityConstants.NEW_LINE +
                                 EntityConstants.TRY_TAB + "    prepStmt.setNull({2}, Types.VARCHAR);" + EntityConstants.NEW_LINE +
                                 EntityConstants.TRY_TAB + "else " + EntityConstants.NEW_LINE +
                                 EntityConstants.TRY_TAB + "    prepStmt.setString({3}, a{4}.{5}.toUpperCase()); " + EntityConstants.NEW_LINE;

    String PSTMT_SET_TIMESTAMP_CB = "if (a{0}.{1} == null) " + EntityConstants.NEW_LINE +
                                    EntityConstants.TRY_TAB + "    prepStmt.setNull({2}, Types.TIMESTAMP);" + EntityConstants.NEW_LINE +
                                    EntityConstants.TRY_TAB + "else " + EntityConstants.NEW_LINE +
                                    EntityConstants.TRY_TAB + "    prepStmt.setTimestamp({3}, a{4}.{5}); " + EntityConstants.NEW_LINE;

    String PSTMT_SET_NEW_TIMESTAMP_CB = "prepStmt.setTimestamp({3}, new Timestamp(System.currentTimeMillis())); " + EntityConstants.NEW_LINE;

    String PSTMT_SET_DATE_CB = "if (a{0}.{1} == null) " + EntityConstants.NEW_LINE +
                               EntityConstants.TRY_TAB + "    prepStmt.setNull({2}, Types.DATE);" + EntityConstants.NEW_LINE +
                               EntityConstants.TRY_TAB + "else " + EntityConstants.NEW_LINE +
                               EntityConstants.TRY_TAB + "    prepStmt.setDate({3}, a{4}.{5}); " + EntityConstants.NEW_LINE;

    String PSTMT_SET_TIME_CB = "if (a{0}.{1} == null) " + EntityConstants.NEW_LINE +
                               EntityConstants.TRY_TAB + "    prepStmt.setNull({2}, Types.TIME);" + EntityConstants.NEW_LINE +
                               EntityConstants.TRY_TAB + "else " + EntityConstants.NEW_LINE +
                               EntityConstants.TRY_TAB + "    prepStmt.setTime({3}, a{4}.{5}); " + EntityConstants.NEW_LINE;

    String PSTMT_SET_BYTE_ARRAY_CB = "if (a{0}.{1} == null) " + EntityConstants.NEW_LINE +
                                     EntityConstants.TRY_TAB + "    prepStmt.setNull({2}, Types.LONGVARCHAR);" + EntityConstants.NEW_LINE +
                                     EntityConstants.TRY_TAB + "else " + EntityConstants.NEW_LINE +
                                     EntityConstants.TRY_TAB + "    prepStmt.setBytes({3}, a{4}.{5}); " + EntityConstants.NEW_LINE;

    String PSTMT_SET_KEY_INIT_INT_CB = "a{0}.{1}(null);";
    String PSTMT_SET_KEY_INIT_DOUBLE_CB = "a{0}.{1}(null);";
    String PSTMT_SET_KEY_INIT_STRING_CB = "a{0}.{1}(null);";
    String PSTMT_SET_KEY_INIT_TIMESTAMP_CB = "a{0}.{1}(null);";
    String PSTMT_SET_KEY_INIT_DATE_CB = "a{0}.{1}(null);";
    String PSTMT_SET_KEY_INIT_TIME_CB = "a{0}.{1}(null);";
    String PSTMT_SET_KEY_INIT_BYTE_ARRAY_CB = "a{0}.{1}(null);";
	String PSTMT_SET_KEY_INIT_LONG_CB = "a{0}.{1}(null);";    

    String justifyColumnsString = "";
    String doNotTrimColumnsString = "";

    public StatementText()
        throws SrcGenBaseException
    {
        justifyColumnsString = PropertyLoader.getInstance().getProperty("JustifyColumns");
        doNotTrimColumnsString = PropertyLoader.getInstance().getProperty("DoNotTrim");
    }


    public String createDeclareObjectString(String className)
    {
        return MessageFormat.format(OBJECT_DECLARE,new Object[] {className} );
    }

    public String createRSSetString(ColumnHolder holder)
        throws SrcGenBaseException
    {
        String setterMethodCall = createSetterMethodCall(holder);
        if (holder.var_type.equals("Integer"))
            return MessageFormat.format("    " + this.RS_GET_INT, new Object[] {setterMethodCall, holder.column_name} );
        else if (holder.var_type.equals("Double"))
            return MessageFormat.format("    " + this.RS_GET_DOUBLE, new Object[] {setterMethodCall, holder.column_name} );
        else if (holder.var_type.equals("String")) {
            if (doNotTrimColumnsString != null
            &&  doNotTrimColumnsString.indexOf("," + holder.column_name + ",") != -1)
	            return MessageFormat.format("    " + this.RS_GET_STRING_NO_TRIM, new Object[] {setterMethodCall, holder.column_name} );
			else
            return MessageFormat.format("    " + this.RS_GET_STRING, new Object[] {setterMethodCall, holder.column_name} );
        }
        else if (holder.var_type.equals("Timestamp"))
            return MessageFormat.format("    " + this.RS_GET_TIMESTAMP, new Object[] {setterMethodCall, holder.column_name} );
        else if (holder.var_type.equals("Date"))
            return MessageFormat.format("    " + this.RS_GET_DATE, new Object[] {setterMethodCall, holder.column_name} );
        else if (holder.var_type.equals("Time"))
            return MessageFormat.format("    " + this.RS_GET_TIME, new Object[] {setterMethodCall, holder.column_name} );
        else if (holder.var_type.equals("byte[]"))
            return MessageFormat.format("    " + this.RS_GET_BYTES, new Object[] {setterMethodCall, holder.column_name} );
		else if (holder.var_type.equals("Long"))
			return MessageFormat.format("    " + this.RS_GET_LONG, new Object[] {setterMethodCall, holder.column_name} );
        else
            throw new SrcGenBaseException("Type " + holder.column_type + " not Supported");
    }

    public String createCallStmtSetString(ColumnHolder holder, int pos)
        throws SrcGenBaseException
    {
        String index = String.valueOf(pos);
        String setterMethodCall = createSetterMethodCall(holder);
        if (holder.column_type.startsWith("CHAR"))
        {
			if (doNotTrimColumnsString != null &&
		        	doNotTrimColumnsString.indexOf("," + holder.column_name + ",") != -1)
		        return MessageFormat.format(CS_GET_STRING_NO_TRIM, new Object[] {setterMethodCall, index} );
			else
                return MessageFormat.format(CS_GET_STRING, new Object[] {setterMethodCall, index} );
		}
		else if (holder.column_type.startsWith("SM"))
			return MessageFormat.format(CS_GET_SMALLINT, new Object[] {setterMethodCall, index} );
		else if (holder.column_type.startsWith("INT"))
			return MessageFormat.format(CS_GET_INT, new Object[] {setterMethodCall, index} );
		else if (holder.column_type.startsWith("DEC"))
            return MessageFormat.format(CS_GET_DOUBLE, new Object[] {setterMethodCall, index} );
        else if (holder.column_type.startsWith("DATE"))
            return MessageFormat.format(CS_GET_DATE, new Object[] {setterMethodCall, index} );
        else
            throw new SrcGenBaseException("Type " + holder.column_type + " not Supported");
    }

    /**
     * columns seperated by comma,values sepearted by comma
     * ex:  order_num,name   OrderModel.orderNum,OrderModel.name,
     * @param tableName
     * @param columns
     * @param values
     * @return
     */
    public String getInsertSQL(String tableName,
                               String columns,
                               String values)
    {
        return "String insertValues = \"" +
        MessageFormat.format(INSERT_STMT, new Object[] {tableName, columns, values}) + "\";";
    }

    public String getSelectSQL(String columns)
    {
        return "String selectColumns = \"" +
        MessageFormat.format(SELECT_STMT, new Object[] {columns}) + "\";";
    }

    public String getSelectTableSQL(String tableName)
    {
        return "String selectTable = \"" +
        MessageFormat.format(SELECT_STMT_TABLE, new Object[] {tableName}) + "\";";
    }

    public String getUpdateSQL(String tableName,
                               String sets)
    {
        return "String updateSets = \"" +
        MessageFormat.format(UPDATE_STMT, new Object[] {tableName, sets}) + "\";";
    }

    public String getDeleteSQL(String tableName)
    {
        return "String deleteTable = \"" +
        MessageFormat.format(DELETE_STMT, new Object[] {tableName}) + "\";";
    }

    private String getPrepStmtSetIntCodeBlock(String valClassName,
											  ColumnHolder holder,
                                              int position)
    {
        String pos = Integer.toString(position);
        String getterMethodCall = createGetterMethodCall(holder);
        Object[] o = {valClassName,getterMethodCall,pos,pos,valClassName,getterMethodCall };

        return MessageFormat.format(PSTMT_SET_INT_CB,o );
    }

    private String getCallStmtSetIntCodeBlock(String valClassName,
											  ColumnHolder holder,
                                              int position)
    {
        String pos = Integer.toString(position);
        String getterMethodCall = createGetterMethodCall(holder);
        Object[] o = {pos,valClassName,getterMethodCall};

        return MessageFormat.format(CSTMT_SET_INT_CB,o );
    }

    private String getPrepStmtSetDoubleCodeBlock(String valClassName,
												 ColumnHolder holder,
                                                 int position)
    {
        String pos = Integer.toString(position);
        String getterMethodCall = createGetterMethodCall(holder);
        Object[] o = {valClassName,getterMethodCall,pos,pos,valClassName,getterMethodCall };

        return MessageFormat.format(PSTMT_SET_DOUBLE_CB,o );
    }
    
	private String getPrepStmtSetLongCodeBlock(String valClassName,
												 ColumnHolder holder,
												 int position)
	{
		String pos = Integer.toString(position);
		String getterMethodCall = createGetterMethodCall(holder);
		Object[] o = {valClassName,getterMethodCall,pos,pos,valClassName,getterMethodCall };

		return MessageFormat.format(PSTMT_SET_LONG_CB,o );
	}
    

    private String getCallStmtSetDoubleCodeBlock(String valClassName,
												 ColumnHolder holder,
                                                 int position)
    {
        String pos = Integer.toString(position);
        String getterMethodCall = createGetterMethodCall(holder);
        Object[] o = {pos,valClassName,getterMethodCall };

        return MessageFormat.format(CSTMT_SET_DOUBLE_CB,o );
    }

    private String getPrepStmtSetStringJustifyCodeBlock(String valClassName,
														ColumnHolder holder,
                                                        int position)
    {
        String pos = Integer.toString(position);
        String size = Integer.toString(holder.var_size);
        String getterMethodCall = createGetterMethodCall(holder);
        Object[] o = {valClassName,getterMethodCall,pos,pos,valClassName,getterMethodCall,size };

        return MessageFormat.format(PSTMT_SET_STRING_JUSTIFY_CB,o );
    }

    private String getPrepStmtSetStringJustifyUpperCodeBlock(String valClassName,
														ColumnHolder holder,
                                                        int position)
    {
        String pos = Integer.toString(position);
        String size = Integer.toString(holder.var_size);
        String getterMethodCall = createGetterMethodCall(holder);
        Object[] o = {valClassName,getterMethodCall,pos,pos,valClassName,getterMethodCall,size };

        return MessageFormat.format(PSTMT_SET_STRING_JUSTIFY_UPPER_CB,o );
    }

    private String getPrepStmtSetStringCodeBlock(String valClassName,
                                                 ColumnHolder holder,
                                                 int position)
    {
        String pos = Integer.toString(position);
        String getterMethodCall = createGetterMethodCall(holder);
        Object[] o = {valClassName,getterMethodCall,pos,pos,valClassName,getterMethodCall };

        return MessageFormat.format(PSTMT_SET_STRING_CB,o );
    }

    private String getPrepStmtSetStringUpperCodeBlock(String valClassName,
                                                 ColumnHolder holder,
                                                 int position)
    {
        String pos = Integer.toString(position);
        String getterMethodCall = createGetterMethodCall(holder);
        Object[] o = {valClassName,getterMethodCall,pos,pos,valClassName,getterMethodCall };

        return MessageFormat.format(PSTMT_SET_STRING_UPPER_CB,o );
    }

    private String getCallStmtSetStringCodeBlock(String valClassName,
                                                 ColumnHolder holder,
                                                 int position)
    {
        String pos = Integer.toString(position);
        String getterMethodCall = createGetterMethodCall(holder);
        Object[] o = {pos,valClassName,getterMethodCall };

        return MessageFormat.format(CSTMT_SET_STRING_CB,o );
    }

    private String getCallStmtSetStringJustifyCodeBlock(String valClassName,
														ColumnHolder holder,
                                                        int position)
    {
        String pos = Integer.toString(position);
        String size = Integer.toString(holder.var_size);
        String getterMethodCall = createGetterMethodCall(holder);
        Object[] o = {pos, valClassName,getterMethodCall, size};

        return MessageFormat.format(CSTMT_SET_STRING_JUSTIFY_CB,o );
    }

    private String getPrepStmtSetTimestampCodeBlock(String valClassName,
                                                    ColumnHolder holder,
                                                    int position)
    {
        String pos = Integer.toString(position);
        String getterMethodCall = createGetterMethodCall(holder);
        Object[] o = {valClassName,getterMethodCall,pos,pos,valClassName,getterMethodCall };

        return MessageFormat.format(PSTMT_SET_TIMESTAMP_CB,o );
    }

    private String getPrepStmtSetNewTimestampCodeBlock(String valClassName,
                                                       ColumnHolder holder,
                                                       int position)
    {
        String pos = Integer.toString(position);
        String getterMethodCall = createGetterMethodCall(holder);
        Object[] o = {valClassName,getterMethodCall,pos,pos,valClassName,getterMethodCall };

        return MessageFormat.format(PSTMT_SET_NEW_TIMESTAMP_CB,o );
    }

    private String getPrepStmtSetDateCodeBlock(String valClassName,
                                               ColumnHolder holder,
                                               int position)
    {
        String pos = Integer.toString(position);
        String getterMethodCall = createGetterMethodCall(holder);
        Object[] o = {valClassName,getterMethodCall,pos,pos,valClassName,getterMethodCall };

        return MessageFormat.format(PSTMT_SET_DATE_CB,o );
    }

    private String getCallStmtSetDateCodeBlock(String valClassName,
                                               ColumnHolder holder,
                                               int position)
    {
        String pos = Integer.toString(position);
        String getterMethodCall = createGetterMethodCall(holder);
        Object[] o = {pos,valClassName,getterMethodCall };

        return MessageFormat.format(CSTMT_SET_DATE_CB,o );
    }

    private String getPrepStmtSetTimeCodeBlock(String valClassName,
                                               ColumnHolder holder,
                                               int position)
    {
        String pos = Integer.toString(position);
        String getterMethodCall = createGetterMethodCall(holder);
        Object[] o = {valClassName,getterMethodCall,pos,pos,valClassName,getterMethodCall };

        return MessageFormat.format(PSTMT_SET_TIME_CB,o );
    }

    private String getPrepStmtSetByteArrayCodeBlock(String valClassName,
                                                    ColumnHolder holder,
                                                    int position)
    {
        String pos = Integer.toString(position);
        String getterMethodCall = createGetterMethodCall(holder);
        Object[] o = {valClassName,getterMethodCall,pos,pos,valClassName,getterMethodCall };

        return MessageFormat.format(PSTMT_SET_BYTE_ARRAY_CB,o );
    }

    private String getCreateInitKeyIntCode(String valClassName,
                                           ColumnHolder holder)
    {
        String setterMethodCall = createSetterMethodCall(holder);
        Object[] o = {valClassName, setterMethodCall};

        return MessageFormat.format(PSTMT_SET_KEY_INIT_INT_CB,o );
    }

    private String getCreateInitKeyDoubleCode(String valClassName,
                                              ColumnHolder holder)
    {
        String setterMethodCall = createSetterMethodCall(holder);
        Object[] o = {valClassName, setterMethodCall};

        return MessageFormat.format(PSTMT_SET_KEY_INIT_DOUBLE_CB,o );
    }
    
	private String getCreateInitKeyLongCode(String valClassName,
											  ColumnHolder holder)
	{
		String setterMethodCall = createSetterMethodCall(holder);
		Object[] o = {valClassName, setterMethodCall};

		return MessageFormat.format(PSTMT_SET_KEY_INIT_LONG_CB,o );
	}
    

    private String getCreateInitKeyStringCode(String valClassName,
                                              ColumnHolder holder)
    {
        String setterMethodCall = createSetterMethodCall(holder);
        Object[] o = {valClassName, setterMethodCall};

        return MessageFormat.format(PSTMT_SET_KEY_INIT_STRING_CB,o );
    }

    private String getCreateInitKeyTimestampCode(String valClassName,
                                                 ColumnHolder holder)
    {
        String setterMethodCall = createSetterMethodCall(holder);
        Object[] o = {valClassName, setterMethodCall};

        return MessageFormat.format(PSTMT_SET_KEY_INIT_TIMESTAMP_CB,o );
    }

    private String getCreateInitKeyByteArrayCode(String valClassName,
                                                 ColumnHolder holder)
    {
        String setterMethodCall = createSetterMethodCall(holder);
        Object[] o = {valClassName, setterMethodCall};

        return MessageFormat.format(PSTMT_SET_KEY_INIT_BYTE_ARRAY_CB,o );
    }

    private String getCreateInitKeyDateCode(String valClassName,
                                            ColumnHolder holder)
    {
        String setterMethodCall = createSetterMethodCall(holder);
        Object[] o = {valClassName, setterMethodCall};

        return MessageFormat.format(PSTMT_SET_KEY_INIT_DATE_CB,o );
    }

    private String getCreateInitKeyTimeCode(String valClassName,
                                            ColumnHolder holder)
    {
        String setterMethodCall = createSetterMethodCall(holder);
        Object[] o = {valClassName, setterMethodCall};

        return MessageFormat.format(PSTMT_SET_KEY_INIT_TIME_CB,o );
    }

    public String getPrepStmtSetCodedBlock(String valClassName,
                                           ColumnHolder holder,
                                           int position,
                                           boolean hasChangedMethod)
        throws SrcGenBaseException
    {
        if (hasChangedMethod
        &&  holder.column_name.equalsIgnoreCase("TIME_STAMP")) {
            return this.getPrepStmtSetTimestampCodeBlock(valClassName, holder, position);
        }

        return this.getPrepStmtSetCodedBlock(valClassName, holder, position);
    }

    public String getPrepStmtSetCodedBlock(String valClassName,
                                           ColumnHolder holder,
                                           int position)
        throws SrcGenBaseException
    {
        return this.getPrepStmtSetCodedBlock(valClassName, holder, position, false, false);
    }

    public String getPrepStmtSetCodedBlock(String valClassName,
                                           ColumnHolder holder,
                                           int position,
                                           boolean hasChangedMethod,
                                           boolean upperCase)
        throws SrcGenBaseException
    {
        if (hasChangedMethod
        &&  holder.column_name.equalsIgnoreCase("TIME_STAMP")) {
            return this.getPrepStmtSetTimestampCodeBlock(valClassName, holder, position);
        }

        if (holder.var_type.equals("Integer")) {
            return this.getPrepStmtSetIntCodeBlock(valClassName, holder, position);
        }
        else if (holder.var_type.equals("Double")) {
            return this.getPrepStmtSetDoubleCodeBlock(valClassName, holder, position);
			}
        else if (holder.var_type.equals("String")) {
            if (justifyColumnsString != null
            &&  justifyColumnsString.indexOf("," + holder.column_name + ",") != -1) {
                if (upperCase)
                    return this.getPrepStmtSetStringJustifyUpperCodeBlock(valClassName, holder, position);
                else
                    return this.getPrepStmtSetStringJustifyCodeBlock(valClassName, holder, position);
            } else {
                if (upperCase)
                    return this.getPrepStmtSetStringUpperCodeBlock(valClassName, holder, position);
                else
                    return this.getPrepStmtSetStringCodeBlock(valClassName, holder, position);
            }
        }
        else if (holder.var_type.equals("Timestamp")) {
            if (holder.column_name.equalsIgnoreCase("TIME_STAMP"))
                return this.getPrepStmtSetNewTimestampCodeBlock(valClassName, holder, position);
            else
                return this.getPrepStmtSetTimestampCodeBlock(valClassName, holder, position);
        }
        else if (holder.var_type.equals("Date")) {
            return this.getPrepStmtSetDateCodeBlock(valClassName, holder, position);
        }
        else if (holder.var_type.equals("Time")) {
            return this.getPrepStmtSetTimeCodeBlock(valClassName, holder, position);
        }
        else if (holder.var_type.equals("byte[]")) {
            return this.getPrepStmtSetByteArrayCodeBlock(valClassName, holder, position);
        }
        else if (holder.var_type.equals("Long")){
			return this.getPrepStmtSetLongCodeBlock(valClassName, holder, position);
        }
        else
            throw new SrcGenBaseException("Type " + holder.var_type + " not Supported");
    }

    public String getCallStmtSetCodedBlock(String valClassName,
                                           ColumnHolder holder,
                                           int position)
        throws SrcGenBaseException
    {
        if (holder.var_type.equals("Integer"))
            return getCallStmtSetIntCodeBlock(valClassName, holder, position);
        else if (holder.var_type.equals("Double"))
            return getCallStmtSetDoubleCodeBlock(valClassName, holder, position);
        else if (holder.var_type.equals("String")) {
            if (justifyColumnsString != null
            &&  justifyColumnsString.indexOf("," + holder.column_name + ",") != -1)
                return getCallStmtSetStringJustifyCodeBlock(valClassName, holder, position);
            else
            	return getCallStmtSetStringCodeBlock(valClassName, holder, position);
        } else if (holder.var_type.equals("Date"))
            return getCallStmtSetDateCodeBlock(valClassName, holder, position);
        else
            throw new SrcGenBaseException("Type " + holder.var_type + " not Supported");
    }

    public String getInitializeKeyDataCode(String valClassName,
                                           ColumnHolder holder)
        throws SrcGenBaseException
    {
        if (holder.var_type.equals("Integer")) {
            return this.getCreateInitKeyIntCode(valClassName, holder);
        }
        else if (holder.var_type.equals("Double")) {
            return this.getCreateInitKeyDoubleCode(valClassName, holder);
        }
        else if (holder.var_type.equals("String")) {
            return this.getCreateInitKeyStringCode(valClassName, holder);
        }
        else if (holder.var_type.equals("Timestamp")) {
            return this.getCreateInitKeyTimestampCode(valClassName, holder);
        }
        else if (holder.var_type.equals("Date")) {
            return this.getCreateInitKeyDateCode(valClassName, holder);
        }
        else if (holder.var_type.equals("Time")) {
            return this.getCreateInitKeyTimeCode(valClassName, holder);
        }
        else if (holder.var_type.equals("byte[]")) {
            return this.getCreateInitKeyByteArrayCode(valClassName, holder);
        }
		else if (holder.var_type.equals("Long")) {
			return this.getCreateInitKeyLongCode(valClassName, holder);
		}
        else
            throw new SrcGenBaseException("Type " + holder.var_type + " not Supported");
    }

    public String createSqlSetStmt(ColumnHolder holder)
    {
        if (holder.var_type.equals("Timestamp"))
            return  MessageFormat.format(this.SET_TIMESTAMP_STMT, new Object[]{holder.column_name});

        return  MessageFormat.format(this.SET_STMT, new Object[]{holder.column_name});
    }

    public String createGetterMethodCall(ColumnHolder holder)
    {
		String varName = holder.getStringVarName();
        return  "get" + Character.toUpperCase(varName.charAt(0)) + varName.substring(1) + "()";
    }

    public String createSetterMethodCall(ColumnHolder holder)
    {
		String varName = holder.getStringVarName();
        return  "set" + Character.toUpperCase(varName.charAt(0)) + varName.substring(1);
    }
}
