package org.cat.shitpad;

import org.cat.shitpad.components.*;
import org.cat.shitpad.models.*;

import javax.swing.*;
import java.awt.*;

// index class that combines together all top level components in order to form the application as a whole
public class Index {
    //the constitutiant primary components that form the gui for the application
    public static JFrame window;
    public static TabBar tabBar;
    public static FlowLayout windowLayout;

    public static void main(String[] args){
        //initialized the window and it's layout
        window = new JFrame("shitpad");
        windowLayout = new FlowLayout();
        window.setLayout(windowLayout);
        // to do create local data manager and store previous window size in local data
        // sets the bounds and position of the window when the user opens the application
        window.setBounds(50,50,400,400);

        //initializes components
        tabBar = new TabBar();
        //adds the primary components as children to the window object
        window.add(tabBar);

        // sets the window to visible 
        window.setVisible(true);
    }
}
