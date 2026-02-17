package com.csc.fsg.life.webapp.util;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import java.util.Map;

import javax.faces.context.FacesContext;

import org.apache.myfaces.shared_tomahawk.util.ExceptionUtils;

/**
 * Helper class for use on system wide error page.
 */
public class ErrorDisplay
{	
	private Throwable exception = null;
	
	public ErrorDisplay()
	{
		exception = getException();
	}
	
    /**
     * Get the error message for display.
     * 
     * @return error message to display
     */
    public String getInfoMessage()
    {
        String infoMessage = "An unexpected processing error has occurred.  ";
        List exceptions = ExceptionUtils.getExceptions(exception);
        String message = ExceptionUtils.getExceptionMessage(exceptions);
        if (message != null && (message.startsWith("X385") || message.indexOf("Connection refused") >= 0))
            infoMessage += "Could not establish connection with the backend or database.";
        else
            infoMessage += "Please contact technical support.";
        return infoMessage;
    }

    /**
     * Get the stack trace of the error to display.
     * 
     * @return stack trace of error
     */
    public String getStackTrace()
    {              
        StringWriter writer = new StringWriter();
        PrintWriter pw = new PrintWriter(writer);
        fillStackTrace(exception, pw);

        return writer.toString();
    }

    /**
     * Write the stack trace of the root exception to the given
     * PrintWriter.
     * 
     * @param ex    Exception
     * @param pw    PrintWriter used to write the trace to.
     */
    private void fillStackTrace(Throwable ex, PrintWriter pw)
    {
        if (ex == null)
            return;

        List exceptions = ExceptionUtils.getExceptions(ex);
        Throwable throwable = (Throwable) exceptions.get(exceptions.size() - 1);

        throwable.printStackTrace(pw);
    }
    
    /**
     * Get the exception from the request map.
     */
    private Throwable getException()
    {
        FacesContext context = FacesContext.getCurrentInstance();
        Map requestMap = context.getExternalContext().getRequestMap();
        Throwable ex = (Throwable) requestMap.get("javax.servlet.error.exception");
        
        return ex;
    }
}