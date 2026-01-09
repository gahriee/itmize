package Panel;

import java.awt.CardLayout;
import java.awt.Font;
import java.sql.Connection;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import Component.ControlBtn;
import Component.Menu;
import javax.swing.JTable;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class OrderPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTable table_1;
	private JTable table;
	private JTextField textField;
	private JTextField textField_1;
	private JTable table_2;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;
	private JTextField textField_5;
	private JTextField textField_7;
	private JTextField textField_8;
	private JLabel total;

	public OrderPanel(Connection con, CardLayout cardLayout, JPanel cardPanel, JFrame mainFrame) {
		setSize(1000, 700);
		setLayout(null);
		
		Font font = new Font("Lucida Sans Unicode", Font.PLAIN, 14);
		
		Menu menu = new Menu(cardLayout, cardPanel);
		menu.setBounds(0, 0, 200, 700);
		add(menu);
		
		JPanel panel = new JPanel();
		panel.setBounds(200, 0, 800, 700);
		add(panel);
		panel.setLayout(null);
		
		ControlBtn controlBtn = new ControlBtn(mainFrame);
		controlBtn.setBounds(720,0, 80,40);
		panel.add(controlBtn);
		
		String[] cartColumn = {"Name", "Price", "Quantity", "Category", "Sub Total"};
		DefaultTableModel cartModel = new DefaultTableModel(new Object[0][0], cartColumn);
		table_1 = new JTable(cartModel);
		
		JScrollPane cartPane = new JScrollPane(table_1);
		cartPane.setBounds(354, 81, 405, 322);
		panel.add(cartPane);
		
		JLabel customerlbl = new JLabel("Customer");
		customerlbl.setFont(font);
		customerlbl.setBounds(18, 87, 67, 14);
		panel.add(customerlbl);
		
		table = new JTable();
		table.setBounds(39, 106, 284, 115);
		panel.add(table);
		
		JLabel productlbl = new JLabel("Product");
		productlbl.setFont(font);
		productlbl.setBounds(32, 253, 53, 14);
		panel.add(productlbl);
		
		textField = new JTextField();
		textField.setBounds(95, 78, 228, 30);
		panel.add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setBounds(95, 245, 228, 30);
		panel.add(textField_1);
		textField_1.setColumns(10);
		
		table_2 = new JTable();
		table_2.setBounds(39, 278, 284, 125);
		panel.add(table_2);
		
		JLabel customerNamelbl = new JLabel("Customer Name");
		customerNamelbl.setFont(font);
		customerNamelbl.setBounds(39, 414, 110, 20);
		panel.add(customerNamelbl);
		
		textField_2 = new JTextField();
		textField_2.setBounds(39, 436, 200, 30);
		panel.add(textField_2);
		textField_2.setColumns(10);
		
		JLabel customerNumberlbl = new JLabel("Customer Number");
		customerNumberlbl.setFont(font);
		customerNumberlbl.setBounds(39, 477, 126, 20);
		panel.add(customerNumberlbl);
		
		textField_3 = new JTextField();
		textField_3.setBounds(39, 499, 200, 30);
		panel.add(textField_3);
		textField_3.setColumns(10);
		
		JLabel productNamelbl = new JLabel("Product Name");
		productNamelbl.setFont(font);
		productNamelbl.setBounds(263, 414, 101, 20);
		panel.add(productNamelbl);
		
		textField_4 = new JTextField();
		textField_4.setBounds(263, 436, 200, 30);
		panel.add(textField_4);
		textField_4.setColumns(10);
		
		JLabel productPricelbl = new JLabel("Product Price");
		productPricelbl.setFont(font);
		productPricelbl.setBounds(263, 477, 95, 20);
		panel.add(productPricelbl);
		
		textField_5 = new JTextField();
		textField_5.setBounds(263, 499, 200, 30);
		panel.add(textField_5);
		textField_5.setColumns(10);
		
		JLabel orderQuantitylbl = new JLabel("Order Quantity");
		orderQuantitylbl.setFont(font);
		orderQuantitylbl.setBounds(263, 539, 110, 20);
		panel.add(orderQuantitylbl);
		
		textField_7 = new JTextField();
		textField_7.setBounds(263, 560, 200, 30);
		panel.add(textField_7);
		textField_7.setColumns(10);
		
		textField_8 = new JTextField();
		textField_8.setBounds(659, 420, 100, 30);
		panel.add(textField_8);
		textField_8.setColumns(10);
		
		Total = new JLabel("Total");
		Total.setBounds(603, 428, 46, 14);
		panel.add(Total);
	}
	
}
