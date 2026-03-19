package tp1;
import java.util.Scanner;
public class Ex14 {
	
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        String str = sc.nextLine();

	        String inverse = new StringBuilder(str).reverse().toString();

	        if (str.equals(inverse)) {
	            System.out.println("Palindrome");
	        } else {
	            System.out.println("Non palindrome");
	        }
	    }
	}

