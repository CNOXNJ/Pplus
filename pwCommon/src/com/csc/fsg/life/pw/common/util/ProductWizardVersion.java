package com.csc.fsg.life.pw.common.util;


/**
 * @author rscranto
 *
 * NOTE: ProductWizardVersion.java is created by the build process from ProductWizardVersion.java.tmpl
 * Any change should be made to the tmpl file, not the .java file.
 * Refer to timestampVersionClass in build.xml for more detail.
 */
 
public class ProductWizardVersion 
{
	// The following 2 lines are modifed by the build script
	public final static String buildVersion = "${version}";
	public final static String buildTime    = "December 23 2025 @ 2028";

	public static String getVersionStringForLog(String system)
	{
		StringBuffer sb = new StringBuffer(100);
		sb.append("***\n");
		sb.append("***  ").append(ProductInfo.getProductName(system));
		sb.append(" ").append(getVersionString()).append("\n");
		sb.append("***");
		return sb.toString();
	}
	
	protected static boolean isOfficialBuild()
	{
		return (! buildVersion.startsWith("$"));
	}
	
	public static String getVersionString()
	{
		return "Version " + getBuildVersion() + ", built " + getBuildTime();
	}	
	
	public static String getBuildVersion()
	{
		if (isOfficialBuild())
			return buildVersion;
		else
			return "<unknown>";
	}
	
	public static String getBuildTime()
	{
		return buildTime;
	}

}
