package com.csc.fsg.life.pw.client.mdi;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;
import java.beans.*;
import java.awt.AWTEvent;
import java.awt.ActiveEvent;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.KeyboardFocusManager;
import java.awt.MenuComponent;
import java.awt.event.MouseEvent;
import javax.swing.JInternalFrame;
import javax.swing.SwingUtilities;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.util.ImageLoader;

/* Modifications: ENH961 */
//ENH961 - added class

public class ModalInternalFrame extends JInternalFrame {

	private Component oldGlass = null;
	private JPanel glass = null;
	private JRootPane rootPane = null;
	private Component focusComponent = null;
	private JButton defaultButton = null;
	
	public ModalInternalFrame(String title, JRootPane 
			rootPane, Component desktop, JComponent pane) {
		this(title, rootPane, desktop, pane, null, null);
	}

	public ModalInternalFrame(String title, JRootPane 
			rootPane, Component desktop, JComponent pane,
			Component focusComponent, JButton defaultButton) {
		super(title);
		this.rootPane = rootPane;
		this.focusComponent = focusComponent;
		this.defaultButton = defaultButton;
		
		// create opaque glass pane
		glass = new JPanel(null);	// need null layout manager so frame move works
		glass.setOpaque(false);

		// Attach mouse listeners
		MouseInputAdapter adapter = new MouseInputAdapter(){};
		glass.addMouseListener(adapter);
		glass.addMouseMotionListener(adapter);

		// Add in option pane
		getContentPane().add(pane, BorderLayout.CENTER);

		// Define close behavior
		PropertyChangeListener pcl = 
			new PropertyChangeListener() {
			public void propertyChange(PropertyChangeEvent 
					event) {
				if (isVisible() && 
						(event.getPropertyName().equals(
								JOptionPane.VALUE_PROPERTY) ||
								event.getPropertyName().equals(
										JOptionPane.INPUT_VALUE_PROPERTY))) {
					try {
						setClosed(true);
					} catch (PropertyVetoException ignored) {
					}
					ModalInternalFrame.this.setVisible(false);
					glass.setVisible(false);
				}
			}
		};
		pane.addPropertyChangeListener(pcl);

		// Change frame border
		putClientProperty("JInternalFrame.frameType", "optionDialog");

	    // Center frame
	    Dimension size = getPreferredSize();
		Dimension rootSize = ProductWizardApplet.getInstance().getSize();
	    setBounds((rootSize.width - size.width) / 2,
	              (rootSize.height - size.height) / 2,
	               size.width, size.height); 
		
		//desktop.validate(); 
		
		// Change glass pane to our panel
		oldGlass = rootPane.getGlassPane();
		rootPane.setGlassPane(glass);

		// Show glass pane, then modal dialog
		glass.setVisible(true);

		// Add modal internal frame to glass pane
		glass.add(this);

		setFrameIcon(ImageLoader.getFrameIcon());
		setResizable(false);
	}

	public void setVisible(boolean value) {
		super.setVisible(value);
		if (value) {
			// Change glass pane to our panel
			rootPane.setGlassPane(glass);

			// Show glass pane, then modal dialog
			glass.setVisible(true);

			if ( defaultButton != null )
				rootPane.setDefaultButton(defaultButton);
			if ( focusComponent != null )
				focusComponent.requestFocusInWindow();
			
			startModal();
		} else {
			if ( rootPane != null && oldGlass != null )
				rootPane.setGlassPane(oldGlass);
			if ( glass != null )
				glass.setVisible(false);
			stopModal();
		}
	}

	private synchronized void startModal() {
		try {
			if (SwingUtilities.isEventDispatchThread()) {
				EventQueue theQueue = 
					getToolkit().getSystemEventQueue();
				boolean setFocus = false;
				while (isVisible()) {
					AWTEvent event = theQueue.getNextEvent();
					Object source = event.getSource();
					if (event instanceof ActiveEvent) {
						((ActiveEvent)event).dispatch();
					} else if (source instanceof Component) {
						((Component)source).dispatchEvent(
								event);
					} else if (source instanceof MenuComponent) {
						((MenuComponent)source).dispatchEvent(
								event);
					} else {
						System.err.println(
								"Unable to dispatch: " + event);
					}
					if ( !setFocus && (focusComponent != null) ) {
						focusComponent.requestFocus();
						KeyboardFocusManager manager = KeyboardFocusManager.getCurrentKeyboardFocusManager();
						Component owner = manager.getFocusOwner();
						if ( owner != null && (owner == focusComponent) ) {
							setFocus = true;
						}
		            }
				}
			} else {
				while (isVisible()) {
					wait();
				}
			}
		} catch (InterruptedException ignored) {
		}
	}

	private synchronized void stopModal() {
		notifyAll();
	}
}

