package com.csc.fsg.life.pw.client.mdi;

import java.awt.Component;
import java.awt.Point;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.SwingConstants;
import javax.swing.JViewport;
import javax.swing.BoxLayout;
import javax.swing.plaf.basic.BasicArrowButton;

/* Modifications: T0111 */

/**
 * ScrollingBar provides a scrolling environment for a toolbar. Currently only
 * vertical orientations are supported.
 */
public class ScrollingBar extends JComponent implements MouseListener,
        ChangeListener {

	private Component _component;

	private JButton _prevButton;

	private JButton _nextButton;

	private JViewport _viewPort;

	private boolean _mouseDown = false;

	public ScrollingBar(Component c) {
		_component = c;
		init();
	}

	private void init() {
		// create (initially invisible) arrow buttons
		_prevButton = new BasicArrowButton(SwingConstants.NORTH);
		_nextButton = new BasicArrowButton(SwingConstants.SOUTH);
		_viewPort = new JViewport();

		_prevButton.setVisible(false);
		_nextButton.setVisible(false);

		_prevButton.setAlignmentX(0.5f);
		_prevButton.setAlignmentY(0.5f);
		_nextButton.setAlignmentX(0.5f);
		_nextButton.setAlignmentY(0.5f);

		_prevButton.addMouseListener(this);
		_nextButton.addMouseListener(this);

		// add the toolbar to the scrolling viewport
		_viewPort.setView(_component);
		_viewPort.addChangeListener(this);

		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		add(_prevButton);
		add(_viewPort);
		add(_nextButton);

		setVisible(true);
	}

	public void mouseClicked(MouseEvent e) {
	}

	public void mouseEntered(MouseEvent e) {
	}

	public void mouseExited(MouseEvent e) {
		_mouseDown = false;
	}

	public void mouseReleased(MouseEvent e) {
		_mouseDown = false;
	}

	public void mousePressed(MouseEvent e) {
		// scroll viewport while mouse is pressed
		_mouseDown = true;
		final Object evSource = e.getSource();
		Thread scrollThread = new Thread(new Runnable() {
			public void run() {
				int delay = 50;
				int pixelsToScroll = 1;
				boolean exit = false;
				while (_mouseDown) {
					Point pt = _viewPort.getViewPosition();
					if (evSource == _nextButton) {
						pt.y += pixelsToScroll;
						int maxHeight = _viewPort.getViewSize().height
						        - _viewPort.getExtentSize().height;
						if (pt.y > maxHeight) {
							pt.y = maxHeight;
							exit = true;
						}
					} else if (evSource == _prevButton) {
						pt.y -= pixelsToScroll;
						if (pt.y < 0) {
							pt.y = 0;
							exit = true;
						}
					}
					_viewPort.setViewPosition(pt);
					_component.repaint();
					if (exit)
						return;

					try {
						Thread.sleep(delay);
					} catch (InterruptedException ie) {
					}
					if (delay <= 10)
						delay = 10;
					else
						delay /= 2;
				}
			}
		});
		scrollThread.start();
	}

	public void stateChanged(ChangeEvent e) {
		// show/hide arrow buttons based on need
		int viewHeight = _viewPort.getViewSize().height;
		int scrollHeight = getHeight();
		boolean visible = (scrollHeight < viewHeight);
		_prevButton.setVisible(visible);
		_nextButton.setVisible(visible);
		validate();
	}
}
