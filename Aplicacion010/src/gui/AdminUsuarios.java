package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AdminUsuarios extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JButton btnAdd, btnEzbt, btnAld, btnLog, btnAtz;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AdminUsuarios frame = new AdminUsuarios();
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
	public AdminUsuarios() {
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
		btnAdd.setBounds(10, 138, 185, 69);
		contentPane.add(btnAdd);

		btnEzbt = new JButton("Ezabatu");
		btnEzbt.addActionListener(this);
		btnEzbt.setBounds(10, 217, 185, 69);
		contentPane.add(btnEzbt);

		btnAld = new JButton("Aldatu");
		btnAld.addActionListener(this);
		btnAld.setBounds(10, 296, 185, 69);
		contentPane.add(btnAld);

		btnLog = new JButton("Login");
		btnLog.addActionListener(this);
		btnLog.setBounds(10, 375, 185, 69);
		contentPane.add(btnLog);

		btnAtz = new JButton("Atzera");
		btnAtz.addActionListener(this);
		btnAtz.setBounds(10, 454, 185, 69);
		contentPane.add(btnAtz);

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

	}
}
