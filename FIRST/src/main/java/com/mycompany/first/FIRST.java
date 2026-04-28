package com.mycompany.first;

public class FIRST {

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {
            FORM form = new FORM(); // your class name
            form.setVisible(true);
        });

    }
}