package main;

import javax.swing.*;

public class Main   {
    public static void main(String[] args) {
        JFrame window = new JFrame("FarmRPG");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(true);
        window.setSize(2000, 1000);

        window.setVisible(true);
        window.setLocationRelativeTo(null);
    }
}
