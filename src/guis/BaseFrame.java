package guis;

import db_objs.User;

import javax.swing.*;
/*
  creating a abstract class help us setup that GUIs will follow, for example
  in each of the GUIs the will thee some size and will need to invoke their own addGuiComponents()
  witch will be unique to each subclass.
   */
public abstract class BaseFrame extends JFrame {

    // store user information
    protected User user;

    public BaseFrame(String title){initialize(title);} //end constructor
    public BaseFrame(String title,User user){
        // Initialize user
        this.user = user;
        initialize(title);

    }

    private void initialize(String title) {
        // Initialize jframe properties and add a title to the bar
        setTitle(title);

        // Set size in pixels
        setSize(420, 600);

        // Set layout ti null to have absolute layout which allow us to manually specify the size and position of each gui component
        setLayout(null);

        // Prevent gui from being resized
        setResizable(false);

        // Launch the gui in the center og the screen
        setLocationRelativeTo(null);

        // Call on the subclass addGuiComponent()
        addGuiComponents();
    }

    // This method will need to be defined by subclass when this class is being Inherited from
    protected abstract void addGuiComponents();

    }
