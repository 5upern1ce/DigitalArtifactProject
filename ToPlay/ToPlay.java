package ToPlay;

import java.util.ArrayList;
import java.util.List;

import JSONReader.JSONReader;
import JSONWriter.JSONWriter;


public class ToPlay {
    public static final String path = "./output/";
    public static void main(String[] args){
        ArrayList<Game.GameRecord> gameArr = new ArrayList<Game.GameRecord>();
        
        int numOfGames = Menu.numberOfGames();
        
        for(int i = 0; i<numOfGames; i++){
            gameArr.add(Menu.setUpNewRecord());
        }
        
        if(!gameArr.isEmpty()){
            JSONWriter.writeGameToJSON(gameArr);
            try {
                List<Game.GameRecord> games = JSONReader.readGames();
                for (Game.GameRecord game : games) {
                    String capState = game.state().toString();
                    capState = capState.substring(0, 1).toUpperCase() + capState.substring(1);
                    System.out.println(game.name() + " for the " + game.platform() + " - " + capState + " - Logged on " + game.dateTime().getDayOfMonth() + "/" + game.dateTime().getMonthValue() + "/" + game.dateTime().getYear() +" at " + game.dateTime().getHour() + ":" + game.dateTime().getMinute() );
                }
            } catch (Exception e) {
                System.out.println("An error occurred.");
                e.printStackTrace();
            }

        }
    }
}
