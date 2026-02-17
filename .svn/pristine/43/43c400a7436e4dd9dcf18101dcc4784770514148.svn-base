package com.csc.fsg.life.webapp.csvimport.engine;

import java.io.*;

import com.csc.fsg.life.biz.copyobject.*;

public class CsvEntityPointer
	implements Serializable
{
	private static final long serialVersionUID = -984953487092387450L;

	private CsvEntityType entityType = null;
	private Integer columnDataIdx = null;
	private CopyObjectExternalGroupPointer childCopyObjectPointer = null;

	/**
	 * Constructor.
	 */
	public CsvEntityPointer(CsvEntityType entityType, Integer columnDataIdx)
	{
		this(entityType, columnDataIdx, null);
	}

	/**
	 * Constructor.
	 */
	public CsvEntityPointer(CsvEntityType entityType, Integer columnDataIdx, CopyObjectExternalGroupPointer childCopyObjectPointer)
	{
		this.entityType = entityType;
		this.columnDataIdx = columnDataIdx;
		this.childCopyObjectPointer = childCopyObjectPointer;
	}

	/**
	 * @return Current value of property <code>entityType</code>.
	 */
	public CsvEntityType getEntityType()
	{
		return entityType;
	}

	/**
	 * @return Current value of property <code>columnDataIdx</code>.
	 */
	public Integer getColumnDataIdx()
	{
		return columnDataIdx;
	}

	/**
	 * @return A flag indicating whether the given <code>obj</code> is an
	 *         instance of <code>CopyObjectExternalGroupPointer</code>, pointing
	 *         to the same copy object external group as this object.
	 */
	@Override
	public boolean equals(Object obj)
	{
		if (this == obj)
			return true;

		if (obj == null || !(obj instanceof CsvEntityPointer))
			return false;

		CsvEntityPointer pointer = (CsvEntityPointer) obj;
		return this.toString().equals(pointer.toString());
	}

	/**
	 * Since this class overrides the <code>equals()</code> method, a custom
	 * implementation of <code>hashCode()</code> is also provided.
	 * 
	 * @return Customized value of hash code.
	 */
	@Override
	public int hashCode()
	{
		return toString().hashCode();
	}

	/**
	 * @return A String representation of this object.
	 */
	@Override
	public String toString()
	{
		StringBuffer buf = new StringBuffer();

		buf.append(entityType.toString());
		buf.append(":");
		buf.append(columnDataIdx);
		buf.append(":");

		if (childCopyObjectPointer == null)
			buf.append("null");
		else
			buf.append(childCopyObjectPointer.toString());

		return buf.toString();
	}
}
