package guis;

import db_objs.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BankingAppDialog extends JDialog implements ActionListener {
    private User user;
    private BankingAppGui bankingAppGui;
    private JLabel balanceLabel,enterAmountLabel,enterUserLabel;
    private JTextField enterAmountField,enterUserField;
    private JButton actionButton;

    public BankingAppDialog(BankingAppGui bankingAppGui, User user){
        // Set size
        setSize(400,400);

        // Add focus to the dialog (can't interact with anything else until dialog closed)
        setModal(true);

        // Loads in teh center of our banking gui
        setLocationRelativeTo(bankingAppGui);

        // when suer closes dialog, if releases its resource that are being used
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Prevent dialog from being resized
        setResizable(false);

        // Allows us to manually specify the size adn position of each component
        setLayout(null);

        // We will need references to our gui so that we can update the current balance
        this.bankingAppGui = bankingAppGui;

        // We wil need to access to the user info to make updates to our db or retrieve
        this.user = user;
    }

    public void addCurrentBalanceAmount(){
       // balance label
        balanceLabel = new JLabel("Balance: $"+ user.getCurrentBalance());
        balanceLabel.setBounds(0,10,getWidth()-20,20);
        balanceLabel.setFont(new Font("Dialog",Font.BOLD,16));
        balanceLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(balanceLabel);

        // Enter amount label
        enterAmountLabel = new JLabel("Enter Amount: ");
        enterAmountLabel.setBounds(0,50,getWidth()-20,20);
        enterAmountLabel.setFont(new Font("Dialog",Font.BOLD,16));
        enterAmountLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(enterAmountLabel);

        // Enter amount field
        enterAmountField = new JTextField();
        enterAmountField.setBounds(15,80,getWidth()-50,40);
        enterAmountField.setFont(new Font("Dialog",Font.BOLD,20));
        enterAmountField.setHorizontalAlignment(SwingConstants.CENTER);
        add(enterAmountField);
    }
    public void addActionButton(String actionButtonType){
        actionButton = new JButton(actionButtonType);
        actionButton.setBounds(15,300,getWidth()-50,40);
        actionButton.setFont(new Font("Dialog",Font.BOLD,20));
        add(actionButton);
    }

    public void addUserField(){
        enterUserLabel = new JLabel("Enter User:");
        enterUserLabel.setBounds(0,160,getWidth()-20,20);
        enterUserLabel.setFont(new Font("Dialog",Font.BOLD,16));
        enterUserLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(enterUserLabel);

        enterUserField = new JTextField();
        enterUserField.setBounds(15,190,getWidth()-50,40);
        enterUserField.setFont(new Font("Dialog",Font.BOLD,20));
        add(enterUserField);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

    }
}
