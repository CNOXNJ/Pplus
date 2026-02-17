package com.csc.fsg.life.pw.client;

import java.awt.*;

import javax.swing.UIDefaults;
import javax.swing.border.*;
import javax.swing.plaf.*;
import javax.swing.plaf.metal.DefaultMetalTheme;

import com.csc.fsg.life.pw.client.util.ImageLoader;

public class CSCMetalTheme extends DefaultMetalTheme {

	/**
	 * inner border for most windows when window is not active outer border for
	 * most windows when window is active
	 */
	private ColorUIResource primary1 = new ColorUIResource(getBlack());

	private ColorUIResource primary2 = new ColorUIResource(141, 141, 180);

	private ColorUIResource primary3 = new ColorUIResource(141, 141, 180);

	private ColorUIResource userTextColor = getBlack();

	private ColorUIResource systemTextColor = getBlack();

	// private ColorUIResource controlInfo = getWhite();

	/**
	 * inner border for most windows when window is active outer border for most
	 * windows when window is not active
	 */
	// private ColorUIResource secondary1 = new ColorUIResource(Color.black);
	// private ColorUIResource secondary3 = new ColorUIResource(236, 236, 236);
	// private ColorUIResource secondary2 = new ColorUIResource(204, 204, 204);
	// private final ColorUIResource primaryHighlight =
	// new ColorUIResource(102, 102, 102);
	// private final ColorUIResource controlHighlight =
	// new ColorUIResource(102, 102, 102);
	// private final ColorUIResource disabledColor =
	// new ColorUIResource(128, 128, 128);
	// Fonts
	private FontUIResource controlFont = new FontUIResource("Dialog",
	        Font.PLAIN, 12);

	private FontUIResource systemFont = new FontUIResource("Dialog",
	        Font.PLAIN, 12);

	private FontUIResource windowTitleFont = new FontUIResource("Dialog",
	        Font.PLAIN, 14);

	private FontUIResource userFont = new FontUIResource("Dialog", Font.PLAIN,
	        12);

	private FontUIResource smallFont = new FontUIResource("Dialog", Font.PLAIN,
	        12);

	public String getName() {
		return "CSCMetalTheme";
	}

	protected ColorUIResource getPrimary1() {
		return primary1;
	}

	protected ColorUIResource getPrimary2() {
		return primary2;
	}

	protected ColorUIResource getPrimary3() {
		return primary3;
	}

	// protected ColorUIResource getSecondary1() {
	// return secondary1;
	// }
	// protected ColorUIResource getSecondary2() {
	// return secondary2;
	// }
	// protected ColorUIResource getSecondary3() {
	// return secondary3;
	// }
	//
	// public ColorUIResource getPrimaryControlHighlight() {
	// return primaryHighlight;
	// }
	public ColorUIResource getControlHighlight() {
		return getWhite();
	}

	public ColorUIResource getFocusColor() {
		return getBlack();
	}

	public ColorUIResource getUserTextColor() {
		return userTextColor;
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
		return getWhite();
	}

	public ColorUIResource getAcceleratorForeground() {
		return getBlack();
	}

	public ColorUIResource getAcceleratorSelectedForeground() {
		return getWhite();
	}

	public FontUIResource getControlTextFont() {
		return controlFont;
	}

	public FontUIResource getSystemTextFont() {
		return systemFont;
	}

	public FontUIResource getUserTextFont() {
		return userFont;
	}

	public FontUIResource getMenuTextFont() {
		return controlFont;
	}

	public FontUIResource getWindowTitleFont() {
		return windowTitleFont;
	}

	public FontUIResource getSubTextFont() {
		return smallFont;
	}

	// public ColorUIResource getMenuDisabledForeground() {
	// return disabledColor;
	// }
	// public ColorUIResource getControlDisabled() {
	// return disabledColor;
	// }

	public void addCustomEntriesToTable(UIDefaults table) {
		super.addCustomEntriesToTable(table);

		// table.put("MenuBar.background", new Color(102, 102, 153));
		// table.put("MenuBar.foreground", getWhite());
		// table.put("Menu.selectionBackground", new Color(231, 231, 206));
		table.put("Menu.selectionForeground", getWhite());
		// table.put("MenuItem.background", new Color(231, 231, 206));
		table.put("MenuItem.selectionForeground", getWhite());
		// table.put("MenuItem.selectionBackground", new Color(157, 49, 49));
		//
		// table.put("Button.background", new Color(157, 49, 49));
		// table.put("Button.foreground", getWhite());
		// table.put("Button.disabledText", Color.lightGray);
		table.put("List.selectionForeground", getWhite());
		//
		// final int internalFrameIconSize = 15;
		// table.put(
		// "InternalFrame.closeIcon",
		// MetalIconFactory.getInternalFrameCloseIcon(
		// internalFrameIconSize));
		// table.put(
		// "InternalFrame.maximizeIcon",
		// MetalIconFactory.getInternalFrameMaximizeIcon(
		// internalFrameIconSize));
		// table.put(
		// "InternalFrame.iconifyIcon",
		// MetalIconFactory.getInternalFrameMinimizeIcon(
		// internalFrameIconSize));
		// table.put(
		// "InternalFrame.minimizeIcon",
		// MetalIconFactory.getInternalFrameAltMaximizeIcon(
		// internalFrameIconSize));
		//
		// table.put("InternalFrame.activeTitleBackground",new
		// Color(102,102,153));
		table.put("InternalFrame.activeTitleForeground", getWhite());
		// table.put("InternalFrame.inactiveTitleBackground",Color.lightGray);
		// table.put("InternalFrame.inactiveTitleForeground",Color.gray);
		// 
		// Border blackLineBorder =
		// new BorderUIResource(new LineBorder(getBlack()));
		Border whiteLineBorder = new BorderUIResource(
		        new LineBorder(getWhite()));
		// Border textBorder = blackLineBorder;
		// Border disabledLineBorder =
		// new BorderUIResource(new LineBorder(disabledColor));
		//
		// table.put("ToolTip.border", blackLineBorder);
		// table.put("TitledBorder.border", blackLineBorder);
		// table.put("TextField.border", textBorder);
		// table.put("TextField.inactiveForeground", disabledColor);
		// table.put("PasswordField.border", textBorder);
		// table.put("TextArea.border", textBorder);
		// table.put("TextPane.border", textBorder);
		//
		table.put("ComboBox.selectionForeground", getWhite());
		//
		table.put("TabbedPane.background", new Color(102, 102, 153));
		table.put("TabbedPane.foreground", getWhite());
		table.put("TabbedPane.focus", Color.red);

		table.put("Table.selectionForeground", getWhite());
		table.put("Table.focusCellHighlightBorder", whiteLineBorder);
		table.put("Table.focusCellForeground", getWhite());
		table.put("TableHeader.foreground", getWhite());
		table.put("TableHeader.background", new Color(102, 102, 153));
		//
		// // Scrollbar
		// table.put("ScrollBar.foreground", primary3);
		table.put("ScrollBar.foreground", new Color(102, 102, 153));
		// table.put("ScrollPane.border", blackLineBorder);
		// table.put("ScrollBar.width", new Integer(20));
		//
		// table.put("Panel.background", secondary3);

		// table.put("Tree.background",new Color(204, 204, 204));
		// table.put("Tree.textForeground", getBlack());
		// table.put("Tree.textBackground", getWhite());
		// table.put("Tree.leftChildIndent", new Integer(12));
		// table.put("Tree.rightChildIndent", new Integer(12));
		// table.put("Tree.hash", Color.red);
		table.put("Tree.selectionForeground", getWhite());
		// table.put("Tree.selectionBackground", getBlack());
		table.put("Tree.collapsedIcon", ImageLoader.PLUS);
		table.put("Tree.expandedIcon", ImageLoader.MINUS);
		table.put("SplitPane.dividerSize", new Integer(10));

		table.put("OptionPane.errorIcon", ImageLoader.ERROR_DIALOG_ICON);
		table.put("OptionPane.informationIcon",
		        ImageLoader.INFORMATION_DIALOG_ICON);
		table.put("OptionPane.warningIcon", ImageLoader.WARNING_DIALOG_ICON);
		table.put("OptionPane.questionIcon", ImageLoader.INPUT_DIALOG_ICON);
	}

	public void setControlFont(FontUIResource controlFont) {
		this.controlFont = controlFont;
	}

	public ColorUIResource getSystemTextColor() {
		return systemTextColor;
	}

	public ColorUIResource getWindowTitleForeground() {
		return getWhite();
	}
}
