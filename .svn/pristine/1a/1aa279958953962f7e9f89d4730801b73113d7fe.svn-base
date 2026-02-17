/*
 * Technical Enhancement #T0107 (Re-Mapper)
 * Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.swing.AbstractAction;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.plaf.metal.MetalLookAndFeel;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.dbtable.TranslationModel;
import com.csc.fsg.life.xg.dbtable.XGMap;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.clientutils.MenuBuilder;
import com.csc.fsg.life.xg.ui.clientutils.ViewMappingsHelper;
import com.csc.fsg.life.xg.ui.help.HelpAboutPanel;
import com.csc.fsg.life.xg.ui.help.HelpIconsPanel;
import com.csc.fsg.life.xg.ui.manage.DataSourceManagerFrame;
import com.csc.fsg.life.xg.ui.manage.ExpImpManagerFrame;
import com.csc.fsg.life.xg.ui.manage.UserManagerFrame;
import com.csc.fsg.life.xg.ui.map.NewMapDialog;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.mapper.MapperHelper;
import com.csc.fsg.life.xg.ui.mapper.PopUpFrames;
import com.csc.fsg.life.xg.ui.rulesnfunctions.RulesPanel;
import com.csc.fsg.life.xg.ui.transformation.NewTransformationFrame;
import com.csc.fsg.life.xg.ui.translation.MaintainTranslationDialog;
import com.csc.fsg.life.xg.ui.xgtree.XGTreeCellRenderer;

public class MenuActions extends AbstractAction {

	private static final long serialVersionUID = 1371751198131114877L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	
	private XGApplet applet;

    public MenuActions(XGApplet applet) {
        this.applet = applet;
    }

    public void actionPerformed(ActionEvent event)
    {

        Object obj = event.getSource();
        DNDFrame frame = applet.getDNDFrame();

        if (obj instanceof JRadioButtonMenuItem) {
            JRadioButtonMenuItem radio = (JRadioButtonMenuItem) obj;

            String action = radio.getActionCommand();
            ViewMappingsHelper viewMappingsHelper = new ViewMappingsHelper(applet.getDNDFrame());

            if (action.equalsIgnoreCase(MenuBuilder.VIEW_ALL)) {
				viewMappingsHelper.setMappingPaths();
				viewMappingsHelper.showOnlyMappedElements(false);
				frame.getSourceTree().setDraggable(true);
            } else if (action.equalsIgnoreCase(MenuBuilder.VIEW_MAPPED)){
            	viewMappingsHelper.showOnlyMappedElements(true);
            	frame.getSourceTree().setDraggable(false);
            }
            return;
        }

        String name = event.getActionCommand();

        try {
			if (name.equals(MenuBuilder.NEW_MAP))
			    newMap();
			else if (name.equalsIgnoreCase(MenuBuilder.SHOW_INVALID))
			    applet.getDNDFrame().showInvalidMapElements();
            else if (name.equalsIgnoreCase(MenuBuilder.REFRESH))
                refreshMaps();
			else if (name.equalsIgnoreCase(MenuBuilder.EXIT_MAP))
			    exitApplet("exit");
			else if (name.equalsIgnoreCase(MenuBuilder.CLOSE_MAP))
			    applet.getDNDFrame().actionClose("close");

			// Maintain/Add Translation
			else if (name.equalsIgnoreCase(MenuBuilder.TRANSALTION_NEW))
			    showTranslationFrame(null);

			else if (name.equalsIgnoreCase(MenuBuilder.TRANSALTION_MAINTAIN))
			    showTranslationFrame(TranslationModel.NATIVE_SYSTEM);

			else if (name.equalsIgnoreCase(MenuBuilder.TRANSALTION_EXTERNAL)){
			    showTranslationFrame(((JMenuItem)event.getSource()).getName());
			}			    
			
			else if (name.equalsIgnoreCase(MenuBuilder.TRANSFORMATION_NEW))
			    showTransformationFrame();

			else if (name.equalsIgnoreCase(MenuBuilder.SAVEAS_MAP))
			    applet.getDNDFrame().saveMapAs();
			else if (name.equalsIgnoreCase(MenuBuilder.SAVE_MAP))
			    applet.getDNDFrame().actionSave();

			else if (name.equalsIgnoreCase(MenuBuilder.REMAP_SAVE))
			    applet.getDNDFrame().remapSave();
			else if (name.equalsIgnoreCase(MenuBuilder.REMAP_CLOSE))
				 applet.getDNDFrame().closeRemap();

			else if (name.equalsIgnoreCase(MenuBuilder.WINDOWS_STYLE))
			    changeLF(MenuBuilder.WINDOWS_STYLE);
			else if (name.equalsIgnoreCase(MenuBuilder.METAL_STYLE))
			    changeLF(MenuBuilder.METAL_STYLE);
			else if (name.equalsIgnoreCase(MenuBuilder.MOTIF_STYLE))
			    changeLF(MenuBuilder.MOTIF_STYLE);
			else if (name.equalsIgnoreCase(MenuBuilder.ABOUT_HELP))
			    helpAbout();

			else if (name.equalsIgnoreCase(MenuBuilder.ICONS))
			    helpIcons();

			else if (name.equalsIgnoreCase(MenuBuilder.DOCUMENTATION))
			    helpIndex();

			else if (name.equalsIgnoreCase(MenuBuilder.CREATE_ERROR_RULE))
			    PopUpFrames.popupRoolsFrame(frame, null, null, false, RulesPanel.ERROR_RULE_TYPE);

			else if (name.equalsIgnoreCase(MenuBuilder.VIEW_ERROR_RULE))
			{
			    if (!frame.getMap().getErrorRule().isDefault())
			        new MapperHelper(frame).showAppliedRule(null, false);
			    else
			        JOptionPane.showMessageDialog(frame, "NO Error Rule found on Map");
			}
			else if (name.equalsIgnoreCase(MenuBuilder.DELETE_ERROR_RULE))
			{
			    if (!frame.getMap().getErrorRule().isDefault()) {
			        frame.getMap().setErrorRule(null);
			        JOptionPane.showMessageDialog(frame, "Successfuly Deleted Error Rule on Map");
			    }
			    else
			        JOptionPane.showMessageDialog(frame, "NO Error Rule found on Map");
			}
			else if (name.equalsIgnoreCase(MenuBuilder.CUSTOM_RULE))
			    PopUpFrames.popupRoolsFrame(frame, null, null, false, RulesPanel.CUSTOM_TYPE);

			else if (name.equalsIgnoreCase(MenuBuilder.VIEW_EXISTING_RULES))
			    PopUpFrames.popupViewRoolsFrame(frame);
			    
			else if (name.equalsIgnoreCase(MenuBuilder.TRANSFORMATION_VIEW))
			    PopUpFrames.popupViewTransformationsFrame(frame);

			else if (name.equalsIgnoreCase(MenuBuilder.VIEW_EXISTING_FUNCTIONS))
			    PopUpFrames.popupViewFunctionsFrame(frame);

			else if (name.equalsIgnoreCase(MenuBuilder.CREATE_SERVICE_RULE))
			    PopUpFrames.popupRoolsFrame(frame, null, null, false, RulesPanel.SERVICE_RULE_TYPE);

//			else if (name.equalsIgnoreCase(MenuBuilder.MAPS)){
//			    new MapsManagerFrame(frame);
//			} 
            else if (name.equalsIgnoreCase(MenuBuilder.DATA_SOURCE)) {
			    new DataSourceManagerFrame(frame);
			} else if (name.equalsIgnoreCase(MenuBuilder.EXPORT)) {
			    new ExpImpManagerFrame(frame,true);
			} else if (name.equalsIgnoreCase(MenuBuilder.REMAPPER)) {
				DNDFrame dndFrame = this.applet.getDNDFrame();
				dndFrame.openRemapper();
			} else if (name.equalsIgnoreCase(MenuBuilder.IMPORT)) {
				new ExpImpManagerFrame(frame,false);
			} else if (name.equalsIgnoreCase(MenuBuilder.USER)) {
			    new UserManagerFrame(frame);
//			} else if (name.equalsIgnoreCase(MenuBuilder.LOGGING)) {
//			    new LogLevelManagerFrame(frame);
			}
			

        } catch (Exception e) {
        	log.error("", e);
			JOptionPane.showMessageDialog(frame, e.getMessage());
		}
    }

    private void refreshMaps() {
        applet.getDNDFrame().reloadMapsManager();
    }

    /**
     * Method helpAbout.
     */
    private void helpAbout() {
        new HelpAboutPanel(applet);
    }

    /**
     * Method helpIcons.
     */
    private void helpIcons() {
        new HelpIconsPanel(applet);
    }

    /**
     * Method helpIndex.
     */
    private void helpIndex() {
        try {
            //  System.out.println(url);
            applet.getAppletContext().showDocument(
            		new URL(applet.getServerURL() + "help/XMLGatewayUserGuide.pdf"), "_blank");
        } catch (Exception e) {

            JOptionPane.showInternalMessageDialog(
                applet,
                "Help document not found");
        }
    }


    private void newMap() {
        new NewMapDialog(applet.getDNDFrame());
    }

//    private void deleteMap() {
//        new DeleteMapFrame(applet.getDNDFrame());
//    }
//
//    private void openMap() {
//        new OpenMapFrame(applet.getDNDFrame());
//    }

    private void exitApplet(String op) throws Exception
    {
        String title = applet.getDNDFrame().getTitle();
        if (title == null || title.trim().equals(""))
            applet.exit();
        
        int option = applet.getDNDFrame().frameCancel(op);

        // If the user wants to cancel then bail.
        if (option == JOptionPane.CANCEL_OPTION)
            return;

        // If the user wants to save then save.
        if (option == JOptionPane.YES_OPTION)
            applet.getDNDFrame().actionSave();

        XGMap map = applet.getDNDFrame().getMap();

        //release the lock on map in write mode
        if (map != null && (map.getLockStatus() != null) && map.getLockStatus().equals(XGMap.RW_LOCK)) {
            List<String> sendList = new ArrayList<String>();

            sendList.add("MAP-UNLOCK");
            sendList.add(map.getLabel());

            HttpObjectComm.postObject(
                applet.getServerURL() + "servlet/MapAuthenticationServlet",
                sendList,
                false);
            // Exit the applet.
        }
        applet.exit();
    }

    private void showTranslationFrame(String selectedSystem) throws Exception {
        MaintainTranslationDialog mtd = new MaintainTranslationDialog(applet
                .getDNDFrame());
        if (selectedSystem == null) mtd.showNewFrame();
        else mtd.showMaintainFrame(selectedSystem);
    }
    
    private void showTransformationFrame() {
        if( PopUpFrames.checkForExistingTransformationsBuilder(applet.getDNDFrame()) ){
            JOptionPane.showInternalMessageDialog(applet.getDNDFrame(),
                    "You already have a TransformationBuilder Open\nPlease close it before you can open a new one");
            return;            
        }
        ActionSearch.disposeSearchFrame(this.applet.getDNDFrame());   
        NewTransformationFrame transFrame =
            new NewTransformationFrame(applet.getDNDFrame());
        applet.getDesktopPane().add(transFrame, Integer.valueOf(2));
        transFrame.setSplitLocations();
        transFrame.toFront();
        try {
            transFrame.setSelected(true);
            transFrame.setSplitLocations();
        } catch (Exception e) {
        	log.error("", e);
        }
    }

    private void changeLF(String cmd) {
        //      System.out.println("String " + cmd);
        try {
            if (cmd.equals(MenuBuilder.METAL_STYLE)) {
                //              System.out.println("Metal");
                MetalLookAndFeel metalLF = new MetalLookAndFeel();
                UIManager.setLookAndFeel(metalLF);
            } else if (cmd.equals(MenuBuilder.WINDOWS_STYLE)) {
                //              System.out.println("windows");
                UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName());
            } else {
                //              System.out.println("Motif look");
                UIManager.setLookAndFeel(
                    "com.sun.java.swing.plaf.motif.MotifLookAndFeel");
            }
            SwingUtilities.updateComponentTreeUI(applet);
            SwingUtilities.updateComponentTreeUI(
                applet.getDNDFrame().getSourceTree());
            applet.getDNDFrame().getSourceTree().setCellRenderer(new XGTreeCellRenderer());
            SwingUtilities.updateComponentTreeUI(
                applet.getDNDFrame().getTargetTree());
            applet.getDNDFrame().getTargetTree().setCellRenderer(new XGTreeCellRenderer());

        } catch (Exception e) {
        	log.error("", e);
        }
    }
}
