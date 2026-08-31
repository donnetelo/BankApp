import db_objs.User;
import guis.BankingAppGui;
import guis.LoginGui;
import guis.RegisterGui;

import javax.swing.*;

public class AppLauncher {
    public static void main(String[]args){
        // Use invokeLater to make update to the GUI more thread-safe

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginGui().setVisible(true);
            }
        });
    }
}
