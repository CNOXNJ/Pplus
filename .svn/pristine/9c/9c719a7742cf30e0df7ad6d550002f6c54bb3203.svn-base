/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.tree;

import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import java.util.*;

import javax.swing.tree.TreePath;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.common.StructureNode;

/**
 * Class TreeData
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

/* Modifications: ENH761, T0091, ENH962 */

public class TreeData implements Transferable {

	public static final String MIME_PREFIX = "application/vnd.csc.stp.pw.treenode;";

	/**
	 * Method createMimeType
	 * 
	 * @param nodeType
	 * @return
	 */

	public static final String createMimeType(String nodeType) {

		StringBuffer sb = new StringBuffer(128);

		sb.append(MIME_PREFIX);
		sb.append(" class=javax.swing.tree.TreePath;");
		sb.append(" node-type=");
		sb.append(nodeType);

		return sb.toString();
	}

	/**
	 * Method createMimeType
	 * 
	 * @param nodeType
	 * @param disPlayText
	 * @param tblVariance
	 * @param tblId
	 * @param treeLevel
	 * @param nodeId
	 * @param envSchema
	 * @return
	 */

	public static final String createMimeType(String nodeType,
	        String disPlayText, String tblVariance, String tblId,
	        String treeLevel, String nodeId, String envSchema) {

		if ((nodeType != null) && nodeType.trim().equals("")) {
			nodeType = null;
		}

		if ((disPlayText != null) && disPlayText.trim().equals("")) {
			disPlayText = null;
		}

		if ((tblVariance != null) && tblVariance.trim().equals("")) {
			tblVariance = null;
		}

		if ((treeLevel != null) && treeLevel.trim().equals("")) {
			tblId = null;
		}

		if ((nodeId != null) && nodeId.trim().equals("")) {
			tblId = null;
		}

		if ((envSchema != null) && envSchema.trim().equals("")) {
			envSchema = null;
		}

		StringBuffer sb = new StringBuffer(30720);

		sb.append(MIME_PREFIX);
		sb.append(" class=javax.swing.tree.TreePath;");
		sb.append(" node-type=");
		sb.append(nodeType);
		sb.append("; tbl-variance=");
		sb.append(tblVariance);
		sb.append("; tbl-id=");
		sb.append(tblId);
		sb.append("; node-id=");
		sb.append(nodeId);
		sb.append("; tree-level=");
		sb.append(treeLevel);
		sb.append("; env-sch=");
		sb.append(envSchema);
		return sb.toString();
	}

	/**
	 * Method createHumanPresentableName
	 * 
	 * @param nodeType
	 * @return
	 */

	public static final String createHumanPresentableName(String nodeType) {

		StringBuffer sb = new StringBuffer(32);

		sb.append(nodeType);
		sb.append(" data");

		return sb.toString();
	}

	private TreePath _selection;

	private CscTree _tree;

	private DataFlavor _flavor;

	/**
	 * Constructor TreeData
	 * 
	 * @param tree
	 * @param nodeType
	 * @param selection
	 */

	public TreeData(CscTree tree, String nodeType, TreePath selection) {

		_selection = selection;
		_tree = tree;

		_flavor = new DataFlavor(createMimeType(nodeType),
		        createHumanPresentableName(nodeType));
	}

	/**
	 * Constructor TreeData
	 * 
	 * @param tree
	 * @param nodeType
	 * @param disPlayText
	 * @param tblVariance
	 * @param tblId
	 * @param treeLevel
	 * @param nodeId
	 * @param envSchema
	 * @param selection
	 */

	public TreeData(CscTree tree, String nodeType, String disPlayText,
	        String tblVariance, String tblId, String treeLevel, String nodeId,
	        String envSchema, TreePath selection) {

		_selection = selection;
		_tree = tree;
		_flavor = new DataFlavor(createMimeType(nodeType, disPlayText,
		        tblVariance, tblId, treeLevel, nodeId, envSchema),
		        createHumanPresentableName(nodeType));
	}

	// public TreeData( CscTree tree, String nodeType, TreePath selection )
	// {
	// _selection = selection;
	// _tree = tree;
	// 
	// _flavor = new DataFlavor( createMimeType( nodeType ),
	// createHumanPresentableName( nodeType ) );
	// }

	/**
	 * Method getTransferDataFlavors
	 * 
	 * @return
	 */

	public DataFlavor[] getTransferDataFlavors() {

		DataFlavor flavors[] = new DataFlavor[1];

		flavors[0] = _flavor;

		return flavors;
	}

	/**
	 * Method isDataFlavorSupported
	 * 
	 * @param flavor
	 * @return
	 */

	public boolean isDataFlavorSupported(DataFlavor flavor) {
		return _flavor.equals(flavor);
	}

	/**
	 * Method getTransferData
	 * 
	 * @param flavor
	 * @return
	 * @throws IOException
	 * @throws UnsupportedFlavorException
	 */

	public Object getTransferData(DataFlavor flavor)
	        throws UnsupportedFlavorException, IOException {

		String flavor_present = _flavor.getParameter("node-type");
		String flavor_passed = flavor.getParameter("node-type");

		if (_flavor.equals(flavor)) {
			if (flavor_passed.trim().equals("display")
			        || flavor_passed.trim().equals("package")
			        || flavor_passed.trim().equals("project")
			        || flavor_passed.trim().equals("table")) {
				return ("you can't paste on nodes:- display,package,table & project.");
			} else if (flavor_passed.trim().equals("annuity-folder")) {
				if (flavor_present.trim().equals("plan-folder")
				        || flavor_present.trim().equals("rider-folder")
						|| flavor_present.trim().equals("payout-folder")) {
					//return validateNodeId(flavor);
					return _selection;
				} else {
					return ("Only plan , rider & payout are eligible drops for annuity.");
				}
			} else if (flavor_passed.trim().equals("universal-life-folder")) {
				if (flavor_present.trim().equals("plan-folder")
				        || flavor_present.trim().equals("rider-folder")) {
					//return validateNodeId(flavor);
					return _selection;
				} else {
					return ("Only plan & rider are eligible drops for universal-life");
				}
			} else if (flavor_passed.trim().equals("traditional-folder")) {
				if (flavor_present.trim().equals("plan-folder")
				        || flavor_present.trim().equals("rider-folder")) {
					//return validateNodeId(flavor);
					return _selection;
				} else {
					return ("Only plan & rider are eligible drops for traditional-folder");
				}
			} else if (flavor_passed.trim().equals("common-table-folder")) {
				if (flavor_present.trim().equals("common-table")
				        || flavor_present.trim().equals("common-folder")) {
					return _selection;
					//return validateNodeId(flavor);
				} else {
					return ("Only common-table is an eligible drop on common-table-folder");
				}
			} else if (flavor_passed.trim().equals("common-folder")) {
				if (flavor_present.trim().equals("common-table")) {
					//return validateNodeId(flavor);
					return _selection;
				} else {
					return ("Only common-table is an eligible drop on common-folder");
				}
			} else if (flavor_passed.trim().equals("plan-folder")) {
				if (flavor_present.trim().equals("plan")) {
					// return validateNodeId(flavor);
					return _selection;
				} else {
					return ("Only plan is an eligible drop on plan-folder");
				}
			} else if (flavor_passed.trim().equals("rider-folder")) {
				if (flavor_present.trim().equals("rider")) {
					// return validateNodeId(flavor);
					return _selection;
				} else {
					return ("Only rider is an eligible drop on rider-folder");
				}
			}else if (flavor_passed.trim().equals("payout-plan-folder")) {
					if (flavor_present.trim().equals("payout-plan")) {
						// return validateNodeId(flavor);
						return _selection;
					} else {
						return ("Only payout is an eligible drop on payout-folder");
					}
			} else if (flavor_passed.trim().equals("plan")) {
				if (flavor_present.trim().equals("table-subset")||
						flavor_present.trim().equals("orphan-node") ||
						flavor_present.trim().equals("pointed-by-orphan")) {
					return validateNodeId(flavor);
				} else {
					return ("Only a table subset is an eligible drop on a plan.");
				}
			} else if (flavor_passed.trim().equals("rider")) {
				if (flavor_present.trim().equals("table-subset")||
						flavor_present.trim().equals("orphan-node") ||
						flavor_present.trim().equals("pointed-by-orphan")) {
					return validateNodeId(flavor);
				} else {
					return ("Only a table subset is an eligible drop on a rider.");
				}
			} else if (flavor_passed.trim().equals("payout-plan")) {
				if (flavor_present.trim().equals("table-subset")||
						flavor_present.trim().equals("orphan-node") ||
						flavor_present.trim().equals("pointed-by-orphan")) {
					return validateNodeId(flavor);
				} else {
					return ("Only a table subset is an eligible drop on a plan.");
				}
			} else if (flavor_passed.trim().equals("common-table")) {
				if (flavor_present.trim().equals("common-table")) {
					//return validateNodeId(flavor);
					return _selection;
				} else {
					return ("Only a common table is an eligible drop on common-table");
				}
			} else if (flavor_passed.trim().equals("table-subset")) {
				if (flavor_present.trim().equals("table-subset")||
						flavor_present.trim().equals("orphan-node") ||
						flavor_present.trim().equals("pointed-by-orphan")) {
					return validateNodeId(flavor);
				} else {
					return ("Only a table subset is an eligible drop on table-subset");
				}
			} else if (flavor_passed.trim().equals("company")) {
				if (flavor_present.trim().equals("plan-folder")
				        || flavor_present.trim().equals("rider-folder")
				        || flavor_present.trim().equals("common-table")
				        || flavor_present.trim().equals("common-folder")
				        ) {
					 return _selection;
					//return validateNodeId(flavor);
				} else {
					return ("Only plan-folder/rider-folder/common-table is an eligible drop on company");
				}
			} else if (flavor_passed.trim().equals("pdf-plan-folder")) {
				if (flavor_present.trim().equals("plan")) {
					 return _selection;
					//return validateNodeId(flavor);
				} else {
					return ("Only plan-folder/rider-folder/common-table is an eligible drop on company");
				}
			}

			return _selection;
		} else {
			throw new UnsupportedFlavorException(flavor);
		}
	}

	private Object validateNodeId(DataFlavor flavor) {

		TreePath path = _tree.getSelectionPath();

		if (path == null) 
			return null;
		
		CscTreeNode targetNode = ((CscTreeNode)path.getLastPathComponent());
		String pp = targetNode.getProductPrefix();

		String sourceTableId = _flavor.getParameter("tbl-id").toString();
		Set<String> set = getValidDrops(sourceTableId, pp, targetNode.getPlanType());
		
		String targetNodeId = flavor.getParameter("node-id").toString();
		if (set.contains(targetNodeId.trim()))
			return _selection;
		else
			return ("It is not a valid drop");
	}
	
	private Set<String> getValidDrops(String tableId,String productPrefix, String planType) {

		Set<String> set = new HashSet<String>();

		// ENH962 - get structure node by product prefix and plan type
		List<StructureNode> nodes = ProductWizardApplet.getStructureNodes(productPrefix, planType);
		for ( StructureNode strNode : nodes ) {
			if ( strNode.getTableId().equals(tableId) )	{
				set.add(strNode.getValidDrop());
			}
			
		}
		
		return set;
	}

}
