import java.util.Scanner;
import java.util.ArrayList;

public class PigLatinTranslator {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("This is a pig latin translator.");
        System.out.println("Please enter a sentence or word you wish to translate.");
        String input = in.nextLine();
        System.out.println("This is the translation in pig latin: "+pigLatin(input));
    }

    public static String pigLatin (String msg) {
        ArrayList<Integer> spaces = new ArrayList<Integer>();
        String conversion = "";
        int start = 0;
        for (int i = 0; i < msg.length(); i++) {
            if (msg.substring(i, i+1).equals(" ")) {
                spaces.add(i);
            }
        }
        spaces.add(msg.length());
        for (int i = 0; i < spaces.size(); i++) {
            int end = spaces.get(i);
            String word = msg.substring(start, end);
            if (word.length() > 2) {
                conversion = conversion + wordConversion(word) + " ";
            } else {
                conversion = conversion + word + " ";
            }
            start = end + 1;
        }
        return conversion; 
    }

    public static String wordConversion (String word) {
        boolean capitalize = false;
        String orgFirstLetter = word.substring(0, 1);
        word = word.toLowerCase();
        if (word.substring(0,1).equals(orgFirstLetter) == false) {
            capitalize = true;
        }
        word = word.substring(1) + word.substring(0,1) + "ay";
        String firstLetter = word.substring(0, 1);
        if (capitalize) {
            firstLetter = firstLetter.toUpperCase();
            word = firstLetter + word.substring(1);
        }
        return word;
    }
}