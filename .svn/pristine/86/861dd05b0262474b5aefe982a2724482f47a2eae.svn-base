package com.csc.fsg.life.tools.xgen2.parser;

import com.csc.fsg.life.common.util.TagHelper;
import org.w3c.dom.*;
import com.csc.fsg.life.tools.xgen2.model.*;
import com.csc.fsg.life.tools.xml.XmlWriter;

/**
 */
public class DescriptionHandler
   extends AbstractTagHandler
   implements TagHandler
{

	public DescriptionHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
	{
		if (userData instanceof FieldSpec)
		{
			FieldSpec field = (FieldSpec)userData;
			field.setDescription( getText(tag) );

			StringBuffer sb = new StringBuffer(128);
			XmlWriter writer = new XmlWriter();

			NodeList children = tag.getChildNodes();
			for(int j=0; j<children.getLength(); j++)
			{
				Node child = children.item(j);
				if(child.getNodeType() == Node.TEXT_NODE)
					sb.append( child.getNodeValue() );
				else if (child.getNodeType() == Node.ELEMENT_NODE)
					writer.printDOM(child, sb);
			}
			field.setHtmlDescription( sb.toString() );
		}
	}

}

