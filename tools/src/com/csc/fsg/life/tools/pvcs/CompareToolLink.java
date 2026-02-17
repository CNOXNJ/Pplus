// /home/cvs/ota/otaElph/source/com/csc/fsg/life/tools/pvcs/Attic/CompareToolLink.java,v 1.1.2.1 2002/01/14 22:26:54 rscranton Exp
package com.csc.fsg.life.tools.pvcs;

/**
 * Spawn non-PVCS compare tool for currently selected PVCS file(s)
 *
 * USAGE
 *   In PVCS, select a file, a file revision, or 2 file revisions just
 *   as you would for the built-in compare tool.  Press the compare tool
 *   icon or select it from the tools menu.  Tool will be spawned.
 *
 * SETUP
 *   Setup for each PVCS project database, e.g. OTA, add a new tool...
 *      Name: Compare/Merge
 *      Command: cmd /c java -DTEMP="%TEMP%" -DCOMPARE_TOOL_EXE="%COMPARE_TOOL_EXE%" com.csc.fsg.life.tools.pvcs.CompareToolLink
 *      Parameters: j: v "__EventClientWorkfile__" __EventRevision__
 *
 *      Note that tool configs are shared by all users (only admins can change?)
 *      Also note the quotes around __EventClientWorkfile__ - required for filenames that contain spaces
 *
 *   Setup for each user:
 *      1) Env. variable CLASSPATH must include CompareToolLink.class  (& ...\tools\ToolBag.class)
 *      2) Env.variable TEMP should be set; defaults to c:\temp
 *      3) Add a new env.variable COMPARE_TOOL_EXE which points to the compare tool exe,
 *		e.g. for Araxis point to compare.exe.
 *		For Araxis, if you want it to maximize on startup, include " /max" at the end.
 *
 * TROUBLESHOOTING
 *
 *   Trace output goes to compare_tool_link.txt in the system TEMP folder or c:\temp by default
 *
 * SOLUTION
 *    1) prefix workfile name w/ archive drive ("J:")
 *    2) Change workfile extension, e.g. ".java" ==> ".vava"
 *    3) Use pvcs "get" to fetch 1st revision (all modes)
 *       Rename temp file to append revision number & move to scratch dir
 *    4) Use pvcs "get" to fetch 2nd revision (if 2 revisions given)
 *       Rename temp file to append revision number & move to scratch dir
 *    5) Spawn compare tool
 *    6) Clean up?  Only if tool is spawned w/ wait.
 *
 *   R.Scranton, 10/2001
 */

import java.io.*;

import com.csc.fsg.life.tools.ToolBag;

public class CompareToolLink
{
	public static void main( String args[] )
	{
		try {
			CompareToolLink link = new CompareToolLink(args);
			link.go();
		}
		catch (Exception e) {
			e.printStackTrace(System.out); //this override req'd to go to redirected stdout
		}
	}

	public CompareToolLink( String args[] ) throws Exception
	{
		// Temp dir and compare exe should be passed via -D option of java.exe
		tempDir = new File( System.getProperty("TEMP", "c:\\temp"));
		System.out.println("Tempdir is " + tempDir);

		// Redirect stdout to a file, since console is short-lived
		logFile = new File(tempDir,"compare_tool_link_log.txt");
		System.setOut( new PrintStream( new FileOutputStream( logFile)) );

		compareExe = System.getProperty("COMPARE_TOOL_EXE",
			"d:\\Program Files\\Araxis\\Araxis Merge 2001 Standard\\compare.exe");
		System.out.println("Compare tool exe is " + compareExe);

		for (int i=0; i<args.length; i++) {
			System.out.println("Arg" + i + ": " + args[i]);
		}

		switch(args.length) {
			case 5:
				rev2 = args[4];
			case 4:
				rev1 = args[3];
			case 3:
				workPath = args[2];
				archiveRule = args[1];
				archiveRoot = args[0];
				break;
			default:
				System.out.println("Usage: java -DTEMP=<tempdir> -DCOMPARE_TOOL_EXE=<path-to-compare.exe> ...");
				System.out.println("    CompareToolLink <archiveRoot> <archiveRule> <PVCS-workfile> [PVCS-revision#] [PVCS-revision#]");
		}

		// rev1 may contain a comma-separated list of revisions
		int x = rev1.indexOf(",");
		if (x>=0) {
			rev2 = rev1.substring(x+1);
			rev1 = rev1.substring(0,x);
		}

		compareToWork = true;
		if (rev1!=null && rev1.length()>0) {
			if (rev2!=null && rev2.length()>0) {
				compareToWork = false;
			}
		}
	}

	public void go() throws Exception
	{
		File f1 = getPvcsFile( workPath, rev1 );

		if (f1==null) {
			// Show logfile on failure to get first file
			System.out.println("\n*** FAILED ****  (see log above for hints)\r\n");
			System.out.close();
			//compare( compareExe, logFile, logFile);
			ToolBag.spawnProcess("notepad.exe " + logFile, false);
		}
		else {
			if (compareToWork)
				compare( compareExe, f1, new File(workPath));
			else
				compare( compareExe, f1, getPvcsFile( workPath, rev2 ));

			System.out.println("Done.");
		}
	}

	public static void compare(String compareApp, File file1, File file2)
		throws Exception
	{
		compareApp += quoteParam(file1.toString());
		compareApp += quoteParam(file2.toString());
		ToolBag.spawnProcess( compareApp, false);
	}

	protected File getPvcsFile( String workPath, String revision )
		throws Exception
	{
		String basecmd = "get ";
		if (rev1!=null && rev1.length()>0) {
			basecmd += "-r" + revision + " ";
		}
		String cmd = basecmd + quoteParam( "" + getArchiveFile( workPath, archiveRoot, archiveRule ) );
		ToolBag.spawnProcess(cmd, false);

		if ( ! getWorkfile().exists() ) {
			// PVCS uses "-arc" suffix for non-standard extensions
			System.out.println("Get failed, trying -arc extension");
			cmd = basecmd + quoteParam( "" + getArchiveFile( workPath, archiveRoot, "-arc") );
			ToolBag.spawnProcess(cmd,false);
		}

		if ( getWorkfile().exists() ) {
			// Get unique file name.
			File newFile = getWorkfile(revision);
			System.out.println("Rename " + getWorkfile() + " to " + newFile);
			boolean renameOK = getWorkfile().renameTo( newFile );
			if (!renameOK) {
				System.out.println("Rename failed, trying temp filename");
				newFile = File.createTempFile( getWorkfile().toString() + " ", " " + revision, tempDir);
				newFile.delete();
				renameOK = getWorkfile().renameTo( newFile );
				if (!renameOK) {
					System.out.println("2nd rename attempt failed, giving up.");
					return null;
				}
			}
			newFile.deleteOnExit(); // This delete is delayed enough to let Araxis start
			return newFile;
		}
		else {
			System.out.println("Get failed.");
			return null;
		}
	}

	private static String quoteParam(String s)
	{
		// Note prepended blank
		return " \"" + s + "\"";
	}

	protected static File getArchiveFile(String workPath, String archiveRoot, String archiveRule)
	{
		// If archiverule starts with "-", just append to filename.
		// Otherwise, replace 1st char in extension with rule.
		// TODO: implement full PVCS archive rules?? These can be
		// different for each project node in a worst case scenario.
		int extIndex = workPath.lastIndexOf(".");
		if (archiveRule.startsWith("-"))
			return new File(archiveRoot + stripDriveLetter(workPath) + archiveRule);
		else
			return new File(archiveRoot + stripDriveLetter(workPath.substring(0,extIndex+1)) +
				          archiveRule + workPath.substring(extIndex+2));
	}

	private static String stripDriveLetter(String s)
	{
		if (s.substring(1).startsWith(":"))
			return s.substring(2);
		else
			return s;
	}

	protected File getWorkfile()
	{
		// Return final component of name only
		File f = new File(workPath);
		return new File(f.getName());
	}

	protected File getWorkfile(String rev)
	{
		File f = new File(workPath);
		if (rev==null || rev.length()<1)
			return new File(tempDir, f.getName());
		else
			return new File(tempDir, f.getName() + " " + rev);
	}

	private String compareExe;
	private String archiveRoot;
	private String archiveRule;  // e.g. "-arc" or "v"
	private String workPath;
	private String rev1 = "";
	private String rev2 = "";
	private boolean compareToWork;
	private File tempDir;
	private File logFile;

}
