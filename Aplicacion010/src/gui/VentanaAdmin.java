package gui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import controller.ControladorAdmin;
import gui.style.CardPanel;
import gui.style.IconFactory;
import gui.style.ModernButton;
import gui.style.SidebarPanel;
import gui.style.UIConstants;

/**
 * Admin panel nagusia - Dashboard diseinu modernoarekin.
 *
 * @author Iker Jurado & Unax Navarro
 */
public class VentanaAdmin extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public ModernButton btnUsu = new ModernButton("Erabiltzaileak");
	public ModernButton btnTem = new ModernButton("Gaiak");
	public ModernButton btnLogout;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaAdmin frame = new VentanaAdmin();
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
	public VentanaAdmin() {
		setTitle("010 Zerbitzua - Admin Panela");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, UIConstants.WINDOW_W, UIConstants.WINDOW_H);
		setResizable(false);
		setLocationRelativeTo(null);

		contentPane = new JPanel();
		contentPane.setBackground(UIConstants.BG_MAIN);
		contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
		contentPane.setLayout(null);
		setContentPane(contentPane);

		// ── Goiburua ────────────────────────────────────────────
		JPanel header = new JPanel() {
			private static final long serialVersionUID = 1L;

			@Override
			protected void paintComponent(Graphics g) {
				Graphics2D g2 = (Graphics2D) g.create();
				g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
				g2.setColor(Color.WHITE);
				g2.fillRect(0, 0, getWidth(), getHeight());
				g2.setColor(UIConstants.CARD_BORDER);
				g2.drawLine(0, getHeight() - 1, getWidth(), getHeight() - 1);
				g2.dispose();
			}
		};
		header.setLayout(null);
		header.setBounds(0, 0, UIConstants.WINDOW_W, UIConstants.HEADER_HEIGHT);
		contentPane.add(header);

		// Logoa goiburuan
		JLabel logoSmall = new JLabel("");
		logoSmall.setIcon(new ImageIcon("images/logo_login.png"));
		logoSmall.setBounds(20, 5, 160, 60);
		header.add(logoSmall);

		JLabel lblHeaderTitle = new JLabel("Administrazio Panela");
		lblHeaderTitle.setFont(UIConstants.TITLE);
		lblHeaderTitle.setForeground(UIConstants.TEXT_PRIMARY);
		lblHeaderTitle.setBounds(190, 18, 400, 34);
		header.add(lblHeaderTitle);

		// Logout botoia
		btnLogout = new ModernButton("Itxi saioa", UIConstants.DANGER, UIConstants.DANGER_HOVER);
		btnLogout.setIconLeft(IconFactory.logoutIcon(16, Color.WHITE));
		btnLogout.setBounds(1120, 16, 150, 38);
		header.add(btnLogout);

		// ── Ongi etorri testua ──────────────────────────────────
		JLabel lblWelcome = new JLabel("Zer egin nahi duzu?");
		lblWelcome.setFont(UIConstants.TITLE);
		lblWelcome.setForeground(UIConstants.TEXT_PRIMARY);
		lblWelcome.setBounds(80, 110, 500, 36);
		contentPane.add(lblWelcome);

		JLabel lblDesc = new JLabel("Aukeratu kudeatu nahi duzun atala");
		lblDesc.setFont(UIConstants.SUBTITLE);
		lblDesc.setForeground(UIConstants.TEXT_SECONDARY);
		lblDesc.setBounds(80, 150, 500, 26);
		contentPane.add(lblDesc);

		// ── Erabiltzaileak txartela ─────────────────────────────
		CardPanel cardUsers = createDashboardCard(
				"Erabiltzaileak",
				"Kudeatu sistemako erabiltzaileak: sortu, editatu eta ezabatu.",
				IconFactory.usersIcon(48, UIConstants.PRIMARY),
				80, 210, 520, 230);
		contentPane.add(cardUsers);

		btnUsu.setBounds(30, 170, 180, UIConstants.BUTTON_HEIGHT);
		btnUsu.setIconLeft(IconFactory.userIcon(16, Color.WHITE));
		cardUsers.add(btnUsu);

		// ── Gaiak txartela ──────────────────────────────────────
		CardPanel cardTopics = createDashboardCard(
				"Gaiak",
				"Kudeatu kontsulta gaiak: tramiteak eta sailak.",
				IconFactory.topicIcon(48, UIConstants.PRIMARY_LIGHT),
				680, 210, 520, 230);
		contentPane.add(cardTopics);

		btnTem.setBounds(30, 170, 180, UIConstants.BUTTON_HEIGHT);
		btnTem.setColors(UIConstants.PRIMARY_LIGHT, UIConstants.ACCENT);
		btnTem.setIconLeft(IconFactory.topicIcon(16, Color.WHITE));
		cardTopics.add(btnTem);

		// ── Beheko informazioa ───────────────────────────────────
		JLabel lblInfo = new JLabel("010 Zerbitzua - Bermeoko Udala  |  Iker Jurado & Unax Navarro  |  DAW 2025/26");
		lblInfo.setFont(UIConstants.SMALL);
		lblInfo.setForeground(UIConstants.TEXT_SECONDARY);
		lblInfo.setHorizontalAlignment(SwingConstants.CENTER);
		lblInfo.setBounds(0, 680, UIConstants.WINDOW_W, 20);
		contentPane.add(lblInfo);

		new ControladorAdmin(this);
	}

	/**
	 * Dashboard txartel bat sortzen du ikono eta deskribapen batekin.
	 */
	private CardPanel createDashboardCard(String title, String description, ImageIcon icon,
			int x, int y, int w, int h) {
		CardPanel card = new CardPanel();
		card.setBounds(x, y, w, h);
		card.setCursor(new Cursor(Cursor.HAND_CURSOR));

		// Ikonoa
		JLabel lblIcon = new JLabel(icon);
		lblIcon.setBounds(30, 30, 52, 52);
		card.add(lblIcon);

		// Izenburua
		JLabel lblTitle = new JLabel(title);
		lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 22));
		lblTitle.setForeground(UIConstants.TEXT_PRIMARY);
		lblTitle.setBounds(100, 30, 350, 30);
		card.add(lblTitle);

		// Deskribapena
		JLabel lblDesc = new JLabel("<html>" + description + "</html>");
		lblDesc.setFont(UIConstants.BODY);
		lblDesc.setForeground(UIConstants.TEXT_SECONDARY);
		lblDesc.setBounds(100, 62, 380, 50);
		card.add(lblDesc);

		return card;
	}
}
