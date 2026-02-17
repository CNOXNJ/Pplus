/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.tree;

import java.awt.Color;
import java.awt.Component;

import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.JLabel;
import javax.swing.JTree;
import javax.swing.border.Border;
import javax.swing.tree.DefaultTreeCellRenderer;

import com.csc.fsg.life.pw.client.util.ImageLoader;

/* Modifications: T0103, ENH961, WMABASEIXI-4515, WMABASEIXI-4702, WMABASEIXI-4697 */

/**
 * Class CscTreeCellRenderer
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class CscTreeCellRenderer extends DefaultTreeCellRenderer {

	private volatile boolean _dragUnderFeedback;

	private Border _border;

//	private Color _background;
//
//	private Color _foreground;

	private CscTreeNode _node;

	private CscTree _tree;

	private StringBuffer _sb = new StringBuffer(128);

	private boolean isChangesOnly;
	
	private boolean isApplyChangesFilter;

	private boolean isPromotionFilter;
	
	private boolean isEntireTableFilter;
	
	private Icon _errorIcon;

	/**
	 * Constructor CscTreeCellRenderer
	 * 
	 * @throws Exception
	 */

	public CscTreeCellRenderer() throws Exception {

		super();
		_border = getBorder();
//		_background = getBackground();
//		_foreground = getForeground();
		_errorIcon = getIcon("X");
	}

	/**
	 * Method setDragUnderFeedback
	 * 
	 * @param b
	 */

	public void setDragUnderFeedback(boolean b) {
		_dragUnderFeedback = b;
	}

	/**
	 * Method getTreeCellRendererComponent
	 * 
	 * @param tree
	 * @param obj
	 * @param sel
	 * @param expanded
	 * @param leaf
	 * @param row
	 * @param hasFocus
	 * @return
	 */

	public Component getTreeCellRendererComponent(JTree tree, Object obj,
	        boolean sel, boolean expanded, boolean leaf, int row,
	        boolean hasFocus) {

		JLabel c = (JLabel) super.getTreeCellRendererComponent(tree, obj, sel,
		        expanded, leaf, row, hasFocus);
		_tree = (CscTree) tree;

		isApplyChangesFilter = _tree.is_isApplyChangesFilter();
		isPromotionFilter = _tree.is_isPromotionFilter();
		isChangesOnly = _tree.isRulesWithChangesOrChangesOnly();
		isEntireTableFilter = _tree.is_isEntireTableFilter();
		_node = (CscTreeNode) obj;

		if (_dragUnderFeedback) {
			c.setBorder(BorderFactory.createLineBorder(Color.black, 1));
		} else {
			c.setBorder(_border);
		}
		setNodeIcon();

		if (_node.getNodeId().equals("111111")) {
			c.setForeground(Color.red);
			setIcon(_errorIcon);
		}

		// TT wmA SPR 6165 - brighten special colors if cell selected
		if (_node.isClonedPlanOrRider()) {
			if ( sel )
				c.setForeground(Color.green.brighter().brighter());
			else
				c.setForeground(Color.green.darker().darker());
		}

		if (_node.isShared()) {
			if ( sel )
				c.setForeground(Color.cyan);
			else
				c.setForeground(Color.blue);
		}
		
		// WMABASEIXI-4515 - display disabled as gray
		if ( _node.isDisabled() )
			c.setForeground(Color.lightGray);
		
//		SPR 6121 - remove green color
//		if (_node.isNewlyAdded()) {
//			if ( sel )
//				c.setForeground(Color.green.brighter().brighter());
//			else
//				c.setForeground(Color.green.darker().darker());
//		}
		
//		if (_node.isPointedByOrphan()){
//			//c.setBorder(BorderFactory.createLineBorder(Color.black, 1));
//			c.setForeground(Color.MAGENTA.darker().darker());
//			//c.setBackground(Color.yellow.darker());
//		}
		
		return c;
	}

	//WMABASEIXI-3763
	private void setNodeIcon() {

		switch (_node.getType()) {
			case CscTreeNode.NODE_TABLE: // entire table node
				setIcon(ImageLoader.LEAF_NODE);
				break;
			case CscTreeNode.NODE_ORPHAN_GROUP:
				setIcon(ImageLoader.CLOSE);
				break;
			case CscTreeNode.NODE_PLAN: // plan node
			case CscTreeNode.NODE_RIDER: // rider node
			case CscTreeNode.NODE_COMMON_TABLE: // common table node
			case CscTreeNode.NODE_TABLE_SUBSET: // table subset node
			case CscTreeNode.NODE_PAYOUT_PLAN: // payout plan node // WMA TT SPR#2
			case CscTreeNode.NODE_COMMON_FOLDER: // common folder node
			case CscTreeNode.NODE_ORPHAN_TABLE_SUBSET: // 
//			case 19: //
			case CscTreeNode.NODE_SUBSET_GROUP:
				if (_node.getChildCount() == 0) {
					setIcon(ImageLoader.LEAF_NODE);
				} else {
					setIcon(ImageLoader.PARENT_TABLE);
				}
				break;
		}
	}

	public String getToolTipText() {

		if (_node != null) {
			String s;

			_sb.setLength(0);
			// _sb.append("Node Id:");
			// _sb.append(_node.getNodeId());
			// 
			// _sb.append("Node Type:");
			// _sb.append(_node.getType());
			// 
			// _sb.append("Node Level:");
			// _sb.append(_node.getLevel());

			switch (_node.getType()) {

				case CscTreeNode.NODE_PACKAGE:
					if ((!isChangesOnly) && (s = _node.getPackageId()) != null) {
						_sb.append("Package Id: ");
						_sb.append(s);
					}
					break;
				case CscTreeNode.NODE_PROJECT:
					if ((s = _node.getProjectName()) != null) {
						_sb.append("Project: ");
						_sb.append(s);
					}
					break;
				case CscTreeNode.NODE_COMPANY:
					if ((s = _node.getCompanyCode()) != null) {
						_sb.append("Company: ");
						_sb.append(s);
					}
					break;
				case CscTreeNode.NODE_UNIV_LIFE_FOLDER:
				case CscTreeNode.NODE_TRADITIONAL_FOLDER:
				case CscTreeNode.NODE_ANNUITIY_FOLDER:
				case CscTreeNode.NODE_PDFPLAN_FOLDER:
					if ((s = _node.getProduct()) != null) {
						_sb.append("Product: ");
						_sb.append(s);
					}
					break;
				case CscTreeNode.NODE_PLAN:
				case CscTreeNode.NODE_RIDER:
				case CscTreeNode.NODE_PAYOUT_PLAN: // WMA TT SPR#2
					setPlanToolTip();
					break;
				case CscTreeNode.NODE_TABLE:
				case CscTreeNode.NODE_COMMON_TABLE:
				case CscTreeNode.NODE_TABLE_SUBSET:
				case CscTreeNode.NODE_COMMON_FOLDER:
				case CscTreeNode.NODE_ORPHAN_TABLE_SUBSET:
				case CscTreeNode.NODE_SUBSET_GROUP:
					setTableToolTip();
					break;
//				case CscTreeNode.NODE_POINTED_BY_ORPHAN:
//					_sb.append("Subset referred by plan and also an orphan subset. ");
//					setTableToolTip();
//					break;
			}

			if (_node.isShared()) {
				_sb.append(" SHARED ");
			}

			if (_node.isReadOnly()) {
				if (_sb.length() > 0) {
					_sb.append(", ");
				}

				_sb.append(" READ ONLY");
			}

			if (_sb.length() > 0) {
				return _sb.toString();
			}
		}

		return null;
	}

	private void setPlanToolTip() {

		String s;

		if ((s = _node.getCompanyCode()) != null) {
			_sb.append("Company: ");
			_sb.append(s);
		}

		if ((s = _node.getProductPrefix()) != null) {
			if (_sb.length() > 0) {
				_sb.append(", ");
			}
			_sb.append("Product: ");
			_sb.append(s);
		}
		if ((s = _node.getProductSuffix()) != null) {
			// if( _sb.length() > 0 )
			// _sb.append( ", " );
			// if (startsWithByte(s, Constants.HIGHVALUE_BYTE_FROM_MAINFRAME)) {
			// s = toAsterisk(s);
			// }

			_sb.append(s);
		}

		if ((s = _node.getPlanCode()) != null) {
			if (_sb.length() > 0) {
				_sb.append(", ");
			}

			_sb.append("Plan: ");
			_sb.append(s);
		}

		if ((s = _node.getIssueState()) != null) {
			if (_sb.length() > 0) {
				_sb.append(", ");
			}

			// if (startsWithByte(s, Constants.HIGHVALUE_BYTE_FROM_MAINFRAME)) {
			// s = toAsterisk(s);
			// }

			_sb.append("Issue State: ");
			_sb.append(s);
		}

		if ((s = _node.getLineOfBusiness()) != null) {
			if (_sb.length() > 0) {
				_sb.append(", ");
			}

			// if (startsWithByte(s, Constants.HIGHVALUE_BYTE_FROM_MAINFRAME)) {
			// s = toAsterisk(s);
			// }

			_sb.append("LOB: ");
			_sb.append(s);
		}

		if ((s = _node.getEffectiveDate()) != null) {
			if (_sb.length() > 0) {
				_sb.append(", ");
			}

			_sb.append("Eff. Date: ");
			_sb.append(s);
		}

	}

	// WMABASEIXI-4697 - show different text based on isShowTableidSubsetSelected
	private void setTableToolTip() {

		String s;

		if ( !_tree.isShowTableidSubsetSelected() ) {
			if ((s = _node.getName()) != null) {
				_sb.append("Table: ").append(s);
			}
	
			// ENH961 - remove Table ID from tooltip

			if ((s = _node.getTableSubset()) != null && !s.trim().equalsIgnoreCase("") && !isEntireTableFilter) {
				if (_sb.length() > 0)
					_sb.append(", ");
				_sb.append("Subset: ").append(s);
			}
					
			if ((s = _node.getTableVariance()) != null && !s.trim().equalsIgnoreCase("") && (!isApplyChangesFilter && !isPromotionFilter && !isEntireTableFilter)){	
				// WMABASEIXI-4702 - handle "blank" variations in tooltip
				if ( s.trim().length() == 0 ) {
					if ( _node.showBlankVariation() ) {
						if (_sb.length() > 0)
							_sb.append(", ");
						_sb.append("Variation: Blank");
					}
				} else {
					if (_sb.length() > 0)
						_sb.append(", ");
					_sb.append("Variation: ").append(s);
				}
			}
		} else {
			int type = _node.getType();
			String tableName = _node.getName();
			String displayName = "";
			if(type == CscTreeNode.NODE_TABLE_SUBSET && (_tree.is_isApplyChangesFilter() || _tree.is_isPromotionFilter())){
				displayName = ((CscTreeNode)_node.getParent()).getDisplay();
			}else if((type == CscTreeNode.NODE_PLAN || type == CscTreeNode.NODE_RIDER || type == CscTreeNode.NODE_PAYOUT_PLAN)
						 && (!_tree.is_isApplyChangesFilter() && !_tree.is_isPromotionFilter())){
				displayName = "Plan Table";
			}else if(type == CscTreeNode.NODE_ORPHAN_GROUP){
				displayName = ((CscTreeNode)_node.children().nextElement()).getDisplay();
			}else{
				displayName = _node.getDisplay();
			}
			
			if ((tableName != null && tableName.trim().length() != 0)&&(displayName != null && displayName.trim().length() != 0)){
				_sb.append("Table Name: " + displayName);
			}
		}
	}
	

	/**
	 * Method getIcon
	 * 
	 * @param str
	 * @return
	 */

	public Icon getIcon(String str) {

		CscTextIcons icon = new CscTextIcons(str);

		return icon;
	}

	/**
	 * Method toAsterisk
	 * 
	 * @param s
	 * @return
	 */

	public String toAsterisk(String s) {

		int len = s.length();
		StringBuffer sb = new StringBuffer(len);

		for (int i = 0; i < len; i++) {
			sb.append("*");
		}
		return sb.toString();
	}

	/**
	 * Method startsWithByte
	 * 
	 * @param s
	 * @param b1
	 * @return
	 */

	public boolean startsWithByte(String s, byte b1) {

		if (s.length() == 0) {
			return false;
		}

		byte b[] = s.getBytes();
		byte b2 = (byte) (b[0] & 0xff);

		return b1 == b2;
	}

	public Icon getOpenIcon() {
		return ImageLoader.OPEN;
	}

	public Icon getClosedIcon() {
		return ImageLoader.CLOSE;
	}

	public Icon getLeafIcon() {
		return ImageLoader.CLOSE;
	}

}
