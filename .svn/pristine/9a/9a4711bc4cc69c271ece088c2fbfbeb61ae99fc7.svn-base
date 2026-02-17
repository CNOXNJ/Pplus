package com.csc.fsg.life.tools.xgen2;


import java.io.*;
import java.net.*;

import org.xml.sax.*;


/**
   Resolves the DTD for the use case generator.
**/
public class DtdFinder
	implements EntityResolver
{

	/**
	   Create the entity resolver that finds DTD's.
	**/
	public DtdFinder()
	{
	}


	public InputSource resolveEntity (String publicId, String systemId)
	{
		//System.out.println("Resolving entity: " + publicId + ", " + systemId);
		String sysId = systemId.toLowerCase();

		ClassLoader cl = getClass().getClassLoader();
		URL url = null;
		String dtd = null;
		
		String dtds[][] = 
		{
			{ "pruusecase.dtd",    "pruusecase.dtd" },
			{ "prucommon.dtd",     "prucommon.dtd" },
			{ "ppfausecase.dtd",   "ppfausecase.dtd" },
			{ "ppfacommon.dtd",    "ppfacommon.dtd" },
			{ "rpsusecase.dtd",    "rpsusecase.dtd" },
			{ "rpscommon.dtd",     "rpscommon.dtd" },
			{ "xgusecase.dtd",     "xgusecase.dtd" },
			{ "xgcommon.dtd",      "xgcommon.dtd" },
			{ "avmusecase.dtd",    "avmusecase.dtd" },
			{ "avmcommon.dtd",     "avmcommon.dtd" },
			{ "pplususecase.dtd",  "pplususecase.dtd" },
			{ "ppluscommon.dtd",   "ppluscommon.dtd" },
			{ "usecase.dtd",       "usecase.dtd" },
			{ "otacommon.dtd",     "otacommon.dtd" },
			{ "component.dtd",     "component.dtd" },
			{ "common.dtd",        "common.dtd" },
			{ "tables.dtd",        "tables.dtd" },
			{ "attributedomain",   "AttributeDomainCoreMetaData.dtd" },
			{ "coredomain.dtd",    "CoreDomain.dtd" },
			{ "displaydomain.dtd", "DisplayDomain.dtd" },
			{ "domainsystemmetadata.dtd", "DomainSystemMetaData.dtd" },
			{ "systemdomain.dtd",   "SystemDomain.dtd" },
		};

		for(int i = 0; i < dtds.length; i++) {
			if (sysId.indexOf(dtds[i][0]) >= 0) {
				dtd = dtds[i][1];
				url = cl.getResource(dtd);
				break;
			}
		}

		if (url != null) {
			//System.out.println("filename = " + dtd);
			InputStream fis = cl.getResourceAsStream(dtd);
			return new InputSource(fis);
		} else {
			System.out.println("Resolving entity: " + publicId + ", " + systemId);
			System.out.println("url is null");
		}
		
		// use the default behaviour
		return null;
	}
}

