/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.clientutils;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.Window;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.swing.JTabbedPane;
import javax.swing.UIManager;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.DataSource;
import com.csc.fsg.life.xg.dbtable.Function;
import com.csc.fsg.life.xg.dbtable.MapElement;
import com.csc.fsg.life.xg.dbtable.MapElementSourcePath;
import com.csc.fsg.life.xg.dbtable.Rule;
import com.csc.fsg.life.xg.dbtable.XGMap;

/**
 * This class contains all static UI utility methods. Non-Instantiable
 */
public final class Utils {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	private Utils() {
		super();
	}

	/**
	 * Creates a tabbed pane with tab placement specified by the argument.
	 *
	 * @param tabPlacement the tab placement
	 *
	 * @return the j tabbed pane
	 */
	public static JTabbedPane createTabbedPane(int tabPlacement) {
		switch (tabPlacement) {
		case JTabbedPane.LEFT:
		case JTabbedPane.BOTTOM:
		case JTabbedPane.RIGHT:
			Object textIconGap = UIManager.get("TabbedPane.textIconGap");
			Insets tabInsets = UIManager.getInsets("TabbedPane.tabInsets");
			UIManager.put("TabbedPane.textIconGap", Integer.valueOf(1));
			UIManager.put("TabbedPane.tabInsets", new Insets(tabInsets.left, tabInsets.top, tabInsets.right, tabInsets.bottom));
			JTabbedPane tabPane = new JTabbedPane(tabPlacement);
			UIManager.put("TabbedPane.textIconGap", textIconGap);
			UIManager.put("TabbedPane.tabInsets", tabInsets);
			return tabPane;
		default:
			return new JTabbedPane(tabPlacement);
		}
	}

	/**
	 * Gets the parent group.
	 *
	 * @param path the path
	 *
	 * @return the parent group. Returns empty string if group parent is not found
	 */
	public static String getParentGroup(String path) {

		int lBrace = path.lastIndexOf("(");
		int rBrace = path.lastIndexOf(")");

		if (lBrace != -1 && rBrace != -1) {
			if (lBrace < rBrace) {
				String occrNbr = path.substring(lBrace + 1, rBrace);
				try {
					Integer.parseInt(occrNbr.trim());
				} catch (Exception e) {
					return "";
				}
			}
		}
		return path.substring(0, rBrace + 1);
	}

	/**
	 * Prints the map.
	 *
	 * @param map the map
	 */
	public static void printMap(XGMap map) {

		log.info("Map name : " + map.getLabel());
		log.info("Virtual Root : " + map.getVirtualRoot());

		List<DataSource> srcDataList = map.getSrcDataSources();
		if (srcDataList != null) {
			log.info("Source Details :");
			for (int i = 0; i < srcDataList.size(); i++) {
				DataSource src = srcDataList.get(i);
				log.info(src);
			}
		}

		// DataSource trg = map.getTarget();
		List<DataSource> trgDataList = map.getTrgDataSources();
		if (trgDataList != null) {
			log.info("Target Details :");
			for (int i = 0; i < trgDataList.size(); i++) {
				DataSource trg = trgDataList.get(i);
				log.info(trg);
			}
		}

		log.info("Map Elements :");
		Map<String, MapElement> hash = map.getMapElems();
		int iteration = 0;
		Iterator<String> iter = hash.keySet().iterator();
		while (iter.hasNext()) {
			iteration++;
			log.info("\tElement " + iteration + "\n\n");
			MapElement me = hash.get(iter.next());

			log.info("\tTargetElemnt::\t" + me.getTargetPath());
			log.info("\tOccur-specific \t" + me.isOccursSpecific());
			log.info("\tPrimaryPath \t" + me.getPrimaryPath());
			log.info("\tSourceElements:: ");
			List<MapElementSourcePath> srcList = me.getSrcElements();
			for (int k = 0; k < srcList.size(); k++) {
				MapElementSourcePath srcPath = srcList.get(k);
				log.info("\t\tSourcePath::" + srcPath.getSourcePath());
				log.info("\t\tType::" + srcPath.getType());
				Rule r = srcPath.getRule();
				if (r != null)
					log.info("\t\tRule::" + r.getName());
				Function f = srcPath.getFunction();
				if (f != null)
					log.info("\t\tFunction::" + f.getName());

			}
			log.info("\tRule ");
			Rule r = me.getRule();
			if (r == null)
				log.info("\t\tNo Rule ");
			else {
				log.info("\tRule Name::" + r.getName());
				log.info("\tClass Path for Serialized doc::" + r.getHandlerClassName());
				log.info("\tJava Class::" + r.getExpression());
				log.info("\tType::" + r.getType());
				log.info("\tRule Type::" + r.getRuleLevel());
				log.info("\tisComplex::" + r.isComplex());
			}
			log.info("\tFunction ");
			Function f = me.getFunction();
			if (f == null)
				log.info("\t\tNo Function ");
			else {
				log.info("\tFunction Name::" + f.getName());
				log.info("\tClass Path for Serialized doc::" + f.getHandlerClassName());
				log.info("\tJava Class::" + f.getExpression());
				log.info("\tType::" + f.getType());
				log.info("\tFunction Type::" + f.getRuleLevel());
				log.info("\tisComplex::" + f.isComplex());
			}
		}
	}

	/**
	 * Centers the component relative to the parent component. Use this for
	 * internal frames.For Dialogs and windows use it's own method
	 * <b>setLocationRelativeTo</b>
	 *
	 * @param componentToBeCentered the component to be centered
	 * @param parentComponent the parent component
	 */
	public static void centerComponent(Component componentToBeCentered, Component parentComponent) {
		if (componentToBeCentered == null) {
			return;
		}
		int xPosition = 0;
		int yPosition = 0;
		if (parentComponent == null) {
			Dimension parentSize = Toolkit.getDefaultToolkit().getScreenSize();
			xPosition = Math.max(0, (parentSize.width - componentToBeCentered.getWidth()) / 2);
			yPosition = Math.max(0, (parentSize.height - componentToBeCentered.getHeight()) / 2);
		} else {
			// call getWidth() and getHeight() instead of width and height to avoid heap allocations.
			xPosition = Math.max(0, (parentComponent.getWidth() - componentToBeCentered.getWidth()) / 2);
			yPosition = Math.max(0, (parentComponent.getHeight() - componentToBeCentered.getHeight()) / 2);
		}
		componentToBeCentered.setLocation(xPosition, yPosition);
	}

	/**
	 * Sets the size relative to the parent and centers the component with
	 * respect to the parent. If the component is instance of <b>Window</b>
	 * then <b>setLocationRelativeTo</b> is used to center the component.
	 *
	 * @param componentToBeSized the component to be sized
	 * @param parentComponent the parent component to be used for setting the
	 *            size
	 * @param xFreeSpace horizontal space to be left. half (2) or one-fourth(4)
	 *            or one-eight (8) etc...
	 * @param yFreeSpace the leave Y-Axis space by half (2) or quarter(4) or
	 *            one-eight (8) etc...
	 * @param center center the component with respect to the parent.
	 */
	public static void setRelativeSize(Component componentToBeSized,
			Component parentComponent, double xFreeSpace, double yFreeSpace) {
		if (componentToBeSized == null) {
			return;
		}
		if (xFreeSpace <= 1) {
			xFreeSpace = 2;
		}
		if (yFreeSpace <= 1) {
			yFreeSpace = 2;
		}
		int parentWidth = 0;
		int parentHeight = 0;

		if (parentComponent == null) {
			Dimension parentSize = Toolkit.getDefaultToolkit().getScreenSize();
			parentWidth = parentSize.width;
			parentHeight = parentSize.height;
		} else {
			// call getWidth() and getHeight() instead of width and height to avoid heap allocations.
			parentWidth = parentComponent.getWidth();
			parentHeight = parentComponent.getHeight();
		}
		final int width = (int) (parentWidth - (parentWidth / xFreeSpace));
		final int height = (int) (parentHeight - (parentHeight / yFreeSpace));
		componentToBeSized.setSize(width, height);

		// center the component with respect to the parent
		if (componentToBeSized instanceof Window) {
			((Window)componentToBeSized).setLocationRelativeTo(parentComponent);
		} else {
			final int xPosition = Math.max(0, (parentWidth - width) / 2);
			final int yPosition = Math.max(0, (parentHeight - height) / 2);
			componentToBeSized.setLocation(xPosition, yPosition);
		}
	}
}
