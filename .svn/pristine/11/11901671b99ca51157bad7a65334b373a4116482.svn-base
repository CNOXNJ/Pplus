/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
package com.csc.fsg.life.xg.ui.actions;

import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import javax.swing.*;
import javax.swing.tree.TreePath;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.XGObject;
import com.csc.fsg.life.xg.dbtable.MapElement;
import com.csc.fsg.life.xg.dbtable.MapElementSourcePath;
import com.csc.fsg.life.xg.dbtable.XGMap;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.clientutils.*;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.xgtree.XGMapTreeMenuListener;
import com.csc.fsg.life.xg.ui.xgtree.XGTree;

public class ActionAssignValue extends AbstractAction {

	private static final long serialVersionUID = -3339750818330826630L;
	private XGTreeNode node;
	private DNDFrame parentFrame;
	private XGTree tree;
	private JInternalFrame internalFrame;
	private JTextField jtf;

	public ActionAssignValue(String s, XGTreeNode node, DNDFrame parentFrame,
			XGTree tree) {

		super(s);
		this.node = node;
		this.parentFrame = parentFrame;
		this.tree = tree;
	}

	public void actionPerformed(ActionEvent event) {

		try {
			String actionCommand = event.getActionCommand();
			if (ActionConstants.BUTTON_OK.equalsIgnoreCase(actionCommand)) {

				// String str = JOptionPane.showInternalInputDialog(parentFrame,
				// "Enter The Value");
				String str = jtf.getText();
				if (str != null) {
					String edit = getValue(Action.NAME).toString();
					if (XGMapTreeMenuListener.EDIT_VALUE.equals(edit)){

						XGTreeNode parentNode = (XGTreeNode) node.getParent();
						String initialPath = node.toString();
						node.setUserObject(new XGObject(str));
						XGMap map = parentFrame.getMap();
						String parentPath = new TreePath(parentNode.getPath()).toString();
						MapElement me = map.getMapElement(parentPath);
						MapElementSourcePath mesp = me.getMapElementSrcPath(initialPath);
						if (mesp == null) {
							mesp = new MapElementSourcePath();
						}
						mesp.setSourcePath(node.toString());
						mesp.setType(MapElementSourcePath.CONSTANT_VALUE);
					} else {

						XGTreeNode draggedNDroppedNode = new XGTreeNode(str);
						draggedNDroppedNode.setAssignedValue(true);

						XGTreeModel model = (XGTreeModel) tree.getModel();

						model.insertNodeInto(draggedNDroppedNode, node, 0);
						node.setDropped(true);
						// node.setAssignedValue(true);
						draggedNDroppedNode.setDraggedNdropped(true);
						draggedNDroppedNode.setNodeValue(new XGObject(str));

						Set<MapElement> invalidMapElems = parentFrame.getMap().getInvalidMapElems();
						List<MapElement> tobeDeleted = new ArrayList<MapElement>();
						for (MapElement mapElement : invalidMapElems) {
							if( mapElement.getPathIndicator() != MapElement.MISSING_SOURCE_PATHS )
								continue;
							String completePath = node.getCompletePath(Constants.TREE_PATH_DELIMTER);
							if( completePath.endsWith(mapElement.getTargetPath())){
								tobeDeleted.add(mapElement);
							}
						}
						invalidMapElems.removeAll(tobeDeleted);
					}
					tree.expandPath(new TreePath(node.getPath()));
					tree.updateUI();
				}
				internalFrame.dispose();
			} else if (ActionConstants.BUTTON_CANCEL.equalsIgnoreCase(actionCommand)) {
				internalFrame.dispose();
			} else {
				showInputDialog(actionCommand);
			}

		} catch (XGException e) {
			e.printStackTrace();
		}
	}

	private void showInputDialog(String actionCommand) {

		jtf = new JTextField();
		jtf.setDocument(new JTextFieldFilter(JTextFieldFilter.ALPHA_NUMERIC
				+ JTextFieldFilter.XML_ALLOWED_CHARS + JTextFieldFilter.SPACE));
		Dimension size = new Dimension(jtf.getPreferredSize().width,
				jtf.getPreferredSize().height + 3);
		jtf.setMaximumSize(size);
		jtf.setPreferredSize(size);

		if (XGMapTreeMenuListener.EDIT_VALUE.equals(actionCommand)){
			String existingValue = node.toString();
			if(existingValue != null){
				jtf.setText(existingValue);
			}
		}

		RoundedButton okBtn = new RoundedButton(ActionConstants.BUTTON_OK);
		okBtn.setActionCommand(ActionConstants.BUTTON_OK);
		okBtn.addActionListener(this);

		RoundedButton cancelBtn = new RoundedButton(ActionConstants.BUTTON_CANCEL);
		cancelBtn.setActionCommand(ActionConstants.BUTTON_CANCEL);
		cancelBtn.addActionListener(this);
		Object[] btns = new Object[] { okBtn, cancelBtn };

		JOptionPane jop = new JOptionPane(jtf, JOptionPane.PLAIN_MESSAGE,
				JOptionPane.OK_CANCEL_OPTION, null, btns);
		internalFrame = jop.createInternalFrame(parentFrame, actionCommand);
		internalFrame.setVisible(true);
		internalFrame.setFrameIcon(parentFrame.getParentFrame().getCscIcon());
	}
}
