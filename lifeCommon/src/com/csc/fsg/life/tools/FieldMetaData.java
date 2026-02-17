package com.csc.fsg.life.tools;

public class FieldMetaData {
    
    /** Is the field required? */
    private boolean required = false;

    /** Allowable Values reference */
    private String avref = null;   

    public FieldMetaData()
    {
    }

    public FieldMetaData(String isRequired, String avref) {
        if (isRequired != null && isRequired.equalsIgnoreCase("true"))
            required = true;
        this.avref = avref;
    }

    public String getAvref() {
        return avref;
    }

    public void setAvref(String avref) {
        this.avref = avref;
    }
    
    public boolean isRequired() {
        return required;
    }

    public void setRequired(boolean required) {
        this.required = required;
    }
}