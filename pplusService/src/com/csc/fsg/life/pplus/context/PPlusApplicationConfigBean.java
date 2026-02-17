package com.csc.fsg.life.pplus.context;

import java.util.*;

import com.csc.fsg.life.common.config.*;


/**
 * Configuration class for pplus.  
 */
public class PPlusApplicationConfigBean
	extends CommonApplicationConfigBean
{

	private String cdLink = "";
	private String boInfoViewLink = "";

    /**
     * Typically called by an IOC container such as Spring.  Set
     * the instance variable to allow access to this class as a
     * singleton through the getInstance method.
     * 
     * @see #getInstance()
     */
    public PPlusApplicationConfigBean()
    {
        super();
    }
    
	public void setCdLink(String l)
	{
		cdLink = l;
	}

	public String getCdLink()
	{
		return cdLink;
	}

	public String getBoInfoViewLink() {
		return boInfoViewLink;
	}

	public void setBoInfoViewLink(String boInfoViewLink) {
		this.boInfoViewLink = boInfoViewLink;
	}


}