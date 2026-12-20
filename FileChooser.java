import java.io.File;
import javax.swing.JFileChooser;

public class FileChooser{
    public static String getFilePath(){
        String filepath = "";
        JFileChooser chooser = new JFileChooser();
        chooser.setCurrentDirectory(new File("."));
        int result = chooser.showOpenDialog(chooser);

        if (result == JFileChooser.APPROVE_OPTION){
            File selectedFile = chooser.getSelectedFile();
            filepath = selectedFile.getAbsolutePath();
        }

        return filepath;
    }
}