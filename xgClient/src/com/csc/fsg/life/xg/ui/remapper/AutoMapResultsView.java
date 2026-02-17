package com.csc.fsg.life.xg.ui.remapper;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import javax.swing.JCheckBox;
import javax.swing.JInternalFrame;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.border.TitledBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.ui.clientutils.RoundedButton;
import com.csc.fsg.life.xg.ui.clientutils.Utils;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.rulesnfunctions.ExpressionFrame;

public class AutoMapResultsView extends JInternalFrame implements
        ActionListener {

	private static final long serialVersionUID = -7237452360486031132L;

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	private DNDFrame parentFrame;

    private JScrollPane scrollPane;
    private JTable msgTable;

    private RoundedButton okBtn;
    private JTextField filterField;
    private JCheckBox matchCaseCheck;

    private Object[] sourcePathsArray;
    private JList allPathsList;

	private Vector<Vector<String>> rows = new Vector<Vector<String>>();
	private Map<String,XGTreeNode> nodeMap = new HashMap<String, XGTreeNode>();


    public AutoMapResultsView(DNDFrame parentFrame, List<XGTreeNode> failedNodes) {
        super("Auto Re-Map found multiple matches for the below listed path(s)");
        this.parentFrame = parentFrame;

		Vector<String> columns = new Vector<String>();
		columns.add("Path");

		Iterator<XGTreeNode> fnIter = failedNodes.iterator();
		Vector<String> cModel = new Vector<String>();
		while (fnIter.hasNext()) {
			XGTreeNode cNode = fnIter.next();
			String key = RemapHelper.getFullPathWithOccurs(cNode);
			cModel.add(key);
			nodeMap.put(key, cNode);
		}
		sourcePathsArray = cModel.toArray();
		initComponents();
    }

    private void initComponents() {
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT);
        scrollPane = new JScrollPane();

        scrollPane.setBorder(ExpressionFrame.getBorder("Closest Match(es)", TitledBorder.CENTER));

        JPanel bottomPanel = new JPanel();
        okBtn = new RoundedButton("Close");
        okBtn.addActionListener(this);
        bottomPanel.add(okBtn);

        filterField = new JTextField(15);
        filterField.addKeyListener(new KeyAdapter() {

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
        rightTopPanel.setBorder(ExpressionFrame.getBorder("Filter criteria",
                TitledBorder.LEADING));

        allPathsList = new JList(sourcePathsArray);
        allPathsList
                .setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        allPathsList
                .addListSelectionListener(new ListSelectionListener() {

                    public void valueChanged(ListSelectionEvent e) {
                        if (e.getValueIsAdjusting())
                            return;
                        SwingUtilities.invokeLater(new Runnable() {
                            public void run() {
                                showTable();
                            }
                        });
                    }
                });
        JScrollPane jsp = new JScrollPane(allPathsList);
        jsp.setBorder(ExpressionFrame.getBorder("Source path(s)", TitledBorder.LEADING));
        allPathsList.setListData(sourcePathsArray);
        allPathsList.setVisibleRowCount(6);

        JPanel rightPanel = new JPanel(new BorderLayout());

        //		rightPanel.add(rightTopPanel,BorderLayout.NORTH);
        rightPanel.add(scrollPane, BorderLayout.CENTER);
//        rightPanel.add(buildPathPanel(), BorderLayout.EAST);
        rightPanel.add(bottomPanel, BorderLayout.SOUTH);

        JPanel leftPanel = new JPanel(new BorderLayout());

        leftPanel.add(rightTopPanel, BorderLayout.NORTH);
        leftPanel.add(jsp, BorderLayout.CENTER);

        splitPane.setTopComponent(leftPanel);
        splitPane.setBottomComponent(rightPanel);
        getContentPane().add(splitPane, java.awt.BorderLayout.CENTER);

        int width = parentFrame.getWidth() - 125;
        int height = parentFrame.getHeight() - 125;
        setSize(width, height);
        Utils.centerComponent(this, parentFrame);
        setVisible(true);
        splitPane.setDividerLocation((getSize().height / 2)
                + (int) Math.round(getLocation().getY()) / 2);
        requestFocus();
        setFrameIcon(parentFrame.getParentFrame().getCscIcon());
        setClosable(true);
        setResizable(true);
    }

    public void actionPerformed(ActionEvent ae) {
//        Object src = ae.getSource();
        this.dispose();
    }

    private void filter() {
        String filterText = filterField.getText();
        boolean matchCase = matchCaseCheck.isSelected();

        int defSize = sourcePathsArray.length;
        Object[] names = sourcePathsArray;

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

        allPathsList.setListData(filtered);
    }

    private void showTable() {
        try {
            if (allPathsList.getSelectedValue() == null) {
            	scrollPane.remove(msgTable);
            	return;
            }
            String item = allPathsList.getSelectedValue().toString()
                    .trim();
            if (item.length() == 0)
                return;

			XGTreeNode selNode = nodeMap.get(item);
			List<XGTreeNode> possibleMatches = selNode.getPossibleMatches();

			rows.clear();
			msgTable = null;
			if( possibleMatches != null && !possibleMatches.isEmpty() ){
				for (int i = 0; i < possibleMatches.size(); i++) {
					Vector<String> row = new Vector<String>();
					row.add(RemapHelper.getFullPathWithOccurs(possibleMatches.get(i)));
					rows.add(row);
				}
			}
			else {
				Vector<String> row = new Vector<String>();
				row.add("NO MATCH");
				rows.add(row);
			}

			Vector<String> columns = new Vector<String>();
			columns.add("Path");
			msgTable = new JTable(rows,columns);
			scrollPane.setViewportView(msgTable);
        } catch (Exception e) {
        	log.error("", e);
        }
    }
}
