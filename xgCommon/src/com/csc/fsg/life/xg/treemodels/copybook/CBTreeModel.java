package com.csc.fsg.life.xg.treemodels.copybook;

import java.io.Serializable;
import java.util.List;

import com.csc.fsg.life.xg.treemodels.ITreeModel;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.ITreeNode;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;

public class CBTreeModel extends XGTreeModel implements ITreeModel, Serializable {

	private static final long serialVersionUID = -1476477592943548090L;
    private CopyBook userObject = null;

	public CBTreeModel(XGTreeNode root) {
		super(root);
	}

    public int getOccuranceCount(String trgPath) {
        trgPath = XGTreeModel.deleteOccuranceNumber(trgPath);

        Object obj = getTreePathWithNoOccurs(trgPath);

        if (obj != null) {
            if (obj instanceof List) {
                List al = (List) obj;
                if (al.size() > 1)
                    return al.size();
            } else
                return 1;
        }
        // should not happen
        return -1;
    }
    public int isValidDrop(ITreeNode srcNode, ITreeNode trgNode) {
        return srcNode.isValidDrop(trgNode);
    }

    public Object getOutput() {
        return null;
    }
	public CopyBook getUserObject() {
		return userObject;
	}

	public void setUserObject(Object userObject) {
		this.userObject = (CopyBook)userObject;
	}

	public String getType() {
		return COPYBOOK_MODEL;
	}

}
