/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.mapper;

import javax.swing.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.treemodels.*;
import com.csc.fsg.life.xg.treenodes.*;
import com.csc.fsg.life.xg.utils.*;

public class DNDFrameMapManager
{

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	// DNDFrame
	private DNDFrame parentFrame;
	// Is the map open?
	private boolean isOpenMap;

	// Map name and data structure.
	private String mapName = null;
	private XGMap map;

	// Has the map been saved yet?
	private boolean isFirstSave = true;

	private String schemaRoot;
	private String virtualRoot;
	private String unlockMap;

	/**
       Create a new map frame.
    **/
    public DNDFrameMapManager(DNDFrame parentFrame)
    {
		this.parentFrame = parentFrame;
		map = new XGMap();
	}

    public void setMapName(String s)
    {
        mapName = s;
        if (map != null && map.getLockUser() != null && map.getLockStatus() != null) {
            if (map.getLockStatus().equals(XGMap.RO_GLOBAL_LOCK)) {
                parentFrame.setTitle("MAP NAME: " + s + "        Globally Locked By: " + map.getLockUser());
                return;
            }
            else if (map.getLockStatus().equals(XGMap.RO_LOCK) && map.getLockUser().trim().equals("superusr")) {
                parentFrame.setTitle("MAP NAME: " + s + "        READ ONLY ");
                return;
            }
            else if (map.getLockStatus().equals(XGMap.RO_LOCK)) {
                parentFrame.setTitle("MAP NAME: " + s + "        Locked By: " + map.getLockUser());
                return;
            }
        }
        parentFrame.setTitle("MAP NAME: " + s);
    }
    
    /**
	 * @return the oldMapName
	 */
	public String getUnlockMap() {
		return unlockMap;
	}

	/**
	 * @param oldMapName the oldMapName to set
	 */
	public void setUnlockMap(String unlockMap) {
		this.unlockMap = unlockMap;
	}
	
    public String getMapName() {
        return mapName;
    }

    public XGMap getMap() {
        return map;
    }

    public void setMap(XGMap xMap) {
        map = xMap;
    }

    public boolean isOpenMap() {
        return isOpenMap;
    }

    public void setIsOpenMap(boolean isOpenMap) {
        this.isOpenMap = isOpenMap;
    }

    public boolean isFirstSave() {
        return isFirstSave;
    }

    public void setFirstSave(boolean isFirstSave) {
        this.isFirstSave = isFirstSave;
    }

    public String getSchemaRoot() {
        return schemaRoot;
    }

    public String getVirtualRoot() {
        return virtualRoot;
    }

    public void setSchemaRoot(String schemaRoot) {
        this.schemaRoot = schemaRoot;
    }

    public void setVirtualRoot(String virtualRoot) {
        this.virtualRoot = virtualRoot;
    }

    /**
       Save the changes to the currently open map.
    **/
    public void save()
    {
        String msg = saveMap(false);
        if (msg != null)
            JOptionPane.showMessageDialog(parentFrame, msg);
    }

    public String saveMap(boolean saveAs)
    {
		String msg = "Saved Successfully";
		long timeTaken = -1;
		try {
			long st = System.currentTimeMillis();
			SaveMap saveMap = new SaveMap(parentFrame);
			msg = saveMap.saveMap(saveAs);
			timeTaken = System.currentTimeMillis() - st;
		} catch (Exception e) {
			msg = "ERROR:" + e.getMessage();
		}

		if (!(msg.startsWith("ERROR") || msg.startsWith("Message"))) {

			// TODO: ID is only for saving to DB, remove when fully saving to XML
			Tokenizer tokenizer = new Tokenizer(msg, "\t");
			msg = tokenizer.nextToken();
			if (tokenizer.countTokens() > 1)
			{
				String updatedId = tokenizer.nextToken();
				try
				{
					getMap().setId(Integer.valueOf(Integer.parseInt(updatedId)));
				} 
				catch (Exception ex)
				{
					msg =
						"Map saved successfully but could not update map id on client.\nPlease close the map.";
					log.error("", ex);
				}
			}

			//save is succesfull update id on client side.
			msg = msg + "\nTime taken for Map save :" + timeTaken + " msec";

			// Mark tree as saved.
			XGTreeNode rootNode = (XGTreeNode)
				((XGTreeModel) parentFrame.getTargetTree().getModel()).getRoot();
			rootNode.setDirty(false);
		}
		return msg;
	}
}
