/*
 * Modifications: Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ui;

import java.awt.*;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.*;
import javax.swing.plaf.basic.*;
import javax.swing.plaf.metal.*;

public class BlackAndWhiteMetalTheme extends XGDefaultTheme{
    
    private static final String fDEFAULT_NAME = "BlackAndWhiteMetalTheme";
    private final Border fBlackLineBorder = new BorderUIResource(new LineBorder(getBlack()));
    private final Object fTextBorder = new BorderUIResource( 
                                       new CompoundBorder( 
                                       fBlackLineBorder, new BasicBorders.MarginBorder()));
    
    private final int fInternalFrameIconSize = 15;	    
    private final Integer fScrollBarWidth = Integer.valueOf(15);

    public BlackAndWhiteMetalTheme() {
        super();
  	    primary1 = new ColorUIResource(128,128,128);
  	    primary2 = new ColorUIResource(204, 204, 204);
  	    primary3 = new ColorUIResource(255, 255, 255);
  	    primaryHighlight = new ColorUIResource(102,102,102);
  	    secondary2 = new ColorUIResource(192,192,192);
  	    secondary3 = new ColorUIResource(255, 255, 255);
  	    controlHighlight = new ColorUIResource(102,102,102);

        controlFont = new FontUIResource("Dialog", Font.BOLD, 12);
	    systemFont = new FontUIResource("Dialog", Font.PLAIN, 12);
	    windowTitleFont = new FontUIResource("Dialog", Font.BOLD,12);
	    userFont = new FontUIResource("SansSerif", Font.PLAIN, 12);
	    smallFont = new FontUIResource("Dialog", Font.PLAIN, 10);            
  	    
	}
    public ColorUIResource getControlHighlight() { return super.getSecondary3(); }
    public ColorUIResource getFocusColor() { return getBlack(); }
    public ColorUIResource getTextHighlightColor() { return getBlack(); }
    public ColorUIResource getHighlightedTextColor() { return getWhite(); }
    public ColorUIResource getMenuSelectedBackground() { return getBlack(); }
    public ColorUIResource getMenuSelectedForeground() { return getWhite(); }
    public ColorUIResource getAcceleratorForeground() { return getBlack(); }
    public ColorUIResource getAcceleratorSelectedForeground() { return getWhite(); }
	  
    public void addCustomEntriesToTable(UIDefaults aTable) {
	      super.addCustomEntriesToTable(aTable);
	      
	      aTable.put( "ToolTip.border", fBlackLineBorder);
	      aTable.put( "TitledBorder.border", fBlackLineBorder);
	      aTable.put( "ScrollPane.border", fBlackLineBorder);
	      
	      aTable.put( "TextField.border", fTextBorder);
	      aTable.put( "PasswordField.border", fTextBorder);
	      aTable.put( "TextArea.border", fTextBorder);
	      aTable.put( "TextPane.border", fTextBorder);
	      aTable.put( "EditorPane.border", fTextBorder);
	      
	      aTable.put("InternalFrame.closeIcon", 
	                 MetalIconFactory.getInternalFrameCloseIcon(fInternalFrameIconSize));
	      aTable.put("InternalFrame.maximizeIcon", 
	                  MetalIconFactory.getInternalFrameMaximizeIcon(fInternalFrameIconSize));
	      aTable.put("InternalFrame.iconifyIcon",
	                  MetalIconFactory.getInternalFrameMinimizeIcon(fInternalFrameIconSize));
	      aTable.put("InternalFrame.minimizeIcon", 
	                  MetalIconFactory.getInternalFrameAltMaximizeIcon(fInternalFrameIconSize));
	      
	      aTable.put( "ScrollBar.width", fScrollBarWidth );
	      aTable.put("Tree.collapsedIcon", XGLookAndFeel.plus);
	      aTable.put("Tree.expandedIcon", XGLookAndFeel.minus);
	      aTable.put("Tree.openIcon", XGLookAndFeel.plus);
	      aTable.put("Tree.closedIcon", XGLookAndFeel.minus);
	      aTable.put("Tree.leafIcon", XGLookAndFeel.plus);
		  aTable.put("Tree.hash", Color.GRAY);
	      
	      aTable.put("SplitPane.dividerSize", Integer.valueOf(5));
	      
//	      Enumeration e = aTable.keys();
//	      while (e.hasMoreElements()) {
//          String key = (String) e.nextElement();
//          Object val = (Object)aTable.get(key);
//          System.out.println(key+":"+val);
//      }
    }
    public String getName(){ return fDEFAULT_NAME; }
	public final String toString() { return getName(); }    
}


