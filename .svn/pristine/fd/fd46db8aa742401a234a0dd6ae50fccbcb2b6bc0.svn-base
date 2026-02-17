/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui;

import javax.swing.ImageIcon;
import javax.swing.plaf.metal.MetalLookAndFeel;

public class XGLookAndFeel extends MetalLookAndFeel {

	private static final long serialVersionUID = -2970929015936647181L;
	public static final ImageIcon plus;
	public static final ImageIcon minus;
	private XGDefaultTheme theme;

	static {
		ClassLoader classLoader = XGLookAndFeel.class.getClassLoader();
		plus = new ImageIcon(
				classLoader.getResource("com/csc/fsg/life/xg/ui/images/plus.gif"));
		minus = new ImageIcon(
				classLoader.getResource("com/csc/fsg/life/xg/ui/images/minus.gif"));
	}

	public XGLookAndFeel() {
		super();
		// theme = new XGMetalTheme();
		theme = new XGNewTheme();
		// theme = new BlackAndWhiteMetalTheme();
		setCurrentTheme(theme);
	}

	public XGDefaultTheme getTheme() {
		return theme;
	}
}
