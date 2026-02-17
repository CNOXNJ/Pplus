/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
package com.csc.fsg.life.xg.ui.help;

import javax.swing.JOptionPane;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.common.XgVersion;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;

/**
 * This class constructs the panel for the "Help-About" menu action
 * 
 * @author CT07492
 * 
 */
public class HelpAboutPanel {

	private XGApplet applet;

	public HelpAboutPanel(XGApplet applet) {
		this.applet = applet;
		showDialog();
	}

	public void showDialog() {

		Runtime rt = Runtime.getRuntime();
		StringBuffer sb = new StringBuffer(256);

		sb.append(XgVersion.getImplementationVersion());
		sb.append(Constants.NEXTLINE);
		sb.append("Copyright \251 2009 ");
		sb.append(XgVersion.getImplementationVendor());
		sb.append(Constants.NEXTLINE);
		sb.append("Free Memory: ");
		sb.append(rt.freeMemory());
		sb.append(Constants.NEXTLINE);
		sb.append("Total Memory: ");
		sb.append(rt.totalMemory());

		DNDFrame frame = applet.getDNDFrame();
		JOptionPane.showInternalMessageDialog(frame, sb.toString(),
				"About XMLGateway ", JOptionPane.INFORMATION_MESSAGE, frame
						.getParentFrame().getCscIcon());
	}

}
