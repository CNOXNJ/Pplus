/*
 * Modifications: Technical Enhancement #T0092
 */
package com.csc.fsg.life.xg.ws;

import javax.xml.rpc.ServiceException;

import com.csc.fsg.life.xg.*;


public class VantageErrorException
    extends ServiceException
{

	private static final long serialVersionUID = -8388863816500461688L;
	private VantageErrorList errorList = new VantageErrorList();

    /**
     * Constructor for LifeException
     */
    public VantageErrorException(VantageErrorList errorList, Throwable cause)
    {
        super(cause);
        this.errorList = errorList;
    }

    /**
     * Constructor for LifeException
     */
    public VantageErrorException(VantageErrorList errorList)
    {
        super();
        this.errorList = errorList;
    }

	/**
	   Single error constructor.
	**/
	public VantageErrorException(String code, String detail, String trx)
	{
		super();
		errorList = new VantageErrorList(code, detail, trx);
	}
	
    public VantageErrorList getErrorList() { return errorList; }

}

