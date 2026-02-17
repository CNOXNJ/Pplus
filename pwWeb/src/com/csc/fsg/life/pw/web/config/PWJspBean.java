
package com.csc.fsg.life.pw.web.config;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;


public class PWJspBean {
	
	private static Log _log = PWServerLogManager.getLog(PWJspBean.class
			.getPackage().getName());
	
	private static String cache_archive = "pwClient.jar,pwCommon.jar," +
			"lifeCommon.jar,looks-2.2.1.jar,forms-1.2.1.jar,commons-logging-1.1.1.jar," +
			"jcalendar-1.3.2.jar,sunxacml-1.2.jar";
	
	private static String code = "com.csc.fsg.life.pw.client.ProductWizardApplet";
	
	private static String jreVer = "http://java.sun.com/update/1.5.0/jinstall-1_5_0_03-windows-i586.cab#Version=1,5,0,0";
	
	public static String printTagInfo(User pwUser,String contextPath, StringBuffer sb){
				
		String system = pwUser.getProductSelected();
		ProductObject productObj = ProductManager.getInstance().getProduct(system);
		String colorTheme = productObj.getColorTheme(); 
		String productName = productObj.getName();
		String productVersion = productObj.getVersion();
		String maxFund = productObj.getMaxFund(); 
		String maxFundDigit = productObj.getMaxFundDigits(); 
		String defaultFund = productObj.getDefaultFund(); 
		
		sb.append( "\n<object name=\"wizard\" classid=\"clsid:8AD9C840-044E-11D1-B3E9-00805F499D93\"\n" );
		sb.append( " width=\"100%\" height=\"100%\"\n" );
		sb.append( " codebase=\"" ).append(jreVer).append( "\"\n" );
				
		sb.append( "<param name=\"user\" value=\"" ).append( pwUser.getUserId().toUpperCase() ).append( "\">\n" );
		sb.append( "<param name=\"context-path\" value=\"" ).append( contextPath).append( "\">\n" );
		sb.append( "<param name=\"colorTheme\" value=\"" ).append( colorTheme ).append( "\">\n" );
		sb.append( "<param name=\"system\" value=\"" ).append( system ).append( "\">\n" );
		sb.append( "<param name=\"maxFund\" value=\"" ).append( maxFund ).append( "\">\n" );
		sb.append( "<param name=\"maxFundDigit\" value=\"" ).append( maxFundDigit ).append( "\">\n" );
		sb.append( "<param name=\"defaultFund\" value=\"" ).append( defaultFund ).append( "\">\n" );
		sb.append( "<param name=\"productName\" value=\"" ).append( productName ).append( "\">\n" );
		sb.append( "<param name=\"productVersion\" value=\"" ).append( productVersion ).append( "\">\n" );
		sb.append( "<param name=\"gZip\" value=\"" ).append( PWConfigBean.getInstance().getUseGzip() ).append( "\">\n" );
		
		sb.append( "<param name=\"java_code\" value=\"" ).append(code).append( "\">\n" );
		sb.append( "<param name=\"java_codebase\" value=\".\">\n");
		sb.append( "<param name=\"log.comm.trace\" value=\"false\">\n");
		sb.append( "<param name=\"log.errors\" value=\"true\">\n");
		sb.append( "<param name=\"assertions\" value=\"true\">\n");
		sb.append( "<param name=\"log.applet.trace\" value=\"false\">\n");
		sb.append( "<param name=\"log.table.trace\" value=\"false\">\n");
		sb.append( "<param name=\"type\" value=\"application/x-java-applet;version=1.4\">\n");
		sb.append( "<param name=\"scriptable\" value=\"true\">\n");
		sb.append( "<param name=\"mayscript\" value=\"false\">\n");
		sb.append( "<param name=\"cache_option\" value=\"Plugin\">\n");
		sb.append( "<param name=\"cache_archive\" value=\"" ).append(cache_archive).append( "\">\n" );

		sb.append( "<embed name=\"wizard\" type=\"application/x-java-applet;version=1.4\" \ncode=\"").append(code).append(".class\"\n" );
		sb.append( " width=\"100%\" height=\"100%\"\n" );
		sb.append( " cache_option=\"Plugin\" cache_archive=\"").append(cache_archive)
				.append("\"\n pluginspage=\"http://java.sun.com/products/plugin/1.4/plugin-install.html\" \n" );
		sb.append( " user=\"").append( pwUser.getUserId().toUpperCase() ).append( "\"\n" );
		sb.append( " context-path=\"").append( contextPath ).append( "\"\n" );
		sb.append( " colorTheme=\"").append( colorTheme ).append( "\"\n" );
		sb.append( " system=\"").append( system ).append( "\"\n" );
		sb.append( " maxFund=\"").append( maxFund ).append( "\"\n" );
		sb.append( " maxFundDigit=\"").append( maxFundDigit ).append( "\"\n" );
		sb.append( " defaultFund=\"").append( defaultFund ).append( "\"\n" );
		sb.append( " productName=\"").append( productName ).append( "\"\n" );
		sb.append( " productVersion=\"").append( productVersion ).append( "\"\n" );
		sb.append( "</embed>\n" );
		
		sb.append( "</object>\n" );
		_log.debug(sb.toString());
		return productName;

	}
	
}
