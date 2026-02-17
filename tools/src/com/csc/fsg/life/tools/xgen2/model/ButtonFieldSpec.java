package com.csc.fsg.life.tools.xgen2.model;


/**
 **/
public class ButtonFieldSpec
	extends LayoutFieldSpec
{
	protected String onclick = null;
    protected String action = null;
    protected int type = 2;
    public static final int CANCEL_TYPE = 0;
    public static final int SUBMIT_TYPE = 1;
    public static final int CONTINUE_TYPE = 2;
    public static final int CANCEL_AND_NAVIGATE_TYPE = 4;
    public static final int OTHER_TYPE = 3;
	
	/**
	 **/
	public ButtonFieldSpec(String label)
	{
		super(label);
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

    public String getOnclick() {
        return onclick;
    }

    public void setOnclick(String onclick) {
        this.onclick = onclick;
    }

    public int getType() {
        return type;
    }

    public boolean isButton() {
        return true;
    }

    public String getImmediate() {
        if (type == CANCEL_TYPE || type == CANCEL_AND_NAVIGATE_TYPE)
            return "true";
        return "false";
    }

    public void setType(String type) {
        if (type.equalsIgnoreCase("cancel")) {
            if (!getLabel().equals("Cancel"))
                System.out.println(getLabel() + " button Label and reset to Cancel.");
            //this.setName("Cancel");
            this.setLabel("Cancel");
            if (action == null)
                action = "CANCEL";
            this.type = CANCEL_TYPE;
        }
        else if (type.equalsIgnoreCase("cancel.and.navigate")) {
            if (action == null)
                action = "CANCEL";
            this.type = CANCEL_AND_NAVIGATE_TYPE;
        }
        else if (type.equalsIgnoreCase("submit")) {
            if (!getLabel().equals("Submit"))
                System.out.println(getLabel() + " button Label and Name reset to Submit.");
            this.setName("Submit");
            this.setLabel("Submit");
            if (action == null)
                action = "SUBMIT";
            this.type = SUBMIT_TYPE;
        }
        else if (type.equalsIgnoreCase("continue")) {
            if (!getLabel().equals("Continue"))
                System.out.println(getLabel() + " button Label and Name reset to Continue.");
            this.setName("Continue");
            this.setLabel("Continue");
            if (action == null)
                action = "CONTINUE";
            this.type = CONTINUE_TYPE;
        }
        else
            this.type = OTHER_TYPE;
    }
}
