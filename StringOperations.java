package Task2;

	import java.util.Scanner;

	public class StringOperations {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a string: ");
	        String input = sc.nextLine();

	        String reversed = new StringBuilder(input).reverse().toString();
	        int vowels = 0;
	        int consonants = 0;

	        for (char c : input.toLowerCase().toCharArray()) {
	            if (Character.isLetter(c)) {
	                if ("aeiou".indexOf(c) >= 0) {
	                    vowels++;
	                } else {
	                    consonants++;
	                }
	            }
	        }

	        boolean isPalindrome = input.equalsIgnoreCase(reversed);

	        System.out.println("Original String: " + input);
	        System.out.println("Reversed String: " + reversed);
	        System.out.println("Vowel Count: " + vowels);
	        System.out.println("Consonant Count: " + consonants);
	        System.out.println("Is Palindrome: " + (isPalindrome ? "Yes" : "No"));

	        sc.close();
	    }
	}


