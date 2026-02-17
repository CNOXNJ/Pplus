package com.csc.fsg.life.tools.xmlspyhook2;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.JarURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.biz.meta.MetaDataHelper;
import com.csc.fsg.life.common.util.ReflectionUtils;

public class BusinessObjectServlet extends HttpServlet
{

    public void doPost(HttpServletRequest request, HttpServletResponse response)
    {
        OutputStream out = null;

        try {
            System.out.println("BusinessObjectServlet invoked");
            
            InputStream in = request.getInputStream();

            // Get class name, assumes not larger than 512.
            byte inBuf[] = new byte[512];
            in.read(inBuf);
            String inClassNames = new String(inBuf);
            inClassNames = inClassNames.trim();

            // Get response stream.
            out = response.getOutputStream();
            StringBuffer buf = new StringBuffer();
            
            if (inClassNames.length() > 0) {
                List<MemberInfo> members = new ArrayList<MemberInfo>();
                
                // class names are comma separated
                String[] classNames = inClassNames.split(",");
                
                for (int i = 0; i < classNames.length; i++) {
                    String name = classNames[i].substring(classNames[i].lastIndexOf(".")+1);
                    MemberInfo classMember = new MemberInfo(name, classNames[i], 0);
                    members.add(classMember);
                    
                    findMembers(classMember, members);
                }
                
                // build response
                buf.append("<members>");      
                buildMemberBuffer(buf, members);
                buf.append("</members>");
                
                //System.out.println(buf);
            } else {
            
                // find available business objects
                Set<String> classSet = findClassNames();
    
                // build response
                buf.append("<bos>");
                
                Iterator<String> classItt = classSet.iterator();
                while (classItt.hasNext()) {
                    String name = classItt.next();
                    buf.append("<bo name=\"" + name + "\"/>");
                }
                buf.append("</bos>");
                
                //System.out.println("BusinessObjectServlet Business Objects: " + buf);
            }
            out.write(buf.toString().getBytes());
        } catch (Exception e) {
            e.printStackTrace();
            if (out != null) {
                String msg = "BusinessObjectServlet Error: " + e.getMessage();
                try {
                    out.write(msg.getBytes());
                } catch (IOException ioe) {
                    ioe.printStackTrace();
                }
            }
        } finally {
            try {
                if (out != null) {
                    out.flush();
                    out.close();
                }
            } catch (IOException io) {
                System.out.println("Error in closing stream" + io.getMessage());
            }
        }

    }

    private void buildMemberBuffer(StringBuffer buf, List<MemberInfo> members)
    {
        Iterator<MemberInfo> memberItt = members.iterator();
        while (memberItt.hasNext()) {
            MemberInfo member = memberItt.next();
            buf.append("\n<member name=\"" + member.getName() + "\" type=\"" + member.getType() + "\" size=\"" + member.getSize() + "\">");
            
            // recurse through children
            if (member.hasChildren())
                buildMemberBuffer(buf, member.getChildren());
            
            buf.append("\n</member>");
        }
    }

    /**
     * This method finds all classes that are located in the jar file that
     * contains the config/applicationContext.xml configuration file.  This
     * should be the service jar (ex. wmaService.jar, pplusService.jar).
     * 
     * @param classSet is where to add the classes.
     * @throws IOException if the operation failed with an I/O error.
     */
    public Set<String> findClassNames()
            throws Exception
    {
    	Set<String> classSet = new TreeSet<String>();
    	
        ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
        URL classUrl = classLoader.getResource("config/applicationContext.xml");
        URL urlJar = new URL("jar:" + classUrl.getPath().substring(0, classUrl.getPath().indexOf("!") + 2));
        JarURLConnection conn = (JarURLConnection)urlJar.openConnection();
        JarFile jar = conn.getJarFile();
        Enumeration<JarEntry> jarEntries = jar.entries();
        while (jarEntries.hasMoreElements()) {
            JarEntry jarEntry = jarEntries.nextElement();
            String name = jarEntry.getName();
            
            // only deal with class files
            if (!name.endsWith(".class"))
            	continue;
            
            // remove suffix
            name = name.substring(0, name.length() - 6);
            
            // exclude any classes we don't need to see
            if (matchesExcludePattern(name))
            	continue;
            
            // clean up class name
            name = name.replace("/", ".");

            classSet.add(name);
        }
        
        return classSet;
    }

    protected boolean matchesExcludePattern(String name)
    {
        if (name.endsWith("Impl"))
            return true;
        else if (name.endsWith("Service"))
            return true;
        else if (name.endsWith("CopyObject"))
            return true;
        else if (name.endsWith("DAO"))
            return true;
        return false;
    }
    
    public void findMembers(MemberInfo classMember, List<MemberInfo> members) {
        try {
            Class cls = Class.forName(classMember.getType());

            Method[] methods = cls.getMethods();
            
            for (int i = 0; i < methods.length; i++) {
                
                // only concerned with public methods
                if (!ReflectionUtils.isPublic(methods[i]))
                    continue;
                
                String methodName = methods[i].getName();
                
                // only concerned with properties
                if (methodName.startsWith("get")) {
                    String property = methodName.substring(3);
                    Class type = methods[i].getReturnType();
                    int size = 0;
                    String className = type.getName();
                    
                    boolean complex = false;
                    if (className.contains("com")) {
                        complex = true;
                        property = StringUtils.capitalize(property);
                    } else if (className.contains("List")) {
                        complex = true;
                        property = StringUtils.capitalize(property);
                        String pkg = classMember.getType().substring(0, classMember.getType().lastIndexOf("."));
                        className = pkg + "." + property;
                    } else {
                        property = StringUtils.uncapitalize(property);
                        MetaData metaData = MetaDataHelper.getMetaData(cls, property);
                        size = metaData.size();
                    }
                    
                    MemberInfo member = new MemberInfo(property, className, size);
                    
                    if (complex)
                        findMembers(member, members);        
                    
                    classMember.addChild(member);
                }
            }
            
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
    
    class MemberInfo {
        private String name = "";
        private String type = "";
        private int size = 0;
        private List<MemberInfo> children = null;
        
        public MemberInfo(String name, String type, int size) {
            this.name = name;
            this.type = type;
            this.size = size;
            children = new ArrayList<MemberInfo>();
        }
        
        public String getName()
        {
            return name;
        }
        
        public String getType()
        {
            return type;
        }
        
        public int getSize()
        {
        	return size;
        }
        
        public List<MemberInfo> getChildren()
        {
            return children;
        }
        
        public void setChildren(List<MemberInfo> children)
        {
            this.children = children;
        }
        
        public boolean hasChildren()
        {
            return children.size() > 0;
        }
        
        public void addChild(MemberInfo member)
        {
            children.add(member);
        }
    }
}
