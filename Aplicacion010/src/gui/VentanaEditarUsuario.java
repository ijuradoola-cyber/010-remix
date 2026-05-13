package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controller.ControladorAddUsuario;
import controller.ControladorEditarUsuario;

import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JComboBox;

public class VentanaEditarUsuario extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public JButton btnAdd = new JButton("Gehitu");
	public JButton btnEzbt = new JButton("Ezabatu");
	public JButton btnAld = new JButton("Aldatu");
	public JButton btnLog = new JButton("Login");
	public JButton btnAtz = new JButton("Atzera");
	public JButton btnGorde = new JButton("Gorde");
	public JTextField textNan = new JTextField();
	public JTextField textIzena = new JTextField();
	public JTextField textAbizenak = new JTextField();
	public JTextField textPasahitza = new JTextField();
	public JTextField textUsername = new JTextField();
	public JTextField textTelefonoa = new JTextField();
	public JTextField textHelbidea = new JTextField();
	public JTextField textPosta = new JTextField();
	public JComboBox comboBox = new JComboBox();
	private JLabel lblIzena;
	private JLabel lblNan;
	private JLabel lblAbizenak;
	private JLabel lblPasahitza;
	private JLabel lblUsername;
	private JLabel lblTelefonoa;
	private JLabel lblHelbidea;
	private JLabel lblPosta;
	private JLabel lblRola;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaEditarUsuario frame = new VentanaEditarUsuario();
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
	public VentanaEditarUsuario() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 750);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		setResizable(false);
		setLocationRelativeTo(null);

		btnAdd.setBounds(10, 144, 185, 69);
		contentPane.add(btnAdd);

		btnEzbt.setBounds(10, 223, 185, 69);
		contentPane.add(btnEzbt);

		btnAld.setBounds(10, 302, 185, 69);
		contentPane.add(btnAld);

		btnLog.setBounds(10, 381, 185, 69);
		contentPane.add(btnLog);

		btnAtz.setBounds(10, 460, 185, 69);
		contentPane.add(btnAtz);

		btnGorde.setBounds(808, 624, 120, 41);
		contentPane.add(btnGorde);

		textIzena.setFont(new Font("Tahoma", Font.PLAIN, 22));
		textIzena.setColumns(10);
		textIzena.setBounds(606, 214, 192, 51);
		contentPane.add(textIzena);

		lblIzena = new JLabel("Izena");
		lblIzena.setHorizontalAlignment(SwingConstants.CENTER);
		lblIzena.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
		lblIzena.setBounds(507, 224, 89, 21);
		contentPane.add(lblIzena);

		textNan.setFont(new Font("Tahoma", Font.PLAIN, 22));
		textNan.setColumns(10);
		textNan.setBounds(606, 110, 195, 51);
		contentPane.add(textNan);

		lblNan = new JLabel("NAN");
		lblNan.setHorizontalAlignment(SwingConstants.CENTER);
		lblNan.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
		lblNan.setBounds(507, 125, 89, 21);
		contentPane.add(lblNan);

		textAbizenak.setFont(new Font("Tahoma", Font.PLAIN, 22));
		textAbizenak.setColumns(10);
		textAbizenak.setBounds(606, 315, 192, 51);
		contentPane.add(textAbizenak);

		lblAbizenak = new JLabel("Abizenak");
		lblAbizenak.setHorizontalAlignment(SwingConstants.CENTER);
		lblAbizenak.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
		lblAbizenak.setBounds(467, 325, 139, 21);
		contentPane.add(lblAbizenak);

		textPasahitza.setFont(new Font("Tahoma", Font.PLAIN, 22));
		textPasahitza.setColumns(10);
		textPasahitza.setBounds(606, 500, 192, 51);
		contentPane.add(textPasahitza);

		lblPasahitza = new JLabel("Pasahitza");
		lblPasahitza.setHorizontalAlignment(SwingConstants.CENTER);
		lblPasahitza.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
		lblPasahitza.setBounds(467, 521, 139, 21);
		contentPane.add(lblPasahitza);

		textUsername.setFont(new Font("Tahoma", Font.PLAIN, 22));
		textUsername.setColumns(10);
		textUsername.setBounds(606, 412, 192, 51);
		contentPane.add(textUsername);

		lblUsername = new JLabel("Username");
		lblUsername.setHorizontalAlignment(SwingConstants.CENTER);
		lblUsername.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
		lblUsername.setBounds(467, 422, 139, 21);
		contentPane.add(lblUsername);

		lblTelefonoa = new JLabel("Telefonoa");
		lblTelefonoa.setHorizontalAlignment(SwingConstants.CENTER);
		lblTelefonoa.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
		lblTelefonoa.setBounds(863, 125, 139, 21);
		contentPane.add(lblTelefonoa);

		textTelefonoa = new JTextField();
		textTelefonoa.setFont(new Font("Tahoma", Font.PLAIN, 22));
		textTelefonoa.setColumns(10);
		textTelefonoa.setBounds(1012, 110, 195, 51);
		contentPane.add(textTelefonoa);
		textHelbidea.setFont(new Font("Tahoma", Font.PLAIN, 22));

		textHelbidea.setColumns(10);
		textHelbidea.setBounds(1012, 214, 192, 51);
		contentPane.add(textHelbidea);

		lblHelbidea = new JLabel("Helbidea");
		lblHelbidea.setHorizontalAlignment(SwingConstants.CENTER);
		lblHelbidea.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
		lblHelbidea.setBounds(881, 224, 121, 21);
		contentPane.add(lblHelbidea);
		textPosta.setFont(new Font("Tahoma", Font.PLAIN, 22));

		textPosta.setColumns(10);
		textPosta.setBounds(1012, 320, 192, 51);
		contentPane.add(textPosta);

		lblPosta = new JLabel("Posta");
		lblPosta.setHorizontalAlignment(SwingConstants.CENTER);
		lblPosta.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
		lblPosta.setBounds(897, 330, 89, 21);
		contentPane.add(lblPosta);

		lblRola = new JLabel("Rola");
		lblRola.setHorizontalAlignment(SwingConstants.CENTER);
		lblRola.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
		lblRola.setBounds(917, 411, 69, 21);
		contentPane.add(lblRola);

		comboBox.setFont(new Font("Tahoma", Font.PLAIN, 22));
		comboBox.setBounds(1012, 407, 192, 51);
		comboBox.addItem("Erabiltzailea");
		comboBox.addItem("Admin");
		contentPane.add(comboBox);

		new ControladorEditarUsuario(this);
	}

}
