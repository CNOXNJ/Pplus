/*
 * Technical Enhancement #T0107 (Re-Mapper)
 * Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import javax.swing.DefaultListSelectionModel;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextField;
import javax.swing.border.EtchedBorder;
import javax.swing.text.BadLocationException;
import javax.swing.tree.TreeNode;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.dbutils.UniqueNumberGenerator;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.dbtable.Expression;
import com.csc.fsg.life.xg.dbtable.Function;
import com.csc.fsg.life.xg.dbtable.Rule;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.clientutils.JTextFieldFilter;
import com.csc.fsg.life.xg.ui.functiontree.ParamNode;
import com.csc.fsg.life.xg.ui.functiontree.ParamTreeModel;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.textcomponent.XGStyledDocument;
import com.csc.fsg.life.xg.ui.textcomponent.XGTextComponent;
import com.csc.fsg.life.xg.utils.Converter;

public class FunctionPanel
	extends RulesNFunctions
{
	private static final long serialVersionUID = -3602773106075322999L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private FunctionFrame functionFrame = null;
	private DNDFrame dndFrame = null;
    private XGRuleTree tree;

	private JScrollPane treeScroll;
	//private JScrollPane listScroll;	
	private JSplitPane split1;
	private JTextField funcNameField;
	
	private List<TreeNode> childNodes;
	//private JList list;	
	//private int paramCount = 0;
	//private JScrollPane spane;

	private XGStyledDocument xsdOld;
	
	public FunctionPanel(FunctionFrame parentFrame,
						 List<TreeNode> childNodes,
						 XGStyledDocument xsdOld)
	{
		super(parentFrame.getParentFrame().getParentFrame(),"FunctionPanel");
		
		this.dndFrame = parentFrame.getParentFrame();
		this.functionFrame = parentFrame;
		this.childNodes = childNodes;
		this.xsdOld = xsdOld;	
		initComponents();

	}

	private void initComponents()
	{
		JPanel leftPanel = new JPanel();
		JPanel funcNamePanel = new JPanel();		

		leftPanel.setLayout(new BorderLayout());
		funcNamePanel.setLayout(new BorderLayout());
		funcNamePanel.setBorder(new EtchedBorder(EtchedBorder.RAISED));

		split1 = new JSplitPane();
		split1.setDividerSize(5);
		
		JList list = new JList(childNodes.toArray());
		list.setFont(new Font("Dialog", Font.PLAIN, 12));
		list.setSelectionMode(DefaultListSelectionModel.SINGLE_SELECTION);
		list.addMouseListener(new MouseAdapter(){
			public void mouseClicked(MouseEvent me) {
				if (me.getClickCount() == 2) {
					JList list = (JList) me.getSource();
					XGTreeNode node = (XGTreeNode) list.getSelectedValue();
					try {
						updateTextPane(node.toString(), node, "NODE");
					} catch (Exception e) {
					}
				}
			}
		});
		
		JScrollPane listScroll = new JScrollPane(list);
		JPanel listPanel = new JPanel(new BorderLayout());
		listPanel.add( listScroll,BorderLayout.CENTER );

		treeScroll = new JScrollPane();
		tree = new XGRuleTree(dndFrame.getSourceTree().getModel(),this,dndFrame);
		treeScroll.setViewportView( tree );
		expandPath( tree,childNodes);
		setLayout(new BorderLayout());
		JPanel treePanel = new JPanel(new BorderLayout());
		treePanel.add( treeScroll,BorderLayout.CENTER );

		leftPanel.add(funcNamePanel, BorderLayout.NORTH);

		JLabel lbl = new JLabel("Function Name");
		lbl.setFont(new Font("Times New Roman", Font.BOLD, 12));
		lbl.setForeground(Color.darkGray);
		funcNamePanel.add(lbl, java.awt.BorderLayout.WEST);

		funcNameField = new JTextField();
		funcNameField.setToolTipText("Naming a function is optional");
		JTextFieldFilter filter =
			new JTextFieldFilter(JTextFieldFilter.ALPHA_NUMERIC + "_");
		filter.setMaximunLength(25);
		funcNameField.setDocument(filter);
		funcNamePanel.add(funcNameField, java.awt.BorderLayout.CENTER);
		
		split1.setLeftComponent(leftPanel);
		split1.setDividerLocation(250);

		rightpane = new TextNFuncPanel(this, "FUNCTIONS", xsdOld);
		FunctionNOpPanel funcOpPanel = new FunctionNOpPanel(rightpane,"FUNCTIONS");
		
		JPanel transformationsPanel = funcOpPanel.getTransformationPanel();
		JPanel translationsPanel = funcOpPanel.getTranslationPanel();		
		
		JPanel cards = createCardsPanel(listPanel,treePanel,transformationsPanel,translationsPanel);
		leftPanel.add(cards, BorderLayout.CENTER);
		
		split1.setRightComponent(rightpane);
		rightpane.setSplitLocation();
		rightpane.updateUI();
		add(split1, BorderLayout.CENTER);

		funcNameField.requestFocus();		
	}

    public XGRuleTree getTree() {
        return tree;
    }

	public FunctionFrame getParentFrame() {
		return functionFrame;
	}

	public Vector<TreeNode> getDroppedNodes() {
		Vector<TreeNode> v = new Vector<TreeNode>();
		v.addAll(childNodes);
		return v;

	}

	public void setParamModel(ParamTreeModel model)
	{
		ParamNode root = (ParamNode) model.getRoot();
		updateTextPaneWithFunction(root, true);
	}

	private void updateTextPaneWithFunction(
		ParamNode root,
		boolean firstTime) {

		XGTextComponent tc = rightpane.getTextPanel();
		String trans = "TRANSFORMATION";
		if (!root.isTransformation())
			trans = "TRANSLATION";

		if (firstTime)
			tc.insertFunction(trans, root.toString());
		else
			tc.insertFunctionInFunction(trans, root.toString());

		if (firstTime)
			tc.insertSimpleText("BEGINFUNCTION", "( ");
		else
			tc.insertSimpleText("BEGININNERFUNCTION", "( ");

		int count = root.getChildCount();

		for (int i = 0; i < count; i++) {

			ParamNode paramNode = (ParamNode) root.getChildAt(i);

			ParamNode childNode = null;

			int cCount = paramNode.getChildCount();
			if (cCount != 0) {
				if (cCount > 1) {
					for (int k = 0; k < paramNode.getChildCount(); k++) {

						ParamNode cNode = (ParamNode) paramNode.getChildAt(k);
						if (cNode.isSelected()) {
							childNode = cNode;
							childNode.setType("VALUE");
						}
					}

				} else {
					childNode = (ParamNode) paramNode.getChildAt(0);
				}
			} else {
				childNode = new ParamNode(root.getDefaultValue());
				childNode.setType("VALUE");
			}

			if (childNode.getType().equals("NODE"))
				tc.insertNodeInFunction(childNode);

			else if (childNode.getType().equals("FUNCTION"))
				updateTextPaneWithFunction(childNode, false);

			else if (childNode.getType().equals("VALUE"))
				tc.insertSimpleText("VALUEINFUNCTION", childNode.toString());

			if (i != count - 1)
				tc.insertSimpleText("COMMAINFUNCTION", ", ");

		}
		if (firstTime)
			tc.insertSimpleText("ENDFUNCTION", " ) ");
		else
			tc.insertSimpleText("ENDINNERFUNCTION", " ) ");
	}

	public void done()
	{
		String fName = funcNameField.getText().trim();
		if( fName.length() > 0 ) {
			if (Character.isDigit(fName.charAt(0)) ) 
			{
				JOptionPane.showMessageDialog(
					this,"FunctionName should start with an alpha character");
				return;
			}
			
			List listOfAllRulesnFuncs = rightpane.getListOfAllRulesnFuncs();
			for (int i = 0; i < listOfAllRulesnFuncs.size(); i++) {
				String ruleRFunc = (String) listOfAllRulesnFuncs.get(i);

				if (ruleRFunc.equalsIgnoreCase(fName)) {
					
					JOptionPane.showMessageDialog(this, "Function name already exists!");
					return;			
				}
			}
		}
				
		// Check to ensure an expression was entered.
		String text = rightpane.getTextPanel().getTextPane().getText();
		if (text.trim().equals("")) {
			JOptionPane.showMessageDialog(this, "No Expression!");
			return;
		}

		Expression expression = null;
		try
		{
			ExpressionBuilder builder = new ExpressionBuilder(rightpane);
			expression = builder.buildExpression();
		}
		catch (BadLocationException ex)
		{
			JOptionPane.showMessageDialog(this, "Exception While Saving " + ex);
			return;
		}

		// Get the expression as XML.
		String expr_xml = expression.toXML();
		if (log.isDebugEnabled()){
			log.debug(expr_xml);
		}

		// Send the expression to the server.
		ArrayList response = null;
		try
		{
			response = sendToServer(getFunction(expression, expr_xml));
		}
		catch (Exception e)
		{
			JOptionPane.showMessageDialog(functionFrame,
										  "Erro::Could not create Rule object"+ e.getMessage());
			return;
		}

		// Evaluate the response.
		String result = (String) response.get(0);
		Function fun = (Function) response.get(1);
		if (result.equalsIgnoreCase("SUCCESS") && fun != null)
		{
			try
			{
				if (!functionFrame.isSrcFunc())
					RuleFunctionUtil.
						createMapElement(dndFrame.getMap(),
										 functionFrame.getDroppedNode(),
										 fun,
										 false);
				else
					RuleFunctionUtil.
						createMapElementSourcePath(dndFrame.getMap(),
												   functionFrame.getDroppedNode(),
												   fun,
												   false);
					
				XGTreeModel model =
					(XGTreeModel)dndFrame.getTargetTree().getModel();
				
				model.nodeChanged(functionFrame.getDroppedNode());
			}
			catch (Exception e)
			{
				JOptionPane.
					showMessageDialog(this,
									  "Created Function but failed to create MapElement/MapElementSrcPath" +
									  e.getMessage());
				return;
			}
			
			JOptionPane.showMessageDialog(this, "Function created successfully");
		}
		else
		{
			JOptionPane.showMessageDialog(this, "Failed to create the function");
			return;
		}

		// Shutdown the dialog.
		exit();
	}

	public String getDroppedNodePath() {
		String complPath =
			functionFrame.getDroppedNode().getCompletePath(
				Constants.TREE_PATH_DELIMTER);
		return Converter.removeString(complPath, "Destination/");
	}

	private ArrayList sendToServer(Function function) throws Exception {
		
		ArrayList request = new ArrayList();
		request.add("SAVENDYNAMICCLASS");
		request.add(function);
		request.add("FUNCTION");
		XGApplet applet = dndFrame.getParentFrame();
		ArrayList response =
			(ArrayList) HttpObjectComm.postObject(
				applet.getServerURL() + "servlet/RulesBaseServlet",
				request,
				false,
				applet.getWaitCursor());
		return response;
	}

	public void setSplitLocations() {
		rightpane.setSplitLocation();
		rightpane.updateUI();
		split1.setDividerLocation(0.25);
	}

	public void exit() {
		functionFrame.dispose();
	}

	public Function getFunction(Expression expression, String s)
		throws Exception
	{
		String functionName = null;
		
		if( funcNameField.getText() != null && (funcNameField.getText().trim().length() != 0))
			functionName = funcNameField.getText().trim();
		else {
			functionName = expression.getFuncName();
			functionName = UniqueNumberGenerator.getUniqueNumber(functionName);
		}		
		Function func = new Function();
		func.setHandlerClassName(functionName);
		func.setName(functionName);
		func.setType(Function.FUNCTION);
		func.setIsComplex(false);
		func.setRuleLevel(Rule.MAP_ELEM_RULE);
		func.setExpression(s);
		return func;
	}

	public String getType() {
		return "FUNCTION";
	}	
}
