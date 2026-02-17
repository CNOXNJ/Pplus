/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone.Trad;

import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JPanel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.HyperLinkLabel;

/* Modifications: T0091 */

/**
 * Class TLC_NewBusiness
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TLC_NewBusiness extends JPanel implements ItemListener {

	private JCheckBox _planBenifit = null;

	private JCheckBox _heightWeight = null;

	private JCheckBox _requirements = null;

	private JCheckBox _requirementMnemonic = null;

	private HyperLinkLabel _underRqtLink = null;

	private HyperLinkLabel _rpCodeLink = null;

	private HyperLinkLabel _rstCodeLink = null;

	private HyperLinkLabel _htWtLink = null;

	private JPanel _mainPanel = null;

	public static final String PLAN_BENIFIT = "TE04Z";

	public static final String HEIGHT_WEIGHT = "TEC4Z";

	public static final String REQUIREMENTS = "TEC5Z";

	public static final String REQUIREMENT_MNEMONIC = "TED7Z";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor TLC_NewBusiness
	 */

	public TLC_NewBusiness() {

		super();

		initialize();
	}

	/**
	 * Constructor TLC_NewBusiness
	 *
	 * @param applet
	 */

	public TLC_NewBusiness(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getPlanBenifit() {

		if (_planBenifit == null) {
			try {
				_planBenifit = new JCheckBox();
				_planBenifit.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _planBenifit;
	}

	private JCheckBox getHeightWeight() {

		if (_heightWeight == null) {
			try {
				_heightWeight = new JCheckBox();
				_heightWeight.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _heightWeight;
	}

	private JCheckBox getRequirements() {

		if (_requirements == null) {
			try {
				_requirements = new JCheckBox();
				_requirements.addItemListener(this);

			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _requirements;
	}

	private JCheckBox getRequirementMnemonic() {

		if (_requirementMnemonic == null) {
			try {
				_requirementMnemonic = new JCheckBox();
				_requirementMnemonic.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _requirementMnemonic;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("TLC_NewBusiness.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private HyperLinkLabel getUnderRqtLink() {

		if (_underRqtLink == null) {
			try {
				_underRqtLink = new HyperLinkLabel("Underwriting Requirements",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TE04Z.htm");
				_underRqtLink.setName("underRqtLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _underRqtLink;
	}

	private HyperLinkLabel getRpCodeLink() {

		if (_rpCodeLink == null) {
			try {
				_rpCodeLink = new HyperLinkLabel("Replacement Codes", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TEC5Z.htm");
				_rpCodeLink.setName("rpCodeLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _rpCodeLink;
	}

	private HyperLinkLabel getRstCodeLink() {

		if (_rstCodeLink == null) {
			try {
				_rstCodeLink = new HyperLinkLabel("Restrict Code", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TED7Z.htm");
				_rstCodeLink.setName("rstCodeLink ");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _rstCodeLink;
	}

	private HyperLinkLabel getHtWtLink() {

		if (_htWtLink == null) {
			try {
				_htWtLink = new HyperLinkLabel("Height and Weight", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TEC4Z.htm");
				_htWtLink.setName("maleSpouseLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _htWtLink;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("underRqtChk", getRequirements());
		compMap.put("underRqtLink", getUnderRqtLink());
		compMap.put("rpCodeChk", getRequirementMnemonic());
		compMap.put("rpCodeLink", getRpCodeLink());
		compMap.put("rstCodeChk", getPlanBenifit());
		compMap.put("rstCodeLink", getRstCodeLink());
		compMap.put("htWtChk", getHeightWeight());
		compMap.put("htWtLink", getHtWtLink());

		return compMap;
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("TLC_NewBusiness");
			add(getMainPanel());
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	/**
	 * Method itemStateChanged
	 *
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) { // WMA TT SPR# 273

		JCheckBox checkBox = (JCheckBox) e.getSource();

		if (checkBox.equals(_planBenifit)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((PLAN_BENIFIT + "-1-" + PLAN_BENIFIT + "- -B-T"));
			} else {
				tables.remove((PLAN_BENIFIT + "-1-" + PLAN_BENIFIT + "- -B-T"));
			}
		} else if (checkBox.equals(_requirements)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((REQUIREMENTS + "-1-" + REQUIREMENTS + "-M-B-T"));
				tables.add((REQUIREMENTS + "-1-" + REQUIREMENTS + "-F-B-T"));
			} else {
				tables.remove((REQUIREMENTS + "-1-" + REQUIREMENTS + "-M-B-T"));
				tables.remove((REQUIREMENTS + "-1-" + REQUIREMENTS + "-F-B-T"));
			}
		} else if (checkBox.equals(_requirementMnemonic)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((REQUIREMENT_MNEMONIC + "-1-"
				                + REQUIREMENT_MNEMONIC + "- -B-T"));
			} else {
				tables.remove((REQUIREMENT_MNEMONIC + "-1-"
				        + REQUIREMENT_MNEMONIC + "- -B-T"));
			}
		} else if (checkBox.equals(_heightWeight)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((HEIGHT_WEIGHT + "-1-" + HEIGHT_WEIGHT + "-M-B-T"));
				tables.add((HEIGHT_WEIGHT + "-1-" + HEIGHT_WEIGHT + "-F-B-T"));
			} else {
				tables
				        .remove((HEIGHT_WEIGHT + "-1-" + HEIGHT_WEIGHT + "-M-B-T"));
				tables
				        .remove((HEIGHT_WEIGHT + "-1-" + HEIGHT_WEIGHT + "-F-B-T"));
			}
		}
	}

	/**
	 * Method getTableNames
	 *
	 * @return
	 */

	public String getTableNames() {

		tableNames = new StringBuffer("");
		if (tables != null) {
			for (int i = 0; i < tables.size(); i++) {
				if (i == 0) {
					tableNames.append(tables.get(i));
				} else {
					tableNames.append("\t" + tables.get(i));
				}
			}
		}
		return tableNames.toString();
	}

	/**
	 * Method resetAll
	 */

	public void resetAll() {

		getHeightWeight().setSelected(false);
		getPlanBenifit().setSelected(false);
		getRequirementMnemonic().setSelected(false);
		getRequirements().setSelected(false);
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new JFrame();
			TLC_NewBusiness aTLC_NewBusiness;

			aTLC_NewBusiness = new TLC_NewBusiness();
			frame.setContentPane(aTLC_NewBusiness);
			frame.setSize(aTLC_NewBusiness.getSize());
			frame.addWindowListener(new java.awt.event.WindowAdapter() {

				public void windowClosing(java.awt.event.WindowEvent e) {
					System.exit(0);
				}
			});
			frame.setVisible(true);
			java.awt.Insets insets = frame.getInsets();

			frame.setSize(frame.getWidth() + insets.left + insets.right, frame
			        .getHeight()
			        + insets.top + insets.bottom);
			frame.setVisible(true);
		} catch (Throwable exception) {
			System.err.println("Exception occurred in main() of JPanel");
			exception.printStackTrace(System.out);
		}
	}
}
