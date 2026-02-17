package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;

/* Modifications: TRAD022, ENH907 */

/**
   This base class adds the capabilities of putting conditions
   on parts of a component or use case.
**/
abstract public class ConditionHolder
	extends AbstractCodeSpec
{
    private List<Object> m_conditions  = new ArrayList<Object>();
    private List<Object> m_customConditions  = new ArrayList<Object>();
    private List<Object> m_abstractFieldConditions  = new ArrayList<Object>();

	/**
	 **/
	public ConditionHolder()
	{
	}
	
	/**
	   Copy all data into the target.
	**/
	public void copyInto(ConditionHolder target)
	{
		super.copyInto(target);

		// Not currently copied !!!!  Just referenced
		target.m_conditions = m_conditions;
	}


	/**
	   Adds a condtion.
	**/
	public void addCondition(Object cond)
	{
		m_conditions.add(cond);
        if (cond instanceof CustomConditionSpec)
            m_customConditions.add(cond);
        else if (cond instanceof AbstractFieldConditionSpec)
            m_abstractFieldConditions.add(cond);
	}
	
    /**
       Gets the list of conditions.
    **/
    public List<Object> getConditions()
    {
        return m_conditions;
    }

    /**
        Gets the list of custom conditions.
     **/
     public List<Object> getCustomConditions()
     {
         return m_customConditions;
     }

    /**
       Gets the list of abstract conditions.
    **/
    public List<Object> getAbstractFieldConditions()
    {
        return m_abstractFieldConditions;
    }

	/**
	   Returns true if there are any conditions.
	**/
	public boolean hasConditions()
	{
		return m_conditions.size() > 0;
	}

    /**
       Returns true if there are any custom conditions.
    **/
    public boolean hasCustomConditions()
    {
        return getCustomConditions().size() > 0;
    }
	
	/**
	   Get the custom conditions spec of the specified action and type.
	   If there isn't one then return null.
	**/
    public CustomConditionSpec getCustomOnDblclickCondition()
    {
		return getCustomCondition(CustomConditionSpec.ACTION_ONDBLCLICK, 
                                  CustomConditionSpec.JAVASCRIPT);
    }
	public CustomConditionSpec getCustomOnChangeJavaCondition()
	{
		return getCustomCondition(CustomConditionSpec.ACTION_ONCHANGE, 
								  CustomConditionSpec.JAVA);
	}
	public CustomConditionSpec getCustomOnClickJavaCondition()
	{
		return getCustomCondition(CustomConditionSpec.ACTION_ONCLICK, 
								  CustomConditionSpec.JAVA);
	}
	public CustomConditionSpec getCustomHideJavaCondition()
	{
		return getCustomCondition(CustomConditionSpec.ACTION_HIDE, 
								  CustomConditionSpec.JAVA);
	}
	public CustomConditionSpec getCustomDisableJavaCondition()
	{
		return getCustomCondition(CustomConditionSpec.ACTION_DISABLE, 
								  CustomConditionSpec.JAVA);
	}
	public CustomConditionSpec getCustomCondition(int action, int type)
	{
		for(Iterator<Object> itt = getCustomConditions().iterator(); itt.hasNext();)
		{
			CustomConditionSpec custCond = (CustomConditionSpec)itt.next();
			if ((custCond.getType() == type) &&
				(custCond.getAction() == action))
				return custCond;
		}
		return null;
	}

	/**
	   Returns true if the field has at least custom condition with 
	   the submit.based.on attribute
	 **/
	public boolean hasCustomConditionsWithConditionalSubmit()
	{
		for (Iterator<Object> itt = getCustomConditions().iterator(); itt.hasNext();)
		{
			CustomConditionSpec custCond = (CustomConditionSpec) itt.next();
			if (custCond.isSubmitBasedOnExpression())
				return true;
		}
		
		return false;
	}
	
	/**
	   Returns the first script condition to be evaluated in order to determine
	   whether to submit the form in response to firing of a custom Java condition.
	**/ 
	public String getFirstConditionalSubmitExpression()
	{
		for (Iterator<Object> itt = getCustomConditions().iterator(); itt.hasNext();)
		{
			CustomConditionSpec custCond = (CustomConditionSpec) itt.next();
			if (custCond.isSubmitBasedOnExpression())
				return custCond.getSubmitBasedOnExpression();
		}
		
		return null;
	}
	
    /**
       Returns true if there are any abstract field conditions.
    **/
    public boolean hasAbstractFieldConditions()
    {
        return m_abstractFieldConditions.size() > 0;
    }

    /**
       Returns true if there are any client-side conditions
    **/
    public boolean hasClientConditions()
    {
        return getClientConditions().size() > 0;
    }
    
    /**
     * Returns true if there are any conditions of type disable.and.set-value.
     */
    public boolean hasDisableAndSetValueConditions()
    {
    	return getDisableAndSetValueConditions().size() > 0;
    }
    
    /**
     * Return the list of conditions of type disable.and.set-value
     */
    public List<AbstractFieldConditionSpec> getDisableAndSetValueConditions()
    {
    	List<AbstractFieldConditionSpec> result = new ArrayList<AbstractFieldConditionSpec>();
	    List<Object> conditions = getAbstractFieldConditions();
	    for (Iterator<Object> condItt = conditions.iterator(); condItt.hasNext();) {
	    	AbstractFieldConditionSpec cond = (AbstractFieldConditionSpec) condItt.next();
	    	if (cond.getAction() == AbstractConditionSpec.ACTION_DISABLE_AND_SETVALUE)
	    		result.add(cond);
	    }
	    
	    return result;
    }

	public boolean hasFilterCondition()
	{
		return hasCondition(CustomConditionSpec.ACTION_FILTER);
	}

	private boolean hasCondition(int action)
	{
	    List<Object> conditions = getAbstractFieldConditions();
	    for (Iterator<Object> condItt = conditions.iterator(); condItt.hasNext();) {
	    	AbstractFieldConditionSpec cond = (AbstractFieldConditionSpec) condItt.next();
	    	if (cond.getAction() == action)
				return true;
	    }
	    
	    return false;
	}

	public boolean hasHideObjectConditions()
	{
		return (hasObjectCondition(CustomConditionSpec.ACTION_HIDE) || 
				hasObjectCondition(CustomConditionSpec.ACTION_SHOW));
	}

	public boolean hasDisableObjectConditions()
	{
		return (hasObjectCondition(CustomConditionSpec.ACTION_DISABLE) || 
				hasObjectCondition(CustomConditionSpec.ACTION_ENABLE));
	}

	private boolean hasObjectCondition(int action)
	{
		List<AbstractConditionSpec> conditions = getObjectConditions();
		for (Iterator<AbstractConditionSpec> condItt = conditions.iterator(); condItt.hasNext();) 
		{
			AbstractConditionSpec cond = condItt.next();
			if (cond.getAction() == action)
				return true;
		}
		return false;
	}

	/**
	   Get conditions that control interactions between a context object and 
	   a field on the page.
	**/
	public List<AbstractConditionSpec> getObjectConditions()
	{
    	List<AbstractConditionSpec> result = new ArrayList<AbstractConditionSpec>();
		for (Iterator<Object> condItt = getConditions().iterator(); condItt.hasNext();) 
		{
			AbstractConditionSpec cond = (AbstractConditionSpec) condItt.next();
			if ((cond instanceof ObjectConditionSpec) ||
				(cond instanceof GroupObjectConditionSpec))
				result.add(cond);
		}
	    
	    return result;
    }

	/**
	   Get client-side conditions.  These conditions control interactions 
	   between two fields on the event.
	**/
	public List<AbstractConditionSpec> getClientConditions()
	{
    	List<AbstractConditionSpec> result = new ArrayList<AbstractConditionSpec>();
	    List<Object> conditions = getAbstractFieldConditions();
		for (Iterator<Object> condItt = conditions.iterator(); condItt.hasNext();) 
		{
			AbstractConditionSpec cond = (AbstractConditionSpec) condItt.next();
			if (cond instanceof ConditionSpec)
				result.add(cond);
		}
	    
	    return result;
    }
    
    public String getValueChangeListenerName()
    {
    	String name = capitalizeFirstChar(nameToId(getName()));
    	return "processChangeOf" + name;
    }
    
	public CustomConditionSpec getCustomOnuploadcompleteCondition()
	{
		return getCustomCondition(CustomConditionSpec.ACTION_ONUPLOADCOMPLETE, 
								  CustomConditionSpec.JAVASCRIPT);
    }
	
	public CustomConditionSpec getCustomOnfileuploadCondition()
	{
		return getCustomCondition(CustomConditionSpec.ACTION_ONFILEUPLOAD, 
								  CustomConditionSpec.JAVA);
    }
}
