package com.csc.fsg.life.xg.ui.rulesnfunctions;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Collections;
import java.util.List;
import java.util.Vector;

import javax.swing.JCheckBox;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.border.TitledBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.text.html.HTMLEditorKit;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.BaseTableObject;
import com.csc.fsg.life.xg.ui.clientutils.RoundedButton;
import com.csc.fsg.life.xg.ui.clientutils.Utils;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;

public class ViewAllExpressions extends ExpressionFrame implements
        ActionListener {

	private static final long serialVersionUID = -5549280614834687560L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	private DNDFrame parentFrame;
    private boolean isRule;
    private boolean isTransformation;

    private JList allExpressionsList;
    private JTextPane textPane;
    private RoundedButton okBtn;
    private JTextField filterField;
    private JCheckBox matchCaseCheck;

    private Object[] expressionNamesArray;

    public ViewAllExpressions(DNDFrame parentFrame, boolean isRule, boolean isTransformation) {
        super("View existing " + (isTransformation ? "Transformation" : (isRule? "Rule" : "Function")) + " expression");
        this.parentFrame = parentFrame;
        this.isRule = isRule;
        this.isTransformation = isTransformation;
        long startTime = System.currentTimeMillis();

        try {
            List tList = (List) NewViewRuleFrame.getModel(isRule, isTransformation, parentFrame,
                    true, "");

            tList.add("");
            Collections.sort(tList);
            long endTime = System.currentTimeMillis();
            log.info("load time: " + ((endTime - startTime) / 1000.0));

            expressionNamesArray = tList.toArray();
            initComponents();
        } catch (Exception e) {
        	log.error("", e);
            JOptionPane.showMessageDialog(parentFrame, e.getMessage());
        }
    }


	private void initComponents() {
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        textPane = new JTextPane();
        textPane.setEditorKit(new HTMLEditorKit());
        JScrollPane scroll = new JScrollPane(textPane);

        scroll.setBorder(getBorder("Expression", TitledBorder.CENTER));

        JPanel bottomPanel = new JPanel();
        okBtn = new RoundedButton("Close");
        okBtn.addActionListener(this);
        bottomPanel.add(okBtn);

        filterField = new JTextField(15);
        filterField.addKeyListener(new KeyAdapter() {

            @Override
			public void keyReleased(KeyEvent e) {
                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        filter();
                    }
                });
            }
        });

        matchCaseCheck = new JCheckBox("Match Case");
        matchCaseCheck.addItemListener(new ItemListener() {

            public void itemStateChanged(ItemEvent e) {
                if (filterField.getText() != null
                        && filterField.getText().trim().length() != 0) {
                    SwingUtilities.invokeLater(new Runnable() {
                        public void run() {
                            filter();
                        }
                    });
                }
            }
        });

        JPanel rightTopPanel = new JPanel(new BorderLayout());
        rightTopPanel.add(filterField, BorderLayout.CENTER);
        rightTopPanel.add(matchCaseCheck, BorderLayout.EAST);
        rightTopPanel.setBorder(getBorder("Filter criteria",
                TitledBorder.LEADING));

        allExpressionsList = new JList(expressionNamesArray);
        allExpressionsList
                .setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        allExpressionsList
                .addListSelectionListener(new ListSelectionListener() {

                    public void valueChanged(ListSelectionEvent e) {
                        if (e.getValueIsAdjusting())
                            return;
                        SwingUtilities.invokeLater(new Runnable() {
                            public void run() {
                                showExpression();
                            }
                        });
                    }
                });
        JScrollPane jsp = new JScrollPane(allExpressionsList);
        jsp.setBorder(getBorder( (isTransformation ? "Transformation" : (isRule ? "Rule" : "Function")) +" names", TitledBorder.LEADING));

        allExpressionsList.setListData(expressionNamesArray);
        allExpressionsList.setVisibleRowCount(6);

        JPanel rightPanel = new JPanel(new BorderLayout());

        //		rightPanel.add(rightTopPanel,BorderLayout.NORTH);
        rightPanel.add(scroll, BorderLayout.CENTER);
        rightPanel.add(buildPathPanel(), BorderLayout.EAST);
        rightPanel.add(bottomPanel, BorderLayout.SOUTH);

        JPanel leftPanel = new JPanel(new BorderLayout());

        leftPanel.add(rightTopPanel, BorderLayout.NORTH);
        leftPanel.add(jsp, BorderLayout.CENTER);

        splitPane.setTopComponent(leftPanel);
        splitPane.setBottomComponent(rightPanel);
        getContentPane().add(splitPane, java.awt.BorderLayout.CENTER);

        Utils.setRelativeSize(this, parentFrame, 4, 4);

        setVisible(true);
        splitPane.setDividerLocation((getSize().height / 2)
                + (int) Math.round(getLocation().getY()) / 2);
        requestFocus();
        setFrameIcon(parentFrame.getParentFrame().getCscIcon());
    }

    public void actionPerformed(ActionEvent ae) {
        Object src = ae.getSource();

        // If this is a path change, it is handled in
        // the base class, update the expression for new path length
        if (handlePathChange(src)) {
            textPane.setText("");
            showExpression();
            return;
        }

        this.dispose();
    }

    private void filter() {
        String filterText = filterField.getText();
        boolean matchCase = matchCaseCheck.isSelected();

        int defSize = expressionNamesArray.length;
        Object[] names = expressionNamesArray;

        Vector<String> filtered = new Vector<String>();
        boolean wildCard = false;
        if (filterText.startsWith("*")) {
            filterText = filterText.substring(1);
            wildCard = true;
        }

        String rhs = matchCase ? filterText : filterText.toUpperCase();

        for (int i = 0; i < defSize; i++) {
            String currentElem = (String) names[i];

            String lhs = matchCase ? currentElem : currentElem.toUpperCase();

            if (wildCard) {
                if (lhs.indexOf(rhs) != -1)
                    filtered.add(currentElem);
            } else if (lhs.startsWith(rhs))
                filtered.add(currentElem);
        }

        allExpressionsList.setListData(filtered);
    }

    private void showExpression() {
        try {
            if (allExpressionsList.getSelectedValue() == null) {
                textPane.setText("");
                return;
            }
            String item = allExpressionsList.getSelectedValue().toString()
                    .trim();
            if (item.length() == 0)
                return;

            // Get the specified rule or fucntion.
            BaseTableObject baseTableObject = (BaseTableObject) NewViewRuleFrame.getModel(isRule, isTransformation,
                    parentFrame, false, item);

           	String doc = getExpressionString(baseTableObject, isTransformation);
            textPane.setText(doc);
        } catch (Exception e) {
        	log.error("", e);
        }
    }
}
