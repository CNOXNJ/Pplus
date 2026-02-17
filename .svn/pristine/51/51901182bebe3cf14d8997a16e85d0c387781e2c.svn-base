package com.csc.fsg.life.common.config;

import org.springframework.beans.factory.xml.NamespaceHandlerSupport;

public class ConfigNamespaceHandler extends NamespaceHandlerSupport {
    
    public void init() 
    {
        registerBeanDefinitionParser("environment", new EnvironmentBeanDefinitionParser());
    }
}
