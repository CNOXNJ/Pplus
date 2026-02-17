/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;
import java.util.*;

import javax.swing.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.ui.translation.*;

public class TranslSaveAction extends TranslationAction {

	private static final long serialVersionUID = -8486359918741566724L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private TranslationFrame frame;

	public TranslSaveAction(TranslationFrame frame, String name, Icon icon) {
		super(frame.getApplet(), name, icon);
		this.frame = frame;
	}

	public TranslSaveAction(String name, Icon icon) {
		super(name, icon);
	}

	public void actionPerformed(ActionEvent e) {
		try {
			DataPanel dataPanel = frame.getDataPanel();

			TranslationModel model = frame.getModel();
			// This condition is true when a linked external translation
			// is being copied to XMLGateway
			// Since data has been read, we must make sure its dirty so
			// that it will be written to the database
			if (model.isLinked() && frame.isExternalCopy()) {
				dataPanel.dirtyTheExternalData();
				model.setLinked(false);
			}

			if (frame.isFirstCopy()) {
				model.setFirstCopy(true);
			}

			dataPanel.fillModel(model);
			List<Object> outList = new ArrayList<Object>();
			outList.add("SAVE");
			outList.add(model);

			List inList = (List) HttpObjectComm.postObject(applet.getServerURL() + "servlet/TranslationServlet", outList, true,
					applet.getWaitCursor());

			if (inList != null) {
				String msg = inList.get(0).toString();
				JOptionPane.showMessageDialog(applet, msg);

				if (msg.equalsIgnoreCase("SUCCESSFULLY SAVED")) {
					Object obj = inList.get(1);
					if (obj instanceof Primitive) {
						Primitive primObj = (Primitive) obj;
						frame.setPrimitive(primObj);

						TranslationModel translationModel = primObj.getTranslationModel();
						frame.resetAll(translationModel);
					} else {
						JOptionPane.showMessageDialog(applet, "Unable to load the Translation function");
					}

					frame.addVariationsTab();
					frame.setNewFn(false);
					frame.updateUI();
				}
			} else {
				JOptionPane.showMessageDialog(applet, "Could not save");
			}
		} catch (Exception ex) {
			log.error("", ex);
			JOptionPane.showMessageDialog(applet, ex.getMessage());
		}
	}
}
