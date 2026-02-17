/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.clientutils;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;

public class MemUsage extends JPanel {

	private static final long serialVersionUID = -7779385728410701067L;
	protected static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	boolean isFree = false;
	Runtime runtime = null;
	JProgressBar jpb = null;

	public MemUsage(boolean free) {
		this.isFree = free;
		runtime = Runtime.getRuntime();
		long maxMemory = runtime.totalMemory();
		//		log.info("Max Memory "+maxMemory);
		jpb = new JProgressBar(0, (int)maxMemory);

		jpb.setBorderPainted(true);
		jpb.setStringPainted(true);
		if (isFree)
			add(new JLabel("Free Memory "));
		else
			add(new JLabel("Used Memory "));
		add(jpb);
		start();
	}
	public void start() {
		new MyThread(this).start();
	}

	public static void main(String args[]) {
		JFrame jf = new JFrame();
		MemUsage mu = new MemUsage(true);
		MemUsage mu1 = new MemUsage(false);
		jf.getContentPane().add(mu, BorderLayout.NORTH);
		jf.getContentPane().add(mu1, BorderLayout.SOUTH);
		jf.setSize(200, 150);
		Utils.centerComponent(jf, null);
		jf.setVisible(true);
	}

	public static int getCurrentUsedMemory() {
		Runtime rt = Runtime.getRuntime();
		long tot = (int) rt.totalMemory();
		long free = (int) rt.freeMemory();

		int used = (int)(tot - free);

		return used;
	}
	public void print() {
		Runtime rt = Runtime.getRuntime();
		long tot = (int) rt.totalMemory();
		long free = (int) rt.freeMemory();
		int used = (int) (tot - free);

		if (isFree)
			log.info("FREE MEMORY");
		else
			log.info("USED MEMORY");
		log.info("total " + tot);
		log.info("free " + free);
		log.info("used " + used);

	}

	public static int getMegVal(long nBytes) {
		long kb = nBytes / 1024;
		long mb = kb / 1024;
		return (int) mb;
	}

}

class MyThread extends Thread {
	private int val = 0;
	private MemUsage jf;
	MyThread(MemUsage jf) {
		this.jf = jf;
	}
	public void run() {
		while (true) {
			jf.jpb.setMaximum((int) jf.runtime.totalMemory());
			if (!jf.isFree)
				val = MemUsage.getCurrentUsedMemory();
			else
				val = (int) jf.runtime.freeMemory();

			jf.jpb.setValue(val);
			jf.validate();

			try {
				Thread.sleep(1000);
			} catch (Exception e) {
				MemUsage.log.error(e.getMessage());
			}
		}
	}
}
