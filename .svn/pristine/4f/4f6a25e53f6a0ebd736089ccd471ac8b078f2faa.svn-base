/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.Expression;
import com.csc.fsg.life.xg.dbtable.Function;
import com.csc.fsg.life.xg.dbtable.Parameter;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.clientutils.Utils;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;

public class QuickConcatFrame extends QuickFunctionFrame
{

	private static final long serialVersionUID = -7639873480852127904L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private static final int ELEMENTS = 4;

    private List<List<String>> sourcePathsLists = new ArrayList<List<String>>();
    private List<List<String>> shortSourcePathLists = new ArrayList<List<String>>();

    private JTextField delim;
    private String[] selectedElements;

    public QuickConcatFrame(DNDFrame parentFrame, XGTreeNode node, boolean srcFunc)
    {
        super("Quick Concatentation", parentFrame, node, srcFunc);
        List<String> comboValueList = getShortPaths();

        Enumeration<?> childNodes = null;
		if (node.isAssignedValue() || node.isDraggedNDropped()) {
			childNodes = node.getParent().children();
		} else if (!node.isAssignedValue() && !node.isDraggedNDropped()) {
			childNodes = getNode().children();
		}
		while (childNodes.hasMoreElements()) {
			XGTreeNode child = (XGTreeNode) childNodes.nextElement();
			if (child.isAssignedValue())
				comboValueList.add(child.getElementName());
		}

		for (int i = 0; i < ELEMENTS; i++) {
            sourcePathsLists.add(getSourcePaths());
			shortSourcePathLists.add(comboValueList);
        }
        selectedElements = new String[ELEMENTS];

    	if (comboValueList.size() == 0) {
            JOptionPane.showMessageDialog(this, "FAILED: Cannot identify source element.");
            return;
        }
        initComponents();
    }

    private void initComponents()
    {
        JPanel topPanel = getNamePanel();
        JPanel bottomPanel = getBottomPanel();

        JPanel paramPanel = new JPanel(new GridLayout(5,2));
        delim = new JTextField(35);
        JLabel label0 = new JLabel("Delimiter:         ");
        paramPanel.add(label0);
        paramPanel.add(delim);

        for (int i = 0; i < ELEMENTS; i++)
        {
            JPanel elementPanel = new JPanel(new GridLayout(1, 1));
            JLabel label = new JLabel("Element " + String.valueOf(i+1) + ":          ");
            JComboBox elementCombo = new JComboBox(shortSourcePathLists.get(i).toArray());
            elementCombo.setEditable(true);
            elementCombo.setSelectedItem("");
            elementCombo.addItemListener(new ConcatItemListener(i));
            elementCombo.setFont(new Font("Dialog", Font.PLAIN, 12));
            selectedElements[i] = (String) elementCombo.getSelectedItem();
            elementPanel.add(elementCombo);
            paramPanel.add(label);
            paramPanel.add(elementPanel);
        }

        paramPanel.setPreferredSize(new Dimension(300,75));

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(paramPanel, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        getContentPane().add(panel, java.awt.BorderLayout.CENTER);
        setSize(300, 200);
        Utils.centerComponent(this, getParentFrame().getParentFrame());
        setFrameIcon(getParentFrame().getParentFrame().getCscIcon());
        delim.requestFocus();
        setVisible(true);
    }

	protected void buildAndWriteFunction()
    {
        if (log.isDebugEnabled())
        {
            log.debug("Delimiter: \"" + delim.getText() + "\"");
            log.debug("Selected Element 1: \"" + selectedElements[0] + "\"");
            log.debug("Selected Element 2: \"" + selectedElements[1] + "\"");
            log.debug("Selected Element 3: \"" + selectedElements[2] + "\"");
            log.debug("Selected Element 4: \"" + selectedElements[3] + "\"");
        }

        if (selectedElements[0] == null || selectedElements[0].trim().equals("")
         || selectedElements[1] == null || selectedElements[1].trim().equals(""))
        {
            JOptionPane.showMessageDialog(this, "FAILED: First two elements must have values.");
            return;
        }

        Expression expr = buildExpression(delim.getText());
        if (expr == null)
            return;
        String exprXml = expr.toXML();
        if (log.isDebugEnabled())
            log.debug("Expression to XML: " + exprXml);
        List response = null;
        try
        {
            response = sendToServer(getFunction(expr, exprXml, getFunctionName()));
        }
        catch (Exception e)
        {
            JOptionPane.showMessageDialog(this, "FAILED: Could not create function.");
        }

        String result = (String) response.get(0);
        Function func = (Function) response.get(1);
        if (result.equalsIgnoreCase("SUCCESS") && func != null)
        {
            try
            {
                updateNode(func);
            }
            catch (Exception e)
            {
                JOptionPane.showMessageDialog(this, "FAILED: Created Function but failed to create MapElement/MapElementSrcPath." + e.getMessage());
                return;
            }
            JOptionPane.showMessageDialog(this, "SUCCESS!");
        }
        else
        {
            JOptionPane.showMessageDialog(this, "FAILED: Could not create the function.");
            return;
        }
    }

    private Expression buildExpression(String delim)
    {
        Expression e = new Expression("Concat");
        e.addParam(new Parameter(false, "\"" + delim + "\""));
        for (int i=0; i<ELEMENTS; i++)
        {
            List<String> l = shortSourcePathLists.get(i);
            if (l.contains(selectedElements[i]))
            {
                int j = l.indexOf(selectedElements[i]);
                List<String> spList = sourcePathsLists.get(i);
                // constants get added to the list after the source paths, index
				// will always be greater than source paths
                if (j > (spList.size() -1)){

                	// It is a constant, get the value from shortShourcePathLists
                	e.addParam(new Parameter(false, shortSourcePathLists.get(i).get(j)));
                } else {

                	e.addParam(new Parameter(true, spList.get(j)));
                }
            }
            else
            {
                e.addParam(new Parameter(false, "\"" + selectedElements[i] + "\""));
            }
        }
        return e;
    }

    public class ConcatItemListener implements ItemListener
    {
        int pointer;

        public ConcatItemListener(int i)
        {
            pointer = i;
        }

        public void itemStateChanged(ItemEvent event)
        {
            if (event.getStateChange() == ItemEvent.SELECTED)
                selectedElements[pointer] = event.getItem().toString().trim();
        }
    }
}
