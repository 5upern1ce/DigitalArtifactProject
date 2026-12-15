package JSONWriter;
import java.io.File;
import java.io.FileWriter; 
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;

class WriteToJSON {
    public static void write(String convertedJSON){
      // Create the output directory if it does not already exist
      File file = new File(ToPlay.ToPlay.PATH);

      if(!file.exists()){
        try{
          Files.createDirectories(Paths.get(ToPlay.ToPlay.PATH));
        }catch (IOException e){
          System.out.println("An error occurred.");
          e.printStackTrace();
        }
      }
        // Write the converted JSON data to the output file
        try {
          FileWriter writer = new FileWriter(ToPlay.ToPlay.PATH+"output.json");
          writer.write(convertedJSON);
          writer.close(); 
          System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
          System.out.println("An error occurred.");
          e.printStackTrace();
        }
    }

    public static void write(String convertedJSON, Path filePath){
        try {
            Path parent = filePath.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            Files.writeString(filePath, convertedJSON);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to write JSON file", e);
        }
    }
}
