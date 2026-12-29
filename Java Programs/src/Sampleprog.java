//import java.util.*;
//public class Sampleprog {
//    public static void main(String[] args) {
//        String str = "swiss";
//        for (int i=0; i<str.length(); i++){
//            for (int j=1; j<str.length(); j++){
//                if(str.charAt(i) != str.charAt(j)){
//                    System.out.println("The first non repeated character of the word " + str + " is " + str.charAt(i));
//                    break;
//                }
//            }
//        }
//    }
//}

public class Sampleprog {

    public static void main(String[] args) {
        String str = "Swiss".toLowerCase();

        for (int i = 0; i < str.length(); i++) {
            if (str.indexOf(str.charAt(i)) == str.lastIndexOf(str.charAt(i))) {
                System.out.println("First non-repeating character: " + str.charAt(i));
                break;
            }
        }
    }
}
