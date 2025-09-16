import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Objective 1 - Arrays

        int[] numBox = new int[5]; // Allocation for 5 numbers
        Scanner scanner = new Scanner(System.in); // Create a new Scanner object to allow user input
        int i = 0;

        System.out.println("Enter 5 numbers: ");
        do{
            int userNum = scanner.nextInt();
            numBox[i] = userNum;
            i++;
        }while(i < numBox.length);

        System.out.println("You entered:");
        for (int num : numBox) {
            System.out.println(num);
        }

        // Reverse the Array
        System.out.println("Before reversing: " + Arrays.toString(numBox));
        System.out.println("After reversing: ");
        for(int x = numBox.length -1; x >= 0; x--){
            System.out.println(numBox[x]);
        }

        // Sorted
        System.out.println("Before sorting: " + Arrays.toString(numBox));
        Arrays.sort(numBox);
        System.out.println("After sorting: " + Arrays.toString(numBox));

        // Sum
        int sumNum = 0;
        for(int y : numBox){
            sumNum += y;
        }

        System.out.println("The sum of your array is: " + sumNum);

        // Max and Min
        int maxNum = numBox[0];
        int minNum = numBox[0];

        for(int num : numBox){
            if(num < minNum){
                minNum = num;
            }
            if(num > maxNum){
                maxNum = num;
            }
        }

        System.out.println("The highest number is: " + maxNum);
        System.out.println("The smallest number is: " + minNum);

        // Objective 2 - Strings

        System.out.println("Type out a sentence: ");
        scanner.nextLine(); // Consume leftover newline
        String sentence = scanner.nextLine();
        String[] sentenceBox = sentence.split(" ");
        StringBuilder revSentence = new StringBuilder(); // Make mutable strings
        for(String word : sentenceBox){
            String reversed = new StringBuilder(word).reverse().toString(); // reversing each word separately and converting to a string
            revSentence.append(reversed).append(" "); // Appending the string with spaces
        }
        System.out.println(revSentence.toString().trim());



    }

}
