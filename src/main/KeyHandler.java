/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 *
 * @author camilodelgado
 */
public class KeyHandler implements KeyListener{
    public boolean upPressed, downPressed, leftPresed, rightPressed;

    @Override
    public void keyTyped(KeyEvent e) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }//Este metodo no se usa pero se usa ya que es una implementacion

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        
        if( code == KeyEvent.VK_W){
            upPressed = true;
        }
        if( code == KeyEvent.VK_A){
            leftPresed = true;
        }
        if( code == KeyEvent.VK_S){
            downPressed = true;
        }
        if( code == KeyEvent.VK_D){
            rightPressed = true;
        }

    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        
        if( code == KeyEvent.VK_W){
            upPressed = false;
        }
        if( code == KeyEvent.VK_A){
            leftPresed = false;
        }
        if( code == KeyEvent.VK_S){
            downPressed = false;
        }
        if( code == KeyEvent.VK_D){
            rightPressed = false;
        }

    }
    
}
