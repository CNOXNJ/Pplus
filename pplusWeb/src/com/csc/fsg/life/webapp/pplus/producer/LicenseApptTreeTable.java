package com.csc.fsg.life.webapp.pplus.producer;


import java.io.Serializable;

import org.apache.myfaces.custom.tree.DefaultMutableTreeNode;
import org.apache.myfaces.custom.tree.model.DefaultTreeModel;

/**
 *  Data for the License/Appointment hierarchy support.
 */
public class LicenseApptTreeTable
	implements Serializable
{
    private DefaultTreeModel treeModel;

	
    /**
     * @param treeModel The treeModel.
     */
    public LicenseApptTreeTable(DefaultTreeModel treeModel)
    {
        this.treeModel = treeModel;
    }

    /**
     * <p>
     * Default constructor.
     * </p>
     */
    public LicenseApptTreeTable()
    {
		System.out.println("Building Tree Table for Lic.");
        DefaultMutableTreeNode root = new DefaultMutableTreeNode(new LicenseItem(1, "XY", "9001", "XY 9001"));
        DefaultMutableTreeNode a = new DefaultMutableTreeNode(new LicenseItem(2, "A", "9001", "A 9001"));
        root.insert(a);
        DefaultMutableTreeNode b = new DefaultMutableTreeNode(new LicenseItem(3, "B", "9001", "B 9001"));
        root.insert(b);
        DefaultMutableTreeNode c = new DefaultMutableTreeNode(new LicenseItem(4, "C", "9001", "C 9001"));
        root.insert(c);

        DefaultMutableTreeNode node = new DefaultMutableTreeNode(new LicenseItem(5, "a1", "9002", "a1 9002"));
        a.insert(node);
        node = new DefaultMutableTreeNode(new LicenseItem(6, "a2", "9002", "a2 9002"));
        a.insert(node);
        node = new DefaultMutableTreeNode(new LicenseItem(7, "a3", "9002", "a3 9002"));
        a.insert(node);
        node = new DefaultMutableTreeNode(new LicenseItem(8, "b", "9002", "b 9002"));
        b.insert(node);

        a = node;
        node = new DefaultMutableTreeNode(new LicenseItem(9, "x1", "9003", "x1 9003"));
        a.insert(node);
        node = new DefaultMutableTreeNode(new LicenseItem(9, "x2", "9003", "x2 9003"));
        a.insert(node);
        
        this.treeModel = new DefaultTreeModel(root);
    }

    /**
     * @return Returns the treeModel.
     */
    public DefaultTreeModel getTreeModel()
    {
        return treeModel;
    }

    /**
     * @param treeModel The treeModel to set.
     */
    public void setTreeModel(DefaultTreeModel treeModel)
    {
        this.treeModel = treeModel;
    }
}
