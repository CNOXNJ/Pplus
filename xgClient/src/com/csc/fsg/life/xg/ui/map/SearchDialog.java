/*
 * Technical Enhancement #T0107 (Re-Mapper)
 * Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ui.map;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDesktopPane;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.tree.TreePath;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.clientutils.Utils;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.mapper.XGSrcTree;
import com.csc.fsg.life.xg.ui.mapper.XGTrgTree;
import com.csc.fsg.life.xg.ui.rulesnfunctions.FunctionFrame;
import com.csc.fsg.life.xg.ui.rulesnfunctions.RulesFrame;
import com.csc.fsg.life.xg.ui.transformation.NewTransformationFrame;
import com.csc.fsg.life.xg.ui.xgtree.XGTree;

public class SearchDialog implements ActionListener {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private JPanel mainPanel;
	private javax.swing.JRadioButton destRadio;
	private javax.swing.JRadioButton srcRadio;
	private JButton cancelBtn;
	private JButton findBtn;
	private JButton findNextBtn;
	private JButton findPrevBtn;
	private javax.swing.JComboBox findFld;
	public static final String SEARCH_FRAME = "SearchFrame";
	private javax.swing.JRadioButton ruleRadio;
	private javax.swing.JRadioButton functionRadio;
	private DNDFrame parentFrame;
	private JInternalFrame searchFrame;
	private ButtonGroup treeGroup;
	private JLabel statusLabel = new JLabel("");
	private XGTreeNode selectedNode;
	private XGTree selectedTree;
	private JCheckBox matchCase;
	private JCheckBox wholeWord;
	private JCheckBox markAllmatches;

	public SearchDialog(DNDFrame parentFrame, XGTreeNode node, XGTree tree) {
		this.parentFrame = parentFrame;
		this.selectedNode = node;
		this.selectedTree = tree;
		initComponents();

		setDefaults();
		searchFrame = new JOptionPane().createInternalFrame(parentFrame, "Search");
		findFld.addKeyListener(new DialogKeyListener());
		searchFrame.addKeyListener(new DialogKeyListener());
		if (selectedNode != null)
			searchFrame.setTitle("Search  [" + selectedNode.toString() + "]");
		searchFrame.setClosable(true);
		searchFrame.setName(SEARCH_FRAME);
		searchFrame.setContentPane(mainPanel);
		searchFrame.setSize(345, 225);
		Utils.centerComponent(searchFrame, parentFrame);
		searchFrame.setResizable(false);
		searchFrame.setVisible(true);
		searchFrame.setFrameIcon(parentFrame.getParentFrame().getCscIcon());
	}

	class DialogKeyListener extends KeyAdapter {

		public void perform(KeyEvent evt) {
			log.info("Key listener");
			if (evt.getKeyCode() == KeyEvent.VK_ESCAPE)
				searchFrame.dispose();
			if (evt.getKeyCode() == KeyEvent.VK_ENTER) {
				try {
					search(findBtn);
				} catch (Exception e) {
					log.info("Search Failed");
				}
			}
			if (evt.getKeyCode() == KeyEvent.VK_F3) {
				try {
					search(findNextBtn);
				} catch (Exception e) {
					log.info("Search Failed");
				}
			}
		}

		public void keyPressed(KeyEvent evt) {
			perform(evt);
		}

		public void keyReleased(KeyEvent e) {
			perform(e);
		}

		public void keyTyped(KeyEvent e) {
			perform(e);
		}
	}

	private void setDefaults() {
		JDesktopPane desktopPane = parentFrame.getParentFrame().getDesktopPane();
		if (parentFrame == null || desktopPane == null)
			return;
		if (selectedTree != null) {
			if (selectedTree instanceof XGSrcTree)
				srcRadio.setSelected(true);
			else
				destRadio.setSelected(true);
			return;
		}
		srcRadio.setSelected(true);

		// get the top most component which is at index 0
		Component selFrame = desktopPane.getComponent(0);
		if (selFrame == null) return;
		if (selFrame instanceof DNDFrame) {
			if (parentFrame.getFocusOwner() instanceof XGTrgTree)
				destRadio.setSelected(true);
		} else if (selFrame instanceof RulesFrame) {
			ruleRadio.setSelected(true);
		} else if ((selFrame instanceof FunctionFrame)
				|| (selFrame instanceof NewTransformationFrame)) {
			functionRadio.setSelected(true);
		}
	}

	private void initComponents() {

		mainPanel = new JPanel(new BorderLayout());
		JPanel leftPanel = new JPanel(new BorderLayout());
		JPanel leftBottomPanel = new JPanel();

		JPanel radioPanel = getRadioPanel();
		JPanel checkPanel = getCheckPanel();
		JPanel actionPanel = getActionPanel();
		JPanel criteriaPanel = getCriteriaPanel();

		mainPanel.add(leftPanel, BorderLayout.CENTER);

		leftPanel.add(criteriaPanel, BorderLayout.NORTH);

		BoxLayout bottomLayout = new BoxLayout(leftBottomPanel,
				BoxLayout.X_AXIS);
		leftBottomPanel.setLayout(bottomLayout);
		leftBottomPanel.add(radioPanel);
		leftBottomPanel.add(checkPanel);
		radioPanel.setBorder(BorderFactory.createTitledBorder("Tree"));
		checkPanel.setBorder(BorderFactory.createTitledBorder("Match Options"));
		// leftBottomPanel.add(Box.createRigidArea(new Dimension(20,0)));
		// leftBottomPanel.setBorder(BorderFactory.createTitledBorder("Options"));

		leftPanel.add(leftBottomPanel, BorderLayout.CENTER);
		leftPanel.add(actionPanel, BorderLayout.EAST);

		statusLabel.setFont(new Font("Times New Roman", Font.BOLD, 12));
		statusLabel.setForeground(Color.black);
		statusLabel.setText("Results:");
		statusLabel.setBorder(BorderFactory.createEtchedBorder());

		mainPanel.add(statusLabel, BorderLayout.SOUTH);
	}

	private JPanel getCheckPanel() {
		JPanel checkPanel = new JPanel();
		BoxLayout radioLayout = new BoxLayout(checkPanel, BoxLayout.Y_AXIS);
		checkPanel.setLayout(radioLayout);

		matchCase = new JCheckBox();
		wholeWord = new JCheckBox();
		markAllmatches = new JCheckBox();
		JCheckBox startsWith = new JCheckBox();
		JCheckBox endsWith = new JCheckBox();

		matchCase.setText("Case sensitive");
		checkPanel.add(matchCase);

		wholeWord.setText("Exact word");
		checkPanel.add(wholeWord);

		markAllmatches.setText("Mark All");
		checkPanel.add(markAllmatches);

		checkPanel.add(Box.createGlue());

		startsWith.setText("Starts With");
		// checkPanel.add(startsWith);

		endsWith.setText("Ends With");
		// checkPanel.add(endsWith);

		return checkPanel;
	}

	private JPanel getCriteriaPanel() {
		JPanel criteriaPanel = new JPanel(new BorderLayout());
		findFld = new javax.swing.JComboBox(parentFrame.getSearchWordsCache());
		findFld.setEditable(true);
		findFld.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				String searchStr = findFld.getEditor().getItem().toString();
				if (searchStr.trim().length() < 3)
					return;
				Vector<String> cache = parentFrame.getSearchWordsCache();
				if (cache.isEmpty()) 
					cache.add("");
				
				if (!cache.contains(searchStr))
					cache.add(1, searchStr);
				try {
					search(findBtn);
				} catch (Exception e1) {
					log.info("Search Failed:" + e1.getMessage());
				}
				SwingUtilities.updateComponentTreeUI(findFld);
			}

		});

		criteriaPanel.add(findFld, BorderLayout.NORTH);
		criteriaPanel.setBorder(BorderFactory.createTitledBorder("Enter text:"));
		return criteriaPanel;
	}

	private JPanel getActionPanel() {
		JPanel actionPanel2 = new JPanel(new BorderLayout());
		JPanel actionPanel = new JPanel(new GridLayout(3, 1));

		findBtn = new JButton();
		findNextBtn = new JButton();
		findPrevBtn = new JButton();
		cancelBtn = new JButton();

		findBtn.setText("Find");
		findNextBtn.setText("Next");
		findPrevBtn.setText("Previous");
		// findBtn.setEnabled(false);
		findNextBtn.setEnabled(false);
		findPrevBtn.setEnabled(false);
		findBtn.addActionListener(this);
		findNextBtn.addActionListener(this);
		findPrevBtn.addActionListener(this);

		actionPanel.add(findBtn);

		cancelBtn.setText("Close");
		cancelBtn.addActionListener(this);

		actionPanel.add(findNextBtn);
		actionPanel.add(findPrevBtn);

		actionPanel2.add(cancelBtn, BorderLayout.SOUTH);
		actionPanel2.add(actionPanel, BorderLayout.NORTH);
		actionPanel2.setBorder(BorderFactory.createTitledBorder("Action"));
		return actionPanel2;
	}

	private JPanel getRadioPanel() {
		JPanel radioPanel = new JPanel();
		BoxLayout radioLayout = new BoxLayout(radioPanel, BoxLayout.Y_AXIS);
		radioPanel.setLayout(radioLayout);

		srcRadio = new javax.swing.JRadioButton();
		destRadio = new javax.swing.JRadioButton();
		ruleRadio = new javax.swing.JRadioButton();
		functionRadio = new javax.swing.JRadioButton();

		// get the top most component which is at index 0
		Component selframe = parentFrame.getParentFrame().getDesktopPane().getComponent(0);
		if ((selframe instanceof RulesFrame)
				|| (selframe instanceof NewTransformationFrame)
				|| (selframe instanceof FunctionFrame)) {
			srcRadio.setEnabled(false);
			destRadio.setEnabled(false);
		}
		if (selframe instanceof RulesFrame)
			functionRadio.setEnabled(false);
		else if ((selframe instanceof FunctionFrame)
				|| (selframe instanceof NewTransformationFrame))
			ruleRadio.setEnabled(false);
		else {
			ruleRadio.setEnabled(false);
			functionRadio.setEnabled(false);
			if (selectedTree != null) {
				if (selectedTree instanceof XGSrcTree) {
					srcRadio.setEnabled(true);
					destRadio.setEnabled(false);
				} else {
					srcRadio.setEnabled(false);
					destRadio.setEnabled(true);
				}
			}
		}

		srcRadio.setText("Source Tree");
		radioPanel.add(srcRadio);

		destRadio.setText("Destination Tree");
		radioPanel.add(destRadio);

		ruleRadio.setText("Rule Tree");
		radioPanel.add(ruleRadio);

		functionRadio.setText("Function Tree");
		radioPanel.add(functionRadio);

		treeGroup = new ButtonGroup();
		treeGroup.add(srcRadio);
		treeGroup.add(destRadio);
		treeGroup.add(ruleRadio);
		treeGroup.add(functionRadio);
		radioPanel.add(Box.createGlue());
		return radioPanel;
	}

	public void actionPerformed(ActionEvent ae) {
		Object src = ae.getSource();
		if (src.equals(cancelBtn))
			searchFrame.dispose();
		else
			try {
				search(src);
			} catch (Exception e) {
				log.error("", e);
			}
	}

	private List<XGTreeNode> allMatches = new ArrayList<XGTreeNode>();
	private int currentMatchIndex = 0;

	public void search(Object src) throws Exception {

		String str = findFld.getSelectedItem().toString();
		boolean findAll = src.equals(findBtn);
		boolean findNext = src.equals(findNextBtn);
		boolean findPrev = src.equals(findPrevBtn);

		boolean matchCaseChk = matchCase.isSelected();
		boolean matchWholewordChk = wholeWord.isSelected();

		if (str.trim().equals("") || str.trim().length() < 3) {
			JOptionPane.showMessageDialog(parentFrame, "Enter Search Item of atleast 3 characters");
			return;
		}

		if (selectedNode != null) {
			// SEARCH FROM TREE RIGHT-CLICK
		} else if (srcRadio.isSelected())
			selectedTree = parentFrame.getSourceTree();
		else if (destRadio.isSelected())
			selectedTree = parentFrame.getTargetTree();
		else if (ruleRadio.isSelected()) {
			RulesFrame rf = (RulesFrame) getRulesFrame(parentFrame);
			if (rf == null) {
				// THIS SHOULD NEVER HAPPEN
				JOptionPane.showMessageDialog(parentFrame, "No Active Rules Frame");
				return;
			}
			selectedTree = rf.getRuleTree();
		} else if (functionRadio.isSelected()) {
			FunctionFrame ff = (FunctionFrame) getFunctionsFrame(parentFrame);
			if (ff == null) {
				// LOOK FOR NEWTRANSFORMATIONFRAME
				NewTransformationFrame ntf = (NewTransformationFrame) getTransformationsFrame(parentFrame);
				if (ntf != null)
					selectedTree = ntf.getFunctionTree();
				else {
					// THIS SHOULD NEVER HAPPEN
					JOptionPane.showMessageDialog(parentFrame, "No Active Functions Frame");
					return;
				}
			} else
				selectedTree = ff.getRuleTree();
		}

		XGTreeModel model = (XGTreeModel) selectedTree.getModel();

		// For finding First Occurence...
		// XGTreeNode node = model.findFirstOne(str, false);
		// For finding Last occurence use ...
		// XGTreeNode node = (XGTreeNode) model.findLastOne(str, false);

		if (findNext) {
			if (currentMatchIndex >= allMatches.size() - 1) {
				updateStatusLabel("Item not found");
				return;
			}
			XGTreeNode node = allMatches.get(++currentMatchIndex);
			if (currentMatchIndex >= allMatches.size() - 1)
				findNextBtn.setEnabled(false);
			findPrevBtn.setEnabled(true);
			TreePath nextPath = new TreePath(node.getPath());
			selectedTree.setSelectionPath(nextPath);
			updateStatusLabel(" '"+str+"' Matched index:"+currentMatchIndex);
			selectedTree.scrollPathToVisible(nextPath);
		} else if (findPrev) {
			if (currentMatchIndex <= 0) {
				updateStatusLabel("Item not found");
				return;
			}
			XGTreeNode node = allMatches.get(--currentMatchIndex);
			if (currentMatchIndex <= 0)
				findPrevBtn.setEnabled(false);
			findNextBtn.setEnabled(true);
			TreePath nextPath = new TreePath(node.getPath());
			selectedTree.setSelectionPath(nextPath);
			updateStatusLabel(" '"+str+"' Matched index:"+currentMatchIndex);
			selectedTree.scrollPathToVisible(nextPath);
		} else if (findAll) {
			allMatches.clear();
			currentMatchIndex = 0;
			if (selectedNode != null) {
				allMatches = model.findAllSubtree(str, selectedNode, false, false, false);
			} else
				allMatches = model.findAll(str, (XGTreeNode) model.getRoot(), false, matchCaseChk, matchWholewordChk);
			if (allMatches.size() == 0) {
				updateStatusLabel("Item not found");
				return;
			}

			if (markAllmatches.isSelected()) {
				TreePath[] paths = new TreePath[allMatches.size()];
				if (allMatches != null) {
					for (int i = 0; i < allMatches.size(); i++) {
						XGTreeNode node = allMatches.get(i);
						paths[i] = new TreePath(node.getPath());
					}
					selectedTree.setSelectionPaths(paths);
					updateStatusLabel(" Found " + allMatches.size()
							+ " matches for " + str);
					selectedTree.scrollPathToVisible(paths[0]);
					if (allMatches.size() > 1) {
						findNextBtn.setEnabled(true);
						// findPrevBtn.setEnabled(true);
					}
				}
				return;
			}
			XGTreeNode node = allMatches.get(currentMatchIndex);
			TreePath nextPath = new TreePath(node.getPath());
			selectedTree.setSelectionPath(nextPath);
			updateStatusLabel(" Found " + allMatches.size() + " matches for "
					+ str);
			selectedTree.scrollPathToVisible(nextPath);
			if (allMatches.size() > 1) {
				findNextBtn.setEnabled(true);
				// findPrevBtn.setEnabled(true);
			}
		}
	}

	private JInternalFrame getTransformationsFrame(DNDFrame frame) {
		JDesktopPane jdp = frame.getParentFrame().getDesktopPane();
		JInternalFrame[] allFrames = jdp.getAllFrames();
		for (int i = 0; i < allFrames.length; i++) {
			if (allFrames[i] instanceof NewTransformationFrame)
				return allFrames[i];
		}
		return null;
	}

	private void updateStatusLabel(String s) {
		statusLabel.setText(s);
		if (s.trim().equals("Item not found"))
			statusLabel.setForeground(Color.red);
		else
			statusLabel.setForeground(Color.blue);
		statusLabel.updateUI();
	}

	private JInternalFrame getRulesFrame(DNDFrame frame) {
		JDesktopPane jdp = frame.getParentFrame().getDesktopPane();
		JInternalFrame[] allFrames = jdp.getAllFrames();
		for (int i = 0; i < allFrames.length; i++) {
			if (allFrames[i] instanceof RulesFrame)
				return allFrames[i];
		}
		return null;
	}

	private JInternalFrame getFunctionsFrame(DNDFrame frame) {
		JDesktopPane jdp = frame.getParentFrame().getDesktopPane();
		JInternalFrame[] allFrames = jdp.getAllFrames();
		for (int i = 0; i < allFrames.length; i++) {
			if (allFrames[i] instanceof FunctionFrame)
				return allFrames[i];
		}
		return null;
	}
}
