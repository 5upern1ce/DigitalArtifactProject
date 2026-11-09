package JSONWriter;
import java.util.ArrayList;

public class JSONWriter {
    public static void writeGameToJSON(ArrayList<ToPlay.Game.GameRecord> gameList){
        String JSONString = "{\n\t\"games\":{";
        String key = "";
        String value = "";
        String state = "";

        // An arrayList of key and value pairs for the JSON writer to use
        ArrayList<FormatToJSON.KeyAndValue> knvArr = new ArrayList<FormatToJSON.KeyAndValue>();
        
        for(ToPlay.Game.GameRecord game:gameList){
            key = game.name();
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
            value="\n\t\t{";
            
            // Set up the platform section of the value
            value+="\n\t\t\t\"platform\": \"" + game.platform() + "\",";

            // Set up the state section of the value
            value+=" \n \t\t\t\"state\" : \""+state +"\",";

            // Set up the datetime section of the value
            value+=" \n\t\t\t\"datetime\" : \"" + game.dateTime();

            // Close the brackets for the key and value pair
            value+="\"\n\t\t}";

            JSONString+=FormatToJSON.JSONAsString(new FormatToJSON.KeyAndValue(key, value));
        }
        // Strip the comma from the last element in the JSON
        JSONString=JSONString.substring(0, JSONString.length() - 1);

        // Close the games curly braces
        JSONString+="\n\t}\n}";

        WriteToJSON.write(JSONString);
    }
}
