/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.copybook.install;

import java.io.*;
import java.sql.*;

import javax.xml.parsers.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.*;

import com.csc.fsg.life.tools.copybook.model.*;
import com.csc.fsg.life.tools.xml.*;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.serverutils.FileUtil;
import com.csc.fsg.life.xg.servlet.*;
import com.csc.fsg.life.xg.treemodels.copybook.*;


 /**
 * CIPTBL class will provide support to add field definition entries to and
 * delete field definition entries from the CIPTBL database.
 *
 * Creation date: (12/10/01)
 * @author: David Romano
 */
public class CIPTBL {

	private static final Log log = LogFactory.getLog(CIPTBL.class);
	
    // SQL COMMAND FRAGMENTS
    private final static String INSERT_CIPTBL          = "insert into ";
    private final static String VALUES_CIPTBL          = " values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    private final static String DELETE_CIPTBL_COPYBOOK = "delete from ";
    private final static String WHERE_COPYBOOK_ID    = " where copybook_id = ?";

    // Database Info
    private String schema;
	private String envKey;
	private EnvironmentInitializer env;

    public CIPTBL(String envKey)
	{
    	this.envKey = envKey;
    	env = EnvironmentInitializer.getInstance(envKey);
    }

    private final Connection getConnection() throws SQLException{

        EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
        javax.sql.DataSource ds = env.getJndiDataSource();
        return ds.getConnection();
    }

    private final String getDbSchema(){

        EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
        return env.getDbSchema();
    }
    /**
     * Adds all the Field Definitioon Entries contained in the array to the Copybook
     * Interpreter (CIPTBL) database defining the fields of the copybook.
     *
     * @param copybookName - (String) Copybook name in which entries are added for
     * @param fde - (Field Definition Entry[]) Field Definition Entry Array for
     *              the field of the copybook which are to be added to the Copybook
     *              Interpreter (CIPTBL) Table
     */
    public void addFieldEntries(int copybook_id, FieldDefinitionEntry[] fde){
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement prepstmt = null;
        try {
            conn = getConnection();
            schema = getDbSchema();

            // create SQL to add all rows for a copybook
            StringBuffer addSQL = new StringBuffer();
            addSQL.append(INSERT_CIPTBL);
            addSQL.append(schema);
            addSQL.append('.');
            addSQL.append("XGCIP");
            addSQL.append(VALUES_CIPTBL);
            prepstmt = conn.prepareStatement(addSQL.toString());

            // create SQL to add all rows for a copybook
            for (int i = 0; i < fde.length; i++) {
                prepstmt.setInt(1, copybook_id);
                prepstmt.setInt(2, fde[i].getFieldId());
                prepstmt.setString(3, fde[i].getFieldName());
                prepstmt.setInt(4, fde[i].getParentFieldId());
                prepstmt.setString(5, fde[i].getFieldType());
                prepstmt.setInt(6, fde[i].getOffset());
                prepstmt.setInt(7, fde[i].getDataLength());
                prepstmt.setString(8, fde[i].getDataType());
                prepstmt.setInt(9, fde[i].getDataScale());
                prepstmt.setInt(10, fde[i].getNbrOfOccurs());
                prepstmt.setInt(11, fde[i].getRedefinesFieldId());
              //prepstmt.setInt(12, fde[i].getDependingOnFieldId());
                prepstmt.addBatch();
            }

            // execute the SQL
            int [] updateCounts = prepstmt.executeBatch();
            log.info("INSERTED "+updateCounts.length+" RECORDS OF "+copybook_id+" INTO CIPTBL");
        }
        catch (Exception sqlE) {
        	log.error("", sqlE);
		} finally {
			ConnUtils.closeResultSet(rs);
			ConnUtils.closePreparedStatement(prepstmt);
			ConnUtils.releaseConnection(conn);
        }
    }

    public void saveFieldEntriesToXML(CopyBook copybook, FieldDefinitionEntry[] fde){
        String systemName = copybook.getSystem().trim();
        String copybookName = copybook.getName();
        saveFieldEntriesToXML(copybookName, systemName, fde);
    }

    public void saveFieldEntriesToXML(String copybookName, String systemName, FieldDefinitionEntry[] fde){
        log.info("Saving copybook: " + copybookName + " as XML.");
        BufferedWriter fileWriter = null;
        try
        {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document copybookDOM = builder.newDocument();
            Element root = copybookDOM.createElement("COPYBOOK");
            root.setAttribute("fieldCount",""+fde.length);
            copybookDOM.appendChild(root);

            for (int i = 0; i < fde.length; i++) {
                Element fdeElement = fdeToXMLElement(copybookDOM,fde[i]);
                root.appendChild(fdeElement);
            }

            // Write DOM to XML in string buffer
            XmlWriter writer = new XmlWriter(copybookDOM);
            StringBuffer contentsSB = new StringBuffer();
            writer.printDOM(copybookDOM, contentsSB);
            String contents = contentsSB.toString();

            // Save XML to file system.
            EnvironmentInitializer envInstance = EnvironmentInitializer.getInstance(envKey);
            String location = envInstance.getCopybookMetaDir();
            File copybookMetaDir = new File(location+systemName);
            copybookMetaDir.mkdirs();
            //File copybookFile = new File(copybookMetaDir,copybookName+"-"+copybook_id+".xml");
            File copybookFile = new File(copybookMetaDir,copybookName+".xml");
			fileWriter = new BufferedWriter( new FileWriter(copybookFile) );
            fileWriter.write( contents, 0, contents.length());
        }
        catch (Exception e){
            log.error("", e);
        } finally {
        	try {
				FileUtil.safeClose(fileWriter);
			} catch (IOException e) {
	            log.error("", e);
			}
        }
    }


    private Element fdeToXMLElement(Document copybookDOM, FieldDefinitionEntry entry) {
		Element fdeElement = copybookDOM.createElement("FDE");
		fdeElement.setAttribute("fieldId", ""+entry.getFieldId());
		fdeElement.setAttribute("fieldName", entry.getFieldName());
		fdeElement.setAttribute("parentFieldId", ""+entry.getParentFieldId());
		fdeElement.setAttribute("fieldType", entry.getFieldType());
		fdeElement.setAttribute("offSet", ""+entry.getOffset());
		fdeElement.setAttribute("dataLength", ""+entry.getDataLength());
		fdeElement.setAttribute("dataType", entry.getDataType());
		fdeElement.setAttribute("dataScale", ""+entry.getDataScale());
		fdeElement.setAttribute("nbrOfOccurs", ""+entry.getNbrOfOccurs());
		fdeElement.setAttribute("redefinesFieldId", ""+entry.getRedefinesFieldId());
        return fdeElement;
    }

    public void deleteCopybookXML(int copybook_id)
    {
        String location = env.getCopybookDir();
        File copybookFile = new File(location,"Copybook"+copybook_id+".xml");
        if( copybookFile.exists() )
            copybookFile.delete();

    }
    /**
     * Deletes all of the ciptbl entries for a copybook.
     *
     * @param copybookName - (String) Copybook name in which entries should be deleted
     */
    public void deleteCopybookEntries(int copybook_id)
		throws SQLException
	{
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement prepstmt = null;
        try {
            conn = getConnection();
            schema = getDbSchema();

            // create SQL to delete all rows for a copybook
            StringBuffer deleteSQL = new StringBuffer();
            deleteSQL.append(DELETE_CIPTBL_COPYBOOK);
            deleteSQL.append(schema);
            deleteSQL.append('.');
            deleteSQL.append("XGCIP");
            deleteSQL.append(WHERE_COPYBOOK_ID);
            prepstmt = conn.prepareStatement(deleteSQL.toString());
            prepstmt.setInt(1,copybook_id);

            // execute the SQL
            int i = prepstmt.executeUpdate();

            log.info("DELETED "+i+" RECORDS OF "+copybook_id+" FROM CIPTBL");
        }
        catch (SQLException sqlE) {
        	log.error("", sqlE);
        	throw sqlE;
		} finally {
			ConnUtils.closeResultSet(rs);
			ConnUtils.closePreparedStatement(prepstmt);
			ConnUtils.releaseConnection(conn);
        }
    }
}
