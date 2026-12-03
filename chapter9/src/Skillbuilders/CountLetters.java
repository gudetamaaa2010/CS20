package Skillbuilders;

public class CountLetters {

	public static void main(String[] args) {
		
		String sentence = "I love Pizza";
		int count = 0;

		for (int i = 0; i < sentence.length(); i++) {
		    String current = sentence.substring(i, i + 1);
		    
		    if (!current.equals(" ")) {
		        count++;
		    }
		}

		System.out.println(count);

	}

}
