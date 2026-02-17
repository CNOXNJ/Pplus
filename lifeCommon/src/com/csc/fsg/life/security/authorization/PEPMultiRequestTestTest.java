package com.csc.fsg.life.security.authorization;
import java.util.TimerTask;

import com.sun.xacml.Indenter;
import com.sun.xacml.ctx.ResponseCtx;


/** 
 * Test class for mutiple request to PEP. 
 */
public class PEPMultiRequestTestTest extends TimerTask {
	
	
	private String args[] = new String[5];

	/**
	 * Default Constructor to test multiple file request for PEP
	 * @param args filenames
	 */
	public PEPMultiRequestTestTest(String args[]) {
		this.args = args;
		// this.timeStamp = file.lastModified();
	}

	public final void run(){
        BasePDPConfiguration config = SpringPdpConfigFactory.get("com\\csc\\fsg\\life\\security\\authorization\\PdpConfiguration.xml");
		BasePDP simplePDPWithSpring = BasePDPImpl.getInstance(config);
		
         // evaluate the request
         try
         {
             ResponseCtx response = simplePDPWithSpring.evaluate(args[0]);
             // for this sample program, we'll just print out the response
             response.encode(System.out, new Indenter());
         }catch(Exception e)
         {
             e.printStackTrace();
    	 }
	}

}
