package gui;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JComboBox;

public class TrabajadorKontzultak extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textUrtea;
	private JTable table;
	private JTextField textSailaTramitea;

	/**
	 * Create the frame.
	 */
	public TrabajadorKontzultak() {
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1300, 750);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JButton btnAtzera = new JButton("Atzera");
		btnAtzera.setBounds(73, 542, 84, 20);
		contentPane.add(btnAtzera);

		JButton btnIrten = new JButton("Irten");
		btnIrten.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnIrten.setBounds(190, 542, 84, 20);
		contentPane.add(btnIrten);

		textUrtea = new JTextField();
		textUrtea.setBounds(130, 130, 96, 18);
		contentPane.add(textUrtea);
		textUrtea.setColumns(10);

		JLabel lblUrtea = new JLabel("Urtea");
		lblUrtea.setBounds(161, 108, 44, 12);
		contentPane.add(lblUrtea);

		JLabel lblHilea = new JLabel("Hilea");
		lblHilea.setBounds(161, 174, 44, 12);
		contentPane.add(lblHilea);

		JComboBox<String> cbHilea = new JComboBox<>();
		cbHilea.addItem("Urtarrila");
		cbHilea.addItem("Otsaila");
		cbHilea.addItem("Martxoa");
		cbHilea.addItem("Apirila");
		cbHilea.addItem("Maiatza");
		cbHilea.addItem("Ekaina");
		cbHilea.addItem("Uztaila");
		cbHilea.addItem("Abuztua");
		cbHilea.addItem("Iraila");
		cbHilea.addItem("Urria");
		cbHilea.addItem("Azaroa");
		cbHilea.addItem("Abendua");
		cbHilea.setBounds(130, 210, 96, 20);
		contentPane.add(cbHilea);

		JLabel lblHizkuntza = new JLabel("Hizkuntza");
		lblHizkuntza.setBounds(149, 259, 56, 12);
		contentPane.add(lblHizkuntza);

		JComboBox<String> cbHizkuntza = new JComboBox<>();
		cbHizkuntza.addItem("Euskera");
		cbHizkuntza.addItem("Gaztelera");
		cbHizkuntza.setBounds(130, 281, 96, 20);
		contentPane.add(cbHizkuntza);

		JLabel lblGaia = new JLabel("Gaia");
		lblGaia.setBounds(161, 332, 44, 12);
		contentPane.add(lblGaia);

		JComboBox<String> cbGaia = new JComboBox<>();
		cbGaia.addItem("Tramitea");
		cbGaia.addItem("Informazioa");
		cbGaia.addItem("Beste Saila");
		cbGaia.setBounds(130, 366, 96, 20);
		contentPane.add(cbGaia);

		table = new JTable();
		table.setBounds(367, 127, 847, 480);
		contentPane.add(table);

		JLabel lblSailaTramitea = new JLabel("Sailak/Tramiteak");
		lblSailaTramitea.setBounds(140, 410, 96, 12);
		contentPane.add(lblSailaTramitea);

		textSailaTramitea = new JTextField();
		textSailaTramitea.setBounds(130, 439, 96, 18);
		contentPane.add(textSailaTramitea);
		textSailaTramitea.setColumns(10);

		JButton btnBilatu = new JButton("Bilatu");
		btnBilatu.setBounds(130, 488, 84, 20);
		contentPane.add(btnBilatu);

	}
}
