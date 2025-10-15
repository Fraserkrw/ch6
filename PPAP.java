import java.util.Scanner;

public class PPAP {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Write a sentence in the form of \"I have a <object 1>, I have a <object 2>\""); 
        String str = in.nextLine();
        System.out.println(ppap(str));
    }

    public static String ppap (String str) {
        int idxEnd1 = str.indexOf(",");
        int idxStart1 = str.indexOf("I have a");
        int idxStart2 = str.indexOf("I have a", 8);
        String object1 = str.substring(idxStart1+9, idxEnd1);
        String object2 = str.substring(idxStart2+9);
        String firstLetter = object2.substring(0, 1);
        firstLetter = firstLetter.toUpperCase();
        object2 = firstLetter + object2.substring(1);
        return "Uh! "+object2+" "+object1+".";
    }
}