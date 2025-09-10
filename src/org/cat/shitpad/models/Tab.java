package org.cat.shitpad.models;

public class Tab {
    private String label;
    private String filePath;

    public Tab(String path){
        filePath = path;
        label = path.substring(path.lastIndexOf('/'), path.length());
    }
    public Tab(String path,String UserLabel){
        filePath = path;
        label = UserLabel;
    }
    public String getFilePath() {
        return filePath;
    }
    public String getLabel() {
        return label;
    }
}
