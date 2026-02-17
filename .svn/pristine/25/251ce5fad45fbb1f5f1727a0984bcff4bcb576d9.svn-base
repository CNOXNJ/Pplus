package com.csc.fsg.life.tools.xmlspyhook2;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.Timer;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.springframework.context.ApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

// Life Common
import com.csc.fsg.life.avm.api.AVMManager;

// Tools
import com.csc.fsg.life.tools.xgen2.UseCaseGenerator;
import com.csc.fsg.life.tools.xgen2.common.GeneratorOutput;



public class HtmlGeneratorServlet extends HttpServlet
{
    static final int BUFF_SIZE = 100000;
    static final byte[] buffer = new byte[BUFF_SIZE];

    // Root directory for project.
    private String m_bsDir = "fsg\\ota\\";

    private boolean DEBUG = false;

    /**
     * Called by container during servlet initialization.
     */
    public void init(ServletConfig config)
            throws ServletException
    {
        System.out.println("HtmlGeneratorServlet being initialized.");

		// Initialize AVM
        ServletContext servletContext = config.getServletContext();
        ApplicationContext context = WebApplicationContextUtils
                .getWebApplicationContext(servletContext);
		AVMManager.getInstance(context);
		
		// Initialize business spec directory.
        String bsDir = config.getInitParameter("biz_spec_dir");
        if (bsDir != null)
            m_bsDir = bsDir;

        System.out.println("HtmlGeneratorServlet bs dir: " + m_bsDir);
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response)
    {
        InputStream inputFrom = null;
        OutputStream outputTo = null;
        ObjectOutputStream outputToClient = null;
        File createDir = null;
        File savedFile = null;
        String fileName = null;

        if (DEBUG)
            System.out.println("HtmlGeneratorServlet invoked.");

        try {
            // get an input stream
            inputFrom = request.getInputStream();
            String dirName = System.getProperty("user.dir") + File.separatorChar + "savedxml";

            // creating directory for saving xml file
            createDir = new File(dirName);
            if (!(createDir.exists()))
                createDir.mkdirs();
            
            fileName = System.currentTimeMillis() + "temp.xml";
            savedFile = new File(createDir, fileName);
            outputTo = new FileOutputStream(savedFile);

            // writing the file to local drive
            while (true) {
                synchronized (buffer) {
                    int amountRead = inputFrom.read(buffer);
                    if (amountRead == -1)
                        break;

                    outputTo.write(buffer, 0, amountRead);
                }
            }
            outputTo.flush();
            outputTo.close();

            // passing the saved xml file to the use case generator to generate
            // the html file
            String rootDir = System.getProperty("user.dir").substring(0, 3);
            rootDir += m_bsDir;
          
            if (DEBUG)
                System.out.println("rootdir: " + rootDir);

            String args[] = { "-rootdir", rootDir, "-nosavetofiles", "-htmlOnly", "c:\\bhaskar" };
            // String args[] = {"-rootdir", rootDir
            // ,"-nosavetofiles","-htmlOnly","c:\\bhaskar","-debug","1"};

            UseCaseGenerator u = new UseCaseGenerator(args);

            if (DEBUG)
                System.out.println("Servlet invoking generator process method ...");

            GeneratorOutput generatorOutput = u.process(savedFile.getAbsolutePath());
            
            String genOutputStr = "";

            // For debugging result returned.
            if (DEBUG)
                System.out.println(generatorOutput.toString(true));

            if (generatorOutput.getHasErrors()) {
                for (int i = 0; i < generatorOutput.getCount(); i++) {
                    if (generatorOutput.getOutput(i).substring(0, 5).equals("ERROR")) {
                        genOutputStr = genOutputStr + generatorOutput.getOutput(i) + "\n";
                    }
                }
            } else {
                if (generatorOutput.getCount() == 0)
                    genOutputStr = "Generator Error: No outputs created, but no errors.";
                else
                    genOutputStr = genOutputStr + generatorOutput.getOutput(0);
            }
            
            // xhtml file being generated as file no. 1
            byte genBuffer[] = genOutputStr.getBytes();

            int totalnumberoffiles = 1;

            // creating two dimensional array for storing file name
            // and contents of the file
            Object data[][] = new Object[totalnumberoffiles][2];
            
            // iterate over the files to send and generate
            // the object array to send to the client
            for (int i = 0; i < totalnumberoffiles; i++) {
                if (i < 1) {
                    data[i][0] = "xhtmlFile";
                    data[i][1] = genBuffer;
                }
            }

            outputToClient = new ObjectOutputStream(response.getOutputStream());
            response.setContentType("application/octet-stream");

            outputToClient.writeObject(data);

        } catch (Throwable e) {
            e.printStackTrace();
            System.out.println(e + " in servlet");
        } finally {
            // deleting the saved files
            if (createDir.exists()) {
                File savedfiles[] = createDir.listFiles();
                for (int i = 0; i < savedfiles.length; i++) {
                    savedfiles[0].delete();
                }
                createDir.delete();
            }
            
            try {
                outputToClient.flush();
                outputToClient.close();
            } catch (IOException io) {
                System.out.println("error in closing stream" + io.getMessage());
            }
        }
    }
}
