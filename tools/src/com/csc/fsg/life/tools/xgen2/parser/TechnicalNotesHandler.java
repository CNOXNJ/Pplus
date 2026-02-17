package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.tools.xgen2.model.FieldSpec;

/**
 */
public class TechnicalNotesHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public TechnicalNotesHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object field)
		throws ParseException {

		FieldSpec fieldSpec = (FieldSpec)field;

		String textTechNote = "";

        // capture all Technical Notes
        NodeList children = tag.getChildNodes();
        for (int i=0; i<children.getLength(); i++) {
            Node child = children.item(i);
            if (child.getNodeType() == Node.TEXT_NODE) {
				textTechNote = child.getNodeValue();
				if (textTechNote.trim().length() > 0)
					fieldSpec.addTechNote(textTechNote.trim());
            }
            else if (child.getNodeType() == Node.ELEMENT_NODE) {
                if (child.getNodeName().equals("P")) {
					textTechNote = getText((Element)child, true);
					if (textTechNote.trim().length() > 0)
						fieldSpec.addTechNote(textTechNote.trim());
                }
                else {
                    // set property on field spec to flag special additional tech notes
                    fieldSpec.setAddlTechNotesExist(true);
                }
            }
        }
	}
}
