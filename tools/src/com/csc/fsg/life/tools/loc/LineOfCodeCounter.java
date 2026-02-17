

package com.csc.fsg.life.tools.loc;

import java.io.*;
import java.util.*;
import com.csc.fsg.life.common.util.NumberHelper;


public class LineOfCodeCounter
{
	public static void main(String argv[])
		throws IOException
	{
		LineOfCodeCounter loc = new LineOfCodeCounter(argv);
	}

	public LineOfCodeCounter(String argv[])
		throws IOException
	{
		// Iterate all of the arguements
		int fileCount = 0;
		Lines total = new Lines();
		for(int c = 0; c < argv.length; c++)
		{
			fileCount += processFile(argv[c], total);
		}

		printTotal(total);
		System.out.println(fileCount + " files counted.");
	}
	
	
	public int processFile(String f, Lines total)
		throws IOException
	{
		int count = 0;
		File nextF = new File(f);
		if (nextF.isDirectory())
		{
			String files[] = nextF.list(new CodeFilter());
			if (files.length == 0)
				return 0;

			// Sort the files by files first, then directories.
			// CAC:
			
			Lines dirTotal = new Lines();
			System.out.println("\nDirectory: " + nextF.getPath());
			System.out.println("================================================================================================");
			System.out.println("                                                                 Code  Comment    Blank    Total");
			for(int i = 0; i < files.length; i++)
			{
				count += processFile(nextF.getPath() +
									 File.separator + files[i], dirTotal);
			}
			total.addLines(dirTotal);
			printTotal(dirTotal);
			System.out.println("\n");
		}
		else
		{
			Lines lines = countLines(f);
			if (lines != null)
			{
				total.addLines(lines);
				String fileName = f;
				int lastSlash = fileName.lastIndexOf(File.separator);
				if (lastSlash >= 0)
					fileName = fileName.substring(lastSlash + 1);
				int size = 60;
				fileName = spaceFillRight(fileName, size);

				_printTotal(fileName + ": ", lines);
			}
			
			count = 1;
		}

		return count;
	}

	public void _printTotal(String str, Lines lines)
	{
		System.out.println(str +
						   spaceFillLeft("" + lines.code, 7) +
						   "  " +
						   spaceFillLeft("" + lines.comment, 7) +
						   "  " +
						   spaceFillLeft("" + lines.blank, 7) +
						   "  " +
						   spaceFillLeft("" + lines.total, 7));
	}
	
	public void printTotal(Lines l)
	{
		System.out.println("================================================================================================");
		String str =
			"Total.........................................................";
		_printTotal(str, l);
	}
	
	
	public String spaceFillLeft(String str, int size)
	{ return spaceFill(str, size, true); }
	public String spaceFillRight(String str, int size)
	{ return spaceFill(str, size, false); }
	public String spaceFill(String str, int size, boolean left)
	{
		if (str.length() > size)
			str =
				" ... " + str.substring(str.length() -
										(size - 5));
		else
		{
			int spaceCount = size - str.length();
			String extra = "";
			for(int i=0; i<spaceCount; i++) extra += " ";
			if (left)
				str = extra + str;
			else
				str = str + extra;
		}
		return str;
	}
	
	public Lines countLines(String f)
		throws IOException
	{
		Lines totals = new Lines();

		boolean javaCode = false;
		boolean cobolCode = false;

		// By default use Java commenting style
		boolean supportsBlockComments = true;
		String startComment = "/*";
		String endComment = "*/";
		String lineComment = "//";
		
		String fLC = f.toLowerCase();
		if (fLC.endsWith(".java"))
			javaCode = true;
		if (fLC.endsWith(".cbl"))
		{
			cobolCode = true;
			supportsBlockComments = false;
			lineComment = "*";
		}
		
		FileInputStream fin = new FileInputStream(f);
		LineNumberReader reader =
			new LineNumberReader(new InputStreamReader(fin));
		
		String line;
		boolean inComment = false;
		int lineNumber = 0;
		while((line = reader.readLine()) != null)
		{
			lineNumber++;
			
			totals.total ++;

			// if it is cobol code, remove the first six positions
			// (the line number)
			if (cobolCode)
			{
				// Check empty line first - some programs don't always
				// have a line number.
				if (line.trim().length() == 0)
				{
					totals.blank ++;
					continue;
				}

				// Check for lines less than length 6.
				// Assume the whole line is code at this point.
				if (line.length() < 6)
				{
					;
				}
				else
				{
					// There are two options for line numbers 0-6
					// or 73-80
					boolean lineNoFound = false;
					boolean lineNoAtStart = true;
					String lineNoStart = line.substring(0, 6);
					String lineNoEnd = "";
					//System.out.println("[" + lineNumber + ", " + line.length() + "]: " + line);
					//System.out.println("line no start: \"" + lineNoStart + "\"");
					if (line.length() > 72)
					{
						lineNoEnd = line.substring(72);
						//System.out.println("line no end: \"" + lineNoEnd + "\"");
					}
					
					// Figure out which one is the real line number.
					if (lineNoStart.trim().length() > 0)
					{
						try
						{
							Long.parseLong(lineNoStart);
							// It parsed ok, so we found it.
							lineNoAtStart = true;
							lineNoFound = true;
						}
						catch(NumberFormatException nfe)
						{
							;
						}
					}
					
					if (lineNoFound == false && (lineNoEnd.trim().length() > 0))
					{
						try
						{
							Long.parseLong(lineNoEnd);
							// It parsed ok, so we found it.
							lineNoAtStart = false;
							lineNoFound = true;
						}
						catch(NumberFormatException nfe)
						{
							;
						}
					}
					
					// If no line  number found then this is a bad line.
					if (lineNoFound == false)
					{
						// If spaces at start, then assume and that first six
						// are numbers.
						if ((lineNoStart.trim().length() == 0))
						{
							lineNoAtStart = true;
						}
						// Else just assume to use the whole line.
						else
						{
							lineNoAtStart = false;
						}
					}
					
					// get the line, less the line numbers.
					if (lineNoAtStart)
					{
						if (line.length() > 72)
							line = line.substring(6, 72);
						else
							line = line.substring(6);
					}
					else
					{
						if (line.length() > 72)
							line = line.substring(0, 72);
						else
							line = line.substring(0);
					}
				}
				
				//System.out.println("[" + lineNumber + "]: \"" + line + "\"");

				// Check for a single line comment.
				// Only count as a comment line if it takes the whole line.
				if (line.startsWith("*"))
				{
					//System.out.println("- comment line");
					totals.comment ++;
					continue;
				}
			}
			
			
			// First check for blank.
			line = line.trim();
			if (line.length() <= 0)
			{
				//System.out.println("- blank line");
				totals.blank ++;
				continue;
			}

			// Next check for a comment end if
			// we are in a comment.
			if (inComment)
			{
				totals.comment ++;
				
				// Check for the end of a comment
				if (line.indexOf(endComment) >= 0)
					inComment = false;
				continue;
			}

			// If a starting comment is in the line then ...
			if (supportsBlockComments && line.indexOf(startComment) >= 0)
			{
				totals.comment ++;

				// Ensure the block comment doesn't also end on this line.
				int idx = line.indexOf(startComment);
				String restLine = line.substring(idx);

				// Is there an end comment also on this line?
				if (line.indexOf(endComment) >= 0)
					inComment = false;
				else
					inComment = true;
				
				continue;
			}

			if (cobolCode == false)
			{
				if (line.startsWith(lineComment))
				{
					totals.comment ++;
					continue;
				}
			}
			
			
			// Finally check for code
			if (javaCode)
			{
				if ((line.indexOf(";") >= 0)       ||
					(line.indexOf("public") >= 0)  ||
					(line.indexOf("private") >= 0) ||
					(line.indexOf("protected") >= 0) ||
					(line.indexOf("{") >= 0)       ||
					(line.indexOf("}") >= 0))
				{
					totals.code ++;
				}
			}
			else if (cobolCode)
			{
				if (line.equalsIgnoreCase("EJECT") ||
					line.equalsIgnoreCase("SKIP1") ||
					line.equalsIgnoreCase("SKIP2") ||
					line.equalsIgnoreCase("SKIP3") )
				{
					//System.out.println("- print, comment line");
					totals.comment ++;
				}
				else
				{
					//System.out.println("- code line");
					totals.code++;
				}
			}
			else
			{
				totals.code++;
			}
		}

		return totals;
	}


	public static class CodeFilter
		implements FilenameFilter
	{
		public boolean accept(File dir,
							  String name)
		{
			File f = new File(dir, name);
			if (f.isDirectory())
			{
				if (name.equals("CVS"))
					return false;
				return true;
			}

			String nameLC = name.toLowerCase();
			if ( nameLC.endsWith(".java") ||
				 nameLC.endsWith(".xml")  ||
				 nameLC.endsWith(".js")   ||
				 nameLC.endsWith(".jsp")  ||
				 nameLC.endsWith(".jsf")  ||
				 nameLC.endsWith(".xhtml")  ||
				 nameLC.endsWith(".cbl") )
				return true;
			else
				return false;
		}
	}
	
	public static class Lines
	{
		public int total = 0;
		public int blank = 0;
		public int code = 0;
		public int comment = 0;
		
		public void addLines(Lines l)
		{
			total += l.total;
			blank += l.blank;
			code += l.code;
			comment += l.comment;
		}
	}
	
	
}
