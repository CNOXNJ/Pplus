/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.manage;

import java.awt.*;
import java.awt.event.*;
import java.util.*;

import javax.swing.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.common.*;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.tablemodels.*;
import com.csc.fsg.life.xg.ui.*;
import com.csc.fsg.life.xg.ui.actions.*;
import com.csc.fsg.life.xg.ui.clientutils.*;
import com.csc.fsg.life.xg.ui.manage.MapsDisplayHelper.*;
import com.csc.fsg.life.xg.ui.mapper.*;

/**
 * The Class MapsManagerFrame.
 */
public class MapsManagerFrame extends JPanel {

	private static final long serialVersionUID = 427850460883621096L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private MapsTable mapsTable;
    private XGApplet applet;
    private DNDFrame dndFrame;
    private MapsDisplayHelper displayHelper;

    private JTextField filterField;
    private JCheckBox selection;
    private MapsTableModel origMapsTableModel;
    private boolean debugKeys = false;


    RoundedButton unlockBtn;
    RoundedButton delButton;
    RoundedButton openButton;

    /**
     * This is the xxx default constructor.
     * 
     * @param dndFrame
     *            the dnd frame
     */
    public MapsManagerFrame(DNDFrame dndFrame) {

        this.dndFrame = dndFrame;
        applet = dndFrame.getParentFrame();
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
            JOptionPane.showMessageDialog(applet, e.getMessage());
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

        unlockBtn = new RoundedButton(ActionMapsManager.UNLOCK);
        unlockBtn.setAction(new ActionMapsManager(ActionMapsManager.UNLOCK, this));
        unlockBtn.setActionCommand(ActionMapsManager.UNLOCK);
        unlockBtn.setIcon(images.unlockIcon);

        delButton = new RoundedButton(ActionMapsManager.DELETE);
        delButton.setAction(new ActionMapsManager(ActionMapsManager.DELETE, this));
        delButton.setActionCommand(ActionMapsManager.DELETE);
        delButton.setIcon(images.deleteMapIcon);

        RoundedButton exitButton = new RoundedButton(MenuBuilder.EXIT_MAP);
        exitButton.addActionListener(new MenuActions(applet));
        exitButton.setIcon(images.exitIcon);

        openButton = new RoundedButton(ActionMapsManager.OPEN);
        openButton.setAction(new ActionMapsManager(ActionMapsManager.OPEN, this));
        openButton.setActionCommand(ActionMapsManager.OPEN);
        openButton.setIcon(images.treeOpenFolder);
        openButton.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
                processKeys(e);
            }

            private void processKeys(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_CONTROL)
                    debugKeys = true;
            }

            public void keyReleased(KeyEvent e) {
                processKeys(e);
            }

            public void keyTyped(KeyEvent e) {
                processKeys(e);
            }

        });

        FlowLayout fl = new FlowLayout();
        fl.setAlignment(FlowLayout.TRAILING);
        JPanel buttonPanel = new JPanel(fl);

        buttonPanel.add(openButton);

        buttonPanel.add(delButton);
        buttonPanel.add(unlockBtn);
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
        selection = new JCheckBox("Selected");
        selection.addItemListener(new ItemListener() {

            public void itemStateChanged(ItemEvent e) {
                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        if( selection.isSelected() ){
                            filterField.setEditable(false);
                            filterField.setText("");
                            int rowCount = origMapsTableModel.getRowCount();
                            Vector<ManagerRow> maps = new Vector<ManagerRow>();
                            for (int i = 0; i < rowCount; i++) {
                                ManagerRow row = origMapsTableModel.getRow(i);
                                if (((Boolean) origMapsTableModel.getValueAt(i, 0)).booleanValue()) {
                                    maps.add(row);
                                }
                            }
                            MapsTableModel tempModel = MapsManagerFrame.this.displayHelper.new MapsTableModel(maps,origMapsTableModel.columnNames);
                            mapsTable.setModel(tempModel);
                        }
                        else{
                            filterField.setEditable(true);
                            mapsTable.setModel(origMapsTableModel);
                        }
                        mapsTable.setDimensions();                    
                    }
                });
            }
        });
        filterPanel.add(selection);
        filterPanel.add(filterField);
        bottomPanel.add(filterPanel, BorderLayout.WEST);
        return bottomPanel;
    }

    private void filter() {
        String filterText = filterField.getText();

        int defSize = origMapsTableModel.getRowCount();

        Vector<ManagerRow> filtered = new Vector<ManagerRow>();
        if (filterText.trim().length() == 0) {
            mapsTable.setModel(origMapsTableModel);
            mapsTable.setDimensions();
            return;
        }

        String rhs = filterText.toUpperCase();
        for (int i = 0; i < defSize; i++) {
            String currentElem = (String) origMapsTableModel.getValueAt(i, MapsDisplayHelper.MAP_NAME_COLUMN);

            String lhs = currentElem.toUpperCase();

            if (lhs.indexOf(rhs) != -1) {
                ManagerRow row = origMapsTableModel.getRow(i);
                filtered.add(row);
            }
        }
        MapsTableModel filteredMapsModel = displayHelper.new MapsTableModel(filtered, origMapsTableModel.columnNames);
        mapsTable.setModel(filteredMapsModel);
        mapsTable.setDimensions();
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
        displayHelper = new MapsDisplayHelper(applet, this);
        mapsTable = displayHelper.getMapsTable();
        origMapsTableModel = (MapsTableModel) mapsTable.getModel();

        Object[] rowIndexes = new Object[origMapsTableModel.getRowCount()];
        for (int i = 0; i < rowIndexes.length; i++) {
            rowIndexes[i] = String.valueOf(i + 1);
        }
        JList rowHeader = new JList(rowIndexes);
        rowHeader.setFixedCellWidth(35);

        rowHeader.setFixedCellHeight(mapsTable.getRowHeight());
        rowHeader.setCellRenderer(new RowHeaderRenderer(mapsTable));

        tableScroll.setRowHeaderView(rowHeader);
        tableScroll.setViewportView(mapsTable);

        return tableScroll;
    }

    public void openMap(String selectedValue) {
        OpenMapHelper helper = new OpenMapHelper(dndFrame);
        if (debugKeys)
            helper.openMapXMLEditor(selectedValue);
        else
            helper.openMap(selectedValue);
    }

    /**
     * Gets the xg table.
     * 
     * @return the mapsTable
     */
    public MapsTable getMapsTable() {

        return mapsTable;
    }

    /**
     * Gets the dnd frame.
     * 
     * @return the dndFrame
     */
    public DNDFrame getDndFrame() {

        return dndFrame;
    }

    public XGApplet getParentFrame() {
        return applet;
    }

    public MapsDisplayHelper getDisplayHelper() {
        return displayHelper;
    }
}
