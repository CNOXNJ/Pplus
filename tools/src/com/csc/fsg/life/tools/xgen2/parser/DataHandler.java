package com.csc.fsg.life.tools.xgen2.parser;

import java.util.HashMap;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.common.XGenProperties;
import com.csc.fsg.life.tools.xgen2.model.Component;
import com.csc.fsg.life.tools.xgen2.model.DataSpec;

/**
 */
public class DataHandler
	extends AbstractTagHandler
	implements TagHandler
{
	private XGenProperties m_props;

	public DataHandler(ParserHandlerFactory factory, XGenProperties props)
	{
		super(factory);
		m_props = props;
	}


	public void handle(Element tag, Object userData)
		throws ParseException
	{
		Component usecase = (Component)userData;

		DataSpec data = new DataSpec();
		usecase.setDataSpec(data);

		HashMap map = new HashMap();
		map.put("event.disabling.conditions",
				getHandler(tag.getTagName(), "event.disabling.conditions",
						   new EventDisablingConditionHandler(getParserFactory())));
		map.put("group",
				getHandler(tag.getTagName(), "group",
						   new GroupHandler(getParserFactory())));
		map.put("component.ref",
				getHandler(tag.getTagName(), "component.ref",
						   new ComponentRefHandler(getParserFactory(), m_props)));
		ElementChildVisitor visitor = new ElementChildVisitor(tag, map, data);
		visitor.visit();
	}
}
