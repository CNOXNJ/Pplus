/**
 * Class JTestText
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

package com.csc.fsg.life.pw.client.table;

import java.awt.event.*;

import javax.swing.JTextField;

public class JTestText extends JTextField implements FocusListener{

	/**
	 * Constructor JTestText
	 */

	public JTestText() {
		super();
		init();
	}

	private void init()
	{
	// we're listening to ourselves so we can do a selectAll
		addFocusListener( this ); 
	} 
	
	public void focusGained(FocusEvent e) 
	{ 
		if (getSelectionStart() == 0 && getSelectionEnd() == 0) selectAll(); 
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