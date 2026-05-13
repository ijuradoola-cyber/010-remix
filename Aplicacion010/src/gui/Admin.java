package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;

public class Admin extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	JButton btnUsu, btnTem;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Admin frame = new Admin();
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
	public Admin() {
		setBackground(new Color(240, 240, 240));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 750);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		setResizable(false);
		setLocationRelativeTo(null);

		btnUsu = new JButton("Erabiltzaileak");
		btnUsu.addActionListener(this);
		btnUsu.setBounds(87, 253, 184, 58);
		contentPane.add(btnUsu);

		btnTem = new JButton("Gaiak");
		btnTem.addActionListener(this);
		btnTem.setBounds(87, 326, 184, 58);
		contentPane.add(btnTem);

	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (btnUsu == e.getSource()) {
			AdminUsuarios users = new AdminUsuarios();
			users.setVisible(true);
			this.dispose();
		}
		if (btnTem == e.getSource()) {
			AdminTemas temas = new AdminTemas();
			temas.setVisible(true);
			this.dispose();
		}

	}

}
