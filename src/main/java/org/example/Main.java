package org.example;

import database.Connectiondb;
import models.Teacher;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Connectiondb conn = new Connectiondb();
        conn.getConnectiondb();

        Teacher[] teachers = new Teacher[50];
        teachers[0] = new Teacher(
                "Juan",
                "Pérez",
                "15/05/1985",
                "Masculino",
                1.75,
                80,
                "Programación",
                3500000,
                "PR001"
        );
    }
}