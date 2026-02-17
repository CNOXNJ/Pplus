package com.csc.fsg.life.pw.client.util;

import javax.swing.JComponent;
import java.awt.Component;

/**
 * Provide a mechanism for setEnabled to work on a JDateChooser. Made generic
 * for any compound JComponent.
 */
public class JComponentUtil {
	public static void setEnabled(JComponent jcomp, boolean enabled) {
		// enable/disable this component
		jcomp.setEnabled(enabled);
		// enable/disable sub components
		Component[] comps = jcomp.getComponents();
		for (Component comp : comps)
			comp.setEnabled(enabled);
	}
}
