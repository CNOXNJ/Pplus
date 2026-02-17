/*
 * Created on Apr 6, 2006
 */
package com.csc.fsg.life.xg.ui;

import java.awt.*;

import javax.swing.*;
import javax.swing.plaf.*;

/**
 * @author mgandham
 */
public class XGMetalTheme extends XGDefaultTheme {

	public String getName() {
		return "XGMetalTheme";
	}
    public XGMetalTheme() {
        super();
    	primary1 = new ColorUIResource(102, 153, 153);
    	primary2 = new ColorUIResource(128, 192, 192);
    	primary3 = new ColorUIResource(156, 207, 156);
    	userTextColor = getBlack();
    	systemTextColor = getBlack();
    	controlInfo = getBlack();

    	secondary1 = new ColorUIResource(Colortable.getColor("peru"));
    	secondary3 = new ColorUIResource(253, 245, 230);
    	secondary2 = new ColorUIResource(204, 204, 204);

    	primaryHighlight =	new ColorUIResource(102, 102, 102);
    	controlHighlight =	new ColorUIResource(102, 102, 102);
    	disabledColor =	new ColorUIResource(128, 128, 128);

    	controlFont = new FontUIResource("Dialog", Font.PLAIN, 12);
    	systemFont = new FontUIResource("Dialog", Font.PLAIN, 12);
    	windowTitleFont = new FontUIResource("Dialog", Font.PLAIN, 14);
    	userFont = new FontUIResource("Dialog", Font.PLAIN, 12);
    	smallFont =	new FontUIResource("Dialog", Font.PLAIN, 12);
    }

	public void addCustomEntriesToTable(UIDefaults table) {
		super.addCustomEntriesToTable(table);		
	}
    

	public ColorUIResource getControlHighlight() {
		return getSecondary3();
	}
	public ColorUIResource getFocusColor() {
		return getBlack();
	}
	public ColorUIResource getTextHighlightColor() {
		return getPrimary3();
	}
	public ColorUIResource getHighlightedTextColor() {
		return getBlack();
	}
	public ColorUIResource getMenuSelectedBackground() {
		return getPrimary3();
	}
	public ColorUIResource getMenuSelectedForeground() {
		return getBlack();
	}
	public ColorUIResource getAcceleratorForeground() {
		return getBlack();
	}
	public ColorUIResource getAcceleratorSelectedForeground() {
		return getWhite();
	}

}