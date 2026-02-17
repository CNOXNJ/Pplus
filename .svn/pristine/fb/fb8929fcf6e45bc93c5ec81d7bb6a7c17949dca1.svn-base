package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;
import javax.swing.tree.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.dbutils.UniqueNumberGenerator;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.*;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.treemodels.*;
import com.csc.fsg.life.xg.treenodes.*;
import com.csc.fsg.life.xg.ui.*;
import com.csc.fsg.life.xg.ui.clientutils.*;
import com.csc.fsg.life.xg.ui.mapper.*;

public abstract class QuickFunctionFrame extends JInternalFrame implements ActionListener
{
	private static final long serialVersionUID = -700560819300746276L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	//public static final boolean DEBUG = false;
    
    private DNDFrame parentFrame;
    private XGTreeNode node = null;
    private boolean srcFunc;
    private List<String> sourcePaths = new ArrayList<String>();
    private List<String> shortSourcePaths = new ArrayList<String>();
    private JTextField name;
    private String selectedValue;
    private RoundedButton okBtn;
    private RoundedButton cancelBtn;

    public DNDFrame getParentFrame()    {return parentFrame;}
    public XGTreeNode getNode()         {return node;}
    public boolean isSrcFunc()          {return srcFunc;}
    public List<String> getSourcePaths()   {return sourcePaths;}
    public List<String> getShortPaths()    {return shortSourcePaths;}
    public String getSourcePath()       {return sourcePaths.get(shortSourcePaths.indexOf(selectedValue));}
    public String getFunctionName()     {return name.getText();}

    public QuickFunctionFrame(String title, DNDFrame parentFrame, XGTreeNode node, boolean srcFunc)
    {
        super(title, true, true, true, true);
        this.parentFrame = parentFrame;
        this.node = node;
        this.srcFunc = srcFunc;
        determineSourcePaths();
    }

    protected void determineSourcePaths()
    {
        List<TreeNode> sourceNodes = getSourceNodeList();
        if (sourceNodes.size() == 0)
        {
            return;
        }
        for (int i = 0; i < sourceNodes.size(); i++)
        {
            List nodes = new ArrayList();
            Object obj = sourceNodes.get(i);
            if (obj instanceof XGTreeNode)
            {
                XGTreeNode xNode = (XGTreeNode) obj;
                TreePath tPath = xNode.getOldParentPath();
                if (tPath == null) {
                	continue;
                }
                for (int j=1; j<tPath.getPathCount(); j++)
                    nodes.add(tPath.getPathComponent(j));
            }
            else
            {
                return;
            }
            StringBuffer sb = new StringBuffer();
            for (int j=0; j<nodes.size(); j++)
            {
                sb.append(nodes.get(j));
                if (j < nodes.size()-1)
                    sb.append("/");
            }
            String path = sb.toString();
            sourcePaths.add(path);
            if (log.isDebugEnabled())
                log.debug("Source Path(" + String.valueOf(i+1) + "): " + path);
            shortSourcePaths.add(". . . " + path.substring(path.lastIndexOf('/')));
        }
    }

    protected List<TreeNode> getSourceNodeList()
    {
        List<TreeNode> childNodes = new ArrayList<TreeNode>();

        if (node != null)
        {
            XGTreeNode tempCNode = null;
            int childCount;
            if (srcFunc)
            {
                XGTreeNode pNode = (XGTreeNode) node.getParent();
                childCount = pNode.getChildCount();
                for (int i = 0; i < childCount; i++)
                {
                    tempCNode = (XGTreeNode) pNode.getChildAt(i);
                    if (tempCNode.isDraggedNDropped())childNodes.add(tempCNode);
                }
            }
            else
            {
                childCount = node.getChildCount();
                for (int i = 0; i < childCount; i++)
                {
                    tempCNode = (XGTreeNode) node.getChildAt(i);
                    if (tempCNode.isDraggedNDropped())childNodes.add(node.getChildAt(i));
                }
            }
        }

        return childNodes;
    }

    protected Function getFunction(Expression expr, String exprXml, String funcName)
    {
        String name = "";
        if (funcName == null || funcName.trim().equals(""))
        {
            name = expr.getFuncName();
            name = name + UniqueNumberGenerator.getUniqueNumber(funcName);
        }
        else
        {
            name = funcName.trim();
        }

        Function f = new Function();
        f.setHandlerClassName(name);
        f.setName(name);
        f.setType(Function.FUNCTION);
        f.setIsComplex(false);
        f.setRuleLevel(Rule.MAP_ELEM_RULE);
        f.setExpression(exprXml);
        return f;
    }

    protected List sendToServer(Function function) throws Exception
    {
        List request = new ArrayList();
        request.add("SAVENDYNAMICCLASS");
        request.add(function);
        request.add("FUNCTION");
        XGApplet applet = parentFrame.getParentFrame();
        List response = (List) HttpObjectComm.postObject(
                applet.getServerURL() + "servlet/RulesBaseServlet",
                request,
                false,
                applet.getWaitCursor());
        return response;
    }

    protected void updateNode(Function function)  throws Exception
    {
        if (isSrcFunc())
            RuleFunctionUtil.createMapElementSourcePath(parentFrame.getMap(), node, function, false);
        else
            RuleFunctionUtil.createMapElement(parentFrame.getMap(), node, function, false);

        XGTreeModel model = (XGTreeModel)parentFrame.getTargetTree().getModel();
        model.nodeChanged(node);
    }

    protected JPanel getNamePanel()
    {
        JPanel namePanel = new JPanel(new GridLayout(1,2));
        name = new JTextField(63);
        JLabel label = new JLabel("Function Name:        ");
        namePanel.add(label);
        namePanel.add(name);
        return namePanel;
    }

    protected JPanel getTopPanel()
    {
        JPanel namePanel = getNamePanel();
        JPanel sourcePanel = new JPanel(new GridLayout(1,2));
        JLabel labels = new JLabel("Source Path:          ");
        JComboBox sourceCombo = new JComboBox(shortSourcePaths.toArray());
        sourceCombo.addItemListener(new ItemListener()
        {
            public void itemStateChanged(ItemEvent event)
            {
                if (event.getStateChange() == ItemEvent.SELECTED)
                    selectedValue = event.getItem().toString().trim();
            }
        });
        sourceCombo.setFont(new Font("Dialog", Font.PLAIN, 12));
        sourcePanel.add(labels);
        sourcePanel.add(sourceCombo);
        selectedValue = (String)sourceCombo.getSelectedItem();
        sourcePanel.setPreferredSize(new Dimension(300,21));
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(namePanel, BorderLayout.NORTH);
        topPanel.add(sourcePanel, BorderLayout.SOUTH);
        return topPanel;
    }

    protected JPanel getBottomPanel()
    {
        JPanel bottomPanel = new JPanel();
        okBtn = new RoundedButton("OK");
        okBtn.addActionListener(this);
        bottomPanel.add(okBtn);
        cancelBtn = new RoundedButton("Cancel");
        cancelBtn.addActionListener(this);
        bottomPanel.add(cancelBtn);
        return bottomPanel;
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
    
    protected abstract void buildAndWriteFunction();
}
