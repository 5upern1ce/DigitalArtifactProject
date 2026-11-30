package ToPlay;

import java.util.Scanner;
import java.util.ArrayList;

public class Menu {

    // Shared scanner used to collect input from the user
    private static final Scanner SC = new Scanner(System.in);

    public static int chooseMode() {
        int choice;
        do {
            System.out.println("Choices: \n1. Add to Game List \n2. ");
            try {
                choice = SC.nextInt();
            } catch (Exception e) {
                System.out.println("Please enter a valid integer");
                // Gives a choice that is out of range to start the loop again
                choice = 5;
            }
        } while (choice < 1 || choice > 4);

        return choice;
    }

    public static ArrayList<Game.GameRecord> createGameRecordList() {
        // Create an empty list for the games
        int numberOfGamesToAdd = numberOfGames();
        ArrayList<Game.GameRecord> gameRecords = new ArrayList<Game.GameRecord>();

        // Add each new game record
        for (int gameIndex = 0; gameIndex < numberOfGamesToAdd; gameIndex++) {
            gameRecords.add(setUpNewRecord());
        }

        return gameRecords;
    }

    static Game.GameRecord setUpNewRecord() {
        // Set up the GameRecord
        String gameTitle = chooseGameName();
        String platformName = choosePlatformName();
        int gameStatus = chooseGameState();
        return Game.createGameRecord(gameTitle, platformName, gameStatus);
    }

    // Ask how many games the user would like to add
    static int numberOfGames() {
        int numberOfGames;

        do {
            System.out.println("How many games would you like to add?");
            numberOfGames = SC.nextInt();
            SC.nextLine();
            if (numberOfGames < 0 || numberOfGames > 100) {
                System.out.println("Please enter a number greater than 0 and less than 100");
            }
        } while (numberOfGames < 0 || numberOfGames > 100);

        return numberOfGames;
    }

    // Read a non-empty game name and remove JSON-sensitive characters
    static String chooseGameName() {
        String gameName;
        // Continue asking until the user enters a valid game name
        do {
            System.out.println("What is the name of the game you want to record?");
            gameName = SC.nextLine();
            if (gameName.isEmpty()) {
                System.out.println("Please enter a name");
            }
        } while (gameName.isEmpty());

        // Remove characters that would break the JSON writer
        gameName = gameName.replace("\"", "");
        gameName = gameName.replace("\\", "");

        return gameName;
    }

    static String choosePlatformName() {
        String platformName;
        // Continue asking until the user enters a non-empty platform name
        do {
            System.out.println("What is the platform this game is on?");
            platformName = SC.nextLine();
        } while (platformName.isEmpty());

        // Remove characters that would break the JSON writer
        platformName = platformName.replace("\"", "");
        platformName = platformName.replace("\\", "");

        return platformName;
    }

    static int chooseGameState() {
        int gameStatus;
        // Continue asking until the user selects one of the four valid states
        do {
            System.out.println("What is your game status? \n1. Not Started \n2. Started \n3. Finished \n4. Completed");
            gameStatus = SC.nextInt();
        } while (gameStatus < 1 || gameStatus > 4);
        // Clear the next line so the user doesn't have to double tap enter
        SC.nextLine();

        return gameStatus;
    }
}
