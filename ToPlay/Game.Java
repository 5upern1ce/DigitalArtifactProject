package ToPlay;

public class Game(){
    
    // The "completionState" enum is to store how the user marked the game in their library
    enum completionState{
        unstarted,
        started,
        finished,
        completed
    }

    
    // This record is what will be stored in the JSON file
    record gameRecord(String name, String platform, completionState state, LocalDateTime dateTime){
        
    }
    
    // This method is is how the user will interface with the gameRecord record
    public static gameRecord createGameRecord(String name, String platform, int state){
        completionState enumState = new completionState;

        // Rationalises the numbers given into the function
        switch(state){
            case 0:
                enumState = completionState.unstarted;
                break;
            case 1:
                enumState = completionState.started;
                break;
            case 2:
                enumState = completionState.finished;
                break;
            case 3:
                enumState = completionState.completed;
                break;

            // If the main function allows a number out of the range, throw an error
            default:
                throw new IllegalArgumentException("Number out of range (0-3)");
                break;
            
        }

        // Returns the information given into the function as well as the current date & time.
        return new gameRecord(name, platform, enumState, LocalDateTime LocalDateTime.now());
    }
}
