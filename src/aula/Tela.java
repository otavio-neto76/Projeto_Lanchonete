package aula;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.ComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.border.EmptyBorder;


public class Tela extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JRadioButton rdMedia;
	private JRadioButton rdPequena;
	private JRadioButton rdGrande;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Tela frame = new Tela();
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
	@SuppressWarnings("deprecation")
	public Tela() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 723, 471);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 234));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\3558116-fast-food-french-fries-snacks_107838 (2).png"));
		lblNewLabel.setBounds(21, 0, 54, 54);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_2 = new JLabel("Faça seu Pedido:");
		lblNewLabel_2.setForeground(new Color(255, 0, 0));
		lblNewLabel_2.setFont(new Font("Comic Sans MS", Font.PLAIN, 18));
		lblNewLabel_2.setBounds(85, 20, 149, 22);
		contentPane.add(lblNewLabel_2);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 255, 255));
		panel.setBounds(10, 53, 687, 368);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Escolha seu lanche: ");
		lblNewLabel_1.setBounds(104, 42, 97, 14);
		panel.add(lblNewLabel_1);
		
		String [] lanches = {"Selecione...","X Burguer", "X Tudo", "X Salada"};
		JComboBox comboBoxLanche = new JComboBox(lanches);
		comboBoxLanche.setBounds(104, 67, 97, 22);
		panel.add(comboBoxLanche);
		
		JLabel lblNewLabel_3 = new JLabel("Escolha o tamanho:");
		lblNewLabel_3.setBounds(104, 112, 97, 14);
		panel.add(lblNewLabel_3);
		
		rdGrande = new JRadioButton("Grande");
		
		rdGrande.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				rdMedia.setSelected(false);
				rdPequena.setSelected(false);
			}
			
		});
		rdGrande.setBounds(104, 133, 67, 23);
		panel.add(rdGrande);
		
		rdMedia = new JRadioButton("Média");
		rdMedia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				rdGrande.setSelected(false);
				rdPequena.setSelected(false);
			}
		});
		rdMedia.setBounds(193, 133, 67, 23);
		panel.add(rdMedia);
		
		rdPequena = new JRadioButton("Pequena");
		rdPequena.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				rdGrande.setSelected(false);
				rdMedia.setSelected(false);
			}
		});
		rdPequena.setBounds(281, 133, 77, 23);
		panel.add(rdPequena);
		
		JLabel lblNewLabel_3_1 = new JLabel("Escolha a bebida:");
		lblNewLabel_3_1.setBounds(104, 178, 97, 14);
		panel.add(lblNewLabel_3_1);
		
		String[] bebidas = {"Selecione...", "Coca Cola", "Fanta Laranja", "Sprite"};
		JComboBox comboBoxBebida = new JComboBox(bebidas);
		comboBoxBebida.setBounds(104, 203, 97, 22);
		panel.add(comboBoxBebida);
		
		JLabel lblNewLabel_3_1_1 = new JLabel("Adicionais:");
		lblNewLabel_3_1_1.setBounds(104, 244, 67, 14);
		panel.add(lblNewLabel_3_1_1);
		
		JCheckBox chckBacon = new JCheckBox("Bacon");
		chckBacon.setBounds(104, 265, 97, 23);
		panel.add(chckBacon);
		
		JCheckBox chckCheddar = new JCheckBox("Cheddar");
		chckCheddar.setBounds(104, 291, 97, 23);
		panel.add(chckCheddar);
		
		JCheckBox chckPicles = new JCheckBox("Picles");
		chckPicles.setBounds(104, 317, 97, 23);
		panel.add(chckPicles);
		
		JButton btnPedir = new JButton("Pedir");
		btnPedir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		btnPedir.setBackground(new Color(255, 155, 155));
		btnPedir.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\anydo_104098 (1).png"));
		btnPedir.setBounds(550, 306, 127, 51);
		panel.add(btnPedir);
		
		JLabel lblNewLabel_4 = new JLabel("");
		lblNewLabel_4.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\burgers_cafe_food_restaurant_icon_226128.png"));
		lblNewLabel_4.setBounds(46, 26, 48, 48);
		panel.add(lblNewLabel_4);
		
		JLabel lblNewLabel_5 = new JLabel("");
		lblNewLabel_5.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\potato_food_france_fries_french_icon_212597.png"));
		lblNewLabel_5.setBounds(56, 95, 33, 48);
		panel.add(lblNewLabel_5);
		
		JLabel lblNewLabel_5_1 = new JLabel("");
		lblNewLabel_5_1.setIcon(new ImageIcon("C:\\Users\\visit0051\\Downloads\\fast-food-icons-freecoke-soda_107427.png"));
		lblNewLabel_5_1.setBounds(46, 165, 48, 60);
		panel.add(lblNewLabel_5_1);
		
		
		
		
		

	

	}
}
