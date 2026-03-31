/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.awt.Color;
import java.awt.Graphics2D;
import main.GamePanel;
import main.KeyHandler;

/**
 *
 * @author camilodelgado
 */
public class Player extends Entity{
    
    GamePanel gp;
    KeyHandler keyH;
    
    public Player(GamePanel gp, KeyHandler keyH){
        this.gp = gp;
        this.keyH = keyH;
        setDifaultValues();
    }
    
    public void setDifaultValues(){
        x = 100;
        y=100;
        speed = 4;
    }
    
    public void updatePlayer(){
               
        if (keyH.upPressed == true) {
            y -= speed;
        }
        else if (keyH.downPressed == true) {
            y += speed;
        }
        else if (keyH.leftPresed == true) {
            x -= speed;
        }
        else if (keyH.rightPressed == true) {
            x += speed;
        }
    }
    public void drawPlayer(Graphics2D g2){
                //Añadimos el color de el grafico
        g2.setColor(Color.white);
        //creamos un rectangulo dibunandolo en la pantalla
        g2.fillRect(x, y, gp.tileSize, gp.tileSize);
    }
}
