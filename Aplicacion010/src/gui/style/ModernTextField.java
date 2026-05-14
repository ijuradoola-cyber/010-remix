package gui.style;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.geom.RoundRectangle2D;

import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

/**
 * Testu-eremua placeholder eta ertz biribilduarekin.
 * WindowBuilder-ekin bateragarria.
 *
 * @author Iker Jurado & Unax Navarro
 */
public class ModernTextField extends JTextField {

	private static final long serialVersionUID = 1L;

	private String placeholder = "";
	private boolean focused = false;
	private int radius = 10;

	public ModernTextField() {
		this("");
	}

	public ModernTextField(String placeholder) {
		super();
		this.placeholder = placeholder;
		setFont(UIConstants.INPUT_FONT);
		setForeground(UIConstants.TEXT_PRIMARY);
		setOpaque(false);
		setBorder(new EmptyBorder(8, 14, 8, 14));
		setCaretColor(UIConstants.PRIMARY_LIGHT);

		addFocusListener(new FocusAdapter() {
			@Override
			public void focusGained(FocusEvent e) {
				focused = true;
				repaint();
			}

			@Override
			public void focusLost(FocusEvent e) {
				focused = false;
				repaint();
			}
		});
	}

	public void setPlaceholder(String placeholder) {
		this.placeholder = placeholder;
		repaint();
	}

	public String getPlaceholder() {
		return placeholder;
	}

	@Override
	public Insets getInsets() {
		return new Insets(8, 14, 8, 14);
	}

	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		// Atzeko planoa
		g2.setColor(UIConstants.INPUT_BG);
		g2.fill(new RoundRectangle2D.Float(1, 1, getWidth() - 2, getHeight() - 2, radius, radius));

		// Ertza
		g2.setColor(focused ? UIConstants.INPUT_BORDER_FOCUS : UIConstants.INPUT_BORDER);
		g2.draw(new RoundRectangle2D.Float(0.5f, 0.5f, getWidth() - 1, getHeight() - 1, radius, radius));

		g2.dispose();

		super.paintComponent(g);

		// Placeholder
		if (getText().isEmpty() && !focused && !placeholder.isEmpty()) {
			Graphics2D g3 = (Graphics2D) g.create();
			g3.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
			g3.setColor(UIConstants.TEXT_PLACEHOLDER);
			g3.setFont(getFont());
			Insets insets = getInsets();
			g3.drawString(placeholder, insets.left, getHeight() / 2 + g3.getFontMetrics().getAscent() / 2 - 2);
			g3.dispose();
		}
	}
}
