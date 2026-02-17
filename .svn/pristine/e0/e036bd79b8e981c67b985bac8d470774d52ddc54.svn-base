// $Header
package com.csc.fsg.life.tools;

/**
 * tools to support other tools
 *   R.Scranton, 9/2001
 */

import java.io.*;
import java.lang.Process;


public class ToolBag
{
	public static void main(String args[])
	{
		try {
			ToolBag.spawnProcess("cmd /c d:\\ota\\admin\\web\\setup\\buildgenerated", false);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static int spawnProcess( String command, boolean useBufferedStream ) throws Exception
	{
		System.out.println("Command: " + command);
		Process proc = Runtime.getRuntime().exec(command);
		new Thread( new ProcessReader( proc.getErrorStream(), System.err, useBufferedStream ) ).start();
		new Thread( new ProcessReader( proc.getInputStream(), System.out, useBufferedStream ) ).start();
		return proc.waitFor();
	}

}

class ProcessReader implements Runnable
{
	InputStream  in;
	OutputStream out;

	public ProcessReader(InputStream inStream, OutputStream outStream, boolean doBuffer )
	{
		if (doBuffer) {
			in  = new BufferedInputStream (inStream);
			out = new BufferedOutputStream(outStream);
		}
		else {
			in  = inStream;
			out = outStream;
		}
	}

	public void run()
	{
		// Read stdin and write to stdout until EOF.
		try {
			byte[] buffer = new byte[256];
			int nread;
			while ( ( nread = in.read(buffer,0,buffer.length)) > 0 )
			{
				out.write( buffer, 0, nread );
			}
			in.close();
			out.flush();
			out = null; // might be stdout/stderr
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}
