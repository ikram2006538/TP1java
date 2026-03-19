package tp1;
import java.util.Scanner;
public class Ex13 {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        String str = sc.nextLine();

	        String inverse = "";

	        for (int i = str.length() - 1; i >= 0; i--) {
	            inverse += str.charAt(i);
	        }

	        System.out.println("Inverse : " + inverse);
	    }
	}

