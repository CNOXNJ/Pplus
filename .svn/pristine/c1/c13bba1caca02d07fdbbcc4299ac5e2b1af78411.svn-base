package com.csc.fsg.life.tools.xgen2.model;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import com.csc.fsg.life.common.util.ObjectFieldRef;



/**
 * This class holds all of the event conditions in the application. The event
 * conditions are loaded from an XML file in this directory.
 * 
 * <p>
 * This is just the base class - it can be used from other programs to
 * load/maintain the event disabling conditions but should be extended in your
 * project's code to manage the actual conditions and their execution.
 */
public class EventConditionsBase
{
	private static Log logger = LogFactory.getLog(EventConditionsBase.class);

	/** Path to file holding the event conditions. */
	protected String m_filename = 
		File.separator+"lib"+File.separator+"navigation"+File.separator+"EventConditions.xml";

	/** Root package for web application. */
	protected String m_packageRoot =
		File.separator+"com"+File.separator+"csc"+File.separator+"fsg"+File.separator+"life"+File.separator+"webapp"+File.separator;
	
	/**
	 * A map of the event conditions. Where:
	 * <p>
	 * Key = action Value = List of EventCond objects.
	 */
	protected Map m_conditions = new HashMap();


	/**
	 * Creates an EventConditionsBase object.
	 */
	public EventConditionsBase()
	{
	}
	
	/**
	 This method loads the
	 event conditions from the XML file.
	 **/
	public EventConditionsBase(String root, String project)
	{
		m_filename = root + m_packageRoot + project + m_filename;		
		loadMap(m_filename);
	}


	/**
	   This method loads the
	   event conditions from the XML file.
	**/
	protected void loadMap(String filename)
	{
		try
		{
			File file = new File(filename);
			loadMap(new FileInputStream(file));
		}
		catch (Exception e)
		{
			logger.error("Could not load " + filename);
		}
	}
	
	/**
	   This method loads the event conditions from input stream.
	   @param is The stream to load event conditions from.
	**/
	protected void loadMap(InputStream is)
	{
		String field = null;
		String fieldClass = null;
		int type = 0;
		String value = null;
		String message = null;
		EventCond eventcond=null;		
		String tableNumber = null;
		String effectiveDate = TableRef.NOTAPPLICABLE_LIT;
		
		try {

			// setup xml parser
			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			DocumentBuilder docBuilder = dbf.newDocumentBuilder();
			InputSource input = new InputSource(is);
			Document document = docBuilder.parse(input);

			// get all "cond" elements
			NodeList elems =
				document.getDocumentElement().getElementsByTagName("cond");

			// loop through elements
			int len = elems.getLength();

			for (int j = 0; j < len; j++)
			{
				String condSwitch="";

				NodeList children = elems.item(j).getChildNodes(); 
				String action = getAttributeValue(elems.item(j),"action");
				
      			for(int i = 0; i < children.getLength(); i++)
      			{
         			Node nextNode = children.item(i);

		   		    // If it isn't an element tag then continue.
  			      	if ( ! (nextNode instanceof Element) )  			       
       			    	continue;
  			       
		   		   Element nextChild = (Element) nextNode; 
		   		   
		   		   if(nextChild.getNodeName().equals("table"))
		   		   {	   		   		
		   		   		value = getAttributeValue(nextChild,"value");
		   		   		field = getAttributeValue(nextChild,"field");
		   		   		tableNumber = getAttributeValue(nextChild,"number");
		   		   		effectiveDate =
							getAttributeValue(nextChild, "effective.date"); 
         
		   		   		condSwitch="table";
		   		   }
		   		   
		   		   if(nextChild.getNodeName().equals("object"))
		   		   {
		   		   		field 		= getAttributeValue(nextChild,"field");
		   		   		value 		= getAttributeValue(nextChild,"value");	
		   		   		fieldClass	= getAttributeValue(nextChild,"class");
		   		   		condSwitch="object";		   		   		
		   		   }
		   		   
		   		   if(nextChild.getNodeName().equals("message"))
		   		   {
		   		   		if(getAttributeValue(nextChild,"type").equalsIgnoreCase("fatal"))
		   		   			type=0;
		   		   		else
		   		   			type=1;
		   		   			 
		   		   	  	Node test = nextChild.getFirstChild();
	   	  	   		  	message = test.getNodeValue();
	   	  	   		  	if(condSwitch.equalsIgnoreCase("table"))
	   	  	   		  	{
		   		   			eventcond =
								createTableEventCond(new TableRef(tableNumber, field,
																  effectiveDate),
													 value,
													 type,
													 message);
		   		   			addCondition(action,eventcond);
		   		   			condSwitch="";
		   		   	  	}
		   		   		else if(condSwitch.equalsIgnoreCase("object"))
		   		   		{
		   		   			eventcond =
								createObjectEventCond(new ObjectFieldRef(field,fieldClass),
													  value,
													  type,
													  message);
		   		   			addCondition(action,eventcond);
		   		   			condSwitch="";
		   		   		}       
		   		   }

      			}
			}
		}
		catch (Exception e)
		{
			logger.error("Could not parse event conditions file.");
		}
	}

	/**
	   Creates a new Table Event Condition - should be overriden
	   in sub-class to create the class that implements the
	   actual condition checking.
	**/
	protected TableEventCondBase createTableEventCond(TableRef ref,
													  String   value,
													  int      type,
													  String   message)
	{
		return new TableEventCondBase(ref, value, type, message);
	}

	/**
	   Creates a new Object Event Condition - should be overriden
	   in sub-class to create the class that implements the
	   actual condition checking.
	**/
	protected ObjectEventCondBase createObjectEventCond(ObjectFieldRef ref,
														String         value,
														int            type,
														String         message)
	{
		return new ObjectEventCondBase(ref, value, type, message);
	}
	
	/**
	 *  Gets the desired attribute's value
	 *
	 * @param  elem  Element
	 * @param  str   Attribute Name
	 * @return       The desired attribute's value
	 */
	public String getAttributeValue(Node elem, String str)
	{
		String returnString = "";

		NamedNodeMap attrs = elem.getAttributes();
		for (int i = 0; i < attrs.getLength(); i++) {
			if (attrs.item(i).getNodeName().equals(str)) {
				returnString = attrs.item(i).getNodeValue();
			}
		}

		return returnString;
	}



	/**
	   Adds a new condition to the set of Event Conditions.
	**/
	public void addCondition(String action, EventCond cond)
	{
		List conds = (List) m_conditions.get(action);
		boolean condExists = false;
		if (conds == null)
		{			
			conds = new ArrayList();
			m_conditions.put(action, conds);			
			conds.add(cond);
		}
		else
		{
			for(Iterator condItt = conds.iterator();
					condItt.hasNext();)
			{				
				EventCond existingCondition = (EventCond)condItt.next(); 
				if ((existingCondition instanceof ObjectEventCondBase) &&
					(cond instanceof ObjectEventCondBase))
				{
					ObjectEventCondBase existingObjectCond = (ObjectEventCondBase)existingCondition;
					ObjectEventCondBase newEventCond = (ObjectEventCondBase)cond;
					
					ObjectFieldRef existingObjectFieldRef = existingObjectCond.getObjectFieldRef();
					ObjectFieldRef newObjectFieldRef = newEventCond.getObjectFieldRef();
					
					if(	existingObjectCond.getValue().toString().equalsIgnoreCase(newEventCond.getValue().toString()) &&
						existingObjectFieldRef.getObjectFieldName().equalsIgnoreCase(newObjectFieldRef.getObjectFieldName()))
					{
						condExists=true;
						break;
					}
				}
				else if ((existingCondition instanceof TableEventCondBase) &&
						 (cond instanceof TableEventCondBase))
				{
					TableEventCondBase existingTableCond = (TableEventCondBase)existingCondition;
					TableEventCondBase newEventCond = (TableEventCondBase)cond;
					
					TableRef existingTableRef = existingTableCond.getTableRef();
					TableRef newTableRef = newEventCond.getTableRef();
					
					if(existingTableRef.getEffectiveDateStr().equalsIgnoreCase(newTableRef.getEffectiveDateStr()) && 
					   existingTableRef.getField().equalsIgnoreCase(newTableRef.getField()) && 
					   existingTableRef.getNumber().equalsIgnoreCase(newTableRef.getNumber()) && 
					   existingTableCond.getValue().toString().equalsIgnoreCase(newEventCond.getValue().toString()))					
					{
						condExists=true;
						break;
					}
				}
			}						
			if(!condExists)
			{
				//we need to evalute fatal first before warnings
				if(cond.isFatal())
					conds.add(0,cond);
				else				
					conds.add(cond);
			}
		}	
		
	}

	
	/**
	   Saves the event conditions to its file.
	**/
	public void persist()
	{
		File f = new File(m_filename);

		try {
			// create output stream and write file
			BufferedWriter out = new BufferedWriter(new FileWriter(f.getAbsolutePath()));
			out.write(toXML());

			// flush and close the buffer
			out.flush();
			out.close();
		} catch(Exception e) {
			logger.error("Could not save data dictionary\n " + e);
		}
	}


	/**
	   Dumps the conditions to a string.
	**/
	public String toString()
	{
		return dump(false);
	}

	private String dump(boolean toXML)
	{
		StringBuffer buf = new StringBuffer(1024);

		if (toXML)
			buf.append("<event.conditions>\n");
		
		Set entries = m_conditions.entrySet();
		for(Iterator itt = entries.iterator();
			itt.hasNext();)
		{
			Map.Entry nextCond = (Map.Entry)itt.next();
			String action = (String)nextCond.getKey();
			List conds = (List)nextCond.getValue();

			for(Iterator condItt = conds.iterator();
				condItt.hasNext();)
			{
				EventCond c = (EventCond)condItt.next();
				if (toXML)
				{
					buf.append("  <cond action=\"" + action + "\">\n");
					buf.append(c.toXML());
					buf.append("  </cond>\n");
				}
				else
				{
					buf.append("Action: " + action + "\n");
					buf.append(c.toString());
					buf.append("\n");
				}
			}
		}

		if (toXML)
			buf.append("</event.conditions>\n");
		
		return buf.toString();
	}
	

	/**
	   Creates an XML String of this object.
	**/
	public String toXML()
	{
		return dump(true);
	}

	
}
