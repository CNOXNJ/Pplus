/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
package com.csc.fsg.life.xg.treenodes;

import java.util.Enumeration;

import javax.swing.tree.*;


/**
 * @author mgandham
 */
public class HideableTreeNode extends DefaultMutableTreeNode {
    
	private static final long serialVersionUID = -443502721063122138L;
	protected boolean isVisible;
	protected boolean isDropped;
	protected boolean isDragged;
	protected boolean isDraggedNDropped;
	protected boolean assignedValue;
	protected short conflict = XGTreeNode.NO_CONFLICT;
	protected boolean isUsedInMap = false;

	public HideableTreeNode() {
		super();
	}

	public HideableTreeNode(Object arg0) {
		super(arg0);
	}

	public HideableTreeNode(Object arg0, boolean arg1) {
		super(arg0, arg1);
	}
	
    public TreeNode getChildAt(int index, boolean filterIsActive) {
        if (!filterIsActive) {
            return super.getChildAt(index);
        }
        if (children == null) {
            throw new ArrayIndexOutOfBoundsException("node has no children");
        }
        int realIndex = -1;
        int visibleIndex = -1;
        Enumeration enumeration = children.elements();
        while (enumeration.hasMoreElements()) {
            XGTreeNode node = (XGTreeNode) enumeration.nextElement();
            if (node.isVisible()) {
                visibleIndex++;
            }
            realIndex++;
            if (visibleIndex == index) {
                return (TreeNode) children.elementAt(realIndex);
            }
        }

        throw new ArrayIndexOutOfBoundsException("index unmatched");
    }

    public int getChildCount(boolean filterIsActive) {
        if (!filterIsActive) {
            return super.getChildCount();
        }
        if (children == null) {
            return 0;
        }

        int count = 0;
        Enumeration enumeration = children.elements();
        while (enumeration.hasMoreElements()) {
            XGTreeNode node = (XGTreeNode) enumeration.nextElement();
            if (node.isVisible()) {
                count++;
            }
        }
        return count;
    }

    public void setVisible(boolean visible) {
        this.isVisible = visible;
    }

    public boolean isVisible() {

        if (this.getChildCount() > 0) {
            Enumeration enumeration = children.elements();
            while (enumeration.hasMoreElements()) {
                XGTreeNode node = (XGTreeNode) enumeration.nextElement();
                if (node.isVisible()) {
                    setVisible(true);
                }
            }
        } else {
            if (isDragged || isDraggedNDropped || isDropped
                    || assignedValue || isRoot())
                isVisible = true;
            if(conflict != XGTreeNode.NO_CONFLICT ){
            	isVisible = isUsedInMap;
            	if( conflict == XGTreeNode.PATH_NEW )
            		isVisible = true;
            }
        }

        return isVisible;
    }

}
