package com.csc.fsg.life.tools.xmlspyhook2;

import javax.xml.transform.TransformerFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.stream.StreamSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerConfigurationException;

// Imported java classes
import java.io.*;
import java.util.*;
import java.net.*;

/**
 * Transform the given xml files into a user friendly XHTML document.
 */
public class HtmlGenerator
{
    static final int BUFF_SIZE = 100000;
    static final byte[] buffer = new byte[BUFF_SIZE];
    static boolean m_debug = false;

    static private String m_host = "localhost:8080";

    static private String m_contextroot = "wmaxgen";

    private static void trace(String s)
    {
        if (m_debug)
            System.err.println(s);
    }

    /**
     * Gets the input stream from the server containing the XHTML.
     */
    private static BufferedReader getXHTML(String xmlFile, String currentDir)
            throws IOException
    {
        String location = "http://" + m_host + "/" + m_contextroot + "/HtmlGeneratorServlet";
        trace("Server: " + location);

        URL testServlet = new URL(location);
        URLConnection servletConnection = testServlet.openConnection();

        trace("Connection opened ...");

        // inform the connection that we will send output and accept input
        servletConnection.setDoInput(true);
        servletConnection.setDoOutput(true);

        // don't use a cached version of URL connection.
        servletConnection.setUseCaches(false);
        servletConnection.setDefaultUseCaches(false);

        // specify the content type that we will send binary data
        servletConnection.setRequestProperty("Content-Type", "application/octet-stream");

        // writing the xml file to the server
        InputStream in = new FileInputStream(xmlFile);
        OutputStream out = servletConnection.getOutputStream();

        trace("Sending XML to server...");

        while (true) {
            synchronized (buffer) {
                int amountRead = in.read(buffer);
                if (amountRead == -1) {
                    break;
                }
                out.write(buffer, 0, amountRead);
            }
        }
        out.flush();
        out.close();
        trace("XML sent.");

        byte[] xhtmlFile = null;
        try {         
            // reading input from the servlet
            ObjectInputStream inputFromServlet = 
                new ObjectInputStream(servletConnection.getInputStream());
            Object data[][] = (Object[][]) inputFromServlet.readObject();
            int totalFiles = data.length;
                       
            for (int i = 0; i < totalFiles; i++) {
                trace("Reading file " + (i + 1) + " of " + totalFiles);
                if (i < 1)
                    xhtmlFile = (byte[]) data[i][1];
            }

            trace("Reading done.");

        } catch (ClassNotFoundException cnot) {
            System.out.println(cnot + "in class");
        }
        return new BufferedReader(new InputStreamReader(new ByteArrayInputStream(xhtmlFile)));
    }

    /**
     * 
     */
    public static void main(String[] args)
            throws TransformerException, TransformerConfigurationException, FileNotFoundException,
            IOException
    {
        String currentDir = args[0];
        String xml_file = args[1];
        String output_file = args[2];
        String xsl_file = args[3];

        for (int i = 0; i < args.length; i++) {
            trace("Arg " + i + ": " + args[i]);
        }

        int nextArg = 4;
        m_host = "localhost:8080";
        if (args.length > nextArg) {
            m_host = args[nextArg++];
        }
        AllowableValuesManager.setHost(m_host);

        nextArg = 5;
        m_contextroot = "wmaxgen";
        if (args.length > nextArg) {
        	m_contextroot = args[nextArg++];
        }
        AllowableValuesManager.setContextRoot(m_contextroot);

        if (args.length > nextArg && args[nextArg].equalsIgnoreCase("debug")) {
            nextArg++;
            m_debug = true;
        }

        trace("HtmlGenerator.main()");
        BufferedReader inputFromServlet = null;

        // Calling servlet to get XHTML page generated.

        // HACK! If the spec output file has 111 in it then we don't
        // want a presentation generated - fix this some day?
        // HACK! If the XSL isn't the biz_spec.xsl then don't generate a
        // preview - so we can have XSL for todo list and other docs.
        if ((output_file.indexOf("111") < 0) && (xsl_file.indexOf("biz_spec.xsl") > 0)) {
            try {
                trace("Get generated files from server.");
                inputFromServlet = getXHTML(xml_file, currentDir);
                trace("Servlet response complete.");
            } catch (IOException ioe) {
                System.out.println("Couldn't connect with the server ... "
                        + "check witha developer - (" + ioe.getMessage() + ","
                        + ioe.getClass().getName() + ")");
                if (m_debug)
                    ioe.printStackTrace();
            }
        }

        // Store the XHTML and pass in file name to the XSL transformation.
        try {
            String filename = "generation_failed";
            if (inputFromServlet != null) {
                // Taking the same name as xml file with standard extension
                File f1 = File.createTempFile("presentation", ".xhtml");
                trace("Saving response to " + f1);

                // Writing the generated file .xhtml from server to the client
                OutputStream modifiedFile = new FileOutputStream(f1);
                String line = "";
                String output = "";
                boolean error = false;
                int nerrs = 0;
                boolean first = true;
                while ((line = inputFromServlet.readLine()) != null) {
                    String lcLine = line.toLowerCase();
                    if (first && lcLine.startsWith("error"))
                        error = true;

                    if (error && lcLine.startsWith("error")) {
                        output = output + "<br/>" + line;
                        nerrs++;
                    } else {
                        output = output + line + "\n";
                    }

                    if (first)
                        first = false;
                }

                trace("Input from servlet size: " + output.length());

                if (error) {
                    output = "<html><body>" + output + "</body></html>";
                    System.out.print("\n" + nerrs + " errors found.  Please see doc for details.");
                }

                byte genOutput[] = output.getBytes();
                InputStream generatedStream = new ByteArrayInputStream(genOutput);

                while (true) {
                    synchronized (buffer) {
                        int amountRead = generatedStream.read(buffer);
                        if (amountRead == -1) {
                            break;
                        }
                        modifiedFile.write(buffer, 0, amountRead);
                    }
                }
                modifiedFile.flush();
                modifiedFile.close();
                inputFromServlet.close();
                filename = "file:///" + f1.getAbsolutePath();
            }

            trace("XSLT...");

            // Create XSL Args.
            Map<String, String> params = new HashMap<String, String>();
            trace("NextArg: " + nextArg);
            trace("Args Length: " + args.length);
            while (nextArg + 1 < args.length) {
                String param = args[nextArg];
                String value = args[nextArg + 1];
                nextArg += 2;

                params.put(param, value);
            }

            doXSL(xsl_file, xml_file, output_file, filename, params);
            trace("XSLT complete.");

        } catch (Exception e) {
            System.out.println(e + "in class");
            e.printStackTrace();
        } finally {
            System.exit(0);
        }
    }

    public static void doXSL(String xslFile,
                             String xmlFile,
                             String outputFile,
                             String htmlFile,
                             Map<String, String> params)
            throws TransformerException, TransformerConfigurationException, FileNotFoundException,
            IOException
    {
        // Use the static TransformerFactory.newInstance() method to instantiate
        // a TransformerFactory. The javax.xml.transform.TransformerFactory
        // system property setting determines the actual class to instantiate --
        // org.apache.xalan.transformer.TransformerImpl.
        TransformerFactory tFactory = TransformerFactory.newInstance();

        // Use the TransformerFactory to instantiate a Transformer that will
        // work with the stylesheet you specify. This method call also processes
        // the stylesheet into a compiled Templates object.
        Transformer transformer = tFactory.newTransformer(new StreamSource(xslFile));

        // Set the stylesheet parameter.
        transformer.setParameter("presentation", htmlFile);
        Set entries = params.entrySet();
        for (Iterator itt = entries.iterator(); itt.hasNext();) {
            Map.Entry n = (Map.Entry) itt.next();
            trace("Found param: " + (String) n.getKey() + ", " + (String) n.getValue());
            transformer.setParameter((String) n.getKey(), (String) n.getValue());
        }

        // Use the Transformer to apply the associated Templates object to an
        // XML document
        // (foo.xml) and write the output to a file (foo.out).
        transformer.transform(new StreamSource(xmlFile), new StreamResult(new FileOutputStream(
                outputFile)));

        File f = new File(htmlFile);
        f.delete();
    }

}