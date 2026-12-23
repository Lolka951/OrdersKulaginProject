package org.kulagin.orders;

import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        try {
            Run.start();
        } catch (IOException e) {
            System.err.println("Не удалось записать итоговый файл: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
