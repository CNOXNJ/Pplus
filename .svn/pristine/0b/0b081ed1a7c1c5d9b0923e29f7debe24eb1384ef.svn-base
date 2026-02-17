/*
 * Modifications: Technical Enhancement #T0092
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ws.wipcomm;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

import com.csc.fsg.life.common.util.NetworkUtils;
import com.csc.fsg.life.dbutils.UniqueNumberGenerator;
import com.csc.fsg.life.xg.copybook.output.CopybookData;
import com.csc.fsg.life.xg.db.ConnUtils;

public class XGREPOSDAO {


   private static final int maxImageSize = 32000;
	/**
	 * Max random number to be used with IP address(no dots in IP) as key.
	 * Generated key must not exceed 20 characters(Repos messagekey length) and
	 * IP can be up to 12 digits, so random number can not exceed 8 digits
	 * (99999999 is the max number). Eg:
	 * <code>UniqueNumberGenerator.getUniqueNumber(NetworkUtils.getIpAddressNoDots(),
	 * UniqueNumberGenerator.MAX_RANDOM_WHEN_USING_IP);</code>
	 */
	public static final int MAX_RANDOM_WHEN_USING_IP = 99999999;

   public String insertCopyBookData(Connection aConnection, String connSchema,
			String sysytemId, String eventID, List<CopybookData> copybookDataList)
			throws SQLException {

		int sequence = 0;
		String key = UniqueNumberGenerator.getUniqueNumber(NetworkUtils
				.getIpAddressNoDots(), MAX_RANDOM_WHEN_USING_IP);
		
		List<XGREPOSModel> models = new ArrayList<XGREPOSModel>();
		int size = copybookDataList.size();
		
		for (int i = 0; i < size; i++) {
			
			CopybookData cpData = copybookDataList.get(i);
			byte[] eventImage = cpData.getByteArray();
			int imageLength = eventImage.length;
			sequence++;

			// check to see if copybook event image should be wrapped
			if (imageLength > maxImageSize) {
				int byteIndex = 0;
				int subsequence = 0;
				String status = "";

				// loop until there are no more bytes
				while (imageLength > 0) {
					// build new byte array
					byte[] tempBytes;
					// if it is wrapped copybook, set second position of status to "W"
					if (imageLength > maxImageSize) {
						status = " W";
						tempBytes = new byte[maxImageSize];
					} else {
						status = "";
						tempBytes = new byte[imageLength];
					}
					// copy the appropriate bytes into new byte array
					System.arraycopy(eventImage, byteIndex, tempBytes, 0, tempBytes.length);
					byteIndex += tempBytes.length;
					// create XGREPOS model
					XGREPOSModel model = new XGREPOSModel();
					model.setSystemId(sysytemId);
					model.setEventId(eventID);
					model.setMessageKey(key);
					model.setOperation("A");
					model.setSequenceNo(Integer.valueOf(sequence));
					model.setMapId(Integer.valueOf(cpData.getMapId()));
					model.setCopybookName(cpData.getName());
					model.setStatusCode(status);
					model.setSubSeqNo(Integer.valueOf(subsequence++));
					model.setEventImage(tempBytes);

					models.add(model);
					// decrement image length
					imageLength -= tempBytes.length;
				}
			} else {
				// no wrapping needed, just build one record
				XGREPOSModel model = new XGREPOSModel();
				model.setSystemId(sysytemId);
				model.setEventId(eventID);
				model.setMessageKey(key);
				model.setOperation("A");
				model.setSequenceNo(Integer.valueOf(sequence));
				model.setMapId(Integer.valueOf(cpData.getMapId()));
				model.setCopybookName(cpData.getName());
				model.setStatusCode("");
				model.setSubSeqNo(Integer.valueOf(0));
				model.setEventImage(eventImage);

				models.add(model);
			}
		}

		int retSize = insertBatch(aConnection, connSchema, models);

		if (retSize == models.size())
			return key;
		throw new SQLException("Insert into WIP table failed");
	}


    public int insertBatch(Connection aConnection, String connSchema, List<XGREPOSModel> models)
      throws SQLException
    {

        String insertValues = ".XGREPOS (SYSTEM_ID, EVENT_ID, MESSAGE_KEY, OPERATION, SEQUENCE_NO, SUB_SEQ_NO, MAP_ID, COPYBOOK_NAME, STATUS_CODE, EVENT_IMAGE) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";
        String sql = "INSERT INTO " + connSchema + insertValues;
        int result = 0;
        PreparedStatement prepStmt = null;
		try {
			prepStmt = aConnection.prepareStatement(sql);

			int size = models.size();
			for ( int i = 0; i<size; i++ )
			{
			 XGREPOSModel aXGREPOSModel = models.get(i);
			   if ( ! aXGREPOSModel.isPrimaryKeysNotNull() ) throw new SQLException ( "Primary key field(s) has null value(s)");
			   if (aXGREPOSModel.getSystemId() == null)
			       throw new IllegalArgumentException ( "System Id is null " + aXGREPOSModel );
			   prepStmt.setString(1, aXGREPOSModel.getSystemId());

			   if (aXGREPOSModel.getEventId() == null)
			       throw new IllegalArgumentException ( "Event ID is null " + aXGREPOSModel );
			   prepStmt.setString(2, aXGREPOSModel.getEventId());

			   if (aXGREPOSModel.getMessageKey() == null)
			       throw new IllegalArgumentException ( "Message Key is null " + aXGREPOSModel );
			   prepStmt.setString(3, aXGREPOSModel.getMessageKey());

			   if (aXGREPOSModel.getOperation() == null)
			       throw new IllegalArgumentException ( "Operation is null " + aXGREPOSModel );
			   prepStmt.setString(4, aXGREPOSModel.getOperation());

			   if (aXGREPOSModel.getSequenceNo() == null)
			       throw new IllegalArgumentException ( "Sequence Number is null " + aXGREPOSModel );
			   prepStmt.setInt(5, aXGREPOSModel.getSequenceNo().intValue());

			   if (aXGREPOSModel.getSubSeqNo() == null)
			       throw new IllegalArgumentException ( "Sub Sequence Number is null " + aXGREPOSModel );
			   prepStmt.setInt(6, aXGREPOSModel.getSubSeqNo().intValue());

			   if (aXGREPOSModel.getMapId() == null)
			       throw new IllegalArgumentException ( "Map Id is null " + aXGREPOSModel );
			   prepStmt.setInt(7, aXGREPOSModel.getMapId().intValue());

			   if (aXGREPOSModel.getCopybookName() == null)
			       throw new IllegalArgumentException ( "CopyBook Name is null " + aXGREPOSModel );
			   prepStmt.setString(8, aXGREPOSModel.getCopybookName());

			   if (aXGREPOSModel.getStatusCode() == null)
			       throw new IllegalArgumentException ( "Status Code is null " + aXGREPOSModel );
			   prepStmt.setString(9, aXGREPOSModel.getStatusCode());

			   if (aXGREPOSModel.getEventImage() == null)
			       throw new IllegalArgumentException ( "Data is null " + aXGREPOSModel );
			   prepStmt.setBytes(10, aXGREPOSModel.getEventImage());

			   prepStmt.addBatch();
			}

			int[] results = prepStmt.executeBatch();

			for ( int i = 0; i < results.length; i++ )
			{
			 if ( results[i] == Statement.SUCCESS_NO_INFO || results[i] >= 0 ) ///*1.4 version*/if ( results[i] == Statement.SUCCESS_NO_INFO || results[i] >= 0 )
			 {
			    result++;
			 }
			 else
			 {
			    if ( results[i] == Statement.EXECUTE_FAILED ) ///*1.4 version*/ if ( results[i] == Statement.EXECUTE_FAILED )
			    {
			       throw new SQLException ( "Batch update of WIP table failed" );
			    }
			 }
			}
		} finally {
			ConnUtils.closePreparedStatement(prepStmt);
		}

        return result;
    }



    public int insert(Connection aConnection, String connSchema, XGREPOSModel aXGREPOSModel)
      throws SQLException
    {
        if ( ! aXGREPOSModel.isPrimaryKeysNotNull() ) throw new SQLException ( "Primary key field(s) has null value(s)");
        String insertValues = ".XGREPOS (SYSTEM_ID, EVENT_ID, MESSAGE_KEY, OPERATION, SEQUENCE_NO, MAP_ID, COPYBOOK_NAME, STATUS_CODE, EVENT_IMAGE) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?) ";
        String sql = "INSERT INTO " + connSchema + insertValues;
        int result = 0;
        PreparedStatement prepStmt = null;
		try {
			prepStmt = aConnection.prepareStatement(sql);

			if (aXGREPOSModel.getSystemId() == null)
				throw new IllegalArgumentException("System Id is null " + aXGREPOSModel);
			prepStmt.setString(1, aXGREPOSModel.getSystemId());

			if (aXGREPOSModel.getEventId() == null)
				throw new IllegalArgumentException("Event ID is null " + aXGREPOSModel);
			prepStmt.setString(2, aXGREPOSModel.getEventId());

			if (aXGREPOSModel.getMessageKey() == null)
				throw new IllegalArgumentException("Message Key is null " + aXGREPOSModel);
			prepStmt.setString(3, aXGREPOSModel.getMessageKey());

			if (aXGREPOSModel.getOperation() == null)
				throw new IllegalArgumentException("Operation is null " + aXGREPOSModel);
			prepStmt.setString(4, aXGREPOSModel.getOperation());

			if (aXGREPOSModel.getSequenceNo() == null)
				throw new IllegalArgumentException("Sequence Number is null " + aXGREPOSModel);
			prepStmt.setInt(5, aXGREPOSModel.getSequenceNo().intValue());

			if (aXGREPOSModel.getMapId() == null)
				throw new IllegalArgumentException("Map Id is null " + aXGREPOSModel);
			prepStmt.setInt(6, aXGREPOSModel.getMapId().intValue());

			if (aXGREPOSModel.getCopybookName() == null)
				throw new IllegalArgumentException("CopyBook Name is null " + aXGREPOSModel);
			prepStmt.setString(7, aXGREPOSModel.getCopybookName());

			if (aXGREPOSModel.getStatusCode() == null)
				throw new IllegalArgumentException("Status Code is null " + aXGREPOSModel);
			prepStmt.setString(8, aXGREPOSModel.getStatusCode());

			if (aXGREPOSModel.getEventImage() == null)
				throw new IllegalArgumentException("Data is null " + aXGREPOSModel);
			prepStmt.setBytes(9, aXGREPOSModel.getEventImage());

			result = getIntFromBoolean(prepStmt.execute(), prepStmt);
		} finally {
			ConnUtils.closePreparedStatement(prepStmt);
		}
        return result;
    }


    public int deleteCopyBookData(Connection aConnection, String connSchema, String messageKey )
      throws SQLException
    {
      XGREPOSModel model = new XGREPOSModel();
      model.setMessageKey(messageKey);

      return delete ( aConnection, connSchema, model );
    }

    public int delete(Connection aConnection, String connSchema, XGREPOSModel aXGREPOSModel)
      throws SQLException,
             IllegalArgumentException
    {
        if ( ! aXGREPOSModel.isPrimaryKeysNotNull() ) throw new SQLException ( "Primary key field(s) has null value(s)");
        String deleteTable = ".XGREPOS ";
        String deleteWhere = "WHERE MESSAGE_KEY = ? ";
        String sql = "DELETE FROM " + connSchema + deleteTable + deleteWhere;
        int result = 0;
        PreparedStatement prepStmt = null;
		try {
			prepStmt = aConnection.prepareStatement(sql);
			if (aXGREPOSModel.getMessageKey() == null)
			    prepStmt.setNull(1, Types.VARCHAR);
			else
			    prepStmt.setString(1, aXGREPOSModel.getMessageKey());
			result = getIntFromBoolean(prepStmt.execute(), prepStmt);
		} finally {
			ConnUtils.closePreparedStatement(prepStmt);
		}
        return result;
    }

    public List<XGREPOSModel> getResults(Connection aConnection, String connSchema, String systemID, String eventID, String messageKey, String operationCode)
      throws SQLException,
             IllegalArgumentException
    {
        String selectColumns = "SELECT SYSTEM_ID, EVENT_ID, MESSAGE_KEY, OPERATION, SEQUENCE_NO, SUB_SEQ_NO, MAP_ID, COPYBOOK_NAME, STATUS_CODE, EVENT_IMAGE FROM ";
        String selectTable = ".XGREPOS ";
        String selectWhere = "WHERE SYSTEM_ID = ? AND EVENT_ID = ? AND MESSAGE_KEY = ? AND OPERATION = ? ";//ORDER BY SEQUENCE_NO, SUB_SEQ_NO";
        String sql = selectColumns + connSchema + selectTable + selectWhere;
        ResultSet rs = null;
        PreparedStatement prepStmt = null;
        List<XGREPOSModel> list = new ArrayList<XGREPOSModel>();
		try {
			prepStmt = aConnection.prepareStatement(sql);
			if (systemID == null)
			    prepStmt.setNull(1, Types.VARCHAR);
			else
			    prepStmt.setString(1, systemID);

			if (eventID == null)
			    prepStmt.setNull(2, Types.VARCHAR);
			else
			    prepStmt.setString(2, eventID);
			if (messageKey == null)
			    prepStmt.setNull(3, Types.VARCHAR);
			else
			    prepStmt.setString(3, messageKey);

			if (operationCode == null)
			    prepStmt.setNull(4, Types.VARCHAR);
			else
			    prepStmt.setString(4, operationCode);


			rs = prepStmt.executeQuery();

			while(rs.next()) {
			    XGREPOSModel model = new XGREPOSModel();
			    model.setSystemId(rs.getString("SYSTEM_ID"));
			    model.setEventId(rs.getString("EVENT_ID"));
			    model.setMessageKey(rs.getString("MESSAGE_KEY"));
			    model.setOperation(rs.getString("OPERATION"));
			    model.setSequenceNo(Integer.valueOf(rs.getInt("SEQUENCE_NO")));
			    model.setSubSeqNo(Integer.valueOf(rs.getInt("SUB_SEQ_NO")));
			    model.setMapId(Integer.valueOf(rs.getInt("MAP_ID")));
			    model.setCopybookName(rs.getString("COPYBOOK_NAME"));
			    model.setStatusCode(rs.getString("STATUS_CODE"));
			    // model.setEventImage(new String(rs.getBytes("EVENT_IMAGE")));
			    model.setEventImage(rs.getBytes("EVENT_IMAGE"));
			    list.add(model);
			}
		} finally {
			ConnUtils.closeResultSet(rs);
			ConnUtils.closePreparedStatement(prepStmt);
		}
        return list;
    }




    public List<XGREPOSModel> getList(Connection aConnection, String connSchema, String messageKey)
      throws SQLException,
             IllegalArgumentException
    {
        String selectColumns = "SELECT SYSTEM_ID, EVENT_ID, MESSAGE_KEY, OPERATION, SEQUENCE_NO, SUB_SEQ_NO, MAP_ID, COPYBOOK_NAME, STATUS_CODE, EVENT_IMAGE FROM ";
        String selectTable = ".XGREPOS ";
        String selectWhere = "WHERE MESSAGE_KEY = ? ORDER BY SEQUENCE_NO, SUB_SEQ_NO";
        String sql = selectColumns + connSchema + selectTable + selectWhere;
        ResultSet rs = null;
        PreparedStatement prepStmt = null;
        List<XGREPOSModel> list = new ArrayList<XGREPOSModel>();
		try {
			prepStmt = aConnection.prepareStatement(sql);
			if (messageKey == null)
			    prepStmt.setNull(1, Types.VARCHAR);
			else
			    prepStmt.setString(1, messageKey);
			rs = prepStmt.executeQuery();
			while(rs.next()) {
			    XGREPOSModel model = new XGREPOSModel();
			    model.setSystemId(rs.getString("SYSTEM_ID"));
			    model.setEventId(rs.getString("EVENT_ID"));
			    model.setMessageKey(rs.getString("MESSAGE_KEY"));
			    model.setOperation(rs.getString("OPERATION"));
			    model.setSequenceNo(Integer.valueOf(rs.getInt("SEQUENCE_NO")));
			    model.setSubSeqNo(Integer.valueOf(rs.getInt("SUB_SEQ_NO")));
			    model.setMapId(Integer.valueOf(rs.getInt("MAP_ID")));
			    model.setCopybookName(rs.getString("COPYBOOK_NAME"));
			    model.setStatusCode(rs.getString("STATUS_CODE"));
			    // model.setEventImage(new String(rs.getBytes("EVENT_IMAGE")));
			    model.setEventImage(rs.getBytes("EVENT_IMAGE"));
			    list.add(model);
			}
		} finally {
			ConnUtils.closeResultSet(rs);
			ConnUtils.closePreparedStatement(prepStmt);
		}
        return list;
    }

   public int getIntFromBoolean ( boolean flag, PreparedStatement ps ) throws SQLException
   {
      if ( flag )
         return 1;
      return ps.getUpdateCount();
   }

   public int getDefaultInteger()
   {
      return -1;
   }
}
