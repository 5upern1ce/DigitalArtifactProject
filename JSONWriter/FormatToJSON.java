package JSONWriter;

class FormatToJSON {
    public static record KeyAndValue(String key, String value){

    }

    public static String JSONAsString(KeyAndValue keyAndValue){
        String returnString = "";
        // returnString +="\t{\n";
        returnString +="\n\t\t\""+keyAndValue.key+"\":"+keyAndValue.value+",";
        // returnString=returnString.substring(0, returnString.length() - 2);
        return returnString;
    }
}
