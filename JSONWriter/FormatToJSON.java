package JSONWriter;

class FormatToJSON {
    public static record KeyAndValue(String key, String value){

    }

    public static String JSONAsString(KeyAndValue[] keyAndValue){
        String returnString = "";
        returnString +="{\n";
        for(KeyAndValue knv: keyAndValue){
            returnString +="\t\""+knv.key+"\":\""+knv.value+"\",\n";
        }
        returnString=returnString.substring(0, returnString.length() - 2);
        returnString +="\n}";
        return returnString;
    }
}
