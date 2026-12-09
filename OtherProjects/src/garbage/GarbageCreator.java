package garbage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class GarbageCreator {
    public static void main(String[] args) throws IOException {
        String filename = "test.txt"; // Đổi thành đường dẫn 1 file ~100KB-1MB trên máy
        byte[] inputBytes = Files.readAllBytes(Paths.get(filename));
        long startTime = System.currentTimeMillis();
        String outputString = "";
        for (byte b : inputBytes) {
            outputString += (char) b;
        }
        System.out.println("GarbageCreator time: " + (System.currentTimeMillis() - startTime) + " ms");
    }
}