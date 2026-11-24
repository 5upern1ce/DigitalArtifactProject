package ToPlay;

import java.util.ArrayList;
import java.util.List;

import JSONReader.JSONReader;
import JSONWriter.JSONWriter;


public class ToPlay {
    public static final String PATH = "./output/";
    public static void main(String[] args){
        ArrayList<Game.GameRecord> gameRecords = new ArrayList<Game.GameRecord>();
        
        // Asks the user how many games they want to add
        int numberOfGames = Menu.numberOfGames();
        
        // Collect the details for each game
        for(int gameIndex = 0; gameIndex < numberOfGames; gameIndex++){
            gameRecords.add(Menu.setUpNewRecord());
        }
        
        if(!gameRecords.isEmpty()){
            JSONWriter.writeGameToJSON(gameRecords);
            try {
                List<Game.GameRecord> savedGames = JSONReader.readGames();
                for (Game.GameRecord game : savedGames) {
                    String capitalizedState = game.state().toString();
                    capitalizedState = capitalizedState.substring(0, 1).toUpperCase() + capitalizedState.substring(1);
                    // Formats the game data and prints it out
                    System.out.println(game.name() + " for the " + game.platform() + " - " + capitalizedState + " - Logged on " + game.dateTime().getDayOfMonth() + "/" + game.dateTime().getMonthValue() + "/" + game.dateTime().getYear() +" at " + game.dateTime().getHour() + ":" + game.dateTime().getMinute() );
                }
            } catch (Exception e) {
                System.out.println("An error occurred.");
                e.printStackTrace();
            }

        }
    }
}
