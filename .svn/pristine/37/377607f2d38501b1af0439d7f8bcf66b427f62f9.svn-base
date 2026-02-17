package com.csc.fsg.life.tools.copybook.utility;

public class TemplateUtility
{
    public static String capitalizeFirstChar(String s)
    {
        StringBuffer sb = new StringBuffer(s);
        if (sb.length() > 0) {
            sb.setCharAt(0, Character.toUpperCase(sb.charAt(0)) );
        }
        return sb.toString();
    }
    
    public static String lowerCaseFirstChar(String s)
    {
        StringBuffer sb = new StringBuffer(s);
        if (sb.length() > 0) {
            sb.setCharAt(0, Character.toLowerCase(sb.charAt(0)) );
        }
        return sb.toString();
    }
    
    public static String appendString(String val, String appendString)
    {
        return val + appendString;
    }
    
    public static String getDataType(String type)
    {
    	if (type.equalsIgnoreCase("date"))
    		return "date";
    	else if (type.equalsIgnoreCase("Double"))
    		return "real.number";
    	else if (type.equalsIgnoreCase("Long"))
    		return "number";
    	else if (type.equalsIgnoreCase("boolean"))
    		return "text";
    	else
    		return "text";
    }
    
    public static String getControlType(String type)
    {
    	if (type.equalsIgnoreCase("date"))
    		return "date";
    	else if (type.equalsIgnoreCase("boolean"))
    		return "checkbox";
    	else
    		return "text";
    }
    
    public static String getJustification(String type)
    {
    	return "right";
    }
    
    public static String getFieldLabel(String name)
    {
    	StringBuffer result = new StringBuffer();
    	
    	// make first letter upper case
    	char c = name.charAt(0);
    	result.append(Character.toUpperCase(c));
    	
    	// add spaces where necessary
    	for (int i = 1; i < name.length(); i++) {
    		c = name.charAt(i);
    		
    		if (Character.isUpperCase(c) && i != 0)
    			result.append(" ");
    		
    		result.append(c);
    	}
    	
    	return result.toString();
    }
}
