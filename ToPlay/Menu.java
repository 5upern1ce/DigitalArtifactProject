package ToPlay;

import java.util.Scanner;

public class Menu {

    private static final Scanner sc = new Scanner(System.in);

    public static Game.GameRecord setUpNewRecord(){
        String gameName = chooseGameName();
        String platformName = choosePlatformName();
        int state = chooseGameState();
        return Game.createGameRecord(gameName, platformName, state);
    }
    // This function will take in the game name, deal with all the error handling and return it
    static String chooseGameName(){
        String name;
        // Asks for the name of the game until their input isn't empty
        do{
        System.out.println("What is the name of the game you want to record?");
        name = sc.nextLine();
        }while(name.isEmpty());
        return name;
    }

    static String choosePlatformName(){
        String name;
        // Asks for the name of the platform until their input isn't empty
        do{
        System.out.println("What is the platform this game is on?");
        name = sc.nextLine();
        }while(name.isEmpty());
        return name;
    }

    static int chooseGameState(){
        int state;
        // Asks for the state of the game until their input isn't empty
        do{
        System.out.println("What is your game status? \n1. Not Started \n2. Started \n3. Finished \n4. Completed/100%'d");
        state = sc.nextInt();
        }while(state<1 || state>4 );
        return state;
    }
}
