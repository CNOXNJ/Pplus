package com.csc.fsg.life.security.authentication;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;

import java.security.Principal;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;

import javax.security.auth.Subject;
import javax.security.auth.login.LoginContext;
import javax.security.auth.login.AppConfigurationEntry.LoginModuleControlFlag;

/* Modifications: V-E323 */
/**
   Test program to test access to LDAP via this security pacakge.
**/
public class AuthenticationTest
{
	/** Reader wrapping stdin. **/
	private static BufferedReader in;

	/**
	   Main entry point for test login access via JAAS.
	   @param args The arguements to this program.
	   @exception IOException if there is an I/O problem.
	   @exception GeneralSecurityException if there is a LDAP access problem.
	**/
	public static void main(String[] args)
		throws IOException, GeneralSecurityException
	{
		in = new BufferedReader( new InputStreamReader( System.in ) );

		System.out.println("");
		System.out.println("");		
		String userId = getInputString("User");
		String password = readPassword("Password");
		String application = getInputString("Application");

		System.out.println("");
		System.out.println("Testing login with:");
		System.out.println("userId: " + userId);
		System.out.println("application: " + application);
		System.out.println("");		

		System.out.println("Initializing JAAS Security Manager ...");
		JaasSecurityManager jaasSecurityManager = 
			JaasSecurityManager.getInstance();

		System.out.println("Attempting JAAS login ...");
		LoginContext context = jaasSecurityManager.login(userId, password, application);

		// subjects userid and the groups
		Iterator itt = context.getSubject().getPrincipals().iterator();
		while (itt.hasNext()) 
		{
			Principal principal = (Principal) itt.next();
			logPrincipal(principal);
		}
	}

	/**
	   Displays principal information from LDAP.
	**/
	private static void logPrincipal(Principal principal)
	{
		System.out.println("Principal: " + principal.getName() + 
						   " (" + principal.getClass().getName() + ")");
	}


	/**
	   Prompts the user for innput and returns the entered string.  Just 
	   a convenience method for getInputString(String, String).
	   @param prompt The prompt for the user.
	   @return the input string.
	   @exception IOException if there is an I/O problem.
	**/
	private static String getInputString(String prompt) 
		throws IOException
	{
		return getInputString(prompt, null);
	}

	/**
	   Prompts the user for innput and returns the entered string.
	   @param prompt The prompt for the user.
	   @param default The default answer if the user wants to just hit return.
	   @return the input string.
	   @exception IOException if there is an I/O problem.
	**/
	private static String getInputString(String prompt, String def) 
		throws IOException
	{
		// Build the prompt with a default.
		String userPrompt = prompt;
		boolean hasDefault = false;
		if ((def != null) && (def.length() > 0))
			hasDefault = true;
		if (hasDefault)
			userPrompt += (" (" + def + "): ");
		else
			userPrompt += ": ";

		// Display the prompt.
		System.out.print( userPrompt );

		// Get the user response
		String answer = in.readLine();

		// Return either the answer or the default depending upon their entry.
		if (answer == null)
			return def;
		answer = answer.trim();
		if ((answer.length() == 0) && hasDefault)
			return def;
		else
			return answer;
	}

	/**
	   Method that mask's the input when reading a password.
	   In JDK 1.6 this can go away as there will be core support for this.
	   @param prompt The prompt to display to the user
	   @return The password as entered by the user
	**/
	public static String readPassword(String prompt) 
		throws IOException
	{
		EraserThread et = new EraserThread(prompt + ": ");
		Thread mask = new Thread(et);
		mask.start();

		String password = "";
		try
		{
			password = in.readLine();
		}
		finally
		{
			// stop masking
			et.stopMasking();
		}

		// return the password entered by the user
		return password;
	}

	/**
	   Private class that handles masking a password.  in JDK1.6 this can go 
	   away.
	**/
	private static class EraserThread 
		implements Runnable 
	{
		private boolean stop;
 
		/**
		 *@param The prompt displayed to the user
		 */
		public EraserThread(String prompt) {
			System.out.print(prompt);
		}
		
		/**
		 * Begin masking...display asterisks (*)
		 */
		public void run () 
		{
			stop = true;
			while (stop) 
			{
				System.out.print("\010*");
				try 
				{
					Thread.currentThread().sleep(1);
				} 
				catch(InterruptedException ie) 
				{
					ie.printStackTrace();
				}
			}
		}
		
		/**
		 * Instruct the thread to stop masking
		 */
		public void stopMasking() {
			this.stop = false;
		}
	}

}
