package newmenu;

import javax.swing.JFrame;

public class Newmenu {

    public static void main(String[] args) {

        // Lumikha ng CustomerEnd frame
        CustomerEnd customerEndFrame = new CustomerEnd();
        // Itakda ang default close operation at gawing visible ang frame
        customerEndFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        customerEndFrame.setVisible(true);
        
        // Lumikha ng CashierEnd frame
        CashierEnd cashierendFrame = new CashierEnd();
        // Itakda ang default close operation at gawing visible ang frame
        cashierendFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        cashierendFrame.setVisible(true);
    }
}
