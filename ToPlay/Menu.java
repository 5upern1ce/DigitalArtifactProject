package ToPlay;

import java.util.Scanner;

public class Menu {
    // This function will take in the game name, deal with all the error handling and return it
    static String chooseGameName(){
        Scanner sc = new Scanner(System.in);
        String name;
        // Asks for the name of the game until their input isn't empty
        do{
        System.out.println("What is the name of the game you want to record?");
        name = sc.nextLine();
        }while(name.isEmpty());
        sc.close();
        return name;
    }

    static String choosePlatformName(){
        Scanner sc = new Scanner(System.in);
        String name;
        // Asks for the name of the platform until their input isn't empty
        do{
        System.out.println("What is the platform this game is on?");
        name = sc.nextLine();
        }while(name.isEmpty());
        sc.close();
        return name;
    }

    static int chooseGameState(){
        Scanner sc = new Scanner(System.in);
        int state;
        // Asks for the state of the game until their input isn't empty
        do{
        System.out.println("What is your game status? \n1. Not Started \n2. Started \n3. Finished \n4. Completed/100%'d");
        state = sc.nextInt();
        }while(state<0 || state>3 );
        sc.close();
        return state;
    }


}
