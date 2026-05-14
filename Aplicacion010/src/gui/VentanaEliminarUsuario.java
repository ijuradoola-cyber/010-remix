package gui;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import controller.ControladorEliminarUsuario;
import gui.style.CardPanel;
import gui.style.IconFactory;
import gui.style.ModernButton;
import gui.style.ModernTextField;
import gui.style.SidebarPanel;
import gui.style.UIConstants;

/**
 * Erabiltzailea ezabatzeko leihoa.
 *
 * @author Iker Jurado & Unax Navarro
 */
public class VentanaEliminarUsuario extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public JButton btnAdd;
	public JButton btnEzbt;
	public JButton btnAld;
	public JButton btnLog;
	public JButton btnAtz;
	public ModernButton btnGorde;

	public JTextField textNan;
	public JTextField textTelefonoa;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaEliminarUsuario frame = new VentanaEliminarUsuario();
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
	public VentanaEliminarUsuario() {
		setTitle("010 Zerbitzua - Erabiltzailea Ezabatu");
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

		JLabel lblSection = new JLabel("ERABILTZAILEAK");
		lblSection.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblSection.setForeground(new Color(120, 160, 190));
		lblSection.setBounds(20, 90, 180, 16);
		sidebar.add(lblSection);

		btnAdd = SidebarPanel.createNavButton("Gehitu", IconFactory.addIcon(16, new Color(180, 200, 220)), false);
		btnAdd.setBounds(0, 115, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnAdd);

		btnEzbt = SidebarPanel.createNavButton("Ezabatu", IconFactory.deleteIcon(16, Color.WHITE), true);
		btnEzbt.setBounds(0, 162, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnEzbt);

		btnAld = SidebarPanel.createNavButton("Aldatu", IconFactory.editIcon(16, new Color(180, 200, 220)), false);
		btnAld.setBounds(0, 209, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnAld);

		btnLog = SidebarPanel.createNavButton("Saioa hasi", IconFactory.loginIcon(16, new Color(180, 200, 220)), false);
		btnLog.setBounds(0, 295, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnLog);

		btnAtz = SidebarPanel.createNavButton("Atzera", IconFactory.backIcon(16, new Color(180, 200, 220)), false);
		btnAtz.setBounds(0, 342, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnAtz);

		// ── Eduki nagusia ───────────────────────────────────────
		int cx = UIConstants.SIDEBAR_WIDTH + 40;

		JLabel lblTitle = new JLabel("Erabiltzailea ezabatu");
		lblTitle.setFont(UIConstants.TITLE);
		lblTitle.setForeground(UIConstants.TEXT_PRIMARY);
		lblTitle.setBounds(cx, 25, 500, 36);
		contentPane.add(lblTitle);

		JLabel lblDesc = new JLabel("Sartu ezabatu nahi den erabiltzailearen NAN-a");
		lblDesc.setFont(UIConstants.BODY);
		lblDesc.setForeground(UIConstants.TEXT_SECONDARY);
		lblDesc.setBounds(cx, 62, 600, 20);
		contentPane.add(lblDesc);

		// ── Formulario txartela ─────────────────────────────────
		CardPanel formCard = new CardPanel();
		formCard.setBounds(cx, 110, 600, 350);
		contentPane.add(formCard);

		// Abisu ikonoa
		JLabel lblWarnIcon = new JLabel(IconFactory.deleteIcon(48, UIConstants.DANGER));
		lblWarnIcon.setBounds(30, 30, 52, 52);
		formCard.add(lblWarnIcon);

		JLabel lblWarn = new JLabel("Kontuz! Ekintza hau ezin da desegin.");
		lblWarn.setFont(new Font("Segoe UI", Font.BOLD, 16));
		lblWarn.setForeground(UIConstants.DANGER);
		lblWarn.setBounds(95, 30, 450, 24);
		formCard.add(lblWarn);

		JLabel lblWarnDesc = new JLabel("Erabiltzailea behin betiko ezabatuko da sistematik.");
		lblWarnDesc.setFont(UIConstants.BODY);
		lblWarnDesc.setForeground(UIConstants.TEXT_SECONDARY);
		lblWarnDesc.setBounds(95, 56, 450, 20);
		formCard.add(lblWarnDesc);

		// NAN eremua
		JLabel lblNan = new JLabel("NAN / DNI");
		lblNan.setFont(UIConstants.LABEL_FONT);
		lblNan.setForeground(UIConstants.TEXT_SECONDARY);
		lblNan.setBounds(30, 120, 200, 18);
		formCard.add(lblNan);

		textNan = new ModernTextField("12345678A");
		textNan.setBounds(30, 144, 540, UIConstants.INPUT_HEIGHT);
		formCard.add(textNan);

		// Telefonoa eremua (ezkutatuta baina bateragarritasunerako)
		textTelefonoa = new ModernTextField();
		textTelefonoa.setBounds(30, 210, 540, UIConstants.INPUT_HEIGHT);
		textTelefonoa.setVisible(false);
		formCard.add(textTelefonoa);

		// Ezabatu botoia
		btnGorde = new ModernButton("Ezabatu", UIConstants.DANGER, UIConstants.DANGER_HOVER);
		btnGorde.setIconLeft(IconFactory.deleteIcon(16, Color.WHITE));
		btnGorde.setFont(new Font("Segoe UI", Font.BOLD, 15));
		btnGorde.setBounds(30, 270, 200, 50);
		formCard.add(btnGorde);

		new ControladorEliminarUsuario(this);
	}
}
