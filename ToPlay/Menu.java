package ToPlay;

import java.util.Scanner;
import java.util.ArrayList;

public class Menu {

    // Shared scanner used to collect input from the user
    private static final Scanner SC = new Scanner(System.in);

    public static int chooseMode() {
        System.out.println("\nWhat would you like to do?");
        System.out.println("1. Add to Game List");
        System.out.println("2. View Game List");
        System.out.println("3. Exit");
        return readNumber("Enter your choice: ", 1, 3);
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
        return readNumber("How many games would you like to add? (0-100): ", 0, 100);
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
        System.out.println("What is your game status?");
        System.out.println("1. Not Started");
        System.out.println("2. Started");
        System.out.println("3. Finished");
        System.out.println("4. Completed");
        return readNumber("Enter the status number: ", 1, 4);
    }

    private static int readNumber(String prompt, int minimum, int maximum) {
        while (true) {
            System.out.print(prompt);
            String input = SC.nextLine();
            try {
                int number = Integer.parseInt(input);
                if (number >= minimum && number <= maximum) {
                    return number;
                }
            } catch (NumberFormatException e) {
                // Ask again below for invalid input.
            }
            System.out.println("Please enter a number from " + minimum + " to " + maximum + ".");
        }
    }
}
