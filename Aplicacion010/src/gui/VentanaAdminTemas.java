package gui;

import java.awt.Color;
import java.awt.Font;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import gui.style.CardPanel;
import gui.style.IconFactory;
import gui.style.SidebarPanel;
import gui.style.UIConstants;

import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;	

public class VentanaAdminTemas extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public JButton btnAdd;
	public JButton btnEzbt;
	public JButton btnAld;
	public JButton btnAtz;

	/**
	 * Create the frame.
	 */
	public VentanaAdminTemas() {
		setTitle("010 Zerbitzua - Gaiak");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, UIConstants.WINDOW_W, UIConstants.WINDOW_H);
		setResizable(false);
		setLocationRelativeTo(null);

		contentPane = new JPanel();
		contentPane.setBackground(UIConstants.BG_MAIN);
		contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
		contentPane.setLayout(null);
		setContentPane(contentPane);

		SidebarPanel sidebar = new SidebarPanel();
		sidebar.setBounds(0, 0, UIConstants.SIDEBAR_WIDTH, UIConstants.WINDOW_H);
		contentPane.add(sidebar);

		JLabel lblLogo = new JLabel("");
		lblLogo.setIcon(new ImageIcon("images/logo.png"));
		lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
		lblLogo.setBounds(30, 15, 160, 55);
		sidebar.add(lblLogo);

		JLabel lblSection = new JLabel("GAIAK");
		lblSection.setFont(new Font("Segoe UI", Font.BOLD, 11));
		lblSection.setForeground(new Color(120, 160, 190));
		lblSection.setBounds(20, 90, 180, 16);
		sidebar.add(lblSection);

		btnAdd = SidebarPanel.createNavButton("Gehitu", IconFactory.addIcon(16, new Color(180, 200, 220)), false);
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

		int cx = UIConstants.SIDEBAR_WIDTH + 40;
		int contentW = UIConstants.WINDOW_W - UIConstants.SIDEBAR_WIDTH - 80;

		JLabel lblTitle = new JLabel("Gaien Kudeaketa");
		lblTitle.setFont(UIConstants.TITLE);
		lblTitle.setForeground(UIConstants.TEXT_PRIMARY);
		lblTitle.setBounds(cx, 30, 500, 36);
		contentPane.add(lblTitle);

		JLabel lblDesc = new JLabel("Aukeratu alboko menuko aukera bat gaiekin lan egiteko");
		lblDesc.setFont(UIConstants.BODY);
		lblDesc.setForeground(UIConstants.TEXT_SECONDARY);
		lblDesc.setBounds(cx, 70, 600, 22);
		contentPane.add(lblDesc);

		CardPanel cardAdd = createActionCard("Gai berria gehitu", "Tramite edo sail berri bat gehitu sistemara",
				IconFactory.addIcon(36, UIConstants.SUCCESS), cx, 120, contentW, 130, btnAdd);
		contentPane.add(cardAdd);

		CardPanel cardDel = createActionCard("Gaia ezabatu", "Lehendik dagoen gai bat sistematik kendu",
				IconFactory.deleteIcon(36, UIConstants.DANGER), cx, 270, contentW, 130, btnEzbt);
		contentPane.add(cardDel);

		CardPanel cardEdit = createActionCard("Gaia aldatu", "Gai baten izena eguneratu",
				IconFactory.editIcon(36, UIConstants.WARNING), cx, 420, contentW, 130, btnAld);
		contentPane.add(cardEdit);

		setVisible(true);
	}

	private CardPanel createActionCard(String title, String desc, ImageIcon icon, int x, int y, int w, int h, JButton destino) {	
		CardPanel card = new CardPanel();
		card.setBounds(x, y, w, h);
		
		card.setCursor(new Cursor(Cursor.HAND_CURSOR));

		card.addMouseListener(new MouseAdapter() {
		    @Override
		    public void mouseClicked(MouseEvent e) {
		        destino.doClick();
		    }
		});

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