package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;


/**
   This object represents a specified set of values.

	From the dtd "spec", rules for values are as follows:
   <OL>
	<LI>To specify that the condition should happen when the field
		has any value specified, use the string "ANY";
	</LI>
	<LI>To specify that the condition should happen when the field
		has no value specified, use the string "NONE".
	</LI>
	<LI>To specify that the condition should happen when the field
		has a numeric zero value specified, use the string "ZERO".
	</LI>
	<LI>To specify more than one value separate the values with commas;
	</LI>
	<LI>To specify a range of values use a hyphen,
		for example 1-100 would represent the range of values from
		1 through 100 inclusive.
	</LI>
	<LI>To specify all values but the ones specified use the
	   key word NOT to prefix you values, for example if you wanted
	   the condition to trigger if any value is entered except H then
	   the value should be "NOT H".
	</LI>
   </OL>
**/
public class ValueSet
{
	private List<String> m_values = new ArrayList<String>();
	private String m_givenValues;
	private boolean m_not = false;
    private boolean m_any = false;
    private boolean m_none = false;
    private boolean m_zero = false;

	/**
	   Creates a new values object based on the specified values
	   string.
	**/
	public ValueSet(String valuesStr)
	{
		// Handles a comma separated list of values.

		if (valuesStr==null || valuesStr.length()<1)
		{
			m_values.add("");
			m_givenValues = "";
		}

		else
		{
			m_givenValues = valuesStr;
			if (valuesStr.startsWith("NOT"))
			{
				m_not = true;
				valuesStr = valuesStr.substring(4);
			} 
            else if (valuesStr.startsWith("ANY"))
            {
                m_any = true;
            }
            else if (valuesStr.startsWith("NONE"))
            {
                m_none = true;
            }
            else if (valuesStr.startsWith("ZERO"))
            {
                m_zero = true;
            }

			StringTokenizer st = new StringTokenizer(valuesStr, ",");
			while (st.hasMoreTokens())
			{
				String value = st.nextToken();

				// Only trim it if there are other characters besides
				// whitespace.
				String newValue = value.trim();
				if ( (value.trim().length() == 0) &&
					 (value.length() !=  0) )
				{
					newValue = value;
				}
				m_values.add(newValue);
			}
		}
	}

	/**
	   Is this a not clause?
	**/
	public boolean isNot() { return m_not; }
	
    /**
       Does the value clause start with "ANY"?
    **/
    public boolean isAny() { return m_any; }

    /**
       Does the value clause start with "NONE"?
    **/
    public boolean isNone() { return m_none; }

    /**
       Does the value clause start with "ZERO"?
    **/
    public boolean isZero() { return m_zero; }

	/**
	   Checks a specified value to see if it triggers the
	   condition or not.

	   CAC: Fix this to deal with all types, not just strings.
	**/
	public boolean checkValue(String value2Check)
	{
		// Loop over the values looking for a match.
		Iterator<String> it = getValues().iterator();
		while (it.hasNext())
		{
			String value = it.next();
			int dashIndex = value.indexOf("-");

			if (value.equals("ANY"))
			{
				if ((value2Check == null) || (value2Check.equals("")))
					return false;
				else
					return true;
			}
			else if (value.equals("NONE"))
			{
				if ((value2Check == null) || (value2Check.equals("")))
					return true;
				else
					return false;
			}

			// If there isn't a value passed in then we can't match
			// if we have gotten here.
			if ((value2Check == null) || (value2Check.equals("")))
				if (m_not)
					return true;
				else
					return false;

			// If there is a single value then check
			// for a match
			if (dashIndex == -1)
			{
				// See if the value matches.
				boolean valueMatch = value2Check.equals(value);

				// If we have a match then we can bail
				// with the return value based on if we wanted to
				// match a value or not.
				if (valueMatch)
					if (m_not)
						return false;
					else
						return true;
			}

			// There is a range so check for a match.
			else
			{
				String min = value.substring(0,dashIndex);
				String max = value.substring(dashIndex+1);

				boolean inRange = false;
				if ((value2Check.compareTo(min) >= 0) &&
					(value2Check.compareTo(max) <= 0))
					inRange = true;

				// If it is in the range then we have a match, otherwise
				// continue on to next condition.
				if (inRange)
					if (m_not == false)
						return true;
					else
						return false;
			}
		}

		// If nothing matched, return true if the clause was negated
		// and false if it wasn't negated.
		if (m_not)
			return true;
		else
			return false;
	}


	/**
	 * puts condition within if Block
	 * @param currentVal : string representating control value to be checked
	 * @param indent indentation
	 **/
	public String getConditionClause(String currentVal,
									 String indent)
	{
		// Repeat for each value in List, or'ing everthing together
		//  (mixing ANY or NONE w/ anything else doesn't make sense)
		//  Range:   if (currentVal >= min || currentVal <= max)
		//  Set:     if (currentVal == v1 || currentVal == v2 || ...)
		//  ANY      if (currentVal!=null && currentVal.length()>0)
		//  NONE     if (currentVal==null || currentVal.length()==0)
		//  ZERO     if (isNumericZero(currentVal))
		//  NOT      if (currentVal != v1 && currentVal != v2 && ...)

		//currentVal = "document." + form + "." + currentVal + ".value";
		boolean multipleValues = getValues().size() > 1;
		String AND_OR = "";
		StringBuffer sb = new StringBuffer();
		sb.append(indent + "if (");

		Iterator<String> it = getValues().iterator();
		while (it.hasNext())
		{
			String value = it.next();
			int dashIndex = value.indexOf("-");

			sb.append(AND_OR);
			AND_OR = (m_not ? 
                      " && \n" + indent + "     " : 
                      " || \n" + indent + "     ");

			if (value.equals("ANY")) {
				sb.append(currentVal + " != null && " + currentVal + ".length>0" );
				break;
			}
			else if (value.equals("NONE")) {
				sb.append(currentVal + " == null || " + currentVal + ".length==0" );
				break;
			}
			else if (value.equals("ZERO")) {
				if (m_not)
					sb.append('!');
				sb.append("isNumericZero(" + currentVal + ")");
				break;
			}
			else if (dashIndex == -1) {
				sb.append(currentVal + (m_not ? " != " : " == ") + quote(value));
			}
			else { // range
				String min = value.substring(0,dashIndex);
				String max = value.substring(dashIndex+1);
				if (multipleValues)
					sb.append("(");

				sb.append( currentVal
					+ (m_not ? " < ":" >= ")
					+ quote(min)
					+ (m_not ? " || " : " && ")
					+ currentVal
					+ (m_not ? " > " : " <= ")
					+ quote(max));

				if (multipleValues)
					sb.append(")");
			}
		}
		sb.append(")");

		return sb.toString();
	}

	/**
	 * method for jsp condition
	 **/
	public String getJspConditionClause(String currentVal,
									 String indent)
	{
		// Repeat for each value in List, or'ing everthing together
		//  (mixing ANY or NONE w/ anything else doesn't make sense)
		//  Range:   if (currentVal >= min || currentVal <= max)
		//  Set:     if (currentVal == v1 || currentVal == v2 || ...)
		//  ANY      if (currentVal!=null && currentVal.length()>0)
		//  NONE     if (currentVal==null || currentVal.length()==0)
		//  NOT      if (currentVal != v1 && currentVal != v2 && ...)


		boolean multipleValues = getValues().size() > 1;
		String AND_OR = "";
		StringBuffer sb = new StringBuffer();
		//sb.append(indent + "// Values: " + m_givenValues + "\n");
		//sb.append(indent + "if ( ");

		Iterator<String> it = getValues().iterator();
		while (it.hasNext())
		{
			String value = it.next();
			int dashIndex = value.indexOf("-");

			sb.append(AND_OR);
			AND_OR = (m_not ? 
                      " && \n" + indent + "   " : 
                      " || \n" + indent + "   ");

			if (value.equals("ANY")) {
				sb.append(currentVal + " != null && " + currentVal + ".length()>0" );
				break;
			}
			else if (value.equals("NONE")) {
				sb.append(currentVal + " == null || " + currentVal + ".length()==0" );
				break;
			}
			else if (dashIndex == -1) {
				if(m_not)
					sb.append("("+currentVal + "!= null &&  !(" + currentVal + ".equals(" + quote(value) + ")))");
				else
					sb.append("("+currentVal + "!= null &&  " + currentVal + ".equals("+quote(value)+"))");
			}
			else { // range
				String min = value.substring(0,dashIndex);
				String max = value.substring(dashIndex+1);
				if (multipleValues)
					sb.append("(");

				sb.append( currentVal
					+ (m_not ? " < ":" >= ")
					+ quote(min)
					+ (m_not ? " || " : " && ")
					+ currentVal
					+ (m_not ? " > " : " <= ")
					+ quote(max));

				if (multipleValues)
					sb.append(")");
			}
		}
		//sb.append(")");

		return sb.toString();
	}


	/**
	   Gets the list of values.
	**/
	public List<String> getValues()
	{
		return m_values;
	}

	/**
	   Utility method to quote a string.
	**/
	public String quote(String s)
	{
		return "\"" + s + "\"";
	}


	/**
	   Returns the values provided in the constructor.
	**/
	public String toString()
	{
		return m_givenValues;
	}

	/**
	   Returns the GivenValues property.  These are intended to be the 
	   value string provided before parsing.
	   @return the GivenValues property.
	   @see #setGivenValues
	**/
    public String getGivenValues()
    {
        return m_givenValues;
    }

	/**
	   Sets the GivenValues property.
	   @param values the new value for the GivenValues property.
	   @see #getGivenValues
	**/
    public void setGivenValues(String values)
    {
        m_givenValues = values;
    }

}
