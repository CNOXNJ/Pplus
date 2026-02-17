package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;

import com.csc.fsg.life.tools.xgen2.model.AbstractCodeSpec;
import com.csc.fsg.life.tools.xgen2.model.ModComment;

/**
 */
public class ModCommentHandler
	extends AbstractTagHandler
	implements TagHandler
{

	public ModCommentHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
		throws ParseException
	{
		AbstractCodeSpec abstractCodeSpec = (AbstractCodeSpec)userData;

        ModComment modComment = new ModComment();

		modComment.setSource(getRequiredValue(tag, "source"));
		modComment.setReference(getRequiredValue(tag, "reference"));
		modComment.setType(getRequiredValue(tag, "type"));
		modComment.setAuthor(getRequiredValue(tag, "author"));
		modComment.setChangeDate(getRequiredValue(tag, "change.date"));
		modComment.setComment(getRequiredValue(tag, "comment"));

        abstractCodeSpec.addModComment(modComment);
    }
}
