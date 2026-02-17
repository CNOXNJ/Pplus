package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.List;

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

public class QuickSubstringFrame extends QuickFunctionFrame
{
	private static final long serialVersionUID = 8269418174234954511L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	private JTextField startPos;
    private JTextField endPos;

    public QuickSubstringFrame(DNDFrame parentFrame, XGTreeNode node, boolean srcFunc)
    {
        super("Quick Substring", parentFrame, node, srcFunc);
        initComponents();
    }

    private void initComponents()
    {
        if (getSourcePaths().size() == 0)
        {
            JOptionPane.showMessageDialog(this, "FAILED: Cannot identify source element.");
            return;
        }

        JPanel topPanel = getTopPanel();
        JPanel bottomPanel = getBottomPanel();

        JPanel paramPanel = new JPanel(new GridLayout(2,2));
        startPos = new JTextField(3);
        endPos = new JTextField(3);
        JLabel labels = new JLabel("Substring Start:      ");
        JLabel labele = new JLabel("Substring End         ");
        paramPanel.add(labels);
        paramPanel.add(startPos);
        paramPanel.add(labele);
        paramPanel.add(endPos);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(topPanel,BorderLayout.NORTH);
        panel.add(paramPanel,BorderLayout.CENTER);
        panel.add(bottomPanel,BorderLayout.SOUTH);

        getContentPane().add(panel, java.awt.BorderLayout.CENTER);
        setSize(300, 155);
        Utils.centerComponent(this, getParentFrame().getParentFrame());

        setFrameIcon(getParentFrame().getParentFrame().getCscIcon());
        startPos.requestFocus();
        setVisible(true);
    }

	protected void buildAndWriteFunction()
    {
        int start = getStart();
        if (start == -1)
        {
            JOptionPane.showMessageDialog(this, "FAILED: Invalid start position.");
            return;
        }
        if (log.isDebugEnabled())
            log.debug("Start: " + start);

        int end = getEnd(start);
        if (end == -1)
        {
            JOptionPane.showMessageDialog(this, "FAILED: Invalid end position.");
            return;
        }
        if (log.isDebugEnabled())
            log.debug("End: " + end);

        Expression expr = buildExpression(start, end);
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

    private int getStart()
    {
        int start;

        if (startPos.getText() == null)
            return -1;

        try
        {
            start = Integer.parseInt(startPos.getText());
        }
        catch (NumberFormatException e)
        {
            return -1;
        }

        if (start <= 0)
            return -1;

        return start;
    }

    private int getEnd(int start)
    {
        int end;

        if (endPos.getText() == null)
            return -1;

        try
        {
            end = Integer.parseInt(endPos.getText());
        }
        catch (NumberFormatException e)
        {
            return -1;
        }

        if (end < start)
            return -1;

        return end;
    }

    private Expression buildExpression(int startPos, int endPos)
    {
        Expression e = new Expression("Substring");
        if (log.isDebugEnabled())
            log.debug("Selected Node Path: " + getSourcePath());
        e.addParam(new Parameter(true, getSourcePath()));
        e.addParam(new Parameter(false, String.valueOf(startPos)));
        e.addParam(new Parameter(false, String.valueOf(endPos)));
        return e;
    }
}
