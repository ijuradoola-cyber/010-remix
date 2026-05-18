package gui;

import java.awt.Color;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import gui.style.CardPanel;
import gui.style.IconFactory;
import gui.style.ModernButton;
import gui.style.ModernComboBox;
import gui.style.ModernTextField;
import gui.style.SidebarPanel;
import gui.style.UIConstants;

import javax.swing.JComboBox;
import javax.swing.JButton;

public class VentanaAddTema extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public JTextField txtGaia;
	public JComboBox comboBox;
	public ModernButton btnGorde;
	public JButton btnAdd;
	public JButton btnEzbt;
	public JButton btnAld;
	public JButton btnAtz;

	/**
	 * Create the frame.
	 */
	public VentanaAddTema() {
		setTitle("010 Zerbitzua - Gaia Gehitu");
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

		JLabel lblLogo = new JLabel("");
		lblLogo.setIcon(new ImageIcon("images/logo_login.png"));
		lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
		lblLogo.setBounds(30, 15, 160, 55);
		sidebar.add(lblLogo);

		JLabel lblSection = new JLabel("GAIAK");
		lblSection.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblSection.setForeground(new Color(120, 160, 190));
		lblSection.setBounds(20, 90, 180, 16);
		sidebar.add(lblSection);

		btnAdd = SidebarPanel.createNavButton("Gehitu", IconFactory.addIcon(16, Color.WHITE), true);
		btnAdd.setBounds(0, 115, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnAdd);

		btnEzbt = SidebarPanel.createNavButton("Ezabatu", IconFactory.deleteIcon(16, new Color(180, 200, 220)), false);
		btnEzbt.setBounds(0, 162, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnEzbt);

		btnAld = SidebarPanel.createNavButton("Aldatu", IconFactory.editIcon(16, new Color(180, 200, 220)), false);
		btnAld.setBounds(0, 209, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnAld);

		btnAtz = SidebarPanel.createNavButton("Atzera", IconFactory.backIcon(16, new Color(180, 200, 220)), false);
		btnAtz.setBounds(0, 295, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnAtz);

		// ── Eduki nagusia ───────────────────────────────────────
		int cx = UIConstants.SIDEBAR_WIDTH + 40;

		JLabel lblTitle = new JLabel("Gai berria gehitu");
		lblTitle.setFont(UIConstants.TITLE);
		lblTitle.setForeground(UIConstants.TEXT_PRIMARY);
		lblTitle.setBounds(cx, 25, 500, 36);
		contentPane.add(lblTitle);

		JLabel lblDesc = new JLabel("Bete beheko eremuak gai berri bat sortzeko");
		lblDesc.setFont(UIConstants.BODY);
		lblDesc.setForeground(UIConstants.TEXT_SECONDARY);
		lblDesc.setBounds(cx, 62, 600, 20);
		contentPane.add(lblDesc);

		// ── Formulario txartela ─────────────────────────────────
		CardPanel formCard = new CardPanel();
		formCard.setBounds(cx, 110, 600, 350);
		contentPane.add(formCard);

		// Atala (tipo)
		JLabel lblAtala = new JLabel("Atala");
		lblAtala.setFont(UIConstants.LABEL_FONT);
		lblAtala.setForeground(UIConstants.TEXT_SECONDARY);
		lblAtala.setBounds(30, 30, 200, 18);
		formCard.add(lblAtala);

		comboBox = new ModernComboBox();
		comboBox.addItem("Tramiteak");
		comboBox.addItem("Sailak");
		comboBox.setBounds(30, 54, 540, UIConstants.INPUT_HEIGHT);
		formCard.add(comboBox);

		// Gaia (izena)
		JLabel lblGaia = new JLabel("Gaiaren izena");
		lblGaia.setFont(UIConstants.LABEL_FONT);
		lblGaia.setForeground(UIConstants.TEXT_SECONDARY);
		lblGaia.setBounds(30, 120, 200, 18);
		formCard.add(lblGaia);

		txtGaia = new ModernTextField("Gaiaren izena sartu");
		txtGaia.setBounds(30, 144, 540, UIConstants.INPUT_HEIGHT);
		formCard.add(txtGaia);

		// Gorde botoia
		btnGorde = new ModernButton("Gorde", UIConstants.SUCCESS, UIConstants.SUCCESS_HOVER);
		btnGorde.setIconLeft(IconFactory.saveIcon(16, Color.WHITE));
		btnGorde.setFont(new Font("Segoe UI", Font.BOLD, 15));
		btnGorde.setBounds(30, 230, 200, 50);
		formCard.add(btnGorde);

		setVisible(true);
	}
}
