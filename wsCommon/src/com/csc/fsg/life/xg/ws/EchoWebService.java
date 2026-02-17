/*
 * Modifications: Technical Enhancement #T0092
 */
package com.csc.fsg.life.xg.ws;

import org.w3c.dom.*;

import com.csc.fsg.life.biz.service.*;


/**
   This is a test web service to echo a request
   back as the result using the base class LifeWebService.
   It is really meant to test the base class.
**/
public class EchoWebService
	implements ILifeWebService
{
    public void init(Object ctx)
    {
    }

	/**
	   Simply echo the request as the result.
	   @param requestDoc Request document in ACCORD format pulled from
	   the SOAP message.
	   @param con DataBase connection to back-end system.
	   @param databaseschema DB Schema for that connection.
	   @param data Profile data object.
	**/
	public Document getResponseDoc(BaseXMLGEvent service,
                                   Document       requestDoc,
                                   ServiceParam     serviceParam,
								   TimeData       data)
	{
		return requestDoc;
	}

}
