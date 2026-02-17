package com.csc.fsg.life.tools.xgen2.parser;

import java.util.Iterator;
import java.util.Map;

import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;


/**
   Visit all children of elements tag passed via constructor.
**/
public class ElementChildVisitor
{
	private Element m_e;
	private Map     m_handlers;
	private Object  m_userData;

	private static int depth = 0;

	public ElementChildVisitor(Element e, Map handlers, Object userData)
	{
		m_e = e;
		m_handlers = handlers;
		m_userData = userData;
	}

	/**
	   Does the work of visiting a child node.
	**/
	public void visit() throws ParseException
	{
		depth ++;
		// Iterate over the children ...
		NodeList children = m_e.getChildNodes();
		for(int i = 0; i < children.getLength(); i++)
		{
			Node nextNode = children.item(i);

			// If it isn't an element tag then continue.
			if ( ! (nextNode instanceof Element) )
				continue;

			Element nextChild = (Element) nextNode;
			String name = nextChild.getTagName();
			//System.out.println( indent() + name);

			name = name.toLowerCase();

			TagHandler handler = (TagHandler)m_handlers.get(name);
			if (handler == null)
				throw new ParseException("Error: no handler for tag: " +
										 nextChild.getTagName() +
										 " on tag: " + m_e.getTagName());
			else {
				try {
					handler.handle(nextChild, m_userData);
				}
				catch (ParseExceptions pes) {
					// combine
					addExceptions(pes);
				}
				catch (ParseException pe) {
					System.out.println("ParseException: " + pe.getMessage());
					addException(pe);
				}
			}
		}
		depth--;
		if (exceptions != null)
			throw exceptions;
	}

	private ParseExceptions exceptions = null;

	protected void addException(Exception ex)
	{
		if (exceptions == null) {
			exceptions = new ParseExceptions();
		}
		exceptions.add(ex);
	}

	protected void addExceptions(ParseExceptions pes)
	{
		Iterator<Exception> it = pes.getExceptions().iterator();
		while (it.hasNext()) {
			Exception ex = it.next();
			addException(ex);
		}
	}

	protected String indent()
	{
		StringBuffer sb = new StringBuffer();
		for (int i=0; i<depth; i++) {
			sb.append("  ");
		}
		return sb.toString();
	}
}
