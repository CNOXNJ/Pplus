package com.csc.fsg.life.xg.ui.xgtree;

import java.awt.*;

import javax.swing.*;
import javax.swing.event.*;
import javax.swing.tree.TreePath;

import com.csc.fsg.life.common.*;
import com.csc.fsg.life.xg.ui.mapper.*;
import com.csc.fsg.life.xg.ui.actions.*;
import com.csc.fsg.life.xg.ui.rulesnfunctions.XGRuleTree;

import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.treenodes.copybook.CopyBookTreeNode;
import com.csc.fsg.life.xg.treenodes.schema.ValueMutableTreeNode;

public class XGMapTreeMenuListener extends XGTreeMenuListener {
	
	public static final String RULE = "Rule";
    public static final String NEW_RULE = "New Rule";
    public static final String EXISTING_RULE = "Existing Rule";
    public static final String VIEW_RULE = "View Rule";
    public static final String REMOVE_RULE = "Remove Rule";

    public static final String FUNCTION = "Function";
    public static final String NEW_FUNCTION = "New Function";
    public static final String EXISTING_FUNCTION = "Existing Function";
    public static final String VIEW_FUNCTION = "View Function";
    //SPR#230
    public static final String REMOVE_FUNCTION = "Remove Function";

    public static final String QUICK_TRANSLATE = "Quick Translation";
    public static final String QUICK_CONCAT    = "Quick Concatenation";
    public static final String QUICK_SUBSTRING = "Quick Substring";
    public static final String QUICK_RTJUSTIFY = "Quick Right Justify";
    public static final String QUICK_TRIM      = "Quick Trim";

    public static final String ASSIGN_VALUE = "Assign Value";
    public static final String DELETE = "Delete ";
    public static final String EDIT_VALUE = "Edit Value";

    public static final String VIEW_MAPPINGS = "View Mappings ";
    public static final String SHOW_PATH = "ShowPath";
    public static final String PROPERTIES = "Properties..";
    public static final String OCCUR_SPECIFIC = "Occur Specific";
    public static final String OCCR_SPC_MAPPING = "Occur Specific Mapping ";
    public static final String PRIMARY = "Primary...";

    public static final String FILTER_RULE = "Filter Rule";
    public static final String SEARCH = "Search...";
    
    public XGMapTreeMenuListener(XGTree tree, DNDFrame parentFrame)
    {
        super(tree, parentFrame);
    }

    protected void showPopupMenuItems(PopupMenuEvent e, TreePath path)
    {
        JPopupMenu m = (JPopupMenu) e.getSource();
        XGTreeNode node = (XGTreeNode) path.getLastPathComponent();
        XGTreeNode parentNode = (XGTreeNode) node.getParent();

        if (node.isDropped())
        {
            JMenuItem assignValueMenu = new JMenuItem(ASSIGN_VALUE);
            assignValueMenu.setAction(new ActionAssignValue(ASSIGN_VALUE, node, parentFrame, tree));
            assignValueMenu.setIcon(Images.getInstance().getDfltValue());
            m.add(assignValueMenu);

            showRuleItems(m, node, false);
            if (showFunction(node))
                showFunctionItem(m, node, false);
        }
        // Allow editing constant only when no function applied on parent and no func/rule on itself
		if (node.isAssignedValue() && !node.isFunctionApplied()
				&& !node.isRuleApplied() && !parentNode.isFunctionApplied()) {
			
            JMenuItem editValue = new JMenuItem(EDIT_VALUE);
            editValue.setAction(new ActionAssignValue(EDIT_VALUE, node, parentFrame, tree));
            editValue.setIcon(Images.getInstance().getDfltValue());
            m.add(editValue);
        }        

		if (node.isDraggedNDropped() && parentNode.isDropped() && !parentNode.isFunctionApplied())
        {
            showRuleItems(m, node, true);
            showFunctionItem(m, node, true);
            m.addSeparator();

            JMenuItem deleteMenu = new JMenuItem(DELETE);
            deleteMenu.setAction(new ActionDeleteNode(DELETE, node, tree, parentFrame));
            deleteMenu.setIcon(Images.getInstance().deleteMenuIcon);
            m.add(deleteMenu);
        }

        if (node.isEligibleForPrimary() && tree instanceof XGTrgTree)
        {
            showFilterRuleItems(m, node, true);
            JMenuItem primaryMenu = new JMenuItem(PRIMARY);
            primaryMenu.setAction(new ActionEditPrimary(PRIMARY, node, tree, parentFrame));
            primaryMenu.setIcon(Images.getInstance().getDfltPrimaryApplied());
            m.add(primaryMenu);
            JCheckBoxMenuItem box = new JCheckBoxMenuItem(OCCUR_SPECIFIC);

            if (node.isOccursNode()) {
                if (node.isOccursSpecificMapping())
                    box.setSelected(true);
                box.addActionListener(
                    new ActionOccurSpecificMapping(OCCR_SPC_MAPPING, node, parentFrame, m));
                m.add(box);
            }

        }

        if (node instanceof ValueMutableTreeNode)
        {
            showMoreItems(m, node, tree);
        }

        if (node instanceof CopyBookTreeNode)
        {
            showMoreOccurs(m, node);
        }

        if (node.isDragged() && !parentNode.isDropped())
        {
            m.add(new ActionViewMappings(VIEW_MAPPINGS, node, parentFrame));
            m.addSeparator();
        }

        if (!node.isDraggedNDropped() && tree instanceof XGDropTree && !node.isRoot())
        {
            if (node.getChildCount() == 0 || node.hasOnlyAttributes()) {
                JMenuItem assignValueMenu = new JMenuItem(ASSIGN_VALUE);
                assignValueMenu.setAction(new ActionAssignValue(ASSIGN_VALUE, node, parentFrame, tree));
                assignValueMenu.setIcon(Images.getInstance().getDfltValue());
                m.add(assignValueMenu);
            }
        }

        if (!node.isRoot() && parentNode.isRoot() && !(tree instanceof XGRuleTree))
        {
            JMenuItem deleteMenu = new JMenuItem(DELETE);
            deleteMenu.setAction(new ActionDeleteNode(DELETE, node, tree, parentFrame));
            deleteMenu.setIcon(Images.getInstance().deleteMenuIcon);
            m.add(deleteMenu);
        }

        if (!node.isRoot())
        {
            JMenuItem searchMenu = new JMenuItem(SEARCH);
            searchMenu.setAction(new ActionSearch(node, parentFrame,tree));
            searchMenu.setIcon(Images.getInstance().findIcon);
            searchMenu.setText(SEARCH);
            m.add(searchMenu);
            m.addSeparator();
            JMenuItem pathMenu = new JMenuItem(SHOW_PATH);
            pathMenu.setAction(new ActionShowPath(SHOW_PATH, node, parentFrame));
            pathMenu.setIcon(Images.getInstance().pathMenuIcon);
            m.add(pathMenu);
            JMenuItem propsMenu = new JMenuItem(PROPERTIES);
            propsMenu.setAction(new ActionProperties(PROPERTIES, node, parentFrame));
            propsMenu.setIcon(Images.getInstance().propsMenuIcon);
            m.add(propsMenu);
        }

        Component[] me = m.getComponents();
        XGMap map = parentFrame.getMap();

        if (map.getLockStatus().equals(XGMap.RO_LOCK) || map.getLockStatus().equals(XGMap.RO_GLOBAL_LOCK))
        {
            for (int i = 0; i < me.length; i++) {
                if (me[i] instanceof AbstractButton) {
                    String mel = ((AbstractButton) me[i]).getText();
                    if (!(mel.equals(SHOW_PATH)
                        || mel.equals(PROPERTIES)
                        || mel.equals(RULE)
                        || mel.equals(FUNCTION)
                        || mel.equals(FILTER_RULE)
                        || mel.equals(VIEW_MAPPINGS)
                        || mel.equals(SEARCH)
                        || mel.equals(PRIMARY)))
                        me[i].setEnabled(false);
                }
            }
        }
    }

    private void showFunctionItem(JPopupMenu m, XGTreeNode node, boolean b)
    {
        XGMap map = parentFrame.getMap();
        if (!node.isFunctionApplied())
        {
            if (map.getLockStatus().equals(XGMap.RO_LOCK) || map.getLockStatus().equals(XGMap.RO_GLOBAL_LOCK)
            		|| (!parentFrame.getSourceTree().isDragEnabled()))
            {
                m.setEnabled(false);
            }
            else
            {
                JMenu funcItem = new JMenu(FUNCTION);
                funcItem.setIcon(Images.getInstance().getDfltTargetNodeFunc());
                JMenuItem newFuncItem = new JMenuItem(NEW_FUNCTION);
                JMenuItem existingFuncItem = new JMenuItem(EXISTING_FUNCTION);
                JMenuItem quikTransItem = new JMenuItem(QUICK_TRANSLATE);
                JMenuItem quikConcatItem = new JMenuItem(QUICK_CONCAT);
                JMenuItem quikTrimItem = new JMenuItem(QUICK_TRIM);
                JMenuItem quikSubstringItem = new JMenuItem(QUICK_SUBSTRING);
                JMenuItem quikRtJustItem = new JMenuItem(QUICK_RTJUSTIFY);

                funcItem.add(newFuncItem);
                funcItem.add(existingFuncItem);
                funcItem.addSeparator();
                funcItem.add(quikTransItem);
                funcItem.add(quikConcatItem);
                funcItem.add(quikSubstringItem);
                funcItem.add(quikRtJustItem);
                funcItem.add(quikTrimItem);

                newFuncItem.addActionListener(new ActionApplyFunction(NEW_FUNCTION, node, parentFrame, null, b));
                existingFuncItem.addActionListener(new ActionApplyFunction(EXISTING_FUNCTION, node, parentFrame, null, b));
                quikTransItem.addActionListener(new ActionApplyFunction(QUICK_TRANSLATE, node, parentFrame, null, b));
                quikConcatItem.addActionListener(new ActionApplyFunction(QUICK_CONCAT, node, parentFrame, null, b));
                quikTrimItem.addActionListener(new ActionApplyFunction(QUICK_TRIM, node, parentFrame, null, b));
                quikSubstringItem.addActionListener(new ActionApplyFunction(QUICK_SUBSTRING, node, parentFrame, null, b));
                quikRtJustItem.addActionListener(new ActionApplyFunction(QUICK_RTJUSTIFY, node, parentFrame, null, b));

                m.add(funcItem);
            }
        }
        else
        {
            if (map.getLockStatus().equals(XGMap.RO_LOCK) || map.getLockStatus().equals(XGMap.RO_GLOBAL_LOCK))
            {
                JMenu applyFunctionItem = new JMenu(FUNCTION);
                applyFunctionItem.setIcon(Images.getInstance().getDfltTargetNodeFunc());
                JMenuItem viewFunctionitem = new JMenuItem(VIEW_FUNCTION);
                applyFunctionItem.add(viewFunctionitem);
                viewFunctionitem.addActionListener(new ActionApplyFunction(VIEW_FUNCTION, node, parentFrame, null, b));
                m.add(applyFunctionItem);
            }
            else
            {
                JMenu applyFunctionItem = new JMenu(FUNCTION);
                applyFunctionItem.setIcon(Images.getInstance().getDfltTargetNodeFunc());

                JMenuItem viewFunctionitem = new JMenuItem(VIEW_FUNCTION);
                //SPR #230
                JMenuItem removeFunctionItem = new JMenuItem(REMOVE_FUNCTION);
                applyFunctionItem.add(viewFunctionitem);
                applyFunctionItem.add(removeFunctionItem);

                viewFunctionitem.addActionListener(new ActionApplyFunction(VIEW_FUNCTION, node, parentFrame, null, b));
                //SPR #230
                removeFunctionItem.addActionListener(new ActionApplyFunction(REMOVE_FUNCTION, node, parentFrame, null, b));

                m.add(applyFunctionItem);
            }
        }
    }

    private boolean showFunction(XGTreeNode node)
    {
        int childCount = node.getChildCount();
        boolean showFunctionItem = true;
        for (int i = 0; i < childCount; i++) {
            XGTreeNode cNode = (XGTreeNode) node.getChildAt(i);
            if (cNode.isRuleApplied() || cNode.isFunctionApplied())
                showFunctionItem = false;
        }
        return showFunctionItem;
    }

    private void showRuleItems(JPopupMenu m, XGTreeNode node, boolean b)
    {
        XGMap map = parentFrame.getMap();
        if (!node.isRuleApplied())
        {
            if (map.getLockStatus().equals(XGMap.RO_LOCK) || map.getLockStatus().equals(XGMap.RO_GLOBAL_LOCK)
            		|| (!parentFrame.getSourceTree().isDragEnabled()))
            {
                m.setEnabled(false);
            }
            else
            {
                JMenu ruleItem = new JMenu(RULE);
                ruleItem.setIcon(Images.getInstance().getDfltTargetNodeRule());
                JMenuItem newRuleItem = new JMenuItem(NEW_RULE);
                JMenuItem existingRuleItem = new JMenuItem(EXISTING_RULE);

                ruleItem.add(newRuleItem);
                ruleItem.add(existingRuleItem);

                newRuleItem.addActionListener(new ActionBuildRule(NEW_RULE, node, parentFrame, null, b));
                existingRuleItem.addActionListener(new ActionBuildRule(EXISTING_RULE, node, parentFrame, null, b));

                m.add(ruleItem);
            }

        }
        else
        {
            if (map.getLockStatus().equals(XGMap.RO_LOCK) || map.getLockStatus().equals(XGMap.RO_GLOBAL_LOCK))
            {
                JMenu applyRuleItem = new JMenu(RULE);
                applyRuleItem.setIcon(Images.getInstance().getDfltTargetNodeRule());
                JMenuItem viewRuleItem = new JMenuItem(VIEW_RULE);
                applyRuleItem.add(viewRuleItem);
                viewRuleItem.addActionListener(new ActionBuildRule(VIEW_RULE, node, parentFrame, null, b));
                m.add(applyRuleItem);
            }
            else
            {
                JMenu applyRuleItem = new JMenu(RULE);
                applyRuleItem.setIcon(Images.getInstance().getDfltTargetNodeRule());
                JMenuItem viewRuleItem = new JMenuItem(VIEW_RULE);
                JMenuItem removeRuleItem = new JMenuItem(REMOVE_RULE);

                applyRuleItem.add(viewRuleItem);
                applyRuleItem.add(removeRuleItem);

                viewRuleItem.addActionListener(new ActionBuildRule(VIEW_RULE, node, parentFrame, null, b));
                removeRuleItem.addActionListener(new ActionBuildRule(REMOVE_RULE, node, parentFrame, null, b));
                m.add(applyRuleItem);
            }
        }
    }

    private void showFilterRuleItems(JPopupMenu m, XGTreeNode node, boolean b)
    {
        XGMap map = parentFrame.getMap();
        if (!node.isFilterRuleApplied())
        {
            if (map.getLockStatus().equals(XGMap.RO_LOCK) || map.getLockStatus().equals(XGMap.RO_GLOBAL_LOCK)
            		|| (!parentFrame.getSourceTree().isDragEnabled()))
            {
                m.setEnabled(false);
            }
            else
            {
                JMenu ruleItem = new JMenu(FILTER_RULE);
                ruleItem.setIcon(Images.getInstance().getDfltFilterRuleApplied());
                JMenuItem newRuleItem = new JMenuItem(NEW_RULE);
                JMenuItem existingRuleItem = new JMenuItem(EXISTING_RULE);
                ruleItem.add(newRuleItem);
                ruleItem.add(existingRuleItem);
                newRuleItem.addActionListener(new ActionBuildRule(NEW_RULE, node, parentFrame, null, false));
                existingRuleItem.addActionListener(new ActionBuildRule(EXISTING_RULE, node, parentFrame, null, false));
                m.add(ruleItem);
            }
        }
        else
        {
            if (map.getLockStatus().equals(XGMap.RO_LOCK) || map.getLockStatus().equals(XGMap.RO_GLOBAL_LOCK))
            {
                JMenu applyRuleItem = new JMenu(FILTER_RULE);
                applyRuleItem.setIcon(Images.getInstance().getDfltFilterRuleApplied());
                JMenuItem viewRuleItem = new JMenuItem(VIEW_RULE);
                applyRuleItem.add(viewRuleItem);
                viewRuleItem.addActionListener(new ActionBuildRule(VIEW_RULE, node, parentFrame, null, false));
                m.add(applyRuleItem);
            }
            else
            {
                JMenu applyRuleItem = new JMenu(FILTER_RULE);
                applyRuleItem.setIcon(Images.getInstance().getDfltFilterRuleApplied());
                JMenuItem viewRuleItem = new JMenuItem(VIEW_RULE);
                JMenuItem removeRuleItem = new JMenuItem(REMOVE_RULE);
                applyRuleItem.add(viewRuleItem);
                applyRuleItem.add(removeRuleItem);
                viewRuleItem.addActionListener(new ActionBuildRule(VIEW_RULE, node, parentFrame, null, false));
                removeRuleItem.addActionListener(new ActionBuildRule(REMOVE_RULE, node, parentFrame, null, false));
                m.add(applyRuleItem);
            }
        }
    }
}
