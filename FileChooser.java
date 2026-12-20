import java.io.File;
import javax.swing.JFileChooser;

public class FileChooser{
    private static File selectedFile;
    public static File getFile(){
        String filepath = "";
        JFileChooser chooser = new JFileChooser();
        chooser.setCurrentDirectory(new File("."));
        int result = chooser.showOpenDialog(chooser);

        if (result == JFileChooser.APPROVE_OPTION){
            selectedFile = chooser.getSelectedFile();
        }

        return selectedFile;
    }
}