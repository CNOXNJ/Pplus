package com.csc.fsg.life.tools.xgen2.parser;

import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.common.util.TagHelper;


/**
 * Visit all children of table event
 */
public class TableEventVisitor {

	private String tableNumber;
	private String field;
	private String effectiveDate;
	private Element m_e;

	/**
	 * Constructor for TableEventVisitor
	 */
	public TableEventVisitor(Element tag)
	{
		m_e = tag;
	}

	/**
	 * Does the work of visiting a table event cond child node.
	 */
   public void visit() throws ParseException
   {
		// Iterate over the children ...
	    NodeList children = m_e.getChildNodes();
      for(int i = 0; i < children.getLength(); i++)
      {
         Node nextNode = children.item(i);

         // If it isn't an element tag then continue.
         if ( ! (nextNode instanceof Element) )
            continue;

         Element nextChild = (Element) nextNode;

         int dotindex = nextChild.getNodeName().indexOf(".");
         tableNumber = nextChild.getNodeName().substring(0,dotindex);
		 if(tableNumber.equals("T000X"))
		 	tableNumber="Plan";
         field = TagHelper.getRequiredValue(nextChild, "field");

         effectiveDate = TagHelper.getRequiredValue(nextChild, "effective.date");
      }
    }

	public String getTableNumber()
	{
		return tableNumber;
	}

	public String getField()
	{
		String tableField = field.toLowerCase();



		char tableFieldChar[] = tableField.toCharArray();

		tableFieldChar[0] = Character.toUpperCase(tableFieldChar[0]);
		int index=0;
		for(int i = 0; i < tableFieldChar.length; i++)
		{
			if(tableFieldChar[i] == '_')
			{
				index = tableField.indexOf("_",index)+1;
				tableFieldChar[index] = Character.toUpperCase(tableFieldChar[index]);
			}
		}

		String tableField1 = new String(tableFieldChar);


		return replace(tableField1,"_","");
	}

	public String getEffectiveDate()
	{
		return effectiveDate;
	}

	/**
	 * replace one substring with another
	 */
	public static String replace(String s, String one, String another)
	{
		// In a string replace one substring with another
  		if (s.equals("")) return "";
  			String res = "";
  		int i = s.indexOf(one,0);
  		int lastpos = 0;
  		while (i != -1)
  		{
    		res += s.substring(lastpos,i) + another;
    		lastpos = i + one.length();
    		i = s.indexOf(one,lastpos);
  		}
  		res += s.substring(lastpos);  // the rest
  		return res;
    }
}
