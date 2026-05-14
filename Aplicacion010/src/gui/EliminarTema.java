package gui;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import controller.Controller;
import gui.style.CardPanel;
import gui.style.IconFactory;
import gui.style.ModernButton;
import gui.style.ModernTextField;
import gui.style.SidebarPanel;
import gui.style.UIConstants;

/**
 * Gaia ezabatzeko leihoa.
 *
 * @author Iker Jurado & Unax Navarro
 */
public class EliminarTema extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textTema;
	private ModernButton btnGorde;
	Controller controller = new Controller();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					EliminarTema frame = new EliminarTema();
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
	public EliminarTema() {
		setTitle("010 Zerbitzua - Gaia Ezabatu");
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

		JButton btnAddNav = SidebarPanel.createNavButton("Gehitu", IconFactory.addIcon(16, new Color(180, 200, 220)), false);
		btnAddNav.setBounds(0, 115, UIConstants.SIDEBAR_WIDTH, 44);
		btnAddNav.addActionListener(e -> {
			AddTema add = new AddTema();
			add.setVisible(true);
			dispose();
		});
		sidebar.add(btnAddNav);

		JButton btnEzbtNav = SidebarPanel.createNavButton("Ezabatu", IconFactory.deleteIcon(16, Color.WHITE), true);
		btnEzbtNav.setBounds(0, 162, UIConstants.SIDEBAR_WIDTH, 44);
		sidebar.add(btnEzbtNav);

		JButton btnAldNav = SidebarPanel.createNavButton("Aldatu", IconFactory.editIcon(16, new Color(180, 200, 220)), false);
		btnAldNav.setBounds(0, 209, UIConstants.SIDEBAR_WIDTH, 44);
		btnAldNav.addActionListener(e -> {
			EditarTema edit = new EditarTema();
			edit.setVisible(true);
			dispose();
		});
		sidebar.add(btnAldNav);

		JButton btnAtz = SidebarPanel.createNavButton("Atzera", IconFactory.backIcon(16, new Color(180, 200, 220)), false);
		btnAtz.setBounds(0, 295, UIConstants.SIDEBAR_WIDTH, 44);
		btnAtz.addActionListener(e -> {
			AdminTemas temas = new AdminTemas();
			temas.setVisible(true);
			dispose();
		});
		sidebar.add(btnAtz);

		// ── Eduki nagusia ───────────────────────────────────────
		int cx = UIConstants.SIDEBAR_WIDTH + 40;

		JLabel lblTitle = new JLabel("Gaia ezabatu");
		lblTitle.setFont(UIConstants.TITLE);
		lblTitle.setForeground(UIConstants.TEXT_PRIMARY);
		lblTitle.setBounds(cx, 25, 500, 36);
		contentPane.add(lblTitle);

		JLabel lblDesc = new JLabel("Sartu ezabatu nahi den gaiaren izena");
		lblDesc.setFont(UIConstants.BODY);
		lblDesc.setForeground(UIConstants.TEXT_SECONDARY);
		lblDesc.setBounds(cx, 62, 600, 20);
		contentPane.add(lblDesc);

		// ── Formulario txartela ─────────────────────────────────
		CardPanel formCard = new CardPanel();
		formCard.setBounds(cx, 110, 600, 320);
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

		JLabel lblWarnDesc = new JLabel("Gaia behin betiko ezabatuko da sistematik.");
		lblWarnDesc.setFont(UIConstants.BODY);
		lblWarnDesc.setForeground(UIConstants.TEXT_SECONDARY);
		lblWarnDesc.setBounds(95, 56, 450, 20);
		formCard.add(lblWarnDesc);

		// Gaia izena
		JLabel lblTema = new JLabel("Gaiaren izena");
		lblTema.setFont(UIConstants.LABEL_FONT);
		lblTema.setForeground(UIConstants.TEXT_SECONDARY);
		lblTema.setBounds(30, 120, 200, 18);
		formCard.add(lblTema);

		textTema = new ModernTextField("Gaiaren izena sartu");
		textTema.setBounds(30, 144, 540, UIConstants.INPUT_HEIGHT);
		formCard.add(textTema);

		// Ezabatu botoia
		btnGorde = new ModernButton("Ezabatu", UIConstants.DANGER, UIConstants.DANGER_HOVER);
		btnGorde.setIconLeft(IconFactory.deleteIcon(16, Color.WHITE));
		btnGorde.setFont(new Font("Segoe UI", Font.BOLD, 15));
		btnGorde.setBounds(30, 230, 200, 50);
		btnGorde.addActionListener(this);
		formCard.add(btnGorde);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (btnGorde == e.getSource()) {
			controller.eliminarTema(textTema.getText());
		}
	}
}
