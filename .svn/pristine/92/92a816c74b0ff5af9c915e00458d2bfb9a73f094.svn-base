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
 * TabDelimitedExtract
 *    Provides a tab delimited text file for the data in a given DB2 table.
 *    The first command parameter identifies the SystemConfig file used for db connectivity.
 *    The second command parameter is:
 *        "S"   Standard extract
 *        "R"   Remove new lines from embedded text
 *    Nulls are represented by ''.
 *    Character data is contained within apostrophes.
 *    Empty strings are represented by ' ' (because they cannot be null).
 *    When "R" is specified, embedded text has a special replacement:
 *        \n       is replaced by a space
 *******************************************************************************************/
public class TabDelimitedExtractor {
	
	private static final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
    private static String SELECT = "SELECT * FROM ";
    private static String TXT_EXTN = ".TXT";
    private static String LINE_END = System.getProperty("line.separator");

    private static String SCHEMA = "VCSTST58";
    private Connection conn = null;
    private static ResultSet rs = null;
    private static String[] fileList = { "XGFUNC", "XGTLCOL", "XGTLJET", "XGTLTBL" };
    private String filepath = "D:\\xGate\\xgdb\\xg-db2-oracle\\db2-unload\\";

    private int[] columntypes;
    private boolean removeNewLinesAndNulls = false;

    public static void main(String[] args) throws Exception {
    	TabDelimitedExtractor tde = new TabDelimitedExtractor();
        try {
            if (args.length < 1) {
                log.info("System Config file required");
                return;
            }
            tde.setUpDatabaseConnection();

            if (args.length == 2)
                if (args[1].equalsIgnoreCase("R"))
                    tde.removeNewLinesAndNulls = true;

            for (int i = 0; i < fileList.length; i++)
                tde.generate( fileList[i]);
        }
        catch (Exception e) {
        	log.error("", e);
        }
        finally {
            tde.releaseResources();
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
            String SQL = SELECT + SCHEMA + "." + tablename;
            pstmt = conn.prepareStatement(SQL);
            ResultSetMetaData rsmd = pstmt.getMetaData();
            int totalcolumns = 0;
            if (rsmd != null) {
                totalcolumns = rsmd.getColumnCount();
                columntypes = new int[totalcolumns];
                for (int i = 0; i < totalcolumns; i++) {
                    columntypes[i] = rsmd.getColumnType(i + 1);
                }

            }
            rs = pstmt.executeQuery();
            StringBuffer sb = new StringBuffer();
            while (rs.next()) {
                sb = new StringBuffer();
                sb.append(retrieveData(rs.getString(1), 0));
                for (int i = 1; i < totalcolumns; i++) {
                    sb.append("\t");
                    sb.append(retrieveData(rs.getString(i + 1), i));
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

    private String retrieveData(String s, int index){
        String t = null;
        switch (columntypes[index]) {
            case Types.INTEGER :
            case Types.SMALLINT :
            case Types.DATE :
            case Types.DECIMAL :
            case Types.DOUBLE :
            case Types.TIMESTAMP :
            case Types.TIME :
                t = s;
                    if (t == null)
                        t = "''";
                break;
            case Types.CHAR :
            case Types.VARCHAR :
                t = customTrim(s);
                break;
            case Types.LONGVARCHAR :
                t = s;
                if (removeNewLinesAndNulls) {
                    if (t != null) {
                        t = t.replace('\n', ' ');
                    }
                }
                t = customTrim(t);
                break;
        }
        return t;
    }

    private String customTrim(String s) {
        String t = "''";
        if (s != null)
            if (s.trim().equals(""))
                t = "' '";
            else
                t = "'" + s.trim() + "'";
        return t;
    }

    private void releaseResources() throws Exception {
        ConnUtils.releaseConnection(conn);
    }
}
