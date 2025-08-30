package com.example.daltonismo.model;

import java.util.List;

public class ColorQuestion {
    private int red;
    private int green;
    private int blue;
    private String correctName;
    private List<String> options;

    public ColorQuestion(int red, int green, int blue, String correctName, List<String> options) {
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.correctName = correctName;
        this.options = options;
    }

    public int getColor() {
        return android.graphics.Color.rgb(red, green, blue);
    }

    public String getCorrectName() {
        return correctName;
    }

    public List<String> getOptions() {
        return options;
    }
}
