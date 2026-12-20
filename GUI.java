import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class GUI {
    public GUI() {
        JFrame frame = new JFrame();
        JPanel panel = new JPanel();
        JLabel label = new JLabel("Upload 'Style Savvy (USA).sav'");
        JButton uploadButton = new JButton("Upload File");
        //uploadButton.addActionListener(new ActionListener() {
            //public
        //});

        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));
        panel.setLayout(new GridLayout(0, 1));
        panel.add(label);
        panel.add(uploadButton);

        frame.add(panel, BorderLayout.CENTER);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setTitle("Style Savvy DLC Patcher");
        frame.pack();
        frame.setVisible(true);
        frame.setIconImage(new ImageIcon("resources/icon.png").getImage());
    }
}
