package com.csc.fsg.life.tools.copybook;

import java.io.*;
import java.util.*;
import com.csc.fsg.life.tools.copybook.exception.SrcGenBaseException;

public class PropertyLoader 
{
    public Properties props;
    private static PropertyLoader instance;
    
    private PropertyLoader()
        throws SrcGenBaseException 
    {
		this(null);
    }

    private PropertyLoader(String propsFile)
        throws SrcGenBaseException 
    {
        props = new Properties();
        this.loadProperties(propsFile);
    }
    
    public static void main(String[] args)
        throws SrcGenBaseException 
    {
        String s = PropertyLoader.getInstance().getProperty("JavaClassname");
        System.out.println("ClassName " + s );
    }
    
    public static PropertyLoader getInstance()
        throws SrcGenBaseException 
    {
		return getInstance(null);
    }

    public static PropertyLoader getInstance(String propsFile)
        throws SrcGenBaseException 
    {
        if (instance == null)
            instance = new PropertyLoader(propsFile);
        return instance;
    }
    
    void loadProperties(String propsFile)
        throws SrcGenBaseException 
    {
        InputStream stream = null;

		if (propsFile == null) {
			propsFile = "/com/csc/fsg/life/tools/copybook/SourceGenerator.properties";
		}

		//System.out.println("Loading props file: " + propsFile);
		
        stream = getClass().getResourceAsStream(propsFile);
        try {
            props.load(stream);
        }
        catch(Exception e) {
            e.printStackTrace();
            throw new SrcGenBaseException("Missing propertyFile. Make sure it is in classpath. ", e);
        }
		
        //System.out.println(props);
        //System.out.println("**********************************************");
    }
    
    public String getProperty(String name)  
    {
        return props.getProperty(name);
    }
}
