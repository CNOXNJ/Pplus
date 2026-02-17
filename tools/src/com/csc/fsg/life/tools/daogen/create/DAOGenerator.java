package com.csc.fsg.life.tools.daogen.create;

import com.csc.fsg.life.tools.daogen.entity.*;
import com.csc.fsg.life.tools.daogen.exception.*;

import java.io.*;
import java.sql.*;
import java.util.*;

import java.text.MessageFormat;

public class DAOGenerator
{
    private String generatedColumn;
    private boolean generateAuditCall;
    private boolean isGeneratingExtension;

	protected StatementText st = null;

    public DAOGenerator()
		throws SrcGenBaseException
	{
		st = new StatementText();
        generatedColumn = null;
        generateAuditCall = false;
        isGeneratingExtension = false;
    }

    public void setGenerateAuditCall(boolean flag)
    {
        generateAuditCall = flag;
    }

    public void generateDAOExtension(String table,
                                     String javaFilenameprefix,
                                     List<String> primaryKeys)
      throws SrcGenBaseException
    {
        generateDAOExtension(table, javaFilenameprefix, primaryKeys, new ArrayList());
    }

    public void generateDAOExtension(String table,
                                     String JavaFilenameprefix,
                                     List<String> primaryKeys,
                                     List orderCols)
        throws SrcGenBaseException
    {
        isGeneratingExtension = true;

        //TODO access schema from new config structure based on table name
        String connSchema = PropertyLoader.getInstance().getProperty("DataBase.schema");
        String tableName = table.toUpperCase();
        String connSchemaTableName = connSchema + "." + tableName;
        try {
            //create column information
            ResultSetMetaData columnMetaData = DBAccess.getColumnMetaData(connSchemaTableName);
            List<ColumnHolder> columnHolders = getColumnHolders(table, columnMetaData);

            //update column information with primary key info
            processPrimaryKeyInfo(columnHolders, primaryKeys);

            //update column information with sorting info
            processSortingInfo(columnHolders, orderCols);

            //createClass add FieldEntity
            String JavaDAOFilenamesuffix = PropertyLoader.getInstance().getProperty("DAOExt");
            String JavaDAOExtnFilenamesuffix = PropertyLoader.getInstance().getProperty("DAOExtensionExt");
            String JavaValFilenamesuffix = PropertyLoader.getInstance().getProperty("ValueObjectEXT");

            String daoClassName = table + JavaDAOFilenamesuffix;
            String daoextnClassName = JavaFilenameprefix + JavaDAOExtnFilenamesuffix;
            String valClassName = table + JavaValFilenamesuffix;

            String packageName = PropertyLoader.getInstance().getProperty("DAOPackageName");
            PackageEntity packageEntity = new PackageEntity(packageName);

            ClassEntity classEntity = new ClassEntity(daoextnClassName, daoClassName);
            classEntity.addEntity(packageEntity);

			// Add the import statements.
			addImports(classEntity, getImportList());

            classEntity.addEntity(this.createDeleteMethod(tableName, columnHolders, valClassName, false));
            classEntity.addEntity(this.createSelectByKeyMethod(tableName, columnHolders, valClassName));

            //write the class to file
            ClassEntityWriter.write(classEntity);
        }
        catch (Exception ex) {
            ex.printStackTrace();
            throw new SrcGenBaseException("Failed to create class");
        }
    }

    public void generateDAOStoredProcedure(String procName)
        throws SrcGenBaseException
    {
        try
        {
            String connSchema = PropertyLoader.getInstance().getProperty("DataBase.schema");
            Connection conn = DBAccess.getConnection();
            DatabaseMetaData dbmd = conn.getMetaData();

            //createClass add FieldEntity
            String JavaDAOFilenamesuffix = PropertyLoader.getInstance().getProperty("DAOExt");
            String JavaDAOProcFilenamesuffix = PropertyLoader.getInstance().getProperty("DAOProcExt");
            String JavaValFilenamesuffix = PropertyLoader.getInstance().getProperty("ValueObjectEXT");

            String daoClassName = procName + JavaDAOFilenamesuffix;
            String daoextnClassName = procName + JavaDAOProcFilenamesuffix;
            String valClassName = procName + JavaValFilenamesuffix;

            String packageName = PropertyLoader.getInstance().getProperty("DAOPackageName");
            PackageEntity packageEntity = new PackageEntity(packageName);

            ClassEntity classEntity = new ClassEntity(daoextnClassName, null);
            classEntity.addEntity(packageEntity);

			// Add the import statements.
			addImports(classEntity, getImportList());

            ArrayList<ColumnHolder> columnHolders = new ArrayList<ColumnHolder>();
            System.out.println("Obtaining column information for procedure: " + procName);
            ResultSet rs = dbmd.getProcedureColumns(null, connSchema, procName, null);

            while (rs.next())
            {
               String columnName = rs.getString("COLUMN_NAME");
               String dataType = rs.getString("TYPE_NAME");
               ColumnHolder holder = new ColumnHolder(columnName, dataType);
               holder.inputOutputType = new Integer(rs.getString("COLUMN_TYPE")).intValue();
               holder.var_size = rs.getInt("LENGTH");
               columnHolders.add(holder);

               System.out.print(rs.getString("COLUMN_NAME") + " - ");
               int type = new Integer(rs.getString("COLUMN_TYPE")).intValue();
               if (type == DatabaseMetaData.procedureColumnIn)
                   System.out.print("procedureColumnIn");
               else if (type == DatabaseMetaData.procedureColumnInOut)
                   System.out.print("procedureColumnInOut");
               else if (type == DatabaseMetaData.procedureColumnOut)
                   System.out.print("procedureColumnOut");
               else if (type == DatabaseMetaData.procedureColumnUnknown)
                   System.out.print("procedureColumnUnknown");
               else
                   System.out.print("Unknown type: " + type);

               System.out.println(" - " + rs.getString("DATA_TYPE"));
            }

            classEntity.addEntity(createInvokeMethod(procName, columnHolders, valClassName));

            //write the class to file
            ClassEntityWriter.write(classEntity);
        }
        catch (Exception e)
        {
          e.printStackTrace();
        }

    }

	/**
	 **/
	protected List<String> getImportList()
        throws SrcGenBaseException
	{
		List<String> imports = new ArrayList<String>();

		imports.add("java.sql.*");
		imports.add("java.util.ArrayList");
		imports.add("java.io.Serializable");
		imports.add("com.csc.fsg.life.dbutils.*");
		imports.add("com.csc.fsg.life.dao.model.*");
		imports.add("com.csc.fsg.life.dao.dataaccessor.*");
		imports.add(PropertyLoader.getInstance().getProperty("ModelPackageName") + ".*");

		return imports;
	}

	/**
	   Add the list of imports to the class.
	**/
	protected void addImports(ClassEntity classEntity, List<String> importList)
	{

		for(Iterator<String> itt = importList.iterator(); itt.hasNext();)
		{
			String nextImport = itt.next();
			String nextImportPkg = "";
			String nextImportClass = null;

			// If no * then single class import
			int idx = nextImport.indexOf("*");
			if (idx < 0)
			{
				idx = nextImport.lastIndexOf(".");
				nextImportPkg = nextImport.substring(0, idx);
				nextImportClass = nextImport.substring(idx+1);
			}

			// Else package import
			else
			{
				nextImportPkg = nextImport.substring(0, (idx-1));
			}

			if (nextImportClass == null)
				classEntity.addEntity(new ImportEntity(nextImportPkg));
			else
				classEntity.addEntity(new ImportEntity(nextImportPkg, nextImportClass));
		}
	}

	/**
	   Override this method if you need to add data to the
	   columns that is project specific after they are built.
	   @param tableName The table the columns exist on,
	   empty string means multiple tables or unknown.
	   @param columnMetaData SQL meta data returned from SQL call.
	   @return List of ColumnHolder objects.
	**/
	protected List<ColumnHolder> getColumnHolders(String tableName,
                                    ResultSetMetaData columnMetaData)
		throws SQLException,
			   SrcGenBaseException
	{
		return DBAccess.createColumnHolders(columnMetaData);
	}


    public void generateDAOFromSQL(String sql,
                                   String javaFilenameprefix)
        throws SrcGenBaseException
    {
        //TO DO access schema from new config structure based on table name
        try {
            //create column information
            ResultSetMetaData columnMetaData = DBAccess.getColumnMetaDataFromSQL(sql);
            List<ColumnHolder> columnHolders = getColumnHolders("", columnMetaData);

            //createClass add FieldEntity
            String JavaDAOFilenamesuffix = PropertyLoader.getInstance().getProperty("DAOExt");
            String JavaValFilenamesuffix = PropertyLoader.getInstance().getProperty("ValueObjectEXT");

            String daoClassName = javaFilenameprefix + JavaDAOFilenamesuffix;
            String valClassName = javaFilenameprefix + JavaValFilenamesuffix;

            String packageName = PropertyLoader.getInstance().getProperty("DAOPackageName");
            PackageEntity packageEntity = new PackageEntity(packageName);

            ClassEntity classEntity = new ClassEntity(daoClassName);
            classEntity.addEntity(packageEntity);

			// Add the import statements.
			addImports(classEntity, getImportList());

            classEntity.addEntity(this.createGetListMethodFromSQL(javaFilenameprefix, columnHolders, valClassName, sql));

            //write the class to file
            ClassEntityWriter.write(classEntity);
        }
        catch (Exception ex) {
            ex.printStackTrace();
            throw new SrcGenBaseException("Failed to create class");
        }
    }

    public void generateDAO(String table,
                            String javaFilenameprefix)
        throws SrcGenBaseException
    {
        generateDAO(table, javaFilenameprefix, new ArrayList(), false);
    }

    public void generateDAO(String table,
                            String javaFilenameprefix,
                            List orderCols)
        throws SrcGenBaseException
    {
        generateDAO(table, javaFilenameprefix, orderCols, false);
    }

    public void generateDAO(String table,
                            String javaFilenameprefix,
                            List orderCols,
                            boolean upperCase)
        throws SrcGenBaseException
    {
        //TO DO access schema from new config structure based on table name
        String connSchema = PropertyLoader.getInstance().getProperty("DataBase.schema");
        String tableName = table.toUpperCase();
        String connSchemaTableName = connSchema + "." + tableName;
        try {
            //create column information
            ResultSetMetaData columnMetaData = DBAccess.getColumnMetaData(connSchemaTableName);
            List<ColumnHolder> columnHolders = getColumnHolders(table, columnMetaData);

            //create primary key information
            List<String> primaryKeys = DBAccess.getPrimaryKeys(connSchema, tableName);

            //update column information with primary key info
            processPrimaryKeyInfo(columnHolders, primaryKeys);

            //update column information with sorting info
            processSortingInfo(columnHolders, orderCols);

            //createClass add FieldEntity
            String JavaDAOFilenamesuffix = PropertyLoader.getInstance().getProperty("DAOExt");
            String JavaValFilenamesuffix = PropertyLoader.getInstance().getProperty("ValueObjectEXT");

            String daoClassName = javaFilenameprefix + JavaDAOFilenamesuffix;
            String valClassName = javaFilenameprefix + JavaValFilenamesuffix;

            String packageName = PropertyLoader.getInstance().getProperty("DAOPackageName");
            PackageEntity packageEntity = new PackageEntity(packageName);

            ClassEntity classEntity = new ClassEntity(daoClassName, "DataAccessor");
            classEntity.addEntity(packageEntity);

			// Add the import statements.
			addImports(classEntity, getImportList());

            classEntity.addEntity(this.createInsertMethod(tableName, columnHolders, valClassName, upperCase));
			classEntity.addEntity(this.createInsert2Method(tableName, columnHolders, valClassName)); //skumar37

            if ((this.createUpdateMethod(tableName, columnHolders, valClassName, upperCase)) != null)
            {
                classEntity.addEntity(this.createUpdateMethod(tableName, columnHolders, valClassName, upperCase));
				classEntity.addEntity(this.createUpdate2Method(tableName, columnHolders, valClassName)); //skumar37
            }

            classEntity.addEntity(this.createDeleteMethod(tableName, columnHolders, valClassName, true));
			classEntity.addEntity(this.createDelete2Method(tableName, columnHolders, valClassName, true)); //skumar37

            classEntity.addEntity(this.createSelectByKeyMethod(tableName, columnHolders, valClassName));
            classEntity.addEntity(this.createGetListMethod(tableName, columnHolders, valClassName));
            classEntity.addEntity(this.createGetList2Method(tableName, columnHolders, valClassName));
            classEntity.addEntity(this.createGetKeyListMethod(tableName, columnHolders, valClassName));
            classEntity.addEntity(this.createCloneMethod(tableName, columnHolders, valClassName));
            classEntity.addEntity(this.createHasChangedSinceLastRead(tableName, columnHolders, valClassName));

            //write the class to file
            ClassEntityWriter.write(classEntity);
        }
        catch (Exception ex) {
            ex.printStackTrace();
            throw new SrcGenBaseException("Failed to create class");
        }
    }

    private List<FieldEntity> getMethodEntities(List holders)
        throws SQLException,SrcGenBaseException
    {
        List<FieldEntity> list = new ArrayList<FieldEntity>();
        int colCount = holders.size();
        for (int i=0; i< colCount; i++) {
            ColumnHolder holder = (ColumnHolder)holders.get(i);
            FieldEntity entity = new FieldEntity(holder.var_name, holder.var_type, false);
            list.add(entity);
        }
        return list;
    }

    private ColumnHolder getColumnHolder(List holders, String colName)
        throws SQLException,SrcGenBaseException
    {
        int colCount = holders.size();
        ColumnHolder holder = null;
        for (int i=0; i< colCount; i++) {
            holder = (ColumnHolder)holders.get(i);
            if (holder.column_name.equalsIgnoreCase(colName))
                return holder;
        }
        return null;
    }

    private void processPrimaryKeyInfo(List<ColumnHolder> columnHolders,
                                       List<String> primaryKeys)
    throws SQLException,
           SrcGenBaseException
    {
        int keyCount = primaryKeys.size();
        for (int i=0; i<keyCount; i++) {
            updatePrimaryKeyInfo(columnHolders, primaryKeys.get(i));
        }
    }

    private void updatePrimaryKeyInfo(List<ColumnHolder> columnHolders,
                                      String primaryKeyColName)
    throws SQLException,
           SrcGenBaseException
    {
        int colCount = columnHolders.size();
        ColumnHolder holder = null;
        for (int i=0; i<colCount; i++) {
            holder = columnHolders.get(i);
            if (holder.column_name.equalsIgnoreCase(primaryKeyColName)) {
                holder.column_isPrimaryKey = true;
                i = colCount;
            }
        }
    }

    private void processSortingInfo(List<ColumnHolder> columnHolders, List orderCols)
      throws SQLException,
             SrcGenBaseException
    {
        int colCount = orderCols.size();
        for (int i=0; i<colCount; i++) {
            updateSortingInfo(columnHolders, (String)orderCols.get(i), i);
        }
    }

    private void updateSortingInfo(List<ColumnHolder> columnHolders, String colName, int sortIndex)
      throws SQLException,
             SrcGenBaseException
    {
        int colCount = columnHolders.size();
        ColumnHolder holder = null;
        for (int i=0; i<colCount; i++) {
            holder = columnHolders.get(i);
            if (holder.column_name.equalsIgnoreCase(colName)) {
                holder.sortIndex = sortIndex;
                i = colCount;
            }
        }
    }

    private Entity createInsertMethod(String table_name,
                                      List<ColumnHolder> holders,
                                      String valClassName,
                                      boolean upperCase)
        throws Exception
    {
        String methodName = "insert";
        String[] modifiers = new String[] { "public"};
        String returnType = "int";
        String[] parameters = new String[] {"Connection", "DAOModel","String"};
        String[] exceptions = new String[] {"SQLException", "ConnMgrException"};

        MethodEntity entity = new MethodEntity(methodName, modifiers, returnType, parameters, exceptions);
        int size = holders.size();
        StringBuffer cols = new StringBuffer();
        StringBuffer vals = new StringBuffer();
        ColumnHolder holder = null;
        for (int i=0; i<size; i++) {
            holder = holders.get(i);
            if ((generatedColumn == null)
            ||  ((generatedColumn != null)
            &&   (!holder.column_name.equals(generatedColumn)))) {
                String parameter = "?";
                if (cols.length() == 0) {
                    cols.append(holder.column_name);
                    vals.append(parameter);
                }
                else {
                    cols.append(", " +  holder.column_name);
                    vals.append(", " + parameter);
                }
            }
        }

        entity.appendContent( valClassName + " a"+ valClassName + " = ( " + valClassName + " ) aDAOModel; "  );

        if (generatedColumn == null) {
            entity.appendContent( "if (!"+ "a"+ valClassName + ".isPrimaryKeysNotNull()) \n\t\t\tthrow new SQLException(\"Primary key field(s) has null value(s)\");");
        }

        entity.appendContent(StatementText.CONN_SCHEMA_STMT);
        entity.appendContent(st.getInsertSQL(table_name,cols.toString(),vals.toString()));
        entity.appendContent(StatementText.INSERT_STMT_BUILD);
        entity.appendContent("int result = 0;");

        entity.appendContent(StatementText.PSTMT_CREATE);
        entity.appendContent("try {");

        String setString = null;
        int count = 1;
        for (int i=0; i<size; i++) {
            holder = holders.get(i);
            if ((generatedColumn == null)
            ||  ((generatedColumn != null)
            &&   (!holder.column_name.equals(generatedColumn)))) {
                setString = st.getPrepStmtSetCodedBlock(valClassName, holder, count++, false, upperCase);
                entity.appendContent(EntityConstants.INDENT_TAB + setString);
            }
        }

        entity.appendContent(EntityConstants.INDENT_TAB + StatementText.PSTMT_EXEC);
        entity.appendContent("} finally {");
        entity.appendContent(EntityConstants.INDENT_TAB + "if (prepStmt != null)");
        entity.appendContent(EntityConstants.CODE_START_TAB + StatementText.PSTMT_CLOSE);
        entity.appendContent("}");

        if (generateAuditCall) {
            entity.appendContent("try ");
            entity.appendContent("{" );
            entity.appendContent("\tAuditManager.audit ( aConnection, \"INSERT\",  aDAOModel ); " );
            entity.appendContent("}" );
            entity.appendContent("catch ( Exception e )" );
            entity.appendContent("{" );
            entity.appendContent("\tthrow new SQLException ( \"Audit failed\" );" );
            entity.appendContent("}" );
        }

        entity.appendContent("return result;");
        return entity;
    }

	private Entity createInsert2Method(String table_name,
										 List<ColumnHolder> holders,
										 String valClassName)
		   throws Exception
	   {
		   String methodName = "insert";
		   String[] modifiers = new String[] { "public"};
		   String returnType = "int";
		   String[] parameters = new String[] {"Connection", "DAOModel"};
		   String[] exceptions = new String[] {"SQLException", "ConnMgrException"};

		   MethodEntity entity = new MethodEntity(methodName, modifiers, returnType, parameters, exceptions);

		   entity.appendContent(StatementText.CONN_SCHEMA_STMT2);
		   entity.appendContent("return insert(aConnection, aDAOModel, connSchema);");
		   return entity;
	   }

    private Entity createUpdateMethod(String table_name,
                                      List<ColumnHolder> holders,
                                      String valClassName,
                                      boolean upperCase)
        throws Exception
    {
        String methodName = "update";
        String[] modifiers = new String[] { "public"};
        String returnType = "int";
        String[] parameters = new String[] {"Connection", "DAOModel","String"};
        String[] exceptions = new String[] {"SQLException", "ConnMgrException"};

        MethodEntity entity = new MethodEntity(methodName, modifiers, returnType, parameters, exceptions);

        entity.appendContent( valClassName + " a"+ valClassName + " = ( " + valClassName + " ) aDAOModel; "  );
        entity.appendContent( "if (!"+ "a"+ valClassName + ".isPrimaryKeysNotNull()) \n\t\t\tthrow new SQLException(\"Primary key field(s) has null value(s)\");");
        entity.appendContent( "if ("+ "hasChangedSinceLastRead(aConnection,"+ " a"+ valClassName + ".getDbCopy(), aString)) \n\t\t\tthrow new SQLException(\"Cannot Update Obsolete Data.\");");
        StringBuffer sets = new StringBuffer();
        StringBuffer keyWheres = new StringBuffer();

        int size = holders.size();
        ColumnHolder holder = null;
        for (int i=0; i<size; i++) {
            holder = holders.get(i);
            if (holder.column_isPrimaryKey) {
                if (keyWheres.length() > 0)
                    keyWheres.append(" AND \" +" +
                    EntityConstants.NEW_LINE +
                    EntityConstants.CODE_HALF_TAB + "       \"" +
                    holder.column_name + " = ?");
                else
                    keyWheres.append(holder.column_name + " = ?");
            }
            else {
                if ((generatedColumn == null)
                ||  ((generatedColumn != null)
                &&   (!holder.column_name.equals(generatedColumn)))) {
                    if (sets.length() == 0) {
                        sets.append(EntityConstants.NEW_LINE);
                        sets.append(EntityConstants.CODE_HALF_TAB + "\" "+ st.createSqlSetStmt(holder));
                    }
                    else {
                        sets.append( ", \" + " + EntityConstants.NEW_LINE);
                        sets.append(EntityConstants.CODE_HALF_TAB + "\" " +  st.createSqlSetStmt(holder));
                    }
                }
            }
        }

        // if no none primary key fields, don't include update method
        if (sets.toString().trim().length() == 0)
            return null;

        boolean foundPrimaryKeys = false;

        if (keyWheres.length() == 0) {
            for (int i=0; i<size; i++) {
                holder = holders.get(i);
                if (keyWheres.length() > 0)
                    keyWheres.append(" AND \" +" +
                    EntityConstants.NEW_LINE +
                    EntityConstants.CODE_HALF_TAB + "   \"" +
                    holder.column_name + " = ?");
                else
                    keyWheres.append(holder.column_name + " = ? ");
            }
        }
        else {
            foundPrimaryKeys = true;
        }

        sets.append( " \" + " + EntityConstants.NEW_LINE);
        sets.append(EntityConstants.CODE_HALF_TAB + " \"WHERE " + keyWheres);

        entity.appendContent(StatementText.CONN_SCHEMA_STMT);
        entity.appendContent(st.getUpdateSQL(table_name, sets.toString()));
        entity.appendContent(StatementText.UPDATE_STMT_BUILD);
        entity.appendContent("int result = 0;");
        entity.appendContent(StatementText.PSTMT_CREATE);
        entity.appendContent("try {");

        //column prep stmts
        String setString = null;
        int count = 1 ;
        for (int i=0; i<size; i++) {
            holder = holders.get(i);
            if (!holder.column_isPrimaryKey ) {
                if ((generatedColumn == null)
                ||  ((generatedColumn != null)
                &&   (!holder.column_name.equals(generatedColumn)))) {
                    setString = st.getPrepStmtSetCodedBlock(valClassName, holder, count, false, upperCase);
                    count++;
                    entity.appendContent(EntityConstants.INDENT_TAB + setString);
                }
            }
        }

        //key prep stmts
        setString = null;
        for (int i=0; i<size; i++) {
            holder = holders.get(i);
            if ((!foundPrimaryKeys)
            ||  ((foundPrimaryKeys)
            &&   (holder.column_isPrimaryKey))) {
                setString = st.getPrepStmtSetCodedBlock(valClassName, holder, count, false, upperCase);
                count++;
                entity.appendContent(EntityConstants.INDENT_TAB + setString);
            }
        }

        entity.appendContent(EntityConstants.INDENT_TAB + StatementText.PSTMT_EXEC_UPDATE);
        entity.appendContent("} finally {");
        entity.appendContent(EntityConstants.INDENT_TAB + "if (prepStmt != null)");
        entity.appendContent(EntityConstants.CODE_START_TAB + StatementText.PSTMT_CLOSE);
        entity.appendContent("}");

        if (generateAuditCall) {
            entity.appendContent("try ");
            entity.appendContent("{" );
            entity.appendContent("\tAuditManager.audit ( aConnection, \"UPDATE\",  aDAOModel ); " );
            entity.appendContent("}" );
            entity.appendContent("catch ( Exception e )" );
            entity.appendContent("{" );
            entity.appendContent("\tthrow new SQLException ( \"Audit failed\" );" );
            entity.appendContent("}" );
        }

        entity.appendContent( "return result;" );
        return entity;
    }

	private Entity createUpdate2Method(String table_name,
										  List<ColumnHolder> holders,
										  String valClassName)
			throws Exception
		{
			String methodName = "update";
			String[] modifiers = new String[] { "public"};
			String returnType = "int";
			String[] parameters = new String[] {"Connection", "DAOModel"};
			String[] exceptions = new String[] {"SQLException", "ConnMgrException"};

			MethodEntity entity = new MethodEntity(methodName, modifiers, returnType, parameters, exceptions);


			entity.appendContent(StatementText.CONN_SCHEMA_STMT2);
			entity.appendContent( "return update(aConnection, aDAOModel, connSchema);" );
			return entity;
		}

    private Entity createInvokeMethod(String procName,
                                      List<ColumnHolder> holders,
                                      String valClassName)
        throws Exception
    {
        String methodName = "invoke";
        String[] modifiers = new String[] { "public"};
        String returnType = valClassName;
        String[] parameters = new String[] {"Connection", "DAOModel", "String"};
        String[] exceptions = new String[] {"SQLException", "ConnMgrException"};

        MethodEntity entity = new MethodEntity(methodName, modifiers, returnType, parameters, exceptions);
        entity.appendContent( valClassName + " a"+ valClassName + " = (" + valClassName + ")aDAOModel;"  );

        StringBuffer procCall = new StringBuffer("String sql = \"call \" + connSchema + \"." + procName + "(");
        ColumnHolder holder = null;
        if (holders.size() > 0) {
            holder = holders.get(0);
            procCall.append("?");
            for (int i = 1; i < holders.size(); i++) {
                holder = holders.get(i);
                procCall.append(", ?");
            }
        }
        procCall.append(")\";\n");

        entity.appendContent(StatementText.CONN_SCHEMA_STMT);
        entity.appendContent(procCall.toString());
        entity.appendContent(StatementText.CSTMT_CREATE + EntityConstants.NEW_LINE);

        for (int i = 0; i < holders.size(); i++) {
            holder = holders.get(i);

            if (holder.inputOutputType != DatabaseMetaData.procedureColumnInOut &&
                    holder.inputOutputType != DatabaseMetaData.procedureColumnOut) {
                String setString = st.getCallStmtSetCodedBlock(valClassName, holder, (i+1));
                entity.appendContent(setString);
            } else {
                String sqlType = "";
                if (holder.column_type.startsWith("CHAR"))
                    sqlType = "java.sql.Types.CHAR";
                else if (holder.column_type.startsWith("SM"))
                    sqlType = "java.sql.Types.SMALLINT";
                else if (holder.column_type.startsWith("INT"))
                    sqlType = "java.sql.Types.INTEGER";
                else if (holder.column_type.startsWith("DEC"))
                    sqlType = "java.sql.Types.DECIMAL";
                else if (holder.column_type.startsWith("DATE"))
                    sqlType = "java.sql.Types.DATE";
                entity.appendContent("callStmt.registerOutParameter("+ (i + 1) + ", " + sqlType + ");");
            }
        }
        entity.appendContent("");
        entity.appendContent(StatementText.CSTMT_EXEC + EntityConstants.NEW_LINE);

        entity.appendContent(st.createDeclareObjectString(valClassName));
        for (int i = 0; i < holders.size(); i++) {
            holder = holders.get(i);

            // only build model using output parameters
            if (holder.inputOutputType == DatabaseMetaData.procedureColumnInOut ||
                    holder.inputOutputType == DatabaseMetaData.procedureColumnOut)
                entity.appendContent(st.createCallStmtSetString(holder, (i +1)));
        }

        entity.appendContent(StatementText.CSTMT_CLOSE + EntityConstants.NEW_LINE);
        entity.appendContent("return model;");

        return entity;
    }

    private Entity createDeleteMethod(String table_name,
                                      List<ColumnHolder> holders,
                                      String valClassName,
                                      boolean checkforprimarykeys)
        throws Exception
    {
        String methodName = "delete";
        String[] modifiers = new String[] { "public"};
        String returnType = "int";
        String[] parameters = new String[] {"Connection", "DAOModel","String"};
        String[] exceptions = new String[] {"SQLException", "ConnMgrException"};

        MethodEntity entity = new MethodEntity(methodName, modifiers, returnType, parameters, exceptions);

        entity.appendContent( valClassName + " a"+ valClassName + " = (" + valClassName + ")aDAOModel;"  );
        if (checkforprimarykeys) {
            entity.appendContent( "if (!"+ "a"+ valClassName + ".isPrimaryKeysNotNull()) \n\t\t\tthrow new SQLException(\"Primary key field(s) has null value(s)\");");
        }
        StringBuffer keyWheres = new StringBuffer();
        int size = holders.size();
        ColumnHolder holder = null;
        for (int i=0; i<size; i++) {
            holder = holders.get(i);
            if (holder.column_isPrimaryKey) {
                if (keyWheres.length() > 0)
                    keyWheres.append(" AND \" +" +
                    EntityConstants.NEW_LINE +
                    EntityConstants.CODE_HALF_TAB + "   \"" +
                    holder.column_name + " = ?");
                else
                    keyWheres.append(holder.column_name + " = ? ");
            }
        }

        boolean foundPrimaryKeys = false;

        if (keyWheres.length() == 0) {
            for (int i=0; i<size; i++) {
                holder = holders.get(i);
                if (keyWheres.length() > 0)
                    keyWheres.append(" AND \" +" +
                    EntityConstants.NEW_LINE +
                    EntityConstants.CODE_HALF_TAB + "   \"" +
                    holder.column_name + " = ?");
                else
                    keyWheres.append(holder.column_name + " = ? ");
            }
        }
        else {
            foundPrimaryKeys = true;
        }

        entity.appendContent(StatementText.CONN_SCHEMA_STMT);
        entity.appendContent(st.getDeleteSQL(table_name));
        entity.appendContent("String deleteWhere = \"WHERE " +keyWheres + "\";");
        entity.appendContent(StatementText.DELETE_STMT_BUILD);

        entity.appendContent("int result = 0;");
        entity.appendContent(StatementText.PSTMT_CREATE);
        entity.appendContent("try {");

        //key prep stmts
        String setString = null;
        int count = 1 ;
        for (int i=0; i<size; i++) {
            holder = holders.get(i);
            if ((!foundPrimaryKeys)
            ||  ((foundPrimaryKeys)
            &&   (holder.column_isPrimaryKey))) {
                setString = st.getPrepStmtSetCodedBlock(valClassName, holder, count);
                count++;
                entity.appendContent(EntityConstants.INDENT_TAB + setString);
            }
        }
        entity.appendContent(EntityConstants.INDENT_TAB + StatementText.PSTMT_EXEC);
        entity.appendContent("} finally {");
        entity.appendContent(EntityConstants.INDENT_TAB + "if (prepStmt != null)");
        entity.appendContent(EntityConstants.CODE_START_TAB + StatementText.PSTMT_CLOSE);
        entity.appendContent("}");

        if (generateAuditCall) {
            entity.appendContent("try ");
            entity.appendContent("{" );

            if (isGeneratingExtension) {
                entity.appendContent("\tAuditManager.audit ( aConnection, \"DELALL\",  aDAOModel ); " );
            }
            else {
                entity.appendContent("\tAuditManager.audit ( aConnection, \"DELETE\",  aDAOModel ); " );
            }
            entity.appendContent("}" );
            entity.appendContent("catch (Exception e)" );
            entity.appendContent("{" );
            entity.appendContent("\tthrow new SQLException ( \"Audit failed\" );" );
            entity.appendContent("}" );
        }

        entity.appendContent( "return result;" );
        return entity;
    }

	private Entity createDelete2Method(String table_name,
										 List<ColumnHolder> holders,
										 String valClassName,
										 boolean checkforprimarykeys)
		   throws Exception
	   {
		   String methodName = "delete";
		   String[] modifiers = new String[] { "public"};
		   String returnType = "int";
		   String[] parameters = new String[] {"Connection", "DAOModel"};
		   String[] exceptions = new String[] {"SQLException", "ConnMgrException"};

		   MethodEntity entity = new MethodEntity(methodName, modifiers, returnType, parameters, exceptions);

		   entity.appendContent(StatementText.CONN_SCHEMA_STMT2);

		   entity.appendContent( "return delete(aConnection, aDAOModel, connSchema);" );
		   return entity;
	   }

	private Entity createGetList2Method(String table_name, List<ColumnHolder> holders,
			String valClassName) throws Exception {
		String methodName = "getList";
		String[] modifiers = new String[] { "public" };
		String returnType = "DAOModelCollection";
		String[] parameters = new String[] { "Connection", "DAOModel" };
		String[] exceptions = new String[] { "SQLException", "ConnMgrException" };

		MethodEntity entity = new MethodEntity(methodName, modifiers,
				returnType, parameters, exceptions);

		entity.appendContent(StatementText.CONN_SCHEMA_STMT2);

		entity
				.appendContent("return getList(aConnection, aDAOModel, connSchema);");
		return entity;
	}




    private Entity createSelectByKeyMethod(String table_name,
                                           List<ColumnHolder> holders,
                                           String valClassName)
        throws Exception
    {
        String methodName = "getList";
        String[] modifiers = new String[] {"public"};
        String returnType = "DAOModelCollection";
        String[] parameters = new String[] {"Connection", "DAOModel","String"};
        String[] exceptions = new String[] {"SQLException", "ConnMgrException"};

        MethodEntity entity = new MethodEntity(methodName, modifiers, returnType, parameters, exceptions);

        entity.appendContent( valClassName + " a"+ valClassName + " = (" + valClassName + ")aDAOModel;");
        int size = holders.size();
        StringBuffer cols = new StringBuffer();
        ColumnHolder holder = null;
        for (int i=0; i<size; i++) {
            holder = holders.get(i);
            if (cols.length() == 0) {
                cols.append(holder.column_name);
            }
            else {
                cols.append(", " +  holder.column_name);
            }
        }

        StringBuffer keyWheres = new StringBuffer();
        size = holders.size();
        holder = null;
        for (int i=0; i<size; i++) {
            holder = holders.get(i);
            if (holder.column_isPrimaryKey) {
                if (keyWheres.length() > 0)
                    keyWheres.append(" AND \" +" +
                    EntityConstants.NEW_LINE +
                    EntityConstants.CODE_HALF_TAB + "   \"" +
                    holder.column_name + " = ?");
                else
                    keyWheres.append(holder.column_name + " = ? ");
            }
        }

        boolean foundPrimaryKeys = false;

        if (keyWheres.length() == 0) {
            for (int i=0; i<size; i++) {
                holder = holders.get(i);
                if (keyWheres.length() > 0)
                    keyWheres.append(" AND \" +" +
                    EntityConstants.NEW_LINE +
                    EntityConstants.CODE_HALF_TAB + "   \"" +
                    holder.column_name + " = ?");
                else
                    keyWheres.append(holder.column_name + " = ? ");
            }
        }
        else {
            foundPrimaryKeys = true;
        }


        entity.appendContent(st.getSelectSQL(cols.toString()));
        entity.appendContent(StatementText.CONN_SCHEMA_STMT);
        entity.appendContent(st.getSelectTableSQL(table_name));
        entity.appendContent("String selectWhere = \"WHERE " + keyWheres + "\";");
        entity.appendContent(StatementText.SELECT_STMT_BUILD);

        StringBuffer orderClause = getOrderByClause(holders);
        // add order by clause if needed
        if (orderClause.length() > 0)
            entity.appendContent("sql += \" ORDER BY " + orderClause + "\";");

        //entity.appendContent(st.createDeclareObjectString(valClassName));
        entity.appendContent("ResultSet rs = null;");

        entity.appendContent("DAOModelCollection list = new DAOModelCollection(a" + valClassName+".getModelName());");

        entity.appendContent(StatementText.PSTMT_CREATE);
        entity.appendContent("try {");

        //column prep stmts
        String setString = null;
        int count = 1 ;
        for (int i=0; i<size; i++) {
            holder = holders.get(i);
            if ((!foundPrimaryKeys)
            ||  ((foundPrimaryKeys)
            &&   (holder.column_isPrimaryKey))) {
                setString = st.getPrepStmtSetCodedBlock(valClassName, holder, count);
                count++;
                entity.appendContent(EntityConstants.INDENT_TAB + setString);
            }
        }

        entity.appendContent(EntityConstants.INDENT_TAB + StatementText.PSTMT_EXEC_QUERY);
        entity.appendContent(EntityConstants.INDENT_TAB + StatementText.RS_NEXT);

        entity.appendContent(EntityConstants.INDENT_TAB + "    " + st.createDeclareObjectString(valClassName));
        entity.appendContent(EntityConstants.INDENT_TAB + "    model.setModelState(DAOModel.READ_FROM_DB);");

        for (int i=0; i<size; i++) {
            holder = holders.get(i);
            entity.appendContent(EntityConstants.INDENT_TAB + st.createRSSetString(holder));
        }

        entity.appendContent(EntityConstants.INDENT_TAB + "    model.setDbCopy((" + valClassName + ")model.createCopy());");
        entity.appendContent(EntityConstants.INDENT_TAB + "    list.add(model);");

        entity.appendContent(EntityConstants.INDENT_TAB + "}");
        entity.appendContent("} finally {");
        entity.appendContent(EntityConstants.INDENT_TAB + "if (rs != null)");
        entity.appendContent(EntityConstants.CODE_START_TAB + StatementText.RS_CLOSE);
        entity.appendContent(EntityConstants.INDENT_TAB + "if (prepStmt != null)");
        entity.appendContent(EntityConstants.CODE_START_TAB + StatementText.PSTMT_CLOSE);
        entity.appendContent("}");
        entity.appendContent( "return list;" );
        return entity;
    }

    private Entity createGetListMethod(String table_name,
                                       List<ColumnHolder> holders,
                                       String valClassName)
        throws Exception
    {
        String methodName = "getList";
        String[] modifiers = new String[] {"public"};
        String returnType = "DAOModelCollection";
        String[] parameters = new String[] {"Connection","String"};
        String[] exceptions = new String[] {"SQLException", "ConnMgrException"};

        MethodEntity entity = new MethodEntity(methodName, modifiers, returnType, parameters, exceptions);

        int size = holders.size();
        StringBuffer cols = new StringBuffer();
        ColumnHolder holder = null;
        for (int i=0; i<size; i++) {
            holder = holders.get(i);
            if (cols.length() == 0) {
                cols.append(holder.column_name);
            }
            else {
                cols.append(", " +  holder.column_name);
            }
        }

        entity.appendContent(st.getSelectSQL(cols.toString()));
        entity.appendContent(StatementText.CONN_SCHEMA_STMT);
        entity.appendContent(st.getSelectTableSQL(table_name));
        entity.appendContent("String selectWhere = \"WHERE 1 = 1\";");
        entity.appendContent(StatementText.SELECT_STMT_BUILD);

        StringBuffer orderClause = getOrderByClause(holders);

        // add order by clause if needed
        if (orderClause.length() > 0)
            entity.appendContent("sql += \" ORDER BY " + orderClause + "\";");

        entity.appendContent("ResultSet rs = null;");
        entity.appendContent("DAOModelCollection list = new DAOModelCollection(new " + valClassName+"().getModelName());");
        entity.appendContent(StatementText.PSTMT_CREATE);
        entity.appendContent("try {");
        entity.appendContent(EntityConstants.INDENT_TAB + StatementText.PSTMT_EXEC_QUERY);
        entity.appendContent(EntityConstants.INDENT_TAB + StatementText.RS_NEXT);
        entity.appendContent(EntityConstants.INDENT_TAB + "    " + st.createDeclareObjectString(valClassName));
        entity.appendContent(EntityConstants.INDENT_TAB + "    model.setModelState(DAOModel.READ_FROM_DB);");

        for (int i=0; i<size; i++) {
            holder = holders.get(i);
            entity.appendContent(EntityConstants.INDENT_TAB + st.createRSSetString(holder));
        }
        entity.appendContent(EntityConstants.INDENT_TAB + "    model.setDbCopy((" + valClassName + ")model.createCopy());");
        entity.appendContent(EntityConstants.INDENT_TAB + "    list.add(model);");
        entity.appendContent(EntityConstants.INDENT_TAB + "}");
        entity.appendContent("} finally {");
        entity.appendContent(EntityConstants.INDENT_TAB + "if (rs != null)");
        entity.appendContent(EntityConstants.CODE_START_TAB + StatementText.RS_CLOSE);
        entity.appendContent(EntityConstants.INDENT_TAB + "if (prepStmt != null)");
        entity.appendContent(EntityConstants.CODE_START_TAB + StatementText.PSTMT_CLOSE);
        entity.appendContent("}");
        entity.appendContent( "return list;" );
        return entity;
    }

    private Entity createGetListMethodFromSQL(String table_name,
                                              List<ColumnHolder> holders,
                                              String valClassName,
                                              String sql)
    throws Exception
    {
        int paramcount = countChar( sql, '?' );

        String methodName = "getList";
        String[] modifiers = new String[] {"public"};
        String returnType = "DAOModelCollection";

        String[] parameters;
        if ( (paramcount > 0)                       ||
			 (sql.indexOf("':DYNAMICPARAM'") != -1) ||
			 (sql.indexOf("+98765") != -1) )
		{
            parameters = new String[] {"Connection", "ArrayList", "String"};
        }
        else
		{
            parameters = new String[] {"Connection", "String"};
        }

        String[] exceptions = new String[] {"SQLException", "ConnMgrException"};

        MethodEntity entity = new MethodEntity(methodName, modifiers, returnType, parameters, exceptions);

        int size = holders.size();
        StringBuffer cols = new StringBuffer();
        ColumnHolder holder = null;
        for (int i=0; i<size; i++) {
            holder = holders.get(i);
            if (cols.length() == 0) {
                cols.append(holder.column_name);
            }
            else {
                cols.append(", " +  holder.column_name);
            }
        }

        entity.appendContent("String schemaName = aString;");
        sql = sql.replace('\n',' ').replace('\r', ' ');
        ParseSQL parseSQL = new ParseSQL(sql);
        parseSQL.setSchema("\"+schemaName+\"");
        sql = parseSQL.getSQLWithSchema();

        StringBuffer dynamicSB = new StringBuffer();
        int dynamicParamCount = 0;
        if (sql.indexOf("':DYNAMICPARAM'") != -1) {
            while (sql.indexOf("':DYNAMICPARAM'") != -1) {
                dynamicSB.append("\n        String dynamicParam" + String.valueOf(dynamicParamCount) + "  = (String)aArrayList.get(" + String.valueOf(dynamicParamCount) + ");");
                int startIndex = sql.indexOf("':DYNAMICPARAM'");
                String sql1 = sql.substring(0, startIndex);
                String sql2 = sql.substring(startIndex + 15);
                sql = sql1 + "\" + dynamicParam" + String.valueOf(dynamicParamCount) + " + \"" + sql2;
                dynamicParamCount++;
                paramcount++;
            }
        }
        if (sql.indexOf("+98765") != -1) {
            while (sql.indexOf("+98765") != -1) {
                dynamicSB.append("\n        String dynamicParam" + String.valueOf(dynamicParamCount) + "  = (String)aArrayList.get(" + String.valueOf(dynamicParamCount) + ");");
                int startIndex = sql.indexOf("+98765");
                String sql1 = sql.substring(0, startIndex);
                String sql2 = sql.substring(startIndex + 6);
                sql = sql1 + "\" + dynamicParam" + String.valueOf(dynamicParamCount) + " + \"" + sql2;
                dynamicParamCount++;
                paramcount++;
            }
        }
        dynamicSB.append("\n        String sql = \"" + sql + "\";" );
        entity.appendContent("ResultSet rs = null;");
        entity.appendContent("DAOModelCollection list = new DAOModelCollection(new " + valClassName+"().getModelName());");
        dynamicSB.append("\n        " + StatementText.PSTMT_CREATE);
        dynamicSB.append("\n        try {");

        if (paramcount > 0) {
            entity.appendContent("if ( aArrayList == null  ) throw new SQLException ( \"Parameter List null.\" );" );
            entity.appendContent("int paramsize = aArrayList.size();");
            entity.appendContent("if ( paramsize != " + paramcount + " ) throw new SQLException ( \"Parameters expected are not sent properly.\" );" );
        }

        entity.appendContent(dynamicSB.toString());
        if (paramcount > 0) {
            if (dynamicParamCount == 0) {
				entity.appendContent(EntityConstants.INDENT_TAB + "for (int i=1; i<=paramsize; i++) {");
				entity.appendContent(EntityConstants.INDENT_TAB + "    prepStmt.setObject(i, aArrayList.get(i-1));");
                entity.appendContent(EntityConstants.INDENT_TAB + "}");
            }
            else {
                entity.appendContent(EntityConstants.INDENT_TAB + "int nonDynamicParamSize = paramsize - " + String.valueOf(dynamicParamCount) + ";");
                entity.appendContent(EntityConstants.INDENT_TAB + "for (int i=1; i<=nonDynamicParamSize; i++) {");
                entity.appendContent(EntityConstants.INDENT_TAB + "    prepStmt.setObject(i, aArrayList.get(i+" + String.valueOf(dynamicParamCount - 1) + "));");
                entity.appendContent(EntityConstants.INDENT_TAB + "}");
            }
        }

        entity.appendContent(EntityConstants.INDENT_TAB + StatementText.PSTMT_EXEC_QUERY);
        entity.appendContent(EntityConstants.INDENT_TAB + StatementText.RS_NEXT);
        entity.appendContent(EntityConstants.INDENT_TAB + "    " + st.createDeclareObjectString(valClassName));

        for (int i=0; i<size; i++) {
            holder = holders.get(i);
            entity.appendContent(EntityConstants.INDENT_TAB + st.createRSSetString(holder));
        }

        entity.appendContent(EntityConstants.INDENT_TAB + "    model.setModelState ( DAOModel.READ_FROM_DB );");
        entity.appendContent(EntityConstants.INDENT_TAB + "    model.setDbCopy ((" + valClassName + ")model.createCopy() );");
        entity.appendContent(EntityConstants.INDENT_TAB + "    list.add(model);");
        entity.appendContent(EntityConstants.INDENT_TAB + "}");
        entity.appendContent("} finally {");
        entity.appendContent(EntityConstants.INDENT_TAB + "if (rs != null)");
        entity.appendContent(EntityConstants.CODE_START_TAB + StatementText.RS_CLOSE);
        entity.appendContent(EntityConstants.INDENT_TAB + "if (prepStmt != null)");
        entity.appendContent(EntityConstants.CODE_START_TAB + StatementText.PSTMT_CLOSE);
        entity.appendContent("}");
        entity.appendContent( "return list;" );
        return entity;
    }

    private Entity createGetKeyListMethod(String table_name,
                                          List<ColumnHolder> holders,
                                          String valClassName)
        throws Exception
    {
        String methodName = "getKeyList";
        String[] modifiers = new String[] {"public"};
        String returnType = "DAOModelCollection";
        String[] parameters = new String[] {"Connection","String"};
        String[] exceptions = new String[] {"SQLException", "ConnMgrException"};

        MethodEntity entity = new MethodEntity(methodName, modifiers, returnType, parameters, exceptions);

        int size = holders.size();
        StringBuffer cols = new StringBuffer();
        ColumnHolder holder = null;
        for (int i=0; i<size; i++) {
            holder = holders.get(i);
            if (holder.column_isPrimaryKey) {
                if (cols.length() == 0) {
                    cols.append(holder.column_name);
                }
                else {
                    cols.append(", " +  holder.column_name);
                }
            }
        }

        entity.appendContent(st.getSelectSQL(cols.toString()));
        entity.appendContent(StatementText.CONN_SCHEMA_STMT);
        entity.appendContent(st.getSelectTableSQL(table_name));
        entity.appendContent("String selectWhere = \"WHERE 1 = 1\";");
        entity.appendContent(StatementText.SELECT_STMT_BUILD);

        entity.appendContent("ResultSet rs = null;");
        entity.appendContent("DAOModelCollection list = new DAOModelCollection(new " + valClassName+"().getModelName());");
        entity.appendContent(StatementText.PSTMT_CREATE);
        entity.appendContent("try {");
        entity.appendContent(EntityConstants.INDENT_TAB + StatementText.PSTMT_EXEC_QUERY);
        entity.appendContent(EntityConstants.INDENT_TAB + StatementText.RS_NEXT);
        entity.appendContent(EntityConstants.INDENT_TAB + "    " + st.createDeclareObjectString(valClassName));
        entity.appendContent(EntityConstants.INDENT_TAB + "    model.setModelState(DAOModel.READ_FROM_DB);");

        for (int i=0; i<size; i++) {
            holder = holders.get(i);
            if (holder.column_isPrimaryKey)
                entity.appendContent(EntityConstants.INDENT_TAB + st.createRSSetString(holder));
        }
        entity.appendContent(EntityConstants.INDENT_TAB + "    model.setDbCopy((" + valClassName + ")model.createCopy());");
        entity.appendContent(EntityConstants.INDENT_TAB + "    list.add(model);");
        entity.appendContent(EntityConstants.INDENT_TAB + "}");
        entity.appendContent("} finally {");
        entity.appendContent(EntityConstants.INDENT_TAB + "if (rs != null)");
        entity.appendContent(EntityConstants.CODE_START_TAB + StatementText.RS_CLOSE);
        entity.appendContent(EntityConstants.INDENT_TAB + "if (prepStmt != null)");
        entity.appendContent(EntityConstants.CODE_START_TAB + StatementText.PSTMT_CLOSE);
        entity.appendContent("}");
        entity.appendContent( "return list;" );
        return entity;
    }

    private Entity createCloneMethod(String table_name,
                                     List<ColumnHolder> holders,
                                     String valClassName)
        throws Exception
    {
        String cloneMethodName = "getCloneModel";
        String[] modifiers = new String[] {"public"};
        String returnType = valClassName;
        String[] parameters = new String[] {"DAOModel","String"};

        MethodEntity entity = new MethodEntity(cloneMethodName, modifiers, returnType, parameters);

        entity.appendContent( valClassName + " old"+ valClassName + " = ( " + valClassName + " ) aDAOModel; "  );
        entity.appendContent( valClassName + " a"+ valClassName + " = ( " + valClassName + " ) " + "old"+ valClassName + ".createCopy();"  );

        //key initialize logic
        String setString = null;
        ColumnHolder holder = null;
        int size = holders.size();
        int count = 1 ;
        for (int i=0; i<size; i++) {
            holder = holders.get(i);
            if (holder.column_isPrimaryKey) {
                setString = st.getInitializeKeyDataCode(valClassName, holder);
                count++;
                entity.appendContent(setString);
            }
        }

        entity.appendContent("return a" + valClassName + ";");
        return entity;
    }


    private Entity createHasChangedSinceLastRead(String table_name,
												 List<ColumnHolder> holders,
												 String valClassName)
        throws Exception
    {
        String methodName = "hasChangedSinceLastRead";
        String[] modifiers = new String[] {"public"};
        String returnType = "boolean";
        String[] parameters = new String[] {"Connection", "DAOModel", "String"};
        String[] exceptions = new String[] {"SQLException", "ConnMgrException"};

        MethodEntity entity = new MethodEntity(methodName, modifiers, returnType, parameters, exceptions);
		entity.appendContent( "boolean hasChanged = false; " );
        entity.appendContent( valClassName + " a"+ valClassName + " = ( " + valClassName + " ) aDAOModel; "  );
        int size = holders.size();
        StringBuffer cols = new StringBuffer();
        ColumnHolder holder = null;

        cols.append( " COUNT(*) " );

        StringBuffer keyWheres = new StringBuffer();
        size = holders.size();
        holder = null;
        for (int i=0; i<size; i++) {
            holder = holders.get(i);
            if (holder.column_isPrimaryKey) {
                if (keyWheres.length() > 0)
                    keyWheres.append(" AND \" +" +
                    EntityConstants.NEW_LINE +
                    EntityConstants.CODE_HALF_TAB + "   \"" +
                    holder.column_name + " = ?");
                else
                    keyWheres.append(holder.column_name + " = ? ");
            }
        }

		if(keyWheres.length()>0){
                    keyWheres.append(" AND \" +" +
                    EntityConstants.NEW_LINE +
                    EntityConstants.CODE_HALF_TAB + "   \"" +
                    " TIME_STAMP = ?");

		}
		else{
                 keyWheres.append(" TIME_STAMP = ? ");
		}

        boolean foundPrimaryKeys = false;

        if (keyWheres.length() == 0) {
            for (int i=0; i<size; i++) {
                holder = holders.get(i);
                if (keyWheres.length() > 0)
                    keyWheres.append(" AND \" +" +
                    EntityConstants.NEW_LINE +
                    EntityConstants.CODE_HALF_TAB + "   \"" +
                    holder.column_name + " = ?");
                else
                    keyWheres.append(holder.column_name + " = ? ");
            }
        }
        else {
            foundPrimaryKeys = true;
        }


        entity.appendContent(st.getSelectSQL(cols.toString()));
        entity.appendContent(StatementText.CONN_SCHEMA_STMT);
        entity.appendContent(st.getSelectTableSQL(table_name));
        entity.appendContent("String selectWhere = \"WHERE " + keyWheres + "\";");
        entity.appendContent(StatementText.SELECT_STMT_BUILD);
        //entity.appendContent(st.createDeclareObjectString(valClassName));
        entity.appendContent("ResultSet rs = null;");

        entity.appendContent("DAOModelCollection list = new DAOModelCollection( a" + valClassName+".getModelName() );");

        entity.appendContent(StatementText.PSTMT_CREATE);
        entity.appendContent("try {");

        //column prep stmts
        String setString = null;
        int count = 1 ;
        for (int i=0; i<size; i++) {
            holder = holders.get(i);
            if ((!foundPrimaryKeys)
            ||  ((foundPrimaryKeys)
            &&   (holder.column_isPrimaryKey || holder.column_name.equalsIgnoreCase("TIME_STAMP"))))  {
                setString = st.getPrepStmtSetCodedBlock(valClassName, holder, count, true);
                count++;
                entity.appendContent(EntityConstants.INDENT_TAB + setString);
            }
        }

        entity.appendContent(EntityConstants.INDENT_TAB + StatementText.PSTMT_EXEC_QUERY);
        entity.appendContent(EntityConstants.INDENT_TAB + StatementText.RS_NEXT);

        entity.appendContent(EntityConstants.INDENT_TAB + "   if( rs.getInt(1) != 1 )  ");
        entity.appendContent(EntityConstants.INDENT_TAB + "       hasChanged =  true;  ");

        entity.appendContent(EntityConstants.INDENT_TAB + "}");
        entity.appendContent("} finally {");
        entity.appendContent(EntityConstants.INDENT_TAB + "if (rs != null)");
        entity.appendContent(EntityConstants.CODE_START_TAB + StatementText.RS_CLOSE);
        entity.appendContent(EntityConstants.INDENT_TAB + "if (prepStmt != null)");
        entity.appendContent(EntityConstants.CODE_START_TAB + StatementText.PSTMT_CLOSE);
        entity.appendContent("}");

        entity.appendContent( "return hasChanged;" );
        return entity;
    }

    private int countChar(String str,
                          char c ) {
        int result = 0;
        int len = str.length();
        for (int i = 0; i < len; i++) {
            char sc = str.charAt(i);
            if ( c == sc )
                result++;
        }
        return result;
    }

    public void setGeneratedColumn(String generatedColumn )
    {
        this.generatedColumn = generatedColumn;
    }

    protected StringBuffer getOrderByClause(List<ColumnHolder> holders)
    {
        StringBuffer orderClause = new StringBuffer();

        // sort columns by sortIndex
        List<ColumnHolder> sortedHolders = new ArrayList<ColumnHolder>(holders);
        Collections.sort(sortedHolders, new Comparator() {
            public int compare(Object a, Object b) {
                ColumnHolder c1 = (ColumnHolder)a;
                ColumnHolder c2 = (ColumnHolder)b;

                return (new Integer(c1.sortIndex).compareTo(new Integer(c2.sortIndex)));
            }
        });

        for (int i=0; i<sortedHolders.size(); i++) {
            ColumnHolder holder = sortedHolders.get(i);

            // determine if column should be included in sort
            if (holder.sortIndex > -1) {
                if (orderClause.length() > 0)
                    orderClause.append(", ");
                orderClause.append(holder.column_name);
            }
        }

        return orderClause;
    }
}
