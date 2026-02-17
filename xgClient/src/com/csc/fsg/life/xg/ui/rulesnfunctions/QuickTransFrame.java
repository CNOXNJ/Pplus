package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

import javax.swing.DefaultListSelectionModel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.dbtable.Expression;
import com.csc.fsg.life.xg.dbtable.Function;
import com.csc.fsg.life.xg.dbtable.Parameter;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.clientutils.Utils;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;

public class QuickTransFrame extends QuickFunctionFrame {

	private static final long serialVersionUID = -1224353099741574832L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	private Vector<String> translationsList;
	private String selectedValue;
	private JList tList;

	public QuickTransFrame(DNDFrame parentFrame, XGTreeNode node,
			boolean srcFunc) {
		super("Quick Translation", parentFrame, node, srcFunc);
		readFunctions();
		initComponents();
	}

	public void readFunctions() {
		List transList = new ArrayList();
		List<String> toSend = new ArrayList<String>();
		toSend.add("ALLVARIATIONS");
		toSend.add("");
		try {
			XGApplet applet = getParentFrame().getParentFrame();
			Object obj = HttpObjectComm.postObject(applet.getServerURL()
					+ "servlet/TranslationInfoServlet", toSend, false, applet.getWaitCursor());
			if (obj != null)
				transList = (List) obj;
		} catch (Exception e) {
			log.error("", e);
		}
		translationsList = new Vector<String>();
		for (Iterator it = transList.iterator(); it.hasNext();) {
			String s = (String) it.next();
			translationsList.add(s);
		}
		return;
	}

	private void initComponents() {
		if (getSourcePaths().size() == 0) {
			JOptionPane.showMessageDialog(this, "FAILED: Cannot identify source element.");
			return;
		}

		JPanel topPanel = getTopPanel();
		JPanel bottomPanel = getBottomPanel();

		JPanel transPanel = new JPanel(new BorderLayout());
		JScrollPane transScroll = new JScrollPane();
		tList = new JList();
		tList.setSelectionMode(DefaultListSelectionModel.SINGLE_SELECTION);
		tList.addMouseListener(new MouseListener() {

			public void mouseClicked(MouseEvent me) {
				if (me.getClickCount() == 2 || me.getClickCount() == 1) {
					JList list = (JList) me.getSource();
					selectedValue = (String) list.getSelectedValue();
				}
			}

			public void mouseEntered(MouseEvent me) {
			}

			public void mouseExited(MouseEvent me) {
			}

			public void mousePressed(MouseEvent me) {
			}

			public void mouseReleased(MouseEvent me) {
			}
		});
		tList.setFont(new Font("Dialog", Font.PLAIN, 12));
		tList.setModel(new XGListModel(translationsList));
		transScroll.setViewportView(tList);
		transPanel.add(transScroll, BorderLayout.CENTER);

		JPanel panel = new JPanel(new BorderLayout());
		panel.add(topPanel, BorderLayout.NORTH);
		panel.add(transPanel, BorderLayout.CENTER);
		panel.add(bottomPanel, BorderLayout.SOUTH);

		getContentPane().add(panel, java.awt.BorderLayout.CENTER);
		setSize(300, 385);
		Utils.centerComponent(this, getParentFrame().getParentFrame());

		setFrameIcon(getParentFrame().getParentFrame().getCscIcon());
		setVisible(true);
	}

	public void actionPerformed(ActionEvent ae) {
		//Object src = ae.getSource();
		if (ae.getActionCommand().equalsIgnoreCase("OK")) {
			buildAndWriteFunction();
		}

		this.dispose();
	}

	protected void buildAndWriteFunction() {
		Expression expr = buildExpression(selectedValue);
		if (expr == null)
			return;
		String exprXml = expr.toXML();
		if (log.isDebugEnabled())
			log.debug("Expression to XML: " + exprXml);

		List response = null;
		try {
			response = sendToServer(getFunction(expr, exprXml, getFunctionName()));
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "FAILED: Could not create function.");
		}

		String result = (String) response.get(0);
		Function func = (Function) response.get(1);
		if (result.equalsIgnoreCase("SUCCESS") && func != null) {
			try {
				updateNode(func);
			} catch (Exception e) {
				JOptionPane.showMessageDialog(this, "FAILED: Created Function but failed to create MapElement/MapElementSrcPath."
						+ e.getMessage());
				return;
			}
			JOptionPane.showMessageDialog(this, "SUCCESS!");
		} else {
			JOptionPane.showMessageDialog(this, "FAILED: Could not create the function.");
			return;
		}
	}

	private Expression buildExpression(String selectedValue) {
		if (selectedValue == null || selectedValue.trim().equals("")) {
			JOptionPane.showMessageDialog(this, "FAILED: No translation selected.");
			return null;
		}
		Expression e = new Expression(selectedValue);
		e.setTranslation();
		if (log.isDebugEnabled())
			log.debug("Selected Node Path: " + getSourcePath());
		e.addParam(new Parameter(true, getSourcePath()));
		return e;
	}
}
