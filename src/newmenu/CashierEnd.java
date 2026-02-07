package newmenu;

import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.ImageIcon;
import javax.swing.Timer;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class CashierEnd extends javax.swing.JFrame {

    public CashierEnd() 
    {
        initComponents();
        setimage();
        
        // Gumawa ng timer na nag-u-update ng oras kada segundo
        Timer timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            updateDateLabel(); 
            }
        });
        timer.start();
        
        // ActionListener para sa EnterOrderId JTextField
        EnterOrderId.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int orderId = Integer.parseInt(EnterOrderId.getText());
                showOrderDetailsInTable(orderId);
            }
        });
    }
    
    //Pag lagay ng picture ng logo ng JandJ
    public void setimage()
    {
        ImageIcon image1 = new ImageIcon(getClass().getResource("/Food/icon.jpg")); 
        Image img = image1.getImage().getScaledInstance(jandj.getWidth(), jandj.getHeight(), Image.SCALE_SMOOTH);
        jandj.setIcon(new ImageIcon(img));
    }

    //Para sa pagupdate ng date
    private void updateDateLabel() 
    {
        // Kunin ang kasalukuyang petsa at oras
        Date currentDate = new Date();
        // IFormat ang petsa at oras
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");
        String formattedDate = dateFormat.format(currentDate);
        String formattedTime= timeFormat.format(currentDate);
        // Itakda ang formatted na petsa at oras sa label
        todaydate.setText("Date: " + formattedDate + "  |  Time: " + formattedTime );
    }
    
    //Pagpapakita ng data sa table
    private double showOrderDetailsInTable(int orderId) {
    double totalPrice = 0.00;

    try (Connection connection = DBConnection.getConnection()) {
        // Query para kunin ang data batay sa order ID
        String selectQuery = "SELECT item_name, quantity, total_price FROM confirmedorders WHERE order_id = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(selectQuery)) {
            preparedStatement.setInt(1, orderId);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                // I-update ang Table gamit ang nakuha na data
                DefaultTableModel model = (DefaultTableModel) ShowProducts.getModel();
                model.setRowCount(0); // Clear existing rows

                while (resultSet.next()) {
                    String itemName = resultSet.getString("item_name");
                    int quantity = resultSet.getInt("quantity");
                    double itemTotalPrice = resultSet.getDouble("total_price");

                    // Format the itemTotalPrice with two decimal places
                    String formattedPrice = String.format("%.2f", itemTotalPrice);

                    // Idagdag ang bagong row sa Table
                    model.addRow(new Object[]{itemName, quantity, formattedPrice});

                    // Mag-accumulate ng total price
                    totalPrice += itemTotalPrice;
                }
            }
        }
    } catch (SQLException ex) {
        // I-handle ang anumang SQL exceptions
        ex.printStackTrace();
    }

    return totalPrice;
}

    
    // Pang gawa ng resibo
    private void generateReceipt() 
    {
        // Kunin ang impormasyon mula sa UI components (order ID, total price, atbp.)
        int orderId = Integer.parseInt(EnterOrderId.getText()); 
        double totalPrice = Double.parseDouble(ShowTotalPrice.getText());

        // Gumawa ng content ng resibo gamit ang order ID at total price
        StringBuilder receiptContent = new StringBuilder("<html><style>" +
                "body { font-family: 'Copperplate Gothic Light'; font-size: 14pt; }" +
                "</style>" +
                "<br>Order ID: " + orderId + "<br>Total Price: ₱" + totalPrice + "<br><br>");

        // Kunin ang data mula sa Table
        DefaultTableModel model = (DefaultTableModel) ShowProducts.getModel();
        int rowCount = model.getRowCount();
        int columnCount = model.getColumnCount();

        receiptContent.append("Ordered Items:<br>");

        // Uliting ang pagkuha ng data sa mga rows at columns ng table
        for (int row = 0; row < rowCount; row++) {
            for (int col = 0; col < columnCount; col++) {
                // Append data to the receipt content
                receiptContent.append(model.getColumnName(col)).append(": ").append(model.getValueAt(row, col)).append(" | ");
            }
            receiptContent.append("<br>");
        }

        receiptContent.append("<br>Thank you for your purchase!</html>");

        // Ipakita ang resibo sa isang popup
        JOptionPane.showMessageDialog(null, receiptContent.toString(), "Receipt", JOptionPane.INFORMATION_MESSAGE);
    }

    // Isinasaad ng flag na 'to kung ang order ay nabayaran na o hindi
    private boolean isOrderPaid = false; 
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        titlepanel = new javax.swing.JPanel();
        jjtitle = new javax.swing.JLabel();
        todaydate = new javax.swing.JLabel();
        PanelPaid = new javax.swing.JPanel();
        TablePanel = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        ShowProducts = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        EnterId = new javax.swing.JLabel();
        EnterOrderId = new javax.swing.JTextField();
        EnterCashRecieved = new javax.swing.JTextField();
        EnterCash = new javax.swing.JLabel();
        Change = new javax.swing.JLabel();
        ShowChange = new javax.swing.JLabel();
        TotalPrice = new javax.swing.JLabel();
        ShowTotalPrice = new javax.swing.JLabel();
        PaidButton = new javax.swing.JButton();
        PrintButton = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        PanelLogo = new javax.swing.JPanel();
        jandj = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("J&J Menu Cashier");
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("/Food/icon.jpg")));
        setResizable(false);

        titlepanel.setBackground(new java.awt.Color(119, 51, 0));

        jjtitle.setBackground(new java.awt.Color(121, 85, 72));
        jjtitle.setFont(new java.awt.Font("Copperplate Gothic Bold", 1, 24)); // NOI18N
        jjtitle.setForeground(new java.awt.Color(238, 204, 136));
        jjtitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jjtitle.setText("J&J'S MENU ");

        todaydate.setBackground(new java.awt.Color(238, 204, 136));
        todaydate.setFont(new java.awt.Font("Copperplate Gothic Bold", 1, 12)); // NOI18N
        todaydate.setForeground(new java.awt.Color(238, 204, 136));
        todaydate.setText("DATE");

        javax.swing.GroupLayout titlepanelLayout = new javax.swing.GroupLayout(titlepanel);
        titlepanel.setLayout(titlepanelLayout);
        titlepanelLayout.setHorizontalGroup(
            titlepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, titlepanelLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(jjtitle, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(todaydate, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        titlepanelLayout.setVerticalGroup(
            titlepanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(titlepanelLayout.createSequentialGroup()
                .addComponent(jjtitle, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addComponent(todaydate, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        PanelPaid.setBackground(new java.awt.Color(210, 140, 70));

        ShowProducts.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "FoodName", "Quantity", "Price"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane2.setViewportView(ShowProducts);

        javax.swing.GroupLayout TablePanelLayout = new javax.swing.GroupLayout(TablePanel);
        TablePanel.setLayout(TablePanelLayout);
        TablePanelLayout.setHorizontalGroup(
            TablePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, TablePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addContainerGap())
        );
        TablePanelLayout.setVerticalGroup(
            TablePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(TablePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        EnterId.setFont(new java.awt.Font("Copperplate Gothic Bold", 1, 12)); // NOI18N
        EnterId.setText("Enter Order Id :");

        EnterOrderId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EnterOrderIdActionPerformed(evt);
            }
        });

        EnterCashRecieved.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EnterCashRecievedActionPerformed(evt);
            }
        });

        EnterCash.setFont(new java.awt.Font("Copperplate Gothic Bold", 1, 12)); // NOI18N
        EnterCash.setText("Cash Recieved : ");

        Change.setFont(new java.awt.Font("Copperplate Gothic Bold", 1, 12)); // NOI18N
        Change.setText("Change :");

        ShowChange.setFont(new java.awt.Font("Copperplate Gothic Bold", 1, 12)); // NOI18N
        ShowChange.setText("0");

        TotalPrice.setFont(new java.awt.Font("Copperplate Gothic Bold", 1, 12)); // NOI18N
        TotalPrice.setText("Total Price :");

        ShowTotalPrice.setFont(new java.awt.Font("Copperplate Gothic Bold", 1, 12)); // NOI18N
        ShowTotalPrice.setText("0");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(EnterId)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(EnterOrderId))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(TotalPrice, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(EnterCash, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(Change, javax.swing.GroupLayout.Alignment.LEADING))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(EnterCashRecieved)
                            .addComponent(ShowChange, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(ShowTotalPrice, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(30, 30, 30))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(EnterId, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EnterOrderId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(TotalPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ShowTotalPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(21, 21, 21)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(EnterCash, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(EnterCashRecieved, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Change, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ShowChange, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        PaidButton.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        PaidButton.setText("Paid");
        PaidButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PaidButtonActionPerformed(evt);
            }
        });

        PrintButton.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        PrintButton.setText("Print Reciept");
        PrintButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PrintButtonActionPerformed(evt);
            }
        });

        jButton3.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        jButton3.setText("New Order");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NewOrderButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout PanelPaidLayout = new javax.swing.GroupLayout(PanelPaid);
        PanelPaid.setLayout(PanelPaidLayout);
        PanelPaidLayout.setHorizontalGroup(
            PanelPaidLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelPaidLayout.createSequentialGroup()
                .addContainerGap(38, Short.MAX_VALUE)
                .addGroup(PanelPaidLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(PanelPaidLayout.createSequentialGroup()
                        .addComponent(PaidButton, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(PrintButton, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButton3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(TablePanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(38, Short.MAX_VALUE))
        );
        PanelPaidLayout.setVerticalGroup(
            PanelPaidLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelPaidLayout.createSequentialGroup()
                .addContainerGap(10, Short.MAX_VALUE)
                .addComponent(TablePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, Short.MAX_VALUE)
                .addGroup(PanelPaidLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PrintButton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(PanelPaidLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(PaidButton, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(59, Short.MAX_VALUE))
        );

        PanelLogo.setBackground(new java.awt.Color(238, 204, 136));

        javax.swing.GroupLayout PanelLogoLayout = new javax.swing.GroupLayout(PanelLogo);
        PanelLogo.setLayout(PanelLogoLayout);
        PanelLogoLayout.setHorizontalGroup(
            PanelLogoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelLogoLayout.createSequentialGroup()
                .addContainerGap(79, Short.MAX_VALUE)
                .addComponent(jandj, javax.swing.GroupLayout.PREFERRED_SIZE, 323, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(74, Short.MAX_VALUE))
        );
        PanelLogoLayout.setVerticalGroup(
            PanelLogoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelLogoLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jandj, javax.swing.GroupLayout.PREFERRED_SIZE, 292, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
            .addComponent(titlepanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                .addComponent(PanelLogo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(PanelPaid, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(titlepanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PanelPaid, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(PanelLogo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void EnterOrderIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EnterOrderIdActionPerformed
    try {
        // Kunin ang entered order ID mula sa text field
        int orderId = Integer.parseInt(EnterOrderId.getText());

        // Tawagin ang method para ipakita ang order details at kunin ang total price
        double totalPrice = showOrderDetailsInTable(orderId);

        // I-update ang ShowTotalPrice JLabel gamit ang computed na total price
        String formattedTotalPrice = String.format("%.2f", totalPrice);
        ShowTotalPrice.setText(formattedTotalPrice);
    } catch (NumberFormatException ex) {
        ex.printStackTrace(); 
        }
    }//GEN-LAST:event_EnterOrderIdActionPerformed

    private void EnterCashRecievedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EnterCashRecievedActionPerformed
    try {
        // Kunin ang entered na halaga ng cash mula sa EnterCashRecieved TextField
        double cashReceived = Double.parseDouble(EnterCashRecieved.getText());
        
        // Kunin ang total price mula sa ShowTotalPrice JLabel
        double totalPrice = Double.parseDouble(ShowTotalPrice.getText());

        // Kung ang cash na natanggap ay mas maliit kaysa sa total price, magbigay ng error message
        if (cashReceived < totalPrice) {
            String error = "<html><span style='font-family: Copperplate Gothic Bold; font-size: 14pt;'>Total Price is Greater than Cash Received</span></html>";   
            JOptionPane.showMessageDialog(this, error, "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            // Kung hindi, i-compute ang sukli at ipakita ito sa ShowChange JLabel
            double sukli = cashReceived - totalPrice;

            // Format the sukli variable with two decimal places
            String formattedSukli = String.format("%.2f", sukli);

            ShowChange.setText(formattedSukli);
        }
    } catch (NumberFormatException ex) {
        // Handle the case where the input is not a valid double
        ex.printStackTrace(); // You might want to handle this more gracefully in your application
    }
    }//GEN-LAST:event_EnterCashRecievedActionPerformed

    private void PaidButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PaidButtonActionPerformed
    try {
    // Kunin ang entered order ID mula sa text field
    String orderIdStr = EnterOrderId.getText();

    if (orderIdStr.isEmpty()) {
        // Show an error message if the order ID is empty
        String errorMessage = "<html><span style='font-family: Copperplate Gothic Light; font-size: 14pt;'>Please enter an order ID first.</span></html>";
        JOptionPane.showMessageDialog(this, errorMessage, "Error", JOptionPane.ERROR_MESSAGE);
    } else {
        // Convert the order ID to an integer
        int orderId = Integer.parseInt(orderIdStr);

        // Kunin ang mga halaga mula sa UI components
        double totalPrice = Double.parseDouble(ShowTotalPrice.getText());
        double cashReceived = Double.parseDouble(EnterCashRecieved.getText());

        // I-compute ang sukli
        double cashChange = cashReceived - totalPrice;

        try {
            // I-insert ang bayad na order sa database
            DBConnection.insertPaidOrder(orderId, totalPrice, cashReceived, cashChange);

            // Magpakita ng success popup pag nastore sa database yung bayad na orders
            String successMessage = "<html><span style='font-family: Copperplate Gothic Bold; font-size: 14pt;'>Order paid successfully!.</span></html>";
            JOptionPane.showMessageDialog(this, successMessage, "Success", JOptionPane.INFORMATION_MESSAGE);

        } catch (SQLException ex) {
            // I-handle ang anumang SQL exceptions
            ex.printStackTrace();
            // Ipakita ang mensahe ng error o i-handle ang exception ayon sa kailangan
        } finally {
            // I-set ang flag na nagpapahiwatig na nabayaran na ang order
            isOrderPaid = true;
        }
    }
} catch (NumberFormatException ex) {
    // Handle the case where the entered order ID is not a valid integer
    ex.printStackTrace();
}
    }//GEN-LAST:event_PaidButtonActionPerformed

    private void PrintButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PrintButtonActionPerformed
        if (isOrderPaid) {
            generateReceipt();
        } else {
            String error = "<html><span style='font-family: Copperplate Gothic Light; font-size: 14pt;'>Please pay the order first.</span></html>";   
            JOptionPane.showMessageDialog(this, error);
        }      
    }//GEN-LAST:event_PrintButtonActionPerformed

    private void NewOrderButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NewOrderButtonActionPerformed
    // I-clear ang Table
    DefaultTableModel model = (DefaultTableModel) ShowProducts.getModel();
    model.setRowCount(0);
    
    // I-reset ang mga components para sa bagong order
    EnterOrderId.setText("");
    ShowTotalPrice.setText(String.valueOf(0));
    EnterCashRecieved.setText("");
    ShowChange.setText(String.valueOf(0));

    // I-reset ang mga flag
    isOrderPaid = false;
        }//GEN-LAST:event_NewOrderButtonActionPerformed

    public static void main(String args[]) 
    {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CashierEnd.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> {
            new CashierEnd().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Change;
    private javax.swing.JLabel EnterCash;
    private javax.swing.JTextField EnterCashRecieved;
    private javax.swing.JLabel EnterId;
    private javax.swing.JTextField EnterOrderId;
    private javax.swing.JButton PaidButton;
    private javax.swing.JPanel PanelLogo;
    private javax.swing.JPanel PanelPaid;
    private javax.swing.JButton PrintButton;
    private javax.swing.JLabel ShowChange;
    private javax.swing.JTable ShowProducts;
    private javax.swing.JLabel ShowTotalPrice;
    private javax.swing.JPanel TablePanel;
    private javax.swing.JLabel TotalPrice;
    private javax.swing.JButton jButton3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel jandj;
    private javax.swing.JLabel jjtitle;
    private javax.swing.JPanel titlepanel;
    private javax.swing.JLabel todaydate;
    // End of variables declaration//GEN-END:variables
}
