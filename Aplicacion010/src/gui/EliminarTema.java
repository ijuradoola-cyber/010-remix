package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controller.Controller;

import java.awt.Color;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JButton;

public class EliminarTema extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textTema;
	private JButton btnGorde;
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
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(128, 128, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblAtala = new JLabel("Atala");
		lblAtala.setBounds(335, 55, 43, 21);
		lblAtala.setHorizontalAlignment(SwingConstants.CENTER);
		lblAtala.setFont(new Font("Trebuchet MS", Font.BOLD, 18));
		contentPane.add(lblAtala);

		textTema = new JTextField();
		textTema.setColumns(10);
		textTema.setBounds(277, 87, 147, 20);
		contentPane.add(textTema);

		btnGorde = new JButton("Gorde");
		btnGorde.addActionListener(this);
		btnGorde.setBounds(309, 134, 89, 23);
		contentPane.add(btnGorde);

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (btnGorde == e.getSource()) {
			controller.eliminarTema(textTema.getText());
		}

	}
}
