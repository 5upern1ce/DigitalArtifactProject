package JSONReader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class JSONReader {
    public static String JSONToString() throws IOException{
        Path path = Path.of(ToPlay.ToPlay.path+"output.json");

        String str = Files.readString(path);
        return str;
    }
}
