package gui;

import java.awt.Color;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import gui.style.CardPanel;
import gui.style.IconFactory;
import gui.style.ModernButton;
import gui.style.ModernComboBox;
import gui.style.ModernTextField;
import gui.style.SidebarPanel;
import gui.style.UIConstants;

/**
 * Langilearen kontsultak leihoa - Iragazkiekin eta taula batekin.
 *
 * @author Iker Jurado & Unax Navarro
 */
public class TrabajadorKontzultak extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public JButton btnTramiteak;
	public JButton btnInformazioa;
	public JButton btnBesteS;
	public JButton btnKontzultak;
	public JButton btnAtzera;
	public JButton btnIrten;

	public JTextField textUrtea;
	public JComboBox<String> cbHilea;
	public JComboBox<String> cbHizkuntza;
	public JComboBox<String> cbGaia;
	public JTextField textSailaTramitea;
	public ModernButton btnBilatu;
	public JTable table;

	/**
	 * Create the frame.
	 */
	public TrabajadorKontzultak() {
		setTitle("010 Zerbitzua - Kontzultak");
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

		JLabel lblLogo = new JLabel("");
		lblLogo.setIcon(new ImageIcon("images/logo_login.png"));
		lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
		lblLogo.setBounds(30, 15, 160, 55);
		sidebar.add(lblLogo);

		JLabel lblSection = new JLabel("KUDEAKETA");
		lblSection.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblSection.setForeground(new Color(120, 160, 190));
		lblSection.setBounds(20, 90, 180, 16);
		sidebar.add(lblSection);

		btnTramiteak = SidebarPanel.createNavButton("Tramiteak",
				IconFactory.documentIcon(16, new Color(180, 200, 220)), false);
		btnTramiteak.setBounds(0, 115, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnTramiteak);

		btnInformazioa = SidebarPanel.createNavButton("Informazioa",
				IconFactory.infoIcon(16, new Color(180, 200, 220)), false);
		btnInformazioa.setBounds(0, 162, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnInformazioa);

		btnBesteS = SidebarPanel.createNavButton("Beste Sailak",
				IconFactory.buildingIcon(16, new Color(180, 200, 220)), false);
		btnBesteS.setBounds(0, 209, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnBesteS);

		btnKontzultak = SidebarPanel.createNavButton("Kontzultak",
				IconFactory.listIcon(16, Color.WHITE), true);
		btnKontzultak.setBounds(0, 256, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnKontzultak);

		JLabel lblSep = new JLabel("SISTEMA");
		lblSep.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblSep.setForeground(new Color(120, 160, 190));
		lblSep.setBounds(20, 330, 180, 16);
		sidebar.add(lblSep);

		btnAtzera = SidebarPanel.createNavButton("Atzera",
				IconFactory.backIcon(16, new Color(180, 200, 220)), false);
		btnAtzera.setBounds(0, 355, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnAtzera);

		btnIrten = SidebarPanel.createNavButton("Irten",
				IconFactory.logoutIcon(16, new Color(239, 100, 100)), false);
		btnIrten.setBounds(0, 402, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnIrten);

		// ── Eduki nagusia ───────────────────────────────────────
		int cx = UIConstants.SIDEBAR_WIDTH + 40;
		int contentW = UIConstants.WINDOW_W - UIConstants.SIDEBAR_WIDTH - 80;

		JLabel lblTitle = new JLabel("Kontzultak");
		lblTitle.setFont(UIConstants.TITLE);
		lblTitle.setForeground(UIConstants.TEXT_PRIMARY);
		lblTitle.setBounds(cx, 25, 500, 36);
		contentPane.add(lblTitle);

		JLabel lblDesc = new JLabel("Bilatu kontsultak iragazkiak erabiliz");
		lblDesc.setFont(UIConstants.BODY);
		lblDesc.setForeground(UIConstants.TEXT_SECONDARY);
		lblDesc.setBounds(cx, 62, 600, 20);
		contentPane.add(lblDesc);

		// ── Iragazki txartela ───────────────────────────────────
		CardPanel filterCard = new CardPanel();
		filterCard.setBounds(cx, 95, contentW, 170);
		contentPane.add(filterCard);

		JLabel lblFilterIcon = new JLabel(IconFactory.filterIcon(20, UIConstants.PRIMARY));
		lblFilterIcon.setBounds(20, 15, 24, 24);
		filterCard.add(lblFilterIcon);

		JLabel lblFilter = new JLabel("Iragazkiak");
		lblFilter.setFont(new Font("Segoe UI", Font.BOLD, 16));
		lblFilter.setForeground(UIConstants.TEXT_PRIMARY);
		lblFilter.setBounds(50, 15, 200, 24);
		filterCard.add(lblFilter);

		// 1. lerroa: Urtea, Hilea, Hizkuntza
		int fY1 = 50;
		int fFieldW = 170;
		int fGap = 20;

		addFilterLabel(filterCard, "Urtea", 20, fY1);
		textUrtea = new ModernTextField("2026");
		textUrtea.setBounds(20, fY1 + 20, fFieldW, 38);
		filterCard.add(textUrtea);

		addFilterLabel(filterCard, "Hilea", 20 + fFieldW + fGap, fY1);
		cbHilea = new ModernComboBox();
		cbHilea.addItem("-");
		cbHilea.addItem("Urtarrila");
		cbHilea.addItem("Otsaila");
		cbHilea.addItem("Martxoa");
		cbHilea.addItem("Apirila");
		cbHilea.addItem("Maiatza");
		cbHilea.addItem("Ekaina");
		cbHilea.addItem("Uztaila");
		cbHilea.addItem("Abuztua");
		cbHilea.addItem("Iraila");
		cbHilea.addItem("Urria");
		cbHilea.addItem("Azaroa");
		cbHilea.addItem("Abendua");
		cbHilea.setBounds(20 + fFieldW + fGap, fY1 + 20, fFieldW, 38);
		filterCard.add(cbHilea);

		addFilterLabel(filterCard, "Hizkuntza", 20 + (fFieldW + fGap) * 2, fY1);
		cbHizkuntza = new ModernComboBox();
		cbHizkuntza.addItem("-");
		cbHizkuntza.addItem("Euskera");
		cbHizkuntza.addItem("Gaztelera");
		cbHizkuntza.setBounds(20 + (fFieldW + fGap) * 2, fY1 + 20, fFieldW, 38);
		filterCard.add(cbHizkuntza);

		// 2. lerroa: Gaia, Saila/Tramitea, Bilatu botoia
		int fY2 = 110;

		addFilterLabel(filterCard, "Gaia", 20, fY2);
		cbGaia = new ModernComboBox();
		cbGaia.addItem("-");
		cbGaia.addItem("Tramitea");
		cbGaia.addItem("Informazioa");
		cbGaia.addItem("Beste Saila");
		cbGaia.setBounds(20, fY2 + 20, fFieldW, 38);
		filterCard.add(cbGaia);

		addFilterLabel(filterCard, "Sailak/Tramiteak", 20 + fFieldW + fGap, fY2);
		textSailaTramitea = new ModernTextField("Bilatu...");
		textSailaTramitea.setBounds(20 + fFieldW + fGap, fY2 + 20, fFieldW, 38);
		filterCard.add(textSailaTramitea);

		btnBilatu = new ModernButton("Bilatu", UIConstants.PRIMARY, UIConstants.PRIMARY_HOVER);
		btnBilatu.setIconLeft(IconFactory.searchIcon(16, Color.WHITE));
		btnBilatu.setBounds(20 + (fFieldW + fGap) * 2, fY2 + 20, fFieldW, 38);
		filterCard.add(btnBilatu);

		// ── Emaitzen taula ──────────────────────────────────────
		CardPanel tableCard = new CardPanel();
		tableCard.setBounds(cx, 280, contentW, 400);
		contentPane.add(tableCard);

		JLabel lblResults = new JLabel("Emaitzak");
		lblResults.setFont(new Font("Segoe UI", Font.BOLD, 16));
		lblResults.setForeground(UIConstants.TEXT_PRIMARY);
		lblResults.setBounds(20, 12, 200, 24);
		tableCard.add(lblResults);

		table = new JTable();
		table.setFont(UIConstants.BODY);
		table.setRowHeight(32);
		table.setGridColor(UIConstants.CARD_BORDER);
		table.setSelectionBackground(new Color(219, 234, 254));
		table.setSelectionForeground(UIConstants.TEXT_PRIMARY);
		table.getTableHeader().setFont(UIConstants.BODY_BOLD);
		table.getTableHeader().setBackground(UIConstants.BG_MAIN);
		table.getTableHeader().setForeground(UIConstants.TEXT_SECONDARY);

		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(15, 45, contentW - 30, 340);
		scrollPane.setBorder(javax.swing.BorderFactory.createLineBorder(UIConstants.CARD_BORDER));
		scrollPane.getViewport().setBackground(Color.WHITE);
		tableCard.add(scrollPane);
	}

	private void addFilterLabel(JPanel parent, String text, int x, int y) {
		JLabel lbl = new JLabel(text);
		lbl.setFont(UIConstants.LABEL_FONT);
		lbl.setForeground(UIConstants.TEXT_SECONDARY);
		lbl.setBounds(x, y, 150, 16);
		parent.add(lbl);
	}
}
