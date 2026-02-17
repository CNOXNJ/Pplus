package com.csc.fsg.life.security.authorization;

import java.io.*;
import java.net.URI;
import java.util.*;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xml.sax.ErrorHandler;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

import com.csc.fsg.life.exceptions.WrapperException;
import com.sun.xacml.AbstractPolicy;
import com.sun.xacml.Indenter;
import com.sun.xacml.Policy;
import com.sun.xacml.PolicySet;
import com.sun.xacml.finder.PolicyFinder;
import com.sun.xacml.finder.PolicyFinderModule;
import com.sun.xacml.finder.PolicyFinderResult;

/**
 * The <code>BasePolicyFinderModule</code> is base Finder Module to load and cache XACML Policies and files.
 */
public class BasePolicyFinderModule extends PolicyFinderModule implements ErrorHandler
{
    /**
     * The property which is used to specify the schema file to validate against (if any).
     */
    public static final String POLICY_SCHEMA_PROPERTY = "com.sun.xacml.PolicySchema";
	
	/** 
	 * Constant for URL for the JAXP schema language.
	 */
    public static final String JAXP_SCHEMA_LANGUAGE = "http://java.sun.com/xml/jaxp/properties/schemaLanguage";

	/** 
	 * Constant for the URL for the XML schema.
	 */ 
    public static final String W3C_XML_SCHEMA = "http://www.w3.org/2001/XMLSchema";

	/** 
	 * Constant for the URL for the JAXP schema source.
	 */
    public static final String JAXP_SCHEMA_SOURCE = "http://java.sun.com/xml/jaxp/properties/schemaSource";

    private static Log logger = LogFactory.getLog(BasePolicyFinderModule.class);

    /**
     * The finder that is using this module.
     */
    protected PolicyFinder finder;

    /**
     * The schema file
     */
    protected File schemaFile;

    /**
     * The directory (repository ) for project specific policy files
     */
    protected String directory;
    
    /**
     * The base URI to be used to load policy repository
     */
    protected String baseURI;

    /**
     * The list of policy files to load
     */
    protected String[] _source;
    
    /**
     * indicator to determine if the policies fields are reloaded when changed
     */
    protected boolean _autoReload;

    /**
     * list of keys , used for caching  
     */
    protected Set<Object> keySet = new HashSet<Object>();
    
    /**
     * list of cached files
     */
    protected HashMap<Object, File> cacheFiles;
    
    /**
     * list of cached policies
     */
    protected HashMap<Object, AbstractPolicy> cachePolicies;
    /**
     * map of all Policy files being loaded  
     */
    protected HashMap<String, File> policyIdFileMap = new HashMap<String, File>();
    
    /**
     * map of all policcyid's
     */
    protected HashMap<String, AbstractPolicy> policyIdPolicyMap = new HashMap<String, AbstractPolicy>();

    /**
     * Default Constructor which initialize the role files cache and policy cache.<br>
     * and retrieves the schema file to validate policies against from the POLICY_SCHEMA_PROPERTY.
     * If the retrieved property is null, then no schema validation will occur.
     */
    public BasePolicyFinderModule(String baseURI, String directory)
    {
        this.baseURI = baseURI;
        this.directory = directory;
        _autoReload = true;

        initialize();
    }

    /**
     * Constructor which takes array of policy files to be loaded.
     *  
     * @param source
     */
    public BasePolicyFinderModule(String[] source)
    {
        _source = source;

        initialize();
    }

    /**
     * Initializes the file and policy maps
     */
    private void initialize()
    {
        cacheFiles = new HashMap<Object, File>();
        cachePolicies = new HashMap<Object, AbstractPolicy>();

        // String schemaName = System.getProperty(POLICY_SCHEMA_PROPERTY);
        String schemaName = null;

        if (schemaName == null)
            schemaFile = null;
        else
            schemaFile = new File(schemaName);
    }

    /* (non-Javadoc)
     * @see com.sun.xacml.finder.PolicyFinderModule#init(com.sun.xacml.finder.PolicyFinder)
     */
    public void init(PolicyFinder finder)
    {
        this.finder = finder;

        if (_source == null)
            loadPoliciesFromDir();
        else
            loadPoliciesFromStream();
    }

    private void loadPoliciesFromStream()
    {
        for (int i = 0; i < _source.length; i++)
        {
            InputStream stream = new BufferedInputStream(new ByteArrayInputStream(
                _source[i].getBytes()));

            AbstractPolicy policy = loadPolicy(stream, finder, schemaFile, this);

            Integer idx = new Integer(i);
            keySet.add(idx);
            cachePolicies.put(idx, policy);
        }
    }

    private void loadPoliciesFromDir()
    {
        URI uri = null;
        try {
            uri = new URI(baseURI + directory);
            // if we have directory then walk through directory structure and
            if (uri != null) {
// SHK 07/18/2013 136543
            	if (!baseURI.equals("off")) {
// SHK 07/18/2013 136543
            	File file = new File(uri);
                loadFiles(finder, file);
// SHK 07/18/2013 136543
            	}
// SHK 07/18/2013 136543
            }
        } catch (Exception e) {
            throw WrapperException.wrap(e, e.getMessage(), uri.getPath());
        }
    }

    /**
     * Walk through Roles Policy Directory defined in configuration file<br>
     * Caches Roles Files and Roles Policies
     * 
     * @see #loadPolicy(InputStream stream, PolicyFinder finder, File schemaFile, ErrorHandler handler)
     * @param finder
     *            a PolicyFinder used to help in instantiating PolicySets
     * @param file
     *            the File or Directory for Role Policies
     * @throws FileNotFoundException
     */
    public void loadFiles(PolicyFinder finder, File file) throws FileNotFoundException
    {
        if (file.isDirectory()) {
            String[] files = file.list();
            for (int i = 0; i < files.length; i++) {
                File f = new File(file.getAbsolutePath() + File.separator + files[i]);
                if (f.isDirectory())
                    loadFiles(finder, f);
                else {
                    // read file name and load the policy
                    Object key = buildCacheKey(f);
                    cacheFiles.put(key, f);
                    keySet.add(key);
                    AbstractPolicy policy = loadPolicy(new FileInputStream(f), finder, schemaFile,
                        this);
                    if (policy != null)
                        cachePolicies.put(key, policy);
                }
            }
        }
        else {
            // read file name and load the policy
            Object key = buildCacheKey(file);
            cacheFiles.put(key, file);
            keySet.add(key);
            AbstractPolicy policy = loadPolicy(new FileInputStream(file), finder, schemaFile, this);
            if (policy != null)
                cachePolicies.put(key, policy);
        }
    }

    private Object buildCacheKey(File f)
    {
        return f.getName() + "#" + new Long(f.lastModified());
    }

    /**
     * Loads a policy from the specified filename, using the specified <code>PolicyFinder</code>
     * to help with instantiating PolicySets, and using the specified input as the schema file to
     * validate policies against. If schema validation is not desired, a null value should be used
     * for schemaFile
     * 
     * @param stream
     *            the file to load the policy from
     * @param finder
     *            a PolicyFinder used to help in instantiating PolicySets
     * @param schemaFile
     *            the schema file to validate policies against, or null if schema validation is not
     *            desired
     * @param handler
     *            an error handler used to print warnings and errors during parsing
     * @return a (potentially schema-validated) policy associated with the specified filename, or
     *         null if there was an error
     */
    public static AbstractPolicy loadPolicy(InputStream stream, PolicyFinder finder,
        File schemaFile, ErrorHandler handler)
    {
        try
        {
            // create the factory
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            factory.setIgnoringComments(true);

            DocumentBuilder db = null;

            // as of 1.2, we always are name space aware
            factory.setNamespaceAware(true);

            // set the factory to work the way the system requires
            if (schemaFile == null) {
                // we're not doing any validation
                factory.setValidating(false);

                db = factory.newDocumentBuilder();
            }
            else {
                // we're using a validating parser
                factory.setValidating(true);

                factory.setAttribute(JAXP_SCHEMA_LANGUAGE, W3C_XML_SCHEMA);
                factory.setAttribute(JAXP_SCHEMA_SOURCE, schemaFile);

                db = factory.newDocumentBuilder();
                db.setErrorHandler(handler);
            }

            // try to load the policy file
            Document doc = db.parse(stream);

            // handle the policy, if it's a known type
            Element root = doc.getDocumentElement();
            String name = root.getTagName();

            if (name.equals("Policy")) {
                return Policy.getInstance(root);
            }
            else if (name.equals("PolicySet")) {
                return PolicySet.getInstance(root, finder);
            }
            else {
                // this isn't a root type that we know how to handle
                throw new Exception("Unknown root document type: " + name);
            }

        } catch (Exception e) {
            if (logger.isWarnEnabled())
                logger.warn("Error reading policy from stream " + stream, e);
        }

        // a default fall-through in the case of an error
        return null;
    }

    /**
     * Finds applicable policy for a id reference defined in matched role policy found by <br>
     * 
     * @see RolePolicyFinderModule
     *      <p>
     *      Walks through all the permission policies and recursively in each policy to find the
     *      policy or policySet for given id reference
     * @param idReference
     *            an identifier specifying some policy
     * @param type
     *            type of reference (policy or policySet) as identified by the fields in
     *            <code>PolicyReference</code>
     * @return the result of looking for the referenced policy
     */
    public PolicyFinderResult findPolicy(URI idReference, int type)
    {
        // check if any of the permission policy files is changed
        if (_autoReload)
            checkPoliciesForChange();
        AbstractPolicy policy = null;
        for (Iterator<Object> i = keySet.iterator(); i.hasNext();) {
            try {
            	Object cacheKey = i.next();
                policy = cachePolicies.get(cacheKey);
                if (policy.getId().equals(idReference)) {
                    // use the current key to get file associated with this policy and store the
                    // policy a nf file
                    // polisteSetFile map
                    policyIdFileMap.put(policy.getId().toASCIIString(),
                        cacheFiles.get(cacheKey));
                    policyIdPolicyMap.put(policy.getId().toASCIIString(), policy);
                    return new PolicyFinderResult(policy);
                }

                // create instance of policy visitor
                XacmlPolicyVisitor xacmlPolicyVisitor = new XacmlPolicyVisitor();
                // visit each children of given policy
                xacmlPolicyVisitor.visit(policy, idReference);

                // if policy is found with given id reference then return
                // matched policy
                if (xacmlPolicyVisitor.isMatchPolicy()) {
                    AbstractPolicy matchPolicy = xacmlPolicyVisitor.getMatchPolicySet();
                    // use the current key to get file associated with this policy and store the
                    // policy nf file
                    // polisteSetFile map
                    policyIdFileMap.put(matchPolicy.getId().toASCIIString(),
                        cacheFiles.get(cacheKey));
                    policyIdPolicyMap.put(matchPolicy.getId().toASCIIString(), policy);
                    // idReferencedPolicies.add(matchPolicy);
                    return new PolicyFinderResult(matchPolicy);
                }
            } catch (Exception e) {
                throw WrapperException.wrap(e);
            }
        }
        AbstractPolicy noPolicy = null;
        return new PolicyFinderResult(noPolicy);
    }

    /**
     * Walks through the cached keys ( Last Modified date for a file ) <br>
     * updates the cache for role files and policies if the file is modified since last cache<br>
     * Also updates the cached Keys
     * 
     * @throws FileNotFoundException
     */
    protected void checkPoliciesForChange()
    {
        HashMap<Object, Object> keyIndexWithNewkey = new HashMap<Object, Object>();

        for (Iterator<Object> i = keySet.iterator(); i.hasNext();) {
        	Object cacheKey = i.next();
            File f = cacheFiles.get(cacheKey);
            Long lastModified = new Long(f.lastModified());
            if (!lastModified.equals(lastModified(cacheKey))) {
                try {
                    // fetch the policy again
                    AbstractPolicy policy = loadPolicy(new FileInputStream(f), finder, schemaFile, this);

                    // remove from cache
                    cacheFiles.remove(cacheKey);
                    cachePolicies.remove(cacheKey);
                    
                    // update the fileCache and Policy cache
                    Object newKey = buildCacheKey(f);
                    cacheFiles.put(newKey, f);
                    cachePolicies.put(newKey, policy);

                    // add key index and new key to the
                    keyIndexWithNewkey.put(cacheKey, newKey);
                }
                catch (FileNotFoundException e) {
                	logger.error("Unable to locate file: " + f, e);
                    throw WrapperException.wrap(e, "Unable to locate file: " + f);
                }
            }
        }

        // update cacheSet 
        Set entries = keyIndexWithNewkey.entrySet();
        for (Iterator iter = entries.iterator(); iter.hasNext();) {
            Map.Entry entry = (Map.Entry) iter.next();
            Object oldKey = entry.getKey();
            Object newKey = entry.getValue();            
            keySet.remove(oldKey);
            keySet.add(newKey);
        }

    }

    private Long lastModified(Object key)
    {
        return new Long(key.toString().split("#")[1]);
    }

    /**
     * Indicates whether this module supports finding policies based on a request (target matching).
     * Since this module does support finding policies based on requests, it returns true.
     * 
     * @return true, since finding policies based on requests is supported
     */
    public boolean isRequestSupported()
    {
        return true;
    }

    // SAX Error Handler methods ==========================

    /**
     * Standard handler routine for the XML parsing.
     * 
     * @param exception
     *            information on what caused the problem
     */
    public void warning(SAXParseException exception)
    {
        if (logger.isWarnEnabled())
            logger.warn("Warning on line " + exception.getLineNumber() + ": "
                + exception.getMessage());
    }

    /**
     * Standard handler routine for the XML parsing.
     * 
     * @param exception
     *            information on what caused the problem
     * @throws SAXException
     *             always to halt parsing on errors
     */
    public void error(SAXParseException exception) throws SAXException
    {
        if (logger.isWarnEnabled())
            logger.warn("Error on line " + exception.getLineNumber() + ": "
                + exception.getMessage() + " ... " + "Policy will not be available");

        throw new SAXException("error parsing policy");
    }

    /**
     * Standard handler routine for the XML parsing.
     * 
     * @param exception
     *            information on what caused the problem
     * @throws SAXException
     *             always to halt parsing on errors
     */
    public void fatalError(SAXParseException exception) throws SAXException
    {
        if (logger.isWarnEnabled())
            logger.warn("Fatal error on line " + exception.getLineNumber() + ": "
                + exception.getMessage() + " ... " + "Policy will not be available");

        throw new SAXException("fatal error parsing policy");
    }
    
    /**
     * Utility method to read a policy file and return as a string 
     * @param path
     * @return a policy file as a string
     * @throws Exception
     */
    public static String fileAsString(String path) throws Exception
    {
        StringBuffer buf = new StringBuffer();
        File file = new File(path);
        BufferedInputStream bis = new BufferedInputStream(new FileInputStream(file));

        int chr = bis.read();
        while (chr > -1) {
            buf.append((char) chr);
            chr = bis.read();
        }

        bis.close();
        return buf.toString();
    }

    /**
     * Utility method to create String array of cached policy files 
     * @param format
     * @return a string array of policy files
     */
    public String[] policiesAsStringArray(boolean format)
    {
        List<String> policies = new ArrayList<String>();
        
        for (Iterator<Object> itr = cachePolicies.keySet().iterator(); itr.hasNext();) {
            AbstractPolicy policy = cachePolicies.get(itr.next());
            
            ByteArrayOutputStream baos = new ByteArrayOutputStream();

            if (format)
                policy.encode(baos, new Indenter());
            else
                policy.encode(baos);

            policies.add(baos.toString());
            
            try {
                baos.flush();
                baos.close();
            } catch (IOException e) {
                logger.info(e.toString()); // Log and ignore
            }
        }
        
        return (String[]) policies.toArray(new String[policies.size()]);
    }
}
