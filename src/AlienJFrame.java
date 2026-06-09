import java.awt.*;
import javax.swing.*;

public class AlienJFrame extends JFrame
{
    private AlienSpecs Alien1, Alien2, Alien3, Alien4, Alien5;

    public AlienJFrame()
    {
        super("Simple JFrame example");
        setSize(400, 300);
        setLocation(200, 100);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);

        Alien1 = new AlienSpecs();
        Alien2 = new AlienSpecs();
        Alien3 = new AlienSpecs();
        Alien4 = new AlienSpecs();
        Alien5 = new AlienSpecs();

        Alien1.setPosition(40, 40);
        Alien2.setPosition(100, 100);
        Alien3.setPosition(160, 160);
        Alien4.setPosition(220, 100);
        Alien5.setPosition(280, 40);

        setVisible(true);
    }

    @Override 
    public void paint(Graphics g)
    {
        super.paint(g);
        Alien1.paint(g);
        Alien2.paint(g);
        Alien3.paint(g);
        Alien4.paint(g);
        Alien5.paint(g);
    }
}
