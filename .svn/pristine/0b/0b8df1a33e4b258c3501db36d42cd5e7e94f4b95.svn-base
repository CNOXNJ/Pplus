package com.csc.fsg.life.pw.web.utils;

import java.sql.*;

public class BatchTest {

	public static void main(String[] args) {
		testBatch();
	}
	
	
	public static void testBatch() {

		Connection conn = null;
		PreparedStatement ps = null;

		String sql = "Insert into APPL.COMMONWIP " +
		"(ENVIRONMENT, DDLNAME, TABLE_ID, COMPANY_CODE, PRODUCT_PREFIX, SUBSET_NAME, " +
		"NEW_CONCAT_KEY, NEW_DATA, OPERATION, OLD_CONCAT_KEY, OLD_DATA, PROJECT_NAME," +
		" CHANGE_USER_ID, PROMOTE_USER_ID, TIME_STAMP, PACKAGE_ID, ERROR_INDICATOR, " +
		"PROMOTION_LOCK, DB_SEQUENCE, EBCDIC_KEY)" +
		" VALUES('ENV', ?, 'TBL', 'COM', 'P', '', 'NEWCONCAT', " +
		"'NEWDATA', 'OPER', 'OLDCONCAT', 'OLDDATA', 'PROJECT', 'USER', 'USER', " +
		"'2007-05-22-03.44.38.171000', '', '', '', ?, " +
		"x'E5C3E2C1F3FFFFFFFFFFFFF0F0F2F2F0F1F060F0F260F1F52020202020202020202020202020202020202020202020202020')";
		
		try 
		{

			Class.forName("com.ibm.db2.jcc.DB2Driver");
			conn = DriverManager.getConnection("jdbc:db2://20.17.52.135:50006/PW_PROTO","db2admin", "DB2@min5");

			System.out.println("Created Connection ");

			ps = conn.prepareStatement(sql);

			for (int i = 0; i < 32767; i++) {
				ps.setObject(1, ""+i);
				ps.setObject(2, ""+i);
				ps.addBatch();
			}

			ps.executeBatch();

		} catch (BatchUpdateException bex){
			
			int[] updateCounts = bex.getUpdateCounts();
			SQLException nextException = bex;
			
			for (int i = 0; i < updateCounts.length; i++){
				if (updateCounts[i] >= 0) {
				} else if (updateCounts[i] == Statement.SUCCESS_NO_INFO
						|| updateCounts[i] == Statement.EXECUTE_FAILED) 
				{

						String errorMessage = "unknown";
						int errorCode = -1;
						if (nextException != null) {
							errorMessage = nextException.getMessage();
							errorCode = nextException.getErrorCode();
							nextException = nextException.getNextException();
						} else {
							System.out.println("Next Exception in batch is null");
						}
						System.out.println("Row Number is "+i+" Error Code is "+errorCode + " Error Message is " + errorMessage);
					}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (conn != null)
					conn.close();
				if (ps != null)
					ps.close();
				System.out.println("Connection Closed");
			} catch (SQLException e) {
				e.printStackTrace();
			}

		}
	}
	
}
