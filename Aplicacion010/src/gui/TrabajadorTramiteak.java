package gui;

import java.awt.Color;
import java.awt.Component;
import java.awt.EventQueue;
import java.awt.Font;

import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import gui.style.CardPanel;
import gui.style.IconFactory;
import gui.style.SidebarPanel;
import gui.style.UIConstants;

import java.awt.GridLayout;
import java.util.ArrayList;

public class TrabajadorTramiteak extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public JButton btnTramiteak;
	public JButton btnInformazioa;
	public JButton btnBesteS;
	public JButton btnKontzultak;
	public JButton btnAtzera;
	public JButton btnIrten;
	public JButton btnGorde;
	public JPanel panelTramiteak;
	
	private ButtonGroup grupoRadio = new ButtonGroup();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TrabajadorTramiteak frame = new TrabajadorTramiteak();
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
	public TrabajadorTramiteak() {
		setTitle("010 Zerbitzua - Tramiteak");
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
				IconFactory.documentIcon(16, Color.WHITE), true);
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
				IconFactory.listIcon(16, new Color(180, 200, 220)), false);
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

		JLabel lblTitle = new JLabel("Tramiteak");
		lblTitle.setFont(UIConstants.TITLE);
		lblTitle.setForeground(UIConstants.TEXT_PRIMARY);
		lblTitle.setBounds(cx, 25, 500, 36);
		contentPane.add(lblTitle);

		JLabel lblDesc = new JLabel("Kudeatu herritarren tramiteak");
		lblDesc.setFont(UIConstants.BODY);
		lblDesc.setForeground(UIConstants.TEXT_SECONDARY);
		lblDesc.setBounds(cx, 62, 600, 20);
		contentPane.add(lblDesc);

		// Eduki txartela — altura reducida para dejar hueco al botón
		CardPanel card = new CardPanel();
		card.setBounds(cx, 100, contentW, 535);
		contentPane.add(card);

		panelTramiteak = new JPanel();
		panelTramiteak.setBackground(Color.WHITE);
		panelTramiteak.setBounds(15, 15, contentW - 30, 505);
		panelTramiteak.setLayout(new GridLayout(0, 1, 10, 10));
		card.add(panelTramiteak);

		// ── Botoia "Gorde" ──────────────────────────────────────
		btnGorde = new JButton("Gorde");
		btnGorde.setFont(new Font("Segoe UI", Font.BOLD, 14));
		btnGorde.setBackground(new Color(30, 120, 200));
		btnGorde.setForeground(Color.WHITE);
		btnGorde.setFocusPainted(false);
		btnGorde.setBorderPainted(false);
		btnGorde.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
		// Posicionado en la parte inferior del área derecha, centrado horizontalmente
		btnGorde.setBounds(cx + (contentW - 120) / 2, 650, 120, 36);
		contentPane.add(btnGorde);
	}
	
	public void cargaTramiteak(ArrayList<String> tramiteak) {
	    
		panelTramiteak.removeAll();

	    for (String nombre : tramiteak) {
	    	
	        JRadioButton rb = new JRadioButton(nombre);
	        rb.setFont(new Font("Segoe UI", Font.PLAIN, 13));
	        rb.setBackground(Color.WHITE);
	        rb.setForeground(new Color(40, 40, 40));
	        rb.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

	        grupoRadio.add(rb);
	        panelTramiteak.add(rb);
	        
	    }

	    panelTramiteak.revalidate();
	    panelTramiteak.repaint();
	}
	
	public String getSeleccionado() {
		
	    // Se recorren todos los componentes de panelTramiteak
		for (Component c : panelTramiteak.getComponents()) {
	    	
	        // Unicamente se tienen en cuenta los que son un radioButton y si estan seleccionados
			if (c instanceof JRadioButton rb && rb.isSelected()) {
	        	
	            return rb.getText();
	            
	        }
	        
	    }
	    
	    return null;
	}
}