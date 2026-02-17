
package com.csc.fsg.life.tools.xgen2.common;

import java.io.*;
import java.util.*;


/**
 **/
public class CommandLineParser
{

	/**
	   A small class used to get an int value back via a
	   parameter insted of as a return value.
	**/
	public static final class MutableInt
	{
		public int m_value = 0;
	}


	/**
	 **/
	public static class CommandLineOption
	{
		public String m_option;
	}


	/**
	 **/
	public static class CommandLineOptionValuePair
		extends CommandLineOption
	{
		public String m_value;
	}


	/**
	 **/
	public static class CommandLineOptionValueList
		extends CommandLineOption
	{
		public Vector<String> m_set = new Vector<String>();
	}


	/**
	 **/
	public static interface CommandLineParserOptionReceiver
	{
		public boolean optionFound(CommandLineOption option);
		public boolean valueOptionFound(CommandLineOptionValuePair option);
		public boolean listOptionFound(CommandLineOptionValueList option);
	}



	/**
	 **/
	public void setCommandLineParserOptionReceiver(
												   CommandLineParserOptionReceiver receiver)
	{
		m_receiver = receiver;
	}


	/**
	   Call this to parse the command line options.
	**/
	public boolean parse(String argv[])
	{
		MutableInt argumentNumber = new MutableInt();

		while(argumentNumber.m_value < argv.length)
		{
			// It must start with either a "-" or a "/"
			String nextOption = argv[argumentNumber.m_value];
			if ( ! _isOptionArgument(nextOption) )
				return false;

			// Now normalize this option.
			nextOption = _normalizeOptionArgument(nextOption);

			///////////////////////////////////////////////////////////////
			// Determine which type of option it is.
			///////////////////////////////////////////////////////////////

			// If this is the last argument then it must be a solo-option.
			if (argumentNumber.m_value == (argv.length-1))
			{
				// Solo option.
				if (_createSoloOption(nextOption,
									  argumentNumber) == false)
					return false;
			}

			// If this is the second to last argument then it must
			// either be a solo-option or an option/value option.
			else if (argumentNumber.m_value == (argv.length - 2))
			{

				// If the next argument is an option then this one
				// must be a solo argument
				if ( _isOptionArgument(argv[argumentNumber.m_value+1]) )
				{
					// Solo option.
					if (_createSoloOption(nextOption,
										  argumentNumber) == false)
						return false;
				}

				else
				{
					// Option/Value option.
					if (_createOptionValuePairOption(
													 nextOption,
													 argv[argumentNumber.m_value+1],
													 argumentNumber) == false)
						return false;
				}
			}

			else
			{
				// If the next argument is an option then this one
				// must be a solo argument.
				if ( _isOptionArgument(argv[argumentNumber.m_value+1]) )
				{
					// Solo option.
					if (_createSoloOption(nextOption,
										  argumentNumber) == false)
						return false;
				}

				// Else, if the second following argument is an option
				// then this is a Option/Value pair otherwise it is an
				// Option/List option.
				else if ( _isOptionArgument(argv[argumentNumber.m_value+2]) )
				{
					// Option/Value option.
					if (_createOptionValuePairOption(
													 nextOption,
													 argv[argumentNumber.m_value+1],
													 argumentNumber) == false)
						return false;
				}

				else
				{
					// Option/List option.
					if (_createOptionValueListOption(
													 nextOption,
													 argv,
													 argumentNumber) == false)
						return false;
				}
			}
		}

		return true;
	}


	/**
	   This method creates an option object.  An option option looks
	   like:
	   <pre>
	   -option -next_option ...
	   </pre>

	   Then it lets the receiver (if available) know about this option.

	   @param option The option.
	   @param argumentNumber: The current argument number (This is the one
	   that conatins the option).

	   @return true on success, false on failure (failure comes from the
	   receiver).
	**/
	private boolean _createSoloOption(String     option,
									  MutableInt argumentNumber)
	{
		CommandLineOption optionObj = null;

		// Create the new object and set its option field.
		optionObj = new CommandLineOption();
		optionObj.m_option = option;

		// Up the argument number b/c we have used one.
		argumentNumber.m_value++;

		// Now call the reciever's (if there is one) appropriate method.
		if (m_receiver != null)
		{
			if (m_receiver.optionFound(optionObj) == false)
				return false;
		}

		return true;
	}


	/**
	   This method creates an option/value pair option object.  An
	   option/value pair option looks like:
	   <pre>
	   -option value -next_option ...
	   </pre>

	   Then it lets the receiver (if available) know about this option.

	   @param option The option.
	   @param value  The value.
	   @param argumentNumber: The current argument number (This is the one
	   that conatins the option).

	   @param return TRUE on success, FALSE on failure (failure comes from the
	   receiver).
	**/
	private boolean _createOptionValuePairOption(String     option,
												 String     value,
												 MutableInt argumentNumber)
	{
		CommandLineOptionValuePair optionObj = null;

		// Create the new object and set its option field.
		optionObj = new CommandLineOptionValuePair();
		optionObj.m_option = option;

		// Up the argument number b/c we have used one.
		argumentNumber.m_value++;

		// Set the option's value.
		optionObj.m_value = value;

		// Up the argument number b/c we have used one.
		argumentNumber.m_value++;

		// If this is the special "-load" option then parse all
		// arguements in the specified file.
		if (option.equalsIgnoreCase("-load"))
		{
			// Read the file and turn it into a String[]
			ArrayList<String> tokens = new ArrayList<String>();
			try
			{
				FileInputStream fin = new FileInputStream(value);
				LineNumberReader reader =
					new LineNumberReader(new InputStreamReader(fin));

				String line;
				while((line = reader.readLine()) != null)
				{
					// If the whole line is quoted then just use that
					// as the token
					line = line.trim();
					if (line.startsWith("\"") && line.endsWith("\""))
					{
						tokens.add(line.substring(1, line.length()-1));
						continue;
					}

					// Else continue and tokenize the line.
					StringTokenizer tok = new StringTokenizer(line);
					while(tok.hasMoreTokens())
					{
						String nextTok = tok.nextToken();
						tokens.add(nextTok);
					}
				}
			}
			catch(IOException ioe)
			{
				System.out.println("Failure reading loaded file of options.");
				System.out.println(" \"" + ioe.getMessage() + "\"");
				return false;
			}

			if (tokens != null)
			{
				String loadedArgs[] = new String[tokens.size()];
				int count = 0;
				for(Iterator<String> i = tokens.iterator(); i.hasNext();)
				{
					Object n = i.next();
					loadedArgs[count++] = (String)n;
				}
				if (parse(loadedArgs) == false)
					return false;
			}
		}

		// Now call the reciever's (if there is one) appropriate method.
		else if (m_receiver != null)
		{
			if (m_receiver.
				valueOptionFound(optionObj) == false)
				return false;
		}

		return true;
	}


	/**
	   Creates an option/value list option object from the current point
	   in the command line.   An option/value list option looks like:
	   <pre>
	   -option value1 value2 value3 ...  -next_option ...
	   </pre>

	   It is terminated by the next option.  Then it lets the receiver
	   (if available) know about this option.


	   @param option The option.
	   @param argv The command line arguments.
	   @param argumentNumber The current argument number (This is the one
	   that conatins the option).

	   @param Return TRUE on success, FALSE on failure (failure comes from the
	   receiver).
	**/
	private boolean _createOptionValueListOption(String     option,
												 String     argv[],
												 MutableInt argumentNumber)
	{
		CommandLineOptionValueList optionObj = null;

		// Create the new object and set its option field.
		optionObj = new CommandLineOptionValueList();
		optionObj.m_option = option;

		// Up the argument number b/c we have used one.
		argumentNumber.m_value++;

		while( argumentNumber.m_value < argv.length)
		{
			// If the next argument is an option then we are done.
			if ( _isOptionArgument(argv[argumentNumber.m_value]) )
				break;

			// Create the next value.
			String newValue = new String(argv[argumentNumber.m_value]);

			// Add it to the set.
			optionObj.m_set.add(newValue);

			// Up the argument count.
			argumentNumber.m_value++;
		}


		// Now call the reciever's (if there is one) appropriate method.
		if (m_receiver != null)
		{
			if (m_receiver.
				listOptionFound(optionObj) == false)
				return false;
		}

		return true;
	}


	/**
	   Determins if this is an option.  It must start with a '-' (and
	   also allowed is a '/' on Windows) to be an optoin.
	   @param option The string to check to see if it is an option.
	   @return true if it is an option, false if not.
	**/
	private boolean _isOptionArgument(String option)
	{
		char firstChar = option.charAt(0);

		String osName = System.getProperty ("os.name");
		boolean windows = false;
		if (osName.startsWith("Windows"))
			windows = true;

		if ((firstChar != '-') &&
			((windows == false) || (firstChar != '/')))
			return false;
		else
			return true;
	}

	/**
	   This routine makes sure that the option begins witha '-' instaed
	   of a '/' so that we can just compare to a '-' the rest of the
	   program.
	   @param option The option to normalize.
	   @return The normalized option.
	**/
	private String _normalizeOptionArgument(String option)
	{
		if ( _isOptionArgument(option) )
			return "-" + option.substring(1);

		throw new IllegalArgumentException("Must pass a valid option.  Valid options begin with a '-' (or optionally a '/' on Win32).");
	}



	private CommandLineParserOptionReceiver m_receiver;

}


