package com.csc.fsg.life.tools.xgen2.model;


import com.csc.fsg.life.tools.xgen2.parser.ParseException;
import java.util.*;

/* Modifications: TRAD022, ENH907 */

/**
 * ConditionSpec represents a field that is hidden,
 * disabled, etc. based on the condition of another field.
 */

/*
  From dtd:

    Condition:
	The value of this field that causes this action.
	or table/policy field value of the group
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

public class AbstractConditionSpec
	extends AbstractCodeSpec
{

	public static final int
		ACTION_UNKNOWN  = -1,
		ACTION_ENABLE   = 1,
		ACTION_DISABLE  = 2,
		ACTION_HIDE     = 3,
		ACTION_SHOW     = 4,
		ACTION_SETVALUE = 5,
		ACTION_ONBLUR 	= 6,
		ACTION_ONCHANGE = 7,
		ACTION_NONE		= 8,
		ACTION_ONCLICK	= 9,
		ACTION_DISABLE_AND_SETVALUE = 10,
		ACTION_FILTER = 11,
	    ACTION_ONDBLCLICK = 12,
	    ACTION_ONFILEUPLOAD = 13,
	    ACTION_ONUPLOADCOMPLETE = 14;
    
    public static final String
        OPERAND_EQUAL     = "EQUAL",
        OPERAND_NOT_EQUAL = "NOT",
        OPERAND_ANY       = "ANY",
        OPERAND_NONE      = "NONE";

	/** Need hook to parent to find ref'd fields **/
	private AbstractCodeSpec m_parent;

    /** Value Statement that make this condition trigger. **/
    private ValueSet   m_valueSet;

    /** Operand of the Value Statements **/
    private String      m_conditionOperand;

    /** Values of the Value Statements **/
    private List<String>        m_conditionValues;

	/** Action to perform when this condition triggers. **/
	private int         m_action;

	/** indicator whether to cascade condition (javascript) **/
	private boolean m_recurse = true;

	/**
	   Creates a condition spec object.
	**/
	public AbstractConditionSpec(ValueSet  valueSet,
								 int       action)
	{
        m_valueSet = valueSet;
        if (valueSet != null)
            parseValues();
		m_action = action;
	}

	public void dumpAttributes(int debugLevel)
	{
		System.out.println("      Condition: " + getName() + ", action " + getActionString());
	}

	/**
	   Get the values that trigger this condition.
	**/
	public ValueSet getValueSet()
	{
		return m_valueSet;
	}

    public void parseValues()
    {
        String valuesString = m_valueSet.toString();
        // capture operand
        if (valuesString.indexOf(OPERAND_NOT_EQUAL) != -1) {
            m_conditionOperand = OPERAND_NOT_EQUAL;
            int endindex = valuesString.indexOf(OPERAND_NOT_EQUAL) + 3;
            valuesString = valuesString.substring(valuesString.indexOf(OPERAND_NOT_EQUAL) + 3);
        }
        else if (valuesString.indexOf(OPERAND_ANY) != -1) {
            m_conditionOperand = OPERAND_ANY;
            valuesString = valuesString.substring(valuesString.indexOf(OPERAND_ANY) + 3);
        }
        else if (valuesString.indexOf(OPERAND_NONE) != -1) {
            m_conditionOperand = OPERAND_NONE;
            valuesString = valuesString.substring(valuesString.indexOf(OPERAND_NONE) + 4);
        }
        else
            m_conditionOperand = OPERAND_EQUAL;
        
        // capture values
        m_conditionValues = new ArrayList<String>();
        if (valuesString.trim().length() == 0) {
            m_conditionValues.add("");
            return;
        }
        
        StringTokenizer st = new StringTokenizer(valuesString, ",");
        while (st.hasMoreTokens()) {
            String value = st.nextToken();
            // Only trim it if there are other characters besides
            // whitespace.
            String newValue = value.trim();
            if ((value.trim().length() == 0)
            &&  (value.length() !=  0)) {
                newValue = value;
            }
            m_conditionValues.add(newValue);
        }
    }

    public String getOperand()
    {
        return m_conditionOperand;
    }

    public List<String> getValues()
    {
        return m_conditionValues;
    }

	public static int parseAction(String action)
		throws ParseException
	{
		action = action.toLowerCase();
		if (action.equals("hide"))
			return ACTION_HIDE;
		else if (action.equals("display"))
			return ACTION_SHOW;
		else if (action.equals("enable"))
			return ACTION_ENABLE;
		else if (action.equals("disable"))
			return ACTION_DISABLE;
		else if (action.equals("disable.and.set-value"))
			return ACTION_DISABLE_AND_SETVALUE;
		else if (action.equals("set-value"))
			return ACTION_SETVALUE;
		else if (action.equals("onblur"))
			return ACTION_ONBLUR;
		else if (action.equals("onchange"))
			return ACTION_ONCHANGE;
		else if (action.equals("none"))
			return ACTION_NONE;
		else if (action.equals("onclick"))
			return ACTION_ONCLICK;
		else if (action.equals("ondblclick"))
			return ACTION_ONDBLCLICK;
		else if (action.equals("filter"))
			return ACTION_FILTER;
		else if (action.equals("onfileupload"))
			return ACTION_ONFILEUPLOAD;
		else if (action.equals("onuploadcomplete"))
			return ACTION_ONUPLOADCOMPLETE;
		else {
			throw new ParseException("Unknown action: " + action);
			//return ACTION_UNKNOWN;
		}
	}

	public int getAction()
	{
		return m_action;
	}

	public boolean isFilterAction()
	{
		return m_action == ACTION_FILTER;
	}

	public String getActionString()
    {
        switch (m_action) {
            case ACTION_ENABLE:
                return "enable";
            case ACTION_DISABLE:
                return "disable";
            case ACTION_DISABLE_AND_SETVALUE:
                return "disable.and.set-value";
            case ACTION_HIDE:
                return "hide";
            case ACTION_SHOW:
                return "display";
            case ACTION_SETVALUE:
                return "set-value";
            case ACTION_ONBLUR:
                return "onblur";
            case ACTION_ONCHANGE:
                return "onchange";
            case ACTION_NONE:
                return "none";
            case ACTION_ONCLICK:
                return "onclick";
            case ACTION_ONDBLCLICK:
                return "ondblclick";
		    case ACTION_FILTER:
				return "filter";
		    case ACTION_ONFILEUPLOAD:
				return "onfileupload";
		    case ACTION_ONUPLOADCOMPLETE:
				return "onuploadcomplete";
		    default:
                throw new Error("Invalid action " + m_action);
        }
    }

	public void setParent(AbstractCodeSpec parent)
	{
		m_parent = parent;
	}

	public AbstractCodeSpec getParent()
	{
		return m_parent;
	}

	public void setRecurse(boolean value)
	{
		m_recurse = value;
	}

	public boolean doRecurse()
	{
		return m_recurse;
	}
}

