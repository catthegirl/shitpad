package org.cat.shitpad.models;

public class TabCollection {
    private Tab tabs[];
    public Tab getTab(int index){
        return tabs[index];
    }
    public int indexOfTab(String path){
        for(int i = 0; i<tabs.length; i++){
            if(tabs[i].getFilePath() == path){
                return i; 
            }
        }
        return -1; 
    }
}
