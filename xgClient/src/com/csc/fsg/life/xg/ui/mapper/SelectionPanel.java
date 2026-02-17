/*
 * Technical Enhancement #T0107 (Re-Mapper)
 * Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ui.mapper;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.treemodels.*;
import com.csc.fsg.life.xg.treemodels.copybook.*;
import com.csc.fsg.life.xg.treemodels.schema.*;
import com.csc.fsg.life.xg.ui.actions.SpringUtilities;
import com.csc.fsg.life.xg.ui.clientutils.*;

public class SelectionPanel implements ActionListener, ItemListener {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
    private RoundedButton chooseSrc;
    private RoundedButton chooseTrg;

    private SteppedComboBox trgValues;
    private SteppedComboBox srcValues;

    private SteppedComboBox trgSystems;
    private SteppedComboBox srcSystems;

    private DNDFrame parentFrame;
    private TreeCommHelper treeComm;

    private String srcFileName;
    private String trgFileName;

    private List<DataSource> srcDataList;
    private List<DataSource> trgDataList;

    private DataSourceHelper dHelper = null;

    public SelectionPanel(DNDFrame parentFrame) {
        super();
        this.parentFrame = parentFrame;
        srcDataList = new ArrayList<DataSource>();
        trgDataList = new ArrayList<DataSource>();

        dHelper = new DataSourceHelper(parentFrame);

        treeComm = new TreeCommHelper(parentFrame.getParentFrame());

    }
    public JPanel getSourceInfoPanel(String type) {
        JPanel datasourcePanel = new JPanel(new SpringLayout());
        JLabel srcSysLbl = new JLabel("System:", JLabel.TRAILING);
        JLabel srcValLbl = new JLabel("Source:", JLabel.TRAILING);
        
        
        chooseSrc = new RoundedButton("Load Source");
        chooseSrc.setBackground(Color.WHITE);
        chooseSrc.addActionListener(this);
        chooseSrc.setEnabled(false);

        // If remapping - disable all

        srcValues = new SteppedComboBox();
        srcValues.addItemListener(this);

        // if (!type.equals("XML")) {  we send everything through this leg now.  keep it in
        // the event we sometime need both legs
        if (!type.equals("666")) {
            Vector<String> v = new Vector<String>();

            v.addElement("Choose System");

            if (type.equals("XML")) {
                v.addAll(dHelper.getXMLSystemNames());
            } else {
                v.addAll(dHelper.getCpSystemNames());
            }
            v.remove(Constants.REMAPPER_SYSTEM);

            srcSystems = new SteppedComboBox(v);
            srcSystems.setBackground(Color.WHITE);
            srcSystems.addItemListener(this);

            Dimension d = srcSystems.getPreferredSize();

            if (d.width > srcSystems.getWidth()) {
                srcSystems.setPopupWidth(d.width);
            }
            srcValues.setEnabled(false);

            if (parentFrame.isOpenMap() && type.equals("XML")) {
                List<DataSource> srcDataSources = parentFrame.getMap().getSrcDataSources();
                if( srcDataSources != null ){
	                DataSource selDataSource = srcDataSources.get(0);
	                srcSystems.setSelectedItem(selDataSource.getSystem());
	                srcSystems.setEnabled(false);
	
	                srcValues.setSelectedItem(selDataSource.getLabel() + " - " + selDataSource.getDataSource());
	                srcValues.setEnabled(false);
	                
	                chooseSrc.setEnabled(false);
                }
            }
        } else {
            DefaultComboBoxModel model = new DefaultComboBoxModel();

            model.addElement("Choose File");
            List<String> list = dHelper.getXmlFileNames();

            for (int i = 0; i < list.size(); i++) {
                model.addElement(list.get(i));
            }
            srcValues.setModel(model);

            if (parentFrame.isOpenMap()) {
                DataSource dsrc = srcDataList.get(0);

                srcValues.setSelectedItem(dsrc.getLabel() + " - " + dsrc.getDataSource());
                srcValues.setEnabled(false);
                chooseSrc.setEnabled(false);
            } else {
                srcValues.setEnabled(true);
            }
        }

        if (parentFrame.isUsingMap() == false) {
            srcSystems.setEnabled(false);
            srcValues.setEnabled(false);
            chooseSrc.setEnabled(false);
        }

        datasourcePanel.add(srcSysLbl);
        datasourcePanel.add(srcSystems);
        datasourcePanel.add(srcValLbl);
        datasourcePanel.add(srcValues);
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(chooseSrc,JPanel.RIGHT_ALIGNMENT);

        datasourcePanel.setBorder(getDSPanelBorder());
        JPanel completePanel = new JPanel(new BorderLayout());
        SpringUtilities.makeCompactGrid(datasourcePanel,
                2, 2, //rows, cols
                25, 15,        //initX, initY
                8, 8);       //xPad, yPad
        completePanel.add(datasourcePanel,BorderLayout.CENTER);
        completePanel.add(buttonPanel,BorderLayout.SOUTH);
        datasourcePanel.setBackground(Color.WHITE);
        buttonPanel.setBackground(Color.WHITE);

        return completePanel;
    }

    private Border getDSPanelBorder() {
        TitledBorder panelBorder = BorderFactory.createTitledBorder("DATA SOURCE");
        Font font = panelBorder.getTitleFont().deriveFont(Font.ITALIC,12);
        panelBorder.setTitleFont(font);
        panelBorder.setTitleColor(Color.BLACK);
		return panelBorder;
	}
    public JPanel getTargetInfoPanel(String type) {

        JPanel datasourcePanel = new JPanel(new SpringLayout());
        JLabel srcSysLbl = new JLabel("System:", JLabel.TRAILING);
        JLabel srcValLbl = new JLabel("Target:", JLabel.TRAILING);
        

        chooseTrg = new RoundedButton("Load Target");
        chooseTrg.setBackground(Color.WHITE);
        chooseTrg.addActionListener(this);
        trgValues = new SteppedComboBox();
        trgValues.addItemListener(this);
        chooseTrg.setEnabled(false);

        // if (!type.equals("XML")) {  we send everything through this leg now.  keep it in
        // the event we sometime need both legs
        if (!type.equals("666")) {
            Vector<String> v = new Vector<String>();

            v.addElement("Choose System");

            if (type.equals("XML")) {
                v.addAll(dHelper.getXMLSystemNames());
            } else {
                v.addAll(dHelper.getCpSystemNames());
            }
            v.remove(Constants.REMAPPER_SYSTEM);

            trgSystems = new SteppedComboBox(v);
            trgSystems.addItemListener(this);
            Dimension d = trgSystems.getPreferredSize();

            if (d.width > trgSystems.getWidth()) {
                trgSystems.setPopupWidth(d.width);
            }
            trgSystems.setEnabled(false);
            trgValues.setEnabled(false);

            if (parentFrame.isOpenMap() && parentFrame.isUsingMap() && type.equals("COPYBOOK")) {
                trgSystems.setEnabled(true);
            }
            else if (parentFrame.isOpenMap() && type.equals("XML")) {
                List<DataSource> trgDataSources = parentFrame.getMap().getTrgDataSources();
                if( trgDataSources != null ){
	                DataSource selDataSource = trgDataSources.get(0);
	                trgSystems.setSelectedItem(selDataSource.getSystem());
	                trgSystems.setEnabled(false);
	
	                trgValues.setSelectedItem(selDataSource.getLabel() + " - " + selDataSource.getDataSource());
	                trgValues.setEnabled(false);
	                
	                chooseTrg.setEnabled(false);
                }
            }          
        } else {
            DefaultComboBoxModel model = new DefaultComboBoxModel();

            model.addElement("Choose File");
            List<String> list = dHelper.getXmlFileNames();

            for (int i = 0; i < list.size(); i++) {
                model.addElement(list.get(i));
            }
            trgValues.setModel(model);

            if (parentFrame.isOpenMap()) {
                DataSource dsrc = trgDataList.get(0);

                trgValues.setSelectedItem(dsrc.getLabel() + " - " + dsrc.getDataSource());
                trgValues.setEditable(false);
                chooseTrg.setEnabled(false);
            } else {
                trgValues.setEditable(true);
            }
        }

        datasourcePanel.add(srcSysLbl);
        datasourcePanel.add(trgSystems);
        datasourcePanel.add(srcValLbl);
        datasourcePanel.add(trgValues);
        
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(chooseTrg,JPanel.RIGHT_ALIGNMENT);

		datasourcePanel.setBorder(getDSPanelBorder());
        JPanel completePanel = new JPanel(new BorderLayout());
        SpringUtilities.makeCompactGrid(datasourcePanel,
                2, 2, //rows, cols
                25, 15,        //initX, initY
                8, 8);       //xPad, yPad
        completePanel.add(datasourcePanel,BorderLayout.CENTER);
        completePanel.add(buttonPanel,BorderLayout.SOUTH);
        datasourcePanel.setBackground(Color.WHITE);
        buttonPanel.setBackground(Color.WHITE);
        
        return completePanel;
    }

    public void actionPerformed(ActionEvent evt) {
        Object src = evt.getSource();

        if (src.equals(chooseSrc)) {
            srcButtonAction();
        } else if (src.equals(chooseTrg)) {
            trgButtonAction();
        }
    }

    public void itemStateChanged(ItemEvent evt) {
        JComboBox src = (JComboBox) evt.getSource();

        if (evt.getStateChange() == ItemEvent.SELECTED) {
            if (src.equals(srcSystems)) {
                eRdsrcValues(src);
            } else if (src.equals(trgSystems)) {
                eRdtrgValues(src);
            } else if (src.equals(srcValues)) {
                eRdsrcBtn(src);
            } else if (src.equals(trgValues)) {
                eRdtrgBtn(src);
            }
        }
    }

    private void eRdsrcBtn(JComboBox src) {

        if (src.getSelectedIndex() != 0) {
            chooseSrc.setEnabled(true);
        } else {
            chooseSrc.setEnabled(false);
        }

    }

    private void eRdtrgBtn(JComboBox src) {

        if (src.getSelectedIndex() != 0) {
            chooseTrg.setEnabled(true);
        } else {
            chooseTrg.setEnabled(false);
        }

    }

    private void eRdsrcValues(JComboBox src) {

        String type = parentFrame.getSrcTreeType();

        if (src.getSelectedIndex() != 0) {
            String system = (String) src.getSelectedItem();

            DefaultComboBoxModel model = new DefaultComboBoxModel();

            model.addElement("Choose File");
            List<String> list = dHelper.getFileNames(system, type);

            for (int i = 0; i < list.size(); i++) {
                model.addElement(list.get(i));
            }

            srcValues.setModel(model);
            srcValues.setEnabled(true);
        } else {
            srcValues.setModel(new DefaultComboBoxModel());
            srcValues.setEnabled(false);
        }

    }

    private void eRdtrgValues(JComboBox src) {

        String type = parentFrame.getTrgTreeType();

        if (src.getSelectedIndex() != 0) {
            String system = (String) src.getSelectedItem();

            DefaultComboBoxModel model = new DefaultComboBoxModel();

            model.addElement("Choose File");
            List<String> list = dHelper.getFileNames(system, type);

            for (int i = 0; i < list.size(); i++) {
                model.addElement(list.get(i));
            }

            trgValues.setModel(model);
            trgValues.setEnabled(true);
        } else {
            trgValues.setModel(new DefaultComboBoxModel());
            trgValues.setEnabled(false);
        }

    }

    private void showRootList(List<String> rootList, String type) {
        try {
            Vector<String> v = new Vector<String>();

            v.addAll(rootList);
            Collections.sort(v);
            new VirtualRootListDialog(v, this, type);
        } catch (Exception e) {
            log.error("", e);
        }
    }

    private String getServerURL() {
        return parentFrame.getParentFrame().getServerURL();
    }

    public DNDFrame getParentFrame() {
        return parentFrame;
    }

    private void srcButtonAction() {
        DNDFrameMapManager mapManager = parentFrame.getMapManager();

        if (srcValues.getSelectedIndex() != 0) {
            srcFileName = (String) srcValues.getSelectedItem();
            String tType = parentFrame.getSrcTreeType();
            DataSource src = null;

            if (tType.equalsIgnoreCase("XML")) {
                // added rpy 20050810
//                String sSystem = (String) srcSystems.getSelectedItem();

                src = dHelper.getHash().get(srcFileName);
                mapManager.setSchemaRoot(src.getSchemaRoot());
                List<String> rootList = treeComm.getRootList(src);

                if (rootList != null) {
                    showRootList(rootList, "SOURCE");
                }
            } else if (tType.equalsIgnoreCase("COPYBOOK")) {
//                String sSystem = (String) srcSystems.getSelectedItem();

                src = dHelper.getHash().get(srcFileName);

                CopyBook cp = new CopyBook();

                cp.setName(src.getDataSource());
                cp.setSystem(src.getSystem());

                try {
                    XGTreeModel dtm = treeComm.getModel(cp, tType, getServerURL());

                    TreeAddHelper.addSrcTree(parentFrame, dtm, src);
                    // getSrcDataList().add(src);

                    parentFrame.refreshUsedDatasourcesModel(true);
                    enableTrgSide();
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(parentFrame, e.getMessage());
                    // resetSrcSelection();
                }
            }
        }
    }

    private void enableTrgSide() {

        if (parentFrame.isOpenMap() && (!parentFrame.getTrgTreeType().equals("COPYBOOK"))) {
            return;
        }

        if (trgSystems != null) {
            trgSystems.setEnabled(true);
        }
        else {
            trgValues.setEnabled(false);
        }
    }

    private void disableSrcSelection(DataSource src) {
        if (srcSystems != null) {
            srcSystems.setEnabled(false);
        }
        srcValues.setEnabled(false);
        chooseSrc.setEnabled(false);
        // getSrcDataList().add(src);
    }

    private void trgButtonAction() {
        DNDFrameMapManager mapManager = parentFrame.getMapManager();

        if (trgValues.getSelectedIndex() != 0) {
            trgFileName = (String) trgValues.getSelectedItem();
            DataSource trg = null;
            String tType = parentFrame.getTrgTreeType();

            if (tType.equalsIgnoreCase("XML")) {
                trg = dHelper.getHash().get(trgFileName);
                mapManager.setSchemaRoot(trg.getSchemaRoot());
                getModelForRoot(mapManager.getSchemaRoot(), tType);
            } else if (tType.equalsIgnoreCase("COPYBOOK")) {
//                String tSystem = (String) trgSystems.getSelectedItem();

                trg = dHelper.getHash().get(trgFileName);

                CopyBook cp = new CopyBook();

                cp.setName(trg.getDataSource());
                cp.setSystem(trg.getSystem());

                try {
                    XGTreeModel dtm = treeComm.getModel(cp, tType, getServerURL());

                    TreeAddHelper.addTrgTree(parentFrame, dtm, trg);
                    parentFrame.refreshUsedDatasourcesModel(false);
                } catch (Exception e) {
                    JOptionPane.showMessageDialog(parentFrame, e.getMessage());
                    // resetTrgSelection();
                }
            }
        }
    }

    private void disableTrgSelection(DataSource trg) {
        trgValues.setEnabled(false);
        chooseTrg.setEnabled(false);
        if (trgSystems != null) {
            trgSystems.setEnabled(false);
        }

        // getTrgDataList().add(trg);
    }

    public void getModelForRoot(String selRoot, String type) {

        XGTreeModel model = null;

        if (type.equals("SOURCE")) {
            DataSource src = dHelper.getHash().get(srcFileName);
            Schema schema = new Schema();

            schema.setName(src.getDataSource());
            schema.setRoot(selRoot);
            schema.setSystem(src.getSystem());
            try {
                model = treeComm.getModel(schema, parentFrame.getSrcTreeType(), getServerURL());
                TreeAddHelper.addSrcTree(parentFrame, model, src);
                disableSrcSelection(src);
                enableTrgSide();
                parentFrame.refreshUsedDatasourcesModel(true);
            } catch (Exception ee) {
                JOptionPane.showMessageDialog(parentFrame, ee.getMessage());
                // resetSrcSelection();
            }
        } else {
            DataSource trg = dHelper.getHash().get(trgFileName);
            Schema schema = new Schema();
            schema.setSystem(trg.getSystem());
            schema.setName(trg.getDataSource());
            schema.setRoot(selRoot);
            try {
                model = treeComm.getModel(schema, parentFrame.getTrgTreeType(), getServerURL());
                TreeAddHelper.addTrgTree(parentFrame, model, trg);
                disableTrgSelection(trg);
                parentFrame.refreshUsedDatasourcesModel(false);
            } catch (Exception ee) {
                JOptionPane.showMessageDialog(parentFrame, ee.getMessage());
                // resetTrgSelection();
            }
        }
    }

    public List<DataSource> getTrgDataList() {
        return trgDataList;
    }

    public void setTrgDataList(List<DataSource> trgDataList) {
        this.trgDataList = trgDataList;
    }

    public List<DataSource> getSrcDataList() {
        return srcDataList;
    }

    public void setSrcDataList(List<DataSource> srcDataList) {
        this.srcDataList = srcDataList;
    }

    public void resetSrcSelection() {
        if (!parentFrame.getSrcTreeType().equalsIgnoreCase("XML")) {
            srcSystems.setSelectedIndex(0);
            srcSystems.setEnabled(true);
        } else {
            srcSystems.setEnabled(true);
            srcValues.setEnabled(true);
        }
        // getSrcDataList().clear();
    }

    public void resetTrgSelection() {
        if (!parentFrame.getTrgTreeType().equalsIgnoreCase("XML")) {
            trgSystems.setSelectedIndex(0);
            trgSystems.setEnabled(true);
        } else {
            trgSystems.setEnabled(true);
            trgValues.setEnabled(true);
        }
        // getTrgDataList().clear();
    }
}
