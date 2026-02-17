package com.csc.fsg.life.tools.daogen.entity;

public class ImportEntity
    extends Entity 
{
    public CommentEntity comment;
    
    public ImportEntity(String packageName,
                        String className) 
    {
        this.entityType = new EntityType("Import");
        this.content = new StringBuffer("import " + packageName + "." + className + ";" + EntityConstants.NEW_LINE);
    }
    
    public ImportEntity(String packageName) 
    {
        this.entityType = new EntityType("Import");
        this.content = new StringBuffer("import " + packageName + ".* ;" + EntityConstants.NEW_LINE);
    }
    
    public void addComment(CommentEntity comment) 
    {
        this.comment = comment;
    }
    
    public void addImportPackage(String packageName) 
    {
        this.content.append("import " + packageName + ".* ;" + EntityConstants.NEW_LINE);
    }
    
    public void addImportClass(String className) 
    {
        this.content.append("import " + className + " ;" + EntityConstants.NEW_LINE);
    }
    
    public String getOutputToCreateClass() 
    {
        if (this.comment != null)
            this.content.insert(0,this.comment.getOutputToCreateClass());
        return this.content.toString ();
    }
}