package JSONWriter;

class FormatToJSON {
    public static record KeyAndValue(String key, String value){

    }

    public static String JSONAsString(KeyAndValue keyAndValue){
        String returnString = "";

        // Sets up the key and value pairs correctly 
        returnString +="\n\t\t\""+keyAndValue.key+"\":"+keyAndValue.value+",";

        return returnString;
    }
}
