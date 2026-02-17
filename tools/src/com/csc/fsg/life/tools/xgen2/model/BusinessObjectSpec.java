package com.csc.fsg.life.tools.xgen2.model;


public class BusinessObjectSpec extends AbstractCodeSpec
{
	// Instance Variables
    private String name = null;
    private String alias = null;
    private String pkg = null;
    private String type = null;
    
	public BusinessObjectSpec()
	{
	}

	/**
	 *  Prints out all attributes to console
	 */
	public void dumpAttributes(int debugLevel)
	{
		System.out.println("  BusinessObject= " + getName() + "    " + getPkg());
	}

    public String getAlias()
    {
        return alias;
    }

    public void setAlias(String alias)
    {
        this.alias = alias;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public String getPkg()
    {
        return pkg;
    }

    public void setPkg(String pkg)
    {
        this.pkg = pkg;
    }

    public String getType()
    {
        return type;
    }

    public void setType(String type)
    {
        this.type = type;
    }
}

