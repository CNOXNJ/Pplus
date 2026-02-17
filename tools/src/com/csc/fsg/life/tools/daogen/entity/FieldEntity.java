package com.csc.fsg.life.tools.daogen.entity;

import java.util.ArrayList;

public class FieldEntity
    extends Entity 
{
    public ArrayList<MethodEntity> methodEntities;
    public String fieldType;
    public String[] modifiers;
    public CommentEntity comment;
    
    protected boolean isGetSet;
    
    //default is private if get/set else public
    public FieldEntity(String fieldName,
                       String fieldType,
                       boolean isGetSet) 
    {
        this.entityType = new EntityType("Field");
        this.name = fieldName;
        this.methodEntities = new ArrayList<MethodEntity>();
        this.fieldType = fieldType;
        this.isGetSet = isGetSet;
        if (this.isGetSet == true)
            this.modifiers = new String[] {"private"};
        else
            this.modifiers = new String[] {"public"};
            
		this.createAccessMethods();
    }
    
    public FieldEntity(String fieldName,
                       String fieldType,
                       String[] modifiers,
                       boolean isGetSet) 
    {
        this.entityType = new EntityType("Field");
        this.name = fieldName;
        this.methodEntities = new ArrayList<MethodEntity>();
        this.fieldType = fieldType;
        this.modifiers = modifiers;
        this.isGetSet = isGetSet;
        
        this.createAccessMethods();
    }

    public void addComment(CommentEntity comment) 
    {
        this.comment = comment;
    }
    
    public String getOutputToCreateClass() 
    {
        StringBuffer buffer = new StringBuffer();
        //add Comment
        if (this.comment != null)
            buffer.append(this.comment.getOutputToCreateClass());
        
        //add tab
        buffer.append(EntityConstants.FIELD_TAB);
        
        //add modifiers
        int size = this.modifiers.length;
        for (int i=0; i<size; i++)
            buffer.append(this.modifiers[i] + " ");
        
        //add add type
        buffer.append(this.fieldType + " ");
        
        //add Name
        buffer.append(this.name + ";" +  EntityConstants.NEW_LINE );
        
        //add getter/setters
        size = this.methodEntities.size();
        for (int i=0; i<size; i++) {
            Entity ent = this.methodEntities.get(i);
            buffer.append(ent.getOutputToCreateClass());
        }
        
        //return
        return buffer.toString();
    }
    
    public String getOutputToObjects() 
    {
        StringBuffer buffer = new StringBuffer();
        //add Comment
        if (this.comment != null)
            buffer.append(this.comment.getOutputToCreateClass());
        
        //add tab
        buffer.append(EntityConstants.FIELD_TAB);
        
        //add modifiers
        int size = this.modifiers.length;
        for (int i=0; i<size; i++)
            buffer.append(this.modifiers[i] + " ");
        
        //add add type
        buffer.append(this.fieldType + " ");
        
        //add Name
        buffer.append(this.name + ";" + EntityConstants.NEW_LINE);
        
        //return
        return buffer.toString();
    }
    
    public String getOutputToGetterSetter() 
    {
        StringBuffer buffer = new StringBuffer();
        //add getter/setters
        int size = this.methodEntities.size();
        for (int i=0; i<size; i++) {
            Entity ent = this.methodEntities.get(i);
            buffer.append(ent.getOutputToCreateClass());
        }
        
        //return
        return buffer.toString();
    }
    
    protected void createAccessMethods() 
    {
        if (this.isGetSet == false)
            return;
        
        //getMethod
        String getMethodName = createGetterMethodName(name);
		methodEntities.add( buildGetterOrSetter(getMethodName,
												fieldType, 
												"return this." + this.name + ";",
												true) );

        //setMethod
        String setMethodName = createSetterMethodName(name);
		methodEntities.add( buildGetterOrSetter(setMethodName,
												fieldType,
												this.name + " = " + "a" + this.fieldType +  ";",
												false) );
    }

	protected MethodEntity buildGetterOrSetter(String methodName,
											   String dataType,
											   String content,
											   boolean getter)
	{
		// Modifier for setter/getter always public.
        String[] modifiers = new String[] {"public"};

		// Only a parameter for the setter.
        String[] parameters = null;
		if (!getter)
		{
			parameters = new String[1];
			parameters[0] = dataType;
		}

		// Only a return type for the getter.
        String returnType = null;
		if (getter)
			returnType = dataType;
		else
			returnType = EntityConstants.RETURN_TYPE_SETMETHOD;

		// Create the method.
        MethodEntity entity = new MethodEntity(methodName,
											   modifiers,
											   returnType,
											   parameters);

		// Add the method body.
        entity.appendContent(content);

		// Return it.
		return entity;
	}
	
    
    protected String createGetterMethodName(String varName) 
    {
        return  "get" + Character.toUpperCase(varName.charAt(0)) + varName.substring(1);
    }
    
    protected String createSetterMethodName(String varName) 
    {
        return  "set" + Character.toUpperCase(varName.charAt(0)) + varName.substring(1);
    }
}
