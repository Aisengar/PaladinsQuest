/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import javax.swing.JFrame;

/**
 *
 * @author camilodelgado
 */
public class Main {
    public static void main(String[] args) {
        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("PaldinsQuest v 0.1");
        
        GamePanel gamePanel = new GamePanel();
        window.add(gamePanel);
        window.pack();//Sellecciona GamePanel como el control de tamaño por defecto
        
        window.setLocationRelativeTo(null);
        window.setVisible(true);
        
        gamePanel.starGameThread();
    }
    
}
