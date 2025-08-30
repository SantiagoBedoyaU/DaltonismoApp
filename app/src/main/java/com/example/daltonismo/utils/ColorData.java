package com.example.daltonismo.utils;

import com.example.daltonismo.model.ColorQuestion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ColorData {
    public static List<ColorQuestion> getAllQuestions() {
        List<ColorQuestion> questions = new ArrayList<>();
        // Rojo - Verde
        questions.add(new ColorQuestion(255, 0, 0, "Rojo", Arrays.asList("Rojo", "Verde", "Marrón", "Amarillo")));
        questions.add(new ColorQuestion(200, 0, 0, "Rojo", Arrays.asList("Rojo", "Verde", "Marrón", "Amarillo")));
        questions.add(new ColorQuestion(150, 0, 0, "Rojo", Arrays.asList("Rojo", "Verde", "Marrón", "Amarillo")));
        questions.add(new ColorQuestion(0, 255, 0, "Verde", Arrays.asList("Verde", "Rojo", "Marrón", "Amarillo")));
        questions.add(new ColorQuestion(0, 200, 0, "Verde", Arrays.asList("Verde", "Rojo", "Marrón", "Amarillo")));
        questions.add(new ColorQuestion(0, 150, 0, "Verde", Arrays.asList("Verde", "Rojo", "Marrón", "Amarillo")));
        questions.add(new ColorQuestion(255, 255, 0, "Amarillo", Arrays.asList("Amarillo", "Verde", "Marrón", "Blanco")));
        questions.add(new ColorQuestion(200, 200, 0, "Amarillo", Arrays.asList("Amarillo", "Verde", "Marrón", "Blanco")));
        questions.add(new ColorQuestion(150, 150, 0, "Amarillo", Arrays.asList("Amarillo", "Verde", "Marrón", "Blanco")));
        questions.add(new ColorQuestion(139, 69, 19, "Marrón", Arrays.asList("Marrón", "Rojo", "Verde", "Amarillo")));
        questions.add(new ColorQuestion(120, 50, 10, "Marrón", Arrays.asList("Marrón", "Rojo", "Verde", "Amarillo")));
        questions.add(new ColorQuestion(100, 40, 5, "Marrón", Arrays.asList("Marrón", "Rojo", "Verde", "Amarillo")));

        // Azul - Amarillo
        questions.add(new ColorQuestion(0, 0, 255, "Azul", Arrays.asList("Azul", "Violeta", "Verde", "Negro")));
        questions.add(new ColorQuestion(0, 0, 200, "Azul", Arrays.asList("Azul", "Violeta", "Verde", "Negro")));
        questions.add(new ColorQuestion(0, 0, 150, "Azul", Arrays.asList("Azul", "Violeta", "Verde", "Negro")));
        questions.add(new ColorQuestion(255, 255, 0, "Amarillo", Arrays.asList("Amarillo", "Verde", "Blanco", "Rojo")));
        questions.add(new ColorQuestion(200, 200, 0, "Amarillo", Arrays.asList("Amarillo", "Verde", "Blanco", "Rojo")));
        questions.add(new ColorQuestion(150, 150, 0, "Amarillo", Arrays.asList("Amarillo", "Verde", "Blanco", "Rojo")));

        // General
        questions.add(new ColorQuestion(255, 255, 255, "Blanco", Arrays.asList("Blanco", "Amarillo", "Gris", "Azul")));
        questions.add(new ColorQuestion(200, 200, 200, "Blanco", Arrays.asList("Blanco", "Amarillo", "Gris", "Azul")));
        questions.add(new ColorQuestion(150, 150, 150, "Blanco", Arrays.asList("Blanco", "Amarillo", "Gris", "Azul")));
        questions.add(new ColorQuestion(0, 0, 0, "Negro", Arrays.asList("Negro", "Azul", "Gris", "Marron")));
        questions.add(new ColorQuestion(50, 50, 50, "Negro", Arrays.asList("Negro", "Azul", "Gris", "Marron")));
        questions.add(new ColorQuestion(100, 100, 100, "Negro", Arrays.asList("Negro", "Azul", "Gris", "Marron")));


        return questions;
    }
}
