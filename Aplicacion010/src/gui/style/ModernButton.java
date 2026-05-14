package gui.style;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

import javax.swing.ImageIcon;
import javax.swing.JButton;

/**
 * Botoi modernoa ertz biribilduak eta hover efektuekin.
 * WindowBuilder-ekin bateragarria.
 *
 * @author Iker Jurado & Unax Navarro
 */
public class ModernButton extends JButton {

	private static final long serialVersionUID = 1L;

	private Color bgColor;
	private Color hoverColor;
	private Color pressColor;
	private Color currentBg;
	private int radius = UIConstants.BORDER_RADIUS;
	private ImageIcon iconLeft = null;

	public ModernButton() {
		this("", UIConstants.PRIMARY, UIConstants.PRIMARY_HOVER);
	}

	public ModernButton(String text) {
		this(text, UIConstants.PRIMARY, UIConstants.PRIMARY_HOVER);
	}

	public ModernButton(String text, Color bg, Color hover) {
		super(text);
		this.bgColor = bg;
		this.hoverColor = hover;
		this.pressColor = darker(hover, 0.85f);
		this.currentBg = bg;

		setFont(UIConstants.BUTTON_FONT);
		setForeground(Color.WHITE);
		setContentAreaFilled(false);
		setFocusPainted(false);
		setBorderPainted(false);
		setOpaque(false);
		setCursor(new Cursor(Cursor.HAND_CURSOR));

		addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				currentBg = hoverColor;
				repaint();
			}

			@Override
			public void mouseExited(MouseEvent e) {
				currentBg = bgColor;
				repaint();
			}

			@Override
			public void mousePressed(MouseEvent e) {
				currentBg = pressColor;
				repaint();
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				currentBg = hoverColor;
				repaint();
			}
		});
	}

	public void setIconLeft(ImageIcon icon) {
		this.iconLeft = icon;
		repaint();
	}

	public void setRadius(int r) {
		this.radius = r;
		repaint();
	}

	public void setColors(Color bg, Color hover) {
		this.bgColor = bg;
		this.hoverColor = hover;
		this.pressColor = darker(hover, 0.85f);
		this.currentBg = bg;
		repaint();
	}

	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		// Atzeko planoa
		g2.setColor(currentBg);
		g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), radius, radius));

		// Ikonoa eta testua
		FontMetrics fm = g2.getFontMetrics(getFont());
		g2.setFont(getFont());
		g2.setColor(getForeground());

		String text = getText();
		int textW = fm.stringWidth(text);
		int totalW = textW;
		int iconW = 0;
		int gap = 8;

		if (iconLeft != null) {
			iconW = iconLeft.getIconWidth();
			totalW += iconW + gap;
		}

		int startX = (getWidth() - totalW) / 2;
		int textY = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;

		if (iconLeft != null) {
			int iconY = (getHeight() - iconLeft.getIconHeight()) / 2;
			g2.drawImage(iconLeft.getImage(), startX, iconY, null);
			startX += iconW + gap;
		}

		g2.drawString(text, startX, textY);
		g2.dispose();
	}

	private static Color darker(Color c, float factor) {
		return new Color(
				Math.max((int) (c.getRed() * factor), 0),
				Math.max((int) (c.getGreen() * factor), 0),
				Math.max((int) (c.getBlue() * factor), 0),
				c.getAlpha());
	}
}
