package com.csc.fsg.life.dao.bo;

import java.util.*;
import java.sql.*;

import com.csc.fsg.life.dao.model.*;
import com.csc.fsg.life.dao.exceptions.BusinessObjectException;

/********************************************************
*  This class would serve as the base class for all
*  event specific JBO(s)
*********************************************************/

public abstract class AbstractBusinessObject implements IBusinessObject
{
	private HashMap allModels;

	public 	AbstractBusinessObject ()
	{
		allModels = new HashMap();
	}

	/********************************************************
	* Use this method to get an existing ( or precreated )
	* DAOModelCollection
	*********************************************************/
	public DAOModelCollection getModel ( String modelname )
        throws BusinessObjectException
	{
		return (DAOModelCollection)allModels.get ( modelname );
	}

	/********************************************************
	* Use this method to invoke an action on the JBO
	*********************************************************/
	public void process ( BusinessObjectCommand command )
        throws BusinessObjectException, SQLException{};
}
