package gui;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.JRadioButton;
import java.awt.GridLayout;

public class TrabajadorTramiteak extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	public JRadioButton radio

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
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 750);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnTramiteak = new JButton("Tramiteak");
		btnTramiteak.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnTramiteak.setBounds(103, 201, 121, 20);
		contentPane.add(btnTramiteak);
		
		JButton btnInformazioa = new JButton("Informazioa");
		btnInformazioa.setBounds(103, 251, 121, 20);
		contentPane.add(btnInformazioa);
		
		JButton btnBesteS = new JButton("Beste Sailak");
		btnBesteS.setBounds(103, 302, 121, 20);
		contentPane.add(btnBesteS);
		
		JButton btnAtzera = new JButton("Atzera");
		btnAtzera.setBounds(73, 396, 84, 20);
		contentPane.add(btnAtzera);
		
		JButton btnIrten = new JButton("Irten");
		btnIrten.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnIrten.setBounds(190, 396, 84, 20);
		contentPane.add(btnIrten);
		
		JButton btnKontzultak = new JButton("Kontzultak");
		btnKontzultak.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnKontzultak.setBounds(103, 352, 121, 20);
		contentPane.add(btnKontzultak);
		
		JPanel panelTramiteak = new JPanel();
		panelTramiteak.setBounds(385, 0, 901, 713);
		contentPane.add(panelTramiteak);
		panelTramiteak.setLayout(new GridLayout(1, 3, 0, 0));

	}
}
