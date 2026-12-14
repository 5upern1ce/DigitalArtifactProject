package JSONWriter;
import java.util.ArrayList;
import java.nio.file.Path;

public class JSONWriter {
    public static void writeGameToJSON(ArrayList<ToPlay.Game.GameRecord> gameList){
        String fullJSONString = "[";
        
        for(int index = 0; index < gameList.size(); index++){
            ToPlay.Game.GameRecord game = gameList.get(index);
            String state;
            // Convert the enum state into a string
            switch(game.state()){
                case unstarted:
                    state = "unstarted";
                    break;
                case started:
                    state = "started";
                    break;
                case finished:
                    state = "finished";
                    break;
                case completed:
                    state = "completed";
                    break;
                default:
                    throw new IllegalArgumentException("This Completion State does not exist");
            }

            StringBuilder gameJson = new StringBuilder();
            gameJson.append(index == 0 ? "\n\t\t{" : ",\n\t\t{");
            gameJson.append("\n\t\t\t\"name\": \"").append(escapeJson(game.name())).append("\",");
            gameJson.append("\n\t\t\t\"platform\": \"").append(escapeJson(game.platform())).append("\",");
            gameJson.append(" \n \t\t\t\"state\" : \"").append(state).append("\",");
            gameJson.append(" \n\t\t\t\"datetime\" : \"").append(game.dateTime()).append("\"");
            gameJson.append("\n\t\t}");
            fullJSONString += gameJson;
        }

        // Close the games curly braces
        fullJSONString+="\n]";

        WriteToJSON.write(fullJSONString);
    }

    public static void writeGameToJSON(ArrayList<ToPlay.Game.GameRecord> gameList, Path filePath){
        WriteToJSON.write(buildJson(gameList), filePath);
    }

    static String buildJson(ArrayList<ToPlay.Game.GameRecord> gameList){
        String fullJSONString = "[";
        for(int index = 0; index < gameList.size(); index++){
            ToPlay.Game.GameRecord game = gameList.get(index);
            String state = game.state().name();
            StringBuilder gameJson = new StringBuilder();
            gameJson.append(index == 0 ? "\n\t\t{" : ",\n\t\t{");
            gameJson.append("\n\t\t\t\"name\": \"").append(escapeJson(game.name())).append("\",");
            gameJson.append("\n\t\t\t\"platform\": \"").append(escapeJson(game.platform())).append("\",");
            gameJson.append(" \n \t\t\t\"state\" : \"").append(state).append("\",");
            gameJson.append(" \n\t\t\t\"datetime\" : \"").append(game.dateTime()).append("\"");
            gameJson.append("\n\t\t}");
            fullJSONString += gameJson;
        }
        return fullJSONString + "\n]";
    }

    private static String escapeJson(String value){
        return value.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\b", "\\b")
                .replace("\f", "\\f")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
