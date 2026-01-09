package Panel;

import javax.swing.JPanel;
import javax.swing.JScrollPane;

import Component.ControlBtn;
import Component.Menu;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JTable;
import java.sql.Connection;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import java.awt.Font;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Cursor;
import javax.swing.JTextArea;
public class InventoryPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField searchtxt;
	private JTable table;

	String defaultColor = "#1B1C1E";
	String defaultFont = "Lucida Sans Unicode";
	String secondaryColor = "#1F1F1F";
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	
	public InventoryPanel(Connection con, CardLayout cardLayout, JPanel cardPanel, JFrame mainFrame) {
		setSize(1000,700);
		setLayout(null);
		
		Menu menu = new Menu(cardLayout, cardPanel);
		menu.setBounds(0, 0, 200, 700);
		add(menu);
		
		JPanel inventory = new JPanel();
		inventory.setBounds(200, 0, 800, 700);
		add(inventory);
		inventory.setLayout(null);
		
		ControlBtn controlBtn = new ControlBtn(mainFrame);
		controlBtn.setBounds(720,0, 80,40);
		inventory.add(controlBtn);
		
		searchtxt = new JTextField();
		searchtxt.setBounds(437, 83, 250, 31);
		inventory.add(searchtxt);
		searchtxt.setColumns(10);
		
		JLabel searchbtn = new JLabel("Search");
		searchbtn.setFont(new Font(defaultFont, Font.PLAIN, 14));
		searchbtn.setOpaque(true);
		searchbtn.setBackground(Color.decode(defaultColor));
		searchbtn.setForeground(Color.WHITE);
		searchbtn.setHorizontalAlignment(SwingConstants.CENTER);
		searchbtn.setBounds(687, 83, 60, 31);
		inventory.add(searchbtn);
		
		String[] Columns = {"Name", "Price", "Quantity", "Category", "Description"};
		DefaultTableModel model = new DefaultTableModel(new Object[0][0], Columns);
		
		table = new JTable(model);
		table.setBackground(Color.decode(defaultColor));
		table.setForeground(Color.WHITE);
		
		JScrollPane tablePane = new JScrollPane(table);
		tablePane.setBounds(36, 151, 450, 326); // Set the bounds of the scroll pane
		inventory.add(tablePane);
		
		String sortList[] = {"Name [A-Z]", "Name [Z-A]", "Code"};
		JComboBox<String> comboProduct = new JComboBox<>(sortList);
		comboProduct.setEditable(false);
		comboProduct.setBounds(36, 92, 125, 22);
		inventory.add(comboProduct);
		
		JLabel addItem = new JLabel("Add");
		addItem.setBackground(Color.decode(defaultColor));
		addItem.setForeground(Color.WHITE);
		addItem.setFont(new Font(defaultFont, Font.PLAIN, 14));
		addItem.setHorizontalAlignment(SwingConstants.CENTER);
		addItem.setOpaque(true);
		addItem.setBounds(515, 551, 111, 31);
		inventory.add(addItem);
		
		JLabel updateItem = new JLabel("Reset");
		updateItem.setFont(new Font(defaultFont, Font.PLAIN, 14));
		updateItem.setHorizontalAlignment(SwingConstants.CENTER);
		updateItem.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		updateItem.setOpaque(true);
		updateItem.setBackground(Color.decode(defaultColor));
		updateItem.setForeground(Color.WHITE);
		updateItem.setBounds(515, 593, 111, 31);
		inventory.add(updateItem);
		
		JLabel resetItem = new JLabel("Update");
		resetItem.setFont(new Font(defaultFont, Font.PLAIN, 14));
		resetItem.setHorizontalAlignment(SwingConstants.CENTER);
		resetItem.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		resetItem.setOpaque(true);
		resetItem.setBackground(Color.decode(defaultColor));
		resetItem.setForeground(Color.WHITE);
		resetItem.setBounds(636, 551, 111, 31);
		inventory.add(resetItem);
		
		JLabel archiveItem = new JLabel("Archive");
		archiveItem.setFont(new Font(defaultFont, Font.PLAIN, 14));
		archiveItem.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		archiveItem.setHorizontalAlignment(SwingConstants.CENTER);
		archiveItem.setOpaque(true);
		archiveItem.setBackground(Color.decode(defaultColor));
		archiveItem.setForeground(Color.WHITE);
		archiveItem.setBounds(636, 593, 111, 31);
		inventory.add(archiveItem);
		
		JLabel addCategory = new JLabel("Add Category");
		addCategory.setFont(new Font(defaultFont, Font.PLAIN, 14));
		addCategory.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		addCategory.setHorizontalAlignment(SwingConstants.CENTER);
		addCategory.setOpaque(true);
		addCategory.setBackground(Color.decode(defaultColor));
		addCategory.setForeground(Color.WHITE);
		addCategory.setBounds(121, 585, 111, 31);
		inventory.add(addCategory);
		
		textField = new JTextField();
		textField.setBounds(515, 213, 232, 31);
		inventory.add(textField);
		textField.setColumns(10);
		
		textField_1 = new JTextField();
		textField_1.setBounds(515, 280, 232, 32);
		inventory.add(textField_1);
		textField_1.setColumns(10);
		
		textField_2 = new JTextField();
		textField_2.setBounds(515, 348, 232, 32);
		inventory.add(textField_2);
		textField_2.setColumns(10);
		
		JTextArea textArea = new JTextArea();
		textArea.setBounds(515, 416, 232, 61);
		inventory.add(textArea);
		
		JComboBox<String> comboBox_1 = new JComboBox<>();
		comboBox_1.setBounds(515, 513, 232, 22);
		inventory.add(comboBox_1);
		
		JLabel productName = new JLabel("Product Name");
		productName.setFont(new Font(defaultFont, Font.PLAIN, 14));
		productName.setBounds(515, 188, 100, 22);
		inventory.add(productName);
		
		JLabel productPrice = new JLabel("Product Price");
		productPrice.setFont(new Font(defaultFont, Font.PLAIN, 14));
		productPrice.setBounds(515, 255, 100, 22);
		inventory.add(productPrice);
		
		JLabel productQuantity = new JLabel("Product Quantity");
		productQuantity.setFont(new Font(defaultFont, Font.PLAIN, 14));
		productQuantity.setBounds(515, 323, 115, 22);
		inventory.add(productQuantity);
		
		JLabel productCategory = new JLabel("Product Category");
		productCategory.setFont(new Font(defaultFont, Font.PLAIN, 14));
		productCategory.setBounds(515, 484, 125, 22);
		inventory.add(productCategory);
		
		JLabel productDescription = new JLabel("Product Description");
		productDescription.setFont(new Font(defaultFont, Font.PLAIN, 14));
		productDescription.setBounds(515, 391, 135, 22);
		inventory.add(productDescription);
		
		String[] categoryColumn = {"Category"};
		DefaultTableModel categoryModel = new DefaultTableModel(new Object[0][0], categoryColumn);
		JTable categoryTable = new JTable(categoryModel);
		DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
		centerRenderer.setHorizontalAlignment(SwingConstants.CENTER); 
		categoryTable.getColumnModel().getColumn(0).setCellRenderer(centerRenderer); // Corrected index to 0
		
		JScrollPane categoryPane = new JScrollPane(categoryTable);
		categoryPane.setBounds(242, 488, 244, 149);
		inventory.add(categoryPane);
		
		JLabel Categorylbl = new JLabel("Product Category");
		Categorylbl.setFont(new Font(defaultFont, Font.PLAIN, 14));
		Categorylbl.setBounds(77, 512, 135, 22);
		inventory.add(Categorylbl);
		
		textField_3 = new JTextField();
		textField_3.setBounds(77, 543, 155, 31);
		inventory.add(textField_3);
		textField_3.setColumns(10);
	}
}
