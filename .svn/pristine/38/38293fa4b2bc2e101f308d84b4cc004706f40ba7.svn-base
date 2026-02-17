package com.csc.fsg.life.tools.xmlspyhook2;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.csc.fsg.life.common.util.TagHelper;
import com.csc.fsg.life.tools.xgen2.model.AllowableValueSpec;
import com.csc.fsg.life.tools.xgen2.model.AllowableValuesSpec;


public class AllowableValuesServlet
	extends HttpServlet
{

	public void doPost(HttpServletRequest request,HttpServletResponse response)
	{
		OutputStream out = null;

		try
		{
			InputStream in = request.getInputStream();
			
			// Get reference name, assumes not larger than 512.
			byte inBuf[] = new byte[512];
			in.read(inBuf);
			String ref = new String(inBuf);
			ref = ref.trim();
			System.out.println("AllowableValuesServlet Received Ref: '" + ref + "'");

			// Get response stream.
			out = response.getOutputStream();
			
			// Fetch allowable values.
			AllowableValuesSpec av = new AllowableValuesSpec();
			av.setRef(ref);
            av.buildAVList();
            List<AllowableValueSpec> avsList = av.getAllowableValues();
			
			// Write result to response.
			StringBuffer buf = new StringBuffer();
			buf.append("<values>");
			for(Iterator<AllowableValueSpec> itt = avsList.iterator(); itt.hasNext();)
			{
				AllowableValueSpec avs =
					itt.next();
				buf.append("<v core=\"" + avs.getCore() + "\" ");
				if (avs.isDefault())
					buf.append("default=\"true\" ");
				buf.append(">");
				buf.append(TagHelper.normalize(avs.getDisplay()));
				buf.append("</v>");
			}
			buf.append("</values>");

			//System.out.println("AllowableValuesServlet Values: " + buf);
			out.write(buf.toString().getBytes());
		}
		catch(Exception e)
		{
			e.printStackTrace();
			if (out != null)
			{
				String msg = "AllowableValuesServlet Error: " + e.getMessage();
				try 
				{
				    out.write(msg.getBytes());
				} 
				catch(IOException ioe)
				{
					ioe.printStackTrace();
				}
			}
		}
		finally
		{
			try
			{
				if (out != null)
				{
					out.flush();
					out.close();
				}
			}
			catch(IOException io)
			{
			    System.out.println("error in closing stream" + io.getMessage());
			}
		}
		
	}

}
