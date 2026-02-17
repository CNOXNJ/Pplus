package com.csc.fsg.life.tools.daogen;

import java.sql.*;
import java.util.ArrayList;
import com.csc.fsg.life.tools.daogen.create.*;

public class SourceGenerator 
{
    public static void main(String[] args)
        throws Exception 
    {
        if (args.length < 2) {
            System.out.println("Usage <props-file>  <tableName> (1+ Required) ");
            return;
        }

		PropertyLoader props = PropertyLoader.getInstance(args[0]);

		// Create valgen class.
		String valgenClass = props.getProperty("ValueObjectGenerator");
		Class vgClass = Class.forName(valgenClass);

		// Create daogen class.
		String daogenClass = props.getProperty("DAOGenerator");
		Class dgClass = Class.forName(daogenClass);
		
        Connection con = DBAccess.getConnection();
        String tableName = null;
        String javaFileNamePrefix = null;
        ArrayList<String> orderCols = new ArrayList<String>();
        boolean xmlMethods = false;
        boolean orderBy = false;
        for (int i=0; i<args.length; i++) {   
            // check for XML method option
	        if (args[i].equals("-x")) {
                xmlMethods = true;
            }
            // check for columns to order by
            else if (args[i].equals("-o")) {
                orderBy = true;
            }
            else if (orderBy) {
                // add to collection of columns to sort by
                orderCols.add(args[i]);
            }
            else {
                tableName = args[i];
                javaFileNamePrefix = tableName;
            }
        }
            
        //Generate bean\model
		ValueObjectGenerator valgen = (ValueObjectGenerator)vgClass.newInstance();
        valgen.generateValueObject(tableName, javaFileNamePrefix, xmlMethods);
        
        //Generate DAO
        DAOGenerator daogen = (DAOGenerator)dgClass.newInstance();
        daogen.generateDAO(tableName, javaFileNamePrefix, orderCols);
        
        con.close();
        System.out.println( "Done" );
    }
}
