package com.csc.fsg.life.tools.daogen;
import java.io.*;
import java.sql.*;

import com.csc.fsg.life.tools.daogen.create.*;

public class SourceGeneratorFromSQL 
{
    public static void main(String[] args)
        throws Exception 
    {
        if (args.length < 2) {
            System.out.println("Usage <props-file> <input-file> ");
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
        String sql = "";
        try
		{
            File f = new File(args[1]);
            FileReader fr = new FileReader(f);
            char[] data = new char[(int)f.length()];
            fr.read (data, 0, (int)f.length());
            String dataString = new String(data);
            tableName = dataString.substring(0, dataString.indexOf("\n")-1);
            sql = dataString.substring(dataString.indexOf("\n")+1);
            System.out.println( tableName );
            System.out.println( sql );
        }
        catch (Exception e) {
			e.printStackTrace();
            System.out.println(e);
			System.exit(0);
        }
        
        String JavaFileNamePrefix = tableName;
        Connection con = DBAccess.getConnection();
        
        //Generate bean\model
		ValueObjectGenerator valgen = (ValueObjectGenerator)vgClass.newInstance();
        valgen.generateValueObjectFromSQL(sql, JavaFileNamePrefix);
        
        //Generate DAO
		DAOGenerator daogen = (DAOGenerator)dgClass.newInstance();
        daogen.generateDAOFromSQL(sql, JavaFileNamePrefix);
        
        con.close();
    }
}
