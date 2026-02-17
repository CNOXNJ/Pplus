package com.csc.fsg.life.tools.daogen;

import java.sql.*;

import com.csc.fsg.life.tools.daogen.create.*;

public class SourceGeneratorDAOOnly 
{
    public static void main(String[] args)
        throws Exception 
    {
        if (args.length < 1) {
            System.out.println("Usage tableNames(Required) ");
            return;
        }
        
        Connection con = DBAccess.getConnection();
        for (int i=0; i<args.length; i++) {
            String tableName = args[i];
            String JavaFileNamePrefix = tableName;
            
            //Generate DAO
            DAOGenerator daogen = new DAOGenerator();
            daogen.generateDAO(tableName, JavaFileNamePrefix);
        }
        
        con.close();
        System.out.println( "Done" );
    }
}