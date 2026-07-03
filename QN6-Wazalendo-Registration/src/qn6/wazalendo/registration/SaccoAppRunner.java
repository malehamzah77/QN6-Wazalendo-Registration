package qn6.wazalendo.registration;

import javax.swing.SwingUtilities;

public class SaccoAppRunner {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new SaccoRegistrationForm().setVisible(true);
            }
        });
    }
}