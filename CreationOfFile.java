import java.io.File;
import java.io.IOException;

public class CreationOfFile{
    public static void main(String[] args) {
        try {
            File f = new File("FirstFile.txt");

            if (f.createNewFile()) {
                System.out.println("File created: " + f.getAbsolutePath());
            } else {
                System.out.println("File already exists");
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}