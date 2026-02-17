package com.csc.fsg.life.tools.daogen;

import java.io.*;
import java.sql.*;
import java.util.*;

import com.csc.fsg.life.tools.daogen.create.*;

public class ExtensionSourceGenerator 
{
    public static void main(String[] args)
        throws Exception 
    {
   	
        if (args.length < 2 ) {
            System.out.println("Usage <props-file> <ext-file> ");
            return;
        }

		PropertyLoader props = PropertyLoader.getInstance(args[0]);

		// Create valgen class.
		String valgenClass = props.getProperty("ValueObjectGenerator");
		Class vgClass = Class.forName(valgenClass);

		// Create daogen class.
		String daogenClass = props.getProperty("DAOGenerator");
		Class dgClass = Class.forName(daogenClass);
		
        String tableName = "";
        String fileNamePrefix = "";
        Connection con = DBAccess.getConnection();
        try
		{
            BufferedReader in = new BufferedReader(new FileReader(args[1]));
            String dataString = in.readLine();
            System.out.println( "Arguments DataString: " + dataString );
            while (dataString != null) {
                StringTokenizer tok = new StringTokenizer(dataString, " ");
                if (tok.countTokens() >= 3) {
		            fileNamePrefix= tok.nextToken();
                    tableName = tok.nextToken();
                    System.out.println("ExtensionSourceName: "+fileNamePrefix);
                    System.out.println("ExtensionTableName: "+tableName);
                    ArrayList<String> primaryKeys = new ArrayList<String>();
                    ArrayList<String> orderCols = new ArrayList<String>();
                    while (tok.hasMoreTokens()) {
                        String key = tok.nextToken();
                        System.out.println(key);
                        primaryKeys.add(key);
                    }
                    
                    // order by clause on line 2
                    dataString = in.readLine();
                    if (dataString != null && dataString.startsWith("ORDER BY")) {
                        dataString = dataString.substring(dataString.indexOf("ORDER BY")+8);
                        tok = new StringTokenizer ( dataString, " " );
                        
                        while (tok.hasMoreTokens()) {
                            String col = tok.nextToken();
                            System.out.println ( col );
                            orderCols.add (col);
                        }
                    }
                    
					DAOGenerator daogen = (DAOGenerator)dgClass.newInstance();
                    daogen.generateDAOExtension(tableName, fileNamePrefix, primaryKeys, orderCols); 
                }
                else {
                    if (tok.countTokens() == 1) {
                        tableName = tok.nextToken();
                        ArrayList<String> orderCols = new ArrayList<String>();
                        
                        // order by clause on line 2
                        dataString = in.readLine();
                        if (dataString != null && dataString.startsWith("ORDER BY")) {
                            dataString = dataString.substring(dataString.indexOf("ORDER BY")+8);
                            tok = new StringTokenizer ( dataString, " " );
                            
                            while (tok.hasMoreTokens()) {
                                String col = tok.nextToken();
                                System.out.println ( col );
                                orderCols.add (col);
                            }
                        }
                    
                        //Generate bean/model
						ValueObjectGenerator valgen = (ValueObjectGenerator)vgClass.newInstance();
                        valgen.generateValueObject(tableName, tableName);
                        
                        //Generate DAO
						DAOGenerator daogen = (DAOGenerator)dgClass.newInstance();
                        daogen.generateDAO(tableName, tableName, orderCols); 
                    }
                    else {
                        System.out.println("Cannot process " + dataString);
                    }
                }
                
                dataString = in.readLine();
            }
        }
        catch (Exception e) {
            System.out.println(e);
        }
        finally {
            con.close ();
        }
        
        System.out.println("Done");
    }
}
