/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.*;

abstract public class ExpressionFrame extends JInternalFrame implements
		ActionListener {

	private static final long serialVersionUID = -2851720809708812862L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	protected JTextPane textPane;

	private JRadioButton oneBtn;
	private JRadioButton twoBtn;
	private JRadioButton threeBtn;
	private JRadioButton allBtn;

	public ExpressionFrame(String title)
	{
		super(title, true, true, true, true);
	}

	protected JPanel buildPathPanel()
	{
		JPanel radioPanel = new JPanel();
		radioPanel.setLayout(new BoxLayout(radioPanel, BoxLayout.Y_AXIS));
		Border b = new LineBorder(Color.black);
		b = new TitledBorder(b, "Path Size");
		radioPanel.setBorder(b);
		ButtonGroup group = new ButtonGroup();

		oneBtn = new JRadioButton("One");
		oneBtn.setSelected((pathLength == 1));
		oneBtn.addActionListener(this);
		group.add(oneBtn);
		radioPanel.add(oneBtn);

		twoBtn = new JRadioButton("Two");
		twoBtn.setSelected((pathLength == 2));
		twoBtn.addActionListener(this);
		group.add(twoBtn);
		radioPanel.add(twoBtn);

		threeBtn = new JRadioButton("Three");
		threeBtn.setSelected((pathLength == 3));
		threeBtn.addActionListener(this);
		group.add(threeBtn);
		radioPanel.add(threeBtn);

		allBtn = new JRadioButton("All");
		allBtn.addActionListener(this);
		allBtn.setSelected((pathLength == ExpressionFormatter.FULL_PATH));
		group.add(allBtn);
		radioPanel.add(allBtn);

		return radioPanel;
	}

	/**
	 * @param src The source button pressed.
	 * @return true, if this event was a path change, false otherwise.
	 */
	protected boolean handlePathChange(Object src)
	{
		if (src.equals(oneBtn)) {
			pathLength = 1;
		} else if (src.equals(twoBtn)) {
			pathLength = 2;
		} else if (src.equals(threeBtn)) {
			pathLength = 3;
		} else if (src.equals(allBtn)) {
			pathLength = ExpressionFormatter.FULL_PATH;
		} else {
			return false;
		}

		return true;
	}

	private static int pathLength = 1;

	protected String getExpressionString(BaseTableObject baseTableObject,
			boolean isTrf) {
		
		String html = "";
		String xml ="";
		try {
		
			if (isTrf) {
				
				Primitive primitive = (Primitive) baseTableObject;
				if (!primitive.isComplex()){
					html = "<html><b>Base Transformation does not have an expression</b><pre><pre></html>";
					return html;
				}
				xml = primitive.getExpressionClass();
			} else {
				
				RuleFunction ruleFunction = (RuleFunction) baseTableObject;
				xml = ruleFunction.getExpression();
			}

			if (xml==null ||xml.equalsIgnoreCase("not used"))
				throw new Exception("No Expression Available");

			Expression e = Expression.parse(xml);
			ExpressionFormatter ef = new ExpressionFormatter();
			ef.setPathLength(pathLength);
			ef.setFormat(ExpressionFormatter.HTML);
			html = ef.toString(e);
		} catch (Throwable t) {
			log.error("", t);
			html = "<html><b>Invalid Expression XML:</b> " + t.getMessage()
						+ "<pre>" + xml + "<pre></html>";
		}
		return html;
	}

	public static Border getBorder(String title, int titleJustification) {
		Font titleFont = new Font("verdana", Font.BOLD, 12);
		Border etched = BorderFactory.createLineBorder(Color.black);
		return BorderFactory.createTitledBorder(etched, title, titleJustification, TitledBorder.DEFAULT_POSITION, titleFont, Color.black);
	}
}
