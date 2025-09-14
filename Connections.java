import java.util.Map;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public class Connections {
	
	
	public static void main(String args[]) {
		
		Map<String, String> wordToGroup = new HashMap<>();
		//cancel
		wordToGroup.put("AXE", "CANCEL");
		wordToGroup.put("CUT", "CANCEL");
		wordToGroup.put("DROP", "CANCEL");
		wordToGroup.put("SCRAP", "CANCEL");
		
		//slippery
		wordToGroup.put("BANANA", "SLIPPERY");
		wordToGroup.put("EEL", "SLIPPERY");
		wordToGroup.put("GREASE", "SLIPPERY");
		wordToGroup.put("ICE", "SLIPPERY");
		
		//pottery
		wordToGroup.put("CLAY", "POTTERY");
		wordToGroup.put("GLAZE", "POTTERY");
		wordToGroup.put("KILN", "POTTERY");
		wordToGroup.put("WHEEL", "POTTERY");
		
		//heat
		wordToGroup.put("FIRE", "HEAT");
		wordToGroup.put("SUN", "HEAT");
		wordToGroup.put("LIGHTNING", "HEAT");
		wordToGroup.put("VOLCANO", "HEAT");

		Scanner scan = new Scanner(System.in);

		System.out.println("CONNECTIONS");
		System.out.println("-----------\n");
		
		//make values into an ArrayList so that we can shuffle easier
		List<String> words = new ArrayList<>(wordToGroup.keySet());
        Collections.shuffle(words);

        int solvedGroups = 0;

        while (solvedGroups < 4) {
            // display current word list
            System.out.println("WORDS:");
            for (int i = 0; i < words.size(); i++) {
                System.out.printf("%-15s", words.get(i));
                if ((i + 1) % 4 == 0) System.out.println();
            }

            System.out.println();
            System.out.print("ENTER GUESS (SEPARATE BY SPACES AND ALL CAPS) ==> ");
            String guess = scan.nextLine().trim();
            String[] guesses = guess.split(" ");

            ArrayList<String> categories = new ArrayList<>();
            boolean allValid = true;

            for (int i = 0; i < 4; i++) {
                if (!wordToGroup.containsKey(guesses[i])) {
                    System.out.println("Invalid word: " + guesses[i]);
                    allValid = false;
                    break;
                }
                categories.add(wordToGroup.get(guesses[i]));
            }

            if (!allValid) continue;

            boolean same = true;
            for (int i = 0; i < 3 && same; i++) {
                if (!categories.get(i).equals(categories.get(i + 1))) {
                    same = false;
                }
            }

            if (same) {
                solvedGroups++;
                System.out.println("Correct! " + categories.get(0) + " found.");
                
                // remove guessed words
                for (String g : guesses) {
                    words.remove(g);
                }
            } else {
                System.out.println("Incorrect");
            }

            System.out.println();
        }

        System.out.println("You completed the Connections :) ");
        scan.close();
		

		
		
	}
	
	
}
