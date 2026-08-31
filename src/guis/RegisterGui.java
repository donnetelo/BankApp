package guis;

import db_objs.MyJDBC;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RegisterGui extends BaseFrame{
    public RegisterGui(){
        super("Banking app Register");
    }

    @Override
    protected void addGuiComponents() {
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
        passwordLabel.setBounds(20,220,getWidth()-50,24);
        passwordLabel.setFont(new Font("Dialog",Font.PLAIN,20));
        add(passwordLabel);

        // Create password field
        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(20,260,getWidth()-50,40);
        passwordField.setFont(new Font("Dialog",Font.PLAIN,28));
        add(passwordField);

        // re-type password label
        JLabel rePasswordLabel = new JLabel("Re-type your Password");
        rePasswordLabel.setBounds(20,320,getWidth()-50,40);
        rePasswordLabel.setFont(new Font("Dialog",Font.PLAIN,20));
        add(rePasswordLabel);

        // create re-password field
        JPasswordField rePasswordField = new JPasswordField();
        rePasswordField.setBounds(20,360,getWidth()-50,40);
        rePasswordField.setFont(new Font("Dialog",Font.PLAIN,28));
        add(rePasswordField);

        // Create register button
        JButton registernButton = new JButton("Register");
        registernButton.setBounds(20,460,getWidth()-50,40);
        registernButton.setFont(new Font("Dialog",Font.BOLD,20));
        registernButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get username
                String username = usernameField.getText();

                // Get password
                String password = String.valueOf(passwordField.getPassword());

                // Get password
                String rePassword = String.valueOf(rePasswordField.getPassword());

                // we will need to use validate the user input
                if (validateUserInput(username,password,rePassword)){
                    // Attempt to register the user to the database
                    if (MyJDBC.register(username,password)){
                        // register success
                        // dispose of this gui
                        RegisterGui.this.dispose();

                        // launch the login gui
                        LoginGui loginGui = new LoginGui();
                        loginGui.setVisible(true);

                        // Create a result dialog
                        JOptionPane.showMessageDialog(loginGui,"Registered Account Successfully");
                    }else {
                        // Register failed
                        JOptionPane.showMessageDialog(RegisterGui.this,"Error Usename already taken");
                    }
                }else{
                    // Invalid user input
                    JOptionPane.showMessageDialog(RegisterGui.this,
                            "Error: Usename must be at least 6 characters\n"+"and/or Password must have match");
                }
            }
        });
        add(registernButton);

        // Create login label
        JLabel loginLabel = new JLabel("<html><a href=\"#\">Have an account? Sign-In here</a><html>");
        loginLabel.setBounds(0,510,getWidth()-10,30);
        loginLabel.setFont(new Font("Dialog",Font.PLAIN,20));
        loginLabel.setHorizontalAlignment(SwingConstants.CENTER);
        loginLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // Dispose of the gui
                RegisterGui.this.dispose();

                // Launch the login gui
                new LoginGui().setVisible(true);
            }
        });
        add(loginLabel);
    }

    private boolean validateUserInput(String username,String password,String rePassword){
        // All fields mast have a value
        if (username.length()==0 || password.length() == 0 || rePassword.length() == 0 )
            return false;

        // username has to be at least 6 character long
        if (username.length() < 6 ) return false;

        // password and repassword mast be the same
        if (!password.equals(rePassword)) return false;

        // Passed validation
        return true;
    }
}
