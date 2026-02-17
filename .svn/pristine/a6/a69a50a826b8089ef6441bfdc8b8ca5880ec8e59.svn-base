package com.csc.fsg.life.xg.ui.transformation;

import java.awt.Dimension;

import javax.swing.JInternalFrame;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.ui.clientutils.Utils;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.rulesnfunctions.XGRuleTree;

/**
 * The Class NewTransformationFrame.
 */
public class NewTransformationFrame extends JInternalFrame {

	private static final long serialVersionUID = -2621399656975241904L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	private DNDFrame parentFrame = null;
	private NewTransformationPanel panel;

	/**
	 * Instantiates a new transformation frame.
	 *
	 * @param parentFrame the parent frame
	 */
	public NewTransformationFrame(DNDFrame parentFrame) {

		super("New Transformation", true, true, true, true);
		this.parentFrame = parentFrame;

		try {
			initComponents();
		} catch (Exception ex) {
			log.error("", ex);
		}
	}

	private void initComponents() throws Exception {

		panel = buildTransformationPanel();
		getContentPane().add(panel, java.awt.BorderLayout.CENTER);

		Utils.setRelativeSize(this, parentFrame, 4, 4);

		setSelected(true);
		setVisible(true);
		setFrameIcon(parentFrame.getParentFrame().getCscIcon());
		// setSplitLocations();
	}

	private NewTransformationPanel buildTransformationPanel() {
		panel = new NewTransformationPanel(this);
		return panel;
	}

	/**
	 * Gets the parent DND frame.
	 *
	 * @return the parent frame
	 */
	public DNDFrame getParentFrame() {
		return parentFrame;
	}

	/**
	 * Gets the frame size.
	 *
	 * @return the frame size
	 */
	public Dimension getFrameSize() {
		return getSize();
	}

	/**
	 * Exit.
	 */
	public void exit() {
		this.dispose();
	}

	/**
	 * Sets the split locations.
	 */
	public void setSplitLocations() {
		panel.setSplitLocations();
		panel.updateUI();
	}

	/**
	 * Gets the function tree.
	 *
	 * @return the function tree
	 */
	public XGRuleTree getFunctionTree() {
		return panel.getFunctionTree();
	}
}
