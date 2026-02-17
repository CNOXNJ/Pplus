/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.ui;

import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.UIDefaults;
import javax.swing.plaf.ColorUIResource;
import javax.swing.plaf.FontUIResource;

/**
 * @author mgandham
 */
public class XGNewTheme extends XGDefaultTheme {

    
    public XGNewTheme() {
        super();
    	primary1 = new ColorUIResource(195,212,232);
    	primary2 = new ColorUIResource(195,212,232);
    	primary3 = new ColorUIResource(195,212,232);
    	userTextColor = getBlack();
    	systemTextColor = new ColorUIResource(204,51,0);
    	controlInfo = getBlack();

    	secondary1 = new ColorUIResource(102,102,102);
    	secondary2 = new ColorUIResource(195,212,232);
    	secondary3 = new ColorUIResource(236,233,216);

    	primaryHighlight =	new ColorUIResource(102, 102, 102);
    	controlHighlight =	new ColorUIResource(102, 102, 102);
    	disabledColor =	new ColorUIResource(128, 128, 128);

    	controlFont = new FontUIResource("Dialog", Font.PLAIN, 12);
    	systemFont = new FontUIResource("Dialog", Font.PLAIN, 12);
    	windowTitleFont = new FontUIResource("Dialog", Font.BOLD, 13);
    	userFont = new FontUIResource("Verdana", Font.PLAIN, 11);
    	smallFont =	new FontUIResource("Dialog", Font.PLAIN, 10);
    }
	public void addCustomEntriesToTable(UIDefaults table) {
		super.addCustomEntriesToTable(table);
		table.put("Tree.hash", Color.LIGHT_GRAY);		
		table.put("Tree.lineTypeDashed", true);
		Color color = ((Color)table.get("InternalFrame.borderColor")).darker();
		table.put("InternalFrame.border", BorderFactory.createLineBorder(color));
	}
}
