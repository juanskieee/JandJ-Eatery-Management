package newmenu;

import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.Timer;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.table.DefaultTableModel;
import java.sql.SQLException;


public class CustomerEnd extends javax.swing.JFrame {

    public CustomerEnd() {
        initComponents();        
        setimage();
        updateDateLabel();
        updateTotalLabel();
            
        // Gumawa ng timer na nag-u-update ng oras kada segundo
        Timer timer = new Timer(1000, new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
        updateDateLabel(); 
        }
        });
        timer.start();
        
        
        c1.addChangeListener(new ChangeListener() {
        @Override
        public void stateChanged(ChangeEvent e) {
            updatePrice(price1, (int) c1.getValue());
            updateTable(c1, "Afritada", 180.00);
            updateTotalLabel();
        }
        });
        c2.addChangeListener(new ChangeListener() {
        @Override
        public void stateChanged(ChangeEvent e) {
            updatePrice(price2, (int) c2.getValue());
            updateTable(c2, "Adobo Manok", 190.00);
            updateTotalLabel();
        }
        });
    
        c3.addChangeListener(new ChangeListener() {
        @Override
        public void stateChanged(ChangeEvent e) {
            updatePrice(price3, (int) c3.getValue());
            updateTable(c3, "Bulalo", 220.00);
            updateTotalLabel();
        }
        });

        c4.addChangeListener(new ChangeListener() {
        @Override
        public void stateChanged(ChangeEvent e) {
            updatePrice(price4, (int) c4.getValue());
            updateTable(c4, "Menudo", 180.00);
            updateTotalLabel();
        }
        });

        c5.addChangeListener(new ChangeListener() {
        @Override
        public void stateChanged(ChangeEvent e) {
            updatePrice(price5, (int) c5.getValue());
            updateTable(c5, "Sinigang na Baboy", 190.00);
            updateTotalLabel();
        }
        });

        c6.addChangeListener(new ChangeListener() {
        @Override
        public void stateChanged(ChangeEvent e) {
            updatePrice(price6, (int) c6.getValue());
            updateTable(c6, "Sisig", 170.00);
            updateTotalLabel();
        }
        });

        c7.addChangeListener(new ChangeListener() {
        @Override
        public void stateChanged(ChangeEvent e) {
            updatePrice(price7, (int) c7.getValue());
            updateTable(c7, "Fried Chicken", 200.00);
            updateTotalLabel();
        }
        });

        c8.addChangeListener(new ChangeListener() {
        @Override
        public void stateChanged(ChangeEvent e) {
            updatePrice(price8, (int) c8.getValue());
            updateTable(c8, "Kare - Kare", 120.00);
            updateTotalLabel();
        }
        });

        c9.addChangeListener(new ChangeListener() {
        @Override
        public void stateChanged(ChangeEvent e) {
            updatePrice(price9, (int) c9.getValue());
            updateTable(c9, "Tinolang Manok", 140.00);
            updateTotalLabel();
        }
        });

        c10.addChangeListener(new ChangeListener() {
        @Override
        public void stateChanged(ChangeEvent e) {
            updatePrice(price10, (int) c10.getValue());
            updateTable(c10, "Nilagang Baboy", 210.00);
            updateTotalLabel();
        }
        });
        
        c11.addChangeListener(new ChangeListener() {
        @Override
        public void stateChanged(ChangeEvent e) {
            updatePrice(price11, (int) c11.getValue());
            updateTable(c11, "Bicol Express", 150.00);
            updateTotalLabel();
        }
        });
        
        c12.addChangeListener(new ChangeListener() {
        @Override
        public void stateChanged(ChangeEvent e) {
            updatePrice(price12, (int) c12.getValue());
            updateTable(c12, "Lechon Pating", 130.00);
            updateTotalLabel();
        }
        });
        
        // Paggamit ng ActionListener para sa Reset button
        Reset.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
        ResetActionPerformed(e);
        }
        });
        }
    
    private int orderId;
    private double totalPrice = 0.0;
    private boolean orderConfirmed = false;

    // Paglagay ng picture ng mga pagkain
    public void setimage()
    {
        ImageIcon image1 = new ImageIcon(getClass().getResource("/Food/Afritada.jpg")); 
        ImageIcon image2 = new ImageIcon(getClass().getResource("/Food/Adobo.jpg"));
        ImageIcon image3 = new ImageIcon(getClass().getResource("/Food/Bulalo.jpg"));
        ImageIcon image4 = new ImageIcon(getClass().getResource("/Food/Menudo.jpg"));
        ImageIcon image5 = new ImageIcon(getClass().getResource("/Food/Sinigang.jpg"));
        ImageIcon image6 = new ImageIcon(getClass().getResource("/Food/Sisig.jpg"));
        ImageIcon image7 = new ImageIcon(getClass().getResource("/Food/FriedC.jpg"));
        ImageIcon image8 = new ImageIcon(getClass().getResource("/Food/KareKare.jpg"));
        ImageIcon image9 = new ImageIcon(getClass().getResource("/Food/Tinola.jpg"));
        ImageIcon image10 = new ImageIcon(getClass().getResource("/Food/Nilaga.jpg"));
        ImageIcon image11 = new ImageIcon(getClass().getResource("/Food/Bicol Express.jpg"));
        ImageIcon image12 = new ImageIcon(getClass().getResource("/Food/Pating.jpg"));

        Image img = image1.getImage().getScaledInstance(q1.getWidth(), q1.getHeight(), Image.SCALE_SMOOTH);
        Image img2 = image2.getImage().getScaledInstance(q2.getWidth(), q2.getHeight(), Image.SCALE_SMOOTH);
        Image img3 = image3.getImage().getScaledInstance(q3.getWidth(), q3.getHeight(), Image.SCALE_SMOOTH);
        Image img4 = image4.getImage().getScaledInstance(q4.getWidth(), q4.getHeight(), Image.SCALE_SMOOTH);
        Image img5 = image5.getImage().getScaledInstance(q5.getWidth(), q5.getHeight(), Image.SCALE_SMOOTH);
        Image img6 = image6.getImage().getScaledInstance(q6.getWidth(), q6.getHeight(), Image.SCALE_SMOOTH);
        Image img7 = image7.getImage().getScaledInstance(q7.getWidth(), q7.getHeight(), Image.SCALE_SMOOTH);
        Image img8 = image8.getImage().getScaledInstance(q8.getWidth(), q8.getHeight(), Image.SCALE_SMOOTH);
        Image img9 = image9.getImage().getScaledInstance(q9.getWidth(), q9.getHeight(), Image.SCALE_SMOOTH);
        Image img10 = image10.getImage().getScaledInstance(q10.getWidth(), q10.getHeight(), Image.SCALE_SMOOTH);
        Image img11 = image11.getImage().getScaledInstance(q11.getWidth(), q11.getHeight(), Image.SCALE_SMOOTH);
        Image img12 = image12.getImage().getScaledInstance(q12.getWidth(), q12.getHeight(), Image.SCALE_SMOOTH);
        
        q1.setIcon(new ImageIcon(img));
        q2.setIcon(new ImageIcon(img2));
        q3.setIcon(new ImageIcon(img3));
        q4.setIcon(new ImageIcon(img4));
        q5.setIcon(new ImageIcon(img5));
        q6.setIcon(new ImageIcon(img6));
        q7.setIcon(new ImageIcon(img7));
        q8.setIcon(new ImageIcon(img8));
        q9.setIcon(new ImageIcon(img9));
        q10.setIcon(new ImageIcon(img10));
        q11.setIcon(new ImageIcon(img11));
        q12.setIcon(new ImageIcon(img12));

    }    
    
    // Para sa pag-update ng petsa
    private void updateDateLabel() 
    {
        // Kunin ang kasalukuyang petsa at oras
        Date kasalukuyangPetsa = new Date();

        // I-format ang petsa at oras
        SimpleDateFormat pormatongPetsa = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat pormatongOras = new SimpleDateFormat("HH:mm:ss");

        String pinaayosNaPetsa = pormatongPetsa.format(kasalukuyangPetsa);
        String pinaayosNaOras = pormatongOras.format(kasalukuyangPetsa);

        // I-set ang naayos na petsa at oras sa label
        todaydate.setText("Petsa: " + pinaayosNaPetsa + "  |  Oras: " + pinaayosNaOras);
    }
    
    //Pang update ng totale price sa baba ng table
     private void updateTotalLabel() 
    {
        // Kalkulahin ang kabuuang halaga ng mga ini-order
        double total = calculateTotal();
        
        // I-set ang nararapat na halaga sa label na nagpapakita ng kabuuang halaga
        PriceTotal.setText(String.format("%.2f", total));
    }
     
    // Method para kunin ang base price batay sa index
    private double getBasePrice(int index) 
    {
        switch (index) {
            case 1:
                return 180.00;
            case 2:
                return 150.00;
            case 3:
                return 220.00;
            case 4:
                return 160.00;
            case 5:
                return 190.00;
            case 6:
                return 170.00;
            case 7:
                return 200.00;
            case 8:
                return 120.00;
            case 9:
                return 140.00;
            case 10:
                return 210.00;
            case 11:
                return 210.00;
            case 12:
                return 210.00;
            default:
                return 0.00;
            }
    }
    
    // Method para i-update ang presyo kapag tumaas ang spinners
    private void updatePrice(javax.swing.JLabel priceLabel, int quantity) 
    {
        // Itakda ang base na presyo para sa bawat item
        double basePrice;

        if (priceLabel == price1) {
            basePrice = 180.00;
        } else if (priceLabel == price2) {
            basePrice = 150.00;
        } else if (priceLabel == price3) {
            basePrice = 220.00;
        } else if (priceLabel == price4) {
            basePrice = 160.00;
        } else if (priceLabel == price5) {
            basePrice = 190.00;
        } else if (priceLabel == price6) {
            basePrice = 170.00;
        } else if (priceLabel == price7) {
            basePrice = 200.00;
        } else if (priceLabel == price8) {
            basePrice = 120.00;
        } else if (priceLabel == price9) {
            basePrice = 140.00;
        } else if (priceLabel == price10) {
            basePrice = 210.00;
        } else if (priceLabel == price11) {
            basePrice = 150.00;
        } else if (priceLabel == price12) {
            basePrice = 130.00;
        } else {
            // Sa default, i-set ang base na presyo sa 0.00 kung hindi kilala ang label
            basePrice = 0.00;
        }

        // Kung ang quantity ay mas mataas sa 0, i-calculate ang kabuuang presyo
        double totalPrice = quantity > 0 ? basePrice * quantity : basePrice;

        // I-update ang label ng presyo
        priceLabel.setText(String.format("%.2f", totalPrice));
    }
  
    // Method para i-reset ang price sa base
    private void resetPriceToBase(javax.swing.JLabel priceLabel) 
    {
        // Itakda ang base na presyo para sa bawat item na may dalawang decimal places
        double basePrice;

        if (priceLabel == price1) {
            basePrice = 180.00;
        } else if (priceLabel == price2) {
            basePrice = 150.00;
        } else if (priceLabel == price3) {
            basePrice = 220.00;
        } else if (priceLabel == price4) {
            basePrice = 160.00;
        } else if (priceLabel == price5) {
            basePrice = 190.00;
        } else if (priceLabel == price6) {
            basePrice = 170.00;
        } else if (priceLabel == price7) {
            basePrice = 200.00;
        } else if (priceLabel == price8) {
            basePrice = 120.00;
        } else if (priceLabel == price9) {
            basePrice = 140.00;
        } else if (priceLabel == price10) {
            basePrice = 210.00;
        } else if (priceLabel == price11) {
            basePrice = 150.00;
        } else if (priceLabel == price12) {
            basePrice = 130.00;
        } else {
            // Sa default, i-set ang base na presyo sa 0.00 kung hindi kilala ang label
            basePrice = 0.00;
        }
        // I-format ang base na presyo na may dalawang decimal places
        String formattedBasePrice = String.format("%.2f", basePrice);
        // I-set ang label ng presyo sa formatted base value
        priceLabel.setText(formattedBasePrice);
    }
    
    //Pag kuha ng Price
    private double getPrice(javax.swing.JSpinner spinner, javax.swing.JLabel priceLabel) 
    {
        // Kunin ang bilang ng quantity mula sa spinner
        int quantity = (int) spinner.getValue();
        
        // Kunin ang presyo mula sa label at i-convert ito sa double
        double price = Double.parseDouble(priceLabel.getText());
        
        // I-kalkula ang kabuuang halaga base sa quantity at presyo
        return quantity * price;
    }
    
    //Pagcaculate ng Total
    private double calculateTotal() 
    {
        // Itakda ang kabuuang halaga sa 0.0
        double total = 0.0;
            
        // Iterahin ang bawat item mula c1 hanggang c12
        for (int i = 1; i <= 12; i++) {
            // Kunin ang quantity mula sa spinner gamit ang pangalan ng field (c1 to c12)
            JSpinner spinner = (JSpinner) getField("c" + i, this);
            int quantity = (int) spinner.getValue();
                    
            // Kunin ang base price ng item
            double price = getBasePrice(i);
            total += quantity * price;
        }
        // Ibaba ang kabuuang halaga
        return total;
    }

    //Paggawa ng Bagong order
    private void newOrder() 
    {
        // I-reset ang mga spinners sa default na mga halaga
        c1.setValue(0);
        c2.setValue(0);
        c3.setValue(0);
        c4.setValue(0);
        c5.setValue(0);
        c6.setValue(0);
        c7.setValue(0);
        c8.setValue(0);
        c9.setValue(0);
        c10.setValue(0);
        c11.setValue(0);
        c12.setValue(0);
        
        // Base prices para sa bawat item
        double basePrice1 = 180.00;
        double basePrice2 = 150.00;
        double basePrice3 = 220.00;
        double basePrice4 = 160.00;
        double basePrice5 = 190.00;
        double basePrice6 = 170.00;
        double basePrice7 = 200.00;
        double basePrice8 = 120.00;
        double basePrice9 = 140.00;
        double basePrice10 = 210.00;
        double basePrice11 = 150.00;
        double basePrice12 = 210.00;
        
        // Itakda ang mga initial na halaga para sa bawat item
        price1.setText(String.format("%.2f", basePrice1));
        price2.setText(String.format("%.2f", basePrice2));
        price3.setText(String.format("%.2f", basePrice3));
        price4.setText(String.format("%.2f", basePrice4));
        price5.setText(String.format("%.2f", basePrice5));
        price6.setText(String.format("%.2f", basePrice6));
        price7.setText(String.format("%.2f", basePrice7));
        price8.setText(String.format("%.2f", basePrice8));
        price9.setText(String.format("%.2f", basePrice9));
        price10.setText(String.format("%.2f", basePrice10));
        price11.setText(String.format("%.2f", basePrice11));
        price12.setText(String.format("%.2f", basePrice12));

        // Paganahin ang mga spinners
        c1.setEnabled(true);
        c2.setEnabled(true);
        c3.setEnabled(true);
        c4.setEnabled(true);
        c5.setEnabled(true);
        c6.setEnabled(true);
        c7.setEnabled(true);
        c8.setEnabled(true);
        c9.setEnabled(true);
        c10.setEnabled(true);
        c11.setEnabled(true);
        c12.setEnabled(true);

        // Paganahin ang Reset button
        Reset.setEnabled(true);

        // I-reset ang orderConfirmed flag
        orderConfirmed = false;
    }
    
    //Pagget ng Field
    private Object getField(String fieldName, Object target) 
    {
        
        try {
            // Kunin ang field na may pangalang fieldName mula sa target object
            java.lang.reflect.Field field = target.getClass().getDeclaredField(fieldName);
            // Gawing accessible ang field para makuha ang value
            field.setAccessible(true);
            // I-return ang value ng field mula sa target object
            return field.get(target);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            // Kapag may exception, i-print ang traceback ng error at i-return ang null
            e.printStackTrace();
            return null;
        }
    }

    //Pang generate ng random orderId
    private int generateFormattedOrderId() 
    {
    // Generate ng random order ID mula 1 hanggang 100,000
    Random rand = new Random();
    int orderId = rand.nextInt(100000) + 1; // Assuming the order ID is a positive integer
        
    // I-return ang generated order ID
    return orderId;
    }
    
    //Pag update ng mga pinapakita sa table
    private void updateTable(JSpinner spinner, String itemName, double basePrice) 
    {
        // Kunin ang quantity mula sa spinner
        int quantity = (int) spinner.getValue();

        // Kunin ang default table model ng Table
        DefaultTableModel defaultTableModel = (DefaultTableModel) ShowProducts.getModel();

        // Tignan kung ang itemName ay nasa table na
        int rowIndex = -1;
        for (int row = 0; row < defaultTableModel.getRowCount(); row++) {
            if (itemName.equals(defaultTableModel.getValueAt(row, 0))) {
                rowIndex = row;
                break;
            }
        }

        // Kung ang quantity ay 0, tanggalin ang row; kung hindi, i-update ang row
        if (quantity == 0 && rowIndex != -1) {
            defaultTableModel.removeRow(rowIndex);
        } else if (quantity > 0) {
            // Kung ang itemName ay nahanap, i-update ang existing row; kung hindi, magdagdag ng bagong row
            if (rowIndex != -1) {
                defaultTableModel.setValueAt(quantity, rowIndex, 1);

                // I-format ang price na may dalawang desimal na lugar
                double tabletotalprice = quantity * basePrice;
                String formattedPrice = String.format("%.2f", tabletotalprice);
                defaultTableModel.setValueAt(formattedPrice, rowIndex, 2);
            } else {
                // I-format ang price na may dalawang desimal na lugar
                double tabletotalprice = quantity * basePrice;
                String formattedPrice = String.format("%.2f", tabletotalprice);
            
                // Idagdag ang bagong row sa table
                defaultTableModel.addRow(new Object[]{itemName, quantity, formattedPrice});
            }
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        titlepanel = new javax.swing.JPanel();
        jjtitle = new javax.swing.JLabel();
        todaydate = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        lenap1 = new javax.swing.JPanel();
        picture1 = new javax.swing.JPanel();
        q1 = new javax.swing.JLabel();
        name1 = new javax.swing.JLabel();
        kwan1 = new javax.swing.JLabel();
        pricename1 = new javax.swing.JLabel();
        c1 = new javax.swing.JSpinner();
        price1 = new javax.swing.JLabel();
        lenap2 = new javax.swing.JPanel();
        picture2 = new javax.swing.JPanel();
        q2 = new javax.swing.JLabel();
        name2 = new javax.swing.JLabel();
        kwan2 = new javax.swing.JLabel();
        pricename2 = new javax.swing.JLabel();
        c2 = new javax.swing.JSpinner();
        price2 = new javax.swing.JLabel();
        lenap3 = new javax.swing.JPanel();
        picture3 = new javax.swing.JPanel();
        q3 = new javax.swing.JLabel();
        name3 = new javax.swing.JLabel();
        kwan3 = new javax.swing.JLabel();
        pricename3 = new javax.swing.JLabel();
        c3 = new javax.swing.JSpinner();
        price3 = new javax.swing.JLabel();
        lenap4 = new javax.swing.JPanel();
        picture4 = new javax.swing.JPanel();
        q4 = new javax.swing.JLabel();
        name4 = new javax.swing.JLabel();
        kwan4 = new javax.swing.JLabel();
        pricename4 = new javax.swing.JLabel();
        c4 = new javax.swing.JSpinner();
        price4 = new javax.swing.JLabel();
        lenap5 = new javax.swing.JPanel();
        picture5 = new javax.swing.JPanel();
        q5 = new javax.swing.JLabel();
        name5 = new javax.swing.JLabel();
        kwan5 = new javax.swing.JLabel();
        pricename5 = new javax.swing.JLabel();
        c5 = new javax.swing.JSpinner();
        price5 = new javax.swing.JLabel();
        lenap6 = new javax.swing.JPanel();
        picture6 = new javax.swing.JPanel();
        q6 = new javax.swing.JLabel();
        name6 = new javax.swing.JLabel();
        kwan6 = new javax.swing.JLabel();
        pricename6 = new javax.swing.JLabel();
        c6 = new javax.swing.JSpinner();
        price6 = new javax.swing.JLabel();
        lenap7 = new javax.swing.JPanel();
        picture7 = new javax.swing.JPanel();
        q7 = new javax.swing.JLabel();
        name7 = new javax.swing.JLabel();
        kwan7 = new javax.swing.JLabel();
        pricename7 = new javax.swing.JLabel();
        c7 = new javax.swing.JSpinner();
        price7 = new javax.swing.JLabel();
        lenap8 = new javax.swing.JPanel();
        picture8 = new javax.swing.JPanel();
        q8 = new javax.swing.JLabel();
        name8 = new javax.swing.JLabel();
        kwan8 = new javax.swing.JLabel();
        pricename8 = new javax.swing.JLabel();
        c8 = new javax.swing.JSpinner();
        price8 = new javax.swing.JLabel();
        lenap9 = new javax.swing.JPanel();
        picture9 = new javax.swing.JPanel();
        q9 = new javax.swing.JLabel();
        name9 = new javax.swing.JLabel();
        kwan9 = new javax.swing.JLabel();
        pricename9 = new javax.swing.JLabel();
        c9 = new javax.swing.JSpinner();
        price9 = new javax.swing.JLabel();
        lenap10 = new javax.swing.JPanel();
        picture10 = new javax.swing.JPanel();
        q10 = new javax.swing.JLabel();
        name10 = new javax.swing.JLabel();
        kwan10 = new javax.swing.JLabel();
        pricename10 = new javax.swing.JLabel();
        c10 = new javax.swing.JSpinner();
        price10 = new javax.swing.JLabel();
        lenap11 = new javax.swing.JPanel();
        picture11 = new javax.swing.JPanel();
        q11 = new javax.swing.JLabel();
        name11 = new javax.swing.JLabel();
        kwan11 = new javax.swing.JLabel();
        pricename11 = new javax.swing.JLabel();
        c11 = new javax.swing.JSpinner();
        price11 = new javax.swing.JLabel();
        lenap12 = new javax.swing.JPanel();
        picture12 = new javax.swing.JPanel();
        q12 = new javax.swing.JLabel();
        name12 = new javax.swing.JLabel();
        kwan12 = new javax.swing.JLabel();
        pricename12 = new javax.swing.JLabel();
        c12 = new javax.swing.JSpinner();
        price12 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        ShowProducts = new javax.swing.JTable();
        Reset = new javax.swing.JButton();
        ConfrimOrder = new javax.swing.JButton();
        Neworder = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        PriceTotal = new javax.swing.JLabel();
        PrintId = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("J&J's Eatery");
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

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        jPanel1.setBackground(new java.awt.Color(238, 204, 136));

        lenap1.setBackground(new java.awt.Color(119, 51, 0));

        javax.swing.GroupLayout picture1Layout = new javax.swing.GroupLayout(picture1);
        picture1.setLayout(picture1Layout);
        picture1Layout.setHorizontalGroup(
            picture1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(picture1Layout.createSequentialGroup()
                .addComponent(q1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        picture1Layout.setVerticalGroup(
            picture1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(q1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 141, Short.MAX_VALUE)
        );

        name1.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        name1.setForeground(new java.awt.Color(238, 204, 136));
        name1.setText("          Afritada");

        kwan1.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        kwan1.setForeground(new java.awt.Color(238, 204, 136));
        kwan1.setText("Quantity : ");

        pricename1.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        pricename1.setForeground(new java.awt.Color(238, 204, 136));
        pricename1.setText("Price : ");

        c1.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        price1.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        price1.setForeground(new java.awt.Color(238, 204, 136));
        price1.setText("180.00");

        javax.swing.GroupLayout lenap1Layout = new javax.swing.GroupLayout(lenap1);
        lenap1.setLayout(lenap1Layout);
        lenap1Layout.setHorizontalGroup(
            lenap1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(picture1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(lenap1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(lenap1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(lenap1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(lenap1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(lenap1Layout.createSequentialGroup()
                                .addComponent(kwan1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(c1, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lenap1Layout.createSequentialGroup()
                                .addComponent(pricename1, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(price1, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(name1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        lenap1Layout.setVerticalGroup(
            lenap1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lenap1Layout.createSequentialGroup()
                .addComponent(picture1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(name1)
                .addGap(13, 13, 13)
                .addGroup(lenap1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(c1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(kwan1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(lenap1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pricename1)
                    .addComponent(price1))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        lenap2.setBackground(new java.awt.Color(119, 51, 0));

        javax.swing.GroupLayout picture2Layout = new javax.swing.GroupLayout(picture2);
        picture2.setLayout(picture2Layout);
        picture2Layout.setHorizontalGroup(
            picture2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(picture2Layout.createSequentialGroup()
                .addComponent(q2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        picture2Layout.setVerticalGroup(
            picture2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(q2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 141, Short.MAX_VALUE)
        );

        name2.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        name2.setForeground(new java.awt.Color(238, 204, 136));
        name2.setText("   Adobong Manok");

        kwan2.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        kwan2.setForeground(new java.awt.Color(238, 204, 136));
        kwan2.setText("Quantity : ");

        pricename2.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        pricename2.setForeground(new java.awt.Color(238, 204, 136));
        pricename2.setText("Price : ");

        c2.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        price2.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        price2.setForeground(new java.awt.Color(238, 204, 136));
        price2.setText("150.00");

        javax.swing.GroupLayout lenap2Layout = new javax.swing.GroupLayout(lenap2);
        lenap2.setLayout(lenap2Layout);
        lenap2Layout.setHorizontalGroup(
            lenap2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(picture2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(lenap2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(lenap2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(lenap2Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(lenap2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(lenap2Layout.createSequentialGroup()
                                .addComponent(kwan2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(c2, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lenap2Layout.createSequentialGroup()
                                .addComponent(pricename2, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(price2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(name2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        lenap2Layout.setVerticalGroup(
            lenap2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lenap2Layout.createSequentialGroup()
                .addComponent(picture2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(name2)
                .addGap(13, 13, 13)
                .addGroup(lenap2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(c2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(kwan2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(lenap2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pricename2)
                    .addComponent(price2))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        lenap3.setBackground(new java.awt.Color(119, 51, 0));

        javax.swing.GroupLayout picture3Layout = new javax.swing.GroupLayout(picture3);
        picture3.setLayout(picture3Layout);
        picture3Layout.setHorizontalGroup(
            picture3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(picture3Layout.createSequentialGroup()
                .addComponent(q3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        picture3Layout.setVerticalGroup(
            picture3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(q3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 141, Short.MAX_VALUE)
        );

        name3.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        name3.setForeground(new java.awt.Color(238, 204, 136));
        name3.setText("            Bulalo");

        kwan3.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        kwan3.setForeground(new java.awt.Color(238, 204, 136));
        kwan3.setText("Quantity : ");

        pricename3.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        pricename3.setForeground(new java.awt.Color(238, 204, 136));
        pricename3.setText("Price : ");

        c3.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        price3.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        price3.setForeground(new java.awt.Color(238, 204, 136));
        price3.setText("220.00");

        javax.swing.GroupLayout lenap3Layout = new javax.swing.GroupLayout(lenap3);
        lenap3.setLayout(lenap3Layout);
        lenap3Layout.setHorizontalGroup(
            lenap3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(picture3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(lenap3Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(lenap3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(lenap3Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(lenap3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(lenap3Layout.createSequentialGroup()
                                .addComponent(kwan3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(c3, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lenap3Layout.createSequentialGroup()
                                .addComponent(pricename3, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(price3, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(name3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        lenap3Layout.setVerticalGroup(
            lenap3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lenap3Layout.createSequentialGroup()
                .addComponent(picture3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(name3)
                .addGap(13, 13, 13)
                .addGroup(lenap3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(c3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(kwan3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(lenap3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pricename3)
                    .addComponent(price3))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        lenap4.setBackground(new java.awt.Color(119, 51, 0));

        javax.swing.GroupLayout picture4Layout = new javax.swing.GroupLayout(picture4);
        picture4.setLayout(picture4Layout);
        picture4Layout.setHorizontalGroup(
            picture4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(picture4Layout.createSequentialGroup()
                .addComponent(q4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        picture4Layout.setVerticalGroup(
            picture4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(q4, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 141, Short.MAX_VALUE)
        );

        name4.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        name4.setForeground(new java.awt.Color(238, 204, 136));
        name4.setText("            Menudo");

        kwan4.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        kwan4.setForeground(new java.awt.Color(238, 204, 136));
        kwan4.setText("Quantity : ");

        pricename4.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        pricename4.setForeground(new java.awt.Color(238, 204, 136));
        pricename4.setText("Price : ");

        c4.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        price4.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        price4.setForeground(new java.awt.Color(238, 204, 136));
        price4.setText("180.00");

        javax.swing.GroupLayout lenap4Layout = new javax.swing.GroupLayout(lenap4);
        lenap4.setLayout(lenap4Layout);
        lenap4Layout.setHorizontalGroup(
            lenap4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(picture4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(lenap4Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(lenap4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(lenap4Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(lenap4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(lenap4Layout.createSequentialGroup()
                                .addComponent(kwan4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(c4, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lenap4Layout.createSequentialGroup()
                                .addComponent(pricename4, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(price4, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(name4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        lenap4Layout.setVerticalGroup(
            lenap4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lenap4Layout.createSequentialGroup()
                .addComponent(picture4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(name4)
                .addGap(13, 13, 13)
                .addGroup(lenap4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(c4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(kwan4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(lenap4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pricename4)
                    .addComponent(price4))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        lenap5.setBackground(new java.awt.Color(119, 51, 0));

        javax.swing.GroupLayout picture5Layout = new javax.swing.GroupLayout(picture5);
        picture5.setLayout(picture5Layout);
        picture5Layout.setHorizontalGroup(
            picture5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(picture5Layout.createSequentialGroup()
                .addComponent(q5, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        picture5Layout.setVerticalGroup(
            picture5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(q5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 141, Short.MAX_VALUE)
        );

        name5.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        name5.setForeground(new java.awt.Color(238, 204, 136));
        name5.setText(" Sinigang na Baboy");

        kwan5.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        kwan5.setForeground(new java.awt.Color(238, 204, 136));
        kwan5.setText("Quantity : ");

        pricename5.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        pricename5.setForeground(new java.awt.Color(238, 204, 136));
        pricename5.setText("Price : ");

        c5.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        price5.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        price5.setForeground(new java.awt.Color(238, 204, 136));
        price5.setText("190.00");

        javax.swing.GroupLayout lenap5Layout = new javax.swing.GroupLayout(lenap5);
        lenap5.setLayout(lenap5Layout);
        lenap5Layout.setHorizontalGroup(
            lenap5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lenap5Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(lenap5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(name5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(lenap5Layout.createSequentialGroup()
                        .addGroup(lenap5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(lenap5Layout.createSequentialGroup()
                                .addComponent(kwan5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(c5, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lenap5Layout.createSequentialGroup()
                                .addComponent(pricename5, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(price5, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap())))
            .addComponent(picture5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        lenap5Layout.setVerticalGroup(
            lenap5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lenap5Layout.createSequentialGroup()
                .addComponent(picture5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(name5)
                .addGap(13, 13, 13)
                .addGroup(lenap5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(c5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(kwan5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(lenap5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pricename5)
                    .addComponent(price5))
                .addGap(0, 12, Short.MAX_VALUE))
        );

        lenap6.setBackground(new java.awt.Color(119, 51, 0));

        javax.swing.GroupLayout picture6Layout = new javax.swing.GroupLayout(picture6);
        picture6.setLayout(picture6Layout);
        picture6Layout.setHorizontalGroup(
            picture6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(picture6Layout.createSequentialGroup()
                .addComponent(q6, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        picture6Layout.setVerticalGroup(
            picture6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(q6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 141, Short.MAX_VALUE)
        );

        name6.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        name6.setForeground(new java.awt.Color(238, 204, 136));
        name6.setText("               Sisig");

        kwan6.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        kwan6.setForeground(new java.awt.Color(238, 204, 136));
        kwan6.setText("Quantity : ");

        pricename6.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        pricename6.setForeground(new java.awt.Color(238, 204, 136));
        pricename6.setText("Price : ");

        c6.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        price6.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        price6.setForeground(new java.awt.Color(238, 204, 136));
        price6.setText("170.00");

        javax.swing.GroupLayout lenap6Layout = new javax.swing.GroupLayout(lenap6);
        lenap6.setLayout(lenap6Layout);
        lenap6Layout.setHorizontalGroup(
            lenap6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lenap6Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(lenap6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(name6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(lenap6Layout.createSequentialGroup()
                        .addGroup(lenap6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(lenap6Layout.createSequentialGroup()
                                .addComponent(kwan6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(c6, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lenap6Layout.createSequentialGroup()
                                .addComponent(pricename6, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(price6, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap())))
            .addComponent(picture6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        lenap6Layout.setVerticalGroup(
            lenap6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lenap6Layout.createSequentialGroup()
                .addComponent(picture6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(name6)
                .addGap(13, 13, 13)
                .addGroup(lenap6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(c6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(kwan6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(lenap6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pricename6)
                    .addComponent(price6))
                .addGap(0, 12, Short.MAX_VALUE))
        );

        lenap7.setBackground(new java.awt.Color(119, 51, 0));

        javax.swing.GroupLayout picture7Layout = new javax.swing.GroupLayout(picture7);
        picture7.setLayout(picture7Layout);
        picture7Layout.setHorizontalGroup(
            picture7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(picture7Layout.createSequentialGroup()
                .addComponent(q7, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        picture7Layout.setVerticalGroup(
            picture7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(q7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 141, Short.MAX_VALUE)
        );

        name7.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        name7.setForeground(new java.awt.Color(238, 204, 136));
        name7.setText("    Fried Chicken");

        kwan7.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        kwan7.setForeground(new java.awt.Color(238, 204, 136));
        kwan7.setText("Quantity : ");

        pricename7.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        pricename7.setForeground(new java.awt.Color(238, 204, 136));
        pricename7.setText("Price : ");

        c7.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        price7.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        price7.setForeground(new java.awt.Color(238, 204, 136));
        price7.setText("200.00");

        javax.swing.GroupLayout lenap7Layout = new javax.swing.GroupLayout(lenap7);
        lenap7.setLayout(lenap7Layout);
        lenap7Layout.setHorizontalGroup(
            lenap7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lenap7Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(lenap7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(name7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(lenap7Layout.createSequentialGroup()
                        .addGroup(lenap7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(lenap7Layout.createSequentialGroup()
                                .addComponent(kwan7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(c7, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lenap7Layout.createSequentialGroup()
                                .addComponent(pricename7, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(price7, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap())))
            .addComponent(picture7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        lenap7Layout.setVerticalGroup(
            lenap7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lenap7Layout.createSequentialGroup()
                .addComponent(picture7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(name7)
                .addGap(13, 13, 13)
                .addGroup(lenap7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(c7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(kwan7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(lenap7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pricename7)
                    .addComponent(price7))
                .addGap(0, 12, Short.MAX_VALUE))
        );

        lenap8.setBackground(new java.awt.Color(119, 51, 0));

        javax.swing.GroupLayout picture8Layout = new javax.swing.GroupLayout(picture8);
        picture8.setLayout(picture8Layout);
        picture8Layout.setHorizontalGroup(
            picture8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(picture8Layout.createSequentialGroup()
                .addComponent(q8, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        picture8Layout.setVerticalGroup(
            picture8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(q8, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 141, Short.MAX_VALUE)
        );

        name8.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        name8.setForeground(new java.awt.Color(238, 204, 136));
        name8.setText("        Kare - Kare");

        kwan8.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        kwan8.setForeground(new java.awt.Color(238, 204, 136));
        kwan8.setText("Quantity : ");

        pricename8.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        pricename8.setForeground(new java.awt.Color(238, 204, 136));
        pricename8.setText("Price : ");

        c8.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        price8.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        price8.setForeground(new java.awt.Color(238, 204, 136));
        price8.setText("120.00");

        javax.swing.GroupLayout lenap8Layout = new javax.swing.GroupLayout(lenap8);
        lenap8.setLayout(lenap8Layout);
        lenap8Layout.setHorizontalGroup(
            lenap8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lenap8Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(lenap8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(name8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(lenap8Layout.createSequentialGroup()
                        .addGroup(lenap8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(lenap8Layout.createSequentialGroup()
                                .addComponent(kwan8)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(c8, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lenap8Layout.createSequentialGroup()
                                .addComponent(pricename8, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(price8, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap())))
            .addComponent(picture8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        lenap8Layout.setVerticalGroup(
            lenap8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lenap8Layout.createSequentialGroup()
                .addComponent(picture8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(name8)
                .addGap(13, 13, 13)
                .addGroup(lenap8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(c8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(kwan8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(lenap8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pricename8)
                    .addComponent(price8))
                .addGap(0, 12, Short.MAX_VALUE))
        );

        lenap9.setBackground(new java.awt.Color(119, 51, 0));

        javax.swing.GroupLayout picture9Layout = new javax.swing.GroupLayout(picture9);
        picture9.setLayout(picture9Layout);
        picture9Layout.setHorizontalGroup(
            picture9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(picture9Layout.createSequentialGroup()
                .addComponent(q9, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        picture9Layout.setVerticalGroup(
            picture9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(q9, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 141, Short.MAX_VALUE)
        );

        name9.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        name9.setForeground(new java.awt.Color(238, 204, 136));
        name9.setText("   Tinolang Manok");

        kwan9.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        kwan9.setForeground(new java.awt.Color(238, 204, 136));
        kwan9.setText("Quantity : ");

        pricename9.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        pricename9.setForeground(new java.awt.Color(238, 204, 136));
        pricename9.setText("Price : ");

        c9.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        price9.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        price9.setForeground(new java.awt.Color(238, 204, 136));
        price9.setText("140.00");

        javax.swing.GroupLayout lenap9Layout = new javax.swing.GroupLayout(lenap9);
        lenap9.setLayout(lenap9Layout);
        lenap9Layout.setHorizontalGroup(
            lenap9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lenap9Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(lenap9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(name9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(lenap9Layout.createSequentialGroup()
                        .addGroup(lenap9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(lenap9Layout.createSequentialGroup()
                                .addComponent(kwan9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(c9, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lenap9Layout.createSequentialGroup()
                                .addComponent(pricename9, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(price9, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap())))
            .addComponent(picture9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        lenap9Layout.setVerticalGroup(
            lenap9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lenap9Layout.createSequentialGroup()
                .addComponent(picture9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(name9)
                .addGap(13, 13, 13)
                .addGroup(lenap9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(c9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(kwan9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(lenap9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pricename9)
                    .addComponent(price9))
                .addGap(0, 12, Short.MAX_VALUE))
        );

        lenap10.setBackground(new java.awt.Color(119, 51, 0));

        javax.swing.GroupLayout picture10Layout = new javax.swing.GroupLayout(picture10);
        picture10.setLayout(picture10Layout);
        picture10Layout.setHorizontalGroup(
            picture10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(picture10Layout.createSequentialGroup()
                .addComponent(q10, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        picture10Layout.setVerticalGroup(
            picture10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(q10, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 141, Short.MAX_VALUE)
        );

        name10.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        name10.setForeground(new java.awt.Color(238, 204, 136));
        name10.setText("   Nilagang Baboy");

        kwan10.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        kwan10.setForeground(new java.awt.Color(238, 204, 136));
        kwan10.setText("Quantity : ");

        pricename10.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        pricename10.setForeground(new java.awt.Color(238, 204, 136));
        pricename10.setText("Price : ");

        c10.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        price10.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        price10.setForeground(new java.awt.Color(238, 204, 136));
        price10.setText("210.00");

        javax.swing.GroupLayout lenap10Layout = new javax.swing.GroupLayout(lenap10);
        lenap10.setLayout(lenap10Layout);
        lenap10Layout.setHorizontalGroup(
            lenap10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lenap10Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(lenap10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(name10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(lenap10Layout.createSequentialGroup()
                        .addGroup(lenap10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(lenap10Layout.createSequentialGroup()
                                .addComponent(kwan10)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(c10, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lenap10Layout.createSequentialGroup()
                                .addComponent(pricename10, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(price10, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap())))
            .addComponent(picture10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        lenap10Layout.setVerticalGroup(
            lenap10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lenap10Layout.createSequentialGroup()
                .addComponent(picture10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(name10)
                .addGap(13, 13, 13)
                .addGroup(lenap10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(c10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(kwan10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(lenap10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pricename10)
                    .addComponent(price10))
                .addGap(0, 12, Short.MAX_VALUE))
        );

        lenap11.setBackground(new java.awt.Color(119, 51, 0));

        javax.swing.GroupLayout picture11Layout = new javax.swing.GroupLayout(picture11);
        picture11.setLayout(picture11Layout);
        picture11Layout.setHorizontalGroup(
            picture11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(picture11Layout.createSequentialGroup()
                .addComponent(q11, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        picture11Layout.setVerticalGroup(
            picture11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(q11, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 141, Short.MAX_VALUE)
        );

        name11.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        name11.setForeground(new java.awt.Color(238, 204, 136));
        name11.setText("      Bicol Express");

        kwan11.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        kwan11.setForeground(new java.awt.Color(238, 204, 136));
        kwan11.setText("Quantity : ");

        pricename11.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        pricename11.setForeground(new java.awt.Color(238, 204, 136));
        pricename11.setText("Price : ");

        c11.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        price11.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        price11.setForeground(new java.awt.Color(238, 204, 136));
        price11.setText("150.00");

        javax.swing.GroupLayout lenap11Layout = new javax.swing.GroupLayout(lenap11);
        lenap11.setLayout(lenap11Layout);
        lenap11Layout.setHorizontalGroup(
            lenap11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lenap11Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(lenap11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(name11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(lenap11Layout.createSequentialGroup()
                        .addGroup(lenap11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(lenap11Layout.createSequentialGroup()
                                .addComponent(kwan11)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(c11, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lenap11Layout.createSequentialGroup()
                                .addComponent(pricename11, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(price11, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap())))
            .addComponent(picture11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        lenap11Layout.setVerticalGroup(
            lenap11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lenap11Layout.createSequentialGroup()
                .addComponent(picture11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(name11)
                .addGap(13, 13, 13)
                .addGroup(lenap11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(c11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(kwan11))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(lenap11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pricename11)
                    .addComponent(price11))
                .addGap(0, 12, Short.MAX_VALUE))
        );

        lenap12.setBackground(new java.awt.Color(119, 51, 0));

        javax.swing.GroupLayout picture12Layout = new javax.swing.GroupLayout(picture12);
        picture12.setLayout(picture12Layout);
        picture12Layout.setHorizontalGroup(
            picture12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(picture12Layout.createSequentialGroup()
                .addComponent(q12, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        picture12Layout.setVerticalGroup(
            picture12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(q12, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 141, Short.MAX_VALUE)
        );

        name12.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        name12.setForeground(new java.awt.Color(238, 204, 136));
        name12.setText("   Lenchon Pating");

        kwan12.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        kwan12.setForeground(new java.awt.Color(238, 204, 136));
        kwan12.setText("Quantity : ");

        pricename12.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        pricename12.setForeground(new java.awt.Color(238, 204, 136));
        pricename12.setText("Price : ");

        c12.setModel(new javax.swing.SpinnerNumberModel(0, 0, null, 1));

        price12.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        price12.setForeground(new java.awt.Color(238, 204, 136));
        price12.setText("130.00");

        javax.swing.GroupLayout lenap12Layout = new javax.swing.GroupLayout(lenap12);
        lenap12.setLayout(lenap12Layout);
        lenap12Layout.setHorizontalGroup(
            lenap12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lenap12Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(lenap12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(name12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(lenap12Layout.createSequentialGroup()
                        .addGroup(lenap12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(lenap12Layout.createSequentialGroup()
                                .addComponent(kwan12)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(c12, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(lenap12Layout.createSequentialGroup()
                                .addComponent(pricename12, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(price12, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap())))
            .addComponent(picture12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        lenap12Layout.setVerticalGroup(
            lenap12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(lenap12Layout.createSequentialGroup()
                .addComponent(picture12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(name12)
                .addGap(13, 13, 13)
                .addGroup(lenap12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(c12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(kwan12))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(lenap12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pricename12)
                    .addComponent(price12))
                .addGap(0, 12, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lenap3, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lenap7, javax.swing.GroupLayout.PREFERRED_SIZE, 156, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lenap4, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lenap8, javax.swing.GroupLayout.PREFERRED_SIZE, 156, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lenap1, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lenap2, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lenap5, javax.swing.GroupLayout.PREFERRED_SIZE, 156, Short.MAX_VALUE)
                            .addComponent(lenap6, javax.swing.GroupLayout.PREFERRED_SIZE, 156, Short.MAX_VALUE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lenap9, javax.swing.GroupLayout.PREFERRED_SIZE, 157, Short.MAX_VALUE)
                    .addComponent(lenap10, javax.swing.GroupLayout.PREFERRED_SIZE, 157, Short.MAX_VALUE)
                    .addComponent(lenap11, javax.swing.GroupLayout.PREFERRED_SIZE, 157, Short.MAX_VALUE)
                    .addComponent(lenap12, javax.swing.GroupLayout.PREFERRED_SIZE, 157, Short.MAX_VALUE))
                .addGap(30, 30, 30))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lenap9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lenap1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lenap5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(lenap10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(lenap11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(lenap12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lenap2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lenap6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lenap3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lenap7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lenap4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lenap8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(20, 20, 20))
        );

        jScrollPane1.setViewportView(jPanel1);

        jPanel2.setBackground(new java.awt.Color(210, 140, 70));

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

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(8, Short.MAX_VALUE))
        );

        Reset.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        Reset.setText("Reset");
        Reset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ResetActionPerformed(evt);
            }
        });

        ConfrimOrder.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        ConfrimOrder.setText("Confirm Order");
        ConfrimOrder.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ConfrimOrderActionPerformed(evt);
            }
        });

        Neworder.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        Neworder.setText("New Order");
        Neworder.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NeworderActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Copperplate Gothic Bold", 1, 12)); // NOI18N
        jLabel1.setText("Total Price : ");

        PriceTotal.setFont(new java.awt.Font("Copperplate Gothic Bold", 1, 12)); // NOI18N
        PriceTotal.setText("0");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(7, 7, 7)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(PriceTotal, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(0, 0, 0))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(PriceTotal))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        PrintId.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        PrintId.setText("Print Order ID");
        PrintId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PrintIdActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(Reset, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(6, 6, 6)
                                .addComponent(Neworder))
                            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(PrintId, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(ConfrimOrder, javax.swing.GroupLayout.DEFAULT_SIZE, 136, Short.MAX_VALUE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(7, 7, 7)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ConfrimOrder, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Neworder, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(Reset, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(PrintId, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(215, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(titlepanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(titlepanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void ConfrimOrderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ConfrimOrderActionPerformed
        // Tignan kung ang order ay nakumpirma na
        if (orderConfirmed) {
            String noc = "<html><span style='font-family: Copperplate Gothic Light; font-size: 14pt;'>Order already confirmed. You cannot modify it now.</span></html>";
            JOptionPane.showMessageDialog(this, noc, "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        // I-update ang label para sa total price
        updateTotalLabel();
        
        // Gumawa ng random order ID
        int randomOrderId = generateFormattedOrderId();

        // Istore ang formatted order ID
        this.orderId = randomOrderId;
        
        // Kalkulahin ang total price
        double totalPrice = 
        getPrice(c1, price1) +
        getPrice(c2, price2) +
        getPrice(c3, price3) +
        getPrice(c4, price4) +
        getPrice(c5, price5) +
        getPrice(c6, price6) +
        getPrice(c7, price7) +
        getPrice(c8, price8) +
        getPrice(c9, price9) +
        getPrice(c10, price10) +
        getPrice(c11, price11) +
        getPrice(c12, price12);

        // Tignan kung may inorder na item
        if (totalPrice > 0) {
            // Humingi ng kumpirmasyon
            String message = "<html><span style='font-family: Copperplate Gothic Light; font-size: 14pt;'>Confirm your order?</span></html>";
            int dialogResult = JOptionPane.showConfirmDialog(this, message, "Confirmation", JOptionPane.YES_NO_OPTION);

            if (dialogResult == JOptionPane.YES_OPTION) 
                {
                String con = "<html><span style='font-family: Copperplate Gothic Light; font-size: 14pt;'>Order Confirmed!</span></html>";
                JOptionPane.showMessageDialog(this, con);
                
                // Iterehin ang mga rows ng ShowProducts table
                DefaultTableModel tableModel = (DefaultTableModel) ShowProducts.getModel();
                int rowCount = tableModel.getRowCount();

                for (int row = 0; row < rowCount; row++) {
                    String itemName = (String) tableModel.getValueAt(row, 0);
                    int quantity = (int) tableModel.getValueAt(row, 1);
                    double itemtotalPrice = Double.parseDouble((String) tableModel.getValueAt(row, 2));

                    try {
                        // I-insert ang bawat item sa database
                        DBConnection.insertOrder(orderId, itemName, quantity, itemtotalPrice);
                    } catch (SQLException | NumberFormatException ex) {
                        // I-handle ang exception
                        ex.printStackTrace();
                    }
                }

            // Iset ang flag na orderConfirmed sa true
            orderConfirmed = true;

            // I-disable ang mga spinners
            c1.setEnabled(false);
            c2.setEnabled(false);
            c3.setEnabled(false);
            c4.setEnabled(false);
            c5.setEnabled(false);
            c6.setEnabled(false);
            c7.setEnabled(false);
            c8.setEnabled(false);
            c9.setEnabled(false);
            c10.setEnabled(false);
            c11.setEnabled(false);
            c12.setEnabled(false);

            // I-disable ang reset button
            Reset.setEnabled(false);
            } else {
            }
        } else {
            String errorMessage = "<html><span style='font-family: Copperplate Gothic Light; font-size: 14pt;'>Please order something first.</span></html>";
            JOptionPane.showMessageDialog(this, errorMessage, "Error", JOptionPane.ERROR_MESSAGE);
    }
        
    }//GEN-LAST:event_ConfrimOrderActionPerformed

    private void ResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ResetActionPerformed
        
        // I-update ang label para sa total price
        updateTotalLabel();

        // I-reset ang lahat ng spinners sa zero
        c1.setValue(0);
        c2.setValue(0);
        c3.setValue(0);
        c4.setValue(0);
        c5.setValue(0);
        c6.setValue(0);
        c7.setValue(0);
        c8.setValue(0);
        c9.setValue(0);
        c10.setValue(0);
        c11.setValue(0);
        c12.setValue(0);    

        // I-update ang kaukulang price labels upang ma-reflect ang reset
        resetPriceToBase(price1);
        resetPriceToBase(price2);
        resetPriceToBase(price3);
        resetPriceToBase(price4);
        resetPriceToBase(price5);
        resetPriceToBase(price6);
        resetPriceToBase(price7);
        resetPriceToBase(price8);
        resetPriceToBase(price9);
        resetPriceToBase(price10);
        resetPriceToBase(price11);
        resetPriceToBase(price12);

    }//GEN-LAST:event_ResetActionPerformed

    private void NeworderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NeworderActionPerformed
        // Tignan kung gusto ng user na mag-umpisa ng bagong order
        String start = "<html><span style='font-family: Copperplate Gothic Light; font-size: 14pt;'>Start a new order?</span></html>";
        int confirmResult = JOptionPane.showConfirmDialog(this, start, "Confirmation", JOptionPane.YES_NO_OPTION);

        if (confirmResult == JOptionPane.YES_OPTION) {
            // I-reset ang order
            newOrder();
        }
    }//GEN-LAST:event_NeworderActionPerformed

    private void PrintIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PrintIdActionPerformed
       // Check if the order is confirmed
    if (orderConfirmed) {
        // Display the order ID in a popup
        String order1 = "<html><span style='font-family: Copperplate Gothic Light; font-size: 14pt;'>Your Order ID: </span></html>";
        JOptionPane.showMessageDialog(this, order1 + this.orderId, "Order ID", JOptionPane.INFORMATION_MESSAGE);
    } else {
        // If the order is not confirmed, show an error message
        String errorMessage = "<html><span style='font-family: Copperplate Gothic Light; font-size: 14pt;'>Please confirm your order first.</span></html>";
        JOptionPane.showMessageDialog(this, errorMessage, "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_PrintIdActionPerformed
    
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
            java.util.logging.Logger.getLogger(CustomerEnd.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> {
            new CustomerEnd().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ConfrimOrder;
    private javax.swing.JButton Neworder;
    private javax.swing.JLabel PriceTotal;
    private javax.swing.JButton PrintId;
    private javax.swing.JButton Reset;
    private javax.swing.JTable ShowProducts;
    private javax.swing.JSpinner c1;
    private javax.swing.JSpinner c10;
    private javax.swing.JSpinner c11;
    private javax.swing.JSpinner c12;
    private javax.swing.JSpinner c2;
    private javax.swing.JSpinner c3;
    private javax.swing.JSpinner c4;
    private javax.swing.JSpinner c5;
    private javax.swing.JSpinner c6;
    private javax.swing.JSpinner c7;
    private javax.swing.JSpinner c8;
    private javax.swing.JSpinner c9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel jjtitle;
    private javax.swing.JLabel kwan1;
    private javax.swing.JLabel kwan10;
    private javax.swing.JLabel kwan11;
    private javax.swing.JLabel kwan12;
    private javax.swing.JLabel kwan2;
    private javax.swing.JLabel kwan3;
    private javax.swing.JLabel kwan4;
    private javax.swing.JLabel kwan5;
    private javax.swing.JLabel kwan6;
    private javax.swing.JLabel kwan7;
    private javax.swing.JLabel kwan8;
    private javax.swing.JLabel kwan9;
    private javax.swing.JPanel lenap1;
    private javax.swing.JPanel lenap10;
    private javax.swing.JPanel lenap11;
    private javax.swing.JPanel lenap12;
    private javax.swing.JPanel lenap2;
    private javax.swing.JPanel lenap3;
    private javax.swing.JPanel lenap4;
    private javax.swing.JPanel lenap5;
    private javax.swing.JPanel lenap6;
    private javax.swing.JPanel lenap7;
    private javax.swing.JPanel lenap8;
    private javax.swing.JPanel lenap9;
    private javax.swing.JLabel name1;
    private javax.swing.JLabel name10;
    private javax.swing.JLabel name11;
    private javax.swing.JLabel name12;
    private javax.swing.JLabel name2;
    private javax.swing.JLabel name3;
    private javax.swing.JLabel name4;
    private javax.swing.JLabel name5;
    private javax.swing.JLabel name6;
    private javax.swing.JLabel name7;
    private javax.swing.JLabel name8;
    private javax.swing.JLabel name9;
    private javax.swing.JPanel picture1;
    private javax.swing.JPanel picture10;
    private javax.swing.JPanel picture11;
    private javax.swing.JPanel picture12;
    private javax.swing.JPanel picture2;
    private javax.swing.JPanel picture3;
    private javax.swing.JPanel picture4;
    private javax.swing.JPanel picture5;
    private javax.swing.JPanel picture6;
    private javax.swing.JPanel picture7;
    private javax.swing.JPanel picture8;
    private javax.swing.JPanel picture9;
    private javax.swing.JLabel price1;
    private javax.swing.JLabel price10;
    private javax.swing.JLabel price11;
    private javax.swing.JLabel price12;
    private javax.swing.JLabel price2;
    private javax.swing.JLabel price3;
    private javax.swing.JLabel price4;
    private javax.swing.JLabel price5;
    private javax.swing.JLabel price6;
    private javax.swing.JLabel price7;
    private javax.swing.JLabel price8;
    private javax.swing.JLabel price9;
    private javax.swing.JLabel pricename1;
    private javax.swing.JLabel pricename10;
    private javax.swing.JLabel pricename11;
    private javax.swing.JLabel pricename12;
    private javax.swing.JLabel pricename2;
    private javax.swing.JLabel pricename3;
    private javax.swing.JLabel pricename4;
    private javax.swing.JLabel pricename5;
    private javax.swing.JLabel pricename6;
    private javax.swing.JLabel pricename7;
    private javax.swing.JLabel pricename8;
    private javax.swing.JLabel pricename9;
    private javax.swing.JLabel q1;
    private javax.swing.JLabel q10;
    private javax.swing.JLabel q11;
    private javax.swing.JLabel q12;
    private javax.swing.JLabel q2;
    private javax.swing.JLabel q3;
    private javax.swing.JLabel q4;
    private javax.swing.JLabel q5;
    private javax.swing.JLabel q6;
    private javax.swing.JLabel q7;
    private javax.swing.JLabel q8;
    private javax.swing.JLabel q9;
    private javax.swing.JPanel titlepanel;
    private javax.swing.JLabel todaydate;
    // End of variables declaration//GEN-END:variables
}
