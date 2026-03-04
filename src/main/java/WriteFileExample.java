import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
public class WriteFileExample {
    public static void main(String[] args) throws Exception {
        Path filePath = Path.of("output.txt");
        String content = "María\nJürgen\nÉmilie\n李四";
        Files.writeString(filePath, content, StandardCharsets.UTF_16);
        System.out.println("Contenido escrito en output.txt con UTF-16.");
    }
}