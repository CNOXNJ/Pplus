package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.tools.xgen2.model.UseCaseSpec;

/**
 */
public class SpecialTechnicalConsiderationsHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public SpecialTechnicalConsiderationsHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException {

		UseCaseSpec useCase = (UseCaseSpec)userData;

        // capture all Special Technical Considerations
        NodeList children = tag.getChildNodes();
        for (int i=0; i<children.getLength(); i++) {
            Node child = children.item(i);
            if (child.getNodeType() == Node.ELEMENT_NODE) {
                if (child.getNodeName().equals("P")) {
                    useCase.addSpecTechConsid(getText((Element)child, true));
                }
                else {
                    // set property on use case spec to flag special additional tech consideration
                    useCase.setAddlTechConsidsExists(true);
                }
            }
        }
	}
}
