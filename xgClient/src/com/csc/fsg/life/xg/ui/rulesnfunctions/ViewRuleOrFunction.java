package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.awt.BorderLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import javax.swing.text.html.HTMLEditorKit;
import javax.swing.tree.TreePath;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.MapElement;
import com.csc.fsg.life.xg.dbtable.MapElementSourcePath;
import com.csc.fsg.life.xg.dbtable.Rule;
import com.csc.fsg.life.xg.dbtable.RuleFunction;
import com.csc.fsg.life.xg.dbtable.XGMap;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.clientutils.RoundedButton;
import com.csc.fsg.life.xg.ui.clientutils.Utils;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.mapper.MapperHelper;
import com.csc.fsg.life.xg.ui.mapper.PopUpFrames;

/**
 * The Class ViewRuleOrFunction.
 */
public class ViewRuleOrFunction
	extends ExpressionFrame
	implements ActionListener
{

	private static final long serialVersionUID = 4800448614493112340L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	private RoundedButton doneBtn;
	private RoundedButton changeBtn;
	private RoundedButton deleteBtn;

	private XGTreeNode node;
	private DNDFrame parentFrame;

	private boolean rule;
	private boolean srcRule;
	private boolean srcFunction;

	private String ruleRFunctionLabel;

	/**
	 * Instantiates a new view rule or function.
	 *
	 * @param parentFrame the parent frame
	 * @param node the node
	 * @param rule the rule
	 * @param src the src
	 */
	public ViewRuleOrFunction(DNDFrame parentFrame,
			XGTreeNode node,
			boolean rule,
			boolean src)
	{

		super("Applied");

		this.node = node;
		this.parentFrame = parentFrame;
		this.rule = rule;
		if (rule)
			this.srcRule = src;
		else
			this.srcFunction = src;
		try {
			initComponents();
		} catch (Exception e) {
			log.error("", e);
		}
	}

	private void initComponents() throws Exception {

		// Create a scrolled text pane for expression.
		JScrollPane scroll = new JScrollPane();
		textPane = new JTextPane();
		textPane.setEditorKit(new HTMLEditorKit());
		textPane.setText(getExpression(node));
		textPane.setMargin(new Insets(5, 5, 5, 5));
		textPane.setEnabled(true);
		textPane.setEditable(false);
		scroll.setViewportView(textPane);

		// Create buttons.
		JPanel bottomPanel = new JPanel();
		doneBtn = new RoundedButton("OK");
		doneBtn.addActionListener(this);
		bottomPanel.add(doneBtn);

		changeBtn = new RoundedButton("New");
		changeBtn.addActionListener(this);
		bottomPanel.add(changeBtn);

		deleteBtn = new RoundedButton("Delete");
		deleteBtn.addActionListener(this);
		bottomPanel.add(deleteBtn);

		XGMap map = parentFrame.getMap();
		if (map.getLockStatus().equals(XGMap.RO_LOCK) || map.getLockStatus().equals(XGMap.RO_GLOBAL_LOCK))
		{
			changeBtn.setEnabled(false);
			deleteBtn.setEnabled(false);
		}

		// Set dialog title.
		if (ruleRFunctionLabel == null)
			ruleRFunctionLabel = "";
		if (rule)
			setTitle("Applied Rule  " + ruleRFunctionLabel);
		else
			setTitle("Applied Function " + ruleRFunctionLabel);

		JPanel pathPanel = buildPathPanel();

		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BorderLayout());
		mainPanel.add(scroll, BorderLayout.CENTER);
		mainPanel.add(pathPanel, BorderLayout.EAST);
		mainPanel.add(bottomPanel, BorderLayout.SOUTH);

		getContentPane().add(mainPanel, BorderLayout.CENTER);
		Utils.setRelativeSize(this, parentFrame, 4, 4);

		setVisible(true);
		setFrameIcon(parentFrame.getParentFrame().getCscIcon());
		requestFocus();
	}

	/* (non-Javadoc)
	 * @see java.awt.event.ActionListener#actionPerformed(java.awt.event.ActionEvent)
	 */
	public void actionPerformed(ActionEvent ae)
	{
		Object src = ae.getSource();

		// If this is a path change, it is handled in
		// the base class, update the expression for new path length
		if (handlePathChange(src))
		{
			textPane.setText(getExpression(node));
			return;
		}

		if (src.equals(changeBtn))
		{
			if (rule)
				PopUpFrames.popupRoolsFrame(parentFrame,
						node,
						null, // TODO: Pass old expression in:
						srcRule,
						ruleRFunctionLabel);
			else
				PopUpFrames.popupFunctionsFrame(parentFrame,
						node,
						null, // TODO: Pass old expression in:
						srcFunction);
		}
		else if (src.equals(deleteBtn))
		{
			if (rule)
			{
				MapperHelper helper = new MapperHelper(parentFrame);
				helper.deleteAppliedRule(node, srcRule);
			}
			else
			{
				MapperHelper helper = new MapperHelper(parentFrame);
				helper.deleteAppliedFunction(node, srcFunction);
			}
		}

		this.dispose();
	}

	private String getExpression(XGTreeNode node)
	{
		String expr = "";
		if (node != null)
			expr = getDocumentModel(node);
		else
			expr = getDocumentModel();
		return expr;
	}

	private String getDocumentModel()
	{
		XGMap map = parentFrame.getMap();
		Rule rule = map.getErrorRule();

		String doc = getExpressionString(rule, false);

		ruleRFunctionLabel = rule.getName();
		return doc;
	}

	private String getDocumentModel(XGTreeNode node)
	{
		XGMap map = parentFrame.getMap();

		String doc = null;
		if (!srcRule && !srcFunction)
			doc = getMapElementRule(node, map);
		else
			doc = getMapEleSrcPathRule(node, map);

		return doc;
	}

	private String getMapEleSrcPathRule(XGTreeNode node, XGMap map)
	{
		String doc = "";
		TreePath path = new TreePath(((XGTreeNode) node.getParent()).getPath());
		MapElement mapping = map.getMapElement(path.toString());

		if (mapping == null)
		{
			String pathStr = getTreePathAsString(path, Constants.TREE_PATH_DELIMTER);
			mapping = map.getMapElement(pathStr);
		}

		String searchPath = null;

		if (node.getOldParentPath() != null)
			searchPath = node.getOldParentPath().toString();
		else
			searchPath = node.toString(); // Constants

		MapElementSourcePath srcPath = mapping.getMapElementSrcPath(searchPath);

		if (srcPath != null)
		{
			RuleFunction rf = null;
			if (rule)
				rf = srcPath.getRule();
			else
				rf = srcPath.getFunction();

			doc = getExpressionString(rf, false);
			ruleRFunctionLabel = rf.getName();
		}
		return doc;
	}

	private String getMapElementRule(XGTreeNode node, XGMap map)
	{
		TreePath path = new TreePath(node.getPath());
		MapElement mapping = map.getMapElement(path.toString());

		if (mapping == null)
		{
			String pathStr = getTreePathAsString(path, Constants.TREE_PATH_DELIMTER);
			mapping = map.getMapElement(pathStr);
		}

		RuleFunction rf = null;
		if (rule)
			rf = mapping.getRule();
		else
			rf = mapping.getFunction();

		String doc = getExpressionString(rf, false);
		ruleRFunctionLabel = rf.getName();

		return doc;
	}

	/**
	 * Gets the tree path as string.
	 *
	 * @param treePath the tree path
	 * @param delimiter the delimiter
	 *
	 * @return the tree path as string
	 */
	public static String getTreePathAsString(
			TreePath treePath,
			String delimiter) {
		if (treePath == null)
			return null;
		StringBuffer pathStr = new StringBuffer();
		XGTreeNode treeNode = (XGTreeNode) treePath.getLastPathComponent();
		pathStr.append(treeNode.getCompletePath(delimiter));

		return pathStr.toString();
	}
}
