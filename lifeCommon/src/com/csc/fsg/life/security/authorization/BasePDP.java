package com.csc.fsg.life.security.authorization;

import org.w3c.dom.Node;

import com.sun.xacml.ctx.RequestCtx;
import com.sun.xacml.ctx.ResponseCtx;

/**
   Interface for a policy decision point.
 */
public interface BasePDP {

	/**
	 * Evaluates the given request and returns the Response that the PDP will
	 * hand back to the PEP. 
	 * @param requestFile
	 *            the name of a file that contains a Request 
	 * @return the result of the evaluation
	 */
	public abstract ResponseCtx evaluate(String requestFile);
			
	
	/**
	 * Evaluates the given request and returns the Response that the PDP will
	 * hand back to the PEP.
	 * @param document the doucment node of request xml document
	 * @return the result of the evaluation
	 */
	public abstract ResponseCtx evaluate(Node document);
			
	
	/**
	 * Evaluates the given request and returns the Response that the PDP will
	 * hand back to the PEP.
	 * @param requestContext
	 */
	public abstract ResponseCtx evaluate(RequestCtx requestContext);
	

}
