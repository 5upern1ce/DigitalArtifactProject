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
    // The path of the file being written to
    private static final Path FILEPATH = Path.of(ToPlay.PATH+"output.json");

    // Reads the games from the file pointed to in the FILEPATH variable
    public static List<Game.GameRecord> readGames() throws IOException{
        return readGames(FILEPATH);
    }

    public static List<Game.GameRecord> readGames(Path filePath) throws IOException{
        try {
            String json = Files.readString(filePath);
            List<Game.GameRecord> games = new ArrayList<>();
    
            // Defines the Regular Expressions (RegEx) to split the keys
            Pattern objectPattern = Pattern.compile("\\{(.*?)\\}", Pattern.DOTALL);

            // Applies the RegEx Pattern
            Matcher objects = objectPattern.matcher(json);

            // Process each JSON object and extract its game details.
            while (objects.find()) {
                String object = objects.group(1);

                // Read the string values stored in the current game object.
                String name = getValue(object, "name");
                String platform = getValue(object, "platform");
                String stateText = getValue(object, "state");
                String dateTimeText = getValue(object, "datetime");

                // Convert the stored text into the types required by GameRecord.
                Game.CompletionState state =
                        Game.CompletionState.valueOf(stateText);

                LocalDateTime dateTime =
                        LocalDateTime.parse(dateTimeText);

                // Create a game record and add it to the list of games.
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
        // Build a pattern that finds the requested key and its quoted string value.
        Pattern pattern = Pattern.compile(
                "\"" + key + "\"\\s*:\\s*\"((?:\\\\.|[^\"])*)\""
        );

        // Search the current JSON object for the requested field.
        Matcher matcher = pattern.matcher(object);

        // Stop processing if the field is missing from the JSON object.
        if (!matcher.find()) {
            throw new IllegalArgumentException(
                    "Missing JSON field: " + key
            );
        }

        return unescapeJson(matcher.group(1));
    }

    private static String unescapeJson(String value) {
        return value
                .replace("\\\"", "\"")
                .replace("\\\\", "\\")
                .replace("\\b", "\b")
                .replace("\\f", "\f")
                .replace("\\n", "\n")
                .replace("\\r", "\r")
                .replace("\\t", "\t");
    }
}
