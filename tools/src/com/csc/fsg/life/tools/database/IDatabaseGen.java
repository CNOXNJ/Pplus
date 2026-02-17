/**
 * 
 */
package com.csc.fsg.life.tools.database;

import java.io.*;
import java.sql.SQLException;
import java.util.Map;


import com.csc.fsg.life.tools.FieldMetaData;
import com.csc.fsg.life.tools.database.model.TableDescriptor;


/**
 * @author BRAVAT
 *
 */
public interface IDatabaseGen {
	
	/**
	 * @param tableName
	 * @param props
	 * @throws SQLException
	 * @throws IOException
	 * @throws Exception
	 */
	public void generate(TableDescriptor              td, 
						 DataModelSqlMapGeneratorProp props, 
						 Map<String, FieldMetaData>                          metadataEventInfosMap) 
        throws SQLException, IOException, Exception;

}
