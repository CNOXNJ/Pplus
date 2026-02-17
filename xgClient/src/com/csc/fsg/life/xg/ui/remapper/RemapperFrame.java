/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.ui.remapper;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SpringLayout;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.dbtable.DataSource;
import com.csc.fsg.life.xg.dbtable.RemapDataSource;
import com.csc.fsg.life.xg.ui.actions.SpringUtilities;
import com.csc.fsg.life.xg.ui.clientutils.AutoCompleteComboBox;
import com.csc.fsg.life.xg.ui.clientutils.ProgressBarFrame;
import com.csc.fsg.life.xg.ui.clientutils.Utils;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.mapper.DataSourceHelper;

public class RemapperFrame implements ActionListener {

	private JInternalFrame remapperFrame;
	private DNDFrame dndFrame;
	private JPanel mainPanel;
	private JPanel buttonPanel;

	private DataSourceHelper dHelper = null;
	private JComboBox trgSystems;
	private JComboBox srcSystems;
	private JComboBox sources;
	private JComboBox remapType;
	private JComboBox trgSources;
    private static String[] remapTypes = new String[]{"COPYBOOK to COPYBOOK",
//    	"COPYBOOK to XML",
//    	"XML to COPYBOOK",
    	"XML to XML"};
    private static String[] remapTypeCodes = new String[]{RemapDataSource.COPYBOOK_TO_COPYBOOK,
//    	RemapDataSource.COPYBOOK_TO_XML,
//    	RemapDataSource.XML_TO_COPYBOOK,
    	RemapDataSource.XML_TO_XML};

	public RemapperFrame(DNDFrame parentFrame) {
		this.dndFrame = parentFrame;
		this.dHelper = new DataSourceHelper(parentFrame);

		initComponents();

		remapperFrame = new JOptionPane().createInternalFrame(parentFrame, "Re-Mapper");
		remapperFrame.setClosable(true);
		remapperFrame.setName("Re-Mapper");
		remapperFrame.setContentPane(mainPanel);
		remapperFrame.setSize(422, 300);
		Utils.centerComponent(remapperFrame, parentFrame);
		remapperFrame.setResizable(false);
		remapperFrame.setVisible(true);
		remapperFrame.setFrameIcon(dndFrame.getParentFrame().getCscIcon());
	}

	private void initComponents() {
		mainPanel = new JPanel(new BorderLayout());
		mainPanel.add(getButtonPanel(),BorderLayout.SOUTH);
		mainPanel.add(getInputPanel(),BorderLayout.CENTER);
	}

	private JPanel getSourceInputPanel() {
		List<String> cpSystemNames = dHelper.getCpSystemNames();

		JPanel inputPanel = new JPanel(new SpringLayout());
		JLabel srcSysLbl = new JLabel("System", JLabel.TRAILING);
        inputPanel.add(srcSysLbl);
        srcSystems = new JComboBox();
        srcSystems.setBackground(Color.WHITE);
        Vector<String> v = new Vector<String>(cpSystemNames);
        v.remove(Constants.REMAPPER_SYSTEM);
		srcSystems.setModel(new DefaultComboBoxModel(v));
        srcSysLbl.setLabelFor(srcSystems);
        inputPanel.add(srcSystems);


        JLabel srcLbl = new JLabel("Datasource", JLabel.TRAILING);
        inputPanel.add(srcLbl);

		List<String> cpDataSources = getFileNames(cpSystemNames.get(0), DataSource.COPYBOOK);
        sources = new AutoCompleteComboBox(new Vector<Object>(cpDataSources));
        sources.setEditable(true);
        srcLbl.setLabelFor(sources);
        inputPanel.add(sources);

        srcSystems.addItemListener(new ItemListener(){

			public void itemStateChanged(ItemEvent e) {
				String selectedSys = (String) srcSystems.getSelectedItem();
				String selectedItem = (String) remapType.getSelectedItem();
				String sType = DataSource.COPYBOOK;
				if( selectedItem.equals("XML to XML") ||
						selectedItem.equals("XML to COPYBOOK") )
					sType = DataSource.XML_DOC;
				List<String> dSources = getFileNames(selectedSys, sType);
				sources.setModel(new DefaultComboBoxModel(new Vector<String>(dSources)));
			}

        });
        inputPanel.setBorder(BorderFactory.createTitledBorder("Source"));
	    SpringUtilities.makeCompactGrid(inputPanel,
                2, 2, //rows, cols
                4, 4,        //initX, initY
                2, 2);       //xPad, yPad
        inputPanel.setBackground(Color.WHITE);
		return inputPanel;
	}
	private JPanel getTargetInputPanel() {
		List<String> cpSystemNames = dHelper.getCpSystemNames();

		JPanel inputPanel = new JPanel(new SpringLayout());

		JLabel trgSysLbl = new JLabel("System", JLabel.TRAILING);
        inputPanel.add(trgSysLbl);
        trgSystems = new JComboBox();
        trgSystems.setBackground(Color.WHITE);
        Vector<String> v = new Vector<String>(cpSystemNames);

		trgSystems.setModel(new DefaultComboBoxModel(v));
        trgSysLbl.setLabelFor(trgSystems);
        inputPanel.add(trgSystems);

        JLabel trgLbl = new JLabel("Datasource", JLabel.TRAILING);
        inputPanel.add(trgLbl);

        List<String> cpDataSources = getFileNames(cpSystemNames.get(0), DataSource.COPYBOOK);
        trgSources = new AutoCompleteComboBox(new Vector<Object>(cpDataSources));
        trgSources.setEditable(true);
        trgLbl.setLabelFor(trgSources);
        inputPanel.add(trgSources);
        validateTrgSourceCombo();

        trgSystems.addItemListener(new ItemListener(){

			public void itemStateChanged(ItemEvent e) {
				String selectedSys = (String) trgSystems.getSelectedItem();
				validateTrgSourceCombo();

				String selectedItem = (String) remapType.getSelectedItem();
				String sType = DataSource.XML_DOC;
				if( selectedItem.equals("COPYBOOK to COPYBOOK") ||
						selectedItem.equals("XML to COPYBOOK") )
					sType = DataSource.COPYBOOK;
				List<String> dSources = getFileNames(selectedSys, sType);
				trgSources.setModel(new DefaultComboBoxModel(new Vector<String>(dSources)));
			}

        });

        inputPanel.setBorder(BorderFactory.createTitledBorder("Target"));
	    SpringUtilities.makeCompactGrid(inputPanel,
                2, 2, //rows, cols
                4, 4,        //initX, initY
                2, 2);       //xPad, yPad
	    inputPanel.setBackground(Color.WHITE);
        return inputPanel;
	}

	   public List<String> getFileNames(String systemName, String type) {
		      List<String> list = new ArrayList<String>();

		      List<DataSource> cpDs = dHelper.getCpDs();
		      if (type.startsWith("C")) {
		         for (int i = 0; i < cpDs.size(); i++) {
		            DataSource ds = cpDs.get(i);
		            if (ds.getSystem().equals(systemName)) {
		               list.add(ds.getDataSource());
		            }
		         }
		      }
		      List<DataSource> xmlDs = dHelper.getXmlDs();
		      if (type.startsWith("X")) {
		         for (int i = 0; i < xmlDs.size(); i++) {
		            DataSource ds = xmlDs.get(i);
		            if (ds.getSystem().equals(systemName)) {
		               list.add(ds.getDataSource());
		            }
		         }
		      }
		      return list;
		   }

	private JPanel getTypeInputPanel() {

		JPanel inputPanel = new JPanel(new SpringLayout());

        JLabel typeLbl = new JLabel("Remap type", JLabel.TRAILING);
        inputPanel.add(typeLbl);
		remapType = new JComboBox(remapTypes);
		remapType.setBackground(Color.WHITE);
        typeLbl.setLabelFor(remapType);
        inputPanel.add(remapType);

        remapType.addItemListener(new ItemListener(){

			public void itemStateChanged(ItemEvent e) {
				String item = (String) e.getItem();
				if( item.equals("COPYBOOK to COPYBOOK")){
					List<String> cpSystemNames = dHelper.getCpSystemNames();
					Vector<String> v = new Vector<String>(cpSystemNames);
			        v.remove(Constants.REMAPPER_SYSTEM);

					srcSystems.setModel(new DefaultComboBoxModel(v));
					trgSystems.setModel(new DefaultComboBoxModel(new Vector<String>(cpSystemNames)));
					List<String> cpDataSources = getFileNames(cpSystemNames.get(0), DataSource.COPYBOOK);
			        sources.setModel(new DefaultComboBoxModel(new Vector<String>(cpDataSources)));
			        trgSources.setModel(new DefaultComboBoxModel(new Vector<String>(cpDataSources)));
				}else if(item.equals("COPYBOOK to XML")){
					List<String> cpSystemNames = dHelper.getCpSystemNames();
					Vector<String> v = new Vector<String>(cpSystemNames);
			        v.remove(Constants.REMAPPER_SYSTEM);

					srcSystems.setModel(new DefaultComboBoxModel(v));
					List<String> xmlSystemNames = dHelper.getXMLSystemNames();
					trgSystems.setModel(new DefaultComboBoxModel(new Vector<String>(xmlSystemNames)));
					List<String> cpDataSources = getFileNames(cpSystemNames.get(0), DataSource.COPYBOOK);
			        sources.setModel(new DefaultComboBoxModel(new Vector<String>(cpDataSources)));
			        List<String> xmlDataSources = getFileNames(xmlSystemNames.get(0), DataSource.XML_DOC);
			        trgSources.setModel(new DefaultComboBoxModel(new Vector<String>(xmlDataSources)));

				}else if(item.equals("XML to COPYBOOK")){
					List<String> xmlSystemNames = dHelper.getXMLSystemNames();
					Vector<String> v = new Vector<String>(xmlSystemNames);
					v.remove(Constants.REMAPPER_SYSTEM);

					srcSystems.setModel(new DefaultComboBoxModel(v));
					List<String> cpSystemNames = dHelper.getCpSystemNames();
					trgSystems.setModel(new DefaultComboBoxModel(new Vector<String>(cpSystemNames)));
					List<String> xmlDataSources = getFileNames(xmlSystemNames.get(0), DataSource.XML_DOC);
			        sources.setModel(new DefaultComboBoxModel(new Vector<String>(xmlDataSources)));
			        List<String> cpDataSources = getFileNames(cpSystemNames.get(0), DataSource.COPYBOOK);
			        trgSources.setModel(new DefaultComboBoxModel(new Vector<String>(cpDataSources)));
				}else if(item.equals("XML to XML")){
					List<String> xmlSystemNames = dHelper.getXMLSystemNames();
					Vector<String> v = new Vector<String>(xmlSystemNames);
			        v.remove(Constants.REMAPPER_SYSTEM);

					srcSystems.setModel(new DefaultComboBoxModel(v));
					trgSystems.setModel(new DefaultComboBoxModel(new Vector<String>(xmlSystemNames)));
					List<String> xmlDataSources = getFileNames(xmlSystemNames.get(0), DataSource.XML_DOC);
			        sources.setModel(new DefaultComboBoxModel(new Vector<String>(xmlDataSources)));
			        trgSources.setModel(new DefaultComboBoxModel(new Vector<String>(xmlDataSources)));
				}
				validateTrgSourceCombo();
			}

        });

	    SpringUtilities.makeCompactGrid(inputPanel,
	                                        1, 2, //rows, cols
	                                        4, 4,        //initX, initY
	                                        2, 2);       //xPad, yPad
	    inputPanel.setBorder(BorderFactory.createTitledBorder("Type"));
	    inputPanel.setBackground(Color.WHITE);
	    return inputPanel;
	}
	private void validateTrgSourceCombo() {
		String selectedSys = (String) trgSystems.getSelectedItem();
		if(selectedSys.equals(Constants.REMAPPER_SYSTEM)){
			trgSources.setEnabled(false);
		} else trgSources.setEnabled(true);
	}

	private JPanel getInputPanel() {

		JPanel inputPanel = new JPanel(new SpringLayout());

        inputPanel.add(getTypeInputPanel());
        inputPanel.add(getSourceInputPanel());
        inputPanel.add(getTargetInputPanel());

	    SpringUtilities.makeCompactGrid(inputPanel,
	                                        3, 1, //rows, cols
	                                        4, 4,        //initX, initY
	                                        1, 1);       //xPad, yPad
	    inputPanel.setBackground(Color.WHITE);
	    return inputPanel;
	}

	private Component getButtonPanel() {
		if( buttonPanel != null ) return this.buttonPanel;
		buttonPanel = new JPanel();
		JButton openButton = new JButton("Open");
		openButton.setBackground(Color.WHITE);
		openButton.addActionListener(this);
		buttonPanel.add(openButton);
		JButton cancelButton = new JButton("Cancel");
		cancelButton.setBackground(Color.WHITE);
		cancelButton.addActionListener(this);
		buttonPanel.add(cancelButton);
		buttonPanel.setBackground(Color.WHITE);
		return buttonPanel;
	}

	public void actionPerformed(ActionEvent e) {
		if ( e.getActionCommand().equals("Cancel")){
			remapperFrame.dispose();
		}else if ( e.getActionCommand().equals("Open")){
			Thread backgroundThread = new Thread(){
				public void run(){
					openAction();
				}
			};
			backgroundThread.start();
		}
	}
	private void openAction() {
		final RemapperMain remapperMain = new RemapperMain(dndFrame);

		remapperMain.setRemapSourceNameParam(sources.getSelectedItem().toString());
		remapperMain.setRemapSourceSystemParam(srcSystems.getSelectedItem().toString());

		remapperMain.setRemapTargetNameParam(trgSources.getSelectedItem().toString());
		String tgtSystem = trgSystems.getSelectedItem().toString();
		if(tgtSystem.equals(Constants.REMAPPER_SYSTEM))
			remapperMain.setRemapTargetNameParam(sources.getSelectedItem().toString());
		remapperMain.setRemapTargetSystemParam(tgtSystem);

		remapperMain.setRemapTypeParam(remapTypeCodes[remapType.getSelectedIndex()]);

		Thread backgroundThread = new Thread(){
			public void run(){
				remapperFrame.dispose();
				ProgressBarFrame progressBarFrame = new ProgressBarFrame(dndFrame,"Preparing request.");
				progressBarFrame.showProgress(false);
				try{
					remapperMain.createRemap(progressBarFrame);
				}
				finally{
					progressBarFrame.dispose();
				}
			}
		};
		backgroundThread.start();
	}
}
