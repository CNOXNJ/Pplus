/*
 * Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ui;

import javax.swing.*;
import javax.swing.plaf.*;
import javax.swing.plaf.metal.*;

/**
 * @author mgandham
 */
public class XGDefaultTheme extends DefaultMetalTheme {

	// Fonts
    protected FontUIResource controlFont = null;
    protected FontUIResource systemFont = null;
    protected FontUIResource windowTitleFont = null;
    protected FontUIResource userFont = null;
    protected FontUIResource smallFont = null;

	protected ColorUIResource primary1 = null;
    protected ColorUIResource primary2 = null;
    protected ColorUIResource primary3 = null;
    protected ColorUIResource userTextColor = null;
    protected ColorUIResource systemTextColor = null;
    protected ColorUIResource controlInfo = null;

    protected ColorUIResource secondary1 = null;
    protected ColorUIResource secondary3 = null;
    protected ColorUIResource secondary2 = null;

    protected ColorUIResource primaryHighlight = null;
    protected ColorUIResource controlHighlight = null;
    protected ColorUIResource disabledColor = null;

	protected ColorUIResource getPrimary1() {
		return (primary1 == null)?super.getPrimary1():primary1;
	}
	protected ColorUIResource getPrimary2() {
		return (primary2 == null )?super.getPrimary2():primary2;
	}
	protected ColorUIResource getPrimary3() {
		return (primary3 == null )?super.getPrimary3():primary3;
	}
	protected ColorUIResource getSecondary1() {
		return (secondary1== null )?super.getSecondary1():secondary1;
	}
	protected ColorUIResource getSecondary2() {
		return (secondary2== null )?super.getSecondary2():secondary2;
	}
	protected ColorUIResource getSecondary3() {
		return (secondary3== null )?super.getSecondary3():secondary3;
	}
	public ColorUIResource getPrimaryControlHighlight() {
		return (primaryHighlight == null)?super.getPrimaryControlHighlight():primaryHighlight;
	}
	public ColorUIResource getUserTextColor() {
		return (userTextColor == null)?super.getUserTextColor():userTextColor;
	}
	public FontUIResource getControlTextFont() {
		return (controlFont == null)?super.getControlTextFont():controlFont;
	}
	public FontUIResource getSystemTextFont() {
		return (systemFont == null)?super.getSystemTextFont():systemFont;
	}
	public FontUIResource getUserTextFont() {
		return (userFont == null)?super.getUserTextFont():userFont;
	}
	public FontUIResource getMenuTextFont() {
		return (controlFont == null)?super.getMenuTextFont():controlFont;
	}
	public FontUIResource getWindowTitleFont() {
		return (windowTitleFont == null)?super.getWindowTitleFont():windowTitleFont;
	}
	public FontUIResource getSubTextFont() {
		return (smallFont == null)?super.getSubTextFont():smallFont;
	}
	public ColorUIResource getMenuDisabledForeground() {
		return (disabledColor == null)?super.getMenuDisabledForeground():disabledColor;
	}
	public ColorUIResource getControlDisabled() {
		return (disabledColor == null)?super.getControlDisabled():disabledColor;
	}
	public ColorUIResource getSystemTextColor() {
		return (systemTextColor == null)?super.getSystemTextColor():systemTextColor;
	}
	public ColorUIResource getControlInfo() {
		return (controlInfo == null)?super.getControlInfo():controlInfo;
	}
	public void setUserTextColor(ColorUIResource userColor) { this.userTextColor = userColor; }
	public void setPrimary1(ColorUIResource primary1) {	this.primary1 = primary1; }
	public void setPrimary2(ColorUIResource primary2) {	this.primary2 = primary2; }
	public void setPrimary3(ColorUIResource primary3) {	this.primary3 = primary3; }
	public void setSecondary1(ColorUIResource secondary1) {	this.secondary1 = secondary1; }
	public void setSecondary2(ColorUIResource secondary2) { this.secondary2 = secondary2; }
	public void setSecondary3(ColorUIResource secondary3) {	this.secondary3 = secondary3; }
	public void setControlFont(FontUIResource controlFont) { this.controlFont = controlFont; }
	public void setSmallFont(FontUIResource smallFont) { this.smallFont = smallFont; }
	public void setSystemFont(FontUIResource systemFont) { this.systemFont = systemFont; }
	public void setUserFont(FontUIResource userFont) { this.userFont = userFont; }
	public void setWindowTitleFont(FontUIResource windowTitleFont) { this.windowTitleFont = windowTitleFont; }
	public void setControlInfo(ColorUIResource controlInfo) { this.controlInfo = controlInfo; }
	public void setSystemTextColor(ColorUIResource systemTextColor) { this.systemTextColor = systemTextColor; }

	public void addCustomEntriesToTable(UIDefaults table) {
		super.addCustomEntriesToTable(table);

		//			table.put("MenuBar.background", Colortable.getColor("old lace"));
		//			table.put("Menu.background", Colortable.getColor("old lace"));
		//			table.put("MenuItem.background", Color.WHITE);

		//			table.put("Button.background", new Color(255, 186, 189));
		//			table.put("Button.font", smallFont);
		//			table.put("Button.background", Colortable.getColor("plum"));
		//			table.put("Button.foreground", getWhite());
		//
		//			table.put("Button.disabledText", blackLineBorder);
		//
		//			final int internalFrameIconSize = 15;
		//			table.put(
		//				"InternalFrame.closeIcon",
		//				MetalIconFactory.getInternalFrameCloseIcon(
		//					internalFrameIconSize));
		//			table.put(
		//				"InternalFrame.maximizeIcon",
		//				MetalIconFactory.getInternalFrameMaximizeIcon(
		//					internalFrameIconSize));
		//			table.put(
		//				"InternalFrame.iconifyIcon",
		//				MetalIconFactory.getInternalFrameMinimizeIcon(
		//					internalFrameIconSize));
		//			table.put(
		//				"InternalFrame.minimizeIcon",
		//				MetalIconFactory.getInternalFrameAltMaximizeIcon(
		//					internalFrameIconSize));
		//
		//			Border blackLineBorder =
		//				new BorderUIResource(new LineBorder(getBlack()));
		//			Border whiteLineBorder =
		//				new BorderUIResource(new LineBorder(getWhite()));
		//			Border textBorder = blackLineBorder;
		//			Border disabledLineBorder =
		//				new BorderUIResource(new LineBorder(disabledColor));
		//
		//			table.put("ToolTip.border", blackLineBorder);
		//			table.put("TitledBorder.border", blackLineBorder);
		//			table.put("Table.focusCellHighlightBorder", whiteLineBorder);
		//			table.put("Table.focusCellForeground", getWhite());
		//			table.put("TextField.border", textBorder);
		//			table.put("PasswordField.border", textBorder);
		//			table.put("TextArea.border", textBorder);
		//			table.put("TextPane.border", textBorder);
		//			table.put("ScrollPane.border", blackLineBorder);
		//			table.put("ScrollBar.width", new Integer(20));
		//			table.put("TextField.inactiveForeground", disabledColor);
		//			table.put("ComboBox.disabledForeground", disabledColor);
		//			//table.put( "OptionPane.background", getWhite());                        
		//			//table.put( "OptionPane.foreground", getWhite());                                    
		//			table.put("OptionPane.errorIcon", null);
		//			table.put("OptionPane.informationIcon", null);
		//			table.put("OptionPane.warningIcon", null);
		//			table.put("OptionPane.questionIcon", null);
		//
		//			// Scrollbar
		//			table.put("ScrollBar.foreground", primary3);
		//
		//			table.put("Panel.background", secondary3);
		//
		//			table.put("Tree.background", Color.WHITE);
		//			table.put("Tree.textForeground", Color.BLACK);
		//			table.put("Tree.textBackground", Color.WHITE);
		//			table.put("Tree.font", new Font("Arial", Font.PLAIN, 10));
		//			table.put("Tree.leftChildIndent", new Integer(12));
		//			table.put("Tree.rightChildIndent", new Integer(12));
		//			table.put("Tree.hash", Color.RED);
		//			table.put("Tree.selectionForeground", Color.RED);

		table.put("Tree.collapsedIcon", XGLookAndFeel.plus);
		table.put("Tree.expandedIcon", XGLookAndFeel.minus);
		table.put("SplitPane.dividerSize", Integer.valueOf(5));
	}
	
}