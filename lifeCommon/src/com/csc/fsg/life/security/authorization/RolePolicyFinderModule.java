package com.csc.fsg.life.security.authorization;

import java.net.URI;
import java.util.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.xml.sax.ErrorHandler;

import com.csc.fsg.life.exceptions.WrapperException;
import com.sun.xacml.AbstractPolicy;
import com.sun.xacml.EvaluationCtx;
import com.sun.xacml.Indenter;
import com.sun.xacml.MatchResult;
import com.sun.xacml.ctx.Status;
import com.sun.xacml.finder.PolicyFinder;
import com.sun.xacml.finder.PolicyFinderResult;

/**
 * Finder Module to load and chache Role Policies and files.
 * <p>
 * Loading of this module depends how it is defined in the configuration file.
 * <p>
 * For basePDP implementation this module will always load before the Permission Finder Module
 * 
 * @see com.csc.fsg.life.security.authorization.PermissionPolicyFinderModule
 *      <p>
 *      It is important to make sure that the roles and permission policies are stored in different
 *      directory.
 */
public class RolePolicyFinderModule extends BasePolicyFinderModule implements ErrorHandler
{
	private static Log logger = LogFactory.getLog(RolePolicyFinderModule.class);

    /**
     * Default Constructor which intialize the role files cache and policy cache.<br>
     * and retrieves the schema file to validate policies against from the POLICY_SCHEMA_PROPERTY.
     * If the retrieved property is null, then no schema validation will occur.
     */
    public RolePolicyFinderModule(String baseURI, String directory)
    {
        super(baseURI, directory);
    }

    /**
     * Contructor , takes list of policy files to be loaded.
     * @param source
     */
    public RolePolicyFinderModule(String[] source)
    {
        super(source);
    }

    /**
     * Finds a policy based on a request's context. This may involve using the request data as
     * indexing data to lookup a policy. This will always do a Target match to make sure that the
     * given policy applies. If more than one applicable policy is found, this will return an error.
     * NOTE: this is basically just a subset of the OnlyOneApplicable Policy Combining Alg that
     * skips the evaluation step. See comments in there for details on this algorithm.
     * 
     * @param context
     *            the representation of the request data
     * @return the result of trying to find an applicable policy
     */
    public PolicyFinderResult findPolicy(EvaluationCtx context)
    {
        AbstractPolicy selectedPolicy = null;
        // check if the policies are changed if changed then update the set
        if (_autoReload)
            checkPoliciesForChange();

        for (Iterator<Object> i = keySet.iterator(); i.hasNext();)
        {
            try
            {
            	Object cacheKey = i.next();
                AbstractPolicy policy = cachePolicies.get(cacheKey);
                // see if we match
                MatchResult match = policy.match(context);
                int result = match.getResult();

                // if there was an error, we stop right away
                if (result == MatchResult.INDETERMINATE)
                    return new PolicyFinderResult(match.getStatus());

                if (result == MatchResult.MATCH)
                {
                	// if we matched before, this is an error...
                    if (selectedPolicy != null)
                    {
                        ArrayList<String> code = new ArrayList<String>();
                        code.add(Status.STATUS_PROCESSING_ERROR);
                        Status status = new Status(code, "too many applicable top-"
                            + "level policies");
                        return new PolicyFinderResult(status);
                    }

                    // ...otherwise remember this policy
                    selectedPolicy = policy;
// SHK
                	// force this to not return a duplicate for AVM doubly-linked list
                	return new PolicyFinderResult(selectedPolicy);
// SHK
                }
            }
            catch (Exception e)
            {
                throw WrapperException.wrap(e);
            }
        }

        // if we found a policy, return it, otherwise we're N/A
        if (selectedPolicy != null)
            return new PolicyFinderResult(selectedPolicy);

        return new PolicyFinderResult();
    }

    /**
     * Returns the cache roles policies value.
     */
    public HashMap<Object, AbstractPolicy> getCacheRolesPolicies()
    {
        return cachePolicies;
    }

    private static void testFinderWithSource() throws Exception
    {
        String[] streams = new String[2];
        streams[0] = fileAsString("C:/Projects/Security/workspace/avmWeb/webApplication/repository/PW/RolePolicySets/RPSEmployee.xml");
        streams[1] = fileAsString("C:/Projects/Security/workspace/avmWeb/webApplication/repository/PW/RolePolicySets/RPSManager.xml");

        RolePolicyFinderModule finder = new RolePolicyFinderModule(streams);
        finder.init(new PolicyFinder());

        URI id = new URI("RPS:employee:role");
        finder.findPolicy(id, 0).getPolicy().encode(System.out, new Indenter());

        id = new URI("RPS:manager:role");
        finder.findPolicy(id, 0).getPolicy().encode(System.out, new Indenter());
    }
}
