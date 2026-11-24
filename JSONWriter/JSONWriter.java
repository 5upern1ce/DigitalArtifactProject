package JSONWriter;
import java.util.ArrayList;

public class JSONWriter {
    public static void writeGameToJSON(ArrayList<ToPlay.Game.GameRecord> gameList){
        String fullJSONString = "[";
        String JSONObject = "";
        String state = "";
        
        for(ToPlay.Game.GameRecord game:gameList){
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

            // Set up the start of the value
            JSONObject="\n\t\t{";
            
            // Set up the game name section of the value
            JSONObject+="\n\t\t\t\"name\": \"" + game.name() + "\",";

            // Set up the platform section of the value
            JSONObject+="\n\t\t\t\"platform\": \"" + game.platform() + "\",";

            // Set up the state section of the value
            JSONObject+=" \n \t\t\t\"state\" : \""+state +"\",";

            // Set up the datetime section of the value
            JSONObject+=" \n\t\t\t\"datetime\" : \"" + game.dateTime();

            // Close the brackets for the key and value pair
            JSONObject+="\"\n\t\t},";

            fullJSONString+=JSONObject;
        }
        // Strip the comma from the last element in the JSON
        fullJSONString=fullJSONString.substring(0, fullJSONString.length() - 1);

        // Close the games curly braces
        fullJSONString+="\n]";

        WriteToJSON.write(fullJSONString);
    }
}
