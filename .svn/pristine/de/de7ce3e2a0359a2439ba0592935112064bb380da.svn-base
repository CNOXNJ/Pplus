package com.csc.fsg.life.tools.xmlspyhook2;

import org.w3c.dom.*;
import java.util.*;
import java.io.*;


public class ErrorCodeManager
{
	private static ResourceBundle errorMsgs = null;
	private static boolean firstTry = true;
	
	
	static public void loadErrors()
	{
		if ((errorMsgs == null) && firstTry)
		{
			firstTry = false;
			errorMsgs =
				ResourceBundle.getBundle("com.csc.fsg.life.tools.xmlspyhook2.ErrorMessages");
		}
	}
	
	static public String getMessage(Node inNode) 
	{
		loadErrors();
		
		Element node = (Element)inNode;
		String code = node.getAttribute("id");
		code = code.toUpperCase();

		// Check for codes of the form: 'W/R045'
		String code2 = null;
		int idx = code.indexOf("/");
		if (idx > 0)
		{
			String num = code.substring(idx + 2);
			code2 = code.substring(idx + 1);
			code = code.substring(0, idx) + num;
		}
		
		// Lookup the message.
		if (errorMsgs == null)
			return "";
		String msg = null;
		try
		{
			msg = errorMsgs.getString(code);
		}
		catch(MissingResourceException mre)
		{
			; // Fall throught to try code 2.
		}

		// If not found, then try code2 if applicable
		if ((msg == null) && (code2 != null))
		{
			try
			{
				msg = errorMsgs.getString(code2);
			}
			catch(MissingResourceException mre)
			{
				; // Ignore and use blank as the msg
			}
		}

		// If not found still, then use a blank.
		if (msg == null)
			return "";

		return msg;
	}
	
}
