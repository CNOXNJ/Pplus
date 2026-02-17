
package com.csc.fsg.life.pw.web.utils;

import java.sql.*;
import java.util.*;

public class FieldNamesGenarator {

	public static void main(String[] args) {
	    
	    Connection con = null;
	 
	    try 
	    { 
	        Class.forName(RowDescUtils.BR_DRIVER);
	        
	        con = DriverManager.getConnection(RowDescUtils.BR_URL,RowDescUtils.BR_USER, RowDescUtils.BR_PASSWORD);
	        
	        String schemaName = RowDescUtils.BR_SCHEMA.toUpperCase();
			if (schemaName.indexOf(".") != -1)
				schemaName = schemaName.substring(schemaName.indexOf(".") + 1);
			
			DatabaseMetaData dbm = con.getMetaData();
					
			ArrayList tableNames = RowDescUtils.getTableList();
			
			StringBuffer  allFieldNames = new StringBuffer();
			
			ResultSet rs = null;
			for (int i = 0; i < tableNames.size(); i++)	{
			    String tableName = (String)tableNames.get(i);
                rs = dbm.getColumns(null, schemaName, tableName, null);
                //System.out.println(tableName);
				while (rs.next()) {
				    String columnName = rs.getString(4);
				    allFieldNames.append("	public static final String "+(tableName+"_"+columnName+" = \""+columnName).toUpperCase()+"\";\n");
				}
				rs.close();
			}
				
			RowDescWriter rowOut = new RowDescWriter("FieldNames.java");
			rowOut.write("package com.csc.fsg.life.pw.web.io.descriptor."+RowDescUtils.PRODUCT_SYSTEM.toLowerCase()+";");
			rowOut.write("import com.csc.fsg.life.pw.web.io.*;");
			rowOut.write("");
			rowOut.write("public class " + RowDescUtils.PRODUCT_SYSTEM + "FieldNames {");
			rowOut.write("");
			rowOut.write("");
			rowOut.write(allFieldNames.toString());
			rowOut.write("");
			rowOut.write("");
			rowOut.write("}");
			rowOut.closeWriter();
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
		    if (con != null) {
				try {
					con.close();
				} catch (Exception e) {
				    e.printStackTrace();
				}
				
			}
		}
	}

	   
}
