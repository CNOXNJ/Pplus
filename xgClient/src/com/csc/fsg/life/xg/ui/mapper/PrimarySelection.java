/*
 * Technical Enhancement #T0107 (Re-Mapper)
 * Technical Enhancement #T0106
 */
 package com.csc.fsg.life.xg.ui.mapper;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.tree.TreePath;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.MapElement;
import com.csc.fsg.life.xg.dbtable.XGMap;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.clientutils.RoundedButton;
import com.csc.fsg.life.xg.ui.clientutils.Utils;
import com.csc.fsg.life.xg.utils.Converter;

public class PrimarySelection extends JInternalFrame {

	private static final long serialVersionUID = -3284851802770996576L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	private JPanel jContentPane1 = null;
	private JPanel jPanel = null;
	private JPanel jPanel1 = null;
	private JScrollPane jScrollPane = null;
	private JTree sourceTree = null;
	private JLabel jLabel = null;
	private JTextField primaryPathField = null;
	private RoundedButton clearButton = null;
	private RoundedButton applyButton = null;
	private RoundedButton cancelButton = null;
	private JPanel jPanel2 = null;

	private DNDFrame parentFrame = null;
	private XGTreeNode currentTargetNode = null;

	public PrimarySelection(DNDFrame parentFrame, XGTreeNode targetNode) {
		super();
		this.parentFrame = parentFrame;
		this.currentTargetNode = targetNode;
		this.setContentPane(getJContentPane1());
		this.setEnabled(true);
		this.setVisible(true);
		this.setResizable(true);
		selectPrimaryNode();
		Utils.setRelativeSize(this, parentFrame, 1.55, 1.6);
		this.setTitle("Select a node for primary");
		this.setFont(new java.awt.Font("Dialog", 0, 12));
		this.setFrameIcon(parentFrame.getParentFrame().getCscIcon());
	}

	private void selectPrimaryNode() {
		XGTreeModel srcmodel = (XGTreeModel) parentFrame.getSourceTree().getModel();
		TreePath primPath = getPrimaryTreePath(srcmodel);
		if (primPath != null) {
			sourceTree.setSelectionPath(primPath);
			sourceTree.scrollPathToVisible(primPath);
		}
	}

	private javax.swing.JPanel getJContentPane1() {
		if (jContentPane1 == null) {
			jContentPane1 = new javax.swing.JPanel();
			java.awt.BorderLayout layBorderLayout2 = new java.awt.BorderLayout();
			jContentPane1.setLayout(layBorderLayout2);
			jContentPane1.add(getJPanel(), java.awt.BorderLayout.SOUTH);
			jContentPane1.add(getJPanel2(), java.awt.BorderLayout.CENTER);
		}
		return jContentPane1;
	}

	private javax.swing.JPanel getJPanel() {
		if (jPanel == null) {
			jPanel = new javax.swing.JPanel();
			java.awt.FlowLayout layFlowLayout2 = new java.awt.FlowLayout();
			jPanel.setLayout(layFlowLayout2);
			jPanel.add(getApplyButton(), null);
			jPanel.add(getCancelButton(), null);
		}
		return jPanel;
	}

	private javax.swing.JPanel getJPanel1() {
		if (jPanel1 == null) {
			jPanel1 = new javax.swing.JPanel();
			javax.swing.BoxLayout layBoxLayout5 = new javax.swing.BoxLayout(
					jPanel1, javax.swing.BoxLayout.X_AXIS);
			jPanel1.setLayout(layBoxLayout5);
			jPanel1.add(getJLabel(), null);
			jPanel1.add(getPrimaryPathField(), null);
			jPanel1.add(getClearButton(), null);
		}
		return jPanel1;
	}

	private javax.swing.JScrollPane getJScrollPane() {
		if (jScrollPane == null) {
			jScrollPane = new javax.swing.JScrollPane();
			jScrollPane.setViewportView(getSourceTree());
		}
		return jScrollPane;
	}

	private javax.swing.JTree getSourceTree() {
		XGTreeModel srcmodel = (XGTreeModel) parentFrame.getSourceTree().getModel();
		sourceTree = new JTree(srcmodel);

		sourceTree.addTreeSelectionListener(new TreeSelectionListener() {

			public void valueChanged(TreeSelectionEvent tse) {
				TreePath newPath = tse.getNewLeadSelectionPath();
				if (newPath != null) {
					Object obj = newPath.getLastPathComponent();
					XGTreeNode currentNode = (XGTreeNode) obj;
					if (!currentNode.isAttribute()) {
						String pp = currentNode.getCompletePath(Constants.TREE_PATH_DELIMTER);
						PrimarySelection.this.primaryPathField.setText(Converter.removeString(pp, "Source/"));
						primaryPathField.setToolTipText(buildTooltip(primaryPathField.getText()));
					} else {
						PrimarySelection.this.sourceTree.setSelectionPath(tse.getOldLeadSelectionPath());
					}
				}
			}
		});
		return sourceTree;
	}

	private TreePath getPrimaryTreePath(XGTreeModel srcModel) {
		String primPath = currentTargetNode.getPrimaryPath();
		if (primPath == null || primPath.trim().length() == 0)
			return null;
		String searchStr = (primPath.indexOf(Constants.TREE_PATH_DELIMTER) != -1) ? (primPath.substring(primPath.lastIndexOf(Constants.TREE_PATH_DELIMTER) + 1))
				: primPath;
		try {
			List<XGTreeNode> list = srcModel.findAll(searchStr, (XGTreeNode) srcModel.getRoot(), false, false, false);
			if (list == null || list.isEmpty())
				return null;
			XGTreeNode primaryNode = null;
			for (XGTreeNode treeNode : list) {
				String tComplPath = treeNode.getCompletePath(Constants.TREE_PATH_DELIMTER);
				tComplPath = Converter.removeString(tComplPath, "Source/");
				if (tComplPath.equals(primPath)) {
					primaryNode = treeNode;
					break;
				}
			}
			if (primaryNode != null)
				return new TreePath(primaryNode.getPath());

		} catch (Exception e) {
			log.error("", e);
		}
		return null;
	}

	private javax.swing.JLabel getJLabel() {
		if (jLabel == null) {
			jLabel = new javax.swing.JLabel();
			jLabel.setText("  Primary path  ");
		}
		return jLabel;
	}

	private javax.swing.JTextField getPrimaryPathField() {
		if (primaryPathField == null) {
			primaryPathField = new javax.swing.JTextField(30);

			if (currentTargetNode.getPrimaryPath() != null)
				primaryPathField.setText(currentTargetNode.getPrimaryPath());
			primaryPathField.setEditable(false);
			primaryPathField.setBackground(Color.white);
		}
		return primaryPathField;
	}

	private String buildTooltip(String string) {
		StringTokenizer st = new StringTokenizer(string,
				Constants.TREE_PATH_DELIMTER);
		StringBuffer sb = new StringBuffer();
		sb.append("<HTML><BODY>");
		int i = 0;
		while (st.hasMoreTokens()) {
			sb.append(getTabString(i));
			sb.append(st.nextToken());
			sb.append("<BR>");
			i++;
		}
		return sb.toString().trim();
	}

	private String getTabString(int i) {
		StringBuffer sb = new StringBuffer();
		if (i != 0)
			sb.append("|");
		for (int j = 0; j < i; j++) {
			sb.append("--");
		}
		return sb.toString();
	}

	public static void main(String[] args) {

	}

	private javax.swing.JButton getClearButton() {
		if (clearButton == null) {
			clearButton = new RoundedButton("Clear");
			clearButton.setEnabled(parentFrame.getParentFrame().hasUpdateAuthority());
			clearButton.addActionListener(new ActionListener() {

				public void actionPerformed(ActionEvent ae) {
					checkAndUpdateInvalidPaths();
					PrimarySelection.this.primaryPathField.setText("");
					PrimarySelection.this.sourceTree.clearSelection();
				}

			});
		}
		return clearButton;
	}
	private void checkAndUpdateInvalidPaths() {
		String currentPrimary = PrimarySelection.this.primaryPathField.getText();
		currentPrimary = currentPrimary == null ? "" : currentPrimary.trim();
		Set<MapElement> invalidMapElems = parentFrame.getMap().getInvalidMapElems();
		for (MapElement mapElement : invalidMapElems) {
			if( mapElement.getPrimaryPathIndicator() == MapElement.INVALID_PRIMARY ){
				String invalidPrimary = mapElement.getPrimaryPath().trim();
				if( !invalidPrimary.equals(currentPrimary) ){
					mapElement.setPrimaryPathIndicator(MapElement.VALID_PATH);
					if( (mapElement.getPathIndicator() == MapElement.VALID_PATH ) &&
							(mapElement.getSrcPathsIndicator() == MapElement.VALID_PATH ) &&
							(mapElement.getFuncPathIndicator() == MapElement.VALID_PATH ) &&
							(mapElement.getRulePathIndicator() == MapElement.VALID_PATH )){
						invalidMapElems.remove(mapElement);
						break;
					}
				}
			}
		}
	}

	private javax.swing.JButton getApplyButton() {
		if (applyButton == null) {
			applyButton = new RoundedButton("Apply");
			applyButton.setEnabled(parentFrame.getParentFrame().hasUpdateAuthority());
			applyButton.addActionListener(new ActionListener() {

				public void actionPerformed(ActionEvent ae) {
					String primaryPath = PrimarySelection.this.primaryPathField.getText();
					if (primaryPath == null || primaryPath.trim().length() == 0) {
						PrimarySelection.this.currentTargetNode.setPrimaryPath(null);

						XGMap map = PrimarySelection.this.parentFrame.getMap();
						TreePath path = new TreePath(currentTargetNode.getPath());
						MapElement gRecord = map.getMapElement(path.toString());

						if (gRecord != null && gRecord.getRule().isDefault()) {
							try {
								map.removeMapElement(path.toString());
							} catch (Exception e) {
							}
						}
					} else
						PrimarySelection.this.currentTargetNode.setPrimaryPath(primaryPath);
					checkAndUpdateInvalidPaths();
					parentFrame.setMapDirty();
					PrimarySelection.this.dispose();
					PrimarySelection.this.parentFrame.getTargetTree().revalidate();
				}
			});
		}
		return applyButton;
	}

	private javax.swing.JButton getCancelButton() {
		if (cancelButton == null) {
			cancelButton = new RoundedButton("Cancel");
			cancelButton.addActionListener(new ActionListener() {

				public void actionPerformed(ActionEvent ae) {
					PrimarySelection.this.dispose();
				}
			});
		}
		return cancelButton;
	}

	private javax.swing.JPanel getJPanel2() {
		if (jPanel2 == null) {
			jPanel2 = new javax.swing.JPanel();
			java.awt.BorderLayout layBorderLayout1 = new java.awt.BorderLayout();
			jPanel2.setLayout(layBorderLayout1);
			jPanel2.add(getJPanel1(), java.awt.BorderLayout.SOUTH);
			jPanel2.add(getJScrollPane(), java.awt.BorderLayout.CENTER);
		}
		return jPanel2;
	}
}
