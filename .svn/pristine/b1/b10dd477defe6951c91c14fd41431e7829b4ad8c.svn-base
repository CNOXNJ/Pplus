package com.csc.fsg.life.tools.xml.test;

import java.io.*;
import java.util.*;

import org.w3c.dom.*;

import com.csc.fsg.life.common.util.ObjectFieldRef;
import com.csc.fsg.life.tools.xml.*;


/**
   Unit Testing code for Xml Tools.
**/
public class TestXmlToObjectTool
    extends TestXmlTool
{

    /**
       Test Driver.
    **/
    public static void main(String argv[])
        throws Exception
    {
        //Create object
        TestBean tb = TestBean.buildTestBean();
        System.out.println(tb.toString());

        //Build meta data
        Map<ObjectFieldRef, List<Class>> abstractMap = new HashMap<ObjectFieldRef, List<Class>>();
        Set<ObjectFieldRef> skippedSet = new HashSet<ObjectFieldRef>();
        Map<String, List<String>> keyfieldsMap = new HashMap<String, List<String>>();
        InputStream is = new FileInputStream(argv[1]);
        MetaData meta = new MetaData();
        meta.buildMaps(is, abstractMap, skippedSet, keyfieldsMap);

        XmlToObjectTool tool = new XmlToObjectTool(keyfieldsMap);
        Object obj = tool.buildObject(argv[0],tb);
        System.out.println(obj.toString());
    }

}
