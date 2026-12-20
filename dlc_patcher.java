import java.io.File;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class dlc_patcher{
    public static void main(String[] args) throws IOException{
        new GUI();

        File saveFile = new File("Style Savvy (USA).sav");
        long offset1 = 0xd2cc;
        long offset2 = 0xd2cd;
        int dlc1 = 0xfe;
        int dlc2 = 0x07;

        // If save file isn't present
        if (!saveFile.exists()) {
            throw new FileNotFoundException("ERROR: " + saveFile.getName() + " not found!");
        }

        // If offset is greater than the length of the save
        if (offset2 > saveFile.length()){
            throw new IllegalArgumentException("ERROR: Save file needs to initialized in game!");
        }


        try(RandomAccessFile save = new RandomAccessFile(saveFile, "rw")){
            save.seek(offset1);
            save.write(dlc1);
            save.seek(offset2);
            save.write(dlc2);

            System.out.println("Successfully patched save with DLC :0");
            save.close();
        } catch(IOException e){
            e.printStackTrace();
        }
    }
}
