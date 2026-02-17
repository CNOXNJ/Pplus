package com.csc.fsg.life.xg.ui.remapper;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Vector;

import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.common.Images;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.tablemodels.ManagerRow;
import com.csc.fsg.life.xg.ui.actions.ActionReMapsManager;
import com.csc.fsg.life.xg.ui.clientutils.RoundedButton;
import com.csc.fsg.life.xg.ui.manage.ManagerModel;
import com.csc.fsg.life.xg.ui.manage.RowHeaderRenderer;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.remapper.ReMapsDisplayHelper.ReMapsTable;

/**
 * The Class ReMapsManagerFrame.
 */
public class ReMapsManagerFrame extends JPanel {

	private static final long serialVersionUID = 3611951813983504941L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private ReMapsTable reMapsTable;
    private DNDFrame dndFrame;
    private ReMapsDisplayHelper displayHelper;

    private JTextField filterField;
    private ManagerModel origMapsTableModel;

    RoundedButton refreshBtn;
    RoundedButton openButton;

    /**
     * This is the xxx default constructor.
     * 
     * @param dndFrame
     *            the dnd frame
     */
    public ReMapsManagerFrame(DNDFrame dndFrame) {

        this.dndFrame = dndFrame;
        initComponents();
    }

    /**
     * Inits the components.
     */
    private void initComponents() {

        try {

            JScrollPane tableScroll = getTableScroll();
            setLayout(new BorderLayout());
            add(tableScroll, BorderLayout.CENTER);

            add(getButtonsPanel(), BorderLayout.SOUTH);
        } catch (Exception e) {
        	log.error("", e);
            JOptionPane.showMessageDialog(dndFrame, e.getMessage());
        }
    }

    /**
     * Gets the buttons.
     * 
     * @return the buttons
     */
    private JPanel getButtonsPanel() {

        JPanel bottomPanel = new JPanel(new BorderLayout());

        Images images = Images.getInstance();
//        refreshBtn = new RoundedButton("Refresh");
//        refreshBtn.setAction(new ActionReMapsManager(ActionReMapsManager.REFRESH, this));
//        refreshBtn.setActionCommand(ActionReMapsManager.REFRESH);
//        refreshBtn.setIcon(images.refreshIcon);
//        refreshBtn.setEnabled(true);

        RoundedButton exitButton = new RoundedButton("Back to Mapper");
        exitButton.addActionListener(new ActionListener(){
        	public void actionPerformed(ActionEvent ae){
        		dndFrame.closeMap();
        	}
        });
        exitButton.setIcon(images.exitIcon);

        openButton = new RoundedButton(ActionReMapsManager.OPEN);
        openButton.setAction(new ActionReMapsManager(ActionReMapsManager.OPEN, this));
        openButton.setActionCommand(ActionReMapsManager.OPEN);
        openButton.setIcon(images.treeOpenFolder);

        FlowLayout fl = new FlowLayout();
        fl.setAlignment(FlowLayout.TRAILING);
        JPanel buttonPanel = new JPanel(fl);

//        buttonPanel.add(refreshBtn);
        buttonPanel.add(openButton);
        buttonPanel.add(exitButton);
        bottomPanel.add(buttonPanel, BorderLayout.EAST);

        FlowLayout fl2 = new FlowLayout();
        fl.setAlignment(FlowLayout.LEADING);
        JPanel filterPanel = new JPanel(fl2);

        filterField = new JTextField("Filter",20);
        filterField.requestFocus();
        filterField.addMouseListener(new MouseAdapter(){

            public void processEvent(MouseEvent e){
                filterField.setText("");
            }
            public void mouseClicked(MouseEvent e) {
                processEvent(e);
            }

            public void mousePressed(MouseEvent e) {
                processEvent(e);
            }

            public void mouseReleased(MouseEvent e) {
                processEvent(e);
            }});
        filterField.addKeyListener(new KeyAdapter() {

            public void keyReleased(KeyEvent e) {
                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        filter();
                    }
                });
            }
        });
        filterPanel.add(filterField);
        bottomPanel.add(filterPanel, BorderLayout.WEST);
        return bottomPanel;
    }

    private void filter() {
        String filterText = filterField.getText();

        int defSize = origMapsTableModel.getRowCount();

        Vector<ManagerRow> filtered = new Vector<ManagerRow>();
        TableColumnModel columnModel = reMapsTable.getColumnModel();
		if (filterText.trim().length() == 0 && defSize != 0) {
            reMapsTable.setModel(origMapsTableModel);
            if( columnModel.getColumnCount() == 6 ){
	            TableColumn keyCol = columnModel.getColumn(5);
	            columnModel.removeColumn(keyCol);
            }
            reMapsTable.setDimensions();
            return;
        }

        String rhs = filterText.toUpperCase();
        for (int i = 0; i < defSize; i++) {
            String currentElem = (String) origMapsTableModel.getValueAt(i, ReMapsDisplayHelper.SOURCE_COLUMN);

            String lhs = currentElem.toUpperCase();

            if (lhs.indexOf(rhs) != -1) {
                ManagerRow row = origMapsTableModel.getRow(i);
                filtered.add(row);
            }
        }
        ManagerModel filteredMapsModel = new ManagerModel(filtered,origMapsTableModel.getColumnNames());
        reMapsTable.setModel(filteredMapsModel);

        TableColumn keyCol = columnModel.getColumn(5);
        columnModel.removeColumn(keyCol);
        
        reMapsTable.setDimensions();
    }

    /**
     * This method initializes jScrollPane.
     * 
     * @return javax.swing.JScrollPane
     */
    private JScrollPane getTableScroll() {

        JScrollPane tableScroll = new JScrollPane();
        tableScroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        tableScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        displayHelper = new ReMapsDisplayHelper(this);
        reMapsTable = displayHelper.getReMapsTable();
        
        TableColumnModel columnModel = reMapsTable.getColumnModel();
        if( columnModel.getColumnCount() != 0 ){
        	TableColumn keyCol = columnModel.getColumn(5);
        	columnModel.removeColumn(keyCol);
        }
        
        origMapsTableModel = (ManagerModel) reMapsTable.getModel();

        Object[] rowIndexes = new Object[origMapsTableModel.getRowCount()];
        for (int i = 0; i < rowIndexes.length; i++) {
            rowIndexes[i] = String.valueOf(i + 1);
        }
        JList rowHeader = new JList(rowIndexes);
        rowHeader.setFixedCellWidth(35);

        rowHeader.setFixedCellHeight(reMapsTable.getRowHeight());
        rowHeader.setCellRenderer(new RowHeaderRenderer(reMapsTable));

        tableScroll.setRowHeaderView(rowHeader);
        tableScroll.setViewportView(reMapsTable);
        tableScroll.getViewport().setBackground(Color.WHITE);
        return tableScroll;
    }

    /**
     * Gets the xg table.
     * 
     * @return the mapsTable
     */
    public ReMapsTable getReMapsTable() {

        return reMapsTable;
    }

    /**
     * Gets the dnd frame.
     * 
     * @return the dndFrame
     */
    public DNDFrame getDndFrame() {

        return dndFrame;
    }

    public ReMapsDisplayHelper getDisplayHelper() {
        return displayHelper;
    }
}
