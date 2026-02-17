package com.csc.fsg.life.tools.xmlspyhook2;

import org.w3c.dom.*;
import org.xml.sax.*;
import java.util.*;
import java.io.*;
import java.net.URL;
import java.net.URLConnection;
import javax.xml.parsers.*;

public class AllowableValuesManager
{

	//static private String m_host = "localhost:8080";
	static private String m_host = "localhost:8080";
	static private String m_contextRoot = "wmaxgen";


	static public void setHost(String host)
	{
		m_host = host;
	}

	static public void setContextRoot(String contextRoot)
	{
		m_contextRoot = contextRoot;
	}

	/**
	   Gets the allowable values for the specified field reference.  The
	   reference is obtained from the attribute 'ref' on the node parameter.
	   The allowable values are returned in an XML fragment with the following format:

	   <pre>
	   <values>
	     <v core="X" default="true">X - Display</v>
	   </values>
	   </pre>

	   Where v will repeat for each value.  The core attribute will hold the core value,
	   the default attribute will be present if this is the default value, and the content
	   of the v element will be the display value.
	**/
	static public Node getAllowableValues(Node inNode) 
	{
		Element node = (Element)inNode;
		String ref = node.getAttribute("ref");
		return getRef(ref);
	}

	static public Node getRef(String ref)
	{
		try
		{
			// Get a connection to the Generator server for the
			// Allowable Values Servlet.
			String location = "http://" + m_host + "/" + m_contextRoot + "/AllowableValuesServlet";
			URL testServlet = new URL( location );
			URLConnection servletConnection = testServlet.openConnection();
			
			// inform the connection that we will send output and accept input
			servletConnection.setDoInput(true);
			servletConnection.setDoOutput(true);
			
			// Don't use a cached version of URL connection.
			servletConnection.setUseCaches(false);
			servletConnection.setDefaultUseCaches(false);

			// Send the allowable values ref to the server.
			OutputStream out = servletConnection.getOutputStream();
			out.write(ref.getBytes());
			out.flush();
			out.close();
			
			// Get the allowable vlaues response.
			InputStream in = servletConnection.getInputStream();
			StringBuffer sb = new StringBuffer();
			byte[] buf = new byte[512];
			int read;
			while ((read = in.read(buf)) >= 0) {
				String s = new String(buf, 0, read);
				sb.append(s);
			}
			in.close();

			// Build a document fragment and return it.
			InputSource valueSource = new InputSource(new StringReader(sb.toString()));
			DocumentBuilderFactory factory =
				DocumentBuilderFactory.newInstance();
			DocumentBuilder builder =
				factory.newDocumentBuilder();
			Document doc = builder.parse(valueSource);
			Node root = doc.getDocumentElement();
			return root;
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return null;
		}
	}


	public static void main(String[] args)
	{
		System.out.println("Refernce: '" + args[0] + "'");
		Node root = getRef(args[0]);
		System.out.println(root.getNodeName());
	}
}
