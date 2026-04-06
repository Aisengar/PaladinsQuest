/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entity;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import main.GamePanel;
import main.KeyHandler;

/**
 *
 * @author camilodelgado
 */
public class Player extends Entity{
    
    GamePanel gp;
    KeyHandler keyH;
    
    public final int screenX;
    public final int screenY;
    
    public Player(GamePanel gp, KeyHandler keyH){
        this.gp = gp;
        this.keyH = keyH;
        
        screenX = gp.screenWidth / 2 - (gp.tileSize/2);
        screenY = gp.screenHeight/2 - (gp.tileSize/2);
        
        setDifaultValues();
        getPlayerImage();
    }
    
    public void setDifaultValues(){
        worldX = gp.tileSize * 23;
        worldY= gp.tileSize * 21;
        speed = 4;
        direction = "down";
    }
    public void getPlayerImage(){
        try {
           BufferedImage sheet = ImageIO.read(getClass().getResourceAsStream("/img/Paladin_v3.png"));
            
           int W = 180, H = 240;

           down1  = sheet.getSubimage(0*W, 0*H, W, H);
           down2  = sheet.getSubimage(1*W, 0*H, W, H);
           down3  = sheet.getSubimage(2*W, 0*H, W, H);
           down4  = sheet.getSubimage(3*W, 0*H, W, H);

           up1    = sheet.getSubimage(0*W, 1*H, W, H);
           up2    = sheet.getSubimage(1*W, 1*H, W, H);
           up3    = sheet.getSubimage(2*W, 1*H, W, H);
           up4    = sheet.getSubimage(3*W, 1*H, W, H);

           left1  = sheet.getSubimage(0*W, 2*H, W, H);
           left2  = sheet.getSubimage(1*W, 2*H, W, H);
           left3  = sheet.getSubimage(2*W, 2*H, W, H);
           left4  = sheet.getSubimage(3*W, 2*H, W, H);

           right1 = sheet.getSubimage(0*W, 3*H, W, H);
           right2 = sheet.getSubimage(1*W, 3*H, W, H);
           right3 = sheet.getSubimage(2*W, 3*H, W, H);
           right4 = sheet.getSubimage(3*W, 3*H, W, H);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public void updatePlayer(){
        boolean moving = false;
               
        if (keyH.upPressed == true) {
            direction = "up";
            worldY -= speed;
            moving = true;
        }
        else if (keyH.downPressed == true) {
            direction = "down";
            worldY += speed;
            moving = true;
        }
        else if (keyH.leftPresed == true) {
            direction = "left";
            worldX -= speed;
            moving = true;
        }
        else if (keyH.rightPressed == true) {
            direction = "right";
            worldX += speed;
            moving = true;
        }
        
        if (moving) {
            spriteCounter++;
            if (spriteCounter > 14) { // cada 14 frames del loop cambia el sprite
                spriteNum++;
                if (spriteNum > 4) spriteNum = 1;
                spriteCounter = 0;
            }
        } else {
            spriteNum = 1; // frame de reposo cuando no se mueve
        }
    }
    public void drawPlayer(Graphics2D g2){
        BufferedImage image = null;
        
        switch (direction) {
            case "up":
                if (spriteNum == 1)image = up1;
                else if(spriteNum == 2)image = up2;
                else if(spriteNum == 3)image = up3;
                else if(spriteNum == 4)image = up4;
                break;

            case "down":
                if (spriteNum == 1)image = down1;
                else if(spriteNum == 2)image = down2;
                else if(spriteNum == 3)image = down3;
                else if(spriteNum == 4)image = down4;
                break;
                
            case "left":
                if (spriteNum == 1)image = left1;
                else if(spriteNum == 2)image = left2;
                else if(spriteNum == 3)image = left3;
                else if(spriteNum == 4)image = left4;
                break;
                
            case "right":
                if (spriteNum == 1)image = right1;
                else if(spriteNum == 2)image = right2;
                else if(spriteNum == 3)image = right3;
                else if(spriteNum == 4)image = right4;
                break;
        }
        g2.drawImage(image, screenX, screenY, gp.tileSize, gp.tileSize, null);
    }
}
