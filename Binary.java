import java.util.Scanner;

public class Binary {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("This program converts numerical values to binary.");
        System.out.println("Please enter an integer:");
        int input = in.nextInt();
        System.out.println("This is "+input+" in binary: "+convertToBinary(input));
    }
    
    public static String convertToBinary (int num) {
        String conversion = "";
        String finalConversion = "";
        int remainder = 0;
        int times = 0;
        while (num > 0) {
          remainder = num%2;
          num = num/2;
          conversion = conversion + remainder;
          times++;
        }
        for (int i = times; i > 0; i--) {
          finalConversion = finalConversion + conversion.substring(i-1, i);
        }
        return finalConversion;
    }
}