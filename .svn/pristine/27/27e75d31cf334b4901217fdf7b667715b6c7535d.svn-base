package com.csc.fsg.life.tools.daogen.create;

import java.io.*;
import java.sql.*;
import java.util.*;

import com.csc.fsg.life.tools.daogen.exception.*;

public class DBAccess 
{
    private static Connection connection = null;   
    private static String schema = null;
    
    public DBAccess() {
    }
    
    public static Connection getConnection(String driver, String dburl, String userid, String password, String schema)
        throws SQLException,
               SrcGenBaseException,
               IOException 
    {
        if ( connection != null ) {
            return connection;
        }
        else {
            Connection con = null;
            
			/*
			//getting the properties
            String driver = PropertyLoader.getInstance().getProperty("DataBase.JDBCDriver");
            if (driver == null)
                throw new SrcGenBaseException("Missing property 'DataBase.JDBCDriver' in SourceGenerator.properties file");
            String dburl = PropertyLoader.getInstance().getProperty("DataBase.url");
            if (dburl == null)
                throw new SrcGenBaseException("Missing property 'DataBase.url' in SourceGenerator.properties file");
            String userid = PropertyLoader.getInstance().getProperty("DataBase.userid");
            if (userid == null)
                throw new SrcGenBaseException("Missing property 'DataBase.userid' property in SourceGenerator.properties file");
            String password = PropertyLoader.getInstance().getProperty("DataBase.password");
            if (password==null)
                throw new SrcGenBaseException("Missing property 'DataBase.password' property in SourceGenerator.properties file");
            schema = PropertyLoader.getInstance().getProperty("DataBase.schema");
            if (schema==null)
                throw new SrcGenBaseException("Missing property 'DataBase.password' property in SourceGenerator.properties file");
            */
            try {
                //creating connection
                Class.forName(driver);
                con = DriverManager.getConnection(dburl, userid, password);
                String s = dburl + "," + userid + "," + password;
                if (con == null)
                    throw new SrcGenBaseException("Error in creating DBConnection. Make sure your DBAccess properties are correct." +
                    "if correct there may be other problem in Accessing given Database ");
            }
            catch (ClassNotFoundException cnf ) {
                throw new SrcGenBaseException("Class Not Found" + driver);
                
            }
            
            connection = con;
            return con;
        }
    }
    
	public static Connection getConnection()
        throws SQLException,
               SrcGenBaseException,
               IOException 
    {
		// getting the properties
		String driver = PropertyLoader.getInstance().getProperty("DataBase.JDBCDriver");
		if (driver == null)
			throw new SrcGenBaseException("Missing property 'DataBase.JDBCDriver' in SourceGenerator.properties file");
		String dburl = PropertyLoader.getInstance().getProperty("DataBase.url");
		if (dburl == null)
			throw new SrcGenBaseException("Missing property 'DataBase.url' in SourceGenerator.properties file");
		String userid = PropertyLoader.getInstance().getProperty("DataBase.userid");
		if (userid == null)
			throw new SrcGenBaseException("Missing property 'DataBase.userid' property in SourceGenerator.properties file");
		String password = PropertyLoader.getInstance().getProperty("DataBase.password");
		if (password==null)
			throw new SrcGenBaseException("Missing property 'DataBase.password' property in SourceGenerator.properties file");
		schema = PropertyLoader.getInstance().getProperty("DataBase.schema");
		if (schema==null)
			throw new SrcGenBaseException("Missing property 'DataBase.password' property in SourceGenerator.properties file");
		
		return getConnection(driver, dburl, userid, password, schema);
	}
	
    public static ResultSetMetaData getColumnMetaDataFromSQL(String sql)
        throws SQLException,
               SrcGenBaseException,
               IOException 
    {
        ResultSetMetaData metaData = null;
        Connection con = getConnection();
        Statement stmt = con.createStatement();
        stmt.execute("set current sqlid = '"+schema+"'");
        
        PreparedStatement pstmt = con.prepareStatement(sql);
        metaData = pstmt.getMetaData();
        
        return metaData;
    }
    
    
    public static ResultSetMetaData getColumnMetaData(String tableName)
        throws SQLException,
               SrcGenBaseException,
               IOException 
    {
        Connection conn = getConnection();
        return getColumnMetaData(tableName, conn);
    }
    
	 public static ResultSetMetaData getColumnMetaData(String tableName, Connection conn)
        throws SQLException,
               SrcGenBaseException,
               IOException 
    {
        ResultSetMetaData metaData = null;
        String sql = "select * from " + tableName + " where 1 = 0";
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql);
        metaData = rs.getMetaData();
        return metaData;
    }
	
    public static ArrayList<String> getPrimaryKeys(String connSchema, String tableName)
        throws SQLException,
               SrcGenBaseException,
               IOException 
    {
        ResultSetMetaData metaData = null;
        Connection con = getConnection();
        DatabaseMetaData dbmd = con.getMetaData();
		String pkeys = "";
		try
		{
			ResultSet rs = dbmd.getPrimaryKeys(null, connSchema, tableName);
			ArrayList<String> primaryKeys = new ArrayList<String>();
			int i = 4;  // Fourth string is column name.
			while (rs.next())
			{
                                // Used index to work around bug in IBM DB2 8.1.6
				String nextCol = rs.getString(i);
				//String nextCol = rs.getString("COLUMN_NAME");
				pkeys += nextCol;
				pkeys += ", ";
				primaryKeys.add(nextCol);
			}
			return primaryKeys;
		}
		catch(SQLException e)
		{
			System.out.println("Exception getting primary keys for table: " +
							   connSchema + "." + tableName + " ... primary keys successful: " + pkeys);
			throw e;
		}
    }
    
    public static ArrayList<ColumnHolder> createColumnHolders(ResultSetMetaData metaData)
        throws SQLException,
               SrcGenBaseException 
    {
        ArrayList<ColumnHolder> list = new ArrayList<ColumnHolder>();
        ArrayList returnList = new ArrayList();
        int colCount = metaData.getColumnCount();
        for (int i=1; i<= colCount; i++)
        {
            String colName = metaData.getColumnName(i);
            String colType = metaData.getColumnTypeName(i);
            int type = metaData.getColumnType(i);
            int scale = metaData.getScale(i);
            int var_size = metaData.getColumnDisplaySize(i);
            int precision = metaData.getPrecision(i);

            if ((scale != 0) &&  (type == java.sql.Types.NUMERIC))
                colType = "Double";

            // Fix type to be sure it is just CHAR
            String colTypeUpper = colType.toUpperCase();
            if (colTypeUpper.startsWith("CHAR"))
                colType = "CHAR";
            
            ColumnHolder holder = new ColumnHolder(colName, colType);
            if (colType.equalsIgnoreCase("CHAR"))
                holder.var_size = var_size;
            
            holder.precision = precision; 
			holder.scale = scale;
			
            if (metaData.isNullable(i) == ResultSetMetaData.columnNullable) {
                holder.isNullable = true;
            }
            else {
                holder.isNullable = false;
            }
            
            list.add(holder);
        }
        return list;
    }
    
    private static int countChar(String str, 
                                 char c) 
    {
        int result = 0;    
        int len = str.length();
        for (int i = 0; i < len; i++) {
            char sc = str.charAt(i);
            if ( c == sc ) 
                result++;
        }
        return result;
    }
    
    public static void main(String[] args) 
    {
        DBAccess DBAccess1 = new DBAccess();
    }
}
