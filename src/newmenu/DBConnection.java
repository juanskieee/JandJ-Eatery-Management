package newmenu;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DBConnection {

    // Mga detalye ng koneksyon sa database
    private static String url = "jdbc:mysql://localhost:3306/jandjeatery";
    private static String username = "root";
    private static String password = "";

    // Kumuha ng koneksyon sa database
    public static Connection getConnection() throws SQLException {
        try {
            // I-load ang MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            // Kapag nagkaruon ng error sa pag-load ng driver, ilog ito
            Logger.getLogger(Newmenu.class.getName()).log(Level.SEVERE, null, ex);
        }

        // Kumuha ng koneksyon gamit ang mga detalye ng database
        Connection connection = DriverManager.getConnection(url, username, password);
        return connection;
    }

    // Mag-insert ng order sa 'confirmedorders' table
    public static void insertOrder(int orderId, String itemName, int quantity, double totalPrice) throws SQLException {
        try (Connection connection = getConnection()) {
            // SQL query para sa pag-insert ng order
            String insertQuery = "INSERT INTO confirmedorders (order_id, item_name, quantity, total_price, order_date) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {
                // Itakda ang mga parameter sa query
                preparedStatement.setInt(1, orderId);
                preparedStatement.setString(2, itemName);
                preparedStatement.setInt(3, quantity);
                preparedStatement.setDouble(4, totalPrice);

                // Itakda ang order date sa kasalukuyang petsa at oras
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String formattedDate = dateFormat.format(new Date());
                preparedStatement.setString(5, formattedDate);

                // Eksikusyunin ang query
                preparedStatement.executeUpdate();
            }
        }
    }

    // Mag-insert ng bayad na order sa 'paidorders' table
    public static void insertPaidOrder(int orderId, double totalPrice, double cashReceived, double cashChange) throws SQLException {
        try (Connection connection = getConnection()) {
            // SQL query para sa pag-insert ng bayad na order
            String insertQuery = "INSERT INTO paidorders (order_id, total_price, cash_received, cash_change, order_date) VALUES (?, ?, ?, ?, ?)";
            try (PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {
                // Itakda ang mga parameter sa query
                preparedStatement.setInt(1, orderId);
                preparedStatement.setDouble(2, totalPrice);
                preparedStatement.setDouble(3, cashReceived);
                preparedStatement.setDouble(4, cashChange);

                // Itakda ang order date sa kasalukuyang petsa at oras
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String formattedDate = dateFormat.format(new Date());
                preparedStatement.setString(5, formattedDate);

                // Eksikusyunin ang query
                preparedStatement.executeUpdate();
            }
        }
    }
}
