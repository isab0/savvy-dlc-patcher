import java.io.IOException;
import java.io.RandomAccessFile;

public class dlc_patcher{
    public static void main(String[] args) throws IOException{
        String savePath = "Style Savvy (USA).dsv";
        long offset1 = 0xd2cc;
        long offset2 = 0xd2cd;
        int dlc1 = 0xfe;
        int dlc2 = 0x07;

        try(RandomAccessFile save = new RandomAccessFile(savePath, "rw")){
            save.seek(offset1);
            save.write(dlc1);
            save.seek(offset2);
            save.write(dlc2);

            System.out.println("Successfully patched save with DLC :0");
        } catch(IOException e){
            e.printStackTrace();
        }
    }
}
