package com.csc.fsg.life.security.authorization;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.csc.fsg.life.exceptions.WrapperException;
import com.sun.xacml.PDPConfig;
import com.sun.xacml.ParsingException;
import com.sun.xacml.attr.AttributeFactory;
import com.sun.xacml.attr.BaseAttributeFactory;
import com.sun.xacml.attr.StandardAttributeFactory;
import com.sun.xacml.combine.BaseCombiningAlgFactory;
import com.sun.xacml.combine.CombiningAlgFactory;
import com.sun.xacml.combine.StandardCombiningAlgFactory;
import com.sun.xacml.cond.BaseFunctionFactory;
import com.sun.xacml.cond.BasicFunctionFactoryProxy;
import com.sun.xacml.cond.FunctionFactory;
import com.sun.xacml.cond.FunctionFactoryProxy;
import com.sun.xacml.cond.StandardFunctionFactory;
import com.sun.xacml.finder.AttributeFinder;
import com.sun.xacml.finder.AttributeFinderModule;
import com.sun.xacml.finder.PolicyFinder;
import com.sun.xacml.finder.ResourceFinder;
import com.sun.xacml.finder.impl.CurrentEnvModule;
import com.sun.xacml.finder.impl.SelectorModule;

/**
   Factory class used to get the PDP configuration.
 */
public class BasePdpConfigFactory
{
    /**
     * Sets the List of modules used this class.
     * Returns  PDP configuration with default attribute factory,combiningAlg factory and function factory proxy.
     * @param roleModule
     * @param permModule
     * @return BasePDPConfiguration
     * @see BasePDPConfiguration
     */
    public static BasePDPConfiguration get(RolePolicyFinderModule roleModule,
        PermissionPolicyFinderModule permModule)
    {
        Set<BasePolicyFinderModule> modules = new HashSet<BasePolicyFinderModule>();
        modules.add(roleModule);
        modules.add(permModule);        
        return get(modules);
    }

    /**
     * Sets the unordered Set of modules used by this class to find policies.
     * Returns  PDP configuration with default attribute factory,combiningAlg factory and function factory proxy.
     * @param finderModules
     * @return BasePDPConfiguration 
     */
    public static BasePDPConfiguration get(Set<BasePolicyFinderModule> finderModules)
    {
        PolicyFinder finder = new PolicyFinder();

        finder.setModules(finderModules);

        return get(finder);
    }

    /**
     * Returns  PDP configuration with default attribute factory,combiningAlg factory and function factory proxy.
     * @param rolePolicies
     * @param permPolicies
     */
    public static BasePDPConfiguration get(String[] rolePolicies, String[] permPolicies)
    {
        return get(getPolicyFinder(rolePolicies, permPolicies));
    }

    /**
     * Returns  PDP configuration with default attribute factory,combiningAlg factory and function factory proxyp.
     * @param policyFinder
     * @return BasePDPConfiguration
     */
    public static BasePDPConfiguration get(PolicyFinder policyFinder)
    {
        try
        {
            BasePDPConfiguration config = new BasePDPConfiguration();

            PDPConfig pdpConfig = new PDPConfig(getAttrFinder(), policyFinder, new ResourceFinder());
            config.setDefaultPDPConfig(pdpConfig);

            Map stdDatatypes = StandardAttributeFactory.getFactory().getStandardDatatypes();
            AttributeFactory attrFactory = new BaseAttributeFactory(stdDatatypes);
            config.setDefaultAttributeFactory(attrFactory);

            Set stdAlgs = StandardCombiningAlgFactory.getFactory().getStandardAlgorithms();
            CombiningAlgFactory cmbAlgFactory = new BaseCombiningAlgFactory(stdAlgs);
            config.setDefaultCombiningFactory(cmbAlgFactory);

            HashMap<String,Object> pdpConfigMap = new HashMap<String,Object>();
            pdpConfigMap.put("basePDP", pdpConfig);
            config.setPdpConfigMap(pdpConfigMap);

            HashMap<String,Object> attrMap = new HashMap<String,Object>();
            attrMap.put("attributeMap", attrFactory);
            config.setAttributeMap(attrMap);

            HashMap<String,Object> cmbMap = new HashMap<String,Object>();
            attrMap.put("combiningMap", cmbAlgFactory);
            config.setCombiningMap(cmbMap);

            HashMap<String,Object> funcMap = new HashMap<String,Object>();
            attrMap.put("functionMap", getFunctionFactory());
            config.setFunctionMap(funcMap);

            return config;
        }
        catch (ParsingException e)
        {
            throw WrapperException.wrap(e);
        }
    }


    /**
     * Returns the default function factory proxy
     * @return FunctionFactoryProxy
     */
    private static FunctionFactoryProxy getFunctionFactory()
    {
        Set stdGenFuncs = StandardFunctionFactory.getGeneralFactory().getStandardFunctions();
        Map stdAbsGenFuncs = StandardFunctionFactory.getGeneralFactory().getStandardAbstractFunctions();
        FunctionFactory genFactory = new BaseFunctionFactory(stdGenFuncs, stdAbsGenFuncs);

        Set stdCondFuncs = StandardFunctionFactory.getConditionFactory().getStandardFunctions();
        Map stdAbsCondFuncs = StandardFunctionFactory.getConditionFactory().getStandardAbstractFunctions();
        FunctionFactory condFactory = new BaseFunctionFactory(genFactory, stdCondFuncs,
            stdAbsCondFuncs);
        condFactory.addFunction(new TimeInRangeFunction());

        Set stdTargetFuncs = StandardFunctionFactory.getTargetFactory().getStandardFunctions();
        Map stdAbsTargetFuncs = StandardFunctionFactory.getTargetFactory().getStandardAbstractFunctions();
        FunctionFactory targetFactory = new BaseFunctionFactory(condFactory, stdTargetFuncs,
            stdAbsTargetFuncs);

        FunctionFactoryProxy funcFactory = new BasicFunctionFactoryProxy(targetFactory,
            condFactory, genFactory);

        return funcFactory;
    }

    /**
     * Returns the PolicyFinder that was configured.
     * @param rolePolicies
     * @param permissionPolicies
     */
    private static PolicyFinder getPolicyFinder(String[] rolePolicies, String[] permissionPolicies)
    {
        PolicyFinder finder = new PolicyFinder();
        Set<BasePolicyFinderModule> set = new HashSet<BasePolicyFinderModule>();
        set.add(new RolePolicyFinderModule(rolePolicies));
        set.add(new PermissionPolicyFinderModule(permissionPolicies));

        finder.setModules(set);
        return finder;
    }
    
    /**
     * Returns the AttributeFinder that was configured.
     * @return AttributeFinder
     */
    private static AttributeFinder getAttrFinder()
    {
        AttributeFinder attrFinder = new AttributeFinder();
        List<AttributeFinderModule> list = new ArrayList<AttributeFinderModule>();
        list.add(new CurrentEnvModule());
        list.add(new SelectorModule());

        attrFinder.setModules(list);
        return attrFinder;
    }
}
