import javax.swing.*;
import java.awt.Image;

public class Main extends JFrame {
    public static void main(String[] args) {

        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.setTitle("simpleCal");

        ImageIcon icon = new ImageIcon(Main.class.getResource("calendar.png"));
        Image image = icon.getImage();
        window.setIconImage(image);
        window.pack();


        window.setLocationRelativeTo(null);
        window.setVisible(true);
    }

}