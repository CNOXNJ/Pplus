package com.csc.fsg.life.tools.xacml;

import org.apache.poi.xssf.usermodel.XSSFRow;

/* Modifications: T0120 */
public class StandardPermissions {

    private String resourceId;
    private String action;
    private String decision;
    public static final String PERMIT_DECISION = "YES";    
    public static final String DENY_DECISION = "NO";
    private XSSFRow stdPermissionRowObj;

   

    public XSSFRow getStdPermissionRowObj() {
        return stdPermissionRowObj;
    }

    public void setStdPermissionRowObj(XSSFRow stdPermissionRowObj) {
        this.stdPermissionRowObj = stdPermissionRowObj;
    }

    public String getDecision() {
        
        if(decision != null)
        {
            if(decision.equalsIgnoreCase(PERMIT_DECISION))
                return "Permit";
            else if(decision.equalsIgnoreCase(DENY_DECISION))
                return "Deny";
        }        
        return null;
    }

    public void setDecision(String decision) {
        this.decision = decision;
    }

    public StandardPermissions(String resourceId, String action) {
        this.resourceId = resourceId;
        this.action = action;

    }

    public String getResourceId() {
        return resourceId;
    }

    public String getAction() {
        if(action != null)
            return action;
        return "AllFunctions"; 
    }

    public boolean isActionPresent() {
        if (action != null && !action.equals("AllFunctions"))
            return true;
        else
            return false;
    }
    
    public boolean isGeneratePolicyIdRef()
    {
        if(decision != null)
            return true;
        return false;
    }

}
