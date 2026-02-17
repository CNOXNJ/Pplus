/*
 * Technical Enhancement #T0107 (Re-Mapper)
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui;

import java.applet.AppletContext;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ContainerAdapter;
import java.awt.event.ContainerEvent;
import java.beans.PropertyVetoException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Properties;

import javax.swing.ImageIcon;
import javax.swing.JApplet;
import javax.swing.JDesktopPane;
import javax.swing.JInternalFrame;
import javax.swing.JOptionPane;
import javax.swing.LookAndFeel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.plaf.metal.MetalLookAndFeel;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.UserData;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpStreamComm;
import com.csc.fsg.life.xg.tablemodels.ManagerRow;
import com.csc.fsg.life.xg.ui.clientutils.WaitCursor;
import com.csc.fsg.life.xg.ui.manage.DataSourceManagerFrame;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;

public class XGApplet extends JApplet {

	private static final long serialVersionUID = 7705296592169231616L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	private boolean application;
	private String serverURL;
	private JDesktopPane desktop;
	private DNDFrame dndFrame;
	private ImageIcon cscLogo;
	private WaitCursor waitCursor;
	private LookAndFeel lookAndFeel;
	private URL appletCodeBase = null;
	private Properties appletParams = new Properties();

	// Map Data source add, udpate fields
	private ManagerRow dataSourceRow;
	private boolean isDataSourceUpdate;
	private DataSourceManagerFrame dsManagerFrame;

	private UserData userData;

	public XGApplet() {
		super();
	}

	/**
	 * @param application Indicates it is an application
	 * @param docBaseUrl ex., http://cscappehc005:9080/xgWeb/jsp
	 */
	public XGApplet(boolean application, URL docBaseUrl) {
		super();
		this.application = application;
		this.appletCodeBase = docBaseUrl;
	}

	@Override
	public void start() {

		try {
			lookAndFeel = new XGLookAndFeel();
			UIManager.setLookAndFeel(lookAndFeel);

			SwingUtilities.updateComponentTreeUI(this);
		} catch (Exception e) {
		}
	}

	@Override
	public void init() {

		try {
			javax.swing.SwingUtilities.invokeAndWait(new Runnable() {

				public void run() {

					initialize();
					SwingUtilities.updateComponentTreeUI(XGApplet.this);
				}
			});
		} catch (Exception e) {
			log.error("initialize() didn't successfully complete", e);
		}
	}

	public void initialize() {

		// Build the UI.
		initComponents();
	}

	protected void initComponents() {
		desktop = new JDesktopPane();
		serverURL = buildServerUrl();
		waitCursor = new WaitCursor(getGlassPane());
		setAppletProperties();
		setDesktoppaneProperties();
		loadImages();
		initDNDFrame();
	}

	public JDesktopPane getDesktopPane() {

		return desktop;
	}

	protected void setDesktoppaneProperties() {

		desktop.setAutoscrolls(true);
		desktop.setForeground(Color.white);
		desktop.setBackground(Color.lightGray);
		desktop.setOpaque(true);
		desktop.setBounds(getBounds());
		desktop.setSize(getSize());
		desktop.addContainerListener(new ContainerAdapter() {

			@Override
			public void componentAdded(ContainerEvent ce) {

				Component desktopChild = ce.getChild();
				if (desktopChild instanceof JInternalFrame) {
					try {
						((JInternalFrame) desktopChild).setSelected(true);
					} catch (Exception e) {
					}
				}
			}

			@Override
			public void componentRemoved(ContainerEvent ce) {

				if (desktop.getAllFrames().length == 1) {
					try {
						dndFrame.setSelected(true);
					} catch (Exception e) {
					}
				}
			}
		});
	}

	protected void setAppletProperties() {

		getContentPane().setBackground(Color.lightGray);
		getContentPane().setVisible(true);
		getContentPane().add(desktop, BorderLayout.CENTER);
		setForeground(Color.black);
		setBackground(Color.lightGray);
	}

	private void initDNDFrame() {

		dndFrame = new DNDFrame(this);
		desktop.add(dndFrame);
		try {
			Dimension d = new Dimension(desktop.getSize().width, desktop
					.getSize().height - 35);

			dndFrame.setSize(d);
			dndFrame.setMaximum(true);
			// dndFrame.setSplitPaneLocation();
			dndFrame.setSelected(true);
			dndFrame.updateUI();
		} catch (PropertyVetoException pve) {
			log.error("", pve);
		}
	}

	public Dimension getScreenSize() {
		Dimension size = getSize();
		return size;
	}

	public ImageIcon getCscIcon() {

		return cscLogo;
	}

	public DNDFrame getDNDFrame() {

		return dndFrame;
	}

	protected String buildServerUrl() {

		if (!application)
			appletCodeBase = super.getDocumentBase();

		String contextPath = getParameter("context-path", "/xg");
		int port = appletCodeBase.getPort();

		StringBuffer sb = new StringBuffer(160);

		sb.append(appletCodeBase.getProtocol());
		sb.append("://");
		sb.append(appletCodeBase.getHost());

		if (port != -1) {
			sb.append(":");
			sb.append(port);
		}

		sb.append(contextPath);
		sb.append("/");

		return sb.toString();
	}

	public String getServerURL() {

		return serverURL;
	}

	public HttpStreamComm getHttpStreamComm() {

		return new HttpStreamComm(waitCursor, serverURL, null);
	}

	protected String getParameter(String key, String defaultValue) {

		String value = getParameter(key);

		if (value == null) {
			value = defaultValue;
		}

		return value;
	}

	@Override
	public String getParameter(String key) {

		if (application) {
			try {
				return appletParams.getProperty(key);
			} catch (Exception ex) {
				return null;
			}
		}
		return super.getParameter(key);
	}

	protected void loadImages() {

		ClassLoader classLoader = getClass().getClassLoader();
		cscLogo = new ImageIcon(classLoader
				.getResource("com/csc/fsg/life/xg/ui/images/sm-logo.gif"));
	}

	public void setProperty(String paramName, String paramValue) {
		appletParams.put(paramName, paramValue);
	}

	@Override
	public AppletContext getAppletContext() {

		if (application) {
			return new XGAppletContext(this);
		}
		return super.getAppletContext();
	}

	public void exit() {

		if (application)
			System.exit(0);
		else {
			try {
				getAppletContext().showDocument(new URL(getServerURL()));
			} catch (MalformedURLException x) {
			}
		}
	}

	public WaitCursor getWaitCursor() {

		return waitCursor;
	}

	public LookAndFeel getLookAndFeel() {

		return lookAndFeel;
	}

	public void setLookAndFeel(MetalLookAndFeel lookAndFeel) {

		this.lookAndFeel = lookAndFeel;
	}

	public void setDataSource(ManagerRow dataSourceRow) {

		this.dataSourceRow = dataSourceRow;
	}

	public ManagerRow getDataSource() {

		return dataSourceRow;
	}

	/**
	 * @return the isDataSourceUpdate
	 */
	public boolean isDataSourceUpdate() {

		return isDataSourceUpdate;
	}

	/**
	 * @param isDataSourceUpdate
	 *            the isDataSourceUpdate to set
	 */
	public void setDataSourceUpdate(boolean isDataSourceUpdate) {

		this.isDataSourceUpdate = isDataSourceUpdate;
	}

	public void setDataSourceManager(DataSourceManagerFrame dsManagerFrame) {
		this.dsManagerFrame = dsManagerFrame;
	}

	public void updateDataSourceManager() {
		dsManagerFrame.loadData();
		if (isDataSourceUpdate) {
			isDataSourceUpdate = false;
			dataSourceRow = null;
			JOptionPane.showMessageDialog(dsManagerFrame.getDsManagerFrame(),
					"DataSource has been updated successfully.");
		} else {
			JOptionPane.showMessageDialog(dsManagerFrame.getDsManagerFrame(),
					"DataSource has been added successfully.");
		}
	}

	/**
	 * @return the user
	 */
	public String getUser() {

		return userData.getUsername();
	}

	public String getEnvironment() {

		return userData.getEnvironment();
	}

	public void setUserData(UserData userData) {
		this.userData = userData;
	}
	public boolean hasUpdateAuthority() {
		return userData.hasUpdateAuth();
	}
}
