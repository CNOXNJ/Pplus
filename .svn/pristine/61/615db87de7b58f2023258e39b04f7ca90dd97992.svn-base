/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi;

/**
 * Insert the type's description here. Creation date: (03/28/2001 11:00:04 AM)
 * 
 * @author: Carl Ericksen
 */

public class WIZJSplitPane extends javax.swing.JSplitPane {

	/**
	 * Bound property for weight.
	 * 
	 * @since 1.3.
	 */

	public final static String RESIZE_WEIGHT_PROPERTY = "resizeWeight";

	/**
	 * How to distribute extra space.
	 */

	private double resizeWeight;

	/**
	 * WIZJSplitPane constructor comment.
	 */

	public WIZJSplitPane() {
		super();
	}

	/**
	 * WIZJSplitPane constructor comment.
	 * 
	 * @param newOrientation
	 *            int
	 */

	public WIZJSplitPane(int newOrientation) {
		super(newOrientation);
	}

	/**
	 * WIZJSplitPane constructor comment.
	 * 
	 * @param newOrientation
	 *            int
	 * @param newLeftComponent
	 *            java.awt.Component
	 * @param newRightComponent
	 *            java.awt.Component
	 */

	public WIZJSplitPane(int newOrientation,
	        java.awt.Component newLeftComponent,
	        java.awt.Component newRightComponent) {
		super(newOrientation, newLeftComponent, newRightComponent);
	}

	/**
	 * WIZJSplitPane constructor comment.
	 * 
	 * @param newOrientation
	 *            int
	 * @param newContinuousLayout
	 *            boolean
	 */

	public WIZJSplitPane(int newOrientation, boolean newContinuousLayout) {
		super(newOrientation, newContinuousLayout);
	}

	/**
	 * WIZJSplitPane constructor comment.
	 * 
	 * @param newOrientation
	 *            int
	 * @param newContinuousLayout
	 *            boolean
	 * @param newLeftComponent
	 *            java.awt.Component
	 * @param newRightComponent
	 *            java.awt.Component
	 */

	public WIZJSplitPane(int newOrientation, boolean newContinuousLayout,
	        java.awt.Component newLeftComponent,
	        java.awt.Component newRightComponent) {

		super(newOrientation, newContinuousLayout, newLeftComponent,
		        newRightComponent);
	}

	/**
	 * Specifies how to distribute extra space when the size of the split pane
	 * changes. A value of 0, the default, indicates the right/bottom component
	 * gets all the extra space (the left/top component acts fixed), where as a
	 * value of 1 specifies the left/top component gets all the extra space (the
	 * right/bottom component acts fixed). Specifically, the left/top component
	 * gets (weight * diff) extra space and the right/bottom component gets (1 -
	 * weight) * diff extra space.
	 * 
	 * @param value
	 *            as described above
	 * @since 1.3
	 * @beaninfo bound: true description: Specifies how to distribute extra
	 *           space when the split pane resizes.
	 */

	public void setResizeWeight(double value) {

		if ((value < 0) || (value > 1)) {
			throw new IllegalArgumentException(
			        "JSplitPane weight must be between 0 and 1");
		}
		double oldWeight = resizeWeight;

		resizeWeight = value;
		firePropertyChange(RESIZE_WEIGHT_PROPERTY, oldWeight, value);
	}
}
