package com.csc.fsg.life.tools.xml;

import java.util.*;
import java.io.*;
import javax.xml.parsers.*;
import org.xml.sax.SAXException;
import org.w3c.dom.*;

import com.csc.fsg.life.common.util.ObjectFieldRef;

/**
   This class reads the class metat data from an input stream
   and populates the concrete and skipped class maps.
**/
public class MetaData
{
    public MetaData()
    {
    }

    /**
     * Build maps for Object to XML Tool.
     */
    public void buildMaps(InputStream is, Map<ObjectFieldRef, List<Class>> abstractMap, Set<ObjectFieldRef> skippedSet)
        throws ParserConfigurationException,
               SAXException,
               IOException
    {
        buildMaps(is, abstractMap, skippedSet, null);
    }

    /**
     * Build maps for XML to Object Tool.
     * 
     * The three-parameter version of this method uses this one without creating 
     * the key map.
     */
    public void buildMaps(InputStream is, Map<ObjectFieldRef, List<Class>> abstractMap, Set<ObjectFieldRef> skippedSet, Map<String, List<String>> keyMap)
        throws ParserConfigurationException,
               SAXException,
               IOException
    {
        DocumentBuilderFactory factory =
            DocumentBuilderFactory.newInstance();
        DocumentBuilder builder =
            factory.newDocumentBuilder();

        Document doc = builder.parse(is);

        NodeList fieldNodes = doc.getElementsByTagName("fieldref");
        for(int i = 0; i < fieldNodes.getLength(); i++)
        {
            Element fieldNode = (Element)fieldNodes.item(i);
            try
            {
                handleField(fieldNode, abstractMap, skippedSet);
            }
            catch(ClassNotFoundException e)
            {
                String classname = fieldNode.getAttribute("class");
                System.out.println("ClassNotFoundException for fieldref with class: " + classname +
                                   " skipping ...");
            }
        }

        if (keyMap == null)
            return;

        NodeList keyNodes = doc.getElementsByTagName("classkeys");
        for(int i = 0; i < keyNodes.getLength(); i++)
        {
            Element keyNode = (Element)keyNodes.item(i);
            try
            {
                handleKey(keyNode, keyMap);
            }
            catch(ClassNotFoundException e)
            {
                String classname = keyNode.getAttribute("class");
                System.out.println("ClassNotFoundException for classkeys with class: " + classname +
                                   " skipping ...");
            }
        }
    }

    /**
       Handle a single field node.
    **/
    public void handleField(Element field, Map<ObjectFieldRef, List<Class>> abstractMap, Set<ObjectFieldRef> skippedSet)
        throws ClassNotFoundException
    {
        String classname = field.getAttribute("class");
        String fieldname = field.getAttribute("field");
        String skipped = field.getAttribute("skipped");

        // Build a ref for this field.
        ObjectFieldRef ref = new ObjectFieldRef(classname, fieldname);

        // If the field is to be skipped, add it to the skipped set.
        if ((skipped != null) && (skipped.trim().length() > 0) &&
            (skipped.trim().equalsIgnoreCase("true")))
        {
            skippedSet.add(ref);
        }

        // Else add it to the abstract map.
        else
        {
            // Build the concrete classes.
            List<Class> classes = new ArrayList<Class>();
            NodeList children = field.getChildNodes();
            if (children != null)
            {
                int len = children.getLength();
                for (int i = 0; i < len; i++)
                {
                    Node nextChildNode = children.item(i);
                    if (nextChildNode instanceof Element)
                    {
                        Element child = (Element)nextChildNode;
                        String concreteclass = child.getAttribute("class");
                        if ((concreteclass != null) && (concreteclass.trim().length() > 0))
                        {
                            Class clz = Class.forName(concreteclass);
                            classes.add(clz);
                        }
                        // TODO: Else, check for array class.
                    }
                }
            }

            if (classes.size() == 0)
            {
                System.out.println("WARNING: ref " + classname + ", " + fieldname +
                                   "should specify skipped=true or concrete class ... ignoring.");
                return;
            }

            abstractMap.put(ref, classes);
        }
    }

    /**
       Handle a single key node.
    **/
    public void handleKey(Element field, Map<String, List<String>> keyMap)
        throws ClassNotFoundException
    {
        String classname = field.getAttribute("class");

        List<String> keys = new ArrayList<String>();
        NodeList children = field.getChildNodes();
        if (children != null)
        {
            int len = children.getLength();
            for (int i = 0; i < len; i++)
            {
                Node nextChildNode = children.item(i);
                if (nextChildNode instanceof Element)
                {
                    Element child = (Element)nextChildNode;
                    String fieldname = child.getAttribute("field");
                    if ((fieldname != null) && (fieldname.trim().length() > 0))
                    {
                        keys.add(fieldname);
                    }
                }
            }
        }

        if (keys.size() == 0)
        {
            System.out.println("WARNING: classkeys " + classname +
                               "should specify at least one key field.");
            return;
        }

        keyMap.put(classname, keys);
    }

}
