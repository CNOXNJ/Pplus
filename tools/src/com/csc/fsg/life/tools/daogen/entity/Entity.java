package com.csc.fsg.life.tools.daogen.entity;

public abstract class Entity 
{
    public String name;
    public EntityType entityType;
    public StringBuffer content;
    public abstract String getOutputToCreateClass();
    
    public String getOutputToObjects()
    {
        return "";
    }
    
    public String getOutputToGetterSetter()
    {
        return "";
    }
}