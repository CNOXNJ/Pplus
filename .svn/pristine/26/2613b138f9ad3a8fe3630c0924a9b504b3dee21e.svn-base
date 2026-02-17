package com.csc.fsg.life.pw.client.mdi;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;

import javax.swing.*;
import javax.swing.tree.*;

import com.csc.fsg.life.pw.common.stream.WhereUsedStream;
import com.csc.fsg.life.pw.common.stream.WhereUsedBean;
import com.csc.fsg.life.pw.common.stream.TablePtrBean;
import com.csc.fsg.life.pw.client.ClientConfig;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.util.ImageLoader;

/* Modifications: ENH761, ENH961 */

/**
 * Dialog to display "Where Used" results
 */
public class WhereUsedDialog implements ActionListener {
	private JTree _tree;
	private ProductWizardApplet parent;
	private String title = null;
	private JInternalFrame dialog = null;
	
	public WhereUsedDialog(WhereUsedStream wus, ProductWizardApplet parent, String title)
	{
		this.parent = parent;
		this.title = title;
		init(wus);
	}
	
	private void init(WhereUsedStream wus)
	{
		DefaultMutableTreeNode root = new DefaultMutableTreeNode();
		
		Iterator itPlans = wus.getPlans().iterator();
		StringBuffer sb = new StringBuffer();
		while ( itPlans.hasNext() ) {
			WhereUsedBean plan = (WhereUsedBean) itPlans.next();
			String nodeText;
			if ( plan.getPlanCode().equals(WhereUsedStream.ORPHAN_PLAN) ) {
				nodeText = "Orphan Subset";
			}else if(ClientConfig.getInstance().isCompDesigner()){
				nodeText = "Plan Code: " + plan.getPlanCode();
			}else{
				nodeText = plan.getPlanCode() + " ("
					+ plan.getProductPrefix() + plan.getProductSuffix()
					+ ", " + plan.getIssueState()
					+ ", " + plan.getLineOfBusiness()
					+ ", " + plan.getEffectiveDate() + ")";
			}
			DefaultMutableTreeNode planNode = new DefaultMutableTreeNode(nodeText);
			root.add(planNode);
			Iterator itHierarchy = plan.getHierarchy().iterator();
			DefaultMutableTreeNode parentNode = planNode;
			
			if(ClientConfig.getInstance().isCompDesigner()){
				while ( itHierarchy.hasNext() ) {
					TablePtrBean ptr = (TablePtrBean) itHierarchy.next();
					nodeText = ptr.getTableName() + " (" + "TableId:" + ptr.getTablePtrId().trim() + ")";
					DefaultMutableTreeNode childNode = new DefaultMutableTreeNode(nodeText);
					parentNode.add(childNode);
					parentNode = childNode;
				}
			}else{
			  while ( itHierarchy.hasNext() ) {
				TablePtrBean ptr = (TablePtrBean) itHierarchy.next();
				nodeText = ptr.getTableName() + " (" + ptr.getTableDDLName() + "~"
					+ ptr.getTablePtrSubset().trim();
				  if ( ptr.getTablePtrVar() != null && ptr.getTablePtrVar().trim().length() > 0 )
					nodeText += "~" + ptr.getTablePtrVar();
				nodeText += ")";
				DefaultMutableTreeNode childNode = new DefaultMutableTreeNode(nodeText);
				parentNode.add(childNode);
				parentNode = childNode;
			}
		  }
		}
		
		_tree = new JTree(root);
		_tree.setRootVisible(true);
		expandAll(_tree, true);
		
		DefaultTreeCellRenderer renderer = new DefaultTreeCellRenderer();
		renderer.setLeafIcon(ImageLoader.LEAF_NODE);
		renderer.setOpenIcon(ImageLoader.PARENT_TABLE);
		renderer.setClosedIcon(ImageLoader.PARENT_TABLE);
		_tree.setCellRenderer(renderer);
		    
		JOptionPane optionPane = new JOptionPane();

		dialog = optionPane.createInternalFrame(parent, title);
		dialog.setSize(400, 300);
		/*
		// set location just offset down from and to right of current table
		Point parentLocation = parent.getCurrentFrame().getLocation();
		Point tableLocation = parent.getCurrentFrame().getTableScrollPane().getLocation();
		parentLocation.x += tableLocation.x + 20;
		parentLocation.y += tableLocation.y + 70;
		dialog.setLocation(parentLocation);
		*/
	    // ENH961 - Center frame
	    Dimension size = dialog.getSize();
		Dimension rootSize = ProductWizardApplet.getInstance().getSize();
	    dialog.setBounds((rootSize.width - size.width) / 2,
	              (rootSize.height - size.height) / 2,
	               size.width, size.height);
	    
		dialog.setMaximizable(true);
		dialog.setIconifiable(true);
		dialog.setClosable(true);
		JPanel container = new JPanel();

		container.setLayout(new BorderLayout());

		JPanel buttonsPanel = new JPanel();
		JButton okButton = new JButton("OK");

		okButton.addActionListener(this);
		buttonsPanel.add(okButton);

		container.add(buttonsPanel, BorderLayout.SOUTH);

		JScrollPane scrollPane = new JScrollPane(_tree,
		        ScrollPaneConstants.VERTICAL_SCROLLBAR_AS_NEEDED,
		        ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);

		container.add(scrollPane);
		dialog.setContentPane(container);
		dialog.setResizable(true);
	}
	
	public void actionPerformed(ActionEvent ae) {
		if (ae.getActionCommand().equals("OK")) {
			dialog.dispose();
		}
	}
	
	public void show() {
		dialog.setFrameIcon(ImageLoader.getFrameIcon());
		parent.getDesktopPane().add(dialog, new Integer(2));
		dialog.setVisible(true);
	}
    
	// If expand is true, expands all nodes in the tree.
    // Otherwise, collapses all nodes in the tree.
    private void expandAll(JTree tree, boolean expand) {
        TreeNode root = (TreeNode)tree.getModel().getRoot();
    
        // Traverse tree from root
        expandAll(tree, new TreePath(root), expand);
    }
    
    private void expandAll(JTree tree, TreePath parent, boolean expand) {
        // Traverse children
        TreeNode node = (TreeNode)parent.getLastPathComponent();
        if (node.getChildCount() >= 0) {
            for (Enumeration e=node.children(); e.hasMoreElements(); ) {
                TreeNode n = (TreeNode)e.nextElement();
                TreePath path = parent.pathByAddingChild(n);
                expandAll(tree, path, expand);
            }
        }
    
        // Expansion or collapse must be done bottom-up
        if (expand) {
            tree.expandPath(parent);
        } else {
            tree.collapsePath(parent);
        }
    }

}
