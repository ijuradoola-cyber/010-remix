package gui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import gui.style.CardPanel;
import gui.style.IconFactory;
import gui.style.ModernButton;
import gui.style.SidebarPanel;
import gui.style.UIConstants;

public class MenuTrabajador extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public JButton btnTramiteak;
	public JButton btnInformazioa;
	public JButton btnBesteS;
	public JButton btnKontzultak;
	public JButton btnGenerarXml;
	public JButton btnSortuXML;
	public JButton btnInportatuXML;
	public JButton btnAtzera;
	public JButton btnIrten;

	/**
	 * Create the frame.
	 */
	public MenuTrabajador() {
		setTitle("010 Zerbitzua - Langilearen Panela");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, UIConstants.WINDOW_W, UIConstants.WINDOW_H);
		setLocationRelativeTo(null);

		contentPane = new JPanel();
		contentPane.setBackground(UIConstants.BG_MAIN);
		contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
		contentPane.setLayout(null);
		setContentPane(contentPane);

		// ── Alboko barra ────────────────────────────────────────
		SidebarPanel sidebar = new SidebarPanel();
		sidebar.setBounds(0, 0, UIConstants.SIDEBAR_WIDTH, UIConstants.WINDOW_H);
		contentPane.add(sidebar);

		// Logoa
		JLabel lblLogo = new JLabel("");
		lblLogo.setIcon(new ImageIcon("images/logo_login.png"));
		lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
		lblLogo.setBounds(30, 15, 160, 55);
		sidebar.add(lblLogo);

		// Atala
		JLabel lblSection = new JLabel("KUDEAKETA");
		lblSection.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblSection.setForeground(new Color(120, 160, 190));
		lblSection.setBounds(20, 90, 180, 16);
		sidebar.add(lblSection);

		// Nabigazio botoiak
		btnTramiteak = SidebarPanel.createNavButton("Tramiteak", IconFactory.documentIcon(16, new Color(180, 200, 220)),
				false);
		btnTramiteak.setBounds(0, 115, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnTramiteak);

		btnInformazioa = SidebarPanel.createNavButton("Informazioa", IconFactory.infoIcon(16, new Color(180, 200, 220)),
				false);
		btnInformazioa.setBounds(0, 162, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnInformazioa);

		btnBesteS = SidebarPanel.createNavButton("Beste Sailak", IconFactory.buildingIcon(16, new Color(180, 200, 220)),
				false);
		btnBesteS.setBounds(0, 209, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnBesteS);

		btnKontzultak = SidebarPanel.createNavButton("Kontzultak", IconFactory.listIcon(16, new Color(180, 200, 220)),
				false);
		btnKontzultak.setBounds(0, 256, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnKontzultak);

		// XML atala
		JLabel lblXml = new JLabel("XML");
		lblXml.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblXml.setForeground(new Color(120, 160, 190));
		lblXml.setBounds(20, 318, 180, 16);
		sidebar.add(lblXml);

		btnSortuXML = SidebarPanel.createNavButton("Sortu XML",
				IconFactory.documentIcon(16, new Color(180, 200, 220)), false);
		btnSortuXML.setBounds(0, 343, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnSortuXML);

		btnInportatuXML = SidebarPanel.createNavButton("Inportatu XML",
				IconFactory.documentIcon(16, new Color(180, 200, 220)), false);
		btnInportatuXML.setBounds(0, 390, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnInportatuXML);

		// Banatzailea
		JLabel lblSep = new JLabel("SISTEMA");
		lblSep.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblSep.setForeground(new Color(120, 160, 190));
		lblSep.setBounds(20, 452, 180, 16);
		sidebar.add(lblSep);

		btnAtzera = SidebarPanel.createNavButton("Atzera", IconFactory.backIcon(16, new Color(180, 200, 220)), false);
		btnAtzera.setBounds(0, 477, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnAtzera);

		btnIrten = SidebarPanel.createNavButton("Irten", IconFactory.logoutIcon(16, new Color(239, 100, 100)), false);
		btnIrten.setBounds(0, 524, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnIrten);

		// ── Eduki nagusia (Dashboard) ───────────────────────────
		int cx = UIConstants.SIDEBAR_WIDTH + 40;
		int contentW = UIConstants.WINDOW_W - UIConstants.SIDEBAR_WIDTH - 80;

		// Goiburua
		JLabel lblTitle = new JLabel("Ongi etorri, Langilea");
		lblTitle.setFont(UIConstants.TITLE_LARGE);
		lblTitle.setForeground(UIConstants.TEXT_PRIMARY);
		lblTitle.setBounds(cx, 25, 600, 42);
		contentPane.add(lblTitle);

		JLabel lblDesc = new JLabel("Aukeratu kudeatu nahi duzun atala");
		lblDesc.setFont(UIConstants.SUBTITLE);
		lblDesc.setForeground(UIConstants.TEXT_SECONDARY);
		lblDesc.setBounds(cx, 72, 600, 26);
		contentPane.add(lblDesc);

		// ── 4 Txartelak (2x2 grid) ─────────────────────────────
		int cardW = (contentW - 30) / 2;
		int cardH = 200;
		int gap = 30;

		// Tramiteak txartela
		CardPanel cardTram = createDashCard("Tramiteak",
				"Kudeatu herritarren tramiteak: erregistroa, kontsultak eta izapideak.",
				IconFactory.documentIcon(42, UIConstants.PRIMARY), cx, 120, cardW, cardH);
		contentPane.add(cardTram);

		// Informazioa txartela
		CardPanel cardInfo = createDashCard("Informazioa", "Eskatu informazioa udal zerbitzu eta prozeduren inguruan.",
				IconFactory.infoIcon(42, UIConstants.PRIMARY_LIGHT), cx + cardW + gap, 120, cardW, cardH);
		contentPane.add(cardInfo);

		// Beste Sailak txartela
		CardPanel cardSail = createDashCard("Beste Sailak", "Bideratu kontsultak dagokien udal sailetara.",
				IconFactory.buildingIcon(42, new Color(16, 150, 130)), cx, 120 + cardH + gap, cardW, cardH);
		contentPane.add(cardSail);

		// Kontzultak txartela
		CardPanel cardKont = createDashCard("Kontzultak", "Bilatu eta kudeatu egindako kontsulta guztiak iragazkiekin.",
				IconFactory.listIcon(42, UIConstants.WARNING), cx + cardW + gap, 120 + cardH + gap, cardW, cardH);
		contentPane.add(cardKont);

		// ── Beheko informazioa ───────────────────────────────────
		JLabel lblFooter = new JLabel("010 Zerbitzua - Bermeoko Udala  |  Iker Jurado & Unax Navarro  |  DAW 2025/26");
		lblFooter.setFont(UIConstants.SMALL);
		lblFooter.setForeground(UIConstants.TEXT_SECONDARY);
		lblFooter.setHorizontalAlignment(SwingConstants.CENTER);
		lblFooter.setBounds(UIConstants.SIDEBAR_WIDTH, 680, contentW + 80, 20);
		contentPane.add(lblFooter);
	}

	/**
	 * Dashboard txartel bat sortzen du.
	 */
	private CardPanel createDashCard(String title, String description, ImageIcon icon, int x, int y, int w, int h) {
		CardPanel card = new CardPanel();
		card.setBounds(x, y, w, h);
		card.setCursor(new Cursor(Cursor.HAND_CURSOR));

		JLabel lblIcon = new JLabel(icon);
		lblIcon.setBounds(25, 25, 48, 48);
		card.add(lblIcon);

		JLabel lblTitle = new JLabel(title);
		lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
		lblTitle.setForeground(UIConstants.TEXT_PRIMARY);
		lblTitle.setBounds(25, 85, w - 50, 28);
		card.add(lblTitle);

		JLabel lblDesc = new JLabel("<html>" + description + "</html>");
		lblDesc.setFont(UIConstants.BODY);
		lblDesc.setForeground(UIConstants.TEXT_SECONDARY);
		lblDesc.setBounds(25, 115, w - 50, 60);
		card.add(lblDesc);

		return card;
	}
}