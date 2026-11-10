package JSONWriter;
import java.io.FileWriter; 
import java.io.IOException;

class WriteToJSON {
    public static void write(String convertedJSON){
        try {
          FileWriter myWriter = new FileWriter("output.json");
          myWriter.write(convertedJSON);
          myWriter.close(); 
          System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
          System.out.println("An error occurred.");
          e.printStackTrace();
        }
    }
}
