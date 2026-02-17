package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;
import com.csc.fsg.life.tools.xgen2.parser.ParseException;

/**
   A simple visitor class to help one navigate the
   presentation section of a component.
**/
abstract public class PresentationVisitor
{
	private Component m_root;


	/**
	 **/
	public PresentationVisitor(Component comp)
	{
		m_root = comp;
	}

	/**
	 **/
	public PresentationVisitor(AbstractCodeSpec obj)
	{
		m_root = (Component)obj.getRoot();
	}

	/**
	   Visit every group and field in the presentation section.
	**/
	public void visit()
		throws ParseException
	{
		if (m_root instanceof UseCaseSpec)
		{
			Iterator pageIter =
				((UseCaseSpec)m_root).getPresentationSpec().getPages().iterator();
			while (pageIter.hasNext())
			{
				PageSpec page = (PageSpec)pageIter.next();
				if (visit(page) == false)
					break;
			}
		}
		else
		{
			visit(m_root.getPgroup());
		}
	}

	/**
	 **/
	public boolean visit(PageSpec page)
		throws ParseException
	{
		for(Iterator itt = page.getPgroups().iterator();
			itt.hasNext();)
		{
			PresentationGroupSpec group =
				(PresentationGroupSpec)itt.next();
			if (visit(group) == false)
				return false;
		}
		return true;
	}


	/**
	   Visit the specified field
	   @return true to continue visiting, false otherwise.
	**/
	abstract public boolean visit(LayoutFieldSpec field)
		throws ParseException;


	/**
	   Visit the specified group.
	   @return true to continue visiting, false otherwise.
	**/
	public boolean visit(PresentationGroupSpec group)
		throws ParseException
	{
		List children = null;

		if(group.getLayoutDesc().equalsIgnoreCase("table") || group.getLayoutDesc().equalsIgnoreCase("tab"))
		{
			children = group.getAllFields();
		}
		else
		{
			children = group.getAllFieldsInLayoutOrder();
		}
		for(Iterator itt = children.iterator(); itt.hasNext();)
		{
			AbstractCodeSpec as =
				(AbstractCodeSpec)itt.next();

			boolean cont = true;
			if (as instanceof LayoutFieldSpec)
				cont = visit((LayoutFieldSpec)as);
			else
				cont = visit((PresentationGroupSpec)as);
			if (cont == false)
				return false;
		}
		return true;
	}

}
