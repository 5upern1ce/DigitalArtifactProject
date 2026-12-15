package ToPlay;

import java.time.LocalDateTime;

public class Game {

    // The "completionState" enum is to store how the user marked the game in their
    // library
    public enum CompletionState {
        unstarted,
        started,
        finished,
        completed
    }

    // This record is what will be stored in the JSON file
    public static record GameRecord(String name, String platform, CompletionState state, LocalDateTime dateTime) {
    }

    // This method is how the user will interface with the GameRecord record
    public static GameRecord createGameRecord(String name, String platform, int state) {
        CompletionState enumState;

        // Rationalises the numbers given into the function
        switch (state) {
            case 1:
                enumState = CompletionState.unstarted;
                break;
            case 2:
                enumState = CompletionState.started;
                break;
            case 3:
                enumState = CompletionState.finished;
                break;
            case 4:
                enumState = CompletionState.completed;
                break;
            default:
                throw new IllegalArgumentException("Number out of range (1-4)");
        }

        // Returns the information given into the function as well as the current date
        // and time.
        return new GameRecord(name, platform, enumState, LocalDateTime.now());
    }
}
