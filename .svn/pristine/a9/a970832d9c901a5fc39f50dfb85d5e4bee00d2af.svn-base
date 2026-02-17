package com.csc.fsg.life.xg.ui.clientutils;

import java.awt.*;
import java.awt.geom.*;

import javax.swing.*;

import com.csc.fsg.life.xg.ui.*;

public class RoundedButton extends JButton {

	private static final long serialVersionUID = -1059552325249630214L;
	private Shape shape = null;
	private boolean pressed = false;

	public RoundedButton() {

		this(null, null);
	}

	public RoundedButton(Icon icon) {

		this(null, icon);
	}

	public RoundedButton(String text) {

		this(text, null);
	}

	public RoundedButton(Action a) {

		super(a);
	}

	public RoundedButton(String text, Icon icon) {

		super(text, icon);

		Dimension size = getPreferredSize();
		setPreferredSize(size);
		setFocusPainted(icon == null);

		// This call causes the JButton not to paint
		// the background.
		// This allows us to paint a round background.
		setContentAreaFilled(false);
	}

	public void setIcon(Icon defaultIcon) {

		super.setIcon(defaultIcon);
		Dimension size = getPreferredSize();
		if (defaultIcon != null)
			size.width += 30;
		setPreferredSize(size);
	}

	protected void paintComponent(Graphics g) {

		Graphics2D g2 = (Graphics2D) g;
		g2.setColor(getBackground());

		pressed = getModel().isPressed();
		RoundRectangle2D.Double arc = new RoundRectangle2D.Double(0, 0, getSize().width - 1, getSize().height - 1, 10, 10);
		g2.fill(arc);

		// This call will paint the label and the
		// focus rectangle.
		super.paintComponent(g);
	}

	protected void paintBorder(Graphics g) {

		Graphics2D g2 = (Graphics2D) g;

		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

		Color col2 = Color.BLUE;// new Color(195,212,232);
		Color col1 = new Color(195, 212, 232);

		Stroke s = new BasicStroke(1);
		g2.setStroke(s);

		RoundRectangle2D.Double arc = new RoundRectangle2D.Double(1, 1, getSize().width - 3, getSize().height - 3, 10, 10);

		Point2D.Double pt1 = new Point2D.Double(0, 0);
		Point2D.Double pt2 = new Point2D.Double(getSize().width - 1, getSize().height - 1);
		GradientPaint gp = null;

		if (pressed)
			gp = new GradientPaint(pt1, col1, pt2, col2, true);
		else
			gp = new GradientPaint(pt1, col2, pt2, col1, true);

		g2.setPaint(gp);
		g2.draw(arc);
	}

	public boolean contains(int x, int y) {

		// If the button has changed size,
		// make a new shape object.
		if (shape == null || !shape.getBounds().equals(getBounds())) {
			shape = new Ellipse2D.Float(0, 0, getWidth(), getHeight());
		}
		return shape.contains(x, y);
	}

	public static void main(String[] args) throws Exception {

		// Create a frame in which to show the button.
		JFrame frame = new JFrame();
		UIManager.setLookAndFeel(new XGLookAndFeel());
		SwingUtilities.updateComponentTreeUI(frame);
		frame.getContentPane().setLayout(new FlowLayout());
		frame.getContentPane().add(new RoundedButton("Hello World"));
		RoundedButton button = new RoundedButton();
		button.setText("NEW");
		frame.getContentPane().add(button);
		// frame.getContentPane().add(
		// new RoundedButton("text", new ImageIcon("../../Pict/info.gif")));
		// frame.getContentPane().add(
		// new RoundedButton(new ImageIcon("../../Pict/Logos/logo1.gif")));
		frame.setSize(150, 150);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}

}
