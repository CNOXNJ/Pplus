package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;
import com.csc.fsg.life.tools.xgen2.parser.ParseException;



/**
 * ConditionSpec represents a field that is hidden,
 * disabled, etc. based on the condition of another field.
 */

/*
  From dtd:

    Condition:
	The value of this field that causes this action.
	(1) To specify that the condition should happen when the field
	has any value specified, use the string "ANY";
	(2) To specify that the condition should happen when the field has no value specified,
	use the string "NONE".
	(3) To specify more than one value separate the values with commas;
	(4) To specify a range of values use a hyphen,
	for example 1-100 would represent the range of values from 1 through 100 inclusive.

	action:
	disable, enable, display, hide

	field:
	The field to perform the action on.
	To specify that the action applies to more than one field spearate the field names with commas.
    ** This may also be a group reference **
*/

public class ConditionSpec
	extends AbstractFieldConditionSpec
{

	/*
	  if (hasConditions) {
	  generate onChange=onChange<fieldname>

	range:
	  if (value <= max && value >= min)
	list:
	  if (value == l1 || value == l2 || ....)
	any:
	  if (value != null && value != "")
	none:
	  if (value == null || value == "")

	  ? What about min or max only, e.g.
	  	value >  max
	  	value >= max
	  	value <  max
	  	value <= max
	  ? Also allow arbitrary conditions - Javascript that's plugged in directly
	  ? allow spec for other js conditions - onmouseover, onfocus, etc.
	  ? allow function call on condition (arbitrary js function call)

	*/

	/**
		Vector of FieldSpecs or field names as strings.
		Code should only expose the FieldSpecs, not names.
		On the first access, the field name will be resolved to
		the FieldSpec object or an exception is thrown if it
		can't be resolved.
	**/
	private boolean     m_targetsResolved = false;
	private List<Object>        m_targets;


	/**
	   Creates a condition spec object.
	**/
	public ConditionSpec(ValueSet values,
						 int       action,
						 String    newValue,
						 List<Object>      targets)
	{
		super(values, action, newValue);
		m_targets = targets;
	}


	/**
	   Gets all of the targets.  If they are not yet
	   resolved they will be resolved and then returned.
	**/
	public List<Object> getTargets()
		throws ParseException
	{
		resolveAllTargets();
		return m_targets;
	}

	/**
	   Returns a list of all field targets.  If any target is a 
	   group it is expanded into its fields.
	**/
	public List<Object> getFieldTargets()
		throws ParseException
	{
		// If the target is a group, then loop over all fields.
		List<Object> targetList = new ArrayList<Object>();
		for(Iterator<Object> itt = getTargets().iterator(); itt.hasNext();)
		{
			Object target = itt.next();
			if (target instanceof GroupSpec)
			{
				Iterator gsit = ((GroupSpec)target).getAllFields().iterator();
				while(gsit.hasNext())
					targetList.add(gsit.next());
			}
			else
			{
				targetList.add(target);
			}
		}
		return targetList;
	}

	/**
	   Get the target at the specified index. If the
	   target is not yet resolved it will be.
	   @param index Target to retrieve.
	**/
	public Object getTarget(int index)
		throws ParseException
	{
		resolveAllTargets();
		return m_targets.get(index);
	}

	/**
	   Resolves all condition targets.
	**/
	private void resolveAllTargets()
		throws ParseException
	{
		if (m_targetsResolved == true)
			return;

		m_targetsResolved = true;

		List<Object> objs = new ArrayList<Object>();
		for(Iterator<Object> itt = m_targets.iterator(); itt.hasNext();)
		{
			Object o = resolveTarget((String)itt.next());
			objs.add(o);
		}

		m_targets = objs;
	}

	/**
	   Resolves the specified target.
	**/
	private Object resolveTarget(String id)
		throws ParseException
	{
		Component root = (Component) (getParent().getRoot());

		// First search the data section ...
		Object namedObj = root.getNamedObject(id);
		if (namedObj == null)
		{
			// If it isn't found, then search the presentation section
			// (useful for things like buttons, etc).
			try {
				namedObj = root.getPresentationNamedObject(id);
			} catch (ParseException pe)
			{ namedObj = null; }
			if (namedObj == null)
				throw new ParseException("Target group/field <" + id +
										 "/> not found.");
		}

		return namedObj;
	}



	/**
	   For debugging.
	**/
	public void dumpAttributes()
	{
		System.out.print("      Condition: " + getName());
		System.out.print(", action " + getActionString());
		System.out.print(", target(s): <");
		String comma = "";
		Iterator<Object> it = m_targets.iterator();
		while (it.hasNext()) {
			Object o = it.next();
			String target;
			if (o instanceof String)
				target = (String) o;
			else if (o instanceof AbstractCodeSpec)
				target = ((AbstractCodeSpec) o).getScopedId();
			else
				target = "Set of merged fields.";

			System.out.print(comma + target);
			comma = ",";
		}
		System.out.println(">");
	}

}

