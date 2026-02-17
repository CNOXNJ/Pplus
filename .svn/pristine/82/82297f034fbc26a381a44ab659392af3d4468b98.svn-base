package com.csc.fsg.life.xg.copybook.translator.tree.template;

import java.io.Serializable;
import java.util.Enumeration;

import javax.swing.tree.MutableTreeNode;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.treemodels.copybook.CBTreeModel;


/**
 * @author mgandham
 * @date Oct 31, 2002 9:46:54 AM
 * @name CopyBookDataModel.java
 */

public class CopyBookDataModel extends CBTreeModel implements Serializable {
	
	public CopyBookDataModel(CopyBookDataNode rootNode) {
		super(rootNode);
	}
	private static final long serialVersionUID = -3678090882701816375L;

    private transient int sequenceNumber = -1;
    private transient String occurenceIndex = null;
    private int copybookLength = -1;
    private transient byte[] byteBuffer = null;
    
	private transient int nodeCount = 0;
	private transient StringBuffer metaInfo = new StringBuffer();
	private transient StringBuffer asciiTree = null;
	private transient boolean occursExpanded = false;
    
	public byte[] getByteBuffer() {
		CopyBookDataNode rootNode = (CopyBookDataNode) getRoot();
		byteBuffer = rootNode.getCopybookBytes();
		return byteBuffer;
	}

	public void setByteBuffer(byte[] byteBuffer) {
		this.byteBuffer = byteBuffer;
	}

	public String getOccurenceIndex() {
		return occurenceIndex;
	}

	public void setOccurenceIndex(String occurenceIndex) {
		this.occurenceIndex = occurenceIndex;
	}

	public int getSequenceNumber() {
		return sequenceNumber;
	}

	public void setSequenceNumber(int sequenceNumber) {
		this.sequenceNumber = sequenceNumber;
	}

	public int getCopybookLength() {
		return copybookLength;
	}

	public void setCopybookLength(int copybookLength) {
		this.copybookLength = copybookLength;
	}

    public Object getOutput() {
        return byteBuffer;
    }

    public Integer getMapId() {
		// TODO NOT REQUIRED
		return new Integer(1);
	}

	public void dump() {
		if( asciiTree == null )
			asciiTree = new StringBuffer(6000);
        dumpNode((CopyBookDataNode) getRoot(), 0);		
	}

    private void dumpNode(CopyBookDataNode node, int level) {

        int occursDisplayLimit = EnvironmentInitializer.getOccursDisplayLimit();
        if( !node.isRootNode() ){
        	CopyBookDataNode tn = (CopyBookDataNode)node;
            if( tn.getNbrOfOccurs() > 1 ){
                if( tn.getOccrIndex() <= occursDisplayLimit ) {
					asciiTree.append(getTabString(level) + node.toString());
					asciiTree.append(Constants.NEXTLINE);
				} else return;
            }
            else{
                asciiTree.append(getTabString(level) + node.toString());
                asciiTree.append(Constants.NEXTLINE);
            }
        }
        else{
            asciiTree.append(getTabString(level) + node.toString());
            asciiTree.append(Constants.NEXTLINE);
        }

        // If there are any children, visit each one
        Enumeration<MutableTreeNode> children = node.children();
        while (children.hasMoreElements()) {
            CopyBookDataNode element = (CopyBookDataNode) children.nextElement();
            dumpNode(element, level + 1);
        }
    }
    
    private String getTabString(int level) {
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < level; i++) {
            sb.append("\t");
        }
        return sb.toString();
    }
    
	public StringBuffer getAsciiTree() {
		return asciiTree;
	}

	public void expandAllOccurs() {
		((CopyBookDataNode) getRoot()).expandAndAddOccurs();
		occursExpanded = true;
	}

	public StringBuffer getMetaInfo() {
		CopyBookDataNode root = (CopyBookDataNode) getRoot();
		walk(root);
		return metaInfo;
	}

	public int countNodes(CBTreeModel model) {
		CopyBookDataNode root = (CopyBookDataNode) model.getRoot();
		walk(root);
		return nodeCount;
	}

	protected void walk(CopyBookDataNode parentNode) {
		nodeCount++;

		metaInfo.append(parentNode.getFieldDefinitionEntry().getFieldName());
		
		metaInfo.append("\t");
		metaInfo.append(parentNode.getOffset());
		if( parentNode.getNbrOfOccurs() > 1 )
			metaInfo.append("("+parentNode.getOccrIndex()+")");
		
		metaInfo.append("\t");
		metaInfo.append(parentNode.getFieldDefinitionEntry().getDataLength());

		metaInfo.append("\n");

		
		int count = parentNode.getChildCount();
		for (int i = 0; i < count; i++) {
			CopyBookDataNode child = (CopyBookDataNode) parentNode.getChildAt(i);
			walk(child);
		}
	}

	public boolean isOccursExpanded() {
		return occursExpanded;
	}
	
}
