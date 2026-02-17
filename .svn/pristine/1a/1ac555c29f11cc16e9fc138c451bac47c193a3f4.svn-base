package com.csc.fsg.life.tools.daogen.create;

import java.util.*;
import java.io.*;
import com.csc.fsg.life.tools.daogen.exception.SrcGenBaseException;

public class PropertyLoader 
{
    private Properties props;
	private Properties overridenProps;
	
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
		overridenProps = new Properties();
        this.loadProperties(propsFile);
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

		if (propsFile == null)
		{
			propsFile = "/com/csc/fsg/life/tools/daogen/SourceGenerator.properties";
		}

		System.out.println("Loading props file: " + propsFile);
		
        stream = getClass().getResourceAsStream(propsFile);
        try
		{
            props.load(stream);
        }
        catch(Exception e)
		{
            e.printStackTrace();
            throw new SrcGenBaseException("Missing propertyFile. Make sure it is in classpath. ", e);
        }
		
        System.out.println(props);
        System.out.println("**********************************************");
    }
    
    public String getProperty(String name)  
    {
        return props.getProperty(name);
    }

	public void setPropertyOverride(String name, String value)
	{
		Object oldValue = props.setProperty(name, value);

		// If there is an old value, save it.
		if (oldValue != null)
			overridenProps.setProperty(name, (String)oldValue);
	}

	public void restoreProperty(String name)
	{
		String oldValue = (String)overridenProps.setProperty(name, "");
		props.setProperty(name, oldValue);
	}
}
