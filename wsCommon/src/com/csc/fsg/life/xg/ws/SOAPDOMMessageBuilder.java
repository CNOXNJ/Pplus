/*
 * Modifications: Technical Enhancement #T0092
 * Modifications: Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ws;

import java.util.*;

import javax.xml.parsers.*;
import javax.xml.soap.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.*;
import org.w3c.dom.Node;
import org.w3c.dom.Text;

import com.csc.fsg.life.xg.common.log.LogConstants;


/**
   A utility class that helps build SOAP messages
   from XML documents.
**/
public class SOAPDOMMessageBuilder
{
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	
	/**
	   Construct the helper class.
	**/
	public SOAPDOMMessageBuilder()
	{
	}

	/**
	   Build a SOAPMessage with the specified DOM document as
	   the body.
	**/
	public void build(SOAPMessage message, Document doc)
		throws SOAPException
	{
		SOAPPart soapPart = message.getSOAPPart();
		SOAPEnvelope env = soapPart.getEnvelope();
		SOAPHeader header = env.getHeader();
		SOAPBody body = env.getBody();
		
		Element root = doc.getDocumentElement();
		
		buildSOAPElement(env, root, body, true);
	}

	/**
	   Builds a DOM document from the body of a SOAP message.
	**/
	public Document extract(SOAPMessage message)
		throws SOAPException,
			   ParserConfigurationException
	{
		SOAPPart sp = message.getSOAPPart();
		SOAPEnvelope se = sp.getEnvelope();
		SOAPBody sb = se.getBody();

		// There should only be one child element - the root
		// TXLife element.
		Iterator it = sb.getChildElements();
		SOAPElement bodyElement =
			(SOAPElement)it.next();

		// Skip the re-build process if we can shortcut using
		// apache private classes.
		if (bodyElement instanceof org.apache.axis.message.MessageElement)
		{
			try
			{
				return ((org.apache.axis.message.MessageElement)bodyElement).getAsDocument();
			}
			catch(Exception e)
			{
				;  // Fall through and try our custom Document build.
			}
		}
		
		// Build doc from body ...
		DocumentBuilderFactory factory =
			DocumentBuilderFactory.newInstance();
		DocumentBuilder builder =
			factory.newDocumentBuilder();		
		Document doc = builder.newDocument();

		// Build the root element.
		Element root = buildDomElement(doc, bodyElement);
		doc.appendChild(root);

		// Return the built document.
		return doc;
	}

	/**
	   Build a DOM Element from a SOAPElement.
	**/
	protected String indent = "";
	
	protected Element buildDomElement(Document doc, SOAPElement soapElem)
		throws SOAPException
	{
		// Some implementations use the DOM classes in the implementation.
		// If so, just cast and return.
		if (soapElem instanceof Element)
		{
			log.info("SOAPElement is DOM Element, casting and returning ...");
			return (Element)soapElem;
		}
		
		// Otherwise, construct ...
		
		// Create the element.
		Name elemName = soapElem.getElementName();
		//log.info(indent + "Creating element: " +
		//				   elemName.getURI() + " " + elemName.getQualifiedName());
		//log.info(indent + soapElem);
		String origIndent = indent;
		indent = indent + "  ";
		
		Element elem = doc.createElementNS(elemName.getURI(), elemName.getQualifiedName());

		// Add all attributes.
		for(Iterator itt = soapElem.getAllAttributes(); itt.hasNext();)
		{
			Name attrName = (Name)itt.next();
			String attrValue = soapElem.getAttributeValue(attrName);

			/*
			log.info(indent + "Creating attr: " +
							   attrName.getURI() + ", " +
							   attrName.getPrefix() + ", " +
							   attrName.getLocalName() + ", " + 
							   attrName.getQualifiedName() + ", " + 
							   attrValue);
			*/
			
			String uri = attrName.getURI();
			if (uri == null || uri.trim().length() == 0)
				elem.setAttribute(attrName.getLocalName(), attrValue);
			else
				elem.setAttributeNS(attrName.getURI(), attrName.getQualifiedName(), attrValue);
		}

		// Add all the child elements.
		int count = 0;
		for(Iterator itt = soapElem.getChildElements(); itt.hasNext(); count++)
		{
			javax.xml.soap.Node n = (javax.xml.soap.Node) itt.next();

			//log.info(indent + "Child element: " + count + " " + n.getClass().getName());
			
			if (n instanceof javax.xml.soap.Text)
			{
				Text textNode = doc.createTextNode(((javax.xml.soap.Text)n).getValue());
				elem.appendChild(textNode);
			}
			else if (n instanceof SOAPElement)
			{
				// Recurse on this child.
				Element nextChildElem = buildDomElement(doc, (SOAPElement)n);

				// Add child element.
				elem.appendChild(nextChildElem);
			}
		}

		indent = origIndent;
		//log.info(indent + "Element creation done.");
		
		return elem;
	}

	
	/**
	   Recursively builds the SOAPElement cooresponding to the dom
	   element tree passed in.
	**/
	protected void buildSOAPElement(SOAPEnvelope env,
									Element      domElem,
									SOAPElement  parent,
									boolean      isBody)
		throws SOAPException
	{
		/*log.info("Creating SOAPElement: " +
						   domElem.getPrefix() + " " + 
						   domElem.getLocalName() + " " + 
						   domElem.getNamespaceURI() + " " +
						   domElem.getTagName() );
		*/
		
		String tagName = domElem.getLocalName();
		if (tagName == null)
			tagName = domElem.getTagName();
		
		Name elemName = env.createName(tagName,
									   domElem.getPrefix(),
									   domElem.getNamespaceURI());

		// Create the element and add as child to the parent.
		SOAPElement elem = null;
		if (isBody)
			elem = ((SOAPBody)parent).addBodyElement(elemName);
		else
			elem = parent.addChildElement(elemName);

		// Add all attributes to the new element.
		NamedNodeMap attrs = domElem.getAttributes();
		for(int i = 0; i < attrs.getLength(); i++)
		{
			Attr nextAttr = (Attr)attrs.item(i);
			
			Name attrName = env.createName(nextAttr.getNodeName(),
										   nextAttr.getLocalName(),
										   nextAttr.getNamespaceURI());
			
			elem.addAttribute(attrName, nextAttr.getValue());
		}
		
		// Add all children recursively to the element.
		NodeList children = domElem.getChildNodes(); 
		for(int i = 0; i < children.getLength(); i++)
		{
			Node nextChild = children.item(i);

			if (nextChild.getNodeType() == Node.ELEMENT_NODE)
			{
				buildSOAPElement(env, (Element)nextChild, elem, false);
			}
			else if (nextChild.getNodeType() == Node.TEXT_NODE)
			{
				elem.addTextNode(((Text)nextChild).getData());
			}
			// Else silently ignore it.
		}
	}
}
