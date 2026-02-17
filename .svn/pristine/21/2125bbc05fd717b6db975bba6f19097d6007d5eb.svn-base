package com.csc.fsg.life.tools.daogen;

import java.io.*;
import java.sql.*;
import java.util.*;

import org.w3c.dom.*;

import com.csc.fsg.life.tools.daogen.create.*;

public class SourceGeneratorFromXML 
{
    public static void main(String[] args) 
        throws Exception 
    {
        if (args.length < 2) {
            System.out.println("Usage: <props-file> <xml-file> ");
            return;
        }

		PropertyLoader.getInstance(args[0]);
		
        Connection con = null;
        try {
            con = DBAccess.getConnection();
            XMLReader reader = new XMLReader(args[1]);
            ArrayList<Element> tables = reader.getTableList();
            int size = tables.size();
            ValueObjectGenerator valgen = new ValueObjectGenerator();
            DAOGenerator daogen = new DAOGenerator();
            for (int i = 0; i < size; i++) {
                String tableName = reader.getTableName(tables.get(i));
                String generatedcolumn = reader.getGeneratedColumnName(tables.get(i));
                String generationtype = reader.getGenerationType(tables.get(i));
                String auditGeneration = reader.getShallGenerateAudit(tables.get(i));
                System.out.println( tableName + "   " + generatedcolumn + " " + generationtype + "  " + auditGeneration);
                daogen.setGeneratedColumn(null);
                daogen.setGenerateAuditCall(false);
                if ((auditGeneration != null )
                &&  (auditGeneration.equalsIgnoreCase ("false"))) {
                    daogen.setGenerateAuditCall (false);
                }
                
                if ((generationtype == null)
                ||  (generationtype.equalsIgnoreCase("BOTH"))) {
                    valgen.generateValueObject(tableName, tableName);
                    if ((generatedcolumn != null)
                    &&  (generatedcolumn.trim().length() > 0)) {
                        daogen.setGeneratedColumn(generatedcolumn);
                    }
                    
                    daogen.generateDAO(tableName, tableName);
                }
                else {
                    if (generationtype.equalsIgnoreCase("DAO")) {
                        if ((generatedcolumn != null)
                        &&  (generatedcolumn.trim().length() > 0)) {
                            daogen.setGeneratedColumn(generatedcolumn);
                        }
                        
                        daogen.generateDAO(tableName, tableName);
                    }
                    else {
                        if (generationtype.equalsIgnoreCase("MODEL")) {
                            valgen.generateValueObject(tableName, tableName);
                        }
                        else {
                            if (generationtype.equalsIgnoreCase("EXTN")) {
                                String virtualprimarycolumns = reader.getVirtualPrimaryColumns(tables.get(i));
                                
                                if (virtualprimarycolumns != null) {
                                    StringTokenizer tok = new StringTokenizer(virtualprimarycolumns, " ");
                                    if (tok.countTokens() >= 1) {
                                        ArrayList<String> primaryKeys = new ArrayList<String>();
                                        while (tok.hasMoreTokens()) {
                                            String key = tok.nextToken();
                                            primaryKeys.add(key);
                                        }
                                        
                                        String extensionfilename = reader.getExtensionFileName(tables.get(i));
                                        if (extensionfilename != null) {
                                            daogen.generateDAOExtension(tableName, extensionfilename, primaryKeys);
                                        }
                                        else {
                                            daogen.generateDAOExtension(tableName, tableName, primaryKeys);
                                        }
                                    }
                                }
                            }
                            else {
                                if (generationtype.equalsIgnoreCase("SQL")) {
                                    String sqlFile = reader.getSQLFileName(tables.get(i));
                                    String sqlName = "";
                                    String sql = "";
                                    try {
                                        File f = new File(sqlFile);
                                        FileReader fr = new FileReader(f);
                                        char[] data = new char[(int)f.length()];
                                        fr.read(data, 0, (int)f.length());
                                        String dataString = new String( data );
                                        sqlName = dataString.substring(0, dataString.indexOf("\n")-1);
                                        sql = dataString.substring(dataString.indexOf ("\n")+1);
                                    }
                                    catch ( Exception e ) {
                                        e.printStackTrace();
                                    }
                                    
                                    valgen.generateValueObjectFromSQL(sql, sqlName);
                                    daogen.generateDAOFromSQL(sql, sqlName);
                                }
                            }
                        }
                    }
                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            if (con != null) {
                try {
                    con.close();
                }
                catch (Exception e1) {
                    e1.printStackTrace();
                }
            }
            
            System.out.println("Done");
        }
    }
}
