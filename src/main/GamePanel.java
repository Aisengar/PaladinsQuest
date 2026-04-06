/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import entity.Player;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;
import tile.TileManager;

/**
 *
 * @author camilodelgado
 */
public class GamePanel extends JPanel implements Runnable{
    
    //Screen setings
    final int originalTileSize = 16; // 16*16 default size for a tile in the world for character, mobs and objects 
    final int scale = 3; //este es un modificador de escala a x 3 lo que mostrara lostiles 3 veces mas grandes
    public final int tileSize = originalTileSize * scale; // 48*48 el estantdar de tamaño con el * 3 
    //cantidad de casillas en mapa 
    public final int maxScreenCol = 16;
    public final int maxScreenRow = 12;
    //tamaño de la pantalla en el monitor 
    public final int screenWidth = tileSize * maxScreenCol;
    public final int screenHeight = tileSize * maxScreenRow;
    
    //World Settings
    public final int maxWorldCol = 50;
    public final int maxWorldRow = 50;
    public final int worldWidth = tileSize * maxWorldCol;
    public final int worldHight = tileSize * maxWorldRow;
    
    //tile
    TileManager tileM = new TileManager(this);
    //hilos para manejo de tiempo en java
    Thread gametThread;
    //eventos de teclado
    KeyHandler keyH = new KeyHandler();
    //Instanciar jugador
    public Player player = new Player(this, keyH);
   
    public GamePanel() {
        this.setPreferredSize(new Dimension(screenWidth,screenHeight));
        this.setBackground(Color.black);
        this.setDoubleBuffered(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);
    }

    public void starGameThread(){
        gametThread = new Thread(this);
        gametThread.start();
    }
    @Override
    public void run() {
        System.out.println("Imprimiendo");
        double drawInterval = 1000000000 / 60;
        double delta = 0;
        long lastTime = System.nanoTime();
        long currentTime;

        // Variables para imprimir el tiempo
        long timer = 0;
        int drawCount = 0;

        while(gametThread != null) {

            currentTime = System.nanoTime();

            // Calculamos cuánto tiempo pasó desde la última vuelta
            delta += (currentTime - lastTime) / drawInterval; // permite ejecutar acciones dentro del tiempo
            timer += (currentTime - lastTime); // Acumulamos el tiempo real transcurrido nos permite contar cada segundo 
            lastTime = currentTime;

            if(delta >= 1){
                update(); // Actualiza todos los objetos dentro del juego 
                repaint(); // dibuja la pantalla en cada siclo con los cambios realisados
                delta--;
                drawCount++; // Aumentamos el contador de cuadros dibujados
            }

            // Si el acumulador de tiempo llega a 1 segundo (1,000,000,000 nanosegundos)
            if(timer >= 1000000000) {
                System.out.println("FPS: " + drawCount);
                drawCount = 0; // Reiniciamos el contador de cuadros
                timer = 0;     // Reiniciamos el cronómetro
            }
        }
    }
    
    public void update(){
        player.updatePlayer();
        
    }
    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        
        Graphics2D g2 =(Graphics2D)g;
        tileM.draw(g2);
        player.drawPlayer(g2);
        g2.dispose();
    }
}
