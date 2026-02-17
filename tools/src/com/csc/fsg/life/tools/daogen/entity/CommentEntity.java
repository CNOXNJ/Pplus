package com.csc.fsg.life.tools.daogen.entity;

public class CommentEntity
    extends Entity 
{
    public static String COMMENT_TYPE_ONE_LINE = "Line";  //default
    public static String COMMENT_TYPE_JAVADOC = "JavaDoc";
    public static String COMMENT_TYPE_MULTI_LINE = "MultiLine";
    public String type;
    
    public CommentEntity() 
    {
        this.entityType = new EntityType("Comment");
    }
    
    public CommentEntity(String commentType) 
    {
        this.entityType = new EntityType("Comment");
        this.type = commentType;
        this.checkCommentType();
        this.content = new StringBuffer();
    }
    
    public CommentEntity(String commentType,String content) 
    {
        this.entityType = new EntityType("Comment");
        this.type = commentType;
        this.checkCommentType();
        this.content = new StringBuffer (content+ EntityConstants.NEW_LINE);
    }
    
    public void appendContent(String content) 
    {
        if (this.content == null)
            this.content = new StringBuffer(content + EntityConstants.NEW_LINE);
        else
            this.content.append(content + EntityConstants.NEW_LINE);
    }
    
    public void checkCommentType()  
    {
        if (this.type.equalsIgnoreCase(COMMENT_TYPE_ONE_LINE))
            return;
        else if (this.type.equalsIgnoreCase(COMMENT_TYPE_JAVADOC))
            return;
        else if(this.type.equalsIgnoreCase(COMMENT_TYPE_MULTI_LINE))
            return;
        else throw new IllegalArgumentException("Unsupported Comment Type " + this.type);
        
    }
    
    public String getOutputToCreateClass() 
    {
        if (this.type.equalsIgnoreCase(COMMENT_TYPE_ONE_LINE))
            return "// " + this.content.toString()+ EntityConstants.NEW_LINE ;
        else if (this.type.equalsIgnoreCase (COMMENT_TYPE_JAVADOC))
            return "/* " + this.content.toString() + " */ "+ EntityConstants.NEW_LINE ;
        else if (this.type.equalsIgnoreCase (COMMENT_TYPE_MULTI_LINE))
            return "/** " + this.content.toString() + " **/" + EntityConstants.NEW_LINE;
        
        return "";
    }
}