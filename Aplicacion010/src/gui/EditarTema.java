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
 * Gaia editatzeko leihoa.
 *
 * @author Iker Jurado & Unax Navarro
 */
public class EditarTema extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textOld;
	private JTextField textNew;
	private ModernButton btnGorde;
	Controller controller = new Controller();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					EditarTema frame = new EditarTema();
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
	public EditarTema() {
		setTitle("010 Zerbitzua - Gaia Aldatu");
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

		JButton btnEzbtNav = SidebarPanel.createNavButton("Ezabatu", IconFactory.deleteIcon(16, new Color(180, 200, 220)), false);
		btnEzbtNav.setBounds(0, 162, UIConstants.SIDEBAR_WIDTH, 44);
		btnEzbtNav.addActionListener(e -> {
			EliminarTema elim = new EliminarTema();
			elim.setVisible(true);
			dispose();
		});
		sidebar.add(btnEzbtNav);

		JButton btnAldNav = SidebarPanel.createNavButton("Aldatu", IconFactory.editIcon(16, Color.WHITE), true);
		btnAldNav.setBounds(0, 209, UIConstants.SIDEBAR_WIDTH, 44);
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

		JLabel lblTitle = new JLabel("Gaia aldatu");
		lblTitle.setFont(UIConstants.TITLE);
		lblTitle.setForeground(UIConstants.TEXT_PRIMARY);
		lblTitle.setBounds(cx, 25, 500, 36);
		contentPane.add(lblTitle);

		JLabel lblDesc = new JLabel("Sartu gaiaren izen zaharra eta izen berria");
		lblDesc.setFont(UIConstants.BODY);
		lblDesc.setForeground(UIConstants.TEXT_SECONDARY);
		lblDesc.setBounds(cx, 62, 600, 20);
		contentPane.add(lblDesc);

		// ── Formulario txartela ─────────────────────────────────
		CardPanel formCard = new CardPanel();
		formCard.setBounds(cx, 110, 600, 380);
		contentPane.add(formCard);

		// Izen zaharra
		JLabel lblOld = new JLabel("Oraingo izena");
		lblOld.setFont(UIConstants.LABEL_FONT);
		lblOld.setForeground(UIConstants.TEXT_SECONDARY);
		lblOld.setBounds(30, 30, 200, 18);
		formCard.add(lblOld);

		textOld = new ModernTextField("Gaiaren oraingo izena");
		textOld.setBounds(30, 54, 540, UIConstants.INPUT_HEIGHT);
		formCard.add(textOld);

		// Izen berria
		JLabel lblNew = new JLabel("Izen berria");
		lblNew.setFont(UIConstants.LABEL_FONT);
		lblNew.setForeground(UIConstants.TEXT_SECONDARY);
		lblNew.setBounds(30, 130, 200, 18);
		formCard.add(lblNew);

		textNew = new ModernTextField("Gaiaren izen berria");
		textNew.setBounds(30, 154, 540, UIConstants.INPUT_HEIGHT);
		formCard.add(textNew);

		// Gorde botoia
		btnGorde = new ModernButton("Aldaketak gorde", UIConstants.WARNING, new Color(220, 140, 10));
		btnGorde.setIconLeft(IconFactory.saveIcon(16, Color.WHITE));
		btnGorde.setFont(new Font("Segoe UI", Font.BOLD, 15));
		btnGorde.setBounds(30, 250, 220, 50);
		btnGorde.addActionListener(this);
		formCard.add(btnGorde);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (btnGorde == e.getSource()) {
			String[] datos = new String[2];
			datos[0] = textOld.getText();
			datos[1] = textNew.getText();
			controller.modificarTema(datos);
		}
	}
}
