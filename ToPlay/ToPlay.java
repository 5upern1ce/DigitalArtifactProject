package ToPlay;

import JSONWriter.JSONWriter;

public class ToPlay {
    public static void main(String[] args){
        Game.GameRecord newGame = Menu.setUpNewRecord();
        Game.GameRecord[] gameArr = {newGame, Game.createGameRecord("Zelda II", "NES", 4), Game.createGameRecord("Portal 2", "PC", 3)};
        
        JSONWriter.writeGameToJSON(gameArr);
    }
}
