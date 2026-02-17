package com.csc.fsg.life.tools.xgen2.gen;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

import javax.xml.parsers.ParserConfigurationException;

import org.apache.velocity.app.VelocityEngine;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.csc.fsg.life.tools.xgen2.common.TargetExistsException;
import com.csc.fsg.life.tools.xgen2.common.TemplateEditor;
import com.csc.fsg.life.tools.xgen2.model.UseCaseSpec;

/**
 * Generates the artifacts required by an OTA business event.
 */
public class SecurityResourcesGenerator 
	extends AbstractCodeGenerator 
{
	private Map<String, String> securityResourcesMap;

	public SecurityResourcesGenerator(VelocityEngine velocityEngine) {
		super(velocityEngine);
	}

	/**
	 * Generate navigation details for this spec.
	 */
	public void generate(UseCaseSpec spec, AbstractCodeGenerator shell) throws Exception {
		
	    // Build Map
        buildMap();
	    
		//functional Identifier 
		String functionalIdentifier =  spec.getFunctionalIdentifier();
        String userAction = spec.getBusinessEventType();
        

        if(functionalIdentifier.length() > 1 &&
                userAction.length() > 1)
        {
            functionalIdentifier = functionalIdentifier.toLowerCase().trim().replace(" ", "");
            String[] functionalIdentifierNodeArray = functionalIdentifier.split("\\.");
            String[] userActionNodeArray  = userAction.split("\\.");
            
            for (int i=functionalIdentifierNodeArray.length; i>0; i--) 
            {
                String functionalIdentifier_resource = functionalIdentifierNodeArray[0];
                for (int i2=1; i2<i; i2++) 
                {
                    functionalIdentifier_resource += "." + functionalIdentifierNodeArray[i2];                
                }
                
                boolean lastnode = false;
                for(int j=userActionNodeArray.length; j >0; j--)
                {
                    String userAction_resource = userActionNodeArray[j-1];
                    if(i == functionalIdentifierNodeArray.length)
                    {
                        lastnode = true;                    
                        securityResourcesMap.put(functionalIdentifier_resource+"."+userAction_resource,functionalIdentifier_resource+"."+userAction_resource);
                    }
                    else
                        lastnode = false;
                }
                
                if(!lastnode) 
                {   
                    securityResourcesMap.put(functionalIdentifier_resource,functionalIdentifier_resource);
                }
            }
         }
	}

    
	private String getsecurityResourcesFile() {
		return getRootDir() +File.separator+ "securityResources.CSV";
		
	}

	
	/**
     **/
    private void buildMap() throws IOException, ParserConfigurationException, SAXException {
        
        if (securityResourcesMap != null)
            return;
        
        // Build map from navigationItems file.
        String securityResourcesFile = getsecurityResourcesFile();
        File f = new File(securityResourcesFile);

        // if file doesn't exist, then build the map.
        securityResourcesMap = new HashMap<String, String>();
        if (f.exists()) {
            BufferedReader bufRdr = null;
            try {                
                bufRdr  = new BufferedReader(new FileReader(f));                
                buildMap(bufRdr);
            } finally {
                if (bufRdr != null)
                    bufRdr.close();
            }
        }
    }

    /**
     * Build a map from the given xml document.
     * @throws IOException 
     */
    private void buildMap(BufferedReader bufRdr) throws IOException {
        
        String line = null;
        
         
        //read each line of text file
        while((line = bufRdr.readLine()) != null)
        {
            StringTokenizer st = new StringTokenizer(line,",");
            while (st.hasMoreTokens())
            {
                String nextToken = st.nextToken();
                securityResourcesMap.put(nextToken,nextToken);
            }
            
        }
         
        //close the file
        bufRdr.close(); 
    }
    


	/**
	 * This saves the map information to the file system. This should be called
	 * from OtaCodeGenerator.finish()
	 */
	public void saveMap() throws IOException, TargetExistsException {

		String templateName = "securityResources";

		TemplateEditor template = new TemplateEditor();
		template.setTemplate(getTemplateDir(), templateName);
		template.replace("securityResourcesMap", securityResourcesMap);
        
		String securityResourcesFile = getsecurityResourcesFile();
		System.out.println(securityResourcesFile);
		File f = new File(securityResourcesFile);
		template.save(f, true);
	}

}
