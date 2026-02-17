package com.csc.fsg.life.tools.xgen2;

import java.util.*;

import com.csc.fsg.life.tools.xgen2.common.*;
import com.csc.fsg.life.tools.xgen2.gen.*;
import com.csc.fsg.life.tools.xgen2.model.*;
import com.csc.fsg.life.tools.xgen2.parser.*;


/**
   This class is a factory for creating
   project specific generators.
**/
public class ProjectFactory
{

	/**
	   For now, turn a root element of component into "usecase"
	   so that we use ota.
	**/
	public static String convertRoot(String rootElement)
	{
		if (rootElement.equals("component"))
			return "usecase";
		return rootElement;
	}

	/**
	   Gets the project specific master use case generator.
	**/
	public static MasterCodeGenerator
		getProjectMasterGenerator(String         rootElement,
								  XGenProperties props)
		throws GenException
	{
		String masterGenClassName =
			props.getProjectMasterGeneratorClass(convertRoot(rootElement));

		MasterCodeGenerator master =
			(MasterCodeGenerator)createClass(rootElement,
											 masterGenClassName,
											 "Master Generator");
		master.setProps(props);

		return master;
	}

	public static Map<String, DataTypeNamer> m_dtns = new Hashtable<String, DataTypeNamer>();

	/**
	   Create the Data Type Namer - it is always a singleton per project.
	**/
	public static DataTypeNamer
		getProjectDataTypeNamer(String         rootElement,
								XGenProperties props)
		throws GenException
	{
		String convertedRoot = convertRoot(rootElement);

		if (m_dtns.get(convertedRoot) != null)
			return m_dtns.get(convertedRoot);

		String className =
			props.getProjectDataTypeNamerClass(convertedRoot);

		if (className.trim().length() <= 0)
			className = "com.csc.fsg.life.tools.xgen2.gen.DataTypeNamer";

		DataTypeNamer dataTypeNamer =
			(DataTypeNamer)createClass(rootElement,
									   className,
									   "DataTypeNamer");

		m_dtns.put(convertedRoot, dataTypeNamer);

		return dataTypeNamer;
	}


	/**
	 **/
	public static ParserHandlerFactory
		getProjectParserHandler(String         rootElement,
								XGenProperties props)
		throws GenException
	{
		String className =
			props.getProjectParserHandlerClass(convertRoot(rootElement));

		if (className.trim().length() <= 0)
			return null;

		return (ParserHandlerFactory)createClass(rootElement,
												 className,
												 "Parser Handler Factory");
	}


	/**
	   Gets the project's UseCaseSpec object
	**/
	public static UseCaseSpec getProjectUseCaseSpec(String rootElement,
													XGenProperties props)
		throws GenException
	{
		String usecaseClassName =
			props.getProjectUseCaseSpecClass(convertRoot(rootElement));

		// Use default, if null
		if ((usecaseClassName == null) ||
			(usecaseClassName.trim().length() == 0))
			usecaseClassName = "com.csc.fsg.life.tools.xgen2.model.UseCaseSpec";

		UseCaseSpec uc = (UseCaseSpec)createClass(rootElement,
												  usecaseClassName,
												  "Use Case Spec");

		uc.setProps(props);
		return uc;
	}

	/**
	   Creates a generator helper object from its class name.
	**/
	public static Object createClass(String rootElement,
									 String className,
									 String genDesc)
		throws GenException
	{
		if (className.trim().length() <= 0)
			throw new GenException(genDesc + " for root element: '" + rootElement +
								   "' not found");

		// Get the class.
		Class clazz = null;
		try
		{
			clazz = Class.forName(className);
		}
		catch(ClassNotFoundException nfe)
		{
			throw new GenException(genDesc + " for root element: '" + rootElement +
								   "' class creation failed with: " + nfe.getMessage());
		}

		// Get an instance
		try
		{
			return clazz.newInstance();
		}
		catch(Exception e)
		{
			throw new GenException(genDesc + " for root element: '" + rootElement +
								   "' creation failed with: " + e.getMessage());
		}
	}
}

