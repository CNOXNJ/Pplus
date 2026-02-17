package com.csc.fsg.life.tools.xml;

import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;

import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

/**
 * Simple class that can be used to run XSLT transformations.
 */
public class XmlTransformer
{

    /**
     * @param args
     */
    public static void main(String[] args)
    {
        try {
            
            if (args.length < 3) {
                usage();
                return;
            }
            
            //String xslFile = "C:\\eclipse\\workspace\\wma\\biz_specs_wma\\conversion\\convert.xsl";
            //String xmlFile = "C:\\eclipse\\workspace\\wma\\biz_specs_wma\\annuity\\new payout select.xml";
            //String outputFile = "C:\\eclipse\\workspace\\wma\\biz_specs_wma\\annuity\\ouput.xml";  
            
            // make sure xsl file exists
            File xslFile = new File(args[0]);
            if (!xslFile.exists())
                throw new FileNotFoundException();
            
            // make sure input file exists
            File xmlFile = new File(args[1]);
            if (!xmlFile.exists())
                throw new FileNotFoundException();
            
            // make sure the output directory specified is valid
            File outputDir = new File(args[2]);
            if (!outputDir.isDirectory()) {
                System.out.println("Must specify a valid output directory");
                return;
            }
            
            if (xmlFile.isDirectory()) {
                
                // only deal with xml files
                File[] files = xmlFile.listFiles(new FileFilter() {
                    public boolean accept(File file)
                    {
                        if (file.getName().endsWith(".xml"))
                            return true;
                        
                        return false;
                    }                  
                });
                
                // loop through files and transform each one
                for(int i = 0; i < files.length; i++) {
                    transform(xslFile, files[i], outputDir);
                }
            } else
                transform(xslFile, xmlFile, outputDir);
            
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public static void transform(File xslFile,
                                 File xmlFile,
                                 File outputDir)
        throws Exception
    {
        System.out.println("Beginning transformation of " + xmlFile);
        
        String outputPath = outputDir.getAbsolutePath();
        String outputFile = outputPath + File.separator + xmlFile.getName();
        System.out.println("Output File: " + outputFile);
        
        TransformerFactory tFactory = TransformerFactory.newInstance();
        Transformer transformer = tFactory.newTransformer(new StreamSource(xslFile));
        transformer.transform(new StreamSource(xmlFile), 
                              new StreamResult(new File(outputFile)));
        
        System.out.println("Transformation complete...");
    }
    
    public static void usage()
    {
        System.out.println("Usage: <xsl_file_path> <xml_file_path> <output_directory_path>");
    }
}
