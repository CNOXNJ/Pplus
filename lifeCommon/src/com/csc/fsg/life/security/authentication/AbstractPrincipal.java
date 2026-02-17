package com.csc.fsg.life.security.authentication;

import java.io.Serializable;
import java.security.Principal;

/* Modifications: ENHT0085 */

/**
   Abstract class extending the JAAS princiapl to add a name field.
 */
public abstract class AbstractPrincipal implements Principal,Serializable
{
    private String _name;

	/**
	   Constructor for this abstract class.   
	   @param name the name of the principal.
	**/
    protected AbstractPrincipal(String name)
    {
        _name = name;
    }

	/**
	   Returns the Name.
	   @return the Name value.
	**/
    public String getName()
    {
        return _name;
    }

	/**
	   Overrides the Object.equals() method.
	**/
    public boolean equals(Object obj)
    {
        if (obj == null || !(obj instanceof AbstractPrincipal))
            return false;

        AbstractPrincipal principal = (AbstractPrincipal) obj;

        return _name == null ? principal.getName() == null : _name.equals(principal.getName());
    }
}
