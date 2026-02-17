package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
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

public class QuickRightJustifyFrame extends QuickFunctionFrame
{
	private static final long serialVersionUID = -5096422136517745942L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	private JTextField param;

    public QuickRightJustifyFrame(DNDFrame parentFrame, XGTreeNode node, boolean srcFunc)
    {
        super("Quick Right Justify", parentFrame, node, srcFunc);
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

        JPanel paramPanel = new JPanel(new GridLayout(1,2));
        param = new JTextField(3);
        JLabel label = new JLabel("Field Length:         ");
        paramPanel.add(label);
        paramPanel.add(param);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(paramPanel, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        getContentPane().add(panel, java.awt.BorderLayout.CENTER);
        setSize(300, 135);
        Utils.centerComponent(this, getParentFrame().getParentFrame());

        setFrameIcon(getParentFrame().getParentFrame().getCscIcon());
        param.requestFocus();
        setVisible(true);
    }

	public void actionPerformed(ActionEvent ae)
    {
        //Object src = ae.getSource();
        if (ae.getActionCommand().equalsIgnoreCase("OK"))
        {
            buildAndWriteFunction();
        }

        this.dispose();
    }

	protected void buildAndWriteFunction()
    {
        int length = getJustifyLength();
        if (length == -1)
        {
            JOptionPane.showMessageDialog(this, "FAILED: Invalid length");
            return;
        }
        if (log.isDebugEnabled())
            log.debug("Length: " + length);

        Expression expr = buildExpression(length);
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

    private int getJustifyLength()
    {
        int length = 0;

        if (param.getText() == null)
            return -1;

        try
        {
            length = Integer.parseInt(param.getText());
        }
        catch (NumberFormatException e)
        {
            return -1;
        }

        if (length <= 0)
            return -1;

        return length;
    }

    private Expression buildExpression(int length)
    {
        Expression e = new Expression("RightJustify");
        if (log.isDebugEnabled())
            log.debug("Selected Node Path: " + getSourcePath());
        e.addParam(new Parameter(true, getSourcePath()));
        e.addParam(new Parameter(false, String.valueOf(length)));
        return e;
    }
}
