package gui.style;

import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JList;
import javax.swing.plaf.basic.BasicComboBoxUI;

/**
 * ComboBox modernoa ertz biribilduarekin.
 * WindowBuilder-ekin bateragarria.
 *
 * @author Iker Jurado & Unax Navarro
 */
public class ModernComboBox extends JComboBox<String> {

	private static final long serialVersionUID = 1L;
	private int radius = 10;

	public ModernComboBox() {
		super();
		setFont(UIConstants.INPUT_FONT);
		setForeground(UIConstants.TEXT_PRIMARY);
		setBackground(UIConstants.INPUT_BG);
		setOpaque(false);
		setCursor(new Cursor(Cursor.HAND_CURSOR));
		setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));

		setUI(new BasicComboBoxUI() {
			@Override
			protected JButton createArrowButton() {
				JButton btn = new JButton("▾");
				btn.setFont(UIConstants.BODY);
				btn.setForeground(UIConstants.TEXT_SECONDARY);
				btn.setBackground(UIConstants.INPUT_BG);
				btn.setBorder(BorderFactory.createEmptyBorder(0, 4, 0, 8));
				btn.setContentAreaFilled(false);
				btn.setFocusPainted(false);
				return btn;
			}
		});

		setRenderer(new DefaultListCellRenderer() {
			private static final long serialVersionUID = 1L;

			@Override
			public Component getListCellRendererComponent(JList<?> list, Object value, int index,
					boolean isSelected, boolean cellHasFocus) {
				super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
				setFont(UIConstants.INPUT_FONT);
				setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
				if (isSelected) {
					setBackground(UIConstants.PRIMARY_LIGHT);
					setForeground(Color.WHITE);
				} else {
					setBackground(Color.WHITE);
					setForeground(UIConstants.TEXT_PRIMARY);
				}
				return this;
			}
		});
	}

	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.setColor(UIConstants.INPUT_BG);
		g2.fill(new RoundRectangle2D.Float(1, 1, getWidth() - 2, getHeight() - 2, radius, radius));
		g2.setColor(UIConstants.INPUT_BORDER);
		g2.draw(new RoundRectangle2D.Float(0.5f, 0.5f, getWidth() - 1, getHeight() - 1, radius, radius));
		g2.dispose();
		super.paintComponent(g);
	}
}
