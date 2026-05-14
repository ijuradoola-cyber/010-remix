package gui;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import controller.ControladorAdminUsuarios;
import gui.style.CardPanel;
import gui.style.IconFactory;
import gui.style.ModernButton;
import gui.style.SidebarPanel;
import gui.style.UIConstants;

import javax.swing.JButton;

/**
 * Erabiltzaileen kudeaketa leihoa - Alboko barra nabigazioarekin.
 *
 * @author Iker Jurado & Unax Navarro
 */
public class VentanaAdminUsuarios extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public JButton btnAdd;
	public JButton btnEzbt;
	public JButton btnAld;
	public JButton btnLog;
	public JButton btnAtz;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaAdminUsuarios frame = new VentanaAdminUsuarios();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public VentanaAdminUsuarios() {
		setTitle("010 Zerbitzua - Erabiltzaileak");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, UIConstants.WINDOW_W, UIConstants.WINDOW_H);
		setResizable(false);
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

		// Sidebar logoa
		JLabel lblLogo = new JLabel("");
		lblLogo.setIcon(new ImageIcon("images/logo_login.png"));
		lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
		lblLogo.setBounds(30, 15, 160, 55);
		sidebar.add(lblLogo);

		// Sidebar izenburua
		JLabel lblSection = new JLabel("ERABILTZAILEAK");
		lblSection.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblSection.setForeground(new Color(120, 160, 190));
		lblSection.setBounds(20, 90, 180, 16);
		sidebar.add(lblSection);

		// Nabigazio botoiak
		btnAdd = SidebarPanel.createNavButton("Gehitu", IconFactory.addIcon(16, new Color(180, 200, 220)), false);
		btnAdd.setBounds(0, 115, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnAdd);

		btnEzbt = SidebarPanel.createNavButton("Ezabatu", IconFactory.deleteIcon(16, new Color(180, 200, 220)), false);
		btnEzbt.setBounds(0, 162, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnEzbt);

		btnAld = SidebarPanel.createNavButton("Aldatu", IconFactory.editIcon(16, new Color(180, 200, 220)), false);
		btnAld.setBounds(0, 209, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnAld);

		// Banatzailea
		JLabel separator = new JLabel("");
		separator.setFont(new Font("Segoe UI", Font.BOLD, 11));
		separator.setForeground(new Color(120, 160, 190));
		separator.setBounds(20, 275, 180, 16);
		sidebar.add(separator);

		btnLog = SidebarPanel.createNavButton("Saioa hasi", IconFactory.loginIcon(16, new Color(180, 200, 220)), false);
		btnLog.setBounds(0, 295, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnLog);

		btnAtz = SidebarPanel.createNavButton("Atzera", IconFactory.backIcon(16, new Color(180, 200, 220)), false);
		btnAtz.setBounds(0, 342, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnAtz);

		// ── Eduki nagusia ───────────────────────────────────────
		int contentX = UIConstants.SIDEBAR_WIDTH + 40;
		int contentW = UIConstants.WINDOW_W - UIConstants.SIDEBAR_WIDTH - 80;

		JLabel lblTitle = new JLabel("Erabiltzaileen Kudeaketa");
		lblTitle.setFont(UIConstants.TITLE);
		lblTitle.setForeground(UIConstants.TEXT_PRIMARY);
		lblTitle.setBounds(contentX, 30, 500, 36);
		contentPane.add(lblTitle);

		JLabel lblDesc = new JLabel("Aukeratu alboko menuko aukera bat erabiltzaileekin lan egiteko");
		lblDesc.setFont(UIConstants.BODY);
		lblDesc.setForeground(UIConstants.TEXT_SECONDARY);
		lblDesc.setBounds(contentX, 70, 600, 22);
		contentPane.add(lblDesc);

		// Txartela - Gehitu
		CardPanel cardAdd = createActionCard("Gehitu erabiltzailea",
				"Erabiltzaile berri bat sortu sisteman",
				IconFactory.addIcon(36, UIConstants.SUCCESS),
				contentX, 120, contentW, 130);
		contentPane.add(cardAdd);

		// Txartela - Ezabatu
		CardPanel cardDel = createActionCard("Ezabatu erabiltzailea",
				"Erabiltzaile bat ezabatu sistematik",
				IconFactory.deleteIcon(36, UIConstants.DANGER),
				contentX, 270, contentW, 130);
		contentPane.add(cardDel);

		// Txartela - Aldatu
		CardPanel cardEdit = createActionCard("Aldatu erabiltzailea",
				"Erabiltzaile baten datuak eguneratu",
				IconFactory.editIcon(36, UIConstants.WARNING),
				contentX, 420, contentW, 130);
		contentPane.add(cardEdit);

		new ControladorAdminUsuarios(this);
	}

	private CardPanel createActionCard(String title, String desc, ImageIcon icon, int x, int y, int w, int h) {
		CardPanel card = new CardPanel();
		card.setBounds(x, y, w, h);

		JLabel lblIcon = new JLabel(icon);
		lblIcon.setBounds(30, 35, 44, 44);
		card.add(lblIcon);

		JLabel lblTitle = new JLabel(title);
		lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
		lblTitle.setForeground(UIConstants.TEXT_PRIMARY);
		lblTitle.setBounds(95, 30, 400, 28);
		card.add(lblTitle);

		JLabel lblDesc = new JLabel(desc);
		lblDesc.setFont(UIConstants.BODY);
		lblDesc.setForeground(UIConstants.TEXT_SECONDARY);
		lblDesc.setBounds(95, 62, 500, 22);
		card.add(lblDesc);

		return card;
	}
}
