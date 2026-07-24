package com.example.ottrecommender;

public class StepModel {
    private String title;
    private String description;
    private int iconRes;

    public StepModel(String title,String description,int iconRes){
        this.title = title;
        this.description = description;
        this.iconRes = iconRes;
    }
    public String getTitle(){return title;}
    public String getDescription(){return description;}
    public int getIconRes(){return iconRes;}
}
