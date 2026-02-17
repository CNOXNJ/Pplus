package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.FieldSpec;
import com.csc.fsg.life.tools.xgen2.model.GroupSpec;
import com.csc.fsg.life.tools.xgen2.model.PresentationGroupSpec;

/**
 */
public class NextFieldHandler
	extends AbstractTagHandler
	implements TagHandler
{

	private GroupSpec m_dataGroupParent;
	private PresentationGroupSpec m_group;
	private int nextFieldIndex = 0;


	public NextFieldHandler(ParserHandlerFactory factory,
							PresentationGroupSpec group,
							GroupSpec             parent)
	{
		super(factory);
		m_group = group;
		m_dataGroupParent = parent;
	}

	public int getNumFieldsUsed()
	{
		return nextFieldIndex;
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		PresentationGroupSpec group = (PresentationGroupSpec)userData;
		try
		{
			FieldSpec field =
				(FieldSpec)m_group.getChildren().elementAt(nextFieldIndex++);
			group.addField(field);
			field.setDataGroupParent(m_dataGroupParent);
		}
		catch (Exception ex) {
			throw new ParseException("Too many next.fields for group: " + group.getName());
		}
	}
}
