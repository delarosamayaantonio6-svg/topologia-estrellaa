/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectoestrella;

/**
 *
 * @author KINNERETHDELAROSAMAY
 */
import javax.swing.JPanel;
import java.awt.Graphics;

public class PanelEstrella extends JPanel {
private boolean enviando = false;
private int paso = 0;
private javax.swing.Timer timer;

    @Override
protected void paintComponent(Graphics g) {
    super.paintComponent(g);

    // Switch (siempre negro)
    g.setColor(java.awt.Color.BLACK);
    g.fillOval(250, 150, 80, 80);

    // PCs (siempre negras)
    g.fillRect(100, 50, 80, 40);
    g.fillRect(400, 50, 80, 40);
    g.fillRect(100, 300, 80, 40);
    g.fillRect(400, 300, 80, 40);

    // Líneas
    g.drawLine(290, 150, 140, 90);
    g.drawLine(290, 150, 440, 90);
    g.drawLine(290, 230, 140, 320);
    g.drawLine(330, 230, 440, 320);

    // ?Animación
    if (paso > 0) {
        g.setColor(java.awt.Color.RED);

        // hacia arriba izquierda
        g.fillOval(290 - paso, 150 - paso/2, 15, 15);

        // hacia arriba derecha
        g.fillOval(290 + paso, 150 - paso/2, 15, 15);

        // abajo izquierda
        g.fillOval(290 - paso, 230 + paso/2, 15, 15);

        // abajo derecha
        g.fillOval(330 + paso, 230 + paso/2, 15, 15);
    }
}
     public void enviarDatos(){

    paso = 0;

    timer = new javax.swing.Timer(30, e -> {
        paso += 5;
        repaint();

        if (paso >= 150) {
            timer.stop();
        }
    });

    timer.start();
}
}