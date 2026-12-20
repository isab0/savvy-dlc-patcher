import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public class DLCPatcher{
    private static File saveFile;

    //offsets and values for DLC
    final static long offset1 = 0xd2cc;
    final static long offset2 = 0xd2cd;
    final static int dlc1 = 0xfe;
    final static int dlc2 = 0x07;

    public static void main(String[] args) throws IOException{
        new GUI();
    }
    public static void patchFile(){
        System.out.println(saveFile.getName());
        if (!saveFile.getName().equals("Style Savvy (USA).sav")){
            GUI.errorLabel.setText("ERROR: Incompatible file! Please upload 'Style Savvy (USA).sav'");
            return;
        }

        // If offset is greater than the length of the save
        if (offset2 > saveFile.length()){
            GUI.errorLabel.setText("ERROR: Save file needs to initialized in game!");
            return;
        }


        try(RandomAccessFile save = new RandomAccessFile(saveFile, "rw")){
            save.seek(offset1);
            save.write(dlc1);
            save.seek(offset2);
            save.write(dlc2);

            GUI.errorLabel.setText("Successfully patched save with DLC :0");
            save.close();
        } catch(IOException e){
            e.printStackTrace();
        }
    }
    public static void setSaveFile(File file){
        saveFile = file;
    }
}
