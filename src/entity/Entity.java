/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.awt.image.BufferedImage;

/**
 *
 * @author camilodelgado
 */
public class Entity {
    public int worldX,worldY;
    public int speed;
    
    
    //buffer de la imagen que se usara para las tranciciones del personaje
    public BufferedImage up1, up2, up3, up4, 
                        down1, down2, down3, down4, 
                        left1,left2,left3,left4,right1,
                        right2,right3,right4;
    public String direction;
    
    //Controlador de Animacion.
    public int spriteCounter = 0;//cuenta los frame del game loop
    public int spriteNum = 1;// que frame del sprite se encuentra mostrando
}
