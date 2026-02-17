package com.csc.fsg.life.tools.daogen.create;

import com.csc.fsg.life.tools.daogen.entity.*;
import com.csc.fsg.life.tools.daogen.exception.*;

import java.io.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.Iterator;

public class ValueObjectGenerator 
{
    public ValueObjectGenerator() 
    {
    }
    
    public void generateValueObjectFromSQL(String sql, 
                                           String JavaFilenameprefix)
        throws SrcGenBaseException 
    {
        try {
            //pass the tableName get the resultsetMetaData
            //TO DO access schema from new config structure
            ResultSetMetaData metaData = DBAccess.getColumnMetaDataFromSQL(sql);
            ArrayList<ColumnHolder> columnHolders = DBAccess.createColumnHolders(metaData);
            ClassEntity classEntity = createClass(JavaFilenameprefix, 
                                                  JavaFilenameprefix, 
                                                  columnHolders, 
                                                  new ArrayList<String>(),
                                                  false);
            //wirte the class to file
            ClassEntityWriter.write(classEntity);
        } 
        catch (Exception ex) {
            ex.printStackTrace();
            throw new SrcGenBaseException("Failed to create class");
        }
    }
    
    public void generateValueObject(String tableName, 
                                    String JavaFilenameprefix)
        throws SrcGenBaseException 
    {
        generateValueObject(tableName, JavaFilenameprefix, false);
    }
    
    public void generateValueObject(String tableName, 
                                    String JavaFilenameprefix,
                                    boolean xmlMethods)
        throws SrcGenBaseException 
    {
        try {
            //pass the tableName get the resultsetMetaData
            //TO DO access schema from new config structure
            String connSchema = PropertyLoader.getInstance().getProperty("DataBase.schema");
            String schemaTableName = connSchema + "." + tableName;
            ResultSetMetaData metaData = DBAccess.getColumnMetaData(schemaTableName);
            
            ArrayList<ColumnHolder> columnHolders = DBAccess.createColumnHolders(metaData);
            
            //create primary key information
            ArrayList<String> primaryKeys = DBAccess.getPrimaryKeys(connSchema, tableName);
            
            //update column information with primary key info
            processPrimaryKeyInfo(columnHolders, primaryKeys);
            
            ClassEntity classEntity = createClass(tableName,  
                                                  JavaFilenameprefix,
                                                  columnHolders, 
                                                  primaryKeys,
                                                  xmlMethods);
            String JavaDAOFilenamesuffix = PropertyLoader.getInstance().getProperty("DAOExt");
            addGetDataAccessorMethod( classEntity, JavaFilenameprefix, JavaDAOFilenamesuffix );
            
            //wirte the class to file
            ClassEntityWriter.write(classEntity);
        } 
        catch (Exception ex) {
            ex.printStackTrace();
            throw new SrcGenBaseException("Failed to create class");
        }
    }
    
    public void generateValueObjectStoredProcedure(String procName, 
                                                   String JavaFilenameprefix)
        throws SrcGenBaseException 
    {
        try {
            //TO DO access schema from new config structure
            String connSchema = PropertyLoader.getInstance().getProperty("DataBase.schema");
            Connection conn = DBAccess.getConnection();
            DatabaseMetaData dbmd = conn.getMetaData();
            
            ArrayList<ColumnHolder> columnHolders = new ArrayList<ColumnHolder>();
            ResultSet rs = dbmd.getProcedureColumns(null, connSchema, procName, null);

            while (rs.next())
            {
               String columnName = rs.getString("COLUMN_NAME");
               String dataType = rs.getString("TYPE_NAME");
               ColumnHolder holder = new ColumnHolder(columnName, dataType);
               holder.inputOutputType = new Integer(rs.getString("COLUMN_TYPE")).intValue();
               columnHolders.add(holder);
            }
            
            ArrayList<String> primaryKeys = new ArrayList<String>();
            ClassEntity classEntity = createClass(procName,  
                                                  JavaFilenameprefix,
                                                  columnHolders, 
                                                  primaryKeys,
                                                  false);
            //String JavaDAOFilenamesuffix = PropertyLoader.getInstance().getProperty("DAOProcExt");
            //addGetDataAccessorMethod( classEntity, JavaFilenameprefix, JavaDAOFilenamesuffix );
            
            // write the class to file
            ClassEntityWriter.write(classEntity);
        } 
        catch (Exception ex) {
            ex.printStackTrace();
            throw new SrcGenBaseException("Failed to create class");
        }
    }
    
    private void addGetDataAccessorMethod(ClassEntity classEntity, 
                                          String JavaFilenameprefix,
                                          String JavaDAOFilenamesuffix) 
        throws SrcGenBaseException 
    {
        //Write the getDataAccessorObject method
        //String JavaFilenamesuffix = PropertyLoader.getInstance().getProperty("ValueObjectEXT");
        //String JavaDAOFilenamesuffix = PropertyLoader.getInstance().getProperty("DAOExt");
        String modifiers[] = {"public"};
        MethodEntity getDataAccessorObjectMethod = new MethodEntity( "getDataAccessorObject", modifiers, "DataAccessor", null );
        getDataAccessorObjectMethod.appendContent( "return new " + JavaFilenameprefix + JavaDAOFilenamesuffix + "();" );
        classEntity.addEntity( getDataAccessorObjectMethod );
    }
    
    private ClassEntity createClass(String    tableName, 
                                    String    JavaFilenameprefix, 
                                    ArrayList<ColumnHolder> columnHolders, 
                                    ArrayList<String> primaryKeys,
                                    boolean   xmlMethods) 
        throws SrcGenBaseException 
    {
        ClassEntity classEntity = null;
        try {
            //createClass
            String JavaFilenamesuffix = PropertyLoader.getInstance().getProperty("ValueObjectEXT");
            
            String className = JavaFilenameprefix + JavaFilenamesuffix;
            String packageName = PropertyLoader.getInstance().getProperty("ModelPackageName");
            PackageEntity packageEntity = new PackageEntity(packageName);

            //pass the columnHolders and get arraylist of FieldEntity
            ArrayList<FieldEntity> fieldEntities = this.getFieldEntities(tableName, columnHolders);
            
            classEntity = new ClassEntity(className, "DAOModel", new String[] { "java.io.Serializable" } );
            classEntity.addEntity(packageEntity);
            
            if (this.isDate(columnHolders))
                classEntity.addEntity(new ImportEntity("java.sql", "Date"));
			
            for(Iterator<FieldEntity> itt = fieldEntities.iterator(); itt.hasNext();) {
				if (itt.next() instanceof VantageDateFieldEntity) {
					classEntity.addEntity(new ImportEntity("java.util", "Date"));
					classEntity.addEntity(new ImportEntity("com.csc.fsg.life.webapp.ota.lib.utility", "DateHelper"));
					break;
				}
			}
            
            if (this.isTimestamp(columnHolders))
                classEntity.addEntity(new ImportEntity("java.sql", "Timestamp"));
            
            if (this.isTime(columnHolders))
                classEntity.addEntity(new ImportEntity("java.sql", "Time"));

            if (xmlMethods)
                classEntity.addEntity(new ImportEntity("org.w3c.dom"));
            classEntity.addEntity(new ImportEntity("java.util", "ArrayList"));
            classEntity.addEntity(new ImportEntity("com.csc.fsg.life.dao.model"));
			classEntity.addEntity(new ImportEntity("com.csc.fsg.life.dao.dataaccessor"));
            
            classEntity.addEntity(new ImportEntity(PropertyLoader.getInstance().getProperty("DAOPackageName")));
            
            classEntity.addEntities(fieldEntities);
            
            String modifiers[] = {"public"};
            String staticModifiers[] = {"public", "static"};
            
            //Create Empty Constructor
            MethodEntity constructor1 = new MethodEntity( className, modifiers, "", null );
            constructor1.appendContent( "super();" );
            constructor1.appendContent( "dbCopy = null;" );
            classEntity.addEntity( constructor1 );
            
            //Create Constructor with state
            MethodEntity constructor2 = new MethodEntity( className, modifiers, "", new String[]{"int"} );
            constructor2.appendContent( "super(aint);" );
            constructor2.appendContent( "dbCopy = null;" );
            classEntity.addEntity( constructor2 );
            
            //Write DBCopy field
            FieldEntity dbCopyFieldEntity = new FieldEntity( "dbCopy", className, true );
            classEntity.addEntity( dbCopyFieldEntity );
            
            //Write the getModelName method
            MethodEntity getModelNameMethod = new MethodEntity( "getModelName", modifiers, "String", null );
            getModelNameMethod.appendContent( "return \"" + packageName+"."+className + "\";" );
            classEntity.addEntity( getModelNameMethod );
            
            //Write the getTableName method
            MethodEntity getTableName = new MethodEntity( "getTableName", modifiers, "String", null );
            getTableName.appendContent( "return \"" + tableName + "\";" );
            classEntity.addEntity( getTableName );
            
            //Write the createNew method
            MethodEntity createNewMethod = new MethodEntity( "createNew", modifiers, "DAOModel", null );
            createNewMethod.appendContent( "return new " + className + "();" );
            classEntity.addEntity( createNewMethod );
            
            //Write the createCopy method
            MethodEntity createCopyMethod = new MethodEntity( "createCopy", modifiers, "DAOModel", null );
            createCopyMethod.appendContent( className + " newModel = new " + className + "();" );
            int fields = fieldEntities.size();
            for (int i=0; i<fields; i++) {
                FieldEntity fe = fieldEntities.get(i);
                createCopyMethod.appendContent( "newModel.set" + Character.toUpperCase(fe.name.charAt(0)) + fe.name.substring(1)+ "(this.get" + Character.toUpperCase(fe.name.charAt(0)) + fe.name.substring(1) + "());");
            }
            
            createCopyMethod.appendContent("newModel.setModelState(this.getModelState());");
            createCopyMethod.appendContent("return newModel;");
            classEntity.addEntity( createCopyMethod );
            
            //Write the hasChanged method
            MethodEntity hasChangedMethod = new MethodEntity("hasChanged", modifiers, "boolean", null);
            
            hasChangedMethod.appendContent("if (dbCopy == null) return true;");
            for (int i=0; i<fields; i++) {
                FieldEntity fe = fieldEntities.get(i);
                String changedFieldName = Character.toUpperCase(fe.name.charAt(0)) + fe.name.substring(1);
                hasChangedMethod.appendContent("if (this.get"+changedFieldName+"() != null) { ");
                hasChangedMethod.appendContent("     if (!this.get"+changedFieldName+"().equals(dbCopy.get"+changedFieldName+"()))  return true;");
                hasChangedMethod.appendContent("}");
                hasChangedMethod.appendContent(" else {");
                hasChangedMethod.appendContent("     if (dbCopy.get"+changedFieldName+"() != null)  return true;");
                hasChangedMethod.appendContent("}");
            }
            
            hasChangedMethod.appendContent("return false;");
            classEntity.addEntity( hasChangedMethod );
            
            //Write the equals method
            MethodEntity equals = new MethodEntity("equals", modifiers, "boolean",  new String[]{"Object"});
            
            equals.appendContent( className + " a" + className + " = (" + className + ")aObject;");
            for (int i=0; i<fields; i++) {
                FieldEntity fe = fieldEntities.get(i);
                String changedFieldName = Character.toUpperCase(fe.name.charAt(0)) + fe.name.substring(1);
                equals.appendContent("if (this.get"+changedFieldName+"() != null) { ");
                equals.appendContent("    if (!this.get"+changedFieldName+"().equals(a"+className+".get"+changedFieldName+"()))  return false;");
                equals.appendContent("}");
                equals.appendContent(" else {");
                equals.appendContent("    if (a"+className+".get"+changedFieldName+"() != null)  return false;");
                equals.appendContent("}");
            }
            
            equals.appendContent("return true;");
            classEntity.addEntity(equals);
            
            //Write the hasKeysChanged method
            MethodEntity hasKeysChangedMethod = new MethodEntity("hasKeysChanged", modifiers, "boolean", null);
            hasKeysChangedMethod.appendContent("if (dbCopy == null)  return true;");
            for (int i=0; i<fields; i++) {
                FieldEntity fe = fieldEntities.get(i);
                if ( checkIfKeyField( columnHolders, fe )  ) {
                    String changedFieldName = Character.toUpperCase(fe.name.charAt(0)) + fe.name.substring(1);
                    hasKeysChangedMethod.appendContent("if (this.get"+changedFieldName+"() != null) { ");
                    hasKeysChangedMethod.appendContent("   if (!this.get"+changedFieldName+"().equals( dbCopy.get"+changedFieldName+"()))  return true;");
                    hasKeysChangedMethod.appendContent("}");
                    hasKeysChangedMethod.appendContent(" else {");
                    hasKeysChangedMethod.appendContent("   if (dbCopy.get"+changedFieldName+"() != null)  return true;");
                    hasKeysChangedMethod.appendContent("}");
                }
            }
            
            hasKeysChangedMethod.appendContent("return false;");
            classEntity.addEntity(hasKeysChangedMethod);
            
            //Write the hasKeysChangedWithObject method
            MethodEntity hasKeysChangedMethodwithObject = new MethodEntity( "hasKeysChanged", modifiers, "boolean",  new String[]{"Object"});
            
            hasKeysChangedMethodwithObject.appendContent(className + " a" + className + " = (" + className + ")aObject;");
            for (int i=0; i<fields; i++) {
                FieldEntity fe = fieldEntities.get(i);
                ColumnHolder col = columnHolders.get(i);
                if (checkIfKeyField(columnHolders, fe)) {
                    String changedFieldName = Character.toUpperCase(fe.name.charAt(0)) + fe.name.substring(1);
                    hasKeysChangedMethodwithObject.appendContent("if (this.get"+changedFieldName+"() != null) { " );
                    hasKeysChangedMethodwithObject.appendContent("    if (!this.get"+changedFieldName+"().equals(a"+className+".get"+changedFieldName+"()))  return true;");
                    hasKeysChangedMethodwithObject.appendContent("}" );
                    hasKeysChangedMethodwithObject.appendContent(" else {" );
                    hasKeysChangedMethodwithObject.appendContent("     if (a"+className+".get"+changedFieldName+"() != null)  return true;");
                    hasKeysChangedMethodwithObject.appendContent("}" );
                }
            }
            
            hasKeysChangedMethodwithObject.appendContent( "return false;" );
            classEntity.addEntity( hasKeysChangedMethodwithObject );
            
            //Write the isRequiredFieldsNotNull method
            MethodEntity isRequiredFieldsNotNull = new MethodEntity( "isRequiredFieldsNotNull", modifiers, "boolean", null);
            for ( int i = 0; i < fields; i++ ) {
                FieldEntity fe = fieldEntities.get(i);
                if (!isNullHandledByDefault(fe)) {
                    if (!checkIfNullableField(columnHolders, fe)) {
                        String changedFieldName = Character.toUpperCase(fe.name.charAt(0)) + fe.name.substring(1);
                        isRequiredFieldsNotNull.appendContent( "   if (this.get"+changedFieldName+"() == null)  return false;" );
                    }
                }
            }
            
            isRequiredFieldsNotNull.appendContent( "return true;" );
            classEntity.addEntity( isRequiredFieldsNotNull );
            
            //Write the isPrimaryKeysNotNull method
            MethodEntity isPrimaryKeysNotNull = new MethodEntity( "isPrimaryKeysNotNull", modifiers, "boolean", null);
            for ( int i=0; i<fields; i++ ) {
                FieldEntity fe = fieldEntities.get(i);
                if ((checkIfKeyField(columnHolders, fe)) 
                &&  (!checkIfNullableField(columnHolders, fe))) {
                    String changedFieldName = Character.toUpperCase(fe.name.charAt(0)) + fe.name.substring(1);
                    
                    isPrimaryKeysNotNull.appendContent( "if (this.get"+changedFieldName+"() == null)  return false;" );
                }
            }
            
            isPrimaryKeysNotNull.appendContent( "return true;" );
            classEntity.addEntity( isPrimaryKeysNotNull );
            
            //Write the toString method
            MethodEntity toString = new MethodEntity( "toString", modifiers, "String", null);
            
            toString.appendContent( "StringBuffer sb = new StringBuffer();" );
            
            for (int i=0; i<fields; i++ ) {
                FieldEntity fe = fieldEntities.get(i);
                String changedFieldName = Character.toUpperCase(fe.name.charAt(0)) + fe.name.substring(1);
                toString.appendContent( "sb.append (\"" + changedFieldName + "=\"+this.get"+changedFieldName+"()+\"  \");" );
            }
            
            toString.appendContent( "return new String(sb);" );
            classEntity.addEntity( toString );
            
            //Write the getAsModelColumns method
            MethodEntity getAsModelColumns = new MethodEntity( "getAsModelColumns", modifiers, "ArrayList", null);
            
            getAsModelColumns.appendContent( "\tArrayList retval = new ArrayList();" );
            for (int i=0; i<fields; i++) {
                FieldEntity fe = fieldEntities.get(i);
                ColumnHolder col = columnHolders.get(i);
                
                String changedFieldName = Character.toUpperCase(fe.name.charAt(0)) + fe.name.substring(1);
                if (i == 0) {
                    getAsModelColumns.appendContent("\tModelColumn modelColumn = new ModelColumn(\"" + col.column_name + "\");");
                }
                else {
                    getAsModelColumns.appendContent("\tmodelColumn = new ModelColumn(\"" + col.column_name + "\");");
                }
                
                getAsModelColumns.appendContent("\tif (dbCopy != null) {");
                getAsModelColumns.appendContent("\t\tif (dbCopy.get"+changedFieldName+"() != null) {");
                getAsModelColumns.appendContent("\t\t\tmodelColumn.setOldData(dbCopy.get"+changedFieldName+"().toString());");
                getAsModelColumns.appendContent("\t\t}");
                getAsModelColumns.appendContent("\t}");
                
                getAsModelColumns.appendContent("\tif (get"+changedFieldName+"() != null) {" );
                getAsModelColumns.appendContent("\t\tmodelColumn.setNewData(get"+changedFieldName+"().toString());");
                getAsModelColumns.appendContent("\t}");
                
                getAsModelColumns.appendContent("\tretval.add(modelColumn);");
                
            }
            
            getAsModelColumns.appendContent( "return retval;" );
            classEntity.addEntity( getAsModelColumns );
            
            //Write the xml methods
            if (xmlMethods) {
                MethodEntity toXML = new MethodEntity("toXML", modifiers, "Element", new String[]{"Document"});
                toXML.appendContent("Element element = aDocument.createElement(\"" + className +"\");");
                for (int i=0; i<fields; i++ ) {
                    FieldEntity fe = fieldEntities.get(i);
                    String changedFieldName = Character.toUpperCase(fe.name.charAt(0)) + fe.name.substring(1);
                    toXML.appendContent("element.setAttribute(\"" + fe.name + "\", toSafeString(this.get"+changedFieldName+"()));");
                }
                toXML.appendContent("return element;");
                classEntity.addEntity(toXML);
                
                String parameters[] = {"Element"};
                MethodEntity fromXML = new MethodEntity("fromXML", modifiers, "DAOModel", parameters);
                String changedClassName = Character.toLowerCase(className.charAt(0)) + className.substring(1);
                fromXML.appendContent(className + " " + changedClassName + " = new " + className + "();");
                for (int i=0; i<fields; i++ ) {
                    FieldEntity fe = fieldEntities.get(i);
                    String changedFieldName = Character.toUpperCase(fe.name.charAt(0)) + fe.name.substring(1);
                    if (fe.fieldType.equals("String"))
                        fromXML.appendContent(changedClassName + ".set" + changedFieldName + 
                                              "(aElement.getAttribute(\"" + fe.name + "\"));");
                    else if (!fe.fieldType.equals("Timestamp"))
                        fromXML.appendContent(changedClassName + ".set" + changedFieldName + "(to" + fe.fieldType +
                                              "(aElement.getAttribute(\"" + fe.name + "\")));");
                }
                fromXML.appendContent("return " + changedClassName + ";");
                classEntity.addEntity(fromXML);
            }
            
            //Write the getOldCopy method
            MethodEntity getOldCopy = new MethodEntity( "getOldCopy", modifiers, "DAOModel", null);
            
            getOldCopy.appendContent( "return dbCopy;" );
            classEntity.addEntity( getOldCopy );
            
            //Write the setOldCopy method
            MethodEntity setOldCopy = new MethodEntity( "setOldCopy", modifiers, "void", new String[]{"DAOModel"});
            
            setOldCopy.appendContent( "if (aDAOModel != null) {");
            setOldCopy.appendContent( "\tdbCopy = (" + className + ")aDAOModel;" );
            setOldCopy.appendContent( "}" );
            setOldCopy.appendContent( "else" );
            setOldCopy.appendContent( "{" );
            setOldCopy.appendContent( "\tdbCopy = null;" );
            setOldCopy.appendContent( "}" );
            classEntity.addEntity( setOldCopy );
            
            return classEntity;
        } 
        catch (Exception ex) {
            ex.printStackTrace();
            throw new SrcGenBaseException("Failed to create class");
        }
    }
    
    private ArrayList<FieldEntity> getFieldEntities(String tableName, ArrayList<ColumnHolder> holders)
        throws SQLException, 
               SrcGenBaseException 
    {
        ArrayList<FieldEntity> list = new ArrayList<FieldEntity>();
        int colCount = holders.size();
        for (int i = 0; i<colCount; i++)
		{
            ColumnHolder holder = holders.get(i);
			
			FieldEntity entity = null;
			if (isColumnVantageDate(tableName, holder))
				entity = new VantageDateFieldEntity(holder.var_name, holder.var_type, true);
			else
				entity = new FieldEntity(holder.var_name, holder.var_type, true);
			
            list.add(entity);
        }
        return list;
    }

	protected boolean isColumnVantageDate(String tableName, ColumnHolder holder)
	{
		return false;
	}

	public boolean isTimestamp(ArrayList<ColumnHolder> holders)
        throws SrcGenBaseException 
    {
        int colCount = holders.size();
        for (int i = 0; i<colCount; i++) {
            ColumnHolder holder = holders.get(i);
            if (holder.var_type.equals("Timestamp"))
                return true;
        }
        return false;
    }
    
    public boolean isDate(ArrayList<ColumnHolder> holders)
        throws SrcGenBaseException 
    {
        int colCount = holders.size();
        for (int i = 0; i<colCount; i++) {
            ColumnHolder holder = holders.get(i);
            if (holder.var_type.equals("Date"))
                return true;
        }
        return false;
    }
    
    public boolean isTime(ArrayList<ColumnHolder> holders)
        throws SrcGenBaseException 
    {
        int colCount = holders.size();
        for (int i = 0; i<colCount; i++) {
            ColumnHolder holder = holders.get(i);
            if (holder.var_type.equals("Time"))
                return true;
        }
        return false;
    }
    
    private boolean checkIfKeyField(ArrayList<ColumnHolder> columnHolders, 
                                    FieldEntity fe) 
    {
        for (int i =0; i<columnHolders.size(); i++) {
            ColumnHolder col = columnHolders.get(i);
            if (col.var_name.equalsIgnoreCase(fe.name)) {
                if (col.column_isPrimaryKey) {
                    return true;
                }
                else {
                    return false;
                }
            }
        }
        return false;
    }
    
    private boolean checkIfNullableField(ArrayList<ColumnHolder> columnHolders, 
                                         FieldEntity fe ) 
    {
        for (int i =0; i< columnHolders.size(); i++) {
            ColumnHolder col = columnHolders.get(i);
            
            //if column type is Timestamp, value will be set to CURRENT TIMESTAMP
            //in the insert or update, therefore no need to perform null test
            if (col.var_type.equals("Timestamp"))
                return true;
            
            if (col.var_name.equalsIgnoreCase(fe.name)) {
                if (col.isNullable) {
                    return true;
                }
                else {
                    return false;
                }
            }
        }
        return false;
    }
    
    private void processPrimaryKeyInfo(ArrayList<ColumnHolder> columnHolders, 
                                       ArrayList<String> primaryKeys)
        throws SQLException,
               SrcGenBaseException 
    {
        int keyCount = primaryKeys.size();
        for (int i=0; i<keyCount; i++) {
            updatePrimaryKeyInfo(columnHolders, primaryKeys.get(i));
        }
    }
    
    private void updatePrimaryKeyInfo(ArrayList<ColumnHolder> columnHolders, 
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
    
    private boolean isNullHandledByDefault(FieldEntity fe ) 
    {
        if ((fe.fieldType.equals("Integer"))
        ||  (fe.fieldType.equals("Double"))        
        ||  (fe.fieldType.equals("Date"))) {
            return true;
        }
        else {
            return false;
        }
    }
    
}
