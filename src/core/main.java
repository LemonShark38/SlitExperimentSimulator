package core;

import javax.swing.JFrame;
import javax.swing.Timer;

public class main
{
    public static void main(String[] args)
    {
        math calc = new math(20.0, 50.0);
        see See = new see(calc);

        JFrame frame = new JFrame("Double Slit");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(See);
        frame.setSize(800, 600);
        frame.setVisible(true);

        Timer timer = new Timer(16, e ->
        {
            calc.udTime(1.0);
            See.renderSimulation();
            See.repaint();
        });
        timer.start();
    }
}
