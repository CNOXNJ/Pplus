package com.csc.fsg.life.xg.ui;

import java.awt.BorderLayout;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.net.MalformedURLException;
import java.net.URL;

import javax.swing.JFrame;

import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.mapper.OpenMapHelper;

public class XGAppletTester {

	/**
	 * @param args args[0] : Applet code base on the target server.<br>
	 *        args[1] : MapName(optional). <br>
	 */
	public static void main(String[] args) {

		XGApplet xgApplet = null;
		try {
			xgApplet = new XGApplet(true, new URL(args[0]));
		} catch (MalformedURLException e1) {
			e1.printStackTrace();
			System.exit(0);
		}

		xgApplet.setProperty("RuntimeURL", "http://localhost:9080/lifews");

		JFrame xgFrame = new JFrame();

		xgFrame.addWindowListener(new WindowAdapter() {

			public void windowClosing(WindowEvent we) {

				System.exit(0);
			}
		});
		xgFrame.setTitle("XMLGateway Designer");

		xgFrame.getContentPane().add(xgApplet, BorderLayout.CENTER);
		xgApplet.init();
		xgApplet.start();

		xgFrame.addComponentListener(new ComponentAdapter() {
			  public void componentResized(ComponentEvent event) {
				  JFrame frame = (JFrame) event.getSource();
			    frame.setSize(
			      Math.max(800, frame.getWidth()),
			      Math.max(600, frame.getHeight()));
			  }
			});

		xgFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
		xgFrame.setLocationRelativeTo(null);
		xgFrame.setLocationByPlatform(true);
		try {
			xgFrame.setVisible(true);		
			DNDFrame dnFrame = xgApplet.getDNDFrame();
			dnFrame.setSelected(true);
			if (args.length > 1){
				// Open map if requested
				OpenMapHelper mapHelper = new OpenMapHelper(dnFrame);
				mapHelper.openMap(args[1]);
			}
		} catch (Throwable e) {
		}
	}
}
