package JSONWriter;
import java.util.ArrayList;

public class JSONWriter {
    public static void writeGameToJSON(ToPlay.Game.GameRecord[] gameList){
        String JSONString = "{\n\t\"games\":[";
        String key = "";
        String value = "";
        String state = "";
        ArrayList<FormatToJSON.KeyAndValue> knvArr = new ArrayList<FormatToJSON.KeyAndValue>();
        for(ToPlay.Game.GameRecord game:gameList){
            key = game.name();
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

            value="\n\t\t{\n\t\t\t\"platform\": \"" + game.platform() + "\", \n \t\t\t\"state\" : \""+state +"\", \n\t\t\t\"datetime\" : \"" + game.dateTime() + "\"\n\t\t}" ;
            JSONString+=FormatToJSON.JSONAsString(new FormatToJSON.KeyAndValue(key, value));
        }
        JSONString=JSONString.substring(0, JSONString.length() - 1);
        JSONString+="\n\t]\n}";

        WriteToJSON.write(JSONString);
    }
}
