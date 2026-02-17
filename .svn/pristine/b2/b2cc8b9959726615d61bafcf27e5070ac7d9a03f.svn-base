package com.csc.fsg.life.tools.xgen2.parser;

import com.csc.fsg.life.common.util.ObjectFieldRef;

import java.util.HashMap;

/**
   This is the map of DTD client fields names to the actual
   object/field name.  
**/
public class ClientFieldMap
{	

	private HashMap m_clientFieldMap = new HashMap();						
	
	public ClientFieldMap()
	{
		m_clientFieldMap.put("type",new ObjectFieldRef("clientType","ClientModel"));
		m_clientFieldMap.put("pdf.Indicator",new ObjectFieldRef("pdfIndicator","ClientModel"));
	}
	
	public ObjectFieldRef getClientFieldRef(String clientField)
		throws ParseException
	{
		ObjectFieldRef ref =
			(ObjectFieldRef)m_clientFieldMap.get(clientField);
		if (ref == null)
			throw new ParseException("Unmapped client field in ClientFieldMap: " + clientField);
		return ref;
	}
}

