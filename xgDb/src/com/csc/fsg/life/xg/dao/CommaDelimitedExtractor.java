/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.dao;

import java.io.FileWriter;
import java.sql.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.serverutils.FileUtil;

/********************************************************************************************
 * CommaDelimitedExtract
 *    Provides a comma delimited text file for the data in a given DB2 table.
 *    This format is suitable as a comma delimited input file into Oracle's sqlldr.
 *    Nulls are represented by commas with no space in between.
 *    Empty strings are represented by one space (because they cannot be null).
 *******************************************************************************************/ 
public class CommaDelimitedExtractor {
	
	private static final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
    private static String SELECT = "SELECT * FROM ";
    private static String TXT_EXTN = ".TXT";
    private static String LINE_END = System.getProperty("line.separator");

    private static String SCHEMA = "VCSTST58";
    private Connection conn = null;
    private static ResultSet rs = null;
    private static String[] fileList = {"XGFUNC","XGTLCOL","XGTLJET","XGTLTBL"};
    private String filepath = "D:\\xg-db2-oracle\\db2-unload\\";

    public static void main(String[] args) throws Exception {
    	CommaDelimitedExtractor cde = new CommaDelimitedExtractor();
        try {
            if (args.length < 1) {
                log.info("System Config file required");
                return;
            }
            cde.setUpDatabaseConnection();

            for (int i=0; i<fileList.length; i++)
                cde.generate(fileList[i]);
        }
        catch (Exception e) {
        	log.error("", e);
        }
        finally {
            cde.releaseResources();
        }
    }

    private void setUpDatabaseConnection() throws Exception {

        EnvironmentBean env = EnvironmentFactory.getEnvironment("DB2");
        javax.sql.DataSource ds = env.getJndiDataSource();
        conn = ds.getConnection();
        conn.setAutoCommit(false);
    }

    private void generate(String tablename) throws Exception {
        FileWriter writer = new FileWriter(filepath + tablename + TXT_EXTN);
        PreparedStatement pstmt = null;
        try {
            log.info("Now processing..." + tablename);
            String SQL = SELECT + SCHEMA + "." + tablename ;
            pstmt = conn.prepareStatement(SQL);
            ResultSetMetaData rsmd = pstmt.getMetaData();
            int totalcolumns = 0;
            if (rsmd != null) {
                totalcolumns = rsmd.getColumnCount();
            }
            rs = pstmt.executeQuery();
            StringBuffer sb = new StringBuffer();
            String s = "";
            while(rs.next()) {
                sb = new StringBuffer();
                sb.append(rs.getString(1));
                for (int i=1; i<totalcolumns; i++) {
                    sb.append(",");
                    s = rs.getString(i+1);
                    if (!rs.wasNull())
                        if (s.trim().equals(""))       
                            sb.append(" ");
                        else 
                            sb.append(s.trim());                     
                }
                sb.append(LINE_END);
                writer.write(sb.toString());
            }
            writer.flush();
        }
        catch (Exception e) {
        	log.error("", e);
        }
        finally {
        	FileUtil.safeClose(writer);
        	ConnUtils.closePreparedStatement(pstmt);
        }
    }

    private void releaseResources() throws Exception {
        ConnUtils.releaseConnection(conn);
    }
}
