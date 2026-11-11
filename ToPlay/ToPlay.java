package ToPlay;

import java.util.ArrayList;

import JSONWriter.JSONWriter;


public class ToPlay {
    public static final String path = "./output/";
    public static void main(String[] args){
        ArrayList<Game.GameRecord> gameArr = new ArrayList<Game.GameRecord>();
        
        int numOfGames = Menu.numberOfGames();
        
        for(int i = 0; i<numOfGames; i++){
            gameArr.add(Menu.setUpNewRecord());
        }
        
        JSONWriter.writeGameToJSON(gameArr);
    }
}
