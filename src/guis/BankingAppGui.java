package guis;
import db_objs.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/* Performs banking functions such as depositing, withdrawing, seeing past transaction, and transferring
    This extends from the BaseFrame witch means we wil need to define our own appGuiComponent
 */
public class BankingAppGui extends BaseFrame implements ActionListener {
    public BankingAppGui(User user){
        super("Banking app",user);
    }
        @Override
        protected void addGuiComponents() {
        // Create welcome message
            String welcomeMessage = "<html>"+
                    "<body style='text-align:center'>"+
                    "<b>Hello "+user.getUsername() + "<b><br>"+
                    "What would you like to do today?</body></html>";
            JLabel welcomeMessageLabel = new JLabel(welcomeMessage);
            welcomeMessageLabel.setBounds(0,20,getWidth()-10,40);
            welcomeMessageLabel.setFont(new Font("Dialog",Font.PLAIN,16));
            welcomeMessageLabel.setHorizontalAlignment(SwingConstants.CENTER);
            add(welcomeMessageLabel);

            //Create current balance label
            JLabel currentBalancetBLabel = new JLabel("Current Balance");
            currentBalancetBLabel.setBounds(0,80,getWidth()-10,30);
            currentBalancetBLabel.setFont(new Font("Dialog",Font.BOLD,22));
            currentBalancetBLabel.setHorizontalAlignment(SwingConstants.CENTER);
            add(currentBalancetBLabel);

            // Create current balance field
            JTextField currentBalancetField = new JTextField("$"+user.getCurrentBalance());
            currentBalancetField.setBounds(15,120,getWidth()-50,40);
            currentBalancetField.setFont(new Font("Dialog",Font.BOLD,28));
            currentBalancetField.setHorizontalAlignment(SwingConstants.RIGHT);
            currentBalancetField.setEditable(false);
            add(currentBalancetField);

            // Deposit button
            JButton depositButton = new JButton("Deposit");
            depositButton.setBounds(15,180,getWidth()-50,50);
            depositButton.setFont(new Font("Dialog",Font.BOLD,22));
            depositButton.addActionListener(this);
            add(depositButton);

            // Withdraw button
            JButton withdrawButton = new JButton("Withdraw");
            withdrawButton.setBounds(15,250,getWidth()-50,50);
            withdrawButton.setFont(new Font("Dialog",Font.BOLD,22));
            withdrawButton.addActionListener(this);
            add(withdrawButton);

            // Post transaction button
            JButton pastTransactionButton = new JButton("Past Transaction");
            pastTransactionButton.setBounds(15,320,getWidth()-50,50);
            pastTransactionButton.setFont(new Font("Dialog",Font.BOLD,22));
            pastTransactionButton.addActionListener(this);
            add(pastTransactionButton);

            // Transfer button
            JButton transferButton = new JButton("Transfer");
            transferButton.setBounds(15,390,getWidth()-50,50);
            transferButton.setFont(new Font("Dialog",Font.BOLD,22));
            transferButton.addActionListener(this);
            add(transferButton);

            // Logout button
            JButton logoutButton = new JButton("Logout");
            logoutButton.setBounds(15,500,getWidth()-50,50);
            logoutButton.setFont(new Font("Dialog",Font.BOLD,22));
            logoutButton.addActionListener(this);
            add(logoutButton);

        }

    @Override
    public void actionPerformed(ActionEvent e) {
    String buttonPressed = e.getActionCommand();

    //user pressed logout
        if (buttonPressed.equals("Logout")){
            // Return user to the login gui
            new LoginGui().setVisible(true);

            // Dispose of this gui
            this.dispose();

            // Don't bother running the rest of the code
            return;
        }

        // Other functions
        BankingAppDialog bankingAppDialog = new BankingAppDialog(this,user);

        // Set the title of the dialog header to the action
        bankingAppDialog.setTitle(buttonPressed);

        // If the button is deposit, withdraw, or transfer

        if (buttonPressed.equalsIgnoreCase("Deposit") || buttonPressed.equalsIgnoreCase("Withdraw")
                || buttonPressed.equalsIgnoreCase("Transfer")){
            // Add in the current balance and amount gui components to the dialog
            bankingAppDialog.addCurrentBalanceAmount();

            // Add action button
            bankingAppDialog.addActionButton(buttonPressed);
            bankingAppDialog.setVisible(true);

            // For the transfer action it wil require more components
            if (buttonPressed.equalsIgnoreCase("Transfer")){
                    bankingAppDialog.addUserField();
            }

        }
    }
}
