package gui.style;

import java.awt.Color;
import java.awt.Font;

/**
 * Konstante estetikoak aplikazio osorako.
 * Bermeo-ko itsas koloreen paletan oinarritua.
 *
 * @author Iker Jurado & Unax Navarro
 */
public class UIConstants {

	// ── Kolore nagusiak ──────────────────────────────────────────
	public static final Color PRIMARY = new Color(27, 73, 101);
	public static final Color PRIMARY_LIGHT = new Color(44, 125, 160);
	public static final Color PRIMARY_HOVER = new Color(36, 106, 138);
	public static final Color ACCENT = new Color(97, 165, 194);

	// ── Atzeko planoa eta azala ──────────────────────────────────
	public static final Color BG_MAIN = new Color(240, 244, 248);
	public static final Color BG_SIDEBAR = new Color(22, 60, 83);
	public static final Color BG_SIDEBAR_HOVER = new Color(32, 78, 108);
	public static final Color BG_SIDEBAR_ACTIVE = new Color(44, 125, 160);
	public static final Color CARD_BG = Color.WHITE;
	public static final Color CARD_BORDER = new Color(226, 232, 240);

	// ── Testua ──────────────────────────────────────────────────
	public static final Color TEXT_PRIMARY = new Color(27, 42, 61);
	public static final Color TEXT_SECONDARY = new Color(107, 124, 147);
	public static final Color TEXT_ON_PRIMARY = Color.WHITE;
	public static final Color TEXT_PLACEHOLDER = new Color(160, 174, 192);

	// ── Egoera koloreak ─────────────────────────────────────────
	public static final Color SUCCESS = new Color(34, 197, 94);
	public static final Color SUCCESS_HOVER = new Color(22, 163, 74);
	public static final Color DANGER = new Color(239, 68, 68);
	public static final Color DANGER_HOVER = new Color(220, 38, 38);
	public static final Color WARNING = new Color(245, 158, 11);

	// ── Input ───────────────────────────────────────────────────
	public static final Color INPUT_BG = Color.WHITE;
	public static final Color INPUT_BORDER = new Color(203, 213, 225);
	public static final Color INPUT_BORDER_FOCUS = new Color(44, 125, 160);

	// ── Letra-tipoak ────────────────────────────────────────────
	public static final Font TITLE_LARGE = new Font("Segoe UI", Font.BOLD, 32);
	public static final Font TITLE = new Font("Segoe UI", Font.BOLD, 24);
	public static final Font SUBTITLE = new Font("Segoe UI", Font.PLAIN, 18);
	public static final Font BODY = new Font("Segoe UI", Font.PLAIN, 14);
	public static final Font BODY_BOLD = new Font("Segoe UI", Font.BOLD, 14);
	public static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 14);
	public static final Font INPUT_FONT = new Font("Segoe UI", Font.PLAIN, 15);
	public static final Font SIDEBAR_FONT = new Font("Segoe UI", Font.BOLD, 13);
	public static final Font SMALL = new Font("Segoe UI", Font.PLAIN, 12);
	public static final Font LABEL_FONT = new Font("Segoe UI", Font.BOLD, 13);

	// ── Neurriak ────────────────────────────────────────────────
	public static final int SIDEBAR_WIDTH = 220;
	public static final int HEADER_HEIGHT = 70;
	public static final int WINDOW_W = 1300;
	public static final int WINDOW_H = 750;
	public static final int BORDER_RADIUS = 12;
	public static final int INPUT_HEIGHT = 44;
	public static final int BUTTON_HEIGHT = 44;

	private UIConstants() {
	}
}
