import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class JsonExample {
    public static void main(String[] args) throws Exception {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        Person person = new Person("Alice", 30);
        String json = gson.toJson(person);
        Files.writeString(Path.of("person.json"), json, StandardCharsets.UTF_8);
        String loadedJson = Files.readString(Path.of("person.json"),
                StandardCharsets.UTF_8);
        Person loadedPerson = gson.fromJson(loadedJson, Person.class);
        System.out.println(loadedPerson);
    }
}