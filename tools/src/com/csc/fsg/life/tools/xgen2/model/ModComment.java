package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;


public class ModComment
{
	private String m_source = null;
	private String m_reference = null;
	private String m_type = null;
	private String m_author = null;
	private String m_changeDate = null;
	private String m_comment = null;
	
	/**
	 **/
	public ModComment()
	{
	}
	
	/**
	   Gets the mod Comment to display in source code.
	**/
	public String getModComment()
	{
		return "\n   - " + m_source + ", "
                    + m_reference + ", "
                    + m_author + ", " 
                    + m_changeDate + " - " 
                    + m_type + "\n     " 
                    + m_comment;
	}

	/**
	   Sets the source of the comment.
	   @param  source  The new source
	**/
	public void setSource(String source)
	{
		m_source = source;
	}

	/**
	   Gets the source of the comment.
	**/
	public String getSource()
	{
		return m_source;
	}

	/**
	   Sets the reference of the comment.
	   @param  reference  The new reference
	**/
	public void setReference(String reference)
	{
		m_reference = reference;
	}

	/**
	   Gets the reference of the comment.
	**/
	public String getReference()
	{
		return m_reference;
	}

	/**
	   Sets the author of the comment.
	   @param  author  The new author
	**/
	public void setAuthor(String author)
	{
		m_author = author;
	}

	/**
	   Gets the author of the comment.
	**/
	public String getAuthor()
	{
		return m_author;
	}

	/**
	   Sets the changeDate of the comment.
	   @param  changeDate  The new changeDate
	**/
	public void setChangeDate(String changeDate)
	{
		m_changeDate = changeDate;
	}

	/**
	   Gets the changeDate of the comment.
	**/
	public String getChangeDate()
	{
		return m_changeDate;
	}

	/**
	   Sets the type of the mod.
	   @param  type  The new type
	**/
	public void setType(String type)
	{
		m_type = type;
	}

	/**
	   Gets the type of the mod.
	**/
	public String getType()
	{
		return m_type;
	}
    
	/**
	   Sets the comment of the comment.
	   @param  comment  The new comment
	**/
	public void setComment(String comment)
	{
		m_comment = comment;
	}

	/**
	   Gets the comment of the comment.
	**/
	public String getComment()
	{
		return m_comment;
	}
}
