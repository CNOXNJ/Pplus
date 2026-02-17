package com.csc.fsg.life.xg.serverutils;

import java.io.*;
import java.util.zip.*;


public final class Serialize{
	
	private Serialize() {
		super();
	}
	
	public static void write(String filePath,Object obj) throws Exception{
		write(new File(filePath),obj);
	}

	public static void write(File file,Object obj)
		throws Exception
	{
		write(file, obj, false);
	}
	
	public static void write(File file,Object obj, boolean zip)
		throws Exception
	{
		ObjectOutputStream s = null;
		try
		{			
			FileOutputStream out = new FileOutputStream(file);
			OutputStream buffer;
			if (zip)
				buffer = new GZIPOutputStream(out);
			else
				buffer = new BufferedOutputStream(out);
			s = new ObjectOutputStream(buffer);
			s.writeObject(obj);
			s.flush();
		}
		finally
		{
			FileUtil.safeClose(s);		
		}		
	}
	
	public static Object read(String filePath) throws Exception{
		return read( new File(filePath));
	}

	public static Object read(File file) throws Exception{
		ObjectInputStream s = null;
		Object obj = null;
		try {
			FileInputStream in = new FileInputStream(file);
			InputStream buffer = new BufferedInputStream( in ,64000);
			s = new ObjectInputStream(buffer);
			obj = s.readObject();			
		}
		finally {
			FileUtil.safeClose(s);
		}
		return obj;
	}

//	public static String buildFilePath(String expressionClassName) throws Exception {
//		String ser = new String(".ser");
//		String directory = EnvironmentInitializer.getObjectsDir();
//		return directory+"\\"+expressionClassName+ser;
//	}

}
