package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.ImageIcon;

public class VentanaLogin extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaLogin frame = new VentanaLogin();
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
	public VentanaLogin() {
		setTitle("010 Zerbitzua - Bermeoko Udala");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 750);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel logoBermeo = new JLabel("");
		logoBermeo.setIcon(new ImageIcon(
				"C:\\Users\\1AWA-14\\Desktop\\RETO\\reto-unavarrocas\\Aplicacion010\\images\\logo_login.png"));
		logoBermeo.setBounds(147, 72, 358, 197);
		contentPane.add(logoBermeo);

		JLabel imagenFondo = new JLabel("");
		imagenFondo.setIcon(
				new ImageIcon("C:\\Users\\1AWA-14\\Desktop\\RETO\\reto-unavarrocas\\Aplicacion010\\images\\login.png"));
		imagenFondo.setBounds(-211, 10, 1497, 715);
		contentPane.add(imagenFondo);

	}
}
