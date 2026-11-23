package JSONReader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import ToPlay.Game;
import ToPlay.ToPlay;

public class JSONReader {
    private static final Path PATH = Path.of(ToPlay.path+"output.json");

    public static List<Game.GameRecord> readGames() throws IOException{
        try {
            String json = Files.readString(PATH);
            List<Game.GameRecord> games = new ArrayList<>();
    
            Pattern objectPattern = Pattern.compile("\\{(.*?)\\}", Pattern.DOTALL);
            Matcher objects = objectPattern.matcher(json);
    
            while (objects.find()) {
                String object = objects.group(1);
    
                String name = getValue(object, "name");
                String platform = getValue(object, "platform");
                String stateText = getValue(object, "state");
                String dateTimeText = getValue(object, "datetime");
    
                Game.CompletionState state =
                        Game.CompletionState.valueOf(stateText);
    
                LocalDateTime dateTime =
                        LocalDateTime.parse(dateTimeText);
    
                games.add(new Game.GameRecord(
                        name, platform, state, dateTime
                ));
            }
    
            return games;
        } catch (Exception e) {
            System.out.println("An error occurred.");
            throw new IOException(e);
        }
        
    }
    
    private static String getValue(String object, String key) {
        Pattern pattern = Pattern.compile(
                "\"" + key + "\"\\s*:\\s*\"([^\"]*)\""
        );

        Matcher matcher = pattern.matcher(object);

        if (!matcher.find()) {
            throw new IllegalArgumentException(
                    "Missing JSON field: " + key
            );
        }

        return matcher.group(1);
    }
}
