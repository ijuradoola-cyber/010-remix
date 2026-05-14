package gui.style;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;

import javax.swing.JPanel;

/**
 * Panel modernoa ertz biribilduak eta itzal leunarekin (txartel efektua).
 * WindowBuilder-ekin bateragarria.
 *
 * @author Iker Jurado & Unax Navarro
 */
public class CardPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private int radius = UIConstants.BORDER_RADIUS;
	private boolean showShadow = true;

	public CardPanel() {
		setOpaque(false);
		setBackground(UIConstants.CARD_BG);
		setLayout(null);
	}

	public void setRadius(int r) {
		this.radius = r;
		repaint();
	}

	public void setShowShadow(boolean show) {
		this.showShadow = show;
		repaint();
	}

	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		int shadowOffset = showShadow ? 3 : 0;

		// Itzala
		if (showShadow) {
			g2.setColor(new java.awt.Color(0, 0, 0, 18));
			g2.fill(new RoundRectangle2D.Float(2, 3, getWidth() - 4, getHeight() - 3, radius, radius));
		}

		// Txartelaren atzeko planoa
		g2.setColor(getBackground());
		g2.fill(new RoundRectangle2D.Float(0, 0, getWidth() - shadowOffset, getHeight() - shadowOffset, radius, radius));

		// Ertza
		g2.setColor(UIConstants.CARD_BORDER);
		g2.draw(new RoundRectangle2D.Float(0, 0, getWidth() - shadowOffset - 1, getHeight() - shadowOffset - 1, radius, radius));

		g2.dispose();
		super.paintComponent(g);
	}
}
