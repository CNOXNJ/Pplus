package com.csc.fsg.life.tools.daogen.entity;

import java.util.ArrayList;

public class ClassEntity
    extends Entity 
{
    public ArrayList<Entity> entities;
    public CommentEntity comment;
    public String parentClass;
    public String[] interfaces;
    
    public ClassEntity(String className) 
    {
        this.entityType = new EntityType("Class");
        this.name = className;
        this.entities = new ArrayList<Entity>();
    }
    
    public ClassEntity(String className, 
                       String parentClass) 
    {
        this.entityType = new EntityType("Class");
        this.name = className;
        this.parentClass = parentClass;
        this.entities = new ArrayList<Entity>();
    }
    
    public ClassEntity(String className, 
                       String parentClass, 
                       String[] interfaces) 
    {
        this.entityType = new EntityType("Class");
        this.name = className;
        this.parentClass = parentClass;
        this.interfaces = interfaces;
        this.entities = new ArrayList<Entity>();
    }
    
    
    public void addComment(CommentEntity comment) 
    {
        this.comment = comment;
    }
    
    public void addEntity(Entity entity) 
    {
        this.entities.add(entity);
    }
    
    public void addEntities(ArrayList<FieldEntity> entities) 
    {
        this.entities.addAll(entities);
    }
    
    public String getOutputToCreateClass() 
    {
        StringBuffer buffer = new StringBuffer();
        ArrayList<Entity> list = null;
        int size = 0;
        //get package
        list = this.getEntities(new EntityType("Package"));
        if (list.size() != 0) {
            Entity packageEntity = list.get(0);
            buffer.append(packageEntity.getOutputToCreateClass());
        }
        //add emptyLine
        buffer.append( EntityConstants.NEW_LINE );
        
        //get all imports
        list = this.getEntities(new EntityType("Import"));
        size = list.size ();
        for (int i=0; i<size; i++) {
            Entity entity = list.get(i);
            buffer.append(entity.getOutputToCreateClass());
        }
        //add emptyLine
        buffer.append(EntityConstants.NEW_LINE);
        
        //add comment
        if (this.comment != null)
            buffer.append(this.comment.getOutputToCreateClass());
        
        //add class start line
        String extendsDeclaration = new String();
        
        if (parentClass != null) {
            extendsDeclaration = " extends " + parentClass;
        }
        
        String implementsDeclaration = new String();
        if ((interfaces != null)
        &&  (interfaces.length > 0)) {
            implementsDeclaration = " implements ";
            for (int i=0; i<interfaces.length; i++) {
                if (i == 0) {
                    implementsDeclaration += interfaces[i];
                }
                else {
                    implementsDeclaration += " , " + interfaces[i];
                }
            }
        }
        
        String classdeclare = "public class " + this.name + extendsDeclaration  + implementsDeclaration + " { " + EntityConstants.NEW_LINE;
        buffer.append(classdeclare);
        
        //add emptyLine
        buffer.append( EntityConstants.NEW_LINE );
        
        //put all fields
        list = this.getEntities(new EntityType("Field"));
        StringBuffer getSetBuffer = new StringBuffer();
        size = list.size ();
        for (int i=0; i<size; i++) {
            Entity entity = list.get(i);
            buffer.append(entity.getOutputToObjects());
            getSetBuffer.append(entity.getOutputToGetterSetter());
            if (i != size-1)
                getSetBuffer.append(EntityConstants.NEW_LINE);
        }
        //add emptyLine
        buffer.append( EntityConstants.NEW_LINE );
        
        //add getter and setter code
        buffer.append(getSetBuffer.toString());
        
        //put methods
        list = this.getEntities(new EntityType("Method"));
        size = list.size();
        for (int i=0; i<size; i++) {
            Entity entity = list.get(i);
            buffer.append(entity.getOutputToCreateClass());
            if (i != size-1)
                buffer.append(EntityConstants.NEW_LINE);
        }
        
        //end class
        buffer.append("}");
        
        return buffer.toString();
    }
    
    public ArrayList<Entity> getEntities(EntityType type) 
    {
        ArrayList<Entity> list = new ArrayList<Entity>();
        int size = this.entities.size();
        for (int i=0; i<size; i++) {
            Entity entity = this.entities.get(i);
            if (entity.entityType.equals(type))
                list.add(entity);
        }
        return list;
    }
}