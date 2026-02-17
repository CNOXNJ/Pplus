package com.csc.fsg.life.avm.arch.bo;


import java.io.Serializable;

/** 
 * Class that exposes the AVM version. Fetches the Implementation-Version
 * manifest attribute from the avmService jar file.
*/
public class AvmVersion implements Serializable
{
	public static String getImplementationVersion()
	{		
		return AvmVersion.class.getPackage().getImplementationVersion();
	}	
	
	public static String getSpecificationVersion()
	{		
		return AvmVersion.class.getPackage().getSpecificationVersion();
	}

}
