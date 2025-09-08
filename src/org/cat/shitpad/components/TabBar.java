package org.cat.shitpad.components;

import javax.swing.*;
import java.awt.*;

public class TabBar extends JComponent {
    @Override protected void paintComponent(Graphics g){
        Dimension size = this.getSize();
        g.setColor(new Color(255,125,125));
        g.fillRect(1,1,size.width,size.height);
    }
    @Override public Dimension getPreferredSize(){
        return new Dimension(Short.MAX_VALUE,30);
    }
    public TabBar(){
        setDoubleBuffered(true);
    }
}
