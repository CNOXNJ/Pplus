package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.awt.BorderLayout;
import java.util.List;

import javax.swing.JOptionPane;
import javax.swing.JPanel;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.Expression;
import com.csc.fsg.life.xg.dbtable.Function;
import com.csc.fsg.life.xg.dbtable.Parameter;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.clientutils.Utils;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;

public class QuickTrimFrame extends QuickFunctionFrame
{
	private static final long serialVersionUID = -5553694426463517468L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	public QuickTrimFrame(DNDFrame parentFrame, XGTreeNode node, boolean srcFunc)
    {
        super("Quick Trim", parentFrame, node, srcFunc);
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

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(topPanel,BorderLayout.NORTH);
        panel.add(bottomPanel,BorderLayout.SOUTH);

        getContentPane().add(panel, java.awt.BorderLayout.CENTER);
        setSize(300, 118);
        Utils.centerComponent(this, getParentFrame().getParentFrame());

        setFrameIcon(getParentFrame().getParentFrame().getCscIcon());
        setVisible(true);
    }

	protected void buildAndWriteFunction()
    {
        Expression expr = buildExpression();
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

    private Expression buildExpression()
    {
        Expression e = new Expression("Trim");
        if (log.isDebugEnabled())
            log.debug("Selected Node Path: " + getSourcePath());
        e.addParam(new Parameter(true, getSourcePath()));
        return e;
    }
}
