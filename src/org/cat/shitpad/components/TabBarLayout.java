package org.cat.shitpad.components;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;

public class TabBarLayout implements LayoutManager2 {
    public Dimension preferredLayoutSize(Container con){
        return con.getPreferredSize();
    }
    public Dimension minimumLayoutSize(Container con){
        return con.getMinimumSize();
    }
    public Dimension maximumLayoutSize(Container con){
        return con.getMaximumSize();
    }
    public float getLayoutAlignmentX(Container con){
        return con.getAlignmentX();
    }
    public float getLayoutAlignmentY(Container con) {
        return con.getAlignmentY();
    }
    public void invalidateLayout(Container con){
        throw new UnsupportedOperationException("this layout can NOT be invalidated");
    }
    public void layoutContainer(Container con){
        
    }
    public void addLayoutComponent(Component com, Object constraint){}
    public void removeLayoutComponent(Component com){}
    public void addLayoutComponent(String name, Component com){}
}
