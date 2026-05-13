package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controller.Controller;

import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JComboBox;

public class AddUsuario extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnAdd, btnEzbt, btnAld, btnLog, btnAtz, btnGorde;
	Controller controller = new Controller();
	private JTextField textIzena;
	private JLabel lblIzena;
	private JTextField textNan;
	private JLabel lblNan;
	private JTextField textAbizenak;
	private JLabel lblAbizenak;
	private JTextField textPasahitza;
	private JLabel lblPasahitza;
	private JTextField textUsername;
	private JLabel lblUsername;
	private JLabel lblTelefonoa;
	private JTextField textTelefonoa;
	private JTextField textHelbidea;
	private JLabel lblHelbidea;
	private JTextField textPosta;
	private JLabel lblPosta;
	private JLabel lblRola;
	private JComboBox comboBox;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddUsuario frame = new AddUsuario();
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
	public AddUsuario() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 750);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		setResizable(false);
		setLocationRelativeTo(null);

		btnAdd = new JButton("Gehitu");
		btnAdd.addActionListener(this);
		btnAdd.setBounds(10, 144, 185, 69);
		contentPane.add(btnAdd);

		btnEzbt = new JButton("Ezabatu");
		btnEzbt.addActionListener(this);
		btnEzbt.setBounds(10, 223, 185, 69);
		contentPane.add(btnEzbt);

		btnAld = new JButton("Aldatu");
		btnAld.addActionListener(this);
		btnAld.setBounds(10, 302, 185, 69);
		contentPane.add(btnAld);

		btnLog = new JButton("Login");
		btnLog.addActionListener(this);
		btnLog.setBounds(10, 381, 185, 69);
		contentPane.add(btnLog);

		btnAtz = new JButton("Atzera");
		btnAtz.addActionListener(this);
		btnAtz.setBounds(10, 460, 185, 69);
		contentPane.add(btnAtz);

		btnGorde = new JButton("Gorde");
		btnGorde.addActionListener(this);
		btnGorde.setBounds(880, 422, 89, 23);
		contentPane.add(btnGorde);

		textIzena = new JTextField();
		textIzena.setFont(new Font("Tahoma", Font.PLAIN, 22));
		textIzena.setColumns(10);
		textIzena.setBounds(391, 153, 192, 51);
		contentPane.add(textIzena);

		lblIzena = new JLabel("Izena");
		lblIzena.setHorizontalAlignment(SwingConstants.CENTER);
		lblIzena.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
		lblIzena.setBounds(292, 163, 89, 21);
		contentPane.add(lblIzena);

		textNan = new JTextField();
		textNan.setFont(new Font("Tahoma", Font.PLAIN, 22));
		textNan.setColumns(10);
		textNan.setBounds(391, 49, 195, 51);
		contentPane.add(textNan);

		lblNan = new JLabel("NAN");
		lblNan.setHorizontalAlignment(SwingConstants.CENTER);
		lblNan.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
		lblNan.setBounds(292, 64, 89, 21);
		contentPane.add(lblNan);

		textAbizenak = new JTextField();
		textAbizenak.setFont(new Font("Tahoma", Font.PLAIN, 22));
		textAbizenak.setColumns(10);
		textAbizenak.setBounds(391, 254, 192, 51);
		contentPane.add(textAbizenak);

		lblAbizenak = new JLabel("Abizenak");
		lblAbizenak.setHorizontalAlignment(SwingConstants.CENTER);
		lblAbizenak.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
		lblAbizenak.setBounds(252, 264, 139, 21);
		contentPane.add(lblAbizenak);

		textPasahitza = new JTextField();
		textPasahitza.setFont(new Font("Tahoma", Font.PLAIN, 22));
		textPasahitza.setColumns(10);
		textPasahitza.setBounds(391, 439, 192, 51);
		contentPane.add(textPasahitza);

		lblPasahitza = new JLabel("Pasahitza");
		lblPasahitza.setHorizontalAlignment(SwingConstants.CENTER);
		lblPasahitza.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
		lblPasahitza.setBounds(252, 460, 139, 21);
		contentPane.add(lblPasahitza);

		textUsername = new JTextField();
		textUsername.setFont(new Font("Tahoma", Font.PLAIN, 22));
		textUsername.setColumns(10);
		textUsername.setBounds(391, 351, 192, 51);
		contentPane.add(textUsername);

		lblUsername = new JLabel("Username");
		lblUsername.setHorizontalAlignment(SwingConstants.CENTER);
		lblUsername.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
		lblUsername.setBounds(252, 361, 139, 21);
		contentPane.add(lblUsername);

		lblTelefonoa = new JLabel("Telefonoa");
		lblTelefonoa.setHorizontalAlignment(SwingConstants.CENTER);
		lblTelefonoa.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
		lblTelefonoa.setBounds(682, 64, 113, 21);
		contentPane.add(lblTelefonoa);

		textTelefonoa = new JTextField();
		textTelefonoa.setColumns(10);
		textTelefonoa.setBounds(1003, 257, 103, 20);
		contentPane.add(textTelefonoa);

		textHelbidea = new JTextField();
		textHelbidea.setColumns(10);
		textHelbidea.setBounds(1003, 287, 103, 20);
		contentPane.add(textHelbidea);

		lblHelbidea = new JLabel("Helbidea");
		lblHelbidea.setHorizontalAlignment(SwingConstants.CENTER);
		lblHelbidea.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
		lblHelbidea.setBounds(674, 163, 121, 21);
		contentPane.add(lblHelbidea);

		textPosta = new JTextField();
		textPosta.setColumns(10);
		textPosta.setBounds(1003, 314, 103, 20);
		contentPane.add(textPosta);

		lblPosta = new JLabel("Posta");
		lblPosta.setHorizontalAlignment(SwingConstants.CENTER);
		lblPosta.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
		lblPosta.setBounds(682, 269, 89, 21);
		contentPane.add(lblPosta);

		lblRola = new JLabel("Rola");
		lblRola.setHorizontalAlignment(SwingConstants.CENTER);
		lblRola.setFont(new Font("Trebuchet MS", Font.BOLD, 24));
		lblRola.setBounds(702, 350, 69, 21);
		contentPane.add(lblRola);

		comboBox = new JComboBox();
		comboBox.setBounds(1003, 350, 103, 20);
		comboBox.addItem("Erabiltzailea");
		comboBox.addItem("Admin");
		contentPane.add(comboBox);

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (btnAdd == e.getSource()) {
			AddUsuario crear = new AddUsuario();
			crear.setVisible(true);
			this.dispose();
		}

		if (btnAld == e.getSource()) {
			EditarUsuario editar = new EditarUsuario();
			editar.setVisible(true);
			this.dispose();
		}

		if (btnEzbt == e.getSource()) {
			EliminarUsuario eliminar = new EliminarUsuario();
			eliminar.setVisible(true);
			this.dispose();
		}
		if (btnLog == e.getSource()) {
			VentanaLogin log = new VentanaLogin();
			log.setVisible(true);
			this.dispose();
		}
		if (btnAtz == e.getSource()) {
			Admin admin = new Admin();
			admin.setVisible(true);
			this.dispose();
		}
		if (btnGorde == e.getSource()) {
			String item = "";
			String[] datos = new String[9];

			datos[0] = textNan.getText();
			datos[1] = textIzena.getText();
			datos[2] = textAbizenak.getText();
			datos[3] = textUsername.getText();
			datos[4] = textPasahitza.getText();
			datos[5] = textTelefonoa.getText();
			datos[6] = textHelbidea.getText();
			datos[7] = textPosta.getText();

			item = comboBox.getSelectedItem().toString();

			if (item == "Admin") {
				datos[8] = "0";
			} else {
				datos[8] = "1";
			}

			controller.crearUsuario(datos);
		}

	}
}
