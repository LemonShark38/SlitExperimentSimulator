package core;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public class see extends JPanel
{
    private int width = 800;
    private int height = 600;
    private BufferedImage canvas;
    private math calc;

    public see(math calc)
    {
        this.calc = calc;
        this.canvas = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
    }

    public void renderSimulation()
    {
        double slitX = width * 0.25;
        double slit1Y = height * 0.4;
        double slit2Y = height * 0.6;

        for (int x = 0; x < width; x++)
        {
            for (int y = 0; y < height; y++)
            {
                double dis = calc.calcDisplacement(x, y, slit1Y, slit2Y, slitX);
                
                int rgb = mathRGB(dis, x, slitX);
                
                canvas.setRGB(x, y, rgb);
            }
        }
    }

    private int mathRGB(double displacement, int x, double slitX)
    {
        if (Math.abs(x - slitX) < 2) return 0xFFFFFF;

        int its = (int) (Math.min(1.0, Math.abs(displacement) / 2.0) * 255);

        return (its << 8); 
    }

    @Override
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.drawImage(canvas, 0, 0, null);
    }

}
