import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class GUI {
    public static JLabel errorLabel;
    public static JButton patchButton;
    public GUI() {
        JFrame frame = new JFrame();
        JPanel panel = new JPanel();
        JButton uploadButton = new JButton("Upload Save");
        patchButton = new JButton("Patch Save");
        patchButton.setEnabled(false);
        errorLabel = new JLabel("Style Savvy DLC Patcher v1.1");

        // Uploading file
        uploadButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                File saveFile = FileChooser.getFile();
                if (saveFile.exists()){
                    patchButton.setEnabled(true);
                    DLCPatcher.setSaveFile(saveFile);
                    System.out.println(saveFile.getName());
                    uploadButton.setEnabled(false);
                }
            }
        });

        // Patch file
        patchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                DLCPatcher.patchFile();
                patchButton.setEnabled(false);
            }
        });
    

        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 10, 30));
        panel.setLayout(new GridLayout(0, 1));
        panel.add(uploadButton);
        panel.add(patchButton);
        panel.add(errorLabel);

        frame.add(panel, BorderLayout.CENTER);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setTitle("Style Savvy DLC Patcher");
        frame.pack();
        frame.setVisible(true);
        frame.setIconImage(new ImageIcon("resources/icon.png").getImage());
        frame.setSize(500, 200);
        frame.setResizable(false);
    }
}