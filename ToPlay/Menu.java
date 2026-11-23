package ToPlay;

import java.util.Scanner;
import java.util.ArrayList;

public class Menu {

    private static final Scanner sc = new Scanner(System.in);

    public static ArrayList<Game.GameRecord> createGameRecordList(){
        int i = numberOfGames();
        ArrayList<Game.GameRecord> gameArray = new ArrayList<Game.GameRecord>();

        for(int j = 1; j>=i; j++){
            gameArray.add(setUpNewRecord());
        }

        return gameArray;
    }

    static Game.GameRecord setUpNewRecord(){
        String gameName = chooseGameName();
        String platformName = choosePlatformName();
        int state = chooseGameState();
        return Game.createGameRecord(gameName, platformName, state);
    }

    // Asks how many games the user would like to add and then returns that
    static int numberOfGames(){
        int games;
        
        do{
            System.out.println("How many games would you like to add?");
            games = sc.nextInt();
            sc.nextLine();
            if (games<0 || games >100){
                System.out.println("Please enter a number greater than 0 and less than 100");
            }
        }while(games<0 || games >100);

        return games;
    }
    // This function will take in the game name, deal with all the error handling and return it
    static String chooseGameName(){
        String name;
        // Asks for the name of the game until their input isn't empty
        do{
        System.out.println("What is the name of the game you want to record?");
        name = sc.nextLine();
        if (name.isEmpty()){
            System.out.println("Please enter a name");
        }
        }while(name.isEmpty());

        // Remove either the " or \ symbols to stop my JSON parser from breaking
        name = name.replace("\"", "");
        name = name.replace("\\", "");

        return name;
    }

    static String choosePlatformName(){
        String name;
        // Asks for the name of the platform until their input isn't empty
        do{
        System.out.println("What is the platform this game is on?");
        name = sc.nextLine();
        }while(name.isEmpty());

        // Remove either the " or \ symbols to stop my JSON parser from breaking
        name = name.replace("\"", "");
        name = name.replace("\\", "");

        return name;
    }

    static int chooseGameState(){
        int state;
        // Asks for the state of the game until their input isn't empty
        do{
        System.out.println("What is your game status? \n1. Not Started \n2. Started \n3. Finished \n4. Completed/100%'d");
        state = sc.nextInt();
        }while(state<1 || state>4 );
        // Takes the enter key so it doesn't pass onto the next loop
        sc.nextLine();

        return state;
    }
}
