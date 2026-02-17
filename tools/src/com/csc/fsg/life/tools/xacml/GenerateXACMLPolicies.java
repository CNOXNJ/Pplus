package com.csc.fsg.life.tools.xacml;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import javax.swing.JOptionPane;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.velocity.runtime.resource.loader.ClasspathResourceLoader;
import org.springframework.core.io.FileSystemResourceLoader;

import com.csc.fsg.life.tools.xgen2.common.TargetExistsException;
import com.csc.fsg.life.tools.xgen2.common.TemplateEditor;


/* Modifications: T0120 */
/**
 * The
 * <code> {@link GenerateXACMLPolicies} <code> class creates XACML roles and Policy files by reading the excel workbook<br> 
 *  The spreadsheet contains different sheet for each application with standard permissions and associated roles<br>
 *  This class walks through each sheet in workbook and maps roles to the standard permission.<br>
 *  <p>It also creates files for inquiry and update roles for all the application, <br>
 *  the inquiry and update role are always defined as <h1>application name(sheet name)+inquiry</h1> in the workbook  
 */
public class GenerateXACMLPolicies {
    
    private static final String ROLE_POLICY = "RolePolicySets";
    private static final String PERMISSION_DIR = "PermissionPolicySets";        
    private static String saveDir = "";
    private HashMap<Integer, String> rolesMap = new HashMap<Integer, String>();
    private static final String INQUIRY_ROLE = "inquiry";
    private static final String UPDATE_ROLE = "update";
    private static Set<Object> actionsSet = new HashSet<Object>();
    private static Set<Object> supportedAppsSet = new HashSet<Object>();

    // Map to hold roles with corresponding standard permission
    HashMap<String, Map<String, StandardPermissions>> rolePermissionMap = new HashMap<String, Map<String,StandardPermissions>>();

    public static void main(String[] args) {
        try {
        	
        	if(args.length < 2)
        	{
        		System.out.println("\n");
        		System.out.println("Usage: ");
        		System.out.println(" configDir - config directory Location");
        		System.out.println(" outputDir - output directory location for policy repository");
        		System.exit(1);
        	}
        	
        	String configDir = args[0];
        	String saveDir = args[1];
        	        	
        	File file = new File(configDir+File.separator+"XacmlConfig.xlsx");            
            URL  url = file.toURI().toURL();
            XSSFWorkbook wb = new XSSFWorkbook(url.getFile());
            int noOfSheets = wb.getNumberOfSheets();
            
            //supported actions
            //add new action to properties file
            Properties actionProps = new Properties(); 
            InputStream in = new FileInputStream(new File(configDir+File.separator+"xacmlactions.properties"));
            actionProps.load(in);
            actionsSet = actionProps.keySet();
            
            //supported applications
            Properties spportedApps = new Properties(); 
            InputStream spportedAppsInputStream= new FileInputStream(new File(configDir+File.separator+"supportedapplications.properties"));
            spportedApps.load(spportedAppsInputStream);
            supportedAppsSet = spportedApps.keySet();
            
            //walk through each sheet , based on name of the sheet directory will be created in base dir
            // sheet with name other then application name will be ignored
            for(int i=0; i<noOfSheets; i++ )
            {
                XSSFSheet sheet = wb.getSheetAt(i);
                //will used to create application directory , one sheet for each application 
                String sheetName = wb.getSheetName(i).toUpperCase();
                if (supportedAppsSet.contains(sheetName))
                {                    
                    
                    GenerateXACMLPolicies genXacml = new GenerateXACMLPolicies();
                    
                    //save directory location for files 
                    String applicationSaveDir = saveDir + File.separator + sheetName;
    
                    // create role policy File
                    genXacml.createRolePolicyFile(applicationSaveDir,sheet);
    
                    // read standard permission , roles and permissions
                    LinkedHashMap<String, StandardPermissions> stdPerMap = genXacml.createStandardPermissions(sheet);
                    
                    // create Individual role permission files
                    genXacml.createIndividualRolePolicies(sheetName,applicationSaveDir,stdPerMap);
                    System.out.println("Successfully Generated Policy Files for " + sheetName + " at " + applicationSaveDir);
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void createIndividualRolePolicies(String applicationName , String saveDir,
            HashMap<String, StandardPermissions> stdPerMap) throws Exception {

        Iterator<Map.Entry<Integer, String>> rolesColumnIndexItr = rolesMap.entrySet().iterator();        
        LinkedHashMap<String, StandardPermissions> perWithDecsForAllRoles = new LinkedHashMap<String, StandardPermissions>();
        

        while (rolesColumnIndexItr.hasNext()) {
            
            Map.Entry<Integer, String> entry = rolesColumnIndexItr.next();
            // associate permission for each role for this standard permission
            // by reading the YES,NO (permission) in role columnIndex and this row number
            int rolecolumnIndex = entry.getKey().intValue();
            String role = entry.getValue();            
            Iterator<Map.Entry<String, StandardPermissions>> permissions = stdPerMap.entrySet().iterator();
            LinkedHashMap<String, StandardPermissions> perWithDecision = new LinkedHashMap<String, StandardPermissions>();            
            if(role.equals(applicationName+INQUIRY_ROLE) || role.equals(applicationName+UPDATE_ROLE))
            {
                rolePermissionMap.put(role, perWithDecision);
                continue;
            }
            while(permissions.hasNext())
            {
                Map.Entry<String, StandardPermissions> permission = permissions.next();
                StandardPermissions stdPermission = permission.getValue();
                String resourceId = stdPermission.getResourceId();
                String action = stdPermission.getAction(); 
                StandardPermissions stdPermissionWithDecision = new StandardPermissions(resourceId,action); 
                XSSFRow row = stdPermission.getStdPermissionRowObj();
                if(row != null)
                {
                    XSSFCell decisionCell = row.getCell(rolecolumnIndex);
                    if(decisionCell != null && decisionCell.getStringCellValue().trim().length() > 0)
                    {
                        String decision = decisionCell.getStringCellValue();
                        stdPermissionWithDecision.setDecision(decision);                        
                        perWithDecision.put(resourceId+action, stdPermissionWithDecision);
                        perWithDecsForAllRoles.put(resourceId+action, stdPermissionWithDecision);
                    }
                }
            }
            rolePermissionMap.put(role, perWithDecision);            
        }
        
        //first create allpermit and allDeny for standard permissions that have permissions for all roles
        if(perWithDecsForAllRoles.size() > 0)
        {
            createAllDenyPolicy(saveDir,perWithDecsForAllRoles,applicationName);
            createAllAllowPolicy(saveDir,perWithDecsForAllRoles,applicationName);
        }
        
        //now iterate over the roles permission map and create one policy file for each role
        Iterator<Map.Entry<String, Map<String, StandardPermissions>>> rolePerItr = rolePermissionMap.entrySet().iterator();
        while(rolePerItr.hasNext())
        {   
            
            Map.Entry<String, Map<String, StandardPermissions>> entry = rolePerItr.next();
            String roleId = entry.getKey();
            Map<String, StandardPermissions> perMap = entry.getValue();
            TemplateEditor te = new TemplateEditor();
            
            //use diff template for Inquiry/Update roles
            if(roleId.equalsIgnoreCase(applicationName+INQUIRY_ROLE))
                    te.setTemplate(getTemplateDir(), "InquiryPermissionPolicy");
            else if(roleId.equalsIgnoreCase(applicationName+UPDATE_ROLE))
                    te.setTemplate(getTemplateDir(), "UpdatePermissionPolicy");
            else
                te.setTemplate(getTemplateDir(), "IndPermissionPolicy");
            
            String rolePolicyFileName = PERMISSION_DIR + File.separator + roleId + ".xml";
            te.replace("roleId",roleId);
            te.replace("permissions", perMap);
            te.replace("app", applicationName);
            te.save(saveDir, rolePolicyFileName, true);
        }
        
        
        
    }

    private void createAllAllowPolicy(String saveDir,
            HashMap<String, StandardPermissions> stPerMap, String applicationName) throws IOException,
            Exception {
    	
    	String allPolicyPermitFileName = PERMISSION_DIR  + File.separator + applicationName+"AllPoliciesAllow.xml";
    	
        // create allAllow Policy
        TemplateEditor te = new TemplateEditor();
        te.setTemplate(getTemplateDir(), "AllPoliciesAllow");
        te.replace("permissions", stPerMap);
        te.replace("app", applicationName);
        te.save(saveDir, allPolicyPermitFileName, true);
    }

    
    private void createAllDenyPolicy(String saveDir,
            HashMap<String, StandardPermissions> stPerMap, String applicationName) throws IOException,
            Exception {
    	
    	String allPolicyDenyFileName = PERMISSION_DIR  + File.separator + applicationName+"AllPoliciesDeny.xml";
        // create all deny Policy
        TemplateEditor te = new TemplateEditor();
        te.setTemplate(getTemplateDir(), "AllPoliciesDeny");
        te.replace("permissions", stPerMap);
        te.replace("app", applicationName);
        te.save(saveDir, allPolicyDenyFileName, true);
    }
    
    
    /**
     * walks throught each row reading first column
     * parses the standard permission (functional identifier ) to identify resourceID and Action <br>
     * also establishes the parent and root for a given resource id , i.e if the resource is <b>assetaccount.fees.feepaid<b> <br> 
     * then for resourceId feepaid <b>parent is fees<b> and <b>root is assetaccount<b>
     * create a map of all standard permissions
     * 
     *             
     * @param sheet
     *              Current sheet in the workbook 
     */
    private LinkedHashMap<String, StandardPermissions> createStandardPermissions(XSSFSheet sheet) {
        Iterator<Row> rowIterator = sheet.rowIterator();
        LinkedHashMap<String, StandardPermissions> stPerMap = new LinkedHashMap<String, StandardPermissions>();

        while (rowIterator.hasNext()) {
            XSSFRow row = (XSSFRow) rowIterator.next();
            int rowNum = row.getRowNum();
            if (rowNum > 1) {
                // read first column for funtional identifier
                XSSFCell cell = row.getCell(0);
                if(cell == null)
                    continue;
                String resourceId = cell.getStringCellValue();
                if(resourceId != null && resourceId.trim().length() > 0)
                {
                    String action = null;
                    int actionIndex = resourceId.lastIndexOf('.');
                    if (actionIndex != -1) {
                        action = resourceId.substring(actionIndex + 1, resourceId.length());
    
                        if (!(actionsSet.contains(action)))
                        {
                            action = null;
                        } else {
                            resourceId = resourceId.substring(0, actionIndex);
                        }
                    } else {
                        action = null;
                    }
    
                    // create standard permission object based on resource and action
                    StandardPermissions stdPermissions = new StandardPermissions(
                            resourceId, action);
                    stdPermissions.setStdPermissionRowObj(row);                    
                    stPerMap.put(resourceId+action, stdPermissions);
                }
                else
                    continue;
                
            }
        }
        return stPerMap;
    }

    /**
     * Walks through the first row of current sheet and creates a role map and 
     * creates RPS.xml file <b>RolePolicy File</b> for each application  
     * All role in the spreasheet start with role-
     * 
     * @param saveDir
     *              directory location to save role policy file            
     * @param sheet
     *              Current sheet in the workbook 
     */
    private void createRolePolicyFile(String saveDir,XSSFSheet sheet) throws Exception,
            TargetExistsException, IOException {
    	String applicationName = sheet.getSheetName().toUpperCase();
    	String rolePolicyFileName = ROLE_POLICY + File.separator+ applicationName+ "RPS.xml";
        XSSFRow row1 = sheet.getRow(0);
        Iterator<Cell> cell1 = row1.cellIterator();

        while (cell1.hasNext()) {
            XSSFCell cell = (XSSFCell) cell1.next();
            String cellValue = cell.getStringCellValue();
            // if contains ROLE then it is a role Column
            if (cellValue.toLowerCase().contains("role-")) {
                // create a map of column Index and Role                
                Integer roleColumnNo = new Integer(cell.getColumnIndex());
                String role = cellValue.substring(5, cellValue.length());
                if(role != null && role.trim().length() > 0)
                	rolesMap.put(roleColumnNo, role.trim());
            }
        }

        //
        TemplateEditor te = new TemplateEditor();
        te.setTemplate(getTemplateDir(), "RolesPolicy");
        // String saveFile = ROLE_POLICY;
        te.replace("role", rolesMap);
        te.replace("app", applicationName );
        te.save(saveDir, rolePolicyFileName, true);
    }

    private static List<String> getTemplateDir() {
        List<String> dirs = new ArrayList<String>();
        String templateDir = "com/csc/fsg/life/tools/xacml/templates";
        if (templateDir != null)
            dirs.add(templateDir);
        dirs.add(templateDir);
        return dirs;
    }    
}
