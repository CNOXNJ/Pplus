package com.csc.fsg.life.tools.database;

import java.io.*;
import java.sql.*;
import java.util.*;

import javax.sql.*;

import org.apache.velocity.*;
import org.apache.velocity.app.*;
import org.apache.velocity.exception.*;

import com.csc.fsg.life.tools.FieldMetaData;
import com.csc.fsg.life.tools.copybook.utility.*;
import com.csc.fsg.life.tools.daogen.exception.*;
import com.csc.fsg.life.tools.meta.*;

import com.csc.fsg.life.tools.database.model.TableDescriptor;


public class DataModelSqlMapGenerator implements IDatabaseGen
{

    /*
     * (non-Javadoc)
     * 
     * @see com.csc.fsg.life.tools.database.IDataModelSqlMapGen#generate(java.lang.String,
     *      com.csc.fsg.life.tools.database.DataModelSqlMapGeneratorProp)
     */
    public void generate(TableDescriptor              td, 
						 DataModelSqlMapGeneratorProp props,
						 Map<String, FieldMetaData>                          metadataEventInfosMap)
		throws Exception
    {
        String databaseSchema = props.getDatabaseSchema();
        DataSource dataSource = props.getJndiDataSource();
        Connection conn = null;
		try
		{
			conn = dataSource.getConnection();
			ResultSetMetaData columnMetaData =
				TableMetaData.getColumnMetaData(databaseSchema, td.getName(), conn, databaseSchema);
			List<ColumnData> columnDataList = getColumnDataList(td, columnMetaData, props);

			// create primary key information
			List<String> primaryKeys = TableMetaData.getPrimaryKeys(databaseSchema, td.getName(), conn);
			
			// create list for only the primary Keys
			List<ColumnData> onlyPrimaryKeys = new ArrayList<ColumnData>();
			List<ColumnData> nonPrimaryKeys = new ArrayList<ColumnData>();

			// update column information with primary key info
			processPrimaryKeyInfo(columnDataList, primaryKeys, onlyPrimaryKeys, nonPrimaryKeys);
			
			// update column information with sorting info
			processSortingInfo(columnDataList, new ArrayList());
			
			// initialize Velocity
			VelocityEngine ve = intializeVelocity(props);

			// update Table Name for Proper Naming

			// primaryColumnNames
			String primaryKeyModelColumnNames = "";
			for (Iterator<ColumnData> iter = onlyPrimaryKeys.iterator(); iter.hasNext();) {
				ColumnData element = iter.next();
				primaryKeyModelColumnNames = primaryKeyModelColumnNames
                    + element.getUpperCaseFieldName(element.getModelColumnName());
			}

			// Add meta data to each column for this object.
			Map modelMetaDataMap = MetaDataParser.getSubMap(metadataEventInfosMap, 
															td.getPackageName(), 
															td.getInterfaceName());
			for(Iterator<ColumnData> itt = columnDataList.iterator();  itt.hasNext();)
			{
				ColumnData nextCD = itt.next();
				FieldMetaData metadata = (FieldMetaData)modelMetaDataMap.get(nextCD.getModelColumnName().toLowerCase());
				if (metadata != null)
				{
					nextCD.setRequired(metadata.isRequired());
					nextCD.setAvRef(metadata.getAvref());
				}
			}

			// now generate Sql Map
			generateSqlMap(td, props, columnDataList, onlyPrimaryKeys, nonPrimaryKeys, ve,
						   primaryKeyModelColumnNames);

			// generate Model Interface
			generateModelInterface(td, props, columnDataList, metadataEventInfosMap, ve);

			// generate Model
			generateModelClass(td,props, columnDataList, ve);

			// generate DAO Interface
			generateDataAccessObjectInterface(td,props, columnDataList, onlyPrimaryKeys, ve,
											  primaryKeyModelColumnNames);
        
			// generate DAO Class
			generateDataAccessObjectClass(td, props, columnDataList, onlyPrimaryKeys, ve,
												primaryKeyModelColumnNames);

			// generate Data Section
			//generateDataSection(td, props, columnDataList, ve);
		}
		finally
		{
			if (conn != null)
				conn.close();
		}
    }

    private void generateDataSection(TableDescriptor tableDescriptor,
                                     DataModelSqlMapGeneratorProp props,
                                     List columnDataList,
                                     VelocityEngine ve)
            throws ResourceNotFoundException, ParseErrorException, Exception,
            MethodInvocationException, IOException
    {

        System.out.println("Generating Data Section ");

        // generate dataSection
        Template t = ve.getTemplate("datasection.vm");

        String interFaceName = tableDescriptor.getInterfaceName();

        VelocityContext context = new VelocityContext();

        TemplateUtility utility = new TemplateUtility();
        context.put("utility", utility);

        // list of ColumnDataList
        context.put("ColumnDataList", columnDataList);
        context.put("interFaceName", interFaceName);
        context.put("alias", TemplateUtility.capitalizeFirstChar(tableDescriptor.getName().toLowerCase()));
        context.put("tableName", TemplateUtility.capitalizeFirstChar(tableDescriptor.getName().toLowerCase()));
        context.put("axpackage", tableDescriptor.getName().toLowerCase());
        context.put("businessObject", TemplateUtility.capitalizeFirstChar(interFaceName));

        // write template as string
        StringWriter dataSectionString = new StringWriter();
        String fileName = TemplateUtility.capitalizeFirstChar(tableDescriptor.getName().toLowerCase()) + ".xml";

        String rootDirectory = props.getDataSectionLocation();
        String checkedInSourceDir = props.getCheckedInSourceLocation();

        writeToTemplate(props, t, context, dataSectionString, "", fileName, rootDirectory,checkedInSourceDir);
    }

    private void generateModelClass(TableDescriptor tableDescriptor,
                                    DataModelSqlMapGeneratorProp props,
                                    List<ColumnData> columnDataList,
                                    VelocityEngine ve)
            throws ResourceNotFoundException, ParseErrorException, Exception,
            MethodInvocationException, IOException
    {

        System.out.println("Generating Data Model ");

        // generate Model
        // get template
        Template t = ve.getTemplate("DataModelClass.vm");

        VelocityContext context = new VelocityContext();

        String interFaceName = tableDescriptor.getInterfaceName();
        String modelClassName = tableDescriptor.getImplClassName();

//      Model class Name
        String productPackage = null; 
        if(tableDescriptor.getPackageName() != null)
        	productPackage = tableDescriptor.getPackageName();
        
        
        String packageName = props.getBasePackage()+"." + productPackage + ".bo";

        // list of ColumnDataList
        context.put("ColumnDataList", columnDataList);
        context.put("interfaceName", interFaceName);
        context.put("modelClassName", modelClassName);
        context.put("package", packageName);
		context.put("td", tableDescriptor);

        // write template as string
        StringWriter modelInetrFaceString = new StringWriter();
        packageName = packageName.replace('.', '/');
        String fileName = TemplateUtility.capitalizeFirstChar(modelClassName) + ".java";

        String rootDirectory = props.getSourceLocation();
        String checkedInSourceDir = props.getCheckedInSourceLocation();

        writeToTemplate(props, t, context, modelInetrFaceString, packageName, fileName,
                rootDirectory,checkedInSourceDir);
    }

    private void generateModelInterface(TableDescriptor tableDescriptor,
                                        DataModelSqlMapGeneratorProp props,
                                        List<ColumnData> columnDataList,
										Map<String, FieldMetaData> metadataEventInfosMap,
                                        VelocityEngine ve)
            throws ResourceNotFoundException, ParseErrorException, Exception,
            MethodInvocationException, IOException
    {

        System.out.println("Generating Data Model Interface");

        String interFaceName = tableDescriptor.getInterfaceName();

        // get template
        Template t = ve.getTemplate("DataModelInterface.vm");

        VelocityContext context = new VelocityContext();

        String productPackage = null; 
        if(tableDescriptor.getPackageName() != null)
        	productPackage = tableDescriptor.getPackageName();
        
        String packageName = props.getBasePackage()+"." + productPackage + ".bo";
        String archPackageName = props.getBasePackage() + ".arch.bo";
        // setup utility class
        // context.put("utility", new TemplateUtility());

		// Only include the arch package if there is a customer interface and 
		// the arch package is different than the current package.
		boolean includeArch = false;
		if (tableDescriptor.isCustomInterface() && 
			!packageName.equals(archPackageName))
			includeArch = true;

        // list of ColumnDataList
        context.put("ColumnDataList", columnDataList);
        context.put("interfaceName", interFaceName);
        context.put("package", packageName);
		context.put("archPackage", archPackageName);
		context.put("includeArchPackage", (includeArch ? Boolean.TRUE : Boolean.FALSE));
		context.put("td", tableDescriptor);

        // write template as string
        StringWriter modelInetrFaceString = new StringWriter();
        packageName = packageName.replace('.', '/');
        String fileName = interFaceName + ".java";

        String rootDirectory = props.getSourceLocation();
        String checkedInSourceDir = props.getCheckedInSourceLocation();

        writeToTemplate(props, t, context, modelInetrFaceString, packageName, fileName,
                rootDirectory,checkedInSourceDir);
    }

    private void generateDataAccessObjectInterface(TableDescriptor tableDescriptor,
                                                   DataModelSqlMapGeneratorProp props,
                                                   List<ColumnData> columnDataList,
                                                   List<ColumnData> onlyPrimaryKeys,
                                                   VelocityEngine ve,
                                                   String primaryKeyModelColumnNames)
            throws Exception
    {

        System.out.println("Generating Data Access Object Interface");

        String interFaceName = tableDescriptor.getName().toLowerCase() + "DAO";

        // get template
        Template t = ve.getTemplate("DataAccessObjectInterface.vm");

        VelocityContext context = new VelocityContext();

        String productPackage = null; 
        if(tableDescriptor.getPackageName() != null)
        	productPackage = tableDescriptor.getPackageName();
        
        
        String packageName = props.getBasePackage()+"." + productPackage + ".dao";

        productPackage = null; 
        if(tableDescriptor.getPackageName() != null)
        	productPackage = tableDescriptor.getPackageName();
        
        
        String modelPackage = props.getBasePackage()+"." + productPackage + ".bo";
        
        
        String modelClassName = tableDescriptor.getName().toLowerCase() + "Model";
        
        // list of ColumnDataList
        context.put("tableName", tableDescriptor.getName());
        context.put("PrimaryKeyList", onlyPrimaryKeys);
        context.put("PrimaryKeyNames", primaryKeyModelColumnNames);
        context.put("ColumnDataList", columnDataList);
        context.put("interfaceName", TemplateUtility.capitalizeFirstChar(interFaceName));
        context.put("modelClassName", TemplateUtility.capitalizeFirstChar(modelClassName));
        context.put("package", packageName);
        context.put("modelPackage", modelPackage);
		context.put("td", tableDescriptor);

        // write template as string
        StringWriter modelInetrFaceString = new StringWriter();
        packageName = packageName.replace('.', '/');
        String fileName = TemplateUtility.capitalizeFirstChar(interFaceName) + ".java";

        String rootDirectory = props.getSourceLocation() + File.separator + "";
        String checkedInSourceDir = props.getCheckedInSourceLocation();

        writeToTemplate(props, t, context, modelInetrFaceString, packageName, fileName,
                rootDirectory,checkedInSourceDir);
    }

    private void generateDataAccessObjectClass(TableDescriptor tableDescriptor,
                                               DataModelSqlMapGeneratorProp props,
                                               List<ColumnData> columnDataList,
                                               List<ColumnData> onlyPrimaryKeys,
                                               VelocityEngine ve,
                                               String primaryKeyModelColumnNames)
            throws Exception
    {

        System.out.println("Generating Data Access Object ");

		String tableName = tableDescriptor.getName();
        String interFaceName = tableName.toLowerCase() + "DAO";
        String className = tableName.toLowerCase() + "DAOImpl";

        // get template
        Template t = ve.getTemplate("DataAccessObjectClass.vm");

        VelocityContext context = new VelocityContext();

        String productPackage = null; 
        if(tableDescriptor.getPackageName() != null)
        	productPackage = tableDescriptor.getPackageName();
        
        
        String packageName = props.getBasePackage()+"." + productPackage + ".dao";

        productPackage = null; 
        if(tableDescriptor.getPackageName() != null)
        	productPackage = tableDescriptor.getPackageName();
        
        
        String modelPackage = props.getBasePackage()+"." + productPackage + ".bo";
        
        String modelClassName = tableName.toLowerCase() + "Model";
        
        // list of ColumnDataList
        context.put("tableName", tableName);
        context.put("PrimaryKeyList", onlyPrimaryKeys);
        context.put("PrimaryKeyNames", primaryKeyModelColumnNames);
        context.put("ColumnDataList", columnDataList);
        context.put("interfaceName", TemplateUtility.capitalizeFirstChar(interFaceName));
        context.put("modelClassName", TemplateUtility.capitalizeFirstChar(modelClassName));
        context.put("className", TemplateUtility.capitalizeFirstChar(className));
        context.put("package", packageName);
        context.put("modelPackage", modelPackage);
		context.put("td", tableDescriptor);

        // write template as string
        StringWriter modelInetrFaceString = new StringWriter();
        packageName = packageName.replace('.', '/');
        String fileName = TemplateUtility.capitalizeFirstChar(className) + ".java";

        String rootDirectory = props.getSourceLocation() + File.separator + "";
        String checkedInSourceDir = props.getCheckedInSourceLocation();

        writeToTemplate(props, t, context, modelInetrFaceString, packageName, fileName,
                rootDirectory,checkedInSourceDir);
    }

    /**
     * @param tableName
     * @param props
     * @param dataModels
     * @param onlyPrimaryKeys
     * @param ve
     * @param fullyQualifiedClassNameForModel
     * @param primaryKeyModelColumnNames
     * @throws ResourceNotFoundException
     * @throws ParseErrorException
     * @throws Exception
     * @throws MethodInvocationException
     * @throws IOException
     */
    private void generateSqlMap(TableDescriptor td,
                                DataModelSqlMapGeneratorProp props,
                                List<ColumnData> columnDataList,
                                List<ColumnData> onlyPrimaryKeys,
								List<ColumnData> nonPrimaryKeys,
                                VelocityEngine ve,
                                String primaryKeyModelColumnNames)
            throws ResourceNotFoundException, ParseErrorException, Exception,
            MethodInvocationException, IOException
    {
		String tableName = td.getName();
		
        System.out.println("Generating Sql Map");

        // get template
        Template t = ve.getTemplate("SqlMap.vm");

        // Model class Name
        String productPackage = null; 
        if(td.getPackageName() != null)
        	productPackage = td.getPackageName();
        
        
        String packageName = props.getBasePackage()+"." + productPackage + ".bo";
        String fullyQualifiedClassNameForModel = packageName + "."
                + TemplateUtility.capitalizeFirstChar(tableName.toLowerCase()) + "ModelImpl";

        VelocityContext context = new VelocityContext();

        // setup utility class
        context.put("utility", new TemplateUtility());

        // list of ColumnDataList
        context.put("ColumnDataList", columnDataList);

        // primarykeylist
        context.put("PrimaryKeyList", onlyPrimaryKeys);
		context.put("NonPrimaryKeyList", nonPrimaryKeys);

        // fullyQualifiedClassNameForModel
        context.put("fullyQualifiedClassNameForModel", fullyQualifiedClassNameForModel);

        context.put("PrimaryKeyNames", primaryKeyModelColumnNames);
        context.put("alias", tableName);
        context.put("tableName", tableName);
		context.put("td", td);
		
        // write template as string
        StringWriter sqlMapString = new StringWriter();
        String fileName = tableName + ".xml";

        String rootDirectory = props.getSqlMapLocation();
        String checkedInSourceDir = props.getCheckedInSqlMapDir();

        writeToTemplate(props, t, context, sqlMapString, "", fileName, rootDirectory,checkedInSourceDir);
    }

    /**
     * @param props
     * @return
     * @throws Exception
     */
    private VelocityEngine intializeVelocity(DataModelSqlMapGeneratorProp props)
            throws Exception
    {
        VelocityEngine ve = new VelocityEngine();
        String velocityTemplate = props.getVelocityTemplateLocation();
        ve.setProperty(VelocityEngine.FILE_RESOURCE_LOADER_PATH, velocityTemplate);
        ve.init();
        return ve;
    }

    /**
     * @param tableName
     * @param props
     * @param t
     * @param context
     * @param resultString
     * @throws ResourceNotFoundException
     * @throws ParseErrorException
     * @throws MethodInvocationException
     * @throws Exception
     * @throws IOException
     */
    private void writeToTemplate(DataModelSqlMapGeneratorProp props,
                                 Template t,
                                 VelocityContext context,
                                 StringWriter resultString,
                                 String packageName,
                                 String fileName,                                 
                                 String rootDirectory,
                                 String checkedInsourceDirectory)
            throws ResourceNotFoundException, ParseErrorException, MethodInvocationException,
            Exception, IOException
    {

        StringBuffer testBuf = new StringBuffer(checkedInsourceDirectory);
        if (packageName != null && packageName.trim().length() > 0)
        {
        	testBuf.append("/");
        	testBuf.append(packageName);
        }

        testBuf.append("/");
        testBuf.append(fileName);
        
        File testFile = new File(testBuf.toString());
        if (testFile.exists())
        {
        	System.out.println("   Warning: Target file " + testFile.getCanonicalPath());
			System.out.println("   Warning: Target file already exists - discarding generated contents.");
        	return;
        }
        
        t.merge(context, resultString);

        File packageFile = new File(rootDirectory + "/" + packageName);
        packageFile.mkdirs();
        String fullfilename = packageFile + "/" + fileName;
        System.out.println("Operation Completed succesfully; generated file: ");
		System.out.println("   " + fullfilename);

        FileWriter fileWriter = new FileWriter(fullfilename);
        fileWriter.write(resultString.toString());
        fileWriter.flush();
        fileWriter.close();
    }

    /**
     * @param tableName
     * @param columnMetaData
     * @param props
     * @return
     * @throws Exception
     */
    private List<ColumnData> getColumnDataList(TableDescriptor td,
                                   ResultSetMetaData columnMetaData,
                                   DataModelSqlMapGeneratorProp props)
            throws Exception
    {
        return TableMetaData.createColumnDataList(td, columnMetaData, props);
    }

    /**
     * @param dataModels
     * @param primaryKeys
     * @param onlyPrimaryKeyList
     * @throws SQLException
     * @throws SrcGenBaseException
     */
    private void processPrimaryKeyInfo(List<ColumnData> dataModels, 
									   List<String> primaryKeys, 
									   List<ColumnData> onlyPrimaryKeyList,
									   List<ColumnData> nonPrimaryKeyList)
            throws SQLException, SrcGenBaseException
    {
        int keyCount = primaryKeys.size();
        if (keyCount > 0)
		{        
			// Loop over columns and determine for each column if it is a key or not.
			int colCount = dataModels.size();
			for (int i = 0; i < colCount; i++) 
			{
				ColumnData model = dataModels.get(i);
				String colName = model.getColumnName();
				if (primaryKeys.contains(colName))
				{
					model.setPrimaryKey(true);
					onlyPrimaryKeyList.add(model);
				}
				else
				{
					nonPrimaryKeyList.add(model);
				}
            }
        }
		else 
		{
            // table has no keys defined, so use all columns
            int colCount = dataModels.size();
            for (int i = 0; i < colCount; i++) 
			{
                ColumnData model = dataModels.get(i);
                onlyPrimaryKeyList.add(model);
            }
        }
    }

    /**
     * @param dataModels
     * @param colName
     * @param sortIndex
     * @throws SQLException
     * @throws SrcGenBaseException
     */
    private void updateSortingInfo(List<ColumnData> dataModels, String colName, int sortIndex)
            throws SQLException, SrcGenBaseException
    {
        int colCount = dataModels.size();
        ColumnData model = null;
        for (int i = 0; i < colCount; i++) {
            model = dataModels.get(i);
            if (model.getColumnName().equalsIgnoreCase(colName)) {
                model.setSortIndex(sortIndex);
                i = colCount;
            }
        }
    }

    /**
     * @param columnHolders
     * @param orderCols
     * @throws SQLException
     * @throws SrcGenBaseException
     */
    private void processSortingInfo(List<ColumnData> columnHolders, List orderCols)
            throws SQLException, SrcGenBaseException
    {
        int colCount = orderCols.size();
        for (int i = 0; i < colCount; i++) {
            updateSortingInfo(columnHolders, (String) orderCols.get(i), i);
        }
    }

}
