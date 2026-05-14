package gui;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTable;

public class MenuTrabajador extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	
	public JButton btnTramiteak;
	public JButton btnInformazioa;
	public JButton btnBesteS;
	public JButton btnKontzultak;
	public JButton btnAtzera;
	public JButton btnIrten;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MenuTrabajador frame = new MenuTrabajador();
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
	public MenuTrabajador() {
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 750);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		// Boton tramiteak
		
		btnTramiteak = new JButton("Tramiteak");
		btnTramiteak.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnTramiteak.setBounds(103, 201, 121, 20);
		contentPane.add(btnTramiteak);
		
		// Boton informazioa
		
		btnInformazioa = new JButton("Informazioa");
		btnInformazioa.setBounds(103, 251, 121, 20);
		contentPane.add(btnInformazioa);
		
		// Boton beste sailak
		
		btnBesteS = new JButton("Beste Sailak");
		btnBesteS.setBounds(103, 302, 121, 20);
		contentPane.add(btnBesteS);
		
		// Boton kontzultak
		
		btnKontzultak = new JButton("Kontzultak");
		btnKontzultak.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnKontzultak.setBounds(103, 352, 121, 20);
		contentPane.add(btnKontzultak);
		
		// Boton atzera
		
		btnAtzera = new JButton("Atzera");
		btnAtzera.setBounds(73, 396, 84, 20);
		contentPane.add(btnAtzera);
		
		// Boton irten
		
		btnIrten = new JButton("Irten");
		btnIrten.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnIrten.setBounds(190, 396, 84, 20);
		contentPane.add(btnIrten);
		
		table = new JTable();
		table.setBounds(367, 127, 847, 480);
		contentPane.add(table);

	}
}
