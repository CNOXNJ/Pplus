package com.csc.fsg.life.tools.daogen.entity;

public class EntityType 
{
    public static String ENTITY_TYPE_FIELD = "Field";
    public static String ENTITY_TYPE_METHOD = "Method";
    public static String ENTITY_TYPE_COMMENT = "Comment";
    public static String ENTITY_TYPE_CLASS = "Class";
    public static String ENTITY_TYPE_PACKAGE = "Package";
    public static String ENTITY_TYPE_IMPORT = "Import";
    public String type;
    
    public EntityType(String entityType) 
    {
        this.type = entityType;
    }
    
    public boolean equals(Object o) 
    {
        if (o instanceof EntityType) {
            EntityType aType = (EntityType) o;
            if (this.type.equals(aType.type))
                return true;
        }
        return false;
    }
}