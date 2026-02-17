package com.csc.fsg.life.xg.ui.translation;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;
import java.util.Map.Entry;

import javax.swing.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.*;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.ui.mapper.*;

public class ViewTranslationFrame implements ActionListener {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	
    private DNDFrame parentFrame;
    private Map<String, List<String>> functionLists;
    //private JComboBox cmb = null;
    private String selectedValue = null;
    private String selectedSystem = TranslationModel.NATIVE_SYSTEM;
    private JInternalFrame dialog = null;
    private JPanel mainPanel = null;
    
    public ViewTranslationFrame(DNDFrame passedParentFrame) throws Exception {
        super();
        this.parentFrame = passedParentFrame;
        if (functionLists == null)
            functionLists = getFunctionLists();

        JButton okBtn = new JButton("Ok");
        okBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                //Make sure radio button has been set
                if (selectedSystem == null || selectedSystem.trim().length() == 0) {
                    JOptionPane.showMessageDialog(parentFrame, "Please select a Function");
                    return;
                }
                //When combo box is not involved, just two parameters are set
                if (selectedSystem.equals("NewGW")) {
                    try {
                        TranslationFrame transFrame = new TranslationFrame(parentFrame.getParentFrame(), functionLists.get(TranslationModel.NATIVE_SYSTEM));
                        parentFrame.getParentFrame().getDesktopPane().add(transFrame, Integer.valueOf(2));
                        transFrame.setBounds(new Rectangle(162,0,700,530));
                        transFrame.toFront();
                        transFrame.setSelected(true);
                        dialog.dispose();
                        return;
                    }
                    catch (Exception e) {
                    	log.error("", e);
                        JOptionPane.showMessageDialog(parentFrame, e.getMessage());
                    }
                }
                //When combo box is involved, make sure a function name has been selected
                if (selectedValue == null || selectedValue.trim().length() == 0) {
                    JOptionPane.showMessageDialog(parentFrame, "Please select a Function Name");
                    return;
                }
                //When combo box is involved, four parameters are sent
                try {
                    TranslationFrame transFrame = new TranslationFrame(parentFrame.getParentFrame(), selectedSystem, functionLists.get(selectedSystem), selectedValue);
                    parentFrame.getParentFrame().getDesktopPane().add(transFrame, Integer.valueOf(2));
                    transFrame.setBounds(new Rectangle(162,0,700,530));
                    transFrame.toFront();
                    transFrame.setSelected(true);
                    dialog.dispose();
                }
                catch (Exception e) {
                	log.error("", e);
                    JOptionPane.showMessageDialog(parentFrame, e.getMessage());
                }
            }
        });

        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
            }
        });

        JButton[] btns = { okBtn, cancelBtn };
        JOptionPane jop = new JOptionPane(getFunctionPanel(), JOptionPane.PLAIN_MESSAGE, JOptionPane.NO_OPTION, null, btns, okBtn);

        dialog = jop.createInternalFrame(parentFrame, "SelectFunction");
        dialog.show();
    }

    private JPanel getFunctionPanel() {
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridwidth = 1;
        constraints.gridheight = 1;
        constraints.fill = GridBagConstraints.NONE;
        constraints.anchor = GridBagConstraints.WEST;
        constraints.weightx = 1.0;
        constraints.weighty = 1.0;
        constraints.ipadx = 0;
        constraints.ipady = 0;

        GridBagLayout gridBag = new GridBagLayout();
        mainPanel = new JPanel(gridBag);
        ButtonGroup group = new ButtonGroup();
        
        JRadioButton maintainGW = new JRadioButton("Maintain Translation");
        maintainGW.setActionCommand(TranslationModel.NATIVE_SYSTEM);
        maintainGW.setSelected(true);
        maintainGW.addActionListener(this);
        group.add(maintainGW);
        constraints.gridx = 0;
        constraints.gridy = 0;
        mainPanel.add(maintainGW, constraints);

        //JComboBox translationCombo = new JComboBox();
        constraints.gridx = 1;
        constraints.gridy = 0;
        constraints.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(getFunctionsCmb(TranslationModel.NATIVE_SYSTEM, true), constraints);

        JRadioButton newGW = new JRadioButton("New XMLGateway Translation");
        newGW.setActionCommand("NewGW");
        newGW.addActionListener(this);
        group.add(newGW);
        constraints.gridx = 0;
        constraints.gridy = 1;
        mainPanel.add(newGW, constraints);

        Iterator<String> it = functionLists.keySet().iterator();
        for (int i=0; it.hasNext();) {
            String system = it.next();
            if (system.equals(TranslationModel.NATIVE_SYSTEM)) {
                continue;
            }

            JRadioButton nextBtn = new JRadioButton("New " + system + " Translation.");
            nextBtn.setActionCommand(system);
            nextBtn.addActionListener(this);
            group.add(nextBtn);
            constraints.gridx = 0;
            constraints.gridy = 2 + i;
            mainPanel.add(nextBtn, constraints);

            //JComboBox nextCombo = new JComboBox();
            constraints.gridx = 1;
            constraints.gridy = 2 + i;
            constraints.fill = GridBagConstraints.HORIZONTAL;
            mainPanel.add(getFunctionsCmb(system, false), constraints);

            i++;
        }
        
        return mainPanel;
    }

    private JComboBox getFunctionsCmb(String system, boolean enable) {
        final JComboBox cmb = new JComboBox(getFunctionNames(system));
        cmb.setName(system);
        cmb.setEnabled(enable);
        cmb.addItemListener(new ItemListener() {
            public void itemStateChanged(ItemEvent ie) {
                if (ie.getStateChange() == ItemEvent.SELECTED)
                    selectedValue = cmb.getSelectedItem().toString();
            }
        });
        return cmb;
    }

    private Vector<String> getFunctionNames(String system) {
        return new Vector<String>(functionLists.get(system));
    }

    private Map<String, List<String>> getFunctionLists() throws Exception {
        List<String> toSend = new ArrayList<String>();
        toSend.add("TRANSLATIONS");
        Map<String, List<String>> map =
            (Map<String, List<String>>) HttpObjectComm.postObject(
                parentFrame.getParentFrame().getServerURL() + "servlet/TranslationInfoServlet",
                toSend,
                false,
                parentFrame.getParentFrame().getWaitCursor());
        Set<Entry<String, List<String>>> entrySet = map.entrySet();
        for (Entry<String, List<String>> entry : entrySet) {

            List<String> list = entry.getValue();
            list.add(0, "");
            //entry.setValue(new Vector<String>(list));
		}
        return map;
    }

    public void actionPerformed(ActionEvent ae) {
        selectedSystem = ae.getActionCommand();
        selectedValue = "";
        Component[] components = mainPanel.getComponents();
        for (int i=0; i < components.length; i++) {
            if (components[i] instanceof JComboBox) {
                JComboBox jcb = (JComboBox)components[i];
                if (jcb.getName().equals(selectedSystem)) {
                    jcb.setEnabled(true);
                }
                else {
                    jcb.setEnabled(false);
                    jcb.setSelectedIndex(0);
                }
            }
        }
    }
}
