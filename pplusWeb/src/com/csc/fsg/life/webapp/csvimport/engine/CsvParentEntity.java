package com.csc.fsg.life.webapp.csvimport.engine;

import java.io.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.copyobject.*;

public abstract class CsvParentEntity
	extends CsvEntity
{
	private static final long serialVersionUID = -1748362039840047362L;

	/**
	 * Constructor.
	 * 
	 * @param headers
	 *        An array of strings, whose values reflect column headers, as
	 *        specified in the first line of the input csv file.<br>
	 *        Length of this array represents number of columns in the imported
	 *        file.
	 * 
	 * @param inputLine
	 *        A text line holding a series of comma-separated values, which will
	 *        be used to populate fields of this Entity.
	 * 
	 * @exception IOException
	 */
	public CsvParentEntity(String[] headers, String inputLine)
		throws IOException
	{
		super(headers, inputLine);
	}

	/**
	 * Indicate whether this object is capable of being a parent to other
	 * Entities. In terms of copy objects wrapped by these Entities, returned
	 * value of <code>true</code> indicates that copy object in this entity has
	 * at least one property of type compatible with
	 * <code>? extends CopyObject</code>, whose elements could be wrapped by
	 * other Entity objects. Although the returned value would indicate that
	 * such relationship is possible, it would not imply that it actually
	 * exists.
	 * 
	 * @return A flag indicating whether the copy object in this Entity is
	 *         capable of being a parent to other Entities.
	 */
	@Override
	public boolean isParentEntity()
	{
		return true;
	}

	/**
	 * Add the entity <em>child</em> to list of child entities of type
	 * <em>type</em> of this Parent Entity.
	 * 
	 * @param type
	 *        Type of <code>child</code>, i.e. the entity to be associated with
	 *        this instance of CsvEntity as a child.
	 * 
	 * @param child
	 *        The entity to be associated with this instance of CsvEntity as a
	 *        child.
	 * 
	 * @return An instance of the pointer object, which can be used to identify
	 *         both type, and occurrence number of the external copy object
	 *         representing the new child entity.
	 * 
	 * @exception BusinessObjectException
	 */
	abstract public CopyObjectExternalGroupPointer addChildEntity(CsvEntityType type, CsvEntity child)
		throws BusinessObjectException;
}
