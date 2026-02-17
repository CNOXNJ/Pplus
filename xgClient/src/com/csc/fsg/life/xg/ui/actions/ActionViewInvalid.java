/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.ui.actions;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.Document;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.tree.TreePath;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.dbtable.MapElement;
import com.csc.fsg.life.xg.dbtable.MapElementSourcePath;
import com.csc.fsg.life.xg.dbtable.RemapUsedPath;
import com.csc.fsg.life.xg.dbtable.RuleFunction;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.actions.ActionViewMappings.NodeListModel;
import com.csc.fsg.life.xg.ui.clientutils.Utils;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.mapper.MapperHelper;

public class ActionViewInvalid implements ActionListener,ListSelectionListener{


	private final DNDFrame dndFrame;
	private Vector<String> listModel;
	private JList list;
	private JButton goButton;
	private JButton detailButton;
	private CardLayout cardLayout;
	private JPanel displayPanel;
	private JButton backButton;
	private JTextPane detailArea;
	private SimpleAttributeSet errorAttribs;
	private SimpleAttributeSet normalAttribs;
	private SimpleAttributeSet italicAttribs;
	private SimpleAttributeSet statusAttribs;
	private JButton ignoreButton;
	private JInternalFrame internalFrame;

	public ActionViewInvalid(DNDFrame dndFrame) {
		super();
		this.dndFrame = dndFrame;		
	}
	
	private void init(){
		Set<MapElement> invalidMapElems = dndFrame.getMap().getInvalidMapElems();
		listModel = new Vector<String>();
		for (MapElement mapElement : invalidMapElems) {
			listModel.add(mapElement.getTargetPath());
		}
		errorAttribs = new SimpleAttributeSet();
		StyleConstants.setForeground(errorAttribs, Color.red);
	    StyleConstants.setBold(errorAttribs, true);
	    normalAttribs = new SimpleAttributeSet();
		StyleConstants.setForeground(normalAttribs, Color.BLACK);
		StyleConstants.setBold(normalAttribs, true);
	    italicAttribs = new SimpleAttributeSet();
		StyleConstants.setItalic(italicAttribs, true);
		StyleConstants.setUnderline(italicAttribs, true);
	    StyleConstants.setForeground(italicAttribs, Color.DARK_GRAY);
	    statusAttribs = new SimpleAttributeSet();
//		StyleConstants.setItalic(statusAttribs, true);
	    StyleConstants.setForeground(statusAttribs, Color.BLUE);
	    StyleConstants.setFontFamily(statusAttribs, "Arial");
	}

	public void actionPerformed(ActionEvent e) {
		String action = e.getActionCommand();
		if( action.equals("Go To")){
			String treePath = (String) list.getSelectedValue();
			ActionViewMappings avm = new ActionViewMappings(null,null,dndFrame);
			Vector<XGTreeNode> matchList = avm.getMatchingNodes("Destination/"+treePath);
			if( !matchList.isEmpty()){
				NodeListModel nlModel = new NodeListModel(matchList);
				XGTreeNode targetNode = nlModel.getNode(0);
				TreePath targetPath = new TreePath(targetNode.getPath());

				dndFrame.getTargetTree().scrollPathToVisible(targetPath);
				dndFrame.getTargetTree().setSelectionPath(targetPath);
			}
			else{
				JOptionPane.showMessageDialog(internalFrame, "Path navigation is not possible, Target Path is invalid", "Problem", JOptionPane.ERROR_MESSAGE);
			}
		} else if (action.equals("Details")) {
			handleDetailsAction();
		} else if (action.equals("Back")) {
			cardLayout.show(displayPanel, "LIST");
			backButton.setEnabled(false);
			detailButton.setEnabled(true);
		} else if (action.equals("Auto Fix")) {
			handleIgnoreAction();
		}

	}

	private void handleDetailsAction() {
		Set<MapElement> invalidMapElems = dndFrame.getMap().getInvalidMapElems();
		String treePath = (String) list.getSelectedValue();				
		for (MapElement mapElement : invalidMapElems) {
			if( !mapElement.getTargetPath().equals(treePath) )
				continue;

			int mapEpathIndicator = mapElement.getPathIndicator();
			if( mapEpathIndicator == MapElement.MISSING_SOURCE_PATHS ){
				clearTextPane();
				append("Target: "+Constants.NEXTLINE, italicAttribs);
				append(treePath+Constants.NEXTLINE, errorAttribs);
				append(Constants.NEXTLINE+" Message: No source elements, Corrupted mapping", statusAttribs);
				cardLayout.show(displayPanel, "DETAIL");
				backButton.setEnabled(true);
				detailButton.setEnabled(false);
				break;
			}
			SimpleAttributeSet trgSet = mapEpathIndicator == MapElement.INVALID_PATH ? errorAttribs : normalAttribs;
			clearTextPane();
			List<MapElementSourcePath> srcElements = mapElement.getSrcElements();
			append("Source(s): "+Constants.NEXTLINE, italicAttribs);
			for (MapElementSourcePath mapElSourcePath : srcElements) {
				SimpleAttributeSet srcSet = mapElSourcePath.getPathIndicator() == MapElementSourcePath.INVALID_PATH ? errorAttribs : normalAttribs;
				append(mapElSourcePath.getSourcePath()+Constants.NEXTLINE, srcSet);
				if( mapElSourcePath.getRulePathIndicator() == MapElement.INVALID_PATH_IN_RULE ){
					RuleFunction srcRule = mapElSourcePath.getRule();
					Set<String> invalidRulePaths = srcRule.getInvalidPaths();
					append(Constants.NEXTLINE+"Rule: ",italicAttribs);
					append(srcRule.getName()+Constants.NEXTLINE, normalAttribs);
					for (String inRPath : invalidRulePaths) {					
						append(inRPath+Constants.NEXTLINE, errorAttribs);
					}
				}
				if( mapElSourcePath.getFuncPathIndicator() == MapElement.INVALID_PATH_IN_FUNCTION ){
					RuleFunction srcFunc = mapElSourcePath.getFunction();
					Set<String> invalidFuncPaths = srcFunc.getInvalidPaths();
					append(Constants.NEXTLINE+"Function: ", italicAttribs);
					append(srcFunc.getName()+Constants.NEXTLINE, normalAttribs);
					for (String inFPath : invalidFuncPaths) {					
						append(inFPath+Constants.NEXTLINE, errorAttribs);
					}
				}
			}
			append(Constants.NEXTLINE+"Target: "+Constants.NEXTLINE, italicAttribs);
			append(treePath+Constants.NEXTLINE, trgSet);
			
			if( mapElement.getPrimaryPathIndicator() == MapElement.INVALID_PRIMARY ){
				append(Constants.NEXTLINE+"Primary: ", italicAttribs);
				append(mapElement.getPrimaryPath()+Constants.NEXTLINE, errorAttribs);
			}
			if( mapElement.getRulePathIndicator() == MapElement.INVALID_PATH_IN_RULE ){
				RuleFunction tgtRule = mapElement.getRule();
				Set<String> invalidRulePaths = tgtRule.getInvalidPaths();
				append(Constants.NEXTLINE+"Rule: ",italicAttribs);
				append(tgtRule.getName()+Constants.NEXTLINE, normalAttribs);
				for (String inRPath : invalidRulePaths) {					
					append(inRPath+Constants.NEXTLINE, errorAttribs);
				}
			}
			if( mapElement.getFuncPathIndicator() == MapElement.INVALID_PATH_IN_FUNCTION ){
				RuleFunction tgtFunc = mapElement.getFunction();
				Set<String> invalidFuncPaths = tgtFunc.getInvalidPaths();
				append(Constants.NEXTLINE+"Function: ", italicAttribs);
				append(tgtFunc.getName()+Constants.NEXTLINE, normalAttribs);
				for (String inFPath : invalidFuncPaths) {					
					append(inFPath+Constants.NEXTLINE, errorAttribs);
				}
			}
			append(Constants.NEXTLINE+ "Message: Path(s) in RED is not valid", statusAttribs);
			cardLayout.show(displayPanel, "DETAIL");
			backButton.setEnabled(true);
			detailButton.setEnabled(false);
			break;
		}
	}

	private void handleIgnoreAction() {
		Set<MapElement> invalidMapElems = dndFrame.getMap().getInvalidMapElems();
		String treePath = (String) list.getSelectedValue();
		
		List<MapElement> tobeDeleted = new ArrayList<MapElement>();
		
		for (MapElement mapElement : invalidMapElems) {
			if( !mapElement.getTargetPath().equals(treePath) )
				continue;
			int mapEpathIndicator = mapElement.getPathIndicator();
			Map<String, MapElement> mapElems = dndFrame.getMap().getMapElems();
			if( mapEpathIndicator == MapElement.MISSING_SOURCE_PATHS || mapEpathIndicator == MapElement.INVALID_PATH ){
				if(!confirmAction(treePath)) break;
				tobeDeleted.add(mapElement);
				mapElems.remove(mapElement.getTargetPath());
				dndFrame.setMapDirty();	
				JOptionPane.showMessageDialog(internalFrame, "Map updated successfully");
				break;
			}
			else if( mapEpathIndicator == MapElement.INVALID_PRIMARY || 
					mapEpathIndicator == MapElement.INVALID_PATH_IN_FUNCTION ||
					mapEpathIndicator == MapElement.INVALID_PATH_IN_RULE){
				errorMessage();
				break;
			}
			else if( mapElement.getSrcPathsIndicator() == MapElement.HAS_INVALID_SRC_PATHS ){
				List<MapElementSourcePath> srcElements = mapElement.getSrcElements();
				List<MapElementSourcePath> tobeDeletedSrcs = new ArrayList<MapElementSourcePath>();
				for (MapElementSourcePath mapElemSourcePath : srcElements) {
					if( mapElemSourcePath.getPathIndicator() == MapElementSourcePath.INVALID_PATH ){
						tobeDeletedSrcs.add(mapElemSourcePath);
					}
				}
				if( !tobeDeletedSrcs.isEmpty() ){
					if(( mapElement.getFunction() != null || (!mapElement.getRule().isDefault())) &&
							srcElements.size() == tobeDeletedSrcs.size() ){
						// DELETING ALL THE MAPPED SOURCE PATHS FROM THE TARGET WITH A FUNCTION/RULE
						// MAKES THE MAPPING INVALID;
						errorMessage();
						break;
					}
					if(!confirmAction(treePath)) break;
					srcElements.removeAll(tobeDeletedSrcs);
					// IF NO OTHER SOURCE ELEMENTS ARE MAPPED, REMOVE THE COMPLETE MAPPING
					if( srcElements.isEmpty() ){
						tobeDeleted.add(mapElement);
						updateTreeNodeProperties(treePath);
						mapElems.remove(mapElement.getTargetPath());
					}
					dndFrame.setMapDirty();
					JOptionPane.showMessageDialog(internalFrame, "Map updated successfully");
				}
			}
			else{
				// ONE OR MORE SOURCE ELEMENTS HAVE INVALID PATHS IN THE RULE or FUNCTION
				// APPLIED ON THEM.
				errorMessage();
				break;
			}
		}
		invalidMapElems.removeAll(tobeDeleted);
	}
	private void errorMessage(){
		JOptionPane.showMessageDialog(internalFrame, "Automatic FIX is not possible, Please update the mapping to fix the issue", 
				"ERROR", JOptionPane.ERROR_MESSAGE);
	}

	private void updateTreeNodeProperties(String treePath) {
		ActionViewMappings avm = new ActionViewMappings(null,null,dndFrame);
		Vector<XGTreeNode> matchList = avm.getMatchingNodes("Destination/"+treePath);
		if( !matchList.isEmpty()){
			NodeListModel nlModel = new NodeListModel(matchList);
			XGTreeNode targetNode = nlModel.getNode(0);
			
			MapperHelper helper = new MapperHelper(dndFrame);
			if( targetNode.isFunctionApplied() )
				helper.deleteAppliedFunction(targetNode, false);
			if( targetNode.isRuleApplied() )
				helper.deleteAppliedRule(targetNode, false);
		}		
	}

	private boolean confirmAction(String selectedPath) {
		int option = JOptionPane.showConfirmDialog(internalFrame, "Delete the selected invalid mapping ?");
		if( option != JOptionPane.YES_OPTION )
			return false;
		listModel.remove(selectedPath);
		if( listModel.isEmpty() ){
			goButton.setEnabled(false);
			detailButton.setEnabled(false);
			ignoreButton.setEnabled(false);
			backButton.setEnabled(false);
//			MenuHelper.toggleInvalidIndicatorButton(dndFrame, false);
		}
		list.updateUI();
		return true;
	}

	public void show(){
		init();
		internalFrame = new JInternalFrame("This Map has following("+listModel.size()+") invalid mapping(s)");
		JPanel mainPanel = new JPanel(new BorderLayout());
		
		cardLayout = new CardLayout();
		displayPanel = new JPanel(cardLayout);
		displayPanel.add(getListPanel(),"LIST");
		displayPanel.add(getDetailPanel(),"DETAIL");
		JPanel bPanel = new JPanel();
		
		goButton = new JButton("Go To");
		goButton.setEnabled(false);
		goButton.addActionListener(this);		
		
		detailButton = new JButton("Details");
		detailButton.setEnabled(false);		
		detailButton.addActionListener(this);		
		
		backButton = new JButton("Back");
		backButton.setEnabled(false);		
		backButton.addActionListener(this);		
		
		ignoreButton = new JButton("Auto Fix");
		ignoreButton.setEnabled(false);		
		ignoreButton.addActionListener(this);
		
		bPanel.add(goButton);
		bPanel.add(detailButton);
		bPanel.add(backButton);
		bPanel.add(ignoreButton);
		
		JButton closeButton = new JButton("Close");
		closeButton.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae) {
				internalFrame.dispose();
			}			
		});
		bPanel.add(closeButton);
		mainPanel.add(bPanel,BorderLayout.SOUTH);
		mainPanel.add(displayPanel,BorderLayout.CENTER);

		
		internalFrame.getContentPane().add(mainPanel);
		internalFrame.setSize(500,300);
		internalFrame.setFrameIcon(dndFrame.getParentFrame().getCscIcon());
		internalFrame.setClosable(true);
		internalFrame.setResizable(true);
		dndFrame.getParentFrame().getDesktopPane().add(internalFrame, Integer.valueOf(2));
		Utils.centerComponent(internalFrame, dndFrame);
//		MenuHelper.toggleInvalidIndicatorButton(dndFrame, false);
		internalFrame.show();
	}
	public void showMissingPaths(){
		internalFrame = new JInternalFrame("The following maps/paths are invalid with this Remapper source");
		JPanel mainPanel = new JPanel(new BorderLayout());

		List<RemapUsedPath> missingRemapPaths = dndFrame.getMissingRemapPaths();
		Vector<Vector<String>> rData = new Vector<Vector<String>>();
		for (int i = 0; i < missingRemapPaths.size(); i++) {
			Vector<String> row = new Vector<String>();
			Set<String> mapNames = missingRemapPaths.get(i).getMapNames();
			for (String map : mapNames) {
				row.add(map);
				row.add(missingRemapPaths.get(i).getPath());
			}
			rData.add(row);
		}
		Vector<String> cNames = new Vector<String>();
		cNames.add("Map");
		cNames.add("Path");
		JTable errorTable = new JTable(rData, cNames){
			
			private static final long serialVersionUID = 645040580359930041L;

			public boolean isCellEditable(int row, int column) {
				return false;
			}
			
		};
		JScrollPane errorScroll = new JScrollPane(errorTable);
		mainPanel.add(errorScroll, BorderLayout.CENTER);
		
		JPanel bPanel = new JPanel();
		
		JButton okButton = new JButton("OK");
		okButton.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent ae) {
				internalFrame.dispose();
			}			
		});
		bPanel.add(okButton);
		mainPanel.add(bPanel,BorderLayout.SOUTH);
		
		internalFrame.getContentPane().add(mainPanel);
		internalFrame.setSize(500,300);
		internalFrame.setFrameIcon(dndFrame.getParentFrame().getCscIcon());
		internalFrame.setClosable(true);
		internalFrame.setResizable(true);
		dndFrame.getParentFrame().getDesktopPane().add(internalFrame, Integer.valueOf(2));
		Utils.centerComponent(internalFrame, dndFrame);
		internalFrame.show();
	}
	private JPanel getListPanel(){
		JPanel listPanel = new JPanel(new BorderLayout());
		list = new JList(listModel);
		list.addListSelectionListener(this);
		JScrollPane scroll = new JScrollPane(list);
		listPanel.add(scroll,BorderLayout.CENTER);
		return listPanel;
	}

	private JPanel getDetailPanel(){
		JPanel detailPanel = new JPanel(new BorderLayout());
		detailArea = new JTextPane();
		detailArea.setBorder(BorderFactory.createTitledBorder("Details"));

		detailArea.setEditable(false);
		JScrollPane scroll = new JScrollPane(detailArea);
		detailPanel.add(scroll, BorderLayout.CENTER);
		return detailPanel;
	}

	private void append(String s, AttributeSet attributes) {
		Document d = detailArea.getDocument();
		try {
			d.insertString(d.getLength(), s, attributes);
		} catch (BadLocationException ble) {
		}
	}
	private void clearTextPane() {
		Document d = detailArea.getDocument();
		try {
			d.remove(0,d.getLength());
		} catch (BadLocationException ble) {
		}
	}
	  
	public void valueChanged(ListSelectionEvent e) {		
		if(list.getSelectedIndex() != -1){
			goButton.setEnabled(true);
			detailButton.setEnabled(true);
			ignoreButton.setEnabled(dndFrame.getParentFrame().hasUpdateAuthority());
		}
		else{
			goButton.setEnabled(false);
			detailButton.setEnabled(false);
			ignoreButton.setEnabled(false);
		}
	}
}
