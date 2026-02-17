package com.csc.fsg.life.avm.biz.dao.dataaccessor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;

import com.csc.fsg.life.avm.biz.dao.model.AVSECRModel;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.dao.dataaccessor.DataAccessor;
import com.csc.fsg.life.dao.model.DAOModel;
import com.csc.fsg.life.dao.model.DAOModelCollection;

/**
 * Data access class for table AVSECR.
 */
public class AVSECRDAO extends DataAccessor { 


	/**
	 * Inserts a new row into the database table.
	 * 
	 * @param aConnection The database connection object.
	 * @param aDAOModel The model object to insert.
	 * @param aString The database schema.
	 * @return Returns the SQL result.
	 * @throws SQLException Thrown when an I/O problem occurs executing the SQL.
	 */
    public int insert(Connection aConnection, DAOModel aDAOModel, String aString)
      throws SQLException
    { 
        AVSECRModel aAVSECRModel = ( AVSECRModel ) aDAOModel; 
        if (!aAVSECRModel.isPrimaryKeysNotNull()) 
			throw new SQLException("Primary key field(s) has null value(s)");
        String connSchema = aString;
        DAOUtils.validString(connSchema);
        String insertValues = ".AVSECR (SECR_USER_ID, SECR_FIRST_NAME, SECR_LAST_NAME, SECR_MIDDLE_INIT, SECR_PASSWORD, APPL_ID, ROLE_NAME, LST_CHANGED_BY, LST_CHANGE_DATE, TIME_STAMP) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";
        String sql = "INSERT INTO " + connSchema + insertValues;
        int result = 0;
        PreparedStatement prepStmt = aConnection.prepareStatement(sql);
        try {
            if (aAVSECRModel.getSecrUserId() == null) 
                prepStmt.setNull(1, Types.VARCHAR);
            else 
                prepStmt.setString(1, aAVSECRModel.getSecrUserId()); 

            if (aAVSECRModel.getSecrFirstName() == null) 
                prepStmt.setNull(2, Types.VARCHAR);
            else 
                prepStmt.setString(2, aAVSECRModel.getSecrFirstName()); 

            if (aAVSECRModel.getSecrLastName() == null) 
                prepStmt.setNull(3, Types.VARCHAR);
            else 
                prepStmt.setString(3, aAVSECRModel.getSecrLastName()); 

            if (aAVSECRModel.getSecrMiddleInit() == null) 
                prepStmt.setNull(4, Types.VARCHAR);
            else 
                prepStmt.setString(4, aAVSECRModel.getSecrMiddleInit()); 

            if (aAVSECRModel.getSecrPassword() == null) 
                prepStmt.setNull(5, Types.VARCHAR);
            else 
                prepStmt.setString(5, aAVSECRModel.getSecrPassword()); 

            if (aAVSECRModel.getApplId() == null) 
                prepStmt.setNull(6, Types.VARCHAR);
            else 
                prepStmt.setString(6, aAVSECRModel.getApplId()); 

            if (aAVSECRModel.getRoleName() == null) 
                prepStmt.setNull(7, Types.VARCHAR);
            else 
                prepStmt.setString(7, aAVSECRModel.getRoleName()); 

            if (aAVSECRModel.getLstChangedBy() == null) 
                prepStmt.setNull(8, Types.VARCHAR);
            else 
                prepStmt.setString(8, aAVSECRModel.getLstChangedBy()); 

            if (aAVSECRModel.getLstChangeDate() == null) 
                prepStmt.setNull(9, Types.DATE);
            else 
                prepStmt.setDate(9, aAVSECRModel.getLstChangeDate()); 

            prepStmt.setTimestamp(10, new Timestamp(System.currentTimeMillis())); 

            result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);
        } finally {
            if (prepStmt != null)
                prepStmt.close();
        }
        return result;
    } 

	/**
	 * Updates a row in the database table.
	 * 
	 * @param aConnection The database connection object.
	 * @param aDAOModel The model object to update.
	 * @param aString The database schema.
	 * @return Returns the SQL result.
	 * @throws SQLException Thrown when an I/O problem occurs executing the SQL.
	 */
    public int update(Connection aConnection, DAOModel aDAOModel, String aString)
      throws SQLException 
    { 
        AVSECRModel aAVSECRModel = ( AVSECRModel ) aDAOModel; 
        if (!aAVSECRModel.isPrimaryKeysNotNull()) 
			throw new SQLException("Primary key field(s) has null value(s)");
        if (hasChangedSinceLastRead(aConnection, aAVSECRModel.getDbCopy(), aString)) 
			throw new SQLException("Cannot Update Obsolete Data.");
        String connSchema = aString;
        DAOUtils.validString(connSchema);
        String updateSets = ".AVSECR SET" + 
                                " SECR_FIRST_NAME = ? , " + 
                                " SECR_LAST_NAME = ? , " + 
                                " SECR_MIDDLE_INIT = ? , " + 
                                " SECR_PASSWORD = ? , " + 
                                " ROLE_NAME = ? , " + 
                                " LST_CHANGED_BY = ? , " + 
                                " LST_CHANGE_DATE = ? , " + 
                                " TIME_STAMP = ?  " + 
                                 "WHERE SECR_USER_ID = ? "+
                                 " AND APPL_ID=? ";
        String sql = "UPDATE " + connSchema + updateSets;
        int result = 0;
        PreparedStatement prepStmt = aConnection.prepareStatement(sql);
        try {
            if (aAVSECRModel.getSecrFirstName() == null) 
                prepStmt.setNull(1, Types.VARCHAR);
            else 
                prepStmt.setString(1, aAVSECRModel.getSecrFirstName()); 

            if (aAVSECRModel.getSecrLastName() == null) 
                prepStmt.setNull(2, Types.VARCHAR);
            else 
                prepStmt.setString(2, aAVSECRModel.getSecrLastName()); 

            if (aAVSECRModel.getSecrMiddleInit() == null) 
                prepStmt.setNull(3, Types.VARCHAR);
            else 
                prepStmt.setString(3, aAVSECRModel.getSecrMiddleInit()); 

            if (aAVSECRModel.getSecrPassword() == null) 
                prepStmt.setNull(4, Types.VARCHAR);
            else 
                prepStmt.setString(4, aAVSECRModel.getSecrPassword()); 

            if (aAVSECRModel.getRoleName() == null) 
                prepStmt.setNull(5, Types.VARCHAR);
            else 
                prepStmt.setString(5, aAVSECRModel.getRoleName()); 

            if (aAVSECRModel.getLstChangedBy() == null) 
                prepStmt.setNull(6, Types.VARCHAR);
            else 
                prepStmt.setString(6, aAVSECRModel.getLstChangedBy()); 

            if (aAVSECRModel.getLstChangeDate() == null) 
                prepStmt.setNull(7, Types.DATE);
            else 
                prepStmt.setDate(7, aAVSECRModel.getLstChangeDate()); 

            prepStmt.setTimestamp(8, new Timestamp(System.currentTimeMillis())); 

            if (aAVSECRModel.getSecrUserId() == null) 
                prepStmt.setNull(9, Types.VARCHAR);
            else 
                prepStmt.setString(9, aAVSECRModel.getSecrUserId());
            
            if (aAVSECRModel.getApplId() == null) 
                prepStmt.setNull(10, Types.VARCHAR);
            else 
                prepStmt.setString(10, aAVSECRModel.getApplId()); 
            
            result = prepStmt.executeUpdate();
        } finally {
            if (prepStmt != null)
                prepStmt.close();
        }
        return result;
    } 

	/**
	 * Deletes a row in the database table.
	 * 
	 * @param aConnection The database connection object.
	 * @param aDAOModel The model object to delete.
	 * @param aString The database schema.
	 * @return Returns the SQL result.
	 * @throws SQLException Thrown when an I/O problem occurs executing the SQL.
	 */
    public int delete(Connection aConnection, DAOModel aDAOModel, String aString)
      throws SQLException
    { 
        AVSECRModel aAVSECRModel = (AVSECRModel)aDAOModel;
        if (!aAVSECRModel.isPrimaryKeysNotNull()) 
			throw new SQLException("Primary key field(s) has null value(s)");
        String connSchema = aString;
        DAOUtils.validString(connSchema);
        String deleteTable = ".AVSECR ";
        String deleteWhere = "WHERE SECR_USER_ID = ? ";
        String sql = "DELETE FROM " + connSchema + deleteTable + deleteWhere;
        int result = 0;
        PreparedStatement prepStmt = aConnection.prepareStatement(sql);
        try {
            if (aAVSECRModel.getSecrUserId() == null) 
                prepStmt.setNull(1, Types.VARCHAR);
            else 
                prepStmt.setString(1, aAVSECRModel.getSecrUserId()); 

            result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);
        } finally {
            if (prepStmt != null)
                prepStmt.close();
        }
        return result;
    } 

	/**
	 * Returns row(s) from the DB that match the specified key fields in the
	 * model.
	 * 
	 * @param aConnection The database connection object.
	 * @param aDAOModel The model object to select.
	 * @param aString The database schema.
	 * @return row(s) from the DB that match the specified key fields in the
	 *         model.
	 * @throws SQLException Thrown when an I/O problem occurs executing the SQL.
	 */
    public DAOModelCollection<AVSECRModel> getList(Connection aConnection, DAOModel aDAOModel, String aString)
      throws SQLException
    { 
        AVSECRModel aAVSECRModel = (AVSECRModel)aDAOModel;
        String selectColumns = "SELECT SECR_USER_ID, SECR_FIRST_NAME, SECR_LAST_NAME, SECR_MIDDLE_INIT, SECR_PASSWORD, APPL_ID, ROLE_NAME, LST_CHANGED_BY, LST_CHANGE_DATE, TIME_STAMP FROM ";
        String connSchema = aString;
        DAOUtils.validString(connSchema);
        String selectTable = ".AVSECR ";
        String selectWhere = "WHERE SECR_USER_ID = ? ";
        String sql = selectColumns + connSchema + selectTable + selectWhere;
        ResultSet rs = null;
        DAOModelCollection<AVSECRModel> list = new DAOModelCollection<AVSECRModel>(aAVSECRModel.getModelName());
        PreparedStatement prepStmt = aConnection.prepareStatement(sql);
        try {
            if (aAVSECRModel.getSecrUserId() == null) 
                prepStmt.setNull(1, Types.VARCHAR);
            else 
                prepStmt.setString(1, aAVSECRModel.getSecrUserId()); 

            rs = prepStmt.executeQuery();
            while(rs.next()) { 
                AVSECRModel model = new AVSECRModel();
                model.setModelState(DAOModel.READ_FROM_DB);
                model.setSecrUserId(DAOUtils.getString(rs.getString("SECR_USER_ID")));
                model.setSecrFirstName(DAOUtils.getString(rs.getString("SECR_FIRST_NAME")));
                model.setSecrLastName(DAOUtils.getString(rs.getString("SECR_LAST_NAME")));
                model.setSecrMiddleInit(DAOUtils.getString(rs.getString("SECR_MIDDLE_INIT")));
                model.setSecrPassword(DAOUtils.getString(rs.getString("SECR_PASSWORD")));
                model.setApplId(DAOUtils.getString(rs.getString("APPL_ID")));
                model.setRoleName(DAOUtils.getString(rs.getString("ROLE_NAME")));
                model.setLstChangedBy(DAOUtils.getString(rs.getString("LST_CHANGED_BY")));
                model.setLstChangeDate(rs.getDate("LST_CHANGE_DATE"));
                model.setTimeStamp(rs.getTimestamp("TIME_STAMP"));
                model.setDbCopy((AVSECRModel)model.createCopy());
                list.add(model);
            }
        } finally {
            if (rs != null)
                rs.close(); 
            if (prepStmt != null)
                prepStmt.close();
        }
        return list;
    } 

	/**
	 * Returns a list of rows for the specified user from the AVSECR table.
	 * 
	 * @param aConnection The DB connection to the AVM database.
	 * @param aString The schema in the AVM database.
	 * @param userId The user to get roles for.
	 * @param applId The application to get the user's roles for.
	 * @throws SQLException if there is an I/O problem with the SQL.
	 */
    public ArrayList<String> getRoleList(Connection aConnection, String aString, String userId, String applId)
		throws SQLException
    {
        String selectColumns = "SELECT ROLE_NAME FROM ";
        String connSchema 	= aString;
        DAOUtils.validString(connSchema);
        String selectTable 	= ".AVSECR ";
        String selectWhere 	= " WHERE SECR_USER_ID = ? AND APPL_ID = ?";
        String sql = selectColumns + connSchema + selectTable + selectWhere;
        ResultSet rs = null;
        PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		prepStmt.setString(1, userId);
		prepStmt.setString(2, applId);
        ArrayList<String> aList = new ArrayList<String>();
        try {
            rs = prepStmt.executeQuery();
            while(rs.next()) { 
            	aList.add( DAOUtils.getString(rs.getString("ROLE_NAME")));
            }
        } finally {
            if (rs != null)
                rs.close(); 
            if (prepStmt != null)
                prepStmt.close();
        }
        return aList;
    }
    
    /**
	 * Returns all rows in the table.
	 * 
	 * @param aConnection The database connection object.
	 * @param aString The database schema.
	 * @return all rows in the table.
	 * @throws SQLException Thrown when an I/O problem occurs executing the SQL.
	 */ 
    public DAOModelCollection<AVSECRModel> getList(Connection aConnection, String aString)
      throws SQLException
              
    { 
        String selectColumns = "SELECT SECR_USER_ID, SECR_FIRST_NAME, SECR_LAST_NAME, SECR_MIDDLE_INIT, SECR_PASSWORD, APPL_ID, ROLE_NAME, LST_CHANGED_BY, LST_CHANGE_DATE, TIME_STAMP FROM ";
        String connSchema = aString;
        DAOUtils.validString(connSchema);
        String selectTable = ".AVSECR ";
        String selectWhere = "WHERE 1 = 1";
        String sql = selectColumns + connSchema + selectTable + selectWhere;
        ResultSet rs = null;
        DAOModelCollection<AVSECRModel> list = new DAOModelCollection<AVSECRModel>(new AVSECRModel().getModelName());
        PreparedStatement prepStmt = aConnection.prepareStatement(sql);
        try {
            rs = prepStmt.executeQuery();
            while(rs.next()) { 
                AVSECRModel model = new AVSECRModel();
                model.setModelState(DAOModel.READ_FROM_DB);
                model.setSecrUserId(DAOUtils.getString(rs.getString("SECR_USER_ID")));
                model.setSecrFirstName(DAOUtils.getString(rs.getString("SECR_FIRST_NAME")));
                model.setSecrLastName(DAOUtils.getString(rs.getString("SECR_LAST_NAME")));
                model.setSecrMiddleInit(DAOUtils.getString(rs.getString("SECR_MIDDLE_INIT")));
                model.setSecrPassword(DAOUtils.getString(rs.getString("SECR_PASSWORD")));
                model.setApplId(DAOUtils.getString(rs.getString("APPL_ID")));
                model.setRoleName(DAOUtils.getString(rs.getString("ROLE_NAME")));
                model.setLstChangedBy(DAOUtils.getString(rs.getString("LST_CHANGED_BY")));
                model.setLstChangeDate(rs.getDate("LST_CHANGE_DATE"));
                model.setTimeStamp(rs.getTimestamp("TIME_STAMP"));
                model.setDbCopy((AVSECRModel)model.createCopy());
                list.add(model);
            }
        } finally {
            if (rs != null)
                rs.close(); 
            if (prepStmt != null)
                prepStmt.close();
        }
        return list;
    } 

	/**
	 * Returns all rows in table, but just the key columns set in row objects.
	 * 
	 * @param aConnection The database connection object.
	 * @param aString The database schema.
	 * @return all rows in table, but just the key columns set in row objects.
	 * @throws SQLException Thrown when an I/O problem occurs executing the SQL.
	 */
    public DAOModelCollection<AVSECRModel> getKeyList(Connection aConnection, String aString)
      throws SQLException 
    { 
        String selectColumns = "SELECT SECR_USER_ID FROM ";
        String connSchema = aString;
        DAOUtils.validString(connSchema);
        String selectTable = ".AVSECR ";
        String selectWhere = "WHERE 1 = 1";
        String sql = selectColumns + connSchema + selectTable + selectWhere;
        ResultSet rs = null;
        DAOModelCollection<AVSECRModel> list = new DAOModelCollection<AVSECRModel>(new AVSECRModel().getModelName());
        PreparedStatement prepStmt = aConnection.prepareStatement(sql);
        try {
            rs = prepStmt.executeQuery();
            while(rs.next()) { 
                AVSECRModel model = new AVSECRModel();
                model.setModelState(DAOModel.READ_FROM_DB);
                model.setSecrUserId(DAOUtils.getString(rs.getString("SECR_USER_ID")));
                model.setDbCopy((AVSECRModel)model.createCopy());
                list.add(model);
            }
        } finally {
            if (rs != null)
                rs.close(); 
            if (prepStmt != null)
                prepStmt.close();
        }
        return list;
    } 

	/**
	 * Returns a clone of the specified model. All key fields are cleared.
	 * 
	 * @param aDAOModel The model object to clone.
	 * @param aString The database schema.
	 * @return a clone of the specified model. All key fields are cleared.
	 */
    public AVSECRModel getCloneModel(DAOModel aDAOModel, String aString){ 
        AVSECRModel oldAVSECRModel = ( AVSECRModel ) aDAOModel; 
        AVSECRModel aAVSECRModel = ( AVSECRModel ) oldAVSECRModel.createCopy();
        aAVSECRModel.setSecrUserId(null);
        return aAVSECRModel;
    } 

    /**
	 * Returns true if the row in the database that corresponds to the specified
	 * model has changed since it was last read from the dB.
	 * 
	 * @param aConnection The database connection object.
	 * @param aDAOModel The model object to compare.
	 * @param aString The database schema.
	 * @return true if the row in the database that corresponds to the specified
	 *         model has changed since it was last read from the dB.
	 * @throws SQLException Thrown when an I/O problem occurs executing the SQL.
	 */ 
    public boolean hasChangedSinceLastRead(Connection aConnection, DAOModel aDAOModel, String aString)
      throws SQLException
    { 
        boolean hasChanged = false; 
        AVSECRModel aAVSECRModel = ( AVSECRModel ) aDAOModel; 
        String selectColumns = "SELECT  COUNT(*)  FROM ";
        String connSchema = aString;
        DAOUtils.validString(connSchema);
        String selectTable = ".AVSECR ";
        String selectWhere = "WHERE SECR_USER_ID = ?  AND " +
                                   " TIME_STAMP = ?";
        String sql = selectColumns + connSchema + selectTable + selectWhere;
        ResultSet rs = null;
        DAOModelCollection list = new DAOModelCollection( aAVSECRModel.getModelName() );
        PreparedStatement prepStmt = aConnection.prepareStatement(sql);
        try {
            if (aAVSECRModel.getSecrUserId() == null) 
                prepStmt.setNull(1, Types.VARCHAR);
            else 
                prepStmt.setString(1, aAVSECRModel.getSecrUserId()); 

            if (aAVSECRModel.getTimeStamp() == null) 
                prepStmt.setNull(2, Types.TIMESTAMP);
            else 
                prepStmt.setTimestamp(2, aAVSECRModel.getTimeStamp()); 

            rs = prepStmt.executeQuery();
            while(rs.next()) { 
               if( rs.getInt(1) != 1 )  
                   hasChanged =  true;  
            }
        } finally {
            if (rs != null)
                rs.close(); 
            if (prepStmt != null)
                prepStmt.close();
        }
        return hasChanged;
    } 
}
