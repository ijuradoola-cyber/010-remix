package gui.style;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.GeneralPath;
import java.awt.geom.Line2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;

import javax.swing.ImageIcon;

/**
 * Ikonoak programatikoki sortzen ditu Graphics2D erabiliz.
 * SVG itxurako ikonoak tamaina guztietan garbi agertzen dira.
 *
 * @author Iker Jurado & Unax Navarro
 */
public class IconFactory {

	private IconFactory() {
	}

	private static Graphics2D createGraphics(BufferedImage img) {
		Graphics2D g2 = img.createGraphics();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
		return g2;
	}

	// ── Erabiltzailea (pertsona ikonoa) ──────────────────────────
	public static ImageIcon userIcon(int size, Color color) {
		BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2 = createGraphics(img);
		g2.setColor(color);
		float s = size / 24f;
		// Burua
		g2.fill(new Ellipse2D.Float(8 * s, 3 * s, 8 * s, 8 * s));
		// Gorputza
		GeneralPath body = new GeneralPath();
		body.moveTo(4 * s, 21 * s);
		body.curveTo(4 * s, 16 * s, 7 * s, 13 * s, 12 * s, 13 * s);
		body.curveTo(17 * s, 13 * s, 20 * s, 16 * s, 20 * s, 21 * s);
		body.closePath();
		g2.fill(body);
		g2.dispose();
		return new ImageIcon(img);
	}

	// ── Erabiltzaileak (bi pertsona) ─────────────────────────────
	public static ImageIcon usersIcon(int size, Color color) {
		BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2 = createGraphics(img);
		g2.setColor(color);
		float s = size / 24f;
		// Pertsona 1
		g2.fill(new Ellipse2D.Float(6 * s, 3 * s, 7 * s, 7 * s));
		GeneralPath b1 = new GeneralPath();
		b1.moveTo(2 * s, 20 * s);
		b1.curveTo(2 * s, 15.5f * s, 5 * s, 12 * s, 9.5f * s, 12 * s);
		b1.curveTo(14 * s, 12 * s, 17 * s, 15.5f * s, 17 * s, 20 * s);
		b1.closePath();
		g2.fill(b1);
		// Pertsona 2 (atzetik)
		g2.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 160));
		g2.fill(new Ellipse2D.Float(13 * s, 4 * s, 6 * s, 6 * s));
		GeneralPath b2 = new GeneralPath();
		b2.moveTo(12 * s, 20 * s);
		b2.curveTo(12 * s, 16 * s, 14 * s, 13 * s, 16 * s, 13 * s);
		b2.curveTo(19 * s, 13 * s, 22 * s, 16 * s, 22 * s, 20 * s);
		b2.closePath();
		g2.fill(b2);
		g2.dispose();
		return new ImageIcon(img);
	}

	// ── Gaiak (etiketa ikonoa) ───────────────────────────────────
	public static ImageIcon topicIcon(int size, Color color) {
		BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2 = createGraphics(img);
		g2.setColor(color);
		g2.setStroke(new BasicStroke(size / 12f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
		float s = size / 24f;
		GeneralPath tag = new GeneralPath();
		tag.moveTo(3 * s, 12 * s);
		tag.lineTo(3 * s, 4 * s);
		tag.lineTo(12 * s, 4 * s);
		tag.lineTo(21 * s, 12 * s);
		tag.lineTo(12 * s, 21 * s);
		tag.closePath();
		g2.draw(tag);
		g2.fill(new Ellipse2D.Float(6.5f * s, 7.5f * s, 2.5f * s, 2.5f * s));
		g2.dispose();
		return new ImageIcon(img);
	}

	// ── Gehitu (+) ──────────────────────────────────────────────
	public static ImageIcon addIcon(int size, Color color) {
		BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2 = createGraphics(img);
		g2.setColor(color);
		g2.setStroke(new BasicStroke(size / 8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
		float m = size * 0.25f;
		g2.draw(new Line2D.Float(size / 2f, m, size / 2f, size - m));
		g2.draw(new Line2D.Float(m, size / 2f, size - m, size / 2f));
		g2.dispose();
		return new ImageIcon(img);
	}

	// ── Ezabatu (zakarrontzia) ──────────────────────────────────
	public static ImageIcon deleteIcon(int size, Color color) {
		BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2 = createGraphics(img);
		g2.setColor(color);
		g2.setStroke(new BasicStroke(size / 12f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
		float s = size / 24f;
		// Tapa
		g2.draw(new Line2D.Float(3 * s, 6 * s, 21 * s, 6 * s));
		g2.draw(new Line2D.Float(8 * s, 6 * s, 8 * s, 3 * s));
		g2.draw(new Line2D.Float(8 * s, 3 * s, 16 * s, 3 * s));
		g2.draw(new Line2D.Float(16 * s, 3 * s, 16 * s, 6 * s));
		// Gorputza
		GeneralPath body = new GeneralPath();
		body.moveTo(5 * s, 6 * s);
		body.lineTo(6 * s, 21 * s);
		body.lineTo(18 * s, 21 * s);
		body.lineTo(19 * s, 6 * s);
		g2.draw(body);
		// Lerroak
		g2.draw(new Line2D.Float(10 * s, 10 * s, 10 * s, 17 * s));
		g2.draw(new Line2D.Float(14 * s, 10 * s, 14 * s, 17 * s));
		g2.dispose();
		return new ImageIcon(img);
	}

	// ── Aldatu (arkatza) ────────────────────────────────────────
	public static ImageIcon editIcon(int size, Color color) {
		BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2 = createGraphics(img);
		g2.setColor(color);
		g2.setStroke(new BasicStroke(size / 12f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
		float s = size / 24f;
		GeneralPath pencil = new GeneralPath();
		pencil.moveTo(17 * s, 3 * s);
		pencil.lineTo(21 * s, 7 * s);
		pencil.lineTo(8 * s, 20 * s);
		pencil.lineTo(3 * s, 21 * s);
		pencil.lineTo(4 * s, 16 * s);
		pencil.closePath();
		g2.draw(pencil);
		g2.draw(new Line2D.Float(14 * s, 6 * s, 18 * s, 10 * s));
		g2.dispose();
		return new ImageIcon(img);
	}

	// ── Saioa hasi (login gezia) ────────────────────────────────
	public static ImageIcon loginIcon(int size, Color color) {
		BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2 = createGraphics(img);
		g2.setColor(color);
		g2.setStroke(new BasicStroke(size / 12f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
		float s = size / 24f;
		// Atea
		GeneralPath door = new GeneralPath();
		door.moveTo(15 * s, 3 * s);
		door.lineTo(20 * s, 3 * s);
		door.lineTo(20 * s, 21 * s);
		door.lineTo(15 * s, 21 * s);
		g2.draw(door);
		// Gezia
		g2.draw(new Line2D.Float(3 * s, 12 * s, 15 * s, 12 * s));
		g2.draw(new Line2D.Float(10 * s, 7 * s, 15 * s, 12 * s));
		g2.draw(new Line2D.Float(10 * s, 17 * s, 15 * s, 12 * s));
		g2.dispose();
		return new ImageIcon(img);
	}

	// ── Atzera (ezkerrera gezia) ────────────────────────────────
	public static ImageIcon backIcon(int size, Color color) {
		BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2 = createGraphics(img);
		g2.setColor(color);
		g2.setStroke(new BasicStroke(size / 8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
		float s = size / 24f;
		g2.draw(new Line2D.Float(19 * s, 12 * s, 5 * s, 12 * s));
		g2.draw(new Line2D.Float(12 * s, 5 * s, 5 * s, 12 * s));
		g2.draw(new Line2D.Float(12 * s, 19 * s, 5 * s, 12 * s));
		g2.dispose();
		return new ImageIcon(img);
	}

	// ── Gorde (diskoa / check) ──────────────────────────────────
	public static ImageIcon saveIcon(int size, Color color) {
		BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2 = createGraphics(img);
		g2.setColor(color);
		g2.setStroke(new BasicStroke(size / 10f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
		float s = size / 24f;
		g2.draw(new RoundRectangle2D.Float(3 * s, 3 * s, 18 * s, 18 * s, 3 * s, 3 * s));
		g2.draw(new Line2D.Float(8 * s, 3 * s, 8 * s, 9 * s));
		g2.draw(new Line2D.Float(16 * s, 3 * s, 16 * s, 9 * s));
		g2.draw(new Line2D.Float(8 * s, 9 * s, 16 * s, 9 * s));
		g2.fill(new RoundRectangle2D.Float(7 * s, 14 * s, 10 * s, 5 * s, 2 * s, 2 * s));
		g2.dispose();
		return new ImageIcon(img);
	}

	// ── Itxi saioa (logout) ────────────────────────────────────
	public static ImageIcon logoutIcon(int size, Color color) {
		BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2 = createGraphics(img);
		g2.setColor(color);
		g2.setStroke(new BasicStroke(size / 12f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
		float s = size / 24f;
		// Atea
		GeneralPath door = new GeneralPath();
		door.moveTo(9 * s, 3 * s);
		door.lineTo(4 * s, 3 * s);
		door.lineTo(4 * s, 21 * s);
		door.lineTo(9 * s, 21 * s);
		g2.draw(door);
		// Gezia kanpora
		g2.draw(new Line2D.Float(9 * s, 12 * s, 21 * s, 12 * s));
		g2.draw(new Line2D.Float(16 * s, 7 * s, 21 * s, 12 * s));
		g2.draw(new Line2D.Float(16 * s, 17 * s, 21 * s, 12 * s));
		g2.dispose();
		return new ImageIcon(img);
	}

	// ── Dashboard (lau lauki) ───────────────────────────────────
	public static ImageIcon dashboardIcon(int size, Color color) {
		BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2 = createGraphics(img);
		g2.setColor(color);
		float s = size / 24f;
		g2.fill(new RoundRectangle2D.Float(3 * s, 3 * s, 8 * s, 8 * s, 2 * s, 2 * s));
		g2.fill(new RoundRectangle2D.Float(13 * s, 3 * s, 8 * s, 8 * s, 2 * s, 2 * s));
		g2.fill(new RoundRectangle2D.Float(3 * s, 13 * s, 8 * s, 8 * s, 2 * s, 2 * s));
		g2.fill(new RoundRectangle2D.Float(13 * s, 13 * s, 8 * s, 8 * s, 2 * s, 2 * s));
		g2.dispose();
		return new ImageIcon(img);
	}

	// ── Bilaketa (lupa) ─────────────────────────────────────────
	public static ImageIcon searchIcon(int size, Color color) {
		BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2 = createGraphics(img);
		g2.setColor(color);
		g2.setStroke(new BasicStroke(size / 10f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
		float s = size / 24f;
		g2.draw(new Ellipse2D.Float(3 * s, 3 * s, 13 * s, 13 * s));
		g2.draw(new Line2D.Float(14 * s, 14 * s, 21 * s, 21 * s));
		g2.dispose();
		return new ImageIcon(img);
	}

	// ── Dokumentua / Tramitea (orria ikonoa) ────────────────────
	public static ImageIcon documentIcon(int size, Color color) {
		BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2 = createGraphics(img);
		g2.setColor(color);
		g2.setStroke(new BasicStroke(size / 12f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
		float s = size / 24f;
		GeneralPath doc = new GeneralPath();
		doc.moveTo(6 * s, 2 * s);
		doc.lineTo(14 * s, 2 * s);
		doc.lineTo(19 * s, 7 * s);
		doc.lineTo(19 * s, 22 * s);
		doc.lineTo(6 * s, 22 * s);
		doc.closePath();
		g2.draw(doc);
		g2.draw(new Line2D.Float(14 * s, 2 * s, 14 * s, 7 * s));
		g2.draw(new Line2D.Float(14 * s, 7 * s, 19 * s, 7 * s));
		g2.draw(new Line2D.Float(9 * s, 12 * s, 16 * s, 12 * s));
		g2.draw(new Line2D.Float(9 * s, 16 * s, 16 * s, 16 * s));
		g2.dispose();
		return new ImageIcon(img);
	}

	// ── Informazioa (i zirkulua) ────────────────────────────────
	public static ImageIcon infoIcon(int size, Color color) {
		BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2 = createGraphics(img);
		g2.setColor(color);
		g2.setStroke(new BasicStroke(size / 12f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
		float s = size / 24f;
		g2.draw(new Ellipse2D.Float(2 * s, 2 * s, 20 * s, 20 * s));
		g2.fill(new Ellipse2D.Float(10.5f * s, 6 * s, 3 * s, 3 * s));
		g2.draw(new Line2D.Float(12 * s, 11 * s, 12 * s, 18 * s));
		g2.draw(new Line2D.Float(9 * s, 18 * s, 15 * s, 18 * s));
		g2.dispose();
		return new ImageIcon(img);
	}

	// ── Eraikina / Sailak (building ikonoa) ─────────────────────
	public static ImageIcon buildingIcon(int size, Color color) {
		BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2 = createGraphics(img);
		g2.setColor(color);
		g2.setStroke(new BasicStroke(size / 12f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
		float s = size / 24f;
		g2.draw(new java.awt.geom.Rectangle2D.Float(4 * s, 4 * s, 16 * s, 18 * s));
		g2.draw(new Line2D.Float(4 * s, 22 * s, 20 * s, 22 * s));
		g2.fill(new java.awt.geom.Rectangle2D.Float(7 * s, 7 * s, 3 * s, 3 * s));
		g2.fill(new java.awt.geom.Rectangle2D.Float(14 * s, 7 * s, 3 * s, 3 * s));
		g2.fill(new java.awt.geom.Rectangle2D.Float(7 * s, 13 * s, 3 * s, 3 * s));
		g2.fill(new java.awt.geom.Rectangle2D.Float(14 * s, 13 * s, 3 * s, 3 * s));
		g2.draw(new java.awt.geom.Rectangle2D.Float(10 * s, 17 * s, 4 * s, 5 * s));
		g2.dispose();
		return new ImageIcon(img);
	}

	// ── Zerrenda / Kontzultak (list ikonoa) ─────────────────────
	public static ImageIcon listIcon(int size, Color color) {
		BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2 = createGraphics(img);
		g2.setColor(color);
		g2.setStroke(new BasicStroke(size / 12f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
		float s = size / 24f;
		float[] rows = {5, 10, 15, 20};
		for (float ry : rows) {
			g2.fill(new Ellipse2D.Float(4 * s, ry * s - 1.2f * s, 2.4f * s, 2.4f * s));
			g2.draw(new Line2D.Float(9 * s, ry * s, 20 * s, ry * s));
		}
		g2.dispose();
		return new ImageIcon(img);
	}

	// ── Iragazkia / Filtroa (funnel ikonoa) ─────────────────────
	public static ImageIcon filterIcon(int size, Color color) {
		BufferedImage img = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
		Graphics2D g2 = createGraphics(img);
		g2.setColor(color);
		g2.setStroke(new BasicStroke(size / 12f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
		float s = size / 24f;
		GeneralPath funnel = new GeneralPath();
		funnel.moveTo(3 * s, 4 * s);
		funnel.lineTo(21 * s, 4 * s);
		funnel.lineTo(14 * s, 12 * s);
		funnel.lineTo(14 * s, 19 * s);
		funnel.lineTo(10 * s, 21 * s);
		funnel.lineTo(10 * s, 12 * s);
		funnel.closePath();
		g2.draw(funnel);
		g2.dispose();
		return new ImageIcon(img);
	}
}
