package gui;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import controller.ControladorAddUsuario;
import gui.style.CardPanel;
import gui.style.IconFactory;
import gui.style.ModernButton;
import gui.style.ModernComboBox;
import gui.style.ModernTextField;
import gui.style.SidebarPanel;
import gui.style.UIConstants;

import javax.swing.JComboBox;
import javax.swing.JTextField;

/**
 * Erabiltzaile berria gehitzeko leihoa.
 *
 * @author Iker Jurado & Unax Navarro
 */
public class VentanaAddUsuario extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public JButton btnAdd;
	public JButton btnEzbt;
	public JButton btnAld;
	public JButton btnLog;
	public JButton btnAtz;
	public ModernButton btnGorde;

	public JTextField textNan;
	public JTextField textIzena;
	public JTextField textAbizenak;
	public JTextField textPasahitza;
	public JTextField textUsername;
	public JTextField textTelefonoa;
	public JTextField textHelbidea;
	public JTextField textPosta;
	public JComboBox comboBox;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaAddUsuario frame = new VentanaAddUsuario();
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
	public VentanaAddUsuario() {
		setTitle("010 Zerbitzua - Erabiltzailea Gehitu");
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

		btnAdd = SidebarPanel.createNavButton("Gehitu", IconFactory.addIcon(16, Color.WHITE), true);
		btnAdd.setBounds(0, 115, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnAdd);

		btnEzbt = SidebarPanel.createNavButton("Ezabatu", IconFactory.deleteIcon(16, new Color(180, 200, 220)), false);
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

		JLabel lblTitle = new JLabel("Erabiltzaile berria gehitu");
		lblTitle.setFont(UIConstants.TITLE);
		lblTitle.setForeground(UIConstants.TEXT_PRIMARY);
		lblTitle.setBounds(cx, 25, 500, 36);
		contentPane.add(lblTitle);

		JLabel lblDesc = new JLabel("Bete beheko eremuak erabiltzaile berri bat sortzeko");
		lblDesc.setFont(UIConstants.BODY);
		lblDesc.setForeground(UIConstants.TEXT_SECONDARY);
		lblDesc.setBounds(cx, 62, 600, 20);
		contentPane.add(lblDesc);

		// ── Formulario txartela ─────────────────────────────────
		CardPanel formCard = new CardPanel();
		formCard.setBounds(cx, 95, 990, 590);
		contentPane.add(formCard);

		int col1X = 30;
		int col2X = 510;
		int fieldW = 430;
		int labelH = 18;
		int fieldH = UIConstants.INPUT_HEIGHT;
		int rowGap = 72;
		int startY = 25;

		// NAN
		addFormField(formCard, "NAN / DNI", col1X, startY, fieldW, labelH, fieldH);
		textNan = new ModernTextField("12345678A");
		textNan.setBounds(col1X, startY + labelH + 6, fieldW, fieldH);
		formCard.add(textNan);

		// Izena
		addFormField(formCard, "Izena", col1X, startY + rowGap, fieldW, labelH, fieldH);
		textIzena = new ModernTextField("Izena");
		textIzena.setBounds(col1X, startY + rowGap + labelH + 6, fieldW, fieldH);
		formCard.add(textIzena);

		// Abizenak
		addFormField(formCard, "Abizenak", col1X, startY + rowGap * 2, fieldW, labelH, fieldH);
		textAbizenak = new ModernTextField("Abizenak");
		textAbizenak.setBounds(col1X, startY + rowGap * 2 + labelH + 6, fieldW, fieldH);
		formCard.add(textAbizenak);

		// Username
		addFormField(formCard, "Erabiltzaile izena", col1X, startY + rowGap * 3, fieldW, labelH, fieldH);
		textUsername = new ModernTextField("username");
		textUsername.setBounds(col1X, startY + rowGap * 3 + labelH + 6, fieldW, fieldH);
		formCard.add(textUsername);

		// Pasahitza
		addFormField(formCard, "Pasahitza", col1X, startY + rowGap * 4, fieldW, labelH, fieldH);
		textPasahitza = new ModernTextField("********");
		textPasahitza.setBounds(col1X, startY + rowGap * 4 + labelH + 6, fieldW, fieldH);
		formCard.add(textPasahitza);

		// Telefonoa
		addFormField(formCard, "Telefonoa", col2X, startY, fieldW, labelH, fieldH);
		textTelefonoa = new ModernTextField("600 000 000");
		textTelefonoa.setBounds(col2X, startY + labelH + 6, fieldW, fieldH);
		formCard.add(textTelefonoa);

		// Helbidea
		addFormField(formCard, "Helbidea", col2X, startY + rowGap, fieldW, labelH, fieldH);
		textHelbidea = new ModernTextField("Kalea, Zk.");
		textHelbidea.setBounds(col2X, startY + rowGap + labelH + 6, fieldW, fieldH);
		formCard.add(textHelbidea);

		// Posta
		addFormField(formCard, "Posta elektronikoa", col2X, startY + rowGap * 2, fieldW, labelH, fieldH);
		textPosta = new ModernTextField("erabiltzailea@email.com");
		textPosta.setBounds(col2X, startY + rowGap * 2 + labelH + 6, fieldW, fieldH);
		formCard.add(textPosta);

		// Rola
		addFormField(formCard, "Rola", col2X, startY + rowGap * 3, fieldW, labelH, fieldH);
		comboBox = new ModernComboBox();
		comboBox.addItem("Erabiltzailea");
		comboBox.addItem("Admin");
		comboBox.setBounds(col2X, startY + rowGap * 3 + labelH + 6, fieldW, fieldH);
		formCard.add(comboBox);

		// Gorde botoia
		btnGorde = new ModernButton("Gorde", UIConstants.SUCCESS, UIConstants.SUCCESS_HOVER);
		btnGorde.setIconLeft(IconFactory.saveIcon(16, Color.WHITE));
		btnGorde.setFont(new Font("Segoe UI", Font.BOLD, 15));
		btnGorde.setBounds(col2X + fieldW - 200, 510, 200, 50);
		formCard.add(btnGorde);

		new ControladorAddUsuario(this);
	}

	private void addFormField(JPanel parent, String label, int x, int y, int w, int labelH, int fieldH) {
		JLabel lbl = new JLabel(label);
		lbl.setFont(UIConstants.LABEL_FONT);
		lbl.setForeground(UIConstants.TEXT_SECONDARY);
		lbl.setBounds(x, y, w, labelH);
		parent.add(lbl);
	}
}
