/*
 * Save this in a file called Main.java and compile it. To test it
 * create the file input.txt in the workspace / Working Directory
 * (For Eclipse/VisualStudio, by default this is the top level project folder)
 */

/* Do not add a package declaration */
import java.util.*;
import java.io.*;

/* You may add any imports here, if you wish, but only from the
   standard library */

// Do not change the name of this class
public class Main {

    // You can add new methods here.

    public static String process(String input) {
        StringBuilder result = new StringBuilder();
        boolean isPrevXvowel = false;
        int xvowelCount = 0;
        char firstXvowel = '\0';

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            if (isXvowel(c)) {
                if (!isPrevXvowel) {
                    firstXvowel = c; // Capture the first xvowel
                }
                xvowelCount++;
                isPrevXvowel = true;
            } else {
                if (isPrevXvowel) {
                    if (xvowelCount >= 2) {
                        result.append(Character.toUpperCase(firstXvowel));
                    } else {
                        result.append(firstXvowel);
                    }
                }
                result.append(c); // Append non-xvowel character
                isPrevXvowel = false;
                xvowelCount = 0;
            }
        }

        // Handle the case where the string ends with consecutive xvowels
        if (isPrevXvowel) {
            if (xvowelCount >= 2) {
                result.append(Character.toUpperCase(firstXvowel));
            } else {
                result.append(firstXvowel);
            }
        }

        return result.toString();
    }

    private static boolean isXvowel(char c) {
        return "abeiout".indexOf(c) != -1; // Check if the character is an xvowel
    }

    // Do not change anything in the main method
    public static void main (String[] args) {
        try {
            Scanner in = new Scanner(new BufferedReader(new FileReader("input.txt")));
            String line = in.nextLine().trim();
            String retVal = process(line);
            PrintWriter output = new PrintWriter(new BufferedWriter(new FileWriter("output.txt")));
            output.println(retVal);
            output.close();
        } catch (IOException e) {
            System.out.println("IO error in input.txt or output.txt");
        }
    }
}