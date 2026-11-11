package JSONWriter;
import java.io.File;
import java.io.FileWriter; 
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

class WriteToJSON {
    public static void write(String convertedJSON){
      File f = new File(ToPlay.ToPlay.path);

      if(!f.exists()){
        try{
          Files.createDirectories(Paths.get(ToPlay.ToPlay.path));
        }catch (IOException e){
          System.out.println("An error occurred.");
          e.printStackTrace();
        }
      }
        try {
          FileWriter myWriter = new FileWriter(ToPlay.ToPlay.path+"output.json");
          myWriter.write(convertedJSON);
          myWriter.close(); 
          System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
          System.out.println("An error occurred.");
          e.printStackTrace();
        }
    }
}
