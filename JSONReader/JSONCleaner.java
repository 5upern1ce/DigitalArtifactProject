package JSONReader;

import java.util.ArrayList;

import ToPlay.Game;
import ToPlay.Game.GameRecord;

import java.io.IOException;

public class JSONCleaner {

    public static String cleanJSON(){
        try{
            String JSON = JSONReader.JSONToString();
            JSON = cleanDefaultFormat(JSON);
            separateIntoObjects(JSON);
            return JSON;
        }catch(IOException e){
            throw new RuntimeException("Critical I/O failure", e);
        }
    }

    private static String cleanDefaultFormat(String JSON){
        JSON=JSON.substring(13);
        JSON=JSON.substring(0, JSON.length()-4);
        System.out.println(JSON);
        return JSON;
    }

    private static ArrayList<String> separateIntoObjects(String JSON){
        ArrayList<String> objectArray = new ArrayList<String>();
        
        

        return objectArray;
    }
}
