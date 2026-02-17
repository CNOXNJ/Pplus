package com.csc.fsg.life.security.authorization;

import java.io.FileInputStream;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Node;

import com.csc.fsg.life.exceptions.WrapperException;
import com.sun.xacml.*;
import com.sun.xacml.PDP;
import com.sun.xacml.ctx.RequestCtx;
import com.sun.xacml.ctx.ResponseCtx;

/**
 * Base PDP(Policy Decision Point) for STP products , a singleton<br>
 * Evalutates  a xacml Request from a PEP (Policy enforcement Point)
 */
public class BasePDPImpl implements BasePDP {

	private PDP pdp = null;

	private static BasePDP instance;

	private static Log logger = LogFactory.getLog(BasePDPImpl.class);

    private BasePDPImpl(BasePDPConfiguration config)
    {
        init(config);
    }

    /**
     * This method returns pdp instance that is already created. 
     * 
	 */
	public static BasePDP getInstance() {		
            return instance;		
	}

	/**
	   Returns the BasePDP singleton.  If not created it creates it 
	   from the configuration.
	**/
    public static BasePDP getInstance(BasePDPConfiguration config)
    {
        if (instance != null)
            return instance;
        else {
            instance = new BasePDPImpl(config);
            return instance;
        }
    }

	/*
	  @see com.csc.fsg.life.security.authorization.BasePDP#evaluate(java.lang.String)
	 */
	public ResponseCtx evaluate(String requestFile) {
		try {
			// setup the request based on the file
			RequestCtx request = RequestCtx.getInstance(new FileInputStream(
					requestFile));
			// evaluate the request
			return pdp.evaluate(request);
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}
	}

	/*
	 * 
	 * @see com.csc.fsg.life.security.authorization.BasePDP#evaluate(org.w3c.dom.Node)
	 */
	public ResponseCtx evaluate(Node document) {
		try {
			// setup the request based on the file
			RequestCtx request = RequestCtx.getInstance(document);
			// evaluate the request
			return pdp.evaluate(request);
		} catch (Exception e) {
			throw WrapperException.wrap(e, e.getMessage());
		}
	}

	/*
	 * 
	 * @see com.csc.fsg.life.security.authorization.BasePDP#evaluate(com.sun.xacml.ctx.RequestCtx)
	 */
	public ResponseCtx evaluate(RequestCtx requestCtx) {
		try {
			// evaluate the request
			return pdp.evaluate(requestCtx);
		} catch (Exception e) {
			throw WrapperException.wrap(e, e.getMessage());
		}
	}

    private void init(BasePDPConfiguration config)
    {
        pdp = new PDP(config.getDefaultPDPConfig());
    }

}
