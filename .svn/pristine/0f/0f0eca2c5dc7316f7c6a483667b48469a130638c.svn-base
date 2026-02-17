package com.csc.fsg.life.pplus.arch.bo;


import java.io.Serializable;

/** 
 * Class that exposes the P+ version. Fetches the Implementation-Version
 * manifest attribute from the pplusService jar file.
 * SHK 05/30/2013 136543
*/
public class PplusVersion implements Serializable
{
	public static String getImplementationVersion()
	{		
		return PplusVersion.class.getPackage().getImplementationVersion();
	}	
	
	public static String getSpecificationVersion()
	{		
		return PplusVersion.class.getPackage().getSpecificationVersion();
	}

}
