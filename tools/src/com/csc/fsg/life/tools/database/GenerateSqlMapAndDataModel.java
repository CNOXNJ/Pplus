/**
 * 
 */
package com.csc.fsg.life.tools.database;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

import org.apache.commons.dbcp.BasicDataSource;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.csc.fsg.life.tools.FieldMetaData;
import com.csc.fsg.life.tools.database.model.TableDescriptor;
import com.csc.fsg.life.tools.meta.*;


/**
 * @author BRAVAT
 * 
 */
public class GenerateSqlMapAndDataModel
{

	private DataModelSqlMapGeneratorProp dataModelSqlMapGeneratorProp;

	/** Map of Model Object name -> MetaDataEventFieldInfo object **/
	private Map<String, FieldMetaData> metadataEventInfosMap = null;
 

	/**
	   Creates a new instance from the speciifed Spring Configuration file
	   and meta data file.
	   @param configFile The spring configuration fiel with the DataModelSqlMapGeneratorProp
	   object defined in it.
	   @param metadataFilename The meta data file name.  This contains additional meta data
	   to be added to the generated model objects such as allowable value reference, required, etc.
	**/
	public GenerateSqlMapAndDataModel(String configFile, String metadataFilename, String rootDir) 
	{
		System.out.println("Config: " + configFile);
		System.out.println("Meta Data: " + metadataFilename);
		System.out.println("Root Dir: " + rootDir);
		ApplicationContext ctx = new FileSystemXmlApplicationContext(configFile);

		// get the properties
		DataModelSqlMapGeneratorProp props =
			(DataModelSqlMapGeneratorProp)ctx.getBean("dataModelSqlMapGeneratorProp");
		props.setRootDir(rootDir);

		this.dataModelSqlMapGeneratorProp = props;

        // build Event MetaData information
		try
		{
			metadataEventInfosMap = MetaDataParser.parse(metadataFilename);
		}
		catch(Exception e)
		{
			System.out.println("ERROR: Unable to load meta data file: " + metadataFilename);
			metadataEventInfosMap = new HashMap<String, FieldMetaData>();
		}
	}

	public DataModelSqlMapGeneratorProp getDataModelSqlMapGeneratorProp() {
		return dataModelSqlMapGeneratorProp;
	}

	/**
	 * @param args
	 */
	public static void main(String[] args)
	{
		if (args.length < 4) 
		{
			System.out.println("Usage config-file meta-data-file tableNames rootDir(Required) ");
			return;
		}
		
		String configFile = args[0];
		String metaFile = args[1];
		String rootDir = args[2];
		GenerateSqlMapAndDataModel generateSqlMapAndDataModel = 
			new GenerateSqlMapAndDataModel(configFile, metaFile, rootDir);

		// Build list of tables.
		List<String> tables = new ArrayList<String>();
		for(int i=2; i < args.length; i++)
			tables.add(args[i]);

		try
		{
			generateSqlMapAndDataModel.generate(tables);
		}
		catch(Exception e)
		{
			System.exit(1);
		}
	}

	public void generate(List<String> tableNames)
		throws Exception
	{
		for (Iterator<String> itt = tableNames.iterator(); itt.hasNext(); )
		{
			String tableName = itt.next();
			generate(new TableDescriptor(tableName));
		}
	}

	public void generate(TableDescriptor td)
		throws Exception
	{
		BasicDataSource basicDataSource = (BasicDataSource) dataModelSqlMapGeneratorProp.getJndiDataSource();
		IDatabaseGen generator = (IDatabaseGen) dataModelSqlMapGeneratorProp.getGenerator();

		try {
			generator.generate(td, dataModelSqlMapGeneratorProp, metadataEventInfosMap);
		} catch (SQLException e) {
			System.err.println("Connection to database failed");
			System.err.println("  " + e.getMessage());
			System.err.println("  Connection info:");
			System.err.println("    driverClassName: " + basicDataSource.getDriverClassName());
			System.err.println("    url:             " + basicDataSource.getUrl());
			System.err.println("    username:        " + basicDataSource.getUsername());
			System.err.println("** NO CLASSES GENERATED **");
			throw e;
		} catch (IOException e) {
			e.printStackTrace();
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}
}
