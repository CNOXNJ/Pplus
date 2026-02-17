package com.csc.fsg.life.tools.daogen.entity;

public class MethodEntity
    extends Entity 
{
    public String returnType;
    public String[] modifiers;
    public String[] parameters;
    public String[] exceptions;
    public CommentEntity comment;
    
    public MethodEntity(String methodName, 
                        String[] modifiers,
                        String returnType, 
                        String[] parameters) 
    {
        this.entityType = new EntityType("Method");
        this.name = methodName;
        this.modifiers = modifiers;
        this.parameters = parameters;
        this.returnType = returnType;
    }
    
    public MethodEntity(String methodName, 
                        String[] modifiers,
                        String returnType, 
                        String[] parameters,
                        String[] exceptions) 
    {
        this.entityType = new EntityType("Method");
        this.name = methodName;
        this.modifiers = modifiers;
        this.parameters = parameters;
        this.returnType = returnType;
        this.exceptions = exceptions;
    }
    
    public void addComment(CommentEntity comment) 
    {
        this.comment = comment;
    }
    
    public void appendContent(String content) 
    {
        if (this.content == null)
            this.content = new StringBuffer(EntityConstants.CODE_START_TAB + content + EntityConstants.NEW_LINE);
        else
            this.content.append(EntityConstants.CODE_START_TAB + content + EntityConstants.NEW_LINE);
    }
    
    public String getOutputToCreateClass() 
    {    
        StringBuffer buffer = new StringBuffer();
        //add Comment
        if (this.comment != null)
            buffer.append(this.comment.getOutputToCreateClass());
        
        //add tab
        buffer.append(EntityConstants.METHOD_TAB);
        
        //add modifiers
        int size = this.modifiers.length;
        for (int i=0; i<size; i++)
            buffer.append(this.modifiers[i] + " ");
        
        //add add return type
        buffer.append(this.returnType + " ");
        
        //add Name and open braces for param
        buffer.append(this.name + "(");
        //add parameter
        int last = 0;
        if (parameters != null) {
            size = this.parameters.length;
            last = size -1;
            for (int i=0; i<size; i++) {
                if (i == last)
                    buffer.append(this.parameters[i] + " " + "a" + this.parameters[i] );
                else
                    buffer.append(this.parameters[i] + " " + "a" + this.parameters[i] + ", ");
            }
        }
        
        //add end braces
        buffer.append(")");
        
        if (this.exceptions != null) {
            buffer.append(EntityConstants.NEW_LINE + "      throws ");
            size = this.exceptions.length;
            last = size -1;
            String throwsTabHolder = "";
            for (int i=0; i<size; i++) {
                if (i == last)
                    buffer.append(throwsTabHolder + 
                                  this.exceptions[i] + 
                                  " " + EntityConstants.NEW_LINE);
                else
                    buffer.append(throwsTabHolder +
                                  this.exceptions[i] +  
                                  "," + EntityConstants.NEW_LINE);
                throwsTabHolder = EntityConstants.THROWS_TAB;
            }
            buffer.append(EntityConstants.METHOD_TAB);
        }
        
        buffer.append("{ " + EntityConstants.NEW_LINE);
        buffer.append(this.content.toString());
        //close the method
        buffer.append(EntityConstants.METHOD_TAB + "} " + EntityConstants.NEW_LINE);
        
        //return
        return buffer.toString();
    }
}