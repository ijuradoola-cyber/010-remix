package gui.style;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Alboko barra modernoa nabigazio botoiekin.
 * WindowBuilder-ekin bateragarria.
 *
 * @author Iker Jurado & Unax Navarro
 */
public class SidebarPanel extends JPanel {

	private static final long serialVersionUID = 1L;

	public SidebarPanel() {
		setLayout(null);
		setPreferredSize(new Dimension(UIConstants.SIDEBAR_WIDTH, UIConstants.WINDOW_H));
	}

	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		GradientPaint gradient = new GradientPaint(
				0, 0, UIConstants.BG_SIDEBAR,
				0, getHeight(), new Color(15, 42, 60));
		g2.setPaint(gradient);
		g2.fillRect(0, 0, getWidth(), getHeight());

		g2.dispose();
		super.paintComponent(g);
	}

	/**
	 * Alboko barraren goiburua logoarekin sortzen du.
	 */
	public JLabel createHeader(String title) {
		JLabel header = new JLabel(title, SwingConstants.CENTER);
		header.setFont(UIConstants.SUBTITLE);
		header.setForeground(Color.WHITE);
		header.setBounds(0, 25, UIConstants.SIDEBAR_WIDTH, 30);
		return header;
	}

	/**
	 * Nabigazio botoi bat sortzen du alboko barrarako.
	 */
	public static JButton createNavButton(String text, ImageIcon icon, boolean active) {
		JButton btn = new JButton(text) {
			private static final long serialVersionUID = 1L;
			private boolean hover = false;
			{
				addMouseListener(new MouseAdapter() {
					@Override
					public void mouseEntered(MouseEvent e) {
						hover = true;
						repaint();
					}

					@Override
					public void mouseExited(MouseEvent e) {
						hover = false;
						repaint();
					}
				});
			}

			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

				if (active || hover) {
					g2.setColor(active ? UIConstants.BG_SIDEBAR_ACTIVE : UIConstants.BG_SIDEBAR_HOVER);
					g2.fill(new RoundRectangle2D.Float(8, 2, getWidth() - 16, getHeight() - 4, 8, 8));
				}

				g2.setFont(getFont());
				g2.setColor(active ? Color.WHITE : new Color(180, 200, 220));
				FontMetrics fm = g2.getFontMetrics();

				int iconW = 0;
				int gap = 10;
				int leftPad = 20;

				if (icon != null) {
					iconW = icon.getIconWidth();
					int iconY = (getHeight() - icon.getIconHeight()) / 2;
					g2.drawImage(icon.getImage(), leftPad, iconY, null);
				}

				int textX = leftPad + iconW + (icon != null ? gap : 0);
				int textY = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
				g2.drawString(getText(), textX, textY);

				g2.dispose();
			}
		};

		btn.setFont(UIConstants.SIDEBAR_FONT);
		btn.setForeground(Color.WHITE);
		btn.setContentAreaFilled(false);
		btn.setFocusPainted(false);
		btn.setBorderPainted(false);
		btn.setOpaque(false);
		btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

		return btn;
	}
}
