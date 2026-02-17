package com.csc.fsg.life.tools.xgen2.model;


/**
 **/
public class StandardButtonFieldSpec
	extends LayoutFieldSpec
{

	public static final String CANCEL_BUTTON = "cancel";
	public static final String SUBMIT_BUTTON = "submit";
	public static final String NEXT_BUTTON = "next";
	public static final String PREVIOUS_BUTTON = "previous";
	public static final String FINISH_BUTTON = "finish";
	public static final String DELETE_BUTTON = "delete";
	
	private boolean available = true;
	private String action = null;
	private String onClick = null;

	
	/**
	 **/
	public StandardButtonFieldSpec(String label)
	{
		super(label);
	}

	/**
	   Is this butten available (enabled) or disabled.
	**/
	public boolean isAvailable() { return available; }
	public void setAvailable(boolean val) { available = val; }

	/**
	   What is the action for this button when clicked.
	**/
	public String getAction() { return action; }
	public void setAction(String val)
	{
		if ((val != null) && (val.trim().length() > 0))
			action = val;
	}

	/**
	   What (if any) is the logic to invoke when the button is
	   clicked.
	**/
	public String getOnClick() { return onClick; }
	public void setOnClick(String val)
	{
		if ((val != null) && (val.trim().length() > 0))
			onClick = val;
	}
}
