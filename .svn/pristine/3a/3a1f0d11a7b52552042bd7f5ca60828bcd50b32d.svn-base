package com.csc.fsg.life.xg.treenodes;
import javax.swing.ImageIcon;

import com.csc.fsg.life.xg.XGObject;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.treemodels.ITreeModel;

public interface ITreeNode
{
	/**
	 *  isValidDrop() return type indicates
	 * -1 - invalid drop
	 *  0 - valid drop with no constraints
	 *  1 - valid drop with constraints
	 */
	public int isValidDrop(ITreeNode srcNode);
	
	public boolean isDraggable();
	public boolean isDroppable();
	
	public ImageIcon getInitialIcon();
	public ImageIcon getDraggedIcon();
	public ImageIcon getDroppedIcon();
	public ImageIcon getDraggedNDroppedIcon();
	
	public String getElementName();
	public String getTooltipText();
	public int getDataType();
	
	/** provide the implementation for these methods
		in the subclasses. these methods are used by the runtime engine */
	public XGObject getNodeValue() throws XGException;
	public void setNodeValue( XGObject value ) throws XGException;	
	public ITreeModel getModel();

	/**
	 * Returns the path to the Root as a delimited String
	 * @param delim delimiter
	 * @return String path
	 */
	public String getCompletePath(String delimter);	

	//public void setInitialIcon(ImageIcon initialIcon);
	//public void setDraggedIcon(ImageIcon draggedIcon);
	//public void setDroppedIcon(ImageIcon droppedIcon);
	
	/** Implementation of the following methods
	  * is same for any type of Node 
	  * (if) Any special functionality would be overridden in individual classes */
	
	//public int getDragCount();
	//public void incrementDragCount();
	//public void decrementDragCount();

	
	//public boolean isDropped();
	//public boolean isDragged();
	//public boolean isDraggedNDropped();
	
	//public void setDropped(boolean isDropped);
	//public void setDragged(boolean isDragged);
	//public void setDraggedNdropped(boolean isDraggedNDropped);
	
	//public void setOldParentPath(TreePath path);
	//public TreePath getOldParentPath();

}

