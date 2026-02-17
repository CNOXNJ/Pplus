package com.csc.fsg.life.tools.xml;

import java.io.*;

/**
 *  Utility to build an XML file from a CSV
 *
 * @author     Geoffrey Longo
 */
public class CsvToXmlTool {

    protected String[] headers;
    
	public CsvToXmlTool(String argv[])
	{
		// verify parameters
		if (argv.length != 2) {
			usage();
			return;
		}

		BufferedReader in = null;
		BufferedWriter out = null;

		try {
			in = new BufferedReader(new FileReader(argv[0]));
			out = new BufferedWriter(new FileWriter(argv[1]));

			// create a string buffer to hold generated xml
			StringBuffer sb = new StringBuffer();
			sb.append("<root>\n");

			String s = null;
			int i = 0;

			// read line by line
			while ((s = in.readLine()) != null) {
				if (i == 0)
                    parseHeader(s);
				else
                    parseLine(s, sb);
                i++;
			}

			// close xml
			sb.append("</root>");
            
            out.write(sb.toString());
			out.flush();
			out.close();

			System.out.println("Finished Successfully: Processed " + i + " Lines");
		} catch (IOException ex) {
			ex.printStackTrace();
		}
	}

	private void parseHeader(String s)
    {
	    headers = s.split(",");
    }

    private void parseLine(String s, StringBuffer sb)
    {
        String[] data = s.split(",");
        sb.append("  <data");
        for (int i = 0; i < data.length; i++) {
            sb.append(" " + buildAttributeName(headers[i]) + "=\"" + data[i] + "\"");
        }
        sb.append("/>\n");
    }

    private String buildAttributeName(String name)
    {
        StringBuffer result = new StringBuffer();

        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            if (Character.isJavaIdentifierPart(c))
                result.append(c);
        }
        
        return result.toString().toLowerCase();
    }
    
    /**
	 *  Display usage information
	 */
	public void usage()
	{
		System.out.println("Usage: java CsvToXmlTool <input file> <output file>");
	}

	/**
	 * @param  argv  CSV Input file, XML Output file
	 */
	public static void main(String argv[])
	{
		CsvToXmlTool tool = new CsvToXmlTool(argv);
	}
}