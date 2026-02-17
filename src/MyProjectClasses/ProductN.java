package MyProjectClasses;
import javax.swing.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;
import java.sql.Connection;

public class ProductN extends JFrame implements ActionListener {
    JLabel productIdLabel, nameLabel, quantityLabel, priceLabel, categoryLabel, titleLabel, closeLabel;
    JTextField productIdField, nameField, quantityField, priceField;
    JComboBox<String> categoryDropdown;
    JButton addButton, editButton, deleteButton, clearButton;
    JTable productTable;
    JScrollPane scrollPane;


    public ProductN() {
        setTitle("Products");
//        setSize(1000, 550);
        setBounds(245,140, 1000, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        productIdLabel = new JLabel("Product ID:");
        productIdLabel.setBounds(370, 20, 80, 20);
        add(productIdLabel);

        productIdField = new JTextField();
        productIdField.setBounds(470, 20, 150, 20);
        add(productIdField);

        nameLabel = new JLabel("Name:");
        nameLabel.setBounds(370, 50, 80, 20);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(470, 50, 150, 20);
        add(nameField);

        quantityLabel = new JLabel("Quantity:");
        quantityLabel.setBounds(370, 80, 80, 20);
        add(quantityLabel);

        quantityField = new JTextField();
        quantityField.setBounds(470, 80, 150, 20);
        add(quantityField);

        priceLabel = new JLabel("Price:");
        priceLabel.setBounds(370, 110, 80, 20);
        add(priceLabel);

        priceField = new JTextField();
        priceField.setBounds(470, 110, 150, 20);
        add(priceField);

        categoryLabel = new JLabel("Category:");
        categoryLabel.setBounds(370, 140, 80, 20);
        add(categoryLabel);

        String[] categories = {"Fruits", "Vegetables", "Cold Drinks"};
        categoryDropdown = new JComboBox<>(categories);
        categoryDropdown.setBounds(470, 140, 150, 20);
        add(categoryDropdown);

        addButton = new JButton("Add");
        addButton.setBounds(350, 180, 80, 30);
        addButton.addActionListener(this);
        addButton.setFocusPainted(false);
        addButton.addMouseListener(new java.awt.event.MouseAdapter() {   // hover effects code
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                addButton.setBackground(Color.GREEN); // Change background on hover
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                addButton.setBackground(UIManager.getColor("control")); // Revert color on exit
            }
        });
        add(addButton);

        editButton = new JButton("Edit");
        editButton.setBounds(440, 180, 80, 30);
        editButton.addActionListener(this);
        editButton.setFocusPainted(false);
        editButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                editButton.setBackground(Color.GREEN); // Change background on hover
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                editButton.setBackground(UIManager.getColor("control")); // Revert color on exit
            }
        });
        add(editButton);

        deleteButton = new JButton("Delete");
        deleteButton.setBounds(530, 180, 80, 30);
        deleteButton.addActionListener(this);
        deleteButton.setFocusPainted(false);
        deleteButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                deleteButton.setBackground(Color.GREEN); // Change background on hover
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                deleteButton.setBackground(UIManager.getColor("control")); // Revert color on exit
            }
        });
        add(deleteButton);

        clearButton = new JButton("Clear");
        clearButton.setBounds(620, 180, 80, 30);
        clearButton.addActionListener(this);
        clearButton.setFocusPainted(false);
        clearButton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                clearButton.setBackground(Color.GREEN); // Change background on hover
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                clearButton.setBackground(UIManager.getColor("control")); // Revert color on exit
            }
        });
        add(clearButton);

        closeLabel = new JLabel("X");
        closeLabel.setBounds(730, 10, 20, 20);
        closeLabel.setForeground(Color.RED);
        closeLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        closeLabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
//                dispose(); // Close the frame
                setVisible(false);
            }
        });
        add(closeLabel);
        
        // Table creation
        String[] columns = {"Product ID", "Name", "Quantity", "Price", "Category"};
        Object[][] data = new Object[10][5]; // 10 rows initially

        DefaultTableModel model = new DefaultTableModel(data, columns);
        productTable = new JTable(model);
        scrollPane = new JScrollPane(productTable);
        scrollPane.setBounds(50, 250, 900, 200);
        add(scrollPane);

        setVisible(true);
    }


    public void actionPerformed(ActionEvent e) {
        // Handle button actions here
        int productId_field = Integer.parseInt( productIdField.getText() );
        String productName_field = nameField.getText();
        String quantity_field =  quantityField.getText();
        String price_field = priceField.getText();
        String category_dropdown = categoryDropdown.getSelectedItem().toString() ;
        
        
//        String url = "jdbc:mysql://localhost:3306/InventoryManagement";
        String url = "jdbc:mysql://localhost:3306/";
        String userName = "root";
        String password = "saad17@#..";
       
        
        if (e.getSource() == addButton) {
            // Add functionality
            
            try{
			
//                String url = "jdbc:mysql://localhost:3306/";
//                String userName = "root";
//                String password = "saad17@#..";

                Connection conn = DriverManager.getConnection(url, userName, password);

                //Statement creation
                Statement stm = conn.createStatement();

                //Execute-query
                String query = "use InventoryManagement";
                String query1 = "insert into Manage_Products(Product_Id , Product_name, Quantity, Prize, Category)"
                                + " values("+productId_field+", '"+productName_field+"', '"+quantity_field+"', '"+price_field+"', '"
                                + category_dropdown + "' )";
                //stm.executeQuery(query); will not work because it returns us a result set 
                stm.execute(query);
                stm.execute(query1);
                
                stm.close();

                //connection close
                conn.close();


                System.out.println("Table values inserted Successfully");
            }
            catch(Exception ae)
            {
                    ae.printStackTrace();
            }
            
            
//            JOptionPane.showMessageDialog(this, "Add button clicked");
        } else if (e.getSource() == editButton) {
            // Edit functionality
            try{
		
		Connection conn = DriverManager.getConnection(url, userName, password);
		
//                String query1 = "Update Manage_Products set Product_id = ?, Product_name = ?,"
//                        + "Quantity = ?, Prize = ?, Category = ? where Product_id = ?";
                String query1 = "Update Manage_Products set Product_id ="+productId_field+",Product_name = '"+productName_field+"', "
                        + "Quantity = '"+quantity_field+"', Prize = '"+price_field+"', Category = '"+category_dropdown+"' "
                        + "where Product_id = "+productId_field;
				
		//Statement creation
                Statement stm = conn.createStatement();
//		PreparedStatement pstm = conn.prepareStatement(query1);
                String query = "use InventoryManagement";
                stm.executeUpdate(query);
                int rows_effected = stm.executeUpdate(query1);
                
                if(rows_effected > 0)
                {
                    JOptionPane.showMessageDialog(this, " Values Updated Successfully");
                }
                else{
                    JOptionPane.showMessageDialog(this, "Values not updated");
                }
		
		
		stm.close();
		//connection close
		conn.close();
		
		
		System.out.println("Table values Updated Successfully");
		}
		catch(Exception ae)
		{
			ae.printStackTrace();
		}

//            JOptionPane.showMessageDialog(this, "Edit button clicked");
        } else if (e.getSource() == deleteButton) {
            // Delete functionality
            try {
                // Establish the connection
//                String url = "jdbc:mysql://localhost:3306/your_database_name";
                Connection conn = DriverManager.getConnection(url, userName, password);

                // Specify the database
                Statement stm = conn.createStatement();
                String query = "use InventoryManagement";
                stm.executeUpdate(query);

                // Perform the delete operation
                String deleteQuery = "DELETE FROM Manage_Products WHERE Product_id = "+productId_field;
                int rowsAffected = stm.executeUpdate(deleteQuery);

                // Handle the delete result as needed
                // (e.g., check rowsAffected value for success/failure)
                
                if(rowsAffected > 0)
                {
                    JOptionPane.showMessageDialog(this, " Values Deleted Successfully");
                }
                else{
                    JOptionPane.showMessageDialog(this, "Values not Deleted");
                }

                // Close resources
                stm.close();
                conn.close();
            } catch (SQLException ae) {
                ae.printStackTrace();
            }

//            JOptionPane.showMessageDialog(this, "Delete button clicked");
        } else if (e.getSource() == clearButton) {
            // Clear functionality
            productIdField.setText("");
            nameField.setText("");
            quantityField.setText("");
            priceField.setText("");
            categoryDropdown.setSelectedIndex(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ProductN();
        });
    }
}
