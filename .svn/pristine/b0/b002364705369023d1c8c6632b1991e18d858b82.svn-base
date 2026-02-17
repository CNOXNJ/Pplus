package com.csc.fsg.life.security.authorization;

import java.io.File;
import java.net.URI;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.xml.sax.ErrorHandler;

import com.sun.xacml.AbstractPolicy;
import com.sun.xacml.Indenter;
import com.sun.xacml.finder.PolicyFinder;

/**
 * Finder Module to Load and caches Permission Policies.
 * <p>
 * Loading of this module depends how it is defined in the configuration file.
 * <p>
 * For basePDP implementation this module will always load after the RolePolicyFinder Module.
 * 
 * @see com.csc.fsg.life.security.authorization.RolePolicyFinderModule <br>
 *      <p>
 *      It is important to make sure that the roles and permission policies are stored in different
 *      directory.
 */
public class PermissionPolicyFinderModule extends BasePolicyFinderModule implements ErrorHandler
{
	private static Log logger = LogFactory.getLog(PermissionPolicyFinderModule.class);

    /**
     * Default Constructor which intialize the permission files cache and policy cache.<br>
     * and retrieves the schema file to validate policies against from the POLICY_SCHEMA_PROPERTY.
     * If the retrieved property is null, then no schema validation will occur.     
     * @param baseURI
     * @param directory
     */
    public PermissionPolicyFinderModule(String baseURI, String directory)
    {
        super(baseURI, directory);
    }

    /**
     * Contructor , takes list of policy files to be loaded. 
     * @param source 
     */
    public PermissionPolicyFinderModule(String[] source)
    {
        super(source);
    }

    /**
     * Always return true, since this class supports references.
     * 
     * @return true
     */
    public boolean isIdReferenceSupported()
    {
        return true;
    }

    /**
     * Retruns a policy file Object for given policyId. 
     * @param policyId 
     */
    public File getFileObjectForPolicyId(String policyId)
    {
        return policyIdFileMap.get(policyId);
    }

    /**
     * Gets a policy from policy Map for given policy ID
     * @param policyId 
     */
    public AbstractPolicy getPolicyObjectForPolicyId(String policyId)
    {
        return policyIdPolicyMap.get(policyId);
    }

    /**
     * main method to unit test
     * @param args
     * @throws Exception
     */
    public static void main(String[] args) throws Exception
    {
        testFinderWithSource();
    }

    private static void testFinderWithSource() throws Exception
    {
        String[] streams = new String[2];
        streams[0] = fileAsString("C:/Projects/Security/workspace/avmWeb/webApplication/repository/PW/PermissionPolicySets/PPSEmployee.xml");
        streams[1] = fileAsString("C:/Projects/Security/workspace/avmWeb/webApplication/repository/PW/PermissionPolicySets/PPSManager.xml");

        PermissionPolicyFinderModule finder = new PermissionPolicyFinderModule(streams);
        finder.init(new PolicyFinder());

        URI id = new URI("BASE:WIZ:Permissions:specifically:for:the:employee:role");
        finder.findPolicy(id, 0).getPolicy().encode(System.out, new Indenter());

        id = new URI("Permissions:specifically:for:the:manager:role");
        finder.findPolicy(id, 0).getPolicy().encode(System.out, new Indenter());
    }
}
