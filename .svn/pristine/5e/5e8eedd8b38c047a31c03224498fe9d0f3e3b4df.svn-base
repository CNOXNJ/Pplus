/**
 * Class CscTableText
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

package com.csc.fsg.life.pw.client.table;

import java.awt.event.*;

import javax.swing.JTextField;

/* Modifications: CCCV-E552 */
// CCCV-E552 - class renamed.  Also, return special UI class id

public class CscTableTextField extends JTextField implements FocusListener{

	/**
	 * Constructor CscTableText
	 */

	public CscTableTextField() {
		super();
		init();
	}

	public String getUIClassID() {
		return "CscTableTextField";
	}
	
	private void init()
	{
	// we're listening to ourselves so we can do a selectAll
		addFocusListener( this ); 
	} 
	
	public void focusGained(FocusEvent e) 
	{
	}

	public void focusLost(FocusEvent e) {
		
	}
	

	/**
	 * Method isManagingFocus
	 * 
	 * @return
	 */

	public boolean isManagingFocus() {
		return true;
	}

	
	public void setText(String text) 
	{ 
		super.setText(text);
		selectAll();
	}

}