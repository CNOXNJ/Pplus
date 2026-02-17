package com.csc.fsg.life.tools.xml.test;


import java.util.*;
import java.text.*;
import java.lang.reflect.Array;
import com.csc.fsg.life.tools.xml.*;


/**
   Test bean for XMLObjectTool
**/
public class TestBean
{
    private int testInt;
    private boolean testBool;
    private Long testLong;
    private String testString;
    private Date testDate;
    private String testArray[];
    private int testSimpleArray[];
    private List<Object> testList;
    private List<Object> testListObject;
    private MyObject testObject;

    public static class MyObject
    {
        private String testString1;
        private String testString2;
        private String testString3;
        public String getTestString1() { return testString1; }
        public String getTestString2() { return testString2; }
        public String getTestString3() { return testString3; }
        public void   setTestString1(String val) { testString1 = val; }
        public void   setTestString2(String val) { testString2 = val; }
        public void   setTestString3(String val) { testString3 = val; }
        public String toString() { return "TestString1: '" + testString1 + "' " +
                                       "TestString2: '" + testString2 + "' " +
                                       "TestString3: '" + testString3 + "'"; }

        public boolean equals(Object obj)
        {
            if ( ! (obj instanceof MyObject) )
                return false;

            MyObject myObj = (MyObject)obj;

            if (objectEqualsNullTest(testString1, myObj.testString1) == false)
                return false;
            if (testString1.equals(myObj.testString1) == false)
                return false;

            if (objectEqualsNullTest(testString2, myObj.testString2) == false)
                return false;
            if (testString2.equals(myObj.testString2) == false)
                return false;

            if (objectEqualsNullTest(testString3, myObj.testString3) == false)
                return false;
            if (testString3.equals(myObj.testString3) == false)
                return false;

            return true;
        }
    }

    /**
       Ensures two objects are both null or both non-null.
    **/
    public static boolean objectEqualsNullTest(Object obj1, Object obj2)
    {
        if ((obj1 == null) && (obj2 == null))
            return true;
        if ((obj1 != null) && (obj2 != null))
            return true;
        return false;
    }


    public MyObject getTestObject() { return testObject; }
    public int getTestInt() { return testInt; }
    public boolean getTestBool()    { return testBool; }
    public Long getTestLong()   { return testLong; }
    public String getTestString()   { return testString; }
    public Date getTestDate()   { return testDate; }
    public String[] getTestArray()  { return testArray; }
    public int[] getTestSimpleArray()   { return testSimpleArray; }
    public List<Object> getTestList()   { return testList; }
    public List<Object> getTestListObject() { return testListObject; }

    public void setTestObject(MyObject val) { testObject = val; }
    public void setTestInt(int val) { testInt = val; }
    public void setTestBool(boolean val)    { testBool = val; }
    public void setTestLong(Long val)   { testLong = val; }
    public void setTestString(String val)   { testString = val; }
    public void setTestDate(Date val)   { testDate = val; }
    public void setTestArray(String val[])  { testArray = val; }
    public void setTestSimpleArray(int val[])   { testSimpleArray = val; }
    public void setTestList(List<Object> val)   { testList = val; }
    public void setTestListObject(List<Object> val) { testListObject = val; }

    public boolean equals(Object obj)
    {
        if ( ! (obj instanceof TestBean) )
        {
            System.out.println("Wrong type");
            return false;
        }

        TestBean testBean = (TestBean)obj;

        if (testInt != testBean.testInt)
        {
            System.out.println("int not equals");
            return false;
        }
        if (testBool != testBean.testBool)
        {
            System.out.println("bool not equals");
            return false;
        }

        if (objectEqualsNullTest(testLong, testBean.testLong) == false)
        {
            System.out.println("long null issue");
            return false;
        }
        if (testLong.equals(testBean.testLong) == false)
        {
            System.out.println("long not equals");
            return false;
        }

        if (objectEqualsNullTest(testString, testBean.testString) == false)
        {
            System.out.println("string null issue");
            return false;
        }
        if (testString.equals(testBean.testString) == false)
        {
            System.out.println("string not equals");
            return false;
        }

        if (objectEqualsNullTest(testDate, testBean.testDate) == false)
        {
            System.out.println("date null issue");
            return false;
        }
        if (testDate.equals(testBean.testDate) == false)
        {
            System.out.println("date not equals");
            return false;
        }

        if (compareArrays(testArray, testBean.testArray) == false)
        {
            System.out.println("test array not equals");
            return false;
        }
        if (compareArrays(testSimpleArray, testBean.testSimpleArray) == false)
        {
            System.out.println("simple test array not equals");
            return false;
        }

        if (compareLists(testList, testBean.testList) == false)
        {
            System.out.println("test list not equals");
            return false;
        }
        if (compareLists(testListObject, testBean.testListObject) == false)
        {
            System.out.println("test list object not equals");
            return false;
        }

        if (objectEqualsNullTest(testObject, testBean.testObject) == false)
        {
            System.out.println("test object null issue");
            return false;
        }
        if (testObject.equals(testBean.testObject) == false)
        {
            System.out.println("test object not equals");
            return false;
        }


        return true;
    }

    public boolean compareArrays(Object a1, Object a2)
    {
        if (objectEqualsNullTest(a1, a2) == false)
        {
            System.out.println("array null issue");
            return false;
        }

        int a1Len = Array.getLength(a1);
        int a2Len = Array.getLength(a2);
        if (a1Len != a2Len)
        {
            System.out.println("array length issue");
            return false;
        }

        for(int i = 0; i < a1Len; i++)
        {
            Object obj1 = Array.get(a1, i);
            Object obj2 = Array.get(a2, i);
            if (objectEqualsNullTest(obj1, obj2) == false)
            {
                System.out.println("[" + i + "] array null issue");
                return false;
            }
            if (obj1.equals(obj2) == false)
            {
                System.out.println("[" + i + "] array elem not equals");
                return false;
            }
        }

        return true;
    }


    public boolean compareLists(List<Object> l1, List<Object> l2)
    {
        if (objectEqualsNullTest(l1, l2) == false)
        {
            System.out.println("list null issue");
            return false;
        }

        int l1Len = l1.size();
        int l2Len = l2.size();
        if (l1Len != l2Len)
        {
            System.out.println("list length issue");
            return false;
        }

        for(int i = 0; i < l1Len; i++)
        {
            Object obj1 = l1.get(i);
            Object obj2 = l2.get(i);
            if (objectEqualsNullTest(obj1, obj2) == false)
            {
                System.out.println("[" + i + "] list object null issue");
                return false;
            }
            if (obj1.equals(obj2) == false)
            {
                System.out.println("[" + i + "] list object not equal");
                return false;
            }
        }

        return true;
    }

    public String toString()
    {
        StringBuffer buf = new StringBuffer();

        buf.append("testInt: " + testInt + "\n");
        buf.append("testBool: " + testBool + "\n");
        buf.append("testLong: " + testLong + "\n");
        buf.append("testString: " + testString + "\n");
        buf.append("testDate: " + testDate + "\n");

        if (testArray != null)
            for(int i = 0; i < testArray.length; i++)
                buf.append("testArray[" + i + "]: " + testArray[i] + "\n");

        if (testSimpleArray != null)
            for(int i = 0; i < testSimpleArray.length; i++)
                buf.append("testSimpleArray[" + i + "]: " + testSimpleArray[i] + "\n");

        int count = 0;
        if (testList != null)
            for(Iterator<Object> itt = testList.iterator(); itt.hasNext(); count++)
            {
                Object nextItem = itt.next();
                buf.append("testList[" + count + ", " + nextItem.getClass().getName() + "]: " +
                           nextItem.toString() + "\n");
            }

        count = 0;
        if (testListObject != null)
            for(Iterator<Object> itt = testListObject.iterator(); itt.hasNext(); count++)
            {
                Object nextItem = itt.next();
                buf.append("testListObject[" + count + ", " + nextItem.getClass().getName() + "]: " +
                           nextItem.toString() + "\n");
            }

        buf.append("testObject: " + testObject + "\n");

        return buf.toString();
    }

    /**
       Builds a test bean instance.
    **/
    public static TestBean buildTestBean()
    {
        TestBean bean = new TestBean();
        TestBean.MyObject testObj = new TestBean.MyObject();
        testObj.setTestString1("my obj 1");
        testObj.setTestString2("my obj 2");
        testObj.setTestString3("my obj 3");
        bean.setTestObject(testObj);

        bean.setTestInt(10);
        bean.setTestBool(true);
        bean.setTestLong(new Long(123123));
        bean.setTestString("testing a <string>.");
        bean.setTestDate(new Date());

        String val[] = new String[5];
        val[0] = "ten";
        val[1] = "twenty";
        val[2] = "thirty";
        val[3] = "forty";
        val[4] = "fifty";
        bean.setTestArray(val);

        int intVal[] = new int[2];
        intVal[0] = 10;
        intVal[1] = 20;
        bean.setTestSimpleArray(intVal);

        List<Object> testList = new ArrayList<Object>();
        testList.add("one");
        testList.add(new Long(2));
        testList.add("three");
        bean.setTestList(testList);

        testList = new ArrayList<Object>();
        TestBean.MyObject testObj1 = new TestBean.MyObject();
        testObj1.setTestString1("my obj 1");
        testObj1.setTestString2("my obj 2");
        testObj1.setTestString3("my obj 3");
        TestBean.MyObject testObj2 = new TestBean.MyObject();
        testObj2.setTestString1("my obj 4");
        testObj2.setTestString2("my obj 5");
        testObj2.setTestString3("my obj 6");
        TestBean.MyObject testObj3 = new TestBean.MyObject();
        testObj3.setTestString1("my obj 7");
        testObj3.setTestString2("my obj 8");
        testObj3.setTestString3("my obj 9");
        testList.add(testObj1);
        testList.add(testObj2);
        testList.add(testObj3);
        bean.setTestListObject(testList);
        return bean;
    }

}
