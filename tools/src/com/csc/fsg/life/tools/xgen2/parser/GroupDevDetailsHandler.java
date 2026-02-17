package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;

/**
 */
public class GroupDevDetailsHandler
   extends AbstractTagHandler
   implements TagHandler
{

	public GroupDevDetailsHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}


	public void handle(Element tag, Object userData)
	   throws ParseException
	{
	   AbstractGroupSpec agroup = (AbstractGroupSpec)userData;

	   agroup.setJboSuperBizAttributeClass(
	          getOptionalValue(tag, "jboSuperBizAttributeClass"));
	   agroup.setJboSuperBizAttributeMethodId(
	          getOptionalValue(tag, "jboSuperBizAttributeMethodId"));
	   agroup.setScopeMergedFields(
	          getOptionalBooleanValue(tag, "scopeMergedFields", true));

	   if (agroup instanceof GroupSpec)
	   {
		   GroupSpec group = (GroupSpec)agroup;
		   group.setJboGroupSuperClass(
			  getOptionalValue(tag, "jboGroupSuperClass"));
		   group.setSubmitTableModel(
			  getOptionalBooleanValue(tag, "submitTableModel", true));
		   String jboInterface = getOptionalValue(tag, "jboInterface");
		   group.setJboInterface(jboInterface);

		   String existingJbo = getOptionalValue(tag, "existingJbo");
		   if ((existingJbo != null) && (existingJbo.length() > 0))
		   {
			   if (group.isCollection() == false)
				   throw new ParseException("Group '" + group.getName() + "' must be a collection to have an existing JBO.");
		   }
		   group.setExistingJbo(existingJbo);

		   group.setControlGroup(
			  getOptionalValue(tag, "control.group"));
	   }
   }
}
