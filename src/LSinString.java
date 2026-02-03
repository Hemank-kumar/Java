public class LSinString {
    public static void main(String[] args) {
        String str = "Vishakhapatnam";
        char target = 't';
        System.out.println(findChar(str,target));
    }
    static boolean findChar(String str, char target){
        if(str.length() == 0){
            return false;
        }
//For loop
        for (int i = 0; i < str.length(); i++) {
            if(target == str.charAt(i)){
                return true;
            }
        }

        //For Each Loop
        for (int ch : str.toCharArray()) {
            if(target == ch){
                return true;
            }
        }

        return false;
    }
}
