package com.csc.fsg.life.tools.daogen.entity;

public class PackageEntity
    extends Entity 
{
    public PackageEntity(String packageName) 
    {
        this.entityType = new EntityType("Package");
        this.name = packageName;
    }

    public String getOutputToCreateClass() 
    {
        return "package " + this.name.toString() + ";" +  EntityConstants.NEW_LINE;
    }
}