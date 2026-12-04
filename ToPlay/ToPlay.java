package ToPlay;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import JSONReader.JSONReader;
import JSONWriter.JSONWriter;


public class ToPlay {
    public static final String PATH = "./output/";
    private static final Path OUTPUT_FILE = Path.of(PATH, "output.json");

    public static void main(String[] args) {
        while (true) {
            switch (Menu.chooseMode()) {
                case 1:
                    addGames();
                    break;
                case 2:
                    viewGames();
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    return;
                default:
                    throw new IllegalStateException("Unexpected menu choice");
            }
        }
    }

    private static void addGames() {
        ArrayList<Game.GameRecord> newGames = Menu.createGameRecordList();
        if (newGames.isEmpty()) {
            System.out.println("No games were added.");
            return;
        }

        ArrayList<Game.GameRecord> savedGames = new ArrayList<>();
        try {
            if (Files.exists(OUTPUT_FILE)) {
                savedGames.addAll(JSONReader.readGames());
            }
            savedGames.addAll(newGames);
            JSONWriter.writeGameToJSON(savedGames);
        } catch (IOException e) {
            System.err.println("Unable to load or save the game list: " + e.getMessage());
        }
    }

    private static void viewGames() {
        if (!Files.exists(OUTPUT_FILE)) {
            System.out.println("There are no games in your list yet.");
            return;
        }

        try {
            List<Game.GameRecord> savedGames = JSONReader.readGames();
            if (savedGames.isEmpty()) {
                System.out.println("There are no games in your list yet.");
                return;
            }

            for (Game.GameRecord game : savedGames) {
                String state = game.state().toString();
                String capitalizedState = state.substring(0, 1).toUpperCase() + state.substring(1);
                System.out.println(game.name() + " for the " + game.platform() + " - " + capitalizedState
                        + " - Logged on " + game.dateTime().getDayOfMonth() + "/"
                        + game.dateTime().getMonthValue() + "/" + game.dateTime().getYear() + " at "
                        + game.dateTime().getHour() + ":" + game.dateTime().getMinute());
            }
        } catch (IOException e) {
            System.err.println("Unable to read the game list: " + e.getMessage());
        }
    }
}
