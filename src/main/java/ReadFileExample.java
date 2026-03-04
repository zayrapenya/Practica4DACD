import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
public class ReadFileExample {
    public static void main(String[] args) throws Exception {
        var url = ReadFileExample.class.getClassLoader().getResource("data.txt");
        if (url == null) {
            throw new IllegalStateException("No se encontró data.txt en src/main/resources");
        }
        Path filePath = Path.of(url.toURI());
// Leer archivo con UTF-8
        String contentUtf8 = Files.readString(filePath, StandardCharsets.UTF_8);
        System.out.println("Contenido (UTF-8):\n" + contentUtf8);
// Leer archivo con ISO-8859-1 (verás caracteres raros; es normal)
        String contentIso = Files.readString(filePath, StandardCharsets.ISO_8859_1);
        System.out.println("Contenido (ISO-8859-1):\n" + contentIso);
    }
}
