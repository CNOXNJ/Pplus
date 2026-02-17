package com.csc.fsg.life.tools.daogen.create;

import com.csc.fsg.life.tools.daogen.entity.*;
import com.csc.fsg.life.tools.daogen.exception.SrcGenBaseException;
import java.io.*;
import java.util.ArrayList;

public class ClassEntityWriter 
{
    public ClassEntityWriter() 
    {
    }
    
    public static void main(String[] args) 
    {
        ClassEntityWriter classEntityWriter1 = new ClassEntityWriter();
    }
    
    public static void write(ClassEntity classentity)
        throws IOException,
               SrcGenBaseException 
    {
        String fileName = "/" + classentity.name + ".java";
        ArrayList<Entity> list  = classentity.getEntities(new EntityType("Package"));
        Entity packEntity = list.get(0);
        String packName = new String(packEntity.name);
        packName = packName.replace('.','/');
        
        String rootDirectory = PropertyLoader.getInstance().getProperty("SourceDestination");
        File packageFile = new File(rootDirectory + "/" + packName );
        packageFile.mkdirs();
        String fullfilename = rootDirectory + "/" + packName + "/" +  fileName;
        System.out.println("file full name: " + fullfilename );
        FileWriter writer = new FileWriter(fullfilename);
        String content = classentity.getOutputToCreateClass();
        //System.out.println("********content **********");
        //System.out.println(content);
        writer.write(content);
        writer.flush();
        writer.close();
    }
}