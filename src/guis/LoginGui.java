package guis;
import db_objs.MyJDBC;
import db_objs.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/*
    this gui will allow user to login or launch the register gui
    This extends form the BaseForm which we wil need to define our own addGuiComponent()
 */
public class LoginGui extends BaseFrame {
    public LoginGui(){
        super("Banking app login");
    }

    @Override
    protected void addGuiComponents(){
        // creating banking app label
        JLabel bankingAppLable = new JLabel("Banking application");

        // Set the location and the size of the gui component
        bankingAppLable.setBounds(0,20,super.getWidth(),40);

        // Change the font style
        bankingAppLable.setFont(new Font("Dialog",Font.BOLD,32));

        // center text in JLabel
        bankingAppLable.setHorizontalAlignment(SwingConstants.CENTER);

        // Add gui
        add(bankingAppLable);

        // Username label
        JLabel usernameLabel = new JLabel("Username");

        // GetWidth() return the with of our frame which is about 420
        usernameLabel.setBounds(20,120,getWidth()-30,24);
        usernameLabel.setFont(new Font("Dialog",Font.PLAIN,20));
        add(usernameLabel);


        // Create username field
        JTextField usernameField = new JTextField();
        usernameField.setBounds(20,160,getWidth()-50,40);
        usernameField.setFont(new Font("Dialog",Font.PLAIN,28));
        add(usernameField);

        // Create password label
        // GetWidth() return the with of our frame which is about 420
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setBounds(20,280,getWidth()-50,24);
        passwordLabel.setFont(new Font("Dialog",Font.PLAIN,20));
        add(passwordLabel);

        // Create username field
        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(20,320,getWidth()-50,40);
        passwordField.setFont(new Font("Dialog",Font.PLAIN,28));
        add(passwordField);

        // Create login button
        JButton loginButton = new JButton("Login");
        loginButton.setBounds(20,460,getWidth()-50,40);
        loginButton.setFont(new Font("Dialog",Font.BOLD,20));
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username  = usernameField.getText();

                // Get password
                String password = String.valueOf(passwordField.getPassword());

                // Validate login
                User user = MyJDBC.validateLogin(username,password);

                // If user is null it means invalid otherwise it is a valid account
                if (user != null){
                    // Means valid login

                    // dispose this gui
                    LoginGui.this.dispose();

                    //Launch bank app gui
                    BankingAppGui bankingAppGui = new BankingAppGui(user);
                    bankingAppGui.setVisible(true);

                    // show success dialog
                    JOptionPane.showMessageDialog(bankingAppGui,"Login successful");
                }else {
                    // Invalid login
                    JOptionPane.showMessageDialog(LoginGui.this,"Login failed...");
                }
            }

        });
        add(loginButton);

        // Create register label
        JLabel registerLabel = new JLabel("<html><a href=\"#\">Don't have an account? Register Here</a><html>");
        registerLabel.setBounds(0,510,getWidth()-10,30);
        registerLabel.setFont(new Font("Dialog",Font.PLAIN,20));
        registerLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Adds on event listener so when the mouse is clicked it will launch the register gui
        registerLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                //Dispose of this gui
                LoginGui.this.dispose();

                // Launch the register gui
                new RegisterGui().setVisible(true);
            }
        });
        add(registerLabel);

    } // End addGuiComponents
} //End of class LoginGui
