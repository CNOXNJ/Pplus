package com.csc.fsg.life.pw.client.util;

import java.awt.Dimension;
import java.awt.Point;

import javax.swing.Icon;
import javax.swing.JOptionPane;
import javax.swing.JPopupMenu;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.mdi.ModalInternalFrame;

/* Modifications: ENH961, WMABASEIXI-3501 */
// ENH961 - added class
// WMABASEIXI-3501 - add message type and icon to yesNo and yesNoCancel

/**
 * Provide static methods to replace use of JOptionPane methods.
 * 
 * Needed because JOptionPane methods use JDialog, and JDialogs
 * show applet warning when displayed.
 */
public class CscModalDialog {
    public static final int OPTION_YES = 1;
    public static final int OPTION_NO = 2;
    public static final int OPTION_CANCEL = 3;
    public static final int OPTION_OK = 4;

    public static final int  ERROR_MESSAGE = 0;
    public static final int  INFORMATION_MESSAGE = 1;
    public static final int  WARNING_MESSAGE = 2;
    public static final int  QUESTION_MESSAGE = 3;

    public static void showInfo(String message, String title) {
    	showDialog(message, title, INFORMATION_MESSAGE);
	}

    public static void showWarning(String message, String title) {
    	showDialog(message, title, WARNING_MESSAGE);
	}

	public static void showError(String message, String title) {
    	showDialog(message, title, ERROR_MESSAGE);
	}

	public static int askYesNo(String question, String title, int type) {
		return showYesNoCancel(question, title, false, null, null, type);
	}

	public static int askYesNoCancel(String question, String title, int type) {
		return askYesNoCancel(question, title, null, null, type);
	}

	public static int askYesNoCancel(String question, String title,
			Object[] options, Object initialValue, int type) {
		return showYesNoCancel(question, title, true, options, initialValue, type);
	}

	public static String selectOne(String message, String title,
			Object[] possibleValues, Object initialValue) {

		SelectOneDialog dlg = new SelectOneDialog(ProductWizardApplet.getInstance(),
				title, "", possibleValues);
		dlg.setVisible(true);
		return dlg.getUserResponse();
		/*
		boolean defaultLightWeightPopup = JPopupMenu.getDefaultLightWeightPopupEnabled();
		JPopupMenu.setDefaultLightWeightPopupEnabled(false);
		JOptionPane optionPane = new JOptionPane(message, JOptionPane.PLAIN_MESSAGE,
        		JOptionPane.OK_CANCEL_OPTION,
        		null, null, null);
		optionPane.setWantsInput(true);
		optionPane.setSelectionValues(possibleValues);
		optionPane.setInitialSelectionValue(initialValue);

        ModalInternalFrame modalFrame = new ModalInternalFrame(title, 
        		ProductWizardApplet.getInstance().getRootPane(),
        		ProductWizardApplet.getInstance().getDesktopPane(), optionPane);
        modalFrame.setVisible(true);
		JPopupMenu.setDefaultLightWeightPopupEnabled(defaultLightWeightPopup);

		if ( optionPane.getValue() instanceof Integer ) {
			if ( ((Integer)optionPane.getValue()).intValue() == JOptionPane.OK_OPTION )
				return (String)optionPane.getInputValue();
		}
        return null;
        */
	}
	
	public static void sessionExpired() {
    	showDialog("Session expired. Please login again.", "Session Expired", ERROR_MESSAGE);
    	ProductWizardApplet.getInstance().sendtoLogin();
	}

	
	public static void handleErrorResponse(int rc, HttpComm httpComm, String title){
		handleErrorResponse(rc,httpComm, httpComm.getMessage(), title);
	}

	public static void handleErrorResponse(int rc, HttpComm httpComm, String message, String title){
		if ((rc == 500)	&& httpComm.getMessage().equals(HttpComm.SESSION_EXPIRED_ERROR_HEADER)) {
			sessionExpired();
		} else {
			showError(message,title);
		}
	}

	private static void showDialog(String message, String title, int type) {
		Icon icon;
		
		switch (type) {
		case INFORMATION_MESSAGE:
			icon = ImageLoader.INFORMATION_DIALOG_ICON;
			break;
		case ERROR_MESSAGE:
			icon = ImageLoader.ERROR_DIALOG_ICON;
			break;
		case WARNING_MESSAGE:
			icon = ImageLoader.WARNING_DIALOG_ICON;
			break;
		case QUESTION_MESSAGE:
			//icon = ImageLoader.INPUT_DIALOG_ICON;
			icon = ImageLoader.getFrameIcon();
			break;
		default:
			icon = ImageLoader.getFrameIcon();
		}
		CscDialog resultsDlg = new CscDialog(title, ProductWizardApplet.getInstance());
		resultsDlg.setFrameIcon(icon);
		// WMABASEIXI-4652 - check for null message
		if ( message == null || message.trim().length() == 0 )
			message = "Internal application error";
		resultsDlg.addInformation(message);
		resultsDlg.show();
	}

	private static int showYesNoCancel(String question, String title, boolean showCancel,
			Object[] options, Object initialValue, int type) {
		Icon icon;		
		switch (type) {
		case INFORMATION_MESSAGE:
			icon = ImageLoader.INFORMATION_DIALOG_ICON;
			break;
		case ERROR_MESSAGE:
			icon = ImageLoader.ERROR_DIALOG_ICON;
			break;
		case WARNING_MESSAGE:
			icon = ImageLoader.WARNING_DIALOG_ICON;
			break;
		case QUESTION_MESSAGE:
			//icon = ImageLoader.INPUT_DIALOG_ICON;
			icon = ImageLoader.getFrameIcon();
			break;
		default:
			icon = ImageLoader.getFrameIcon();
		}

		int messageType = (showCancel) ? JOptionPane.YES_NO_CANCEL_OPTION : JOptionPane.YES_NO_OPTION;
        JOptionPane optionPane = new JOptionPane(
                question, JOptionPane.QUESTION_MESSAGE, 
                messageType, null, options, initialValue);

        if ( options != null ) {
    		optionPane.setInitialValue(initialValue);
    		optionPane.selectInitialValue();
        }
        
        ModalInternalFrame modalFrame = new ModalInternalFrame(title, 
        		ProductWizardApplet.getInstance().getRootPane(),
        		ProductWizardApplet.getInstance().getDesktopPane(), optionPane);
        modalFrame.setFrameIcon(icon);
        modalFrame.setVisible(true);

        Object value = optionPane.getValue();
        if ( value == null )
            return OPTION_CANCEL;
        if ( options == null ) {
	        if ( value instanceof Integer ) {
	        	switch ( ((Integer)value).intValue() ) {
	        	case JOptionPane.YES_OPTION:
	        		return OPTION_YES;
	        	case JOptionPane.NO_OPTION:
	        		return OPTION_NO;
	        	default:
	        		return OPTION_CANCEL;
	        	}
	        }
	
			return OPTION_CANCEL;
        }
        
        if ( value.equals(options[0]) )
        	return OPTION_YES;
        if ( value.equals(options[1]) )
        	return OPTION_NO;
        return OPTION_CANCEL;
	}
}
