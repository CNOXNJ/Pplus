package com.csc.fsg.life.tools.xml;


import java.lang.reflect.*;
import java.util.*;
import org.w3c.dom.*;

import com.csc.fsg.life.common.util.ObjectFieldRef;


/**
 **/
public class ObjectToXmlMethodVisitor
	extends MethodVisitor
{
	private ObjectToXmlTool tool;
	private Document doc;
	private Element  elem;
	private Object   obj;
	
	private  String indent;

	
	/**
	   Buils a method visitor with a class.
	**/
	public ObjectToXmlMethodVisitor(Class clz,
									Set<ObjectFieldRef> skippedSet,
									ObjectToXmlTool tool,
									Document doc,
									Element  elem,
									Object   obj,
									String indent)
	{
		super(clz, skippedSet);
		this.tool = tool;
		this.doc = doc;
		this.elem = elem;
		this.obj = obj;
		this.indent = indent;
	}

	/**
	 **/
	public void visitMethod(Method m, String methodName)
		throws ClassNotFoundException,
			   IllegalAccessException,
			   InvocationTargetException
	{
		log(indent + "Method Name: " + m.getName());

		// Get the return type.
		Class returnClass = m.getReturnType();
		ClassUtil returnClassUtil = new ClassUtil(returnClass);

		// Call the method to get the value.
		Object attrValue = m.invoke(obj, null);

		// Build the next child and add.
		Node child = tool.buildNode(doc, null, attrValue, obj, methodName, indent);
		if (child != null)
			if (child instanceof Attr)
				elem.setAttributeNode((Attr)child);
			else
				elem.appendChild((Element)child);
	}
	
}



