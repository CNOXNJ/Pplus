/*
 * Technical Enhancement #T0107 (Re-Mapper)
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.common;

import javax.swing.*;

public class Images {

	private ImageIcon treeViewIcon;
	private ImageIcon nodesIcon;
	private ImageIcon collapsedButtonIcon;
	private ImageIcon expandedButtonIcon;
	private static Images instance = null;
	private static final String PATH = "com/csc/fsg/life/xg/images/";
	
	private ImageIcon flag;
	private ImageIcon dfltMappable;
	private ImageIcon dfltSourceNode;
	private ImageIcon dfltTargetNode;
	private ImageIcon dfltTargetNodeRule;
	private ImageIcon dfltTargetNodeFunc;
	private ImageIcon dfltTargetNodeRuleFunc;
	private ImageIcon dfltConstantApplied;
	private ImageIcon dfltValue;
	private ImageIcon dfltEmptyRoot;
	private ImageIcon dfltPrimary;
	private ImageIcon dfltFilterRule;
	private ImageIcon dfltFilterNPrimary;

	// Remapping icons.
	private ImageIcon used_conflict;
	private ImageIcon used_type;
	private ImageIcon used_length;
	private ImageIcon used_type_length;
	private ImageIcon unused_conflict;
	private ImageIcon unused_type;
	private ImageIcon unused_length;
	private ImageIcon unused_type_length;
	private ImageIcon remapping_new;
	private ImageIcon remapping_removed;
	
	public ImageIcon ruleMenuIcon;
	public ImageIcon funcMenuIcon;
	public ImageIcon primaryMenuIcon;
	public ImageIcon valueMenuIcon;
	public ImageIcon propsMenuIcon;
	public ImageIcon pathMenuIcon;
	public ImageIcon deleteMenuIcon;	
	public ImageIcon translations;	
	public ImageIcon transformations;
	public ImageIcon treeOpenFolder;	
	public ImageIcon treeClosedFolder;

	// MENU BAR ICONS
	public ImageIcon saveMapIcon;	
	public ImageIcon deleteMapIcon;
	public ImageIcon newMapIcon;	
	public ImageIcon findIcon;
    public ImageIcon saveAsMapIcon;
    public ImageIcon blankIcon;
    public ImageIcon closeMapIcon;
    public ImageIcon printerIcon;
    public ImageIcon functionIcon;
    public ImageIcon exportIcon;
    public ImageIcon importIcon;
    public ImageIcon dataSourceIcon;
    public ImageIcon userIcon;
    public ImageIcon refreshIcon;
    public ImageIcon unlockIcon;
    public ImageIcon exitIcon;
	public ImageIcon prevConflict;
	public ImageIcon nextConflict;
	public ImageIcon applyRemap;
	public ImageIcon blinkInvalid;
	private ImageIcon used_child_conflict;
    
    
	private Images() {
		super();
		initialize();
	}

	public static Images getInstance() {
		if (instance == null) {
			instance = new Images();
		}
		return instance;
	}

	private void initialize() {
		ClassLoader classLoader = getClass().getClassLoader();

		flag = new ImageIcon(classLoader.getResource(PATH + "flag.gif"));
		dfltMappable = new ImageIcon(classLoader.getResource(PATH + "dflt.gif"));
		dfltSourceNode = new ImageIcon(classLoader.getResource(PATH + "dflt_source.gif"));
		dfltTargetNode = new ImageIcon(classLoader.getResource(PATH + "dflt_target.gif"));
		dfltTargetNodeRule = new ImageIcon(classLoader.getResource(PATH + "dflt_mapped_rule.gif"));
		dfltTargetNodeFunc = new ImageIcon(classLoader.getResource(PATH + "dflt_mapped_func.gif"));
		dfltTargetNodeRuleFunc = new ImageIcon(classLoader.getResource(PATH + "dflt_mapped_rule_func.gif"));
		dfltConstantApplied = new ImageIcon(classLoader.getResource(PATH + "dflt_constant_value.gif"));
		dfltValue = new ImageIcon(classLoader.getResource(PATH + "dflt_value.gif"));
		dfltEmptyRoot = new ImageIcon(classLoader.getResource(PATH + "dflt_empty_root.gif"));

		dfltPrimary = new ImageIcon(classLoader.getResource(PATH + "dflt_primary.gif"));
		dfltFilterRule = new ImageIcon(classLoader.getResource(PATH + "dflt_filter_rule.gif"));				
		dfltFilterNPrimary = new ImageIcon(classLoader.getResource(PATH + "dflt_filter_primary.gif"));

		used_conflict = new ImageIcon(classLoader.getResource(PATH + "remapping_used_conflict.gif"));
		used_child_conflict = new ImageIcon(classLoader.getResource(PATH + "conflict_parent.gif"));
		used_type = new ImageIcon(classLoader.getResource(PATH + "remapping_used_type.gif"));
		used_length = new ImageIcon(classLoader.getResource(PATH + "remapping_used_length.gif"));
		used_type_length = new ImageIcon(classLoader.getResource(PATH + "remapping_used_type_length.gif"));
		unused_conflict = new ImageIcon(classLoader.getResource(PATH + "remapping_unused_conflict.gif"));
		unused_type = new ImageIcon(classLoader.getResource(PATH + "remapping_unused_type.gif"));
		unused_length = new ImageIcon(classLoader.getResource(PATH + "remapping_unused_length.gif"));
		unused_type_length = new ImageIcon(classLoader.getResource(PATH + "remapping_unused_type_length.gif"));
		remapping_new = new ImageIcon(classLoader.getResource(PATH + "remapping_new.gif"));
		remapping_removed = new ImageIcon(classLoader.getResource(PATH + "remapping_removed.gif"));
		nextConflict = new ImageIcon(classLoader.getResource(PATH + "next_conflict.gif"));
		prevConflict = new ImageIcon(classLoader.getResource(PATH + "prev_conflict.gif"));
		applyRemap = new ImageIcon(classLoader.getResource(PATH + "Go.gif"));
		
		expandedButtonIcon = new ImageIcon(classLoader.getResource(PATH + "expanded.gif"));
		collapsedButtonIcon = new ImageIcon(classLoader.getResource(PATH + "collapsed.gif"));
		
		nodesIcon = 	new ImageIcon(classLoader.getResource(PATH + "nodes.gif"));
		treeViewIcon = new ImageIcon(classLoader.getResource(PATH + "treenodes.gif"));

		ruleMenuIcon = new ImageIcon(classLoader.getResource(PATH + "ruleMenuIcon.gif"));
		funcMenuIcon = new ImageIcon(classLoader.getResource(PATH + "funcMenuIcon.gif"));
		valueMenuIcon = new ImageIcon(classLoader.getResource(PATH + "valueMenuIcon.gif"));
		primaryMenuIcon = new ImageIcon(classLoader.getResource(PATH + "primaryMenuIcon.gif"));
		propsMenuIcon = new ImageIcon(classLoader.getResource(PATH + "propsMenuIcon.gif"));
		pathMenuIcon = new ImageIcon(classLoader.getResource(PATH + "pathMenuIcon.gif"));
		deleteMenuIcon = new ImageIcon(classLoader.getResource(PATH + "deleteMenuIcon.gif"));
		translations = new ImageIcon(classLoader.getResource(PATH + "translations.gif"));
		transformations = new ImageIcon(classLoader.getResource(PATH + "transformations.gif"));

		treeOpenFolder = new ImageIcon(classLoader.getResource(PATH + "open_folder.gif"));
		treeClosedFolder = new ImageIcon(classLoader.getResource(PATH + "closed_folder.gif"));

		newMapIcon = new ImageIcon(classLoader.getResource(PATH + "newMap.gif"));
		deleteMapIcon = new ImageIcon(classLoader.getResource(PATH + "deleteMap.gif"));
		findIcon = new ImageIcon(classLoader.getResource(PATH + "find.gif"));
		saveMapIcon = new ImageIcon(classLoader.getResource(PATH + "save.gif"));
		saveAsMapIcon = new ImageIcon(classLoader.getResource(PATH + "saveAs.gif"));
		blankIcon = new ImageIcon(classLoader.getResource(PATH + "blank.gif"));
		closeMapIcon = new ImageIcon(classLoader.getResource(PATH + "close_view.gif"));
		printerIcon = new ImageIcon(classLoader.getResource(PATH + "printer.png"));
		functionIcon = new ImageIcon(classLoader.getResource(PATH + "func.gif"));
		exportIcon = new ImageIcon(classLoader.getResource(PATH + "export.gif"));
		importIcon = new ImageIcon(classLoader.getResource(PATH + "import.gif"));
		dataSourceIcon = new ImageIcon(classLoader.getResource(PATH + "dataSource.gif"));
		userIcon = new ImageIcon(classLoader.getResource(PATH + "user.gif"));
        refreshIcon = new ImageIcon(classLoader.getResource(PATH + "refresh.gif"));
        unlockIcon = new ImageIcon(classLoader.getResource(PATH + "lock_open.png"));
        exitIcon = new ImageIcon(classLoader.getResource(PATH + "exit.png"));
        blinkInvalid = new ImageIcon(classLoader.getResource(PATH + "invalid.gif"));
	}
	public ImageIcon getDraggedNDroppedIcon() {
		return flag;
	}

	/**
	 * Returns the dfltMappable.
	 * @return ImageIcon
	 */
	public ImageIcon getDfltMappable() {
		return dfltMappable;
	}

	/**
	 * Returns the dfltSourceNode.
	 * @return ImageIcon
	 */
	public ImageIcon getDfltSourceNode() {
		return dfltSourceNode;
	}

	/**
	 * Returns the dfltTargetNode.
	 * @return ImageIcon
	 */
	public ImageIcon getDfltTargetNode() {
		return dfltTargetNode;
	}

	/**
	 * Returns the dfltTargetNodeFunc.
	 * @return ImageIcon
	 */
	public ImageIcon getDfltTargetNodeFunc() {
		return dfltTargetNodeFunc;
	}

	/**
	 * Returns the dfltTargetNodeRule.
	 * @return ImageIcon
	 */
	public ImageIcon getDfltTargetNodeRule() {
		return dfltTargetNodeRule;
	}

	/**
	 * Returns the dfltTargetNodeRuleFunc.
	 * @return ImageIcon
	 */
	public ImageIcon getDfltTargetNodeRuleFunc() {
		return dfltTargetNodeRuleFunc;
	}

	/**
	 * Returns the dfltConstantApplied.
	 * @return ImageIcon
	 */
	public ImageIcon getDfltConstantApplied() {
		return dfltConstantApplied;
	}

	public ImageIcon getDfltPrimaryApplied() {
		return dfltPrimary;
	}

	public ImageIcon getDfltFilterRuleApplied() {
		return dfltFilterRule;
	}

	public ImageIcon getDfltFilterNPrimaryApplied() {
		return dfltFilterNPrimary;
	}

	/**
	 * Returns the dfltValue.
	 * @return ImageIcon
	 */
	public ImageIcon getDfltValue() {
		return dfltValue;
	}

	/**
	 * Returns the dfltEmptyRoot.
	 * @return ImageIcon
	 */
	public ImageIcon getDfltEmptyRoot() {
		return dfltEmptyRoot;
	}

	/**
	 * @return
	 */
	public ImageIcon getCollapsedButtonIcon()
	{
		return collapsedButtonIcon;
	}

	/**
	 * @return
	 */
	public ImageIcon getExpandedButtonIcon()
	{
		return expandedButtonIcon;
	}

	/**
	 * @return
	 */
	public ImageIcon getNodesIcon()
	{
		return nodesIcon;
	}

	/**
	 * @return
	 */
	public ImageIcon getTreeViewIcon()
	{
		return treeViewIcon;
	}

	// --------------------------------------------------
	//   Remapping icons.
	// --------------------------------------------------

	public ImageIcon getUsedConflictIcon()
	{
		return used_conflict;
	}
	
	public ImageIcon getUsedTypeIcon()
	{
		return used_type;
	}
	
	public ImageIcon getUsedLengthIcon()
	{
		return used_length;
	}
	
	public ImageIcon getUsedTypeLengthIcon()
	{
		return used_type_length;
	}
	
	public ImageIcon getUnusedConflictIcon()
	{
		return unused_conflict;
	}
	
	public ImageIcon getUnusedTypeIcon()
	{
		return unused_type;
	}
	
	public ImageIcon getUnusedLengthIcon()
	{
		return unused_length;
	}
	
	public ImageIcon getUnusedTypeLengthIcon()
	{
		return unused_type_length;
	}
	
	public ImageIcon getRemappingNew()
	{
		return remapping_new;
	}

	public ImageIcon getRemappingRemoved()
	{
		return remapping_removed;
	}
	
	public ImageIcon getUsedChildConflictIcon() {
		return used_child_conflict;
	}
	
}
