/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.clientutils;

import java.awt.datatransfer.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;

public class TransferableData implements Transferable {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private static final String XGTREE_NODE = "com.csc.fsg.life.xg.treenodes.XGTreeNode";

	public DataFlavor[] supportedFlavors = new DataFlavor[1];
	public Object transferableItem = null;

	public TransferableData() {
		try {
			DataFlavor XGTREENODE_FLAVOR = new DataFlavor(
					Class.forName(XGTREE_NODE), null);
			// supportedFlavors[0] = VECTOR_FLAVOR;
			supportedFlavors[0] = XGTREENODE_FLAVOR;
		} catch (Exception ex) {
			log.error("", ex);
		}
	}

	public void setData(Object data) {
		transferableItem = data;
	}

	public synchronized Object getTransferData(DataFlavor flavor)
			throws UnsupportedFlavorException {
		if (supportedFlavors[0].equals(flavor))
			return transferableItem;

		throw new UnsupportedFlavorException(flavor);
	}

	public DataFlavor[] getTransferDataFlavors() {
		return supportedFlavors;
	}

	public boolean isDataFlavorSupported(DataFlavor flavor) {
		if (supportedFlavors[0].equals(flavor))
			return true;
		return false;
	}
}